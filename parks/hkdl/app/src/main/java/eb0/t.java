package eb0;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class t implements fb0.k0 {
    private final fb0.k0 a;

    public t(fb0.k0 k0Var) {
        this.a = k0Var;
    }

    @Override // fb0.k0
    public final /* bridge */ /* synthetic */ Object zza() {
        Context contextA = ((j) this.a).a();
        return new s(contextA, contextA.getPackageName());
    }
}
