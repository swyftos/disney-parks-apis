package com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config;

import android.content.Context;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class DefaultOrionGuestViewTypeConfigProvider_Factory implements e<DefaultOrionGuestViewTypeConfigProvider> {
    private final j<Context> contextProvider;
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;

    private DefaultOrionGuestViewTypeConfigProvider_Factory(j<Context> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        this.contextProvider = jVar;
        this.pixelDimensionTransformerProvider = jVar2;
    }

    public static DefaultOrionGuestViewTypeConfigProvider_Factory create(j<Context> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2) {
        return new DefaultOrionGuestViewTypeConfigProvider_Factory(jVar, jVar2);
    }

    public static DefaultOrionGuestViewTypeConfigProvider newInstance(Context context, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        return new DefaultOrionGuestViewTypeConfigProvider(context, mADimensionSpecTransformer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultOrionGuestViewTypeConfigProvider m687get() {
        return newInstance((Context) this.contextProvider.get(), (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
    }
}
