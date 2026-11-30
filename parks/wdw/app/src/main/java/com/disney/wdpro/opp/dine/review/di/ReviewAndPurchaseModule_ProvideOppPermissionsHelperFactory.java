package com.disney.wdpro.opp.dine.review.di;

import com.disney.wdpro.opp.dine.review.util.OppPermissionsHelper;
import com.disney.wdpro.opp.dine.review.util.OppPermissionsHelperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class ReviewAndPurchaseModule_ProvideOppPermissionsHelperFactory implements e<OppPermissionsHelper> {
    private final j<OppPermissionsHelperImpl> implProvider;
    private final ReviewAndPurchaseModule module;

    private ReviewAndPurchaseModule_ProvideOppPermissionsHelperFactory(ReviewAndPurchaseModule reviewAndPurchaseModule, j<OppPermissionsHelperImpl> jVar) {
        this.module = reviewAndPurchaseModule;
        this.implProvider = jVar;
    }

    public static ReviewAndPurchaseModule_ProvideOppPermissionsHelperFactory create(ReviewAndPurchaseModule reviewAndPurchaseModule, j<OppPermissionsHelperImpl> jVar) {
        return new ReviewAndPurchaseModule_ProvideOppPermissionsHelperFactory(reviewAndPurchaseModule, jVar);
    }

    public static OppPermissionsHelper provideOppPermissionsHelper(ReviewAndPurchaseModule reviewAndPurchaseModule, OppPermissionsHelperImpl oppPermissionsHelperImpl) {
        return (OppPermissionsHelper) i.e(reviewAndPurchaseModule.provideOppPermissionsHelper(oppPermissionsHelperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppPermissionsHelper m413get() {
        return provideOppPermissionsHelper(this.module, (OppPermissionsHelperImpl) this.implProvider.get());
    }
}
