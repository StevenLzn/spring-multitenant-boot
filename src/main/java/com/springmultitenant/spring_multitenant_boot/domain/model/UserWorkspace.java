package com.springmultitenant.spring_multitenant_boot.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "user_workspace")
public class UserWorkspace {

    @EmbeddedId
    private UserWorkspaceId id;

    @NotNull(message = "El usuario no puede ser nulo")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("userId")
    @JoinColumn(name = "user_id", nullable = false, foreignKey =
    @ForeignKey(name = "fk_user_workspace_user"))
    private User user;

    @NotNull(message = "El workspace no puede ser nulo")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("workspaceId")
    @JoinColumn(name = "workspace_id", nullable = false, foreignKey =
    @ForeignKey(name = "fk_user_workspace_workspace"))
    private Workspace workspace;

    @NotNull(message = "El rol no puede ser nulo")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserWorkspaceRole role;

    @CreationTimestamp
    @NotNull(message = "La fecha de asignación no puede ser nula")
    @Column(name = "assigned_at", nullable = false)
    private LocalDateTime assignedAt;

    public UserWorkspace() {
    }

    public UserWorkspace(User user, Workspace workspace, UserWorkspaceRole role) {
        this.user = user;
        this.workspace = workspace;
        this.role = role;
        this.id = new UserWorkspaceId(user.getId(), workspace.getId());
    }

    public UserWorkspaceId getId() {
        return id;
    }

    public void setId(UserWorkspaceId id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
        if (this.id == null) {
            this.id = new UserWorkspaceId();
        }
        this.id.setUserId(user.getId());
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
        if (this.id == null) {
            this.id = new UserWorkspaceId();
        }

        this.id.setWorkspaceId(workspace.getId());
    }

    public UserWorkspaceRole getRole() {
        return role;
    }

    public void setRole(UserWorkspaceRole role) {
        this.role = role;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public boolean isAdmin() {
        return role == UserWorkspaceRole.ADMIN;
    }

    public boolean isEditor() {
        return role == UserWorkspaceRole.EDITOR;
    }

    public boolean isViewer() {
        return role == UserWorkspaceRole.VIEWER;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserWorkspace that = (UserWorkspace) o;
        return Objects.equals(user, that.user) && Objects.equals(workspace, that.workspace);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, workspace);
    }

    @Override
    public String toString() {
        return "UserWorkspace{" +
                "user=" + user +
                ", workspace=" + workspace +
                ", role='" + role + '\'' +
                ", assignedAt=" + assignedAt +
                '}';
    }
}
