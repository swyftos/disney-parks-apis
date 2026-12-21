package co.ujet.android.smartaction.ui.video.preview;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.extensions.BaseDialogeBuilderExtensionsKt;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.routers.SmartActionRouter;
import co.ujet.android.smartaction.ui.video.source.VideoSourceDialogFragment;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/smartaction/ui/video/preview/VideoPreviewDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/smartaction/ui/video/preview/VideoPreviewContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoPreviewDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPreviewDialogFragment.kt\nco/ujet/android/smartaction/ui/video/preview/VideoPreviewDialogFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,157:1\n329#2,4:158\n329#2,4:162\n329#2,4:166\n315#2:170\n329#2,4:171\n316#2:175\n*S KotlinDebug\n*F\n+ 1 VideoPreviewDialogFragment.kt\nco/ujet/android/smartaction/ui/video/preview/VideoPreviewDialogFragment\n*L\n58#1:158,4\n74#1:162,4\n92#1:166,4\n96#1:170\n96#1:171,4\n96#1:175\n*E\n"})
public final class VideoPreviewDialogFragment extends BaseDialogFragment implements VideoPreviewContract.View {
    public VideoPreviewPresenter o;
    public ImageView p;
    public FancyButton q;
    public ImageButton r;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/video/preview/VideoPreviewDialogFragment$Companion;", "", "", "TAG", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Keep
    public VideoPreviewDialogFragment() {
    }

    public static final void b(VideoPreviewDialogFragment videoPreviewDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(videoPreviewDialogFragment, "this$0");
        VideoPreviewPresenter videoPreviewPresenter = videoPreviewDialogFragment.o;
        if (videoPreviewPresenter != null) {
            videoPreviewPresenter.a();
            if (videoPreviewPresenter.b.isActive()) {
                videoPreviewPresenter.b.D1();
            }
        }
    }

    public static final void c(VideoPreviewDialogFragment videoPreviewDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(videoPreviewDialogFragment, "this$0");
        VideoPreviewPresenter videoPreviewPresenter = videoPreviewDialogFragment.o;
        if (videoPreviewPresenter != null) {
            UploadRepository uploadRepository = videoPreviewPresenter.a;
            if (uploadRepository != null) {
                List<MediaFile> listListOf = CollectionsKt.listOf(videoPreviewPresenter.c);
                MediaFile.Status status = MediaFile.Status.Pending;
                Intrinsics.checkNotNullParameter(listListOf, "targetMedias");
                uploadRepository.c();
                for (MediaFile mediaFile : listListOf) {
                    if (mediaFile != null) {
                        mediaFile.setStatus(status);
                    }
                }
                uploadRepository.d();
            }
            Lazy lazy = SmartActionManager.a;
            SmartActionResultsDelegate.a(MediaFile.Type.Video, false, (PsaPresenter) SmartActionManager.f);
            if (videoPreviewPresenter.b.isActive()) {
                videoPreviewPresenter.b.a();
            }
        }
    }

    public static final void d(VideoPreviewDialogFragment videoPreviewDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(videoPreviewDialogFragment, "this$0");
        VideoPreviewPresenter videoPreviewPresenter = videoPreviewDialogFragment.o;
        if (videoPreviewPresenter != null) {
            SmartActionManager.b("video");
            videoPreviewPresenter.a();
            SmartActionManager.k();
            if (videoPreviewPresenter.b.isActive()) {
                videoPreviewPresenter.b.a();
            }
        }
    }

    @Override // co.ujet.android.smartaction.ui.video.preview.VideoPreviewContract.View
    public final void D1() {
        VideoSourceDialogFragment videoSourceDialogFragment = new VideoSourceDialogFragment();
        FragmentManager fragmentManager = getFragmentManager();
        if (!isAdded() || fragmentManager == null) {
            return;
        }
        dismissAllowingStateLoss();
        fragmentManager.beginTransaction().add(videoSourceDialogFragment, "VideoSourceDialogFragment").commitAllowingStateLoss();
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        VideoPreviewPresenter videoPreviewPresenter = this.o;
        if (videoPreviewPresenter != null) {
            SmartActionManager.b("video");
            videoPreviewPresenter.a();
            SmartActionManager.k();
            if (videoPreviewPresenter.b.isActive()) {
                videoPreviewPresenter.b.a();
            }
        }
    }

    @Override // co.ujet.android.smartaction.ui.video.preview.VideoPreviewContract.View
    public final void N() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        FancyButton fancyButton = this.q;
        if (fancyButton != null) {
            fancyButton.setText(activity.getString(R.string.ujet_common_cancel));
        }
        FancyButton fancyButton2 = this.q;
        if (fancyButton2 != null) {
            fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPreviewDialogFragment.d(this.f$0, view);
                }
            });
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        dismiss();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SmartActionRouter.a(activity);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            dismiss();
        } else {
            this.o = new VideoPreviewPresenter(UjetInternal.getCurrentUploadRepository(activity), this);
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_video_preview;
        dialogBuilderImpl.e = dialogBuilderImpl.m.getResources().getString(R.string.ujet_video_title);
        dialogBuilderImpl.f = dialogBuilderImpl.m.getResources().getString(R.string.ujet_video_preview_description);
        FragmentActivity activity = getActivity();
        dialogBuilderImpl.d = activity == null ? 0 : (int) ((DesignUtil.getDisplayMetrics(activity).heightPixels - ((int) getResources().getDimension(co.ujet.android.ui.R.dimen.ujet_dialog_top_margin))) / 1.0f);
        dialogBuilderImpl.g = 17;
        Dialog dialogA = BaseDialogeBuilderExtensionsKt.a(dialogBuilderImpl.a(false), getContext()).a();
        ImageButton imageButton = (ImageButton) dialogA.findViewById(R.id.cancel_button);
        FancyButton fancyButton = null;
        if (imageButton != null) {
            imageButton.setContentDescription(getString(R.string.ujet_email_attachments_remove_alert_message));
            ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
            Context context = imageButton.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
                ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                imageButton.setLayoutParams(marginLayoutParams);
            }
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPreviewDialogFragment.a(this.f$0, view);
                }
            });
        } else {
            imageButton = null;
        }
        this.r = imageButton;
        this.p = (ImageView) dialogA.findViewById(R.id.video_preview);
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.select_again);
        UjetStyle ujetStyleO = O();
        if (fancyButton2 != null) {
            UjetViewStyler.styleInvertedButton(ujetStyleO, fancyButton2);
        }
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPreviewDialogFragment.b(this.f$0, view);
            }
        });
        FancyButton fancyButton3 = (FancyButton) dialogA.findViewById(R.id.send);
        if (fancyButton3 != null) {
            UjetViewStyler.stylePrimaryButton(O(), fancyButton3);
            fancyButton = fancyButton3;
        }
        this.q = fancyButton;
        if (fancyButton != null) {
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.smartaction.ui.video.preview.VideoPreviewDialogFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPreviewDialogFragment.c(this.f$0, view);
                }
            });
        }
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil2 = ResizeTextAccessibilityUtil.INSTANCE;
        Context context2 = dialogA.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "dialog.context");
        if (!resizeTextAccessibilityUtil2.isLargeTextAccessibilityEnabled(context2) || !Degrees.a(Degrees.a(getContext()))) {
            return dialogA;
        }
        RelativeLayout relativeLayout = (RelativeLayout) dialogA.findViewById(R.id.video_preview_container);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "onCreateDialog$lambda$7");
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        Context context3 = relativeLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        marginLayoutParams2.bottomMargin = (int) DesignUtil.dpToPx(context3, 10);
        relativeLayout.setLayoutParams(marginLayoutParams2);
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p = null;
        this.q = null;
        this.r = null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        VideoPreviewPresenter videoPreviewPresenter = this.o;
        if (videoPreviewPresenter != null) {
            videoPreviewPresenter.b();
        }
        if (Degrees.a(Degrees.a(getContext()))) {
            ImageButton imageButton = this.r;
            if (imageButton != null) {
                ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.rightMargin = 0;
                imageButton.setLayoutParams(marginLayoutParams);
                ViewGroup.LayoutParams layoutParams2 = imageButton.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams3.removeRule(21);
                layoutParams3.removeRule(11);
                layoutParams3.addRule(19, R.id.video_preview);
                imageButton.setLayoutParams(layoutParams2);
            }
            ImageView imageView = this.p;
            if (imageView == null) {
                return;
            }
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    public static final void a(VideoPreviewDialogFragment videoPreviewDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(videoPreviewDialogFragment, "this$0");
        VideoPreviewPresenter videoPreviewPresenter = videoPreviewDialogFragment.o;
        if (videoPreviewPresenter != null) {
            videoPreviewPresenter.a();
            if (videoPreviewPresenter.b.isActive()) {
                videoPreviewPresenter.b.c(null, null);
                videoPreviewPresenter.b.N();
            }
        }
    }

    @Override // co.ujet.android.smartaction.ui.video.preview.VideoPreviewContract.View
    public final void c(String str, String str2) {
        if (str == null || str.length() == 0) {
            ImageButton imageButton = this.r;
            if (imageButton != null) {
                imageButton.setVisibility(8);
            }
            ImageView imageView = this.p;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        ImageButton imageButton2 = this.r;
        if (imageButton2 != null) {
            imageButton2.setVisibility(0);
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ImageView imageView3 = this.p;
        if (imageView3 != null) {
            imageView3.setContentDescription(str2);
        }
        ImageView imageView4 = this.p;
        if (imageView4 != null) {
            imageView4.setImageDrawable(new BitmapDrawable(getResources(), str));
        }
    }
}
