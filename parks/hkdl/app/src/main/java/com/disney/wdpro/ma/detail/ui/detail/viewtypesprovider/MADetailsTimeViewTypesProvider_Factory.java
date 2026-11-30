package com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider;

import android.content.Context;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailsTimeViewTypesProvider_Factory implements e<MADetailsTimeViewTypesProvider> {
    private final j<Context> contextProvider;
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;

    private MADetailsTimeViewTypesProvider_Factory(j<Context> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        this.contextProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static MADetailsTimeViewTypesProvider_Factory create(j<Context> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        return new MADetailsTimeViewTypesProvider_Factory(jVar, jVar2);
    }

    public static MADetailsTimeViewTypesProvider newInstance(Context context, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new MADetailsTimeViewTypesProvider(context, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsTimeViewTypesProvider m142get() {
        return newInstance((Context) this.contextProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
