package com.adobe.marketing.mobile;

import ed.t;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class VisitorID {
    private final AuthenticationState a;
    private final String b;
    private final String c;
    private final String d;

    public enum AuthenticationState {
        UNKNOWN(0),
        AUTHENTICATED(1),
        LOGGED_OUT(2);

        private final int value;

        AuthenticationState(int i) {
            this.value = i;
        }

        public static AuthenticationState fromInteger(int i) {
            for (AuthenticationState authenticationState : values()) {
                if (authenticationState.getValue() == i) {
                    return authenticationState;
                }
            }
            return UNKNOWN;
        }

        public int getValue() {
            return this.value;
        }
    }

    public VisitorID(String str, String str2, String str3, AuthenticationState authenticationState) {
        if (m.a(str2)) {
            throw new IllegalStateException("idType parameter cannot be null or empty");
        }
        if (m.a(str3)) {
            t.a("MobileCore", "VisitorID", "The custom VisitorID should not have null/empty id, this VisitorID will be ignored", new Object[0]);
        }
        this.c = str;
        this.d = str2;
        this.b = str3;
        this.a = authenticationState;
    }

    public AuthenticationState a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VisitorID)) {
            return false;
        }
        VisitorID visitorID = (VisitorID) obj;
        if (!this.d.equals(visitorID.d)) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            return visitorID.b == null;
        }
        String str2 = visitorID.b;
        return str2 != null && str.compareTo(str2) == 0;
    }

    public int hashCode() {
        return ((527 + this.b.hashCode()) * 31) + this.d.hashCode();
    }
}
