package hk0;

import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ya {
    public final AtomicInteger a;
    public final AtomicInteger b;
    public final AtomicBoolean c;
    public final HashSet d;
    public final /* synthetic */ kg e;

    public ya(kg kgVar) {
        this.e = kgVar;
        this.a = new AtomicInteger(0);
        this.b = new AtomicInteger(0);
        this.c = new AtomicBoolean(false);
        this.d = new HashSet();
    }

    public final void a() {
        this.a.decrementAndGet();
        kg.k(this.e);
    }

    public final String toString() {
        return String.format(Locale.ENGLISH, "NumOfInternalPendingBuffer=%d, NumOfOutputPendingBuffer=%d, NumOfFramesInCodec=%d", Integer.valueOf(this.b.get()), Integer.valueOf(this.a.get()), Integer.valueOf(this.d.size()));
    }

    public /* synthetic */ ya(kg kgVar, int i) {
        this(kgVar);
    }
}
