package com.snap.camerakit.internal;

import java.io.PrintStream;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kd2 extends v32 {
    public final PrintStream a;

    public kd2(PrintStream printStream) {
        this.a = printStream;
    }

    @Override // com.snap.camerakit.internal.v32
    public final v32 a(Serializable serializable) {
        this.a.print(serializable);
        return this;
    }
}
