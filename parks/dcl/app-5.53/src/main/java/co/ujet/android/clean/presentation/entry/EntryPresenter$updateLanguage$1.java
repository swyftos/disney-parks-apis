package co.ujet.android.clean.presentation.entry;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.company.Language;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/clean/presentation/entry/EntryPresenter$updateLanguage$1", "Lco/ujet/android/clean/domain/UseCase$UseCaseCallback;", "Lco/ujet/android/clean/domain/language/usecase/ChooseLanguage$ResponseValue;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class EntryPresenter$updateLanguage$1 implements UseCase.UseCaseCallback<ChooseLanguage.ResponseValue> {
    public final /* synthetic */ EntryPresenter a;

    public EntryPresenter$updateLanguage$1(EntryPresenter entryPresenter) {
        this.a = entryPresenter;
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void a(Object obj) {
        ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
        EntryPresenter entryPresenter = this.a;
        String str = responseValue != null ? responseValue.a : null;
        entryPresenter.a.setUserPreferredLanguage(str);
        if (!entryPresenter.f.isActive() || str == null) {
            return;
        }
        entryPresenter.f.d(str);
    }

    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
    public final void onError() {
        EntryPresenter entryPresenter = this.a;
        Company company = entryPresenter.h;
        if (company != null) {
            Language[] languageArrC = company.c();
            Intrinsics.checkNotNullExpressionValue(languageArrC, "company.enabledLanguages");
            if (languageArrC.length == 0) {
                return;
            }
            String strA = languageArrC[0].a();
            entryPresenter.a.setUserPreferredLanguage(strA);
            if (!entryPresenter.f.isActive() || strA == null) {
                return;
            }
            entryPresenter.f.d(strA);
        }
    }
}
