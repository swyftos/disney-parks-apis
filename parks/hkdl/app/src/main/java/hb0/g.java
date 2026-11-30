package hb0;

import eb0.j0;
import fb0.h0;
import fb0.k0;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class g implements k0 {
    private final k0 a;
    private final k0 b;
    private final k0 c;
    private final k0 d;

    public g(k0 k0Var, k0 k0Var2, k0 k0Var3, k0 k0Var4) {
        this.a = k0Var;
        this.b = k0Var2;
        this.c = k0Var3;
        this.d = k0Var4;
    }

    @Override // fb0.k0
    public final /* bridge */ /* synthetic */ Object zza() {
        return new a(((eb0.j) this.a).a(), (File) this.b.zza(), (j0) this.c.zza(), h0.a(this.d));
    }
}
