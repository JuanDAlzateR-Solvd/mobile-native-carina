package com.solvd.carina.mobileNative.context;

import com.solvd.carina.mobileNative.data.model.TestUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TestSessionContext {

    private static final Logger logger = LoggerFactory.getLogger(TestSessionContext.class);

    private static final ThreadLocal<TestUser> CURRENT_USER = new ThreadLocal<>();

    private TestSessionContext() {
    }

    public static void setCurrentUser(TestUser user) {
        CURRENT_USER.set(user);
        logger.info("setCurrentUser: {}", CURRENT_USER.get());
    }

    public static TestUser getCurrentUser() {
        return CURRENT_USER.get();
    }

    public static boolean hasCurrentUser() {
        return CURRENT_USER.get() != null;
    }

    public static void clear() {
        CURRENT_USER.remove();
    }
}