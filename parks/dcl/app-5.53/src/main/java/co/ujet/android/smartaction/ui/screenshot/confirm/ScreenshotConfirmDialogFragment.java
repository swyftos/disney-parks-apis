package co.ujet.android.smartaction.ui.screenshot.confirm;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.Configuration;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.manager.SmartActionManager$delayReturnToUjet$1;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/screenshot/confirm/ScreenshotConfirmDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/screenshot/confirm/ScreenshotConfirmContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScreenshotConfirmDialogFragment extends BaseDialogFragment implements ScreenshotConfirmContract.View {
    public ScreenshotConfirmPresenter o;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/screenshot/confirm/ScreenshotConfirmDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public ScreenshotConfirmDialogFragment() {
    }

    public static final void b(ScreenshotConfirmDialogFragment screenshotConfirmDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(screenshotConfirmDialogFragment, "this$0");
        ScreenshotConfirmPresenter screenshotConfirmPresenter = screenshotConfirmDialogFragment.o;
        if (screenshotConfirmPresenter != null) {
            SmartActionManager.b("photo");
            if (screenshotConfirmPresenter.a.isActive()) {
                screenshotConfirmPresenter.a.a(true);
            }
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        ScreenshotConfirmPresenter screenshotConfirmPresenter = this.o;
        if (screenshotConfirmPresenter != null) {
            SmartActionManager.b("photo");
            if (screenshotConfirmPresenter.a.isActive()) {
                screenshotConfirmPresenter.a.a(true);
            }
        }
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmContract.View
    public final void a(boolean z) {
        dismiss();
        if (z) {
            Lazy lazy = SmartActionManager.a;
            FragmentActivity activity = getActivity();
            Context applicationContext = activity != null ? activity.getApplicationContext() : null;
            if (applicationContext == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            LocalRepository localRepository = LocalRepository.getInstance(applicationContext, Configuration.Companion.a());
            Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
            localRepository.clearOngoingSmartAction();
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.o = new ScreenshotConfirmPresenter(this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_screenshot_confirm_full;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_screenshot_title);
        dialogBuilderImpl.f = dialogBuilderImpl.m.getResources().getString(R.string.ujet_screenshot_description);
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        ((ImageView) dialogA.findViewById(R.id.icon)).setColorFilter(O().getColorPrimary());
        final FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.take_screenshot_button);
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenshotConfirmDialogFragment.a(this.f$0, view);
            }
        });
        final FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.cancel_button);
        UjetStyle ujetStyleO2 = O();
        if (fancyButton2 != null) {
            UjetViewStyler.styleInvertedButton(ujetStyleO2, fancyButton2);
        }
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenshotConfirmDialogFragment.b(this.f$0, view);
            }
        });
        fancyButton2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmDialogFragment$onCreateDialog$2$2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                fancyButton2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                FancyButton fancyButton3 = fancyButton2;
                Intrinsics.checkNotNullExpressionValue(fancyButton3, "onGlobalLayout");
                FancyButton fancyButton4 = fancyButton;
                ViewGroup.LayoutParams layoutParams = fancyButton3.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = fancyButton4.getHeight();
                fancyButton3.setLayoutParams(layoutParams);
            }
        });
        return dialogA;
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.confirm.ScreenshotConfirmContract.View
    public final void r() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void a(ScreenshotConfirmDialogFragment screenshotConfirmDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(screenshotConfirmDialogFragment, "this$0");
        ScreenshotConfirmPresenter screenshotConfirmPresenter = screenshotConfirmDialogFragment.o;
        if (screenshotConfirmPresenter != null) {
            Lazy lazy = SmartActionManager.a;
            SmartActionType smartActionType = SmartActionType.SCREENSHOT_PREVIEW;
            Intrinsics.checkNotNullParameter(smartActionType, "smartActionType");
            LocalRepository localRepository = SmartActionManager.b;
            if (localRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository = null;
            }
            LocalRepository localRepository2 = SmartActionManager.b;
            if (localRepository2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("localRepository");
                localRepository2 = null;
            }
            localRepository.setOngoingSmartAction(localRepository2.getOngoingSmartActionId(), smartActionType, true);
            if (screenshotConfirmPresenter.a.isActive()) {
                screenshotConfirmPresenter.a.a(false);
                screenshotConfirmPresenter.a.r();
            }
            Timer timer = SmartActionManager.g;
            if (timer != null) {
                timer.cancel();
            }
            SmartActionManager.g = null;
            Timer timer2 = new Timer();
            SmartActionManager.g = timer2;
            timer2.schedule(new SmartActionManager$delayReturnToUjet$1(), 1000L);
        }
    }
}
