package co.ujet.android.activity;

import co.ujet.android.app.loadingstate.ChannelType;
import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/activity/UjetActivityContract;", "", "Presenter", "View", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface UjetActivityContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/activity/UjetActivityContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/activity/UjetActivityContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void B();

        void B1();

        boolean F1();

        void H0();

        void H1();

        void L(boolean z);

        void N0();

        void O0();

        void W();

        boolean W1();

        void X1();

        void Y0();

        void Z1();

        void a0();

        boolean a2();

        void b();

        void b(ChannelType channelType);

        void c2();

        void d(int i);

        void e2();

        boolean isEmpty();

        void k1();

        void q();

        boolean t1();

        boolean w0();
    }
}
