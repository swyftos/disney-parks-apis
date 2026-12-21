package Xa;

import p039cb.C2488k;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LXa/H0;", "LXa/K;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "X0", "(ILjava/lang/String;)LXa/K;", "a1", "Z0", "()LXa/H0;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class H0 extends K {
    @Override // Xa.K
    public K X0(int parallelism, String name) {
        C2488k.a(parallelism);
        return C2488k.b(this, name);
    }

    public abstract H0 Z0();

    protected final String a1() {
        H0 h0Z0;
        H0 h0C = C2042c0.c();
        if (this == h0C) {
            return "Dispatchers.Main";
        }
        try {
            h0Z0 = h0C.Z0();
        } catch (UnsupportedOperationException unused) {
            h0Z0 = null;
        }
        if (this == h0Z0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // Xa.K
    public String toString() {
        String strA1 = a1();
        if (strA1 != null) {
            return strA1;
        }
        return P.a(this) + '@' + P.b(this);
    }
}
