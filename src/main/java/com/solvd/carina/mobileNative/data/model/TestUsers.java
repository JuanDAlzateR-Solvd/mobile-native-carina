package com.solvd.carina.mobilenative.data.model;

public final class TestUsers {

    private static final String DEFAULT_PASSWORD = "secret_sauce";

    private TestUsers() {
    }

    public static TestUser standardUser() {
        return new TestUser(
                UserType.STANDARD,
                "standard_user",
                DEFAULT_PASSWORD,
                false
        );
    }

    public static TestUser lockedOutUser() {
        return new TestUser(
                UserType.LOCKED_OUT,
                "locked_out_user",
                DEFAULT_PASSWORD,
                false
        );
    }

    public static TestUser problemUser() {
        return new TestUser(
                UserType.PROBLEM,
                "problem_user",
                DEFAULT_PASSWORD,
                true
        );
    }

    public static TestUser byType(UserType userType) {
        return switch (userType) {
            case STANDARD -> standardUser();
            case LOCKED_OUT -> lockedOutUser();
            case PROBLEM -> problemUser();
        };
    }
}