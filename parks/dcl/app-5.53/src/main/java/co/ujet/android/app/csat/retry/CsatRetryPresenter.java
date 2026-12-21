package co.ujet.android.app.csat.retry;

import co.ujet.android.api.ApiManager;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.CsatSetting;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/csat/retry/CsatRetryPresenter;", "Lco/ujet/android/app/csat/retry/CsatRetryContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CsatRetryPresenter implements CsatRetryContract.Presenter {
    public final LocalRepository a;
    public final ApiManager b;
    public final CsatRetryContract.View c;
    public Communication d;
    public int e;
    public String f;

    public CsatRetryPresenter(LocalRepository localRepository, ApiManager apiManager, CsatRetryContract.View view) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = localRepository;
        this.b = apiManager;
        this.c = view;
    }

    public final void a() {
        CsatSetting csatSettingC;
        this.e = this.a.getRateRepository().a.getInt("co.ujet.android.rate.rating", 0);
        this.f = this.a.getRateRepository().a.getString("co.ujet.android.rate.feedback", "");
        Communication communicationC = this.a.getRateRepository().c();
        this.d = communicationC;
        if ((this.e == 0 || communicationC == null || (csatSettingC = communicationC.c()) == null || !csatSettingC.a()) && this.c.isActive()) {
            this.c.a();
        }
    }
}
