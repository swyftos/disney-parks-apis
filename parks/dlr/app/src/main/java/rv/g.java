package rv;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<MAAssetType> {
    private final d module;

    private g(d dVar) {
        this.module = dVar;
    }

    public static g a(d dVar) {
        return new g(dVar);
    }

    public static MAAssetType c(d dVar) {
        return (MAAssetType) i.e(dVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetType get() {
        return c(this.module);
    }
}
