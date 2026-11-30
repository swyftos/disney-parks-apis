package j6;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class g extends IOException {
    public final int a;

    public g(int i) {
        this.a = i;
    }

    public g(Throwable th2, int i) {
        super(th2);
        this.a = i;
    }

    public g(String str, int i) {
        super(str);
        this.a = i;
    }

    public g(String str, Throwable th2, int i) {
        super(str, th2);
        this.a = i;
    }
}
