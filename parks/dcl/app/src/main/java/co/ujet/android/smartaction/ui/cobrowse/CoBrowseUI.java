package co.ujet.android.smartaction.ui.cobrowse;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import co.ujet.android.CoBrowseAlertProvider;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.common.BasicAlertDialogFragment;
import co.ujet.android.app.common.BasicAlertDialogFragmentKt;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.model.Communication;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatActionsMenuStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.IconStyle;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.smartaction.SmartActionListener;
import co.ujet.android.smartaction.helper.SmartActionHelper;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.ui.R;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.StyleUtil;
import com.google.android.material.button.MaterialButton;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/smartaction/ui/cobrowse/CoBrowseUI;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCoBrowseUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBrowseUI.kt\nco/ujet/android/smartaction/ui/cobrowse/CoBrowseUI\n+ 2 BasicAlertDialogFragment.kt\nco/ujet/android/app/common/BasicAlertDialogFragmentKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n136#2,14:366\n150#2,10:381\n136#2,14:391\n150#2,10:406\n136#2,14:416\n150#2,10:431\n136#2,14:441\n150#2,10:456\n136#2,14:466\n150#2,10:481\n136#2,14:491\n150#2,10:506\n1#3:380\n1#3:405\n1#3:430\n1#3:455\n1#3:480\n1#3:505\n*S KotlinDebug\n*F\n+ 1 CoBrowseUI.kt\nco/ujet/android/smartaction/ui/cobrowse/CoBrowseUI\n*L\n54#1:366,14\n54#1:381,10\n130#1:391,14\n130#1:406,10\n158#1:416,14\n158#1:431,10\n186#1:441,14\n186#1:456,10\n275#1:466,14\n275#1:481,10\n303#1:491,14\n303#1:506,10\n54#1:380\n130#1:405\n158#1:430\n186#1:455\n275#1:480\n303#1:505\n*E\n"})
public final class CoBrowseUI {
    public final Activity a;
    public final LocalRepository b;
    public final ApiManager c;
    public final Fragment d;
    public final Lazy e;
    public final Lazy f;
    public final CoBrowseAlertProvider g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"Lco/ujet/android/smartaction/ui/cobrowse/CoBrowseUI$Companion;", "", "", "TAG_CONFIRM_CO_BROWSE_REQUEST", "Ljava/lang/String;", "TAG_CO_BROWSE_ACTIVATION_REQUEST", "TAG_CO_BROWSE_FULL_DEVICE_REQUEST", "TAG_CO_BROWSE_REMOTE_CONTROL_REQUEST", "TAG_CO_BROWSE_REQUEST", "TAG_STOP_CO_BROWSE", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CommunicationType.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public CoBrowseUI(FragmentActivity activity, LocalRepository localRepository, ApiManager apiManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = activity;
        this.b = localRepository;
        this.c = apiManager;
        this.d = fragment;
        this.e = LazyKt.lazy(new Function0<Context>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$context$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Context invoke() {
                return this.a.a.getApplicationContext();
            }
        });
        this.f = LazyKt.lazy(new Function0<CoBrowseHandler>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$coBrowseHandler$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CoBrowseHandler invoke() {
                CoBrowseUI coBrowseUI = this.a;
                return new CoBrowseHandler(coBrowseUI, coBrowseUI.b, coBrowseUI.c);
            }
        });
        this.g = UjetInternal.getCobrowseAlertProvider();
    }

    public static final CoBrowseHandler a(CoBrowseUI coBrowseUI) {
        return (CoBrowseHandler) coBrowseUI.f.getValue();
    }

    public final void b(CommunicationType communicationType, View view, boolean z) {
        IconStyle cobrowseIcon;
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        a(communicationType, view, true);
        a(z);
        int iOrdinal = communicationType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return;
            }
            MaterialButton materialButton = view instanceof MaterialButton ? (MaterialButton) view : null;
            if (materialButton != null) {
                if (z) {
                    materialButton.setIconResource(R.drawable.ujet_ic_cobrowse_active_call);
                    UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
                    Context context = materialButton.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    ujetViewStyler.styleDangerButton(Injection.o(context), materialButton);
                    materialButton.setText(co.ujet.android.R.string.ujet_cobrowse_session_end_button_title);
                    return;
                }
                materialButton.setIconResource(R.drawable.ujet_ic_cobrowse_chat);
                UjetViewStyler ujetViewStyler2 = UjetViewStyler.INSTANCE;
                Context context2 = materialButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                ujetViewStyler2.styleSecondaryButton(Injection.o(context2), materialButton);
                materialButton.setText(co.ujet.android.R.string.ujet_cobrowse_session_initiate_button_title);
                return;
            }
            return;
        }
        LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
        if (linearLayout != null) {
            ImageView coBrowseIcon = (ImageView) linearLayout.findViewById(co.ujet.android.R.id.cobrowse_icon);
            TextView textView = (TextView) linearLayout.findViewById(co.ujet.android.R.id.cobrowse_text);
            if (z) {
                if (coBrowseIcon != null) {
                    Intrinsics.checkNotNullExpressionValue(coBrowseIcon, "coBrowseIcon");
                    coBrowseIcon.setImageResource(co.ujet.android.R.drawable.ujet_ic_cobrowse);
                    coBrowseIcon.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(coBrowseIcon.getContext(), R.color.ujet_danger)));
                }
                textView.setText(textView.getContext().getString(co.ujet.android.R.string.ujet_cobrowse_session_end_alert_title));
                textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.ujet_danger));
                linearLayout.setContentDescription(linearLayout.getContext().getString(co.ujet.android.R.string.ujet_cobrowse_session_end_alert_title));
                return;
            }
            UjetStylesOptions ujetStylesOptions = Configuration.Companion.a().v;
            ChatActionsMenuStyle chatActionsMenuStyle = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getChatActionsMenuStyle();
            StyleUtil styleUtil = StyleUtil.INSTANCE;
            Context context3 = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            int drawableResIdByName = styleUtil.getDrawableResIdByName(context3, (chatActionsMenuStyle == null || (cobrowseIcon = chatActionsMenuStyle.getCobrowseIcon()) == null) ? null : cobrowseIcon.getIcon());
            if (coBrowseIcon != null) {
                Intrinsics.checkNotNullExpressionValue(coBrowseIcon, "coBrowseIcon");
                if (drawableResIdByName == 0) {
                    drawableResIdByName = co.ujet.android.R.drawable.ujet_ic_cobrowse;
                }
                coBrowseIcon.setImageResource(drawableResIdByName);
                coBrowseIcon.setImageTintList(null);
            }
            textView.setText(textView.getContext().getString(co.ujet.android.R.string.ujet_cobrowse_session_initiate_button_title));
            Context context4 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "context");
            UjetStyle ujetStyleO = Injection.o(context4);
            Intrinsics.checkNotNullExpressionValue(textView, "this");
            UjetViewStyler.stylePrimaryText(ujetStyleO, textView);
            linearLayout.setContentDescription(linearLayout.getContext().getString(co.ujet.android.R.string.ujet_cobrowse_session_initiate_button_title));
        }
    }

    public final void c() {
        if (this.d.isAdded()) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    CoBrowseUI.c(this.f$0);
                }
            });
        }
    }

    public final void d() {
        if (this.d.isAdded()) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    CoBrowseUI.d(this.f$0);
                }
            });
        }
    }

    public final void e() {
        if (this.d.isAdded()) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CoBrowseUI.e(this.f$0);
                }
            });
        }
    }

    public final void f() {
        if (this.d.isAdded()) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CoBrowseUI.f(this.f$0);
                }
            });
        }
    }

    public final void g() {
        if (this.d.isAdded()) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CoBrowseUI.g(this.f$0);
                }
            });
        }
    }

    public static final void a(CoBrowseUI coBrowseUI, boolean z) {
        if (z) {
            CoBrowseHandler coBrowseHandler = (CoBrowseHandler) coBrowseUI.f.getValue();
            Activity activity = coBrowseUI.a;
            coBrowseHandler.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Communication communicationA = coBrowseHandler.a(SmartActionManager.r);
            if (communicationA != null) {
                coBrowseHandler.a(activity, communicationA, "agent");
            }
        }
        CoBrowseHandler coBrowseHandler2 = (CoBrowseHandler) coBrowseUI.f.getValue();
        coBrowseHandler2.getClass();
        SmartActionHelper.a(coBrowseHandler2.c, coBrowseHandler2.b, "cobrowse", z ? "finished" : "canceled");
        coBrowseHandler2.b.clearOngoingSmartAction();
    }

    public static final void c(final CoBrowseUI this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a("showCoBrowseSessionActivationRequestDialog")) {
            CoBrowseAlertProvider coBrowseAlertProvider = this$0.g;
            if (coBrowseAlertProvider != null) {
                coBrowseAlertProvider.showCoBrowseSessionActivationRequestDialog(this$0.a, new Function1<DialogFragment, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionActivationRequest$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DialogFragment dialogFragment) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Intrinsics.checkNotNullParameter(dialogFragment2, "dialogFragment");
                        FragmentManager childFragmentManager = this.a.d.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
                        BasicAlertDialogFragmentKt.a(dialogFragment2, childFragmentManager, "TAG_CO_BROWSE_ACTIVATION_REQUEST");
                        return Unit.INSTANCE;
                    }
                }, new Function1<Boolean, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionActivationRequest$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        CoBrowseUI.a(this.a).getClass();
                        Cobrowse.INSTANCE.grantActivateSessionRequest(zBooleanValue);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
        String string = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_title);
        String string2 = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…on_request_alert_message)");
        BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string, string2, this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_button_allow), this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_button_deny), 1);
        final FragmentManager childFragmentManager = this$0.d.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragment = this$0.d;
        if (childFragmentManager.findFragmentByTag("TAG_CO_BROWSE_ACTIVATION_REQUEST") != null) {
            return;
        }
        final String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        Bundle arguments = basicAlertDialogFragmentA.getArguments();
        if (arguments != null) {
            arguments.putString("ARG_REQUEST_KEY", string3);
        } else {
            arguments = null;
        }
        basicAlertDialogFragmentA.setArguments(arguments);
        childFragmentManager.setFragmentResultListener(string3, fragment, new FragmentResultListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionActivationRequest$lambda$5$$inlined$showUniqueNow$default$1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle resultBundle) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
                childFragmentManager.clearFragmentResultListener(string3);
                BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                int iOrdinal = BasicAlertDialogFragment.Companion.a(resultBundle).ordinal();
                boolean z = true;
                if (iOrdinal == 1) {
                    CoBrowseUI.a(this$0).getClass();
                } else {
                    if (iOrdinal != 2) {
                        return;
                    }
                    CoBrowseUI.a(this$0).getClass();
                    z = false;
                }
                Cobrowse.INSTANCE.grantActivateSessionRequest(z);
            }
        });
        basicAlertDialogFragmentA.showNow(childFragmentManager, "TAG_CO_BROWSE_ACTIVATION_REQUEST");
    }

    public static final void d(final CoBrowseUI this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a("showCoBrowseSessionFullDeviceRequestDialog")) {
            CoBrowseAlertProvider coBrowseAlertProvider = this$0.g;
            if (coBrowseAlertProvider != null) {
                coBrowseAlertProvider.showCoBrowseSessionFullDeviceRequestDialog(this$0.a, new Function1<DialogFragment, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionFullDeviceRequest$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DialogFragment dialogFragment) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Intrinsics.checkNotNullParameter(dialogFragment2, "dialogFragment");
                        FragmentManager childFragmentManager = this.a.d.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
                        BasicAlertDialogFragmentKt.a(dialogFragment2, childFragmentManager, "TAG_CO_BROWSE_FULL_DEVICE_REQUEST");
                        return Unit.INSTANCE;
                    }
                }, new Function1<Boolean, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionFullDeviceRequest$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        CoBrowseUI.a(this.a).getClass();
                        Cobrowse.INSTANCE.grantFullDeviceRequest(zBooleanValue);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
        String string = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_screen_share_request_alert_title);
        String string2 = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_screen_share_request_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…re_request_alert_message)");
        BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string, string2, this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_screen_share_request_alert_button_allow), this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_screen_share_request_alert_button_deny), 1);
        final FragmentManager childFragmentManager = this$0.d.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragment = this$0.d;
        if (childFragmentManager.findFragmentByTag("TAG_CO_BROWSE_FULL_DEVICE_REQUEST") != null) {
            return;
        }
        final String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        Bundle arguments = basicAlertDialogFragmentA.getArguments();
        if (arguments != null) {
            arguments.putString("ARG_REQUEST_KEY", string3);
        } else {
            arguments = null;
        }
        basicAlertDialogFragmentA.setArguments(arguments);
        childFragmentManager.setFragmentResultListener(string3, fragment, new FragmentResultListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionFullDeviceRequest$lambda$11$$inlined$showUniqueNow$default$1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle resultBundle) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
                childFragmentManager.clearFragmentResultListener(string3);
                BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                int iOrdinal = BasicAlertDialogFragment.Companion.a(resultBundle).ordinal();
                boolean z = true;
                if (iOrdinal == 1) {
                    CoBrowseUI.a(this$0).getClass();
                } else {
                    if (iOrdinal != 2) {
                        return;
                    }
                    CoBrowseUI.a(this$0).getClass();
                    z = false;
                }
                Cobrowse.INSTANCE.grantFullDeviceRequest(z);
            }
        });
        basicAlertDialogFragmentA.showNow(childFragmentManager, "TAG_CO_BROWSE_FULL_DEVICE_REQUEST");
    }

    public static final void e(final CoBrowseUI this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a("showCoBrowseSessionRemoteControlRequestDialog")) {
            CoBrowseAlertProvider coBrowseAlertProvider = this$0.g;
            if (coBrowseAlertProvider != null) {
                coBrowseAlertProvider.showCoBrowseSessionRemoteControlRequestDialog(this$0.a, new Function1<DialogFragment, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionRemoteControlRequest$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DialogFragment dialogFragment) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Intrinsics.checkNotNullParameter(dialogFragment2, "dialogFragment");
                        FragmentManager childFragmentManager = this.a.d.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
                        BasicAlertDialogFragmentKt.a(dialogFragment2, childFragmentManager, "TAG_CO_BROWSE_REMOTE_CONTROL_REQUEST");
                        return Unit.INSTANCE;
                    }
                }, new Function1<Boolean, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionRemoteControlRequest$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        CoBrowseUI.a(this.a).getClass();
                        Cobrowse.INSTANCE.grantRemoteControlRequest(zBooleanValue);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
        String string = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_remote_access_request_alert_title);
        String string2 = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_remote_access_request_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…ss_request_alert_message)");
        BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string, string2, this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_remote_access_request_alert_button_allow), this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_remote_access_request_alert_button_deny), 1);
        final FragmentManager childFragmentManager = this$0.d.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragment = this$0.d;
        if (childFragmentManager.findFragmentByTag("TAG_CO_BROWSE_REMOTE_CONTROL_REQUEST") != null) {
            return;
        }
        final String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        Bundle arguments = basicAlertDialogFragmentA.getArguments();
        if (arguments != null) {
            arguments.putString("ARG_REQUEST_KEY", string3);
        } else {
            arguments = null;
        }
        basicAlertDialogFragmentA.setArguments(arguments);
        childFragmentManager.setFragmentResultListener(string3, fragment, new FragmentResultListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseSessionRemoteControlRequest$lambda$8$$inlined$showUniqueNow$default$1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle resultBundle) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
                childFragmentManager.clearFragmentResultListener(string3);
                BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                int iOrdinal = BasicAlertDialogFragment.Companion.a(resultBundle).ordinal();
                boolean z = true;
                if (iOrdinal == 1) {
                    CoBrowseUI.a(this$0).getClass();
                } else {
                    if (iOrdinal != 2) {
                        return;
                    }
                    CoBrowseUI.a(this$0).getClass();
                    z = false;
                }
                Cobrowse.INSTANCE.grantRemoteControlRequest(z);
            }
        });
        basicAlertDialogFragmentA.showNow(childFragmentManager, "TAG_CO_BROWSE_REMOTE_CONTROL_REQUEST");
    }

    public static final void f(final CoBrowseUI this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a("showStopCoBrowseConfirmationDialog")) {
            CoBrowseAlertProvider coBrowseAlertProvider = this$0.g;
            if (coBrowseAlertProvider != null) {
                coBrowseAlertProvider.showStopCoBrowseConfirmationDialog(this$0.a, new Function1<DialogFragment, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showStopCoBrowseConfirmation$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DialogFragment dialogFragment) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Intrinsics.checkNotNullParameter(dialogFragment2, "dialogFragment");
                        FragmentManager childFragmentManager = this.a.d.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
                        BasicAlertDialogFragmentKt.a(dialogFragment2, childFragmentManager, "TAG_STOP_CO_BROWSE");
                        return Unit.INSTANCE;
                    }
                }, new Function1<Boolean, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showStopCoBrowseConfirmation$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        if (bool.booleanValue()) {
                            CoBrowseUI.a(this.a).a();
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
        String string = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_end_alert_title);
        String string2 = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_end_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…ession_end_alert_message)");
        BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string, string2, this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_end_alert_button_yes), this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_end_alert_button_no), 33);
        final FragmentManager childFragmentManager = this$0.d.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragment = this$0.d;
        if (childFragmentManager.findFragmentByTag("TAG_STOP_CO_BROWSE") != null) {
            return;
        }
        final String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        Bundle arguments = basicAlertDialogFragmentA.getArguments();
        if (arguments != null) {
            arguments.putString("ARG_REQUEST_KEY", string3);
        } else {
            arguments = null;
        }
        basicAlertDialogFragmentA.setArguments(arguments);
        childFragmentManager.setFragmentResultListener(string3, fragment, new FragmentResultListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showStopCoBrowseConfirmation$lambda$21$$inlined$showUniqueNow$default$1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle resultBundle) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
                childFragmentManager.clearFragmentResultListener(string3);
                BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                if (BasicAlertDialogFragment.Companion.a(resultBundle).ordinal() != 1) {
                    return;
                }
                CoBrowseUI.a(this$0).a();
            }
        });
        basicAlertDialogFragmentA.showNow(childFragmentManager, "TAG_STOP_CO_BROWSE");
    }

    public static final void g(final CoBrowseUI this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a("showCoBrowseSessionActivationRequestDialog")) {
            CoBrowseAlertProvider coBrowseAlertProvider = this$0.g;
            if (coBrowseAlertProvider != null) {
                coBrowseAlertProvider.showCoBrowseSessionActivationRequestDialog(this$0.a, new Function1<DialogFragment, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$startAgentInitiatedAction$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DialogFragment dialogFragment) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Intrinsics.checkNotNullParameter(dialogFragment2, "dialogFragment");
                        FragmentManager childFragmentManager = this.a.d.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
                        BasicAlertDialogFragmentKt.a(dialogFragment2, childFragmentManager, "FRAGMENT_REQUEST_COBROWSE");
                        return Unit.INSTANCE;
                    }
                }, new Function1<Boolean, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$startAgentInitiatedAction$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        CoBrowseUI.a(this.a, bool.booleanValue());
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
        String string = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_title);
        String string2 = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…on_request_alert_message)");
        BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string, string2, this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_button_allow), this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_request_alert_button_deny), 1);
        final FragmentManager childFragmentManager = this$0.d.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragment = this$0.d;
        if (childFragmentManager.findFragmentByTag("FRAGMENT_REQUEST_COBROWSE") != null) {
            return;
        }
        final String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        Bundle arguments = basicAlertDialogFragmentA.getArguments();
        if (arguments != null) {
            arguments.putString("ARG_REQUEST_KEY", string3);
        } else {
            arguments = null;
        }
        basicAlertDialogFragmentA.setArguments(arguments);
        childFragmentManager.setFragmentResultListener(string3, fragment, new FragmentResultListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$startAgentInitiatedAction$lambda$2$$inlined$showUniqueNow$default$1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle resultBundle) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
                childFragmentManager.clearFragmentResultListener(string3);
                BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                int iOrdinal = BasicAlertDialogFragment.Companion.a(resultBundle).ordinal();
                if (iOrdinal == 1) {
                    CoBrowseUI.a(this$0, true);
                } else {
                    if (iOrdinal != 2) {
                        return;
                    }
                    CoBrowseUI.a(this$0, false);
                }
            }
        });
        basicAlertDialogFragmentA.showNow(childFragmentManager, "FRAGMENT_REQUEST_COBROWSE");
    }

    public final void b() {
        if (this.d.isAdded()) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CoBrowseUI.b(this.f$0);
                }
            });
        }
    }

    public static final void b(final CoBrowseUI this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a("showCoBrowseConfirmationDialog")) {
            CoBrowseAlertProvider coBrowseAlertProvider = this$0.g;
            if (coBrowseAlertProvider != null) {
                coBrowseAlertProvider.showCoBrowseConfirmationDialog(this$0.a, new Function1<DialogFragment, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseConfirmation$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(DialogFragment dialogFragment) {
                        DialogFragment dialogFragment2 = dialogFragment;
                        Intrinsics.checkNotNullParameter(dialogFragment2, "dialogFragment");
                        FragmentManager childFragmentManager = this.a.d.getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
                        BasicAlertDialogFragmentKt.a(dialogFragment2, childFragmentManager, "TAG_CONFIRM_CO_BROWSE_REQUEST");
                        return Unit.INSTANCE;
                    }
                }, new Function1<Boolean, Unit>() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseConfirmation$1$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        if (bool.booleanValue()) {
                            CoBrowseHandler coBrowseHandlerA = CoBrowseUI.a(this.a);
                            Activity activity = this.a.a;
                            coBrowseHandlerA.getClass();
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            CommunicationType communicationType = SmartActionManager.r;
                            if (communicationType == CommunicationType.Chat) {
                                Intrinsics.checkNotNullParameter("cobrowseRequestedFromEndUser", "message");
                                SmartActionListener smartActionListener = SmartActionManager.e;
                                if (smartActionListener != null) {
                                    smartActionListener.a("cobrowseRequestedFromEndUser");
                                }
                            }
                            Communication communicationA = coBrowseHandlerA.a(communicationType);
                            if (communicationA != null) {
                                coBrowseHandlerA.a(activity, communicationA, "end_user");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        BasicAlertDialogFragment.Companion companion = BasicAlertDialogFragment.a;
        String string = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_initiate_alert_title);
        String string2 = this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_initiate_alert_message);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…n_initiate_alert_message)");
        BasicAlertDialogFragment basicAlertDialogFragmentA = BasicAlertDialogFragment.Companion.a(string, string2, this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_initiate_alert_button_yes), this$0.a().getString(co.ujet.android.R.string.ujet_cobrowse_session_initiate_alert_button_no), 33);
        final FragmentManager childFragmentManager = this$0.d.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        Fragment fragment = this$0.d;
        if (childFragmentManager.findFragmentByTag("TAG_CONFIRM_CO_BROWSE_REQUEST") != null) {
            return;
        }
        final String string3 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "randomUUID().toString()");
        Bundle arguments = basicAlertDialogFragmentA.getArguments();
        if (arguments != null) {
            arguments.putString("ARG_REQUEST_KEY", string3);
        } else {
            arguments = null;
        }
        basicAlertDialogFragmentA.setArguments(arguments);
        childFragmentManager.setFragmentResultListener(string3, fragment, new FragmentResultListener() { // from class: co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI$showCoBrowseConfirmation$lambda$19$$inlined$showUniqueNow$default$1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle resultBundle) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(resultBundle, "resultBundle");
                childFragmentManager.clearFragmentResultListener(string3);
                BasicAlertDialogFragment.Companion companion2 = BasicAlertDialogFragment.a;
                if (BasicAlertDialogFragment.Companion.a(resultBundle).ordinal() != 1) {
                    return;
                }
                CoBrowseHandler coBrowseHandlerA = CoBrowseUI.a(this$0);
                Activity activity = this$0.a;
                coBrowseHandlerA.getClass();
                Intrinsics.checkNotNullParameter(activity, "activity");
                CommunicationType communicationType = SmartActionManager.r;
                if (communicationType == CommunicationType.Chat) {
                    Intrinsics.checkNotNullParameter("cobrowseRequestedFromEndUser", "message");
                    SmartActionListener smartActionListener = SmartActionManager.e;
                    if (smartActionListener != null) {
                        smartActionListener.a("cobrowseRequestedFromEndUser");
                    }
                }
                Communication communicationA = coBrowseHandlerA.a(communicationType);
                if (communicationA == null) {
                    return;
                }
                coBrowseHandlerA.a(activity, communicationA, "end_user");
            }
        });
        basicAlertDialogFragmentA.showNow(childFragmentManager, "TAG_CONFIRM_CO_BROWSE_REQUEST");
    }

    public final Context a() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-context>(...)");
        return (Context) value;
    }

    public final boolean a(String str) {
        CoBrowseAlertProvider coBrowseAlertProvider = this.g;
        Class<?> cls = coBrowseAlertProvider != null ? coBrowseAlertProvider.getClass() : null;
        if (cls == null) {
            return false;
        }
        try {
            cls.getDeclaredMethod(str, Context.class, Function1.class, Function1.class);
            return true;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void a(CommunicationType communicationType, View view, boolean z) {
        View view2;
        int iOrdinal = communicationType.ordinal();
        if (iOrdinal == 0) {
            view2 = view instanceof LinearLayout ? (LinearLayout) view : null;
            if (view2 == null) {
                return;
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            view2 = view instanceof MaterialButton ? (MaterialButton) view : null;
            if (view2 == null) {
                return;
            }
        }
        view2.setEnabled(z);
    }

    public static void a(CommunicationType communicationType, View view) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        a(communicationType, view, false);
    }

    public final void a(boolean z) {
        if (Configuration.Companion.a().x) {
            return;
        }
        UjetStyle ujetStyleO = Injection.o(a());
        Window window = this.a.getWindow();
        if (window == null) {
            return;
        }
        window.setStatusBarColor(z ? ujetStyleO.getColorDanger() : ujetStyleO.getColorPrimary());
    }
}
