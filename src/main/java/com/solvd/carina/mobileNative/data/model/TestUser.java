package com.solvd.carina.mobileNative.data.model;

import java.util.Objects;

public class TestUser {

    private final UserType type;
    private final String username;
    private final String password;
    private final boolean unstableBehaviorExpected;

    public TestUser(UserType type, String username, String password, boolean unstableBehaviorExpected) {
        this.type = Objects.requireNonNull(type, "User type must not be null.");
        this.username = Objects.requireNonNull(username, "Username must not be null.");
        this.password = Objects.requireNonNull(password, "Password must not be null.");
        this.unstableBehaviorExpected = unstableBehaviorExpected;
    }

    public UserType getType() {
        return type;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isUnstableBehaviorExpected() {
        return unstableBehaviorExpected;
    }

    @Override
    public String toString() {
        return "TestUser{" +
                "type=" + type +
                ", username='" + username + '\'' +
                ", unstableBehaviorExpected=" + unstableBehaviorExpected +
                '}';
    }
}
