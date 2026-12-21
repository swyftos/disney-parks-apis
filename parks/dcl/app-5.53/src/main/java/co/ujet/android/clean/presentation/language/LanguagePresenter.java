package co.ujet.android.clean.presentation.language;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.enduser.usecase.SaveUserPreferredLanguage;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.language.usecase.GetAvailableLanguages;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.data.LocalRepository;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/presentation/language/LanguagePresenter;", "Lco/ujet/android/clean/presentation/language/LanguageContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class LanguagePresenter implements LanguageContract.Presenter {
    public final LocalRepository a;
    public String b;
    public final LanguageContract.View c;
    public final UseCaseHandler d;
    public final GetAvailableLanguages e;
    public final ChooseLanguage f;
    public final SaveUserPreferredLanguage g;
    public String h;
    public boolean i;
    public ArrayList j;

    public LanguagePresenter(LocalRepository localRepository, UseCaseHandler useCaseHandler, GetAvailableLanguages getAvailableLanguages, ChooseLanguage chooseLanguage, SaveUserPreferredLanguage saveUserPreferredLanguage, LanguageContract.View view, String str) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getAvailableLanguages, "getAvailableLanguages");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(saveUserPreferredLanguage, "saveUserPreferredLanguage");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = localRepository;
        this.b = str;
        Object objCheckNotNull = Preconditions.checkNotNull(view);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(view)");
        this.c = (LanguageContract.View) objCheckNotNull;
        Object objCheckNotNull2 = Preconditions.checkNotNull(useCaseHandler);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull2, "checkNotNull(useCaseHandler)");
        this.d = (UseCaseHandler) objCheckNotNull2;
        Object objCheckNotNull3 = Preconditions.checkNotNull(getAvailableLanguages);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull3, "checkNotNull(getAvailableLanguages)");
        this.e = (GetAvailableLanguages) objCheckNotNull3;
        Object objCheckNotNull4 = Preconditions.checkNotNull(chooseLanguage);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull4, "checkNotNull(chooseLanguage)");
        this.f = (ChooseLanguage) objCheckNotNull4;
        Object objCheckNotNull5 = Preconditions.checkNotNull(saveUserPreferredLanguage);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull5, "checkNotNull(saveUserPreferredLanguage)");
        this.g = (SaveUserPreferredLanguage) objCheckNotNull5;
    }

    public final void a() {
        ArrayList arrayList = this.j;
        if (arrayList == null || arrayList.isEmpty() || !this.c.isActive()) {
            return;
        }
        if (this.b != null) {
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.clean.presentation.language.LanguagePresenter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LanguagePresenter.a(this.f$0);
                }
            }, 200L);
        } else if (this.i) {
            this.c.a(this.j, this.h);
        }
    }

    public final void b() {
        this.d.a(this.f, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.language.LanguagePresenter$getUserPreferredLanguage$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                LanguagePresenter languagePresenter = this.a;
                languagePresenter.h = responseValue.a;
                languagePresenter.i = true;
                languagePresenter.a();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                LanguagePresenter languagePresenter = this.a;
                languagePresenter.h = null;
                languagePresenter.i = true;
                languagePresenter.a();
            }
        });
        this.d.a(this.e, new GetAvailableLanguages.RequestValues(), new UseCase.UseCaseCallback<GetAvailableLanguages.ResponseValue>() { // from class: co.ujet.android.clean.presentation.language.LanguagePresenter$getAvailableLanguages$1
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetAvailableLanguages.ResponseValue responseValue = (GetAvailableLanguages.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                LanguagePresenter languagePresenter = this.a;
                languagePresenter.j = responseValue.a;
                languagePresenter.a();
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                this.a.j = new ArrayList();
                this.a.a();
            }
        });
    }

    public static final void a(LanguagePresenter languagePresenter) {
        Intrinsics.checkNotNullParameter(languagePresenter, "this$0");
        languagePresenter.c.a(languagePresenter.j, languagePresenter.b);
    }
}
