package com.adobe.marketing.mobile.edge.identity;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public enum AuthenticatedState {
    AMBIGUOUS("ambiguous"),
    AUTHENTICATED("authenticated"),
    LOGGED_OUT("loggedOut");

    private final String name;

    AuthenticatedState(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public static AuthenticatedState fromString(String str) {
        AuthenticatedState authenticatedState = AUTHENTICATED;
        if (authenticatedState.getName().equalsIgnoreCase(str)) {
            return authenticatedState;
        }
        AuthenticatedState authenticatedState2 = LOGGED_OUT;
        return authenticatedState2.getName().equalsIgnoreCase(str) ? authenticatedState2 : AMBIGUOUS;
    }
}
