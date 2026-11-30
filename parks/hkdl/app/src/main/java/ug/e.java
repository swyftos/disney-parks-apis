package ug;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends IOException {
    private static final long serialVersionUID = 1;
    private final int a;

    public e(int i) {
        this("Http request failed", i);
    }

    public e(String str, int i) {
        this(str, i, null);
    }

    public e(String str, int i, Throwable th2) {
        super(str + ", status code: " + i, th2);
        this.a = i;
    }
}
