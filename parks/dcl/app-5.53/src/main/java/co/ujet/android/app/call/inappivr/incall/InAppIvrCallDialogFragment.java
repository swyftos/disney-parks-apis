package co.ujet.android.app.call.inappivr.incall;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.api.lib.a;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.app.csat.UjetCsatActivity;
import co.ujet.android.app.error.ConnectivityDialogFragment;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.inappivrcall.usecase.GetInAppIvrCallArgs;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.common.ui.CircleImageView;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import co.ujet.android.smartaction.ui.verification.BiometricsVerification;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.textview.AutoResizeTextView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InAppIvrCallDialogFragment extends BaseDialogFragment implements InAppIvrCallContract.View {
    public static final /* synthetic */ int u = 0;
    public InAppIvrCallPresenter o;
    public LinearLayout p;
    public CircleImageView q;
    public AutoResizeTextView r;
    public AutoResizeTextView s;
    public ConnectivityDialogFragment t;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/InAppIvrCallDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public InAppIvrCallDialogFragment() {
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            dismiss();
        } else {
            ActivityHelper.a(activity);
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        FragmentActivity activity;
        if (isAdded() && (activity = getActivity()) != null) {
            activity.finish();
        }
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final FragmentManager c() {
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        return parentFragmentManager;
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final CoBrowseUI d() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(this, "fragment");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        LocalRepository localRepositoryJ = Injection.j(applicationContext);
        Context applicationContext2 = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "activity.applicationContext");
        return new CoBrowseUI(activity, localRepositoryJ, Injection.a(applicationContext2), this);
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void g() {
        ConnectivityDialogFragment connectivityDialogFragment;
        if (getActivity() == null || !isAdded() || (connectivityDialogFragment = this.t) == null) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        connectivityDialogFragment.show(parentFragmentManager, "Connectivity Dialog Fragment");
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void l() {
        ConnectivityDialogFragment connectivityDialogFragment;
        if (getActivity() == null || !isAdded() || (connectivityDialogFragment = this.t) == null) {
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        Intrinsics.checkNotNullParameter(parentFragmentManager, "fragmentManager");
        connectivityDialogFragment.a(parentFragmentManager);
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void o(boolean z) {
        LinearLayout linearLayout;
        if (isAdded() && (linearLayout = this.p) != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(this, "fragment");
        BiometricsVerification biometricsVerification = new BiometricsVerification(activity, this);
        Intrinsics.checkNotNullParameter(activity, "context");
        LocalRepository localRepository = LocalRepository.getInstance(activity, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        this.o = new InAppIvrCallPresenter(activity, biometricsVerification, localRepository, this, useCaseHandlerD, new GetInAppIvrCallArgs(Injection.h(activity)));
        String string = getString(R.string.ujet_call_network_connection_lost);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…_network_connection_lost)");
        String string2 = getString(R.string.ujet_common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.ujet_common_ok)");
        Intrinsics.checkNotNullParameter(string, "message");
        Intrinsics.checkNotNullParameter(string2, "buttonText");
        ConnectivityDialogFragment connectivityDialogFragment = new ConnectivityDialogFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("dialog_message", string);
        bundle2.putString("button_text", string2);
        connectivityDialogFragment.setArguments(bundle2);
        this.t = connectivityDialogFragment;
        connectivityDialogFragment.q = new Function0<Unit>() { // from class: co.ujet.android.app.call.inappivr.incall.InAppIvrCallDialogFragment.onCreate.1
            public final Object invoke() {
                InAppIvrCallDialogFragment inAppIvrCallDialogFragment = InAppIvrCallDialogFragment.this;
                ConnectivityDialogFragment connectivityDialogFragment2 = inAppIvrCallDialogFragment.t;
                if (connectivityDialogFragment2 != null) {
                    FragmentManager parentFragmentManager = inAppIvrCallDialogFragment.getParentFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
                    Intrinsics.checkNotNullParameter(parentFragmentManager, "fragmentManager");
                    connectivityDialogFragment2.a(parentFragmentManager);
                }
                return Unit.INSTANCE;
            }
        };
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        String strA;
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        Context context = getContext();
        if (context == null) {
            strA = getString(R.string.ujet_ivr_call_support_call);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(R.string.ujet_ivr_call_support_call)");
        } else {
            Intrinsics.checkNotNullParameter(context, "context");
            LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
            Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
            Company company = localRepository.getCompany();
            String strF = company != null ? company.f() : Configuration.Companion.a().b;
            if (TextUtils.isEmpty(strF)) {
                strA = getString(R.string.ujet_ivr_call_support_call);
                Intrinsics.checkNotNullExpressionValue(strA, "{\n            getString(…l_support_call)\n        }");
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                strA = a.a(new Object[]{strF, getString(R.string.ujet_ivr_call_support_call)}, 2, "[%s] %s", "format(...)");
            }
        }
        dialogBuilderImpl.e = strA;
        dialogBuilderImpl.k = R.layout.ujet_dialog_ivr_call;
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = dialogBuilderImpl.a(true).a();
        LinearLayout linearLayout = (LinearLayout) dialogA.findViewById(R.id.agent);
        this.p = linearLayout;
        this.r = linearLayout != null ? (AutoResizeTextView) linearLayout.findViewById(R.id.agent_name) : null;
        UjetStyle ujetStyleO = O();
        AppCompatTextView appCompatTextView = this.r;
        if (appCompatTextView != null) {
            UjetViewStyler.styleSecondaryText(ujetStyleO, appCompatTextView);
            LinearLayout linearLayout2 = this.p;
            FrameLayout frameLayout = linearLayout2 != null ? (FrameLayout) linearLayout2.findViewById(R.id.agent_avatar) : null;
            this.q = frameLayout != null ? (CircleImageView) frameLayout.findViewById(R.id.agent_avatar_image) : null;
            if (O().getDefaultAvatar() != null) {
                AppCompatImageView appCompatImageView = this.q;
                if (appCompatImageView != null) {
                    appCompatImageView.setBackground(null);
                }
                CircleImageView circleImageView = this.q;
                if (circleImageView != null) {
                    circleImageView.setImageResource(android.R.color.transparent);
                }
                CircleImageView circleImageView2 = this.q;
                if (circleImageView2 != null) {
                    circleImageView2.setImageDrawable(O().getDefaultAvatar());
                }
            }
            this.s = (AutoResizeTextView) dialogA.findViewById(R.id.menu_path);
            UjetStyle ujetStyleO2 = O();
            AppCompatTextView appCompatTextView2 = this.s;
            if (appCompatTextView2 != null) {
                UjetViewStyler.styleSecondaryText(ujetStyleO2, appCompatTextView2);
                return dialogA;
            }
        }
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onPause() {
        super.onPause();
        InAppIvrCallPresenter inAppIvrCallPresenter = this.o;
        if (inAppIvrCallPresenter != null) {
            inAppIvrCallPresenter.j();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        InAppIvrCallPresenter inAppIvrCallPresenter = this.o;
        if (inAppIvrCallPresenter != null) {
            inAppIvrCallPresenter.f();
        }
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void u(String str) {
        AppCompatTextView appCompatTextView;
        if (isAdded() && (appCompatTextView = this.s) != null) {
            appCompatTextView.setText(str);
        }
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void v(String str) {
        AppCompatTextView appCompatTextView;
        if (isAdded() && (appCompatTextView = this.r) != null) {
            appCompatTextView.setText(str);
        }
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void z() {
        FragmentActivity activity = getActivity();
        if (activity != null && isAdded()) {
            activity.finish();
            int i = UjetCsatActivity.i;
            UjetCsatActivity.Companion.a(activity);
        }
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a(BiometricsVerification biometricsVerification) {
        Intrinsics.checkNotNullParameter(biometricsVerification, "biometricsVerification");
        Lazy lazy = SmartActionManager.a;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        SmartActionManager.a(biometricsVerification, parentFragmentManager, false);
    }

    @Override // co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a(String str) {
        if (isAdded()) {
            GraffitiChaining graffitiChainingFrom = Graffiti.INSTANCE.with(getActivity()).from(str);
            AppCompatImageView appCompatImageView = this.q;
            if (appCompatImageView == null) {
                return;
            }
            graffitiChainingFrom.into(appCompatImageView);
        }
    }
}
