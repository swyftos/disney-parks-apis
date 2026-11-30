package mv;

import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.support.assets.MAAssetType;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<MADefaultAssetDocumentToAssetTypeMapper<ms.l>> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.google.common.base.p<Float>> defaultPeptasiaIconSizeProvider;
    private final jm0.j<MAAssetType.MAVideoLoopMode> defaultVideoLoopModeProvider;
    private final jm0.j<String> deviceDpiProvider;
    private final a module;
    private final jm0.j<com.google.common.base.p<Integer>> placeholderImageProvider;

    private b(a aVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.google.common.base.p<Integer>> jVar2, jm0.j<com.google.common.base.p<Float>> jVar3, jm0.j<MAAssetType.MAVideoLoopMode> jVar4, jm0.j<String> jVar5) {
        this.module = aVar;
        this.crashHelperProvider = jVar;
        this.placeholderImageProvider = jVar2;
        this.defaultPeptasiaIconSizeProvider = jVar3;
        this.defaultVideoLoopModeProvider = jVar4;
        this.deviceDpiProvider = jVar5;
    }

    public static b a(a aVar, jm0.j<com.disney.wdpro.analytics.o> jVar, jm0.j<com.google.common.base.p<Integer>> jVar2, jm0.j<com.google.common.base.p<Float>> jVar3, jm0.j<MAAssetType.MAVideoLoopMode> jVar4, jm0.j<String> jVar5) {
        return new b(aVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MADefaultAssetDocumentToAssetTypeMapper<ms.l> c(a aVar, com.disney.wdpro.analytics.o oVar, com.google.common.base.p<Integer> pVar, com.google.common.base.p<Float> pVar2, MAAssetType.MAVideoLoopMode mAVideoLoopMode, String str) {
        return (MADefaultAssetDocumentToAssetTypeMapper) jm0.i.e(aVar.a(oVar, pVar, pVar2, mAVideoLoopMode, str));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADefaultAssetDocumentToAssetTypeMapper<ms.l> get() {
        return c(this.module, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (com.google.common.base.p) this.placeholderImageProvider.get(), (com.google.common.base.p) this.defaultPeptasiaIconSizeProvider.get(), (MAAssetType.MAVideoLoopMode) this.defaultVideoLoopModeProvider.get(), (String) this.deviceDpiProvider.get());
    }
}
