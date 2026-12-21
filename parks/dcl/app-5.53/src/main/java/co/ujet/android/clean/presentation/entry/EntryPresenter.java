package co.ujet.android.clean.presentation.entry;

import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/presentation/entry/EntryPresenter;", "Lco/ujet/android/clean/presentation/entry/EntryContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nEntryPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryPresenter.kt\nco/ujet/android/clean/presentation/entry/EntryPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class EntryPresenter implements EntryContract.Presenter {
    public final LocalRepository a;
    public final GetCompany b;
    public final ChooseLanguage c;
    public final GetAudibleMessages d;
    public final UjetContext e;
    public final EntryContract.View f;
    public final UseCaseHandler g;
    public Company h;
    public boolean i;

    public EntryPresenter(UjetContext ujetContext, LocalRepository localRepository, EntryContract.View view, UseCaseHandler useCaseHandler, GetCompany getCompany, ChooseLanguage chooseLanguage, GetAudibleMessages getAudibleMessages) {
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "introView");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(getCompany, "getCompany");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(getAudibleMessages, "getAudibleMessages");
        this.a = localRepository;
        this.b = getCompany;
        this.c = chooseLanguage;
        this.d = getAudibleMessages;
        Object objCheckNotNull = Preconditions.checkNotNull(ujetContext);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull, "checkNotNull(ujetContext)");
        this.e = (UjetContext) objCheckNotNull;
        Object objCheckNotNull2 = Preconditions.checkNotNull(view, "introView cannot be null", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull2, "checkNotNull(introView, …ntroView cannot be null\")");
        this.f = (EntryContract.View) objCheckNotNull2;
        Object objCheckNotNull3 = Preconditions.checkNotNull(useCaseHandler);
        Intrinsics.checkNotNullExpressionValue(objCheckNotNull3, "checkNotNull(useCaseHandler)");
        this.g = (UseCaseHandler) objCheckNotNull3;
    }

    public final void a() {
        if (this.f.isActive()) {
            if (!this.i) {
                this.f.I(false);
                this.f.C();
                this.g.b(this.b, new GetCompany.RequestValues(true, 0), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.clean.presentation.entry.EntryPresenter$getCachedCompany$1
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        String strF;
                        GetCompany.ResponseValue responseValue = (GetCompany.ResponseValue) obj;
                        Company company = responseValue != null ? responseValue.a : null;
                        if (this.a.f.isActive() && company != null && (strF = company.f()) != null) {
                            this.a.f.r(strF);
                        }
                        EntryPresenter entryPresenter = this.a;
                        entryPresenter.getClass();
                        entryPresenter.g.a(entryPresenter.b, new GetCompany.RequestValues(true), new EntryPresenter$getCompanyForceUpdated$1(entryPresenter));
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                        EntryPresenter entryPresenter = this.a;
                        entryPresenter.getClass();
                        entryPresenter.g.a(entryPresenter.b, new GetCompany.RequestValues(true), new EntryPresenter$getCompanyForceUpdated$1(entryPresenter));
                    }
                });
                this.g.a(this.d, new GetAudibleMessages.RequestValues(true));
                this.i = true;
                return;
            }
            this.g.b(this.c, new ChooseLanguage.RequestValues(), new EntryPresenter$updateLanguage$1(this));
            Company company = this.h;
            if (company != null) {
                String strF = company.f();
                if (strF != null) {
                    Intrinsics.checkNotNullExpressionValue(strF, "name");
                    this.f.r(strF);
                }
                this.f.I(company.c().length > 1);
                this.f.o1();
            }
        }
    }
}
