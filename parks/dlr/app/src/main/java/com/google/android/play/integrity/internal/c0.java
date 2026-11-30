package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class c0 {
    public static void a(Object obj, Class cls) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }
}
