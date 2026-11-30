package eb0;

import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class k implements fb0.k0 {
    private final fb0.k0 a;

    public k(fb0.k0 k0Var) {
        this.a = k0Var;
    }

    @Override // fb0.k0
    public final /* bridge */ /* synthetic */ Object zza() {
        File file = (File) this.a.zza();
        if (file == null) {
            return null;
        }
        return hb0.c.a(file);
    }
}
