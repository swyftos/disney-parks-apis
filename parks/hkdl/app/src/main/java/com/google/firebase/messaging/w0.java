package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class w0 extends Exception {
    private final int a;

    w0(String str) {
        super(str);
        this.a = a(str);
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.getClass();
        switch (lowerCase) {
            case "service_not_available":
                return 3;
            case "toomanymessages":
                return 4;
            case "invalid_parameters":
            case "missing_to":
                return 1;
            case "messagetoobig":
                return 2;
            default:
                return 0;
        }
    }
}
