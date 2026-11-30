package e6;

import android.os.Bundle;
import h6.q0;

/* JADX INFO: loaded from: classes13.dex */
public class x extends Exception {
    private static final String d = q0.F0(0);
    private static final String e = q0.F0(1);
    private static final String f = q0.F0(2);
    private static final String g = q0.F0(3);
    private static final String h = q0.F0(4);
    private static final String i = q0.F0(5);
    public final int a;
    public final long b;
    public final Bundle c;

    protected x(String str, Throwable th2, int i2, Bundle bundle, long j) {
        super(str, th2);
        this.a = i2;
        this.c = bundle;
        this.b = j;
    }
}
