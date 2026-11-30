package hk0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ca {
    public final int a;
    public final ab[] b;
    public long c;

    public ca(int i, ThreadFactory threadFactory) {
        this.a = i;
        this.b = new ab[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.b[i2] = new ab(threadFactory);
        }
    }
}
