package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ol3 extends Exception {
    public final boolean a;
    public final th4 b;

    public ol3(int i, int i2, int i3, int i4, th4 th4Var, boolean z, RuntimeException runtimeException) {
        StringBuilder sb = new StringBuilder("AudioTrack init failed ");
        sb.append(i);
        sb.append(" Config(");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append(")");
        sb.append(z ? " (recoverable)" : Utils.Str.EMPTY_STRING);
        super(sb.toString(), runtimeException);
        this.a = z;
        this.b = th4Var;
    }
}
