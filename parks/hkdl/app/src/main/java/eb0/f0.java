package eb0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public enum f0 implements a0 {
    INSTANCE;

    private static final AtomicReference zzb = new AtomicReference(null);

    @Override // eb0.a0
    public final b0 zza() {
        return (b0) zzb.get();
    }

    public final void zzb(b0 b0Var) {
        zzb.set(b0Var);
    }
}
