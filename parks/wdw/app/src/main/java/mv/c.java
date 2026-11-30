package mv;

import com.disney.wdpro.ma.support.assets.MAAssetType;

/* JADX INFO: loaded from: classes37.dex */
public final class c implements jm0.e<MAAssetType.MAVideoLoopMode> {
    private final a module;

    private c(a aVar) {
        this.module = aVar;
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static MAAssetType.MAVideoLoopMode c(a aVar) {
        return (MAAssetType.MAVideoLoopMode) jm0.i.e(aVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAssetType.MAVideoLoopMode get() {
        return c(this.module);
    }
}
