package com.disney.commerce.hkdlcommercelib.domain.viewmodel;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.domain.ProfileRoleBenefitsUseCase;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProductViewModel_Factory implements e<ProductViewModel> {
    private final j<Context> applicationContextProvider;
    private final j<ProfileRoleBenefitsUseCase> profileRoleBenefitsUseCaseProvider;

    private ProductViewModel_Factory(j<Context> jVar, j<ProfileRoleBenefitsUseCase> jVar2) {
        this.applicationContextProvider = jVar;
        this.profileRoleBenefitsUseCaseProvider = jVar2;
    }

    public static ProductViewModel_Factory create(j<Context> jVar, j<ProfileRoleBenefitsUseCase> jVar2) {
        return new ProductViewModel_Factory(jVar, jVar2);
    }

    public static ProductViewModel newInstance(Context context, ProfileRoleBenefitsUseCase profileRoleBenefitsUseCase) {
        return new ProductViewModel(context, profileRoleBenefitsUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductViewModel m127get() {
        return newInstance((Context) this.applicationContextProvider.get(), (ProfileRoleBenefitsUseCase) this.profileRoleBenefitsUseCaseProvider.get());
    }
}
