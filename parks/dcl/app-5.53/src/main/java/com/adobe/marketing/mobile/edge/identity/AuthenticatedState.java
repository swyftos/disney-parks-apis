package com.adobe.marketing.mobile.edge.identity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
