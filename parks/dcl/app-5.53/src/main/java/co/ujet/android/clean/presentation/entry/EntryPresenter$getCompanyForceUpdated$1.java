package co.ujet.android.clean.presentation.entry;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.entity.company.Company;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/clean/presentation/entry/EntryPresenter$getCompanyForceUpdated$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/company/usecase/GetCompany$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EntryPresenter$getCompanyForceUpdated$1 implements UseCase.UseCaseCallback<GetCompany.ResponseValue> {
    public final /* synthetic */ EntryPresenter a;

    public EntryPresenter$getCompanyForceUpdated$1(EntryPresenter entryPresenter) {
        this.a = entryPresenter;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        Company company;
        GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
        if (responseValue == null || (company = responseValue.a) == null) {
            return;
        }
        EntryPresenter entryPresenter = this.a;
        entryPresenter.h = company;
        entryPresenter.a.setCompany(company);
        ChooseLanguage chooseLanguageM1 = entryPresenter.f.M1();
        if (chooseLanguageM1 != null) {
            entryPresenter.g.b(chooseLanguageM1, new ChooseLanguage.RequestValues(), new EntryPresenter$updateLanguage$1(entryPresenter));
        } else {
            entryPresenter.g.b(entryPresenter.c, new ChooseLanguage.RequestValues(), new EntryPresenter$updateLanguage$1(entryPresenter));
        }
        if (entryPresenter.f.isActive()) {
            entryPresenter.f.o1();
            EntryContract.View view = entryPresenter.f;
            String strF = company.f();
            Intrinsics.checkNotNullExpressionValue(strF, "company.name");
            view.r(strF);
            entryPresenter.f.I(company.c().length > 1);
        }
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        if (this.a.f.isActive()) {
            this.a.f.b1();
            this.a.f.finish();
        }
        this.a.i = false;
    }
}
