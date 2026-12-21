package co.ujet.android.app.chat;

import androidx.fragment.app.FragmentManager;
import co.ujet.android.app.chat.data.ChatMessageDataSource;
import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/chat/ChatContract;", "", "()V", "Presenter", "View", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChatContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/ChatContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/ChatContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        void B(boolean z);

        void G(boolean z);

        void H(boolean z);

        void I(String str);

        void L1();

        void T0();

        String X0();

        void a(int i);

        void a(ChatMessageDataSource chatMessageDataSource);

        void a(BiometricsVerification biometricsVerification);

        void a(String str);

        void a(String str, int i);

        void a(String str, File file);

        void a(String str, String str2, String str3);

        void a(boolean z, String str);

        void a(boolean z, boolean z2, boolean z3);

        void b(String str, String str2);

        void b(boolean z, boolean z2);

        FragmentManager c();

        void c(boolean z);

        CoBrowseUI d();

        void d(boolean z);

        android.view.View f();

        void f(int i);

        void f(boolean z);

        void finish();

        void g();

        void g(String str);

        void g0();

        void g1();

        void h(int i);

        void h(boolean z);

        void i();

        void i(int i);

        void j(String str);

        void k(String str);

        void k(boolean z);

        void l();

        void l(boolean z);

        void m(int i);

        void m1();

        void n();

        void n0();

        void n1();

        void o(String str);

        void q(String str);

        void q(boolean z);

        void s();

        void t(boolean z);

        void u1();

        void v();

        void v(boolean z);

        void x(boolean z);
    }
}
