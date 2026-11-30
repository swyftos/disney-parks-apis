package com.disney.wdpro.mstemplate.ui.template;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.baidu.location.LocationConst;
import com.bumptech.glide.Glide;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.base.BaseActivity;
import com.disney.wdpro.mstemplate.bean.Template;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.mstemplate.bean.UserInfo;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageDesc;
import com.disney.wdpro.mstemplate.databinding.ActivityTemplatePreviewBinding;
import com.disney.wdpro.mstemplate.di.VideoTemplateNavigationEntriesProvider;
import com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog;
import com.disney.wdpro.mstemplate.dialog.ToastDialog;
import com.disney.wdpro.mstemplate.engine.EditorController;
import com.disney.wdpro.mstemplate.engine.EditorEngine;
import com.disney.wdpro.mstemplate.engine.EngineCallbackManager;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver;
import com.disney.wdpro.mstemplate.engine.util.WhiteList;
import com.disney.wdpro.mstemplate.listener.DownloadTemplateListener;
import com.disney.wdpro.mstemplate.manager.AppConfigManager;
import com.disney.wdpro.mstemplate.manager.VideoTemplateManager;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.disney.wdpro.mstemplate.utils.FormatExt;
import com.disney.wdpro.mstemplate.utils.IntentExtKt;
import com.disney.wdpro.mstemplate.utils.PermissionSettingExt;
import com.disney.wdpro.mstemplate.utils.TemplateAnalyticsUtils;
import com.disney.wdpro.mstemplate.view.DynamicSizingTextView;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.fort.andjni.JniLib0;
import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsStreamingContext;
import com.mobile.auth.gatewayauth.Constant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 s2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001sB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;H\u0014J\u0012\u0010<\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010=\u001a\u000209H\u0002J\b\u0010>\u001a\u000209H\u0017J\b\u0010?\u001a\u000209H\u0016J\b\u0010@\u001a\u000209H\u0002J\b\u0010A\u001a\u000209H\u0016J\u0012\u0010B\u001a\u00020\u001c2\b\u0010C\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010D\u001a\u000209H\u0002J\b\u0010E\u001a\u000209H\u0002J\b\u0010F\u001a\u000209H\u0014J\b\u0010G\u001a\u000209H\u0014J\b\u0010H\u001a\u000209H\u0002J\b\u0010I\u001a\u000209H\u0002J\b\u0010J\u001a\u000209H\u0014J\b\u0010K\u001a\u000209H\u0014J\u0018\u0010L\u001a\u0002092\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020&H\u0016J\u0018\u0010P\u001a\u0002092\u0006\u0010M\u001a\u00020N2\u0006\u0010Q\u001a\u00020$H\u0016J\u001a\u0010R\u001a\u0002092\u0006\u0010S\u001a\u00020\u001c2\b\u0010T\u001a\u0004\u0018\u00010\u001cH\u0002J\u000e\u0010U\u001a\b\u0012\u0004\u0012\u00020V0!H\u0002J\u0016\u0010W\u001a\u0002092\f\u0010X\u001a\b\u0012\u0004\u0012\u00020V0!H\u0002J\b\u0010Y\u001a\u000209H\u0002J\u0010\u0010Z\u001a\u00020$2\u0006\u0010[\u001a\u00020&H\u0002J-\u0010\\\u001a\u0002092\u0006\u0010]\u001a\u00020&2\u000e\u0010^\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0_2\u0006\u0010`\u001a\u00020aH\u0016¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u000209H\u0002J\"\u0010d\u001a\u0002092\u0006\u0010S\u001a\u00020\u001c2\b\u0010T\u001a\u0004\u0018\u00010\u001c2\u0006\u0010e\u001a\u00020$H\u0016J$\u0010f\u001a\u0002092\b\u0010g\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010h2\b\b\u0002\u0010j\u001a\u00020kJ$\u0010l\u001a\u0002092\b\u0010m\u001a\u0004\u0018\u00010n2\b\u0010o\u001a\u0004\u0018\u00010p2\b\u0010q\u001a\u0004\u0018\u00010pJ\b\u0010r\u001a\u000209H\u0002R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00060\u001ej\u0002`\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b3\u00104R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/template/TemplatePreviewActivity;", "Lcom/disney/wdpro/mstemplate/base/BaseActivity;", "Lcom/disney/wdpro/mstemplate/databinding/ActivityTemplatePreviewBinding;", "Landroidx/media3/exoplayer/analytics/AnalyticsListener;", "Lcom/disney/wdpro/mstemplate/listener/DownloadTemplateListener;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/mstemplate/di/VideoTemplateNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/mstemplate/di/VideoTemplateNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/mstemplate/di/VideoTemplateNavigationEntriesProvider;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "mTemplate", "Lcom/disney/wdpro/mstemplate/bean/Template;", "mTemplatePath", "", "mTemplateId", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "mClipList", "", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "mIsBack", "", "mInstallState", "", "mCallbackObserver", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "mPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "viewModel", "Lcom/disney/wdpro/mstemplate/ui/template/TemplatePreviewModel;", "getViewModel", "()Lcom/disney/wdpro/mstemplate/ui/template/TemplatePreviewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "lockedDrawable", "Landroid/graphics/drawable/Drawable;", "getLockedDrawable", "()Landroid/graphics/drawable/Drawable;", "lockedDrawable$delegate", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "initSDK", "initView", "backPressed", "initializePlayer", "initListener", "getFullDescription", "packageText", "showDownloadingDialog", "checkAndStartMaterial", "onPause", "onResume", "startPLayer", "stopPLayer", "onStop", "onDestroy", "onPlaybackStateChanged", "eventTime", "Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;", "state", "onIsPlayingChanged", "isPlaying", "startInstallAssets", "templatePath", "licPath", "getTemplateList", "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageDesc;", "showCutSize", "templateList", "updateClipList", "isInstallSuccess", "error", "onRequestPermissionsResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "doInitAfterAllPermissionsGranted", "onDownloadTemplateSuccess", "isTemplate", "updateViewHeightByDistanceToBottom", "referenceView", "Landroid/view/View;", "targetView", "durationMs", "", "adjustTvUserNameLockedConstraints", "constraintLayoutTagLocked", "Landroidx/constraintlayout/widget/ConstraintLayout;", "tvUserNameLocked", "Landroidx/appcompat/widget/AppCompatTextView;", "tvCreateNow", "updateCreateNowUI", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@UnstableApi
public final class TemplatePreviewActivity extends BaseActivity<ActivityTemplatePreviewBinding> implements AnalyticsListener, DownloadTemplateListener {
    public static final int TICKET_IN_PARKED_OPENED_PACKAGE = 3;
    public static final int TICKET_LINKED_IN_PARKED_NOT_OPEN_PACKAGE = 2;
    public static final int TICKET_LINKED_NOT_IN_PARK = 1;
    public static final int TICKET_NOT_LINK = 0;

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AnalyticsHelper analyticsHelper;
    private EngineCallbackObserver mCallbackObserver;
    private List<TemplateClip> mClipList;
    private boolean mIsBack;
    private ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    private ExoPlayer mPlayer;
    private Template mTemplate;
    private String mTemplatePath;

    @Inject
    public VideoTemplateNavigationEntriesProvider navigationEntriesProvider;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private StringBuilder mTemplateId = new StringBuilder();
    private int mInstallState = 1;

    /* JADX INFO: renamed from: lockedDrawable$delegate, reason: from kotlin metadata */
    private final Lazy lockedDrawable = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return TemplatePreviewActivity.lockedDrawable_delegate$lambda$0(this.f$0);
        }
    });

    public TemplatePreviewActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(TemplatePreviewModel.class), new Function0() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelStore mo3339invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final ViewModelProvider.Factory mo3339invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final CreationExtras mo3339invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.mo3339invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void adjustTvUserNameLockedConstraints$lambda$24(AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TemplatePreviewActivity templatePreviewActivity, ConstraintLayout constraintLayout) {
        try {
            ViewParent parent = appCompatTextView.getParent();
            if (!(parent instanceof ConstraintLayout) || appCompatTextView.getId() == -1 || appCompatTextView2.getId() == -1) {
                return;
            }
            int iIntValue = 0;
            try {
                Integer numValueOf = Integer.valueOf(appCompatTextView.getLineCount());
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            } catch (Exception unused) {
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone((ConstraintLayout) parent);
            if (iIntValue > 2) {
                constraintSet.clear(appCompatTextView.getId(), 3);
                constraintSet.connect(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 4);
            } else {
                constraintSet.connect(appCompatTextView.getId(), 3, appCompatTextView2.getId(), 3);
                constraintSet.connect(appCompatTextView.getId(), 4, appCompatTextView2.getId(), 4);
            }
            constraintSet.applyTo((ConstraintLayout) parent);
            updateViewHeightByDistanceToBottom$default(templatePreviewActivity, constraintLayout != null ? constraintLayout : appCompatTextView, templatePreviewActivity.getMBinding().bgTemplateInfo, 0L, 4, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkAndStartMaterial() {
        int i = this.mInstallState;
        if (i == 1) {
            showDownloadingDialog();
            return;
        }
        if (isInstallSuccess(i)) {
            IntentExtKt.startMaterialSelect(this, this.mTemplateId.toString(), this.mTemplate, this.mClipList);
            return;
        }
        String videoMaterialInstallationFailedText = getAcpUtils().getGlimmerVideoTemplate().getVideoMaterialInstallationFailedText();
        if (videoMaterialInstallationFailedText == null) {
            videoMaterialInstallationFailedText = getString(R.string.template_install_error);
            Intrinsics.checkNotNullExpressionValue(videoMaterialInstallationFailedText, "getString(...)");
        }
        new ToastDialog(this, 0, videoMaterialInstallationFailedText, 0, 0L, 26, null).show();
    }

    private final void doInitAfterAllPermissionsGranted() {
        getMBinding().tvCreateNow.performClick();
    }

    private final String getFullDescription(String packageText) {
        if (packageText == null || packageText.length() == 0) {
            return "";
        }
        Template template = this.mTemplate;
        if ((template != null ? template.getPackageName() : null) == null) {
            return packageText;
        }
        Template template2 = this.mTemplate;
        String packageName = template2 != null ? template2.getPackageName() : null;
        Intrinsics.checkNotNull(packageName);
        return StringsKt.replace$default(packageText, "%@", packageName, false, 4, (Object) null);
    }

    private final Drawable getLockedDrawable() {
        return (Drawable) this.lockedDrawable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MeicamNvsTemplateFootageDesc> getTemplateList() {
        return EditorController.INSTANCE.getTemplateFootageDescVideo(this.mTemplateId.toString());
    }

    private final TemplatePreviewModel getViewModel() {
        return (TemplatePreviewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initListener$lambda$9$lambda$6(TemplatePreviewActivity templatePreviewActivity, AppCompatImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        templatePreviewActivity.mIsBack = true;
        templatePreviewActivity.backPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initListener$lambda$9$lambda$7(TemplatePreviewActivity templatePreviewActivity, AppCompatTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper = templatePreviewActivity.getAnalyticsHelper();
        Template template = templatePreviewActivity.mTemplate;
        templateAnalyticsUtils.trackWithCTAClick(analyticsHelper, templateAnalyticsUtils.withCTAName(templateAnalyticsUtils.createTemplateStatusMap("locked_unbinded", template != null ? template.getDisplayName() : null), "learn_gift"));
        Template template2 = templatePreviewActivity.mTemplate;
        if (template2 != null && template2.getShowBindStatus() == 2) {
            Intent intent = templatePreviewActivity.getIntent();
            intent.putExtra(com.disney.wdpro.mstemplate.common.Constant.TEMPLATE_OPEN_GIFT, true);
            templatePreviewActivity.setResult(-1, intent);
            templatePreviewActivity.finish();
            return Unit.INSTANCE;
        }
        String str = "&notification=" + (NotificationManagerCompat.from(templatePreviewActivity).areNotificationsEnabled() ? "0" : "1");
        String bindingIntroPageURL = templatePreviewActivity.getAcpUtils().getGlimmerBinding().getBindingIntroPageURL();
        Template template3 = templatePreviewActivity.mTemplate;
        templatePreviewActivity.startActivity((Intent) templatePreviewActivity.getNavigationEntriesProvider().getHybridNavigationEntry(bindingIntroPageURL + "?bindstatus=" + (template3 != null ? Integer.valueOf(template3.getShowBindStatus()) : null) + str, false).getTarget());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initListener$lambda$9$lambda$8(TemplatePreviewActivity templatePreviewActivity, DynamicSizingTextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!templatePreviewActivity.isInstallSuccess(templatePreviewActivity.mInstallState)) {
            templatePreviewActivity.mInstallState = EditorController.INSTANCE.getAssetPackageStatus(templatePreviewActivity.mTemplateId, 13);
        }
        List<TemplateClip> list = templatePreviewActivity.mClipList;
        if ((list == null || list.isEmpty()) && templatePreviewActivity.isInstallSuccess(templatePreviewActivity.mInstallState)) {
            templatePreviewActivity.updateClipList();
        }
        List<TemplateClip> list2 = templatePreviewActivity.mClipList;
        if (list2 == null || list2.isEmpty()) {
            templatePreviewActivity.showDownloadingDialog();
            return Unit.INSTANCE;
        }
        Template template = templatePreviewActivity.mTemplate;
        if (template != null && !template.getUnlocked()) {
            TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
            AnalyticsHelper analyticsHelper = templatePreviewActivity.getAnalyticsHelper();
            Template template2 = templatePreviewActivity.mTemplate;
            templateAnalyticsUtils.trackWithCTAClick(analyticsHelper, templateAnalyticsUtils.withCTAName(templateAnalyticsUtils.createTemplateStatusMap("locked_unbinded", template2 != null ? template2.getDisplayName() : null), "start_to_make_video"));
            return Unit.INSTANCE;
        }
        if (!ExtendedKt.hasMediaPermission(templatePreviewActivity)) {
            ExtendedKt.requestMediaPermission(templatePreviewActivity);
            return Unit.INSTANCE;
        }
        TemplateAnalyticsUtils templateAnalyticsUtils2 = TemplateAnalyticsUtils.INSTANCE;
        AnalyticsHelper analyticsHelper2 = templatePreviewActivity.getAnalyticsHelper();
        Template template3 = templatePreviewActivity.mTemplate;
        templateAnalyticsUtils2.trackWithCTAClick(analyticsHelper2, templateAnalyticsUtils2.withCTAName(templateAnalyticsUtils2.createTemplateStatusMap("unlocked", template3 != null ? template3.getDisplayName() : null), "start_to_make_video"));
        templatePreviewActivity.checkAndStartMaterial();
        return Unit.INSTANCE;
    }

    private final void initSDK() {
        if (WhiteList.INSTANCE.isNeedSetMaxIconReaderWhiteList()) {
            NvsStreamingContext.setMaxIconReader(2);
        }
        NvsStreamingContext.setMaxReaderCount(8);
        NvsStreamingContext.setMaxImageReaderCount(6);
        if (EditorEngine.INSTANCE.init(AppConfigManager.INSTANCE.getLicPath())) {
            EngineCallbackManager.INSTANCE.init();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4$lambda$2(TemplatePreviewActivity templatePreviewActivity) {
        templatePreviewActivity.getMBinding().getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(templatePreviewActivity.mOnGlobalLayoutListener);
        templatePreviewActivity.updateCreateNowUI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializePlayer() {
        String previewVideoUrl;
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).build();
        this.mPlayer = exoPlayerBuild;
        if (exoPlayerBuild != null) {
            exoPlayerBuild.addAnalyticsListener(this);
        }
        ((ActivityTemplatePreviewBinding) getMBinding()).playerView.setPlayer(this.mPlayer);
        Template template = this.mTemplate;
        if (template == null || (previewVideoUrl = template.getPreviewVideoUrl()) == null) {
            previewVideoUrl = "";
        }
        MediaItem mediaItemFromUri = MediaItem.fromUri(previewVideoUrl);
        Intrinsics.checkNotNullExpressionValue(mediaItemFromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.setMediaItem(mediaItemFromUri);
        }
        ExoPlayer exoPlayer2 = this.mPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.prepare();
        }
        ExoPlayer exoPlayer3 = this.mPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.setRepeatMode(1);
        }
        ExoPlayer exoPlayer4 = this.mPlayer;
        if (exoPlayer4 != null) {
            exoPlayer4.setPlayWhenReady(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInstallSuccess(int error) {
        return error == 0 || error == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Drawable lockedDrawable_delegate$lambda$0(TemplatePreviewActivity templatePreviewActivity) {
        return ContextCompat.getDrawable(templatePreviewActivity, R.drawable.ic_template_preview_locked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCutSize(List<MeicamNvsTemplateFootageDesc> templateList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : templateList) {
            if (((NvsAssetPackageManager.NvsTemplateFootageDesc) ((MeicamNvsTemplateFootageDesc) obj)).canReplace) {
                arrayList.add(obj);
            }
        }
        getMBinding().tvDescription.setText(arrayList.size() + getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateXMaterialsText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showDownloadingDialog() {
        Template template = this.mTemplate;
        if (template == null || !template.getUnlocked()) {
            return;
        }
        String videoMaterialInstallingText = getAcpUtils().getGlimmerVideoTemplate().getVideoMaterialInstallingText();
        if (videoMaterialInstallingText == null) {
            videoMaterialInstallingText = getString(R.string.template_not_ready);
            Intrinsics.checkNotNullExpressionValue(videoMaterialInstallingText, "getString(...)");
        }
        new ToastDialog(this, 0, videoMaterialInstallingText, 0, 0L, 26, null).show();
    }

    private final void startInstallAssets(String templatePath, String licPath) {
        try {
            EditorController.INSTANCE.uninstallAssetPackage(this.mTemplateId.toString(), 13);
        } catch (Exception unused) {
        }
        EngineCallbackManager engineCallbackManager = EngineCallbackManager.INSTANCE;
        EngineCallbackObserver engineCallbackObserver = new EngineCallbackObserver() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity.startInstallAssets.1
            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public boolean isActive() {
                return Intrinsics.areEqual(TemplatePreviewActivity.this, VideoTemplateManager.INSTANCE.currentActivity());
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onFinishAssetPackageInstallation(String packageId, String filePath, int packageType, int error) {
                if (TemplatePreviewActivity.this.isInstallSuccess(error)) {
                    TemplatePreviewActivity.this.updateClipList();
                    TemplatePreviewActivity.this.showCutSize(TemplatePreviewActivity.this.getTemplateList());
                }
                TemplatePreviewActivity.this.mInstallState = error;
                EngineCallbackManager.INSTANCE.unregisterCallbackObserver(TemplatePreviewActivity.this.mCallbackObserver);
                TemplatePreviewActivity.this.mCallbackObserver = null;
            }

            @Override // com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver
            public void onFinishAssetPackageUpgrading(String packageId, String filePath, int packageType, int error) {
                TemplatePreviewActivity.this.mInstallState = error;
                List list = TemplatePreviewActivity.this.mClipList;
                if (list != null && list.isEmpty()) {
                    TemplatePreviewActivity.this.mInstallState = 7;
                }
                EngineCallbackManager.INSTANCE.unregisterCallbackObserver(TemplatePreviewActivity.this.mCallbackObserver);
                TemplatePreviewActivity.this.mCallbackObserver = null;
            }
        };
        this.mCallbackObserver = engineCallbackObserver;
        engineCallbackManager.registerCallbackObserver(engineCallbackObserver);
        int iInstallAssetPackagedNoSynchronous = EditorController.INSTANCE.installAssetPackagedNoSynchronous(templatePath, licPath, 13, this.mTemplateId);
        if (isInstallSuccess(iInstallAssetPackagedNoSynchronous)) {
            this.mInstallState = iInstallAssetPackagedNoSynchronous;
            showCutSize(getTemplateList());
        }
    }

    private final void startPLayer() {
        ExoPlayer exoPlayer;
        if (this.mIsBack || (exoPlayer = this.mPlayer) == null) {
            return;
        }
        exoPlayer.setPlayWhenReady(true);
    }

    private final void stopPLayer() {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateClipList() {
        TemplatePreviewActivity templatePreviewActivity = this;
        List<MeicamNvsTemplateFootageDesc> templateList = templatePreviewActivity.getTemplateList();
        templatePreviewActivity.mClipList = new ArrayList();
        Iterator<MeicamNvsTemplateFootageDesc> it = templateList.iterator();
        while (it.hasNext()) {
            MeicamNvsTemplateFootageDesc next = it.next();
            if (((NvsAssetPackageManager.NvsTemplateFootageDesc) next).canReplace) {
                ArrayList<NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo> correspondingClipInfos = ((NvsAssetPackageManager.NvsTemplateFootageDesc) next).correspondingClipInfos;
                Intrinsics.checkNotNullExpressionValue(correspondingClipInfos, "correspondingClipInfos");
                ArrayList<MeicamNvsTemplateFootageCorrespondingClipInfo> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(correspondingClipInfos, 10));
                for (NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo nvsTemplateFootageCorrespondingClipInfo : correspondingClipInfos) {
                    MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo = new MeicamNvsTemplateFootageCorrespondingClipInfo();
                    meicamNvsTemplateFootageCorrespondingClipInfo.setNvsTemplateFootageCorrespondingClipInfo(nvsTemplateFootageCorrespondingClipInfo);
                    arrayList.add(meicamNvsTemplateFootageCorrespondingClipInfo);
                }
                for (MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo2 : arrayList) {
                    List<TemplateClip> list = templatePreviewActivity.mClipList;
                    if (list != null) {
                        long j = ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).outpoint;
                        long j2 = ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).inpoint;
                        long j3 = j - j2;
                        long j4 = ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).trimOut;
                        long j5 = ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).trimIn;
                        long j6 = j4 - j5;
                        int i = ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).trackIndex;
                        int i2 = ((NvsAssetPackageManager.NvsTemplateFootageDesc) next).type;
                        int i3 = ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).clipIndex;
                        List clipIndexInTimelineList = next.getClipIndexInTimelineList();
                        Intrinsics.checkNotNullExpressionValue(clipIndexInTimelineList, "getClipIndexInTimelineList(...)");
                        List clipTrackIndexInTimelineList = next.getClipTrackIndexInTimelineList();
                        Intrinsics.checkNotNullExpressionValue(clipTrackIndexInTimelineList, "getClipTrackIndexInTimelineList(...)");
                        list.add(new TemplateClip(null, j3, j6, j5, i2, ((NvsAssetPackageManager.NvsTemplateFootageDesc) next).id, j2, i, null, 0, 0, 0, clipTrackIndexInTimelineList, clipIndexInTimelineList, i3, 3841, null));
                    }
                    templatePreviewActivity = this;
                    it = it;
                }
                templatePreviewActivity = this;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateCreateNowUI() {
        int iScreenWidth = ((ExtendedKt.screenWidth(this) - ExtendedKt.dpToPx(14)) - ExtendedKt.dpToPx(14)) - ExtendedKt.dpToPx(12);
        int measuredWidth = ((ActivityTemplatePreviewBinding) getMBinding()).clCreateNow.getMeasuredWidth();
        int measuredWidth2 = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow.getMeasuredWidth();
        if (measuredWidth > iScreenWidth / 2) {
            int iDpToPx = iScreenWidth - ExtendedKt.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            if (measuredWidth - iDpToPx > 0 && measuredWidth2 <= ExtendedKt.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)) {
                ConstraintLayout constraintLayout = ((ActivityTemplatePreviewBinding) getMBinding()).clCreateNow;
                ViewGroup.LayoutParams layoutParams = ((ActivityTemplatePreviewBinding) getMBinding()).clCreateNow.getLayoutParams();
                layoutParams.width = iDpToPx;
                constraintLayout.setLayoutParams(layoutParams);
                return;
            }
        }
        if (iScreenWidth - measuredWidth > measuredWidth2) {
            return;
        }
        int iScreenWidth2 = (((ExtendedKt.screenWidth(this) - ExtendedKt.dpToPx(14)) - ExtendedKt.dpToPx(14)) - ExtendedKt.dpToPx(12)) - ExtendedKt.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
        int measuredWidth3 = ((ActivityTemplatePreviewBinding) getMBinding()).tvValidDate.getMeasuredWidth();
        if (measuredWidth3 > iScreenWidth2) {
            AppCompatTextView appCompatTextView = ((ActivityTemplatePreviewBinding) getMBinding()).tvValidDate;
            ViewGroup.LayoutParams layoutParams2 = ((ActivityTemplatePreviewBinding) getMBinding()).tvValidDate.getLayoutParams();
            layoutParams2.width = iScreenWidth2;
            appCompatTextView.setLayoutParams(layoutParams2);
            DynamicSizingTextView dynamicSizingTextView = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow;
            ViewGroup.LayoutParams layoutParams3 = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow.getLayoutParams();
            layoutParams3.width = ExtendedKt.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            dynamicSizingTextView.setLayoutParams(layoutParams3);
        } else {
            int iScreenWidth3 = (((ExtendedKt.screenWidth(this) - ExtendedKt.dpToPx(14)) - ExtendedKt.dpToPx(14)) - ExtendedKt.dpToPx(12)) - measuredWidth3;
            DynamicSizingTextView dynamicSizingTextView2 = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow;
            ViewGroup.LayoutParams layoutParams4 = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow.getLayoutParams();
            layoutParams4.width = iScreenWidth3;
            dynamicSizingTextView2.setLayoutParams(layoutParams4);
        }
        int measuredWidth4 = ((ActivityTemplatePreviewBinding) getMBinding()).constraintLayoutDescription.getMeasuredWidth();
        if (measuredWidth4 > iScreenWidth2) {
            LinearLayout linearLayout = ((ActivityTemplatePreviewBinding) getMBinding()).constraintLayoutDescription;
            ViewGroup.LayoutParams layoutParams5 = ((ActivityTemplatePreviewBinding) getMBinding()).constraintLayoutDescription.getLayoutParams();
            layoutParams5.width = iScreenWidth2;
            linearLayout.setLayoutParams(layoutParams5);
            if (((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow.getMeasuredWidth() > ExtendedKt.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)) {
                DynamicSizingTextView dynamicSizingTextView3 = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow;
                ViewGroup.LayoutParams layoutParams6 = ((ActivityTemplatePreviewBinding) getMBinding()).tvCreateNow.getLayoutParams();
                layoutParams6.width = ExtendedKt.dpToPx(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                dynamicSizingTextView3.setLayoutParams(layoutParams6);
            }
        }
        int measuredWidth5 = ((ActivityTemplatePreviewBinding) getMBinding()).tvDescription.getMeasuredWidth();
        int measuredWidth6 = ((ActivityTemplatePreviewBinding) getMBinding()).tvDuration.getMeasuredWidth();
        float fMeasureText = ((ActivityTemplatePreviewBinding) getMBinding()).tvDescription.getPaint().measureText("...");
        int i = measuredWidth4 / 2;
        if ((measuredWidth5 > i || measuredWidth6 > i) && (measuredWidth4 - measuredWidth6) - ExtendedKt.dpToPx(32) < measuredWidth5 + fMeasureText) {
            AppCompatTextView appCompatTextView2 = ((ActivityTemplatePreviewBinding) getMBinding()).tvDescription;
            ViewGroup.LayoutParams layoutParams7 = ((ActivityTemplatePreviewBinding) getMBinding()).tvDescription.getLayoutParams();
            int i2 = (int) fMeasureText;
            layoutParams7.width = i2;
            appCompatTextView2.setLayoutParams(layoutParams7);
            AppCompatTextView appCompatTextView3 = ((ActivityTemplatePreviewBinding) getMBinding()).tvDuration;
            ViewGroup.LayoutParams layoutParams8 = ((ActivityTemplatePreviewBinding) getMBinding()).tvDuration.getLayoutParams();
            layoutParams8.width = (measuredWidth6 - i2) - ExtendedKt.dpToPx(32);
            appCompatTextView3.setLayoutParams(layoutParams8);
        }
    }

    public static /* synthetic */ void updateViewHeightByDistanceToBottom$default(TemplatePreviewActivity templatePreviewActivity, View view, View view2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 300;
        }
        templatePreviewActivity.updateViewHeightByDistanceToBottom(view, view2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void updateViewHeightByDistanceToBottom$lambda$22(TemplatePreviewActivity templatePreviewActivity, View view, final View view2, long j) {
        int iIntValue;
        int iIntValue2;
        try {
            Rect rect = new Rect();
            templatePreviewActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int iHeight = rect.height();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            Integer orNull = ArraysKt.getOrNull(iArr, 1);
            if (orNull != null && (iIntValue = (iHeight - (orNull.intValue() - rect.top)) + ExtendedKt.dpToPx(10)) > 0) {
                Integer numValueOf = Integer.valueOf(view2.getHeight());
                Integer num = null;
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue2 = numValueOf.intValue();
                } else {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        Integer numValueOf2 = Integer.valueOf(layoutParams.height);
                        if (numValueOf2.intValue() > 0) {
                            num = numValueOf2;
                        }
                    }
                    iIntValue2 = num != null ? num.intValue() : 0;
                }
                if (iIntValue2 == iIntValue) {
                    return;
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iIntValue2, iIntValue);
                valueAnimatorOfInt.setDuration(j);
                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        TemplatePreviewActivity.updateViewHeightByDistanceToBottom$lambda$22$lambda$21(view2, valueAnimator);
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateViewHeightByDistanceToBottom$lambda$22$lambda$21(View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    public final void adjustTvUserNameLockedConstraints(final ConstraintLayout constraintLayoutTagLocked, final AppCompatTextView tvUserNameLocked, final AppCompatTextView tvCreateNow) {
        if (tvUserNameLocked == null || tvCreateNow == null) {
            return;
        }
        tvUserNameLocked.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                TemplatePreviewActivity.adjustTvUserNameLockedConstraints$lambda$24(tvUserNameLocked, tvCreateNow, this, constraintLayoutTagLocked);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void backPressed() {
        try {
            EngineCallbackObserver engineCallbackObserver = this.mCallbackObserver;
            if (engineCallbackObserver != null) {
                EngineCallbackManager.INSTANCE.unregisterCallbackObserver(engineCallbackObserver);
                this.mCallbackObserver = null;
            }
            ExoPlayer exoPlayer = this.mPlayer;
            if (exoPlayer != null) {
                exoPlayer.stop();
            }
            ExoPlayer exoPlayer2 = this.mPlayer;
            if (exoPlayer2 != null) {
                exoPlayer2.removeAnalyticsListener(this);
            }
            ExoPlayer exoPlayer3 = this.mPlayer;
            if (exoPlayer3 != null) {
                exoPlayer3.release();
            }
            this.mPlayer = null;
        } catch (Exception e) {
            ExceptionHandler.normal(e);
        }
        finish();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final VideoTemplateNavigationEntriesProvider getNavigationEntriesProvider() {
        VideoTemplateNavigationEntriesProvider videoTemplateNavigationEntriesProvider = this.navigationEntriesProvider;
        if (videoTemplateNavigationEntriesProvider != null) {
            return videoTemplateNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initData(Bundle savedInstanceState) {
        String id;
        initSDK();
        Intent intent = getIntent();
        if (intent != null) {
            Template template = (Template) intent.getParcelableExtra("template");
            this.mTemplate = template;
            StringBuilder sb = this.mTemplateId;
            if (template == null || (id = template.getId()) == null) {
                id = "";
            }
            sb.append(id);
            com.disney.wdpro.mstemplate.common.Constant constant = com.disney.wdpro.mstemplate.common.Constant.INSTANCE;
            Template template2 = this.mTemplate;
            constant.setTemplateName(template2 != null ? template2.getDisplayName() : null);
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    public void initListener() {
        super.initListener();
        ActivityTemplatePreviewBinding mBinding = getMBinding();
        ExtendedKt.clickWithTrigger$default(mBinding.includeTitle.icBaseBack, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplatePreviewActivity.initListener$lambda$9$lambda$6(this.f$0, (AppCompatImageView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(mBinding.textGoBind, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplatePreviewActivity.initListener$lambda$9$lambda$7(this.f$0, (AppCompatTextView) obj);
            }
        }, 1, null);
        ExtendedKt.clickWithTrigger$default(mBinding.tvCreateNow, 0L, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplatePreviewActivity.initListener$lambda$9$lambda$8(this.f$0, (DynamicSizingTextView) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        String nickname;
        String packageUrl;
        String packageUrl2;
        String nickname2;
        View view;
        String str;
        String nickname3;
        String nickname4;
        String nickname5;
        getViewModel().setListener(this);
        ActivityTemplatePreviewBinding activityTemplatePreviewBinding = (ActivityTemplatePreviewBinding) getMBinding();
        Template template = this.mTemplate;
        if (template != null) {
            int showBindStatus = template.getShowBindStatus();
            String str2 = "";
            String strReplace$default = null;
            if (showBindStatus == 0) {
                if (!template.getUnlocked()) {
                    TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
                    AnalyticsHelper analyticsHelper = getAnalyticsHelper();
                    Template template2 = this.mTemplate;
                    templateAnalyticsUtils.trackWithPageView(analyticsHelper, templateAnalyticsUtils.createTemplateStatusMap("locked_unbinded", template2 != null ? template2.getDisplayName() : null));
                }
                AppCompatTextView appCompatTextView = activityTemplatePreviewBinding.tvUserNameLocked;
                UserInfo userInfo = template.getUserInfo();
                if (userInfo == null || (nickname = userInfo.getNickname()) == null) {
                    nickname = "";
                }
                appCompatTextView.setText(nickname);
                activityTemplatePreviewBinding.textGoBind.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateGoToBindText());
                activityTemplatePreviewBinding.tvHintLocked.setText(getFullDescription(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateHowToGetText()));
                activityTemplatePreviewBinding.tvCreateNow.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateWaitForUnlockButtonText());
                activityTemplatePreviewBinding.tvCreateNow.setBackgroundResource(R.drawable.bg_btn_locked);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablesWithIntrinsicBounds(getLockedDrawable(), (Drawable) null, (Drawable) null, (Drawable) null);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablePadding(getResources().getDimensionPixelSize(R.dimen.dimen_2dp));
                activityTemplatePreviewBinding.tvCreateNow.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_990C0D25, null));
                activityTemplatePreviewBinding.constraintLayoutHintTag.setVisibility(8);
                activityTemplatePreviewBinding.clHintTagLocked.setVisibility(template.getShowLimitTag() ? 0 : 8);
                activityTemplatePreviewBinding.textTemplateTagLocked.setText(template.getLimitTagContent());
            } else if (showBindStatus == 1) {
                if (!template.getUnlocked()) {
                    TemplateAnalyticsUtils templateAnalyticsUtils2 = TemplateAnalyticsUtils.INSTANCE;
                    AnalyticsHelper analyticsHelper2 = getAnalyticsHelper();
                    Template template3 = this.mTemplate;
                    templateAnalyticsUtils2.trackWithPageView(analyticsHelper2, templateAnalyticsUtils2.createTemplateStatusMap("locked_binded", template3 != null ? template3.getDisplayName() : null));
                }
                AppCompatTextView appCompatTextView2 = activityTemplatePreviewBinding.tvUserNameLocked;
                UserInfo userInfo2 = template.getUserInfo();
                if (userInfo2 == null || (nickname3 = userInfo2.getNickname()) == null) {
                    nickname3 = "";
                }
                appCompatTextView2.setText(nickname3);
                activityTemplatePreviewBinding.tvHintLocked.setText(getFullDescription(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateBindedHowToGetText()));
                activityTemplatePreviewBinding.textGoBind.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateBindedText());
                activityTemplatePreviewBinding.tvCreateNow.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateWaitForUnlockButtonText());
                activityTemplatePreviewBinding.tvCreateNow.setBackgroundResource(R.drawable.bg_btn_locked);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablesWithIntrinsicBounds(getLockedDrawable(), (Drawable) null, (Drawable) null, (Drawable) null);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablePadding(getResources().getDimensionPixelSize(R.dimen.dimen_2dp));
                activityTemplatePreviewBinding.tvCreateNow.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_990C0D25, null));
                activityTemplatePreviewBinding.constraintLayoutHintTag.setVisibility(8);
                activityTemplatePreviewBinding.clHintTagLocked.setVisibility(template.getShowLimitTag() ? 0 : 8);
                activityTemplatePreviewBinding.textTemplateTagLocked.setText(template.getLimitTagContent());
            } else if (showBindStatus == 2) {
                if (!template.getUnlocked()) {
                    TemplateAnalyticsUtils templateAnalyticsUtils3 = TemplateAnalyticsUtils.INSTANCE;
                    AnalyticsHelper analyticsHelper3 = getAnalyticsHelper();
                    Template template4 = this.mTemplate;
                    templateAnalyticsUtils3.trackWithPageView(analyticsHelper3, templateAnalyticsUtils3.createTemplateStatusMap("locked_binded", template4 != null ? template4.getDisplayName() : null));
                }
                AppCompatTextView appCompatTextView3 = activityTemplatePreviewBinding.tvUserNameLocked;
                UserInfo userInfo3 = template.getUserInfo();
                if (userInfo3 == null || (nickname4 = userInfo3.getNickname()) == null) {
                    nickname4 = "";
                }
                appCompatTextView3.setText(nickname4);
                activityTemplatePreviewBinding.tvHintLocked.setText(getFullDescription(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateHaveEnteredHowToGetText()));
                activityTemplatePreviewBinding.textGoBind.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateHaveEnteredText());
                activityTemplatePreviewBinding.tvCreateNow.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateWaitForUnlockButtonText());
                activityTemplatePreviewBinding.tvCreateNow.setBackgroundResource(R.drawable.bg_btn_locked);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablesWithIntrinsicBounds(getLockedDrawable(), (Drawable) null, (Drawable) null, (Drawable) null);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablePadding(getResources().getDimensionPixelSize(R.dimen.dimen_2dp));
                activityTemplatePreviewBinding.tvCreateNow.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_990C0D25, null));
                activityTemplatePreviewBinding.constraintLayoutHintTag.setVisibility(8);
                activityTemplatePreviewBinding.clHintTagLocked.setVisibility(template.getShowLimitTag() ? 0 : 8);
                activityTemplatePreviewBinding.textTemplateTagLocked.setText(template.getLimitTagContent());
            } else if (showBindStatus == 3) {
                if (!template.getUnlocked()) {
                    TemplateAnalyticsUtils templateAnalyticsUtils4 = TemplateAnalyticsUtils.INSTANCE;
                    AnalyticsHelper analyticsHelper4 = getAnalyticsHelper();
                    Template template5 = this.mTemplate;
                    templateAnalyticsUtils4.trackWithPageView(analyticsHelper4, templateAnalyticsUtils4.createTemplateStatusMap("locked_binded", template5 != null ? template5.getDisplayName() : null));
                }
                AppCompatTextView appCompatTextView4 = activityTemplatePreviewBinding.tvUserNameLocked;
                UserInfo userInfo4 = template.getUserInfo();
                if (userInfo4 == null || (nickname5 = userInfo4.getNickname()) == null) {
                    nickname5 = "";
                }
                appCompatTextView4.setText(nickname5);
                activityTemplatePreviewBinding.tvHintLocked.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateHaveOpenedText());
                activityTemplatePreviewBinding.textGoBind.setVisibility(8);
                activityTemplatePreviewBinding.tvCreateNow.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateWaitForUnlockButtonText());
                activityTemplatePreviewBinding.tvCreateNow.setBackgroundResource(R.drawable.bg_btn_locked);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablesWithIntrinsicBounds(getLockedDrawable(), (Drawable) null, (Drawable) null, (Drawable) null);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablePadding(getResources().getDimensionPixelSize(R.dimen.dimen_2dp));
                activityTemplatePreviewBinding.tvCreateNow.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_990C0D25, null));
                activityTemplatePreviewBinding.constraintLayoutHintTag.setVisibility(8);
                activityTemplatePreviewBinding.clHintTagLocked.setVisibility(template.getShowLimitTag() ? 0 : 8);
                activityTemplatePreviewBinding.textTemplateTagLocked.setText(template.getLimitTagContent());
            }
            if (template.getUnlocked()) {
                TemplateAnalyticsUtils templateAnalyticsUtils5 = TemplateAnalyticsUtils.INSTANCE;
                AnalyticsHelper analyticsHelper5 = getAnalyticsHelper();
                Template template6 = this.mTemplate;
                templateAnalyticsUtils5.trackWithPageView(analyticsHelper5, templateAnalyticsUtils5.createTemplateStatusMap("unlocked", template6 != null ? template6.getDisplayName() : null));
                activityTemplatePreviewBinding.groupHintDescription.setVisibility(0);
                activityTemplatePreviewBinding.groupHintLocked.setVisibility(8);
                AppCompatTextView appCompatTextView5 = activityTemplatePreviewBinding.tvUserName;
                UserInfo userInfo5 = template.getUserInfo();
                if (userInfo5 == null || (nickname2 = userInfo5.getNickname()) == null) {
                    nickname2 = "";
                }
                appCompatTextView5.setText(nickname2);
                activityTemplatePreviewBinding.tvCreateNow.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateCreateButtonText());
                activityTemplatePreviewBinding.tvCreateNow.setBackgroundResource(R.drawable.bg_btn_create_now);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                activityTemplatePreviewBinding.tvCreateNow.setCompoundDrawablePadding(getResources().getDimensionPixelSize(R.dimen.dimen_0dp));
                activityTemplatePreviewBinding.tvValidDate.setText(getAcpUtils().getGlimmerVideoTemplate().getVideoTemplateValidDateText() + template.getCreateTime());
                activityTemplatePreviewBinding.tvDuration.setText(FormatExt.INSTANCE.sec2Time((int) template.getDuration()));
                activityTemplatePreviewBinding.tvCreateNow.setTextColor(ResourcesCompat.getColor(getResources(), R.color.color_0C0D25, null));
                activityTemplatePreviewBinding.constraintLayoutHintTag.setVisibility(template.getShowLimitTag() ? 0 : 8);
                activityTemplatePreviewBinding.textTemplateTag.setText(template.getLimitTagContent());
                activityTemplatePreviewBinding.clHintTagLocked.setVisibility(8);
                if (template.getShowLimitTag()) {
                    view = activityTemplatePreviewBinding.constraintLayoutHintTag;
                    str = "constraintLayoutHintTag";
                } else {
                    view = activityTemplatePreviewBinding.tvUserName;
                    str = "tvUserName";
                }
                Intrinsics.checkNotNullExpressionValue(view, str);
                updateViewHeightByDistanceToBottom$default(this, view, activityTemplatePreviewBinding.bgTemplateInfo, 0L, 4, null);
                ViewTreeObserver viewTreeObserver = ((ActivityTemplatePreviewBinding) getMBinding()).getRoot().getViewTreeObserver();
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda6
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        TemplatePreviewActivity.initView$lambda$5$lambda$4$lambda$2(this.f$0);
                    }
                };
                this.mOnGlobalLayoutListener = onGlobalLayoutListener;
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
            } else {
                activityTemplatePreviewBinding.groupHintDescription.setVisibility(8);
                activityTemplatePreviewBinding.groupHintLocked.setVisibility(0);
                Glide.with(this).load(template.getPackageImage()).into(activityTemplatePreviewBinding.imgHintLocked);
                adjustTvUserNameLockedConstraints(template.getShowLimitTag() ? activityTemplatePreviewBinding.clHintTagLocked : null, activityTemplatePreviewBinding.tvUserNameLocked, activityTemplatePreviewBinding.tvCreateNow);
            }
            Template template7 = this.mTemplate;
            if (template7 == null || !template7.getIsSdcardTemplate()) {
                getViewModel().checkTemplateUpdate(template);
            } else {
                try {
                    Template template8 = this.mTemplate;
                    if (template8 != null && (packageUrl2 = template8.getPackageUrl()) != null) {
                        str2 = packageUrl2;
                    }
                    Template template9 = this.mTemplate;
                    if (template9 != null && (packageUrl = template9.getPackageUrl()) != null) {
                        strReplace$default = StringsKt.replace$default(packageUrl, ".template", ".lic", false, 4, (Object) null);
                    }
                    onDownloadTemplateSuccess(str2, strReplace$default, true);
                } catch (Exception e) {
                    e.printStackTrace();
                    new ToastDialog(this, 0, "测试模版，路径或文件不正确", 0, 0L, 26, null).show();
                }
            }
        }
        initializePlayer();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(TemplatePreviewActivity.class, this, savedInstanceState, 30);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        try {
            EngineCallbackObserver engineCallbackObserver = this.mCallbackObserver;
            if (engineCallbackObserver != null) {
                EngineCallbackManager.INSTANCE.unregisterCallbackObserver(engineCallbackObserver);
                this.mCallbackObserver = null;
            }
            ExoPlayer exoPlayer = this.mPlayer;
            if (exoPlayer != null) {
                exoPlayer.removeAnalyticsListener(this);
            }
            ExoPlayer exoPlayer2 = this.mPlayer;
            if (exoPlayer2 != null) {
                exoPlayer2.release();
            }
            this.mPlayer = null;
            this.mTemplate = null;
            List<TemplateClip> list = this.mClipList;
            if (list != null) {
                list.clear();
            }
            this.mClipList = null;
            this.mTemplatePath = null;
        } catch (Exception unused) {
        }
        ActivityManager.getInstance().removeActivity(this);
        super.onDestroy();
    }

    @Override // com.disney.wdpro.mstemplate.listener.DownloadTemplateListener
    public void onDownloadTemplateSuccess(String templatePath, String licPath, boolean isTemplate) {
        Intrinsics.checkNotNullParameter(templatePath, "templatePath");
        if (isTemplate) {
            this.mTemplatePath = templatePath;
            if (templatePath != null) {
                startInstallAssets(templatePath, licPath);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onIsPlayingChanged(AnalyticsListener.EventTime eventTime, boolean isPlaying) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        super.onIsPlayingChanged(eventTime, isPlaying);
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        stopPLayer();
    }

    @Override // androidx.media3.exoplayer.analytics.AnalyticsListener
    public void onPlaybackStateChanged(AnalyticsListener.EventTime eventTime, int state) {
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        super.onPlaybackStateChanged(eventTime, state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1001) {
            for (int i : grantResults) {
                if (i == 0) {
                }
            }
            doInitAfterAllPermissionsGranted();
            return;
        }
        new PrivacyPolicyDialog(this, 0, 1, new PrivacyPolicyDialog.OnPrivacyClickListener() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity.onRequestPermissionsResult.2
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
            public void onButtonClick(boolean isAgree) {
                if (isAgree) {
                    PermissionSettingExt.INSTANCE.open(TemplatePreviewActivity.this);
                }
            }

            @Override // com.disney.wdpro.mstemplate.dialog.PrivacyPolicyDialog.OnPrivacyClickListener
            public void pageJumpToWeb(String clickTextContent) {
                Intrinsics.checkNotNullParameter(clickTextContent, "clickTextContent");
            }
        }, 2, null).show();
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        this.mIsBack = false;
        startPLayer();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onStop() {
        super.onStop();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setNavigationEntriesProvider(VideoTemplateNavigationEntriesProvider videoTemplateNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(videoTemplateNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = videoTemplateNavigationEntriesProvider;
    }

    public final void updateViewHeightByDistanceToBottom(final View referenceView, final View targetView, final long durationMs) {
        if (referenceView == null || targetView == null) {
            return;
        }
        referenceView.post(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                TemplatePreviewActivity.updateViewHeightByDistanceToBottom$lambda$22(this.f$0, referenceView, targetView, durationMs);
            }
        });
    }
}
