package co.ujet.android.app.call.scheduled.confirm;

import co.ujet.android.commons.util.TimeUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.repository.RateRepository;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/scheduled/confirm/ScheduleConfirmPresenter;", "Lco/ujet/android/app/call/scheduled/confirm/ScheduleConfirmContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScheduleConfirmPresenter implements ScheduleConfirmContract.Presenter {
    public final LocalRepository a;
    public final ScheduleConfirmContract.View b;
    public final Call c;

    public ScheduleConfirmPresenter(LocalRepository localRepository, ScheduleConfirmContract.View view) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = localRepository;
        this.b = view;
        this.c = localRepository.getCall();
    }

    public final void a() {
        RateRepository rateRepository = this.a.getRateRepository();
        if (rateRepository.a.getBoolean("co.ujet.android.rate.possible", false)) {
            Communication communicationC = rateRepository.c();
            if (communicationC != null ? Intrinsics.areEqual(communicationC.getSurveyEnabled(), Boolean.TRUE) : false) {
                rateRepository.c(false);
                rateRepository.d();
                this.b.b();
            } else if (rateRepository.b()) {
                this.b.j();
            }
        }
    }

    public final void b() {
        if (this.b.isActive()) {
            Call call = this.c;
            String scheduledAt = call != null ? call.getScheduledAt() : null;
            if (scheduledAt == null || scheduledAt.length() == 0) {
                this.b.h();
                a();
            } else {
                Date time = TimeUtil.INSTANCE.parseTime(scheduledAt);
                if (time == null) {
                    return;
                }
                this.b.b(time);
            }
        }
    }
}
