package pv;

import android.content.Context;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class v implements tk0.e<HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final o module;

    private v(o oVar, tk0.j<Context> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.module = oVar;
        this.contextProvider = jVar;
        this.dimensionTransformerProvider = jVar2;
    }

    public static v a(o oVar, tk0.j<Context> jVar, tk0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new v(oVar, jVar, jVar2);
    }

    public static HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration c(o oVar, Context context, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        return (HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration) tk0.i.e(oVar.g(context, mADimensionSpecTransformer));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (MADimensionSpecTransformer) this.dimensionTransformerProvider.get());
    }
}
