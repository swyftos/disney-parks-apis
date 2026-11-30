package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MADefaultViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MADisabilityAccessServiceViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MAFDSViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MANonStandardInventoryViewTypesProvider;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardPassDetailsViewTypeFactory_Factory implements dl0.e<MANonStandardPassDetailsViewTypeFactory> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<MADisabilityAccessServiceViewTypesProvider> dasViewTypesProvider;
    private final dl0.j<MADefaultViewTypesProvider> defaultViewTypesProvider;
    private final dl0.j<MAFDSViewTypesProvider> fdsViewTypesProvider;
    private final dl0.j<MANonStandardInventoryViewTypesProvider> nonStandardInventoryViewTypesProvider;

    private MANonStandardPassDetailsViewTypeFactory_Factory(dl0.j<Context> jVar, dl0.j<MADisabilityAccessServiceViewTypesProvider> jVar2, dl0.j<MAFDSViewTypesProvider> jVar3, dl0.j<MANonStandardInventoryViewTypesProvider> jVar4, dl0.j<MADefaultViewTypesProvider> jVar5) {
        this.contextProvider = jVar;
        this.dasViewTypesProvider = jVar2;
        this.fdsViewTypesProvider = jVar3;
        this.nonStandardInventoryViewTypesProvider = jVar4;
        this.defaultViewTypesProvider = jVar5;
    }

    public static MANonStandardPassDetailsViewTypeFactory_Factory create(dl0.j<Context> jVar, dl0.j<MADisabilityAccessServiceViewTypesProvider> jVar2, dl0.j<MAFDSViewTypesProvider> jVar3, dl0.j<MANonStandardInventoryViewTypesProvider> jVar4, dl0.j<MADefaultViewTypesProvider> jVar5) {
        return new MANonStandardPassDetailsViewTypeFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MANonStandardPassDetailsViewTypeFactory newInstance(Context context, MADisabilityAccessServiceViewTypesProvider mADisabilityAccessServiceViewTypesProvider, MAFDSViewTypesProvider mAFDSViewTypesProvider, MANonStandardInventoryViewTypesProvider mANonStandardInventoryViewTypesProvider, MADefaultViewTypesProvider mADefaultViewTypesProvider) {
        return new MANonStandardPassDetailsViewTypeFactory(context, mADisabilityAccessServiceViewTypesProvider, mAFDSViewTypesProvider, mANonStandardInventoryViewTypesProvider, mADefaultViewTypesProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANonStandardPassDetailsViewTypeFactory m118get() {
        return newInstance((Context) this.contextProvider.get(), (MADisabilityAccessServiceViewTypesProvider) this.dasViewTypesProvider.get(), (MAFDSViewTypesProvider) this.fdsViewTypesProvider.get(), (MANonStandardInventoryViewTypesProvider) this.nonStandardInventoryViewTypesProvider.get(), (MADefaultViewTypesProvider) this.defaultViewTypesProvider.get());
    }
}
