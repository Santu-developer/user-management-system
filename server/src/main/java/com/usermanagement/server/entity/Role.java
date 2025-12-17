package com.usermanagement.server.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
public enum Role {
    ROLE_ADMIN,
    ROLE_USER
}
