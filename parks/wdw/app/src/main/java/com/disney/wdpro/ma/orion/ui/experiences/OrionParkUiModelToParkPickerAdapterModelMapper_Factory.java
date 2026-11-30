package com.disney.wdpro.ma.orion.ui.experiences;

import android.content.Context;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionParkUiModelToParkPickerAdapterModelMapper_Factory implements jm0.e<OrionParkUiModelToParkPickerAdapterModelMapper> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<MADrawableFactoryProvider> drawableFactoryProvider;
    private final jm0.j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    private OrionParkUiModelToParkPickerAdapterModelMapper_Factory(jm0.j<Context> jVar, jm0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, jm0.j<com.disney.wdpro.commons.x> jVar3, jm0.j<MADrawableFactoryProvider> jVar4) {
        this.contextProvider = jVar;
        this.dynamicDataProvider = jVar2;
        this.timeProvider = jVar3;
        this.drawableFactoryProvider = jVar4;
    }

    public static OrionParkUiModelToParkPickerAdapterModelMapper_Factory create(jm0.j<Context> jVar, jm0.j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, jm0.j<com.disney.wdpro.commons.x> jVar3, jm0.j<MADrawableFactoryProvider> jVar4) {
        return new OrionParkUiModelToParkPickerAdapterModelMapper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionParkUiModelToParkPickerAdapterModelMapper newInstance(Context context, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, com.disney.wdpro.commons.x xVar, MADrawableFactoryProvider mADrawableFactoryProvider) {
        return new OrionParkUiModelToParkPickerAdapterModelMapper(context, magicAccessDynamicData, xVar, mADrawableFactoryProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionParkUiModelToParkPickerAdapterModelMapper m233get() {
        return newInstance((Context) this.contextProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (MADrawableFactoryProvider) this.drawableFactoryProvider.get());
    }
}
