package co.ujet.android.app.call.scheduled.call;

import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallContract;", "", "()V", "Presenter", AnalyticsConstants.VIEW, "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScheduledCallContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void B0();

        void F();

        void G();

        void I();

        void finish();

        void s(String str);

        void t0();
    }
}
