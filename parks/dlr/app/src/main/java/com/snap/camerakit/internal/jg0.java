package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Objects;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jg0 extends zq0 {
    public final rl3 e;

    public jg0(ku3 ku3Var, rl3 rl3Var) {
        super(ku3Var);
        this.e = rl3Var;
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Object obj) {
        this.d++;
        this.a.a(obj);
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a(Throwable th) {
        try {
            Object obj = this.e.a;
            Objects.requireNonNull(obj, "The valueSupplier returned a null value");
            long j = this.d;
            if (j != 0) {
                vl3.d(this, j);
            }
            while (true) {
                long j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    return;
                }
                if ((j2 & LongCompanionObject.MAX_VALUE) != 0) {
                    lazySet(-9223372036854775807L);
                    this.a.a(obj);
                    this.a.a();
                    return;
                } else {
                    this.c = obj;
                    if (compareAndSet(0L, Long.MIN_VALUE)) {
                        return;
                    } else {
                        this.c = null;
                    }
                }
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            this.a.a((Throwable) new xx2(Arrays.asList(th, th2)));
        }
    }

    @Override // com.snap.camerakit.internal.pi0
    public final void a() {
        this.a.a();
    }
}
