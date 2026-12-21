package co.ujet.android.app.loadingstate;

import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/loadingstate/LoadingStateContract;", "", "Presenter", "View", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface LoadingStateContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/loadingstate/LoadingStateContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/loadingstate/LoadingStateContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void B(String str);

        boolean C0();

        void G();

        void J();

        void J0();

        void P();

        void S();

        void a(int i, String str);

        void a(ChannelType channelType, int i);

        void a(String str, String str2, String str3);

        void a(String str, boolean z, String str2);

        boolean a(double d);

        void b(String str);

        void b(String str, String str2);

        void b(boolean z, String str);

        boolean c0();

        void d(String str, String str2);

        void e();

        void f(int i, String str);

        void f(String str, String str2);

        void finish();

        void g();

        void h(String str);

        void m();

        void p(int i);

        boolean p1();

        boolean s0();

        void w(String str);

        void y();
    }
}
