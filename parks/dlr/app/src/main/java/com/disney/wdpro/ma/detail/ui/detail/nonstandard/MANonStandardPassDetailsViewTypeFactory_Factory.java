package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MADefaultViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MADisabilityAccessServiceViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MAFDSViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.MANonStandardInventoryViewTypesProvider;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardPassDetailsViewTypeFactory_Factory implements tk0.e<MANonStandardPassDetailsViewTypeFactory> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<MADisabilityAccessServiceViewTypesProvider> dasViewTypesProvider;
    private final tk0.j<MADefaultViewTypesProvider> defaultViewTypesProvider;
    private final tk0.j<MAFDSViewTypesProvider> fdsViewTypesProvider;
    private final tk0.j<MANonStandardInventoryViewTypesProvider> nonStandardInventoryViewTypesProvider;

    private MANonStandardPassDetailsViewTypeFactory_Factory(tk0.j<Context> jVar, tk0.j<MADisabilityAccessServiceViewTypesProvider> jVar2, tk0.j<MAFDSViewTypesProvider> jVar3, tk0.j<MANonStandardInventoryViewTypesProvider> jVar4, tk0.j<MADefaultViewTypesProvider> jVar5) {
        this.contextProvider = jVar;
        this.dasViewTypesProvider = jVar2;
        this.fdsViewTypesProvider = jVar3;
        this.nonStandardInventoryViewTypesProvider = jVar4;
        this.defaultViewTypesProvider = jVar5;
    }

    public static MANonStandardPassDetailsViewTypeFactory_Factory create(tk0.j<Context> jVar, tk0.j<MADisabilityAccessServiceViewTypesProvider> jVar2, tk0.j<MAFDSViewTypesProvider> jVar3, tk0.j<MANonStandardInventoryViewTypesProvider> jVar4, tk0.j<MADefaultViewTypesProvider> jVar5) {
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
