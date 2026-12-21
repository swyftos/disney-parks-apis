package co.ujet.android.clean.presentation.webpage;

import android.text.TextUtils;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class WebPagePresenter implements WebPageContract.Presenter {
    public final WebPageContract.View a;
    public final UjetContext b;
    public final LocalRepository c;
    public final UseCaseHandler d;
    public final GetCompany e;
    public Company f;
    public final boolean g;

    /* JADX INFO: renamed from: co.ujet.android.clean.presentation.webpage.WebPagePresenter$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (WebPagePresenter.this.a.isActive()) {
                Company company = WebPagePresenter.this.f;
                if (company == null || company.e() == null || !WebPagePresenter.this.f.e().b()) {
                    WebPagePresenter.this.a.c(0);
                } else {
                    WebPagePresenter webPagePresenter = WebPagePresenter.this;
                    webPagePresenter.a.y(webPagePresenter.f.e().a());
                }
            }
            WebPagePresenter webPagePresenter2 = WebPagePresenter.this;
            if (webPagePresenter2.a.isActive()) {
                webPagePresenter2.a.u();
            }
        }
    }

    /* JADX INFO: renamed from: co.ujet.android.clean.presentation.webpage.WebPagePresenter$3, reason: invalid class name */
    class AnonymousClass3 implements UseCase.UseCaseCallback<GetCompany.ResponseValue> {
        public final /* synthetic */ Runnable a;

        public AnonymousClass3(Runnable runnable) {
            this.a = runnable;
        }

        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
        public final void a(Object obj) {
            WebPagePresenter.this.f = ((GetCompany.ResponseValue) obj).a;
            this.a.run();
        }

        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
        public final void onError() {
            this.a.run();
        }
    }

    public WebPagePresenter(WebPageContract.View view, UjetContext ujetContext, LocalRepository localRepository, boolean z, UseCaseHandler useCaseHandler, GetCompany getCompany) {
        this.a = (WebPageContract.View) Preconditions.checkNotNull(view);
        this.b = ujetContext;
        this.c = localRepository;
        this.g = z;
        this.d = useCaseHandler;
        this.e = getCompany;
    }

    public final void a() {
        if (this.a.isActive() && this.a.E1()) {
            return;
        }
        if (this.b.a.getBoolean("skip_splash", false) && !this.g) {
            this.d.a(this.e, new GetCompany.RequestValues(true), new UseCase.UseCaseCallback<GetCompany.ResponseValue>() { // from class: co.ujet.android.clean.presentation.webpage.WebPagePresenter.2
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    Company company = ((GetCompany.ResponseValue) obj).a;
                    WebPagePresenter webPagePresenter = WebPagePresenter.this;
                    webPagePresenter.f = company;
                    webPagePresenter.c.setCompany(company);
                    WebPagePresenter webPagePresenter2 = WebPagePresenter.this;
                    Company company2 = webPagePresenter2.f;
                    if ((company2 == null || company2.e() == null || !webPagePresenter2.f.e().b() || !TextUtils.isEmpty(webPagePresenter2.b.c)) && WebPagePresenter.this.a.isActive()) {
                        WebPagePresenter.this.a.h();
                        WebPagePresenter.this.a.c(0);
                        return;
                    }
                    WebPagePresenter webPagePresenter3 = WebPagePresenter.this;
                    webPagePresenter3.getClass();
                    AnonymousClass1 anonymousClass1 = webPagePresenter3.new AnonymousClass1();
                    if (webPagePresenter3.f != null) {
                        anonymousClass1.run();
                    } else {
                        webPagePresenter3.d.b(webPagePresenter3.e, new GetCompany.RequestValues(false), webPagePresenter3.new AnonymousClass3(anonymousClass1));
                    }
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                }
            });
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        if (this.f != null) {
            anonymousClass1.run();
        } else {
            this.d.b(this.e, new GetCompany.RequestValues(false), new AnonymousClass3(anonymousClass1));
        }
    }
}
