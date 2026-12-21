package co.ujet.android.app.call.inappivr.incall;

import androidx.fragment.app.FragmentManager;
import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallContract;", "", "()V", "Presenter", "View", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InAppIvrCallContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void a();

        void a(BiometricsVerification biometricsVerification);

        void a(String str);

        FragmentManager c();

        CoBrowseUI d();

        void g();

        void l();

        void o(boolean z);

        void u(String str);

        void v(String str);

        void z();
    }
}
