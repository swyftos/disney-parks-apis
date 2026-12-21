package co.ujet.android.smartaction.ui.screenshot.preview;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.call.inappivr.incall.InAppIvrCallDialogFragment;
import co.ujet.android.app.call.incall.InCallFragment;
import co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment;
import co.ujet.android.app.chat.ChatFragment;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.manager.SmartActionManager$delayReturnToUjet$1;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import java.util.List;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScreenshotPreviewDialogFragment extends BaseDialogFragment implements ScreenshotPreviewContract.View {
    public ScreenshotPreviewPresenter o;
    public ImageView p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public ScreenshotPreviewDialogFragment() {
    }

    public static final void b(ScreenshotPreviewDialogFragment screenshotPreviewDialogFragment, View view) throws Throwable {
        Intrinsics.checkNotNullParameter(screenshotPreviewDialogFragment, "this$0");
        ScreenshotPreviewPresenter screenshotPreviewPresenter = screenshotPreviewDialogFragment.o;
        if (screenshotPreviewPresenter != null) {
            if (screenshotPreviewPresenter.d) {
                Logger.b("Already sent a screenshot", new Object[0]);
                return;
            }
            screenshotPreviewPresenter.d = true;
            Bitmap bitmap = screenshotPreviewPresenter.c;
            if (bitmap == null) {
                Logger.f("Can't send empty screenshot", new Object[0]);
                SmartActionManager.b("photo");
                screenshotPreviewPresenter.c();
                return;
            }
            UploadRepository uploadRepository = screenshotPreviewPresenter.a;
            if (uploadRepository != null) {
                List listListOf = CollectionsKt.listOf(new MediaFile.Status[]{MediaFile.Status.Selected, MediaFile.Status.Pending});
                MediaFile.Type type = MediaFile.Type.Photo;
                uploadRepository.c();
                if (4 > uploadRepository.a(listListOf, type).size()) {
                    int iA = uploadRepository.a();
                    String strSaveTempImage = FileUtil.saveTempImage(uploadRepository.a.getCacheDir(), UploadRepository.a(iA), bitmap);
                    if (strSaveTempImage != null) {
                        uploadRepository.a(strSaveTempImage, null, iA, MediaFile.Type.Screenshot, 1, false);
                        return;
                    }
                }
                SmartActionManager.i();
            }
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        ScreenshotPreviewPresenter screenshotPreviewPresenter = this.o;
        if (screenshotPreviewPresenter != null) {
            SmartActionManager.b("photo");
            screenshotPreviewPresenter.c();
        }
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewContract.View
    public final Fragment N1() {
        for (Fragment fragment : getParentFragmentManager().getFragments()) {
            if ((fragment instanceof InCallFragment) || (fragment instanceof ChatFragment) || (fragment instanceof InAppIvrCallDialogFragment) || (fragment instanceof ScheduledCallDialogFragment)) {
                return fragment;
            }
        }
        return null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        dismiss();
        Lazy lazy = SmartActionManager.a;
        FragmentActivity activity = getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        Injection.j(applicationContext).clearOngoingSmartAction();
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewContract.View
    public final void j(boolean z) {
        ImageView imageView = this.p;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 4);
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewContract.View
    public final Fragment j1() {
        List fragments = getParentFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "parentFragmentManager.fragments");
        if (fragments.size() == 0) {
            return null;
        }
        return (Fragment) fragments.get(fragments.size() - 1);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.o = new ScreenshotPreviewPresenter(UjetInternal.getCurrentUploadRepository(context), this);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_screenshot_preview;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_screenshot_title);
        dialogBuilderImpl.f = dialogBuilderImpl.m.getResources().getString(R.string.ujet_screenshot_preview_description);
        FragmentActivity activity = getActivity();
        dialogBuilderImpl.d = activity == null ? 0 : (int) ((DesignUtil.getDisplayMetrics(activity).heightPixels - ((int) getResources().getDimension(co.ujet.android.ui.R.dimen.ujet_dialog_top_margin))) / 1.0f);
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.retake);
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.styleInvertedButton(ujetStyleO, fancyButton);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenshotPreviewDialogFragment.a(this.f$0, view);
            }
        });
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.send);
        UjetStyle ujetStyleO2 = O();
        if (fancyButton2 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO2, fancyButton2);
        }
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                ScreenshotPreviewDialogFragment.b(this.f$0, view);
            }
        });
        this.p = (ImageView) dialogA.findViewById(R.id.screenshot);
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroy() {
        if (this.o != null) {
            SmartActionManager.k = null;
        }
        super.onDestroy();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        ScreenshotPreviewPresenter screenshotPreviewPresenter = this.o;
        if (screenshotPreviewPresenter != null) {
            screenshotPreviewPresenter.d();
        }
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewContract.View
    public final void r() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void a(ScreenshotPreviewDialogFragment screenshotPreviewDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(screenshotPreviewDialogFragment, "this$0");
        ScreenshotPreviewPresenter screenshotPreviewPresenter = screenshotPreviewDialogFragment.o;
        if (screenshotPreviewPresenter != null) {
            if (screenshotPreviewPresenter.b.isActive()) {
                screenshotPreviewPresenter.b.r();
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

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewContract.View
    public final void a(Bitmap bitmap) {
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
