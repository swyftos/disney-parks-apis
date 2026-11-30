package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class hr1 extends IOException {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    public hr1(String str) {
        super(str);
    }

    public static hr1 a() {
        return new hr1("Protocol message had invalid UTF-8.");
    }

    public static hr1 b() {
        return new hr1("Failed to parse the message.");
    }

    public hr1(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }
}
