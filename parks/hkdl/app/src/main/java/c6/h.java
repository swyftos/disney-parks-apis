package c6;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class h extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10889a;

    public h(int i6) {
        this.f10889a = i6;
    }

    public h(Throwable th, int i6) {
        super(th);
        this.f10889a = i6;
    }

    public h(String str, int i6) {
        super(str);
        this.f10889a = i6;
    }

    public h(String str, Throwable th, int i6) {
        super(str, th);
        this.f10889a = i6;
    }
}
