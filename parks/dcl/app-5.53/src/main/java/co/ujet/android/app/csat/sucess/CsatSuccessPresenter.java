package co.ujet.android.app.csat.sucess;

import co.ujet.android.internal.Configuration;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/csat/sucess/CsatSuccessPresenter;", "Lco/ujet/android/app/csat/sucess/CsatSuccessContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CsatSuccessPresenter implements CsatSuccessContract.Presenter {
    public final CsatSuccessContract.View a;
    public final Configuration b;

    public CsatSuccessPresenter(CsatSuccessContract.View view, Configuration configuration) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.a = view;
        this.b = configuration;
    }

    public final void a() {
        if (this.b.r) {
            return;
        }
        new Timer().schedule(new TimerTask() { // from class: co.ujet.android.app.csat.sucess.CsatSuccessPresenter$start$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                if (this.a.a.isActive()) {
                    this.a.a.a();
                }
            }
        }, 1500L);
    }
}
