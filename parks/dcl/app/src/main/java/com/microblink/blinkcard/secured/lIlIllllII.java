package com.microblink.blinkcard.secured;

import java.io.IOException;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lIlIllllII extends Exception {
    public lIlIllllII(Exception exc) {
        super(exc);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return (IOException) super.getCause();
    }
}
