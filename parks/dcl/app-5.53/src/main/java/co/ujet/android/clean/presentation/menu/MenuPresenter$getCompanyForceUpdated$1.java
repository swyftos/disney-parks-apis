package co.ujet.android.clean.presentation.menu;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.company.FaqSetting;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/clean/presentation/menu/MenuPresenter$getCompanyForceUpdated$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/company/usecase/GetCompany$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MenuPresenter$getCompanyForceUpdated$1 implements UseCase.UseCaseCallback<GetCompany.ResponseValue> {
    public final /* synthetic */ MenuPresenter a;

    public MenuPresenter$getCompanyForceUpdated$1(MenuPresenter menuPresenter) {
        this.a = menuPresenter;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        double dDoubleValue;
        FaqSetting faqSettingE;
        GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
        Intrinsics.checkNotNullParameter(responseValue, "response");
        Company company = responseValue.a;
        MenuPresenter menuPresenter = this.a;
        company.getClass();
        menuPresenter.getClass();
        this.a.y = company.l();
        MenuPresenter menuPresenter2 = this.a;
        if (menuPresenter2.y) {
            Double d = company.d();
            if (d == null) {
                d = Double.valueOf(menuPresenter2.a.k);
            }
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.85d;
        }
        menuPresenter2.z = dDoubleValue;
        Logger.d("Fallback number sensitivity is [%.2f]", Double.valueOf(dDoubleValue));
        MenuPresenter menuPresenter3 = this.a;
        Intrinsics.checkNotNullExpressionValue(company, "company");
        menuPresenter3.w = company;
        menuPresenter3.c.setCompany(company);
        MenuPresenter menuPresenter4 = this.a;
        Company company2 = menuPresenter4.w;
        if (company2 == null || (faqSettingE = company2.e()) == null || !faqSettingE.b()) {
            return;
        }
        String str = menuPresenter4.b.c;
        if ((str == null || str.length() == 0) && this.a.d.isActive()) {
            this.a.d.q();
            this.a.x = true;
        }
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        this.a.d.finish();
    }
}
