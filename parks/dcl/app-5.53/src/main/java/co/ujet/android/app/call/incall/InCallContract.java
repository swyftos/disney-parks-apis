package co.ujet.android.app.call.incall;

import androidx.fragment.app.FragmentManager;
import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import co.ujet.android.data.model.CallDeflection;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/incall/InCallContract;", "", "()V", "Presenter", "View", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InCallContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/incall/InCallContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/incall/InCallContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void A1();

        void E(boolean z);

        void G(String str);

        void K(boolean z);

        void R0();

        void T();

        void U();

        void a(int i);

        void a(int i, CallDeflection callDeflection);

        void a(int i, String str);

        void a(SmartActionType smartActionType);

        void a(BiometricsVerification biometricsVerification);

        void a(String str);

        boolean a1();

        void b();

        void b(long j);

        void b(String str);

        FragmentManager c();

        void c(int i, String str);

        void c1();

        CoBrowseUI d();

        void d(boolean z);

        void e(String str);

        void e(String str, String str2);

        void e1();

        android.view.View f();

        void f(boolean z);

        void finish();

        void g();

        void g(String str);

        void i();

        void i(boolean z);

        void k0();

        void l();

        void m();

        void n();

        void n(String str);

        String o0();

        void p(boolean z);

        void r();

        void s1();

        void u0();

        void v1();

        void w(boolean z);

        void y(boolean z);

        void y1();

        void z();

        void z(boolean z);
    }
}
