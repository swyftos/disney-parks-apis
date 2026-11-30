package co.ujet.android.app.csat.rating;

import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import co.ujet.android.commons.domain.agent.Agent;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingContract;", "", "Presenter", AnalyticsConstants.VIEW, "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface CsatRatingContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/csat/rating/CsatRatingContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void D();

        void a();

        void a(Agent agent);

        void a(Agent agent, int i);

        void a(Agent agent, int i, String str, boolean z);

        void a(Agent agent, int i, boolean z);

        void e(int i);

        void m(boolean z);

        int r0();

        void z0();
    }
}
