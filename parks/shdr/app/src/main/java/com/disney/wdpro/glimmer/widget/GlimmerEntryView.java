package com.disney.wdpro.glimmer.widget;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bumptech.glide.Glide;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.glimmer.R$drawable;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.glimmer.action.GlimmerActionConstants;
import com.disney.wdpro.glimmer.action.model.NavigateStarSelectionData;
import com.disney.wdpro.glimmer.action.model.NavigateStarSelectionModel;
import com.disney.wdpro.glimmer.databinding.ViewGlimmerEntryBinding;
import com.disney.wdpro.glimmer.di.GlimmerComponentProvider;
import com.disney.wdpro.glimmer.di.GlimmerNavigationEntriesProvider;
import com.disney.wdpro.glimmer.manager.CocosJSManager;
import com.disney.wdpro.glimmer.model.IntroVideoData;
import com.disney.wdpro.glimmer.model.IntroVideoResponse;
import com.disney.wdpro.glimmer.model.UserStartStatusData;
import com.disney.wdpro.glimmer.model.UserStartStatusResponse;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity;
import com.disney.wdpro.glimmer.utils.ColorUtils;
import com.disney.wdpro.glimmer.utils.GlimmerAnalyticsUtils;
import com.disney.wdpro.glimmer.utils.GlimmerBannerManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.media_player_lib.player.VideoView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GlimmerIntroVideo;
import com.disney.wdpro.support.acp.model.Properties;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.NetworkStateUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\rJ\b\u0010=\u001a\u00020;H\u0002J\b\u0010>\u001a\u00020;H\u0002J\b\u0010?\u001a\u00020;H\u0002J\u0012\u0010@\u001a\u00020;2\b\u0010A\u001a\u0004\u0018\u00010BH\u0002J\b\u0010C\u001a\u00020;H\u0002J\b\u0010D\u001a\u00020;H\u0002J\b\u0010E\u001a\u00020;H\u0002J\b\u0010F\u001a\u00020;H\u0002J\b\u0010G\u001a\u00020;H\u0002J\b\u0010H\u001a\u00020;H\u0002J\b\u0010I\u001a\u00020;H\u0002J\u0010\u0010J\u001a\u00020;2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010M\u001a\u00020;2\u0006\u0010K\u001a\u00020NH\u0002J\u0012\u0010O\u001a\u00020;2\b\u0010P\u001a\u0004\u0018\u00010BH\u0002J\u0010\u0010Q\u001a\u00020;2\u0006\u0010R\u001a\u00020\rH\u0002J\u0010\u0010S\u001a\u00020;2\u0006\u0010T\u001a\u00020UH\u0002J\b\u0010V\u001a\u00020;H\u0002J\u0006\u0010W\u001a\u00020;J\u0006\u0010X\u001a\u00020;J\u0006\u0010Y\u001a\u00020;J\u0006\u0010Z\u001a\u00020;R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00106\u001a\u0010\u0012\f\u0012\n 9*\u0004\u0018\u0001080807X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/disney/wdpro/glimmer/widget/GlimmerEntryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "countDownTimer", "Landroid/os/CountDownTimer;", "videoAlreadyPlay", "", "alreadyHaveStar", "videoPlayed", "glimmerService", "Lcom/disney/wdpro/glimmer/service/GlimmerService;", "getGlimmerService", "()Lcom/disney/wdpro/glimmer/service/GlimmerService;", "setGlimmerService", "(Lcom/disney/wdpro/glimmer/service/GlimmerService;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;)V", "cocosJSManager", "Lcom/disney/wdpro/glimmer/manager/CocosJSManager;", "getCocosJSManager", "()Lcom/disney/wdpro/glimmer/manager/CocosJSManager;", "setCocosJSManager", "(Lcom/disney/wdpro/glimmer/manager/CocosJSManager;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "binding", "Lcom/disney/wdpro/glimmer/databinding/ViewGlimmerEntryBinding;", "loginResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "handlerStarFlowLogic", "", "fromLogin", "initAcpData", "initBottomView", "initListener", "autoPlayVideo", "url", "", "hideVideoLayout", "showLastFrameView", "showLastFrameImage", "showPageLoading", "hidePageLoading", "requestUserStarsService", "requestVideoData", "onIntroVideoResponseEvent", "event", "Lcom/disney/wdpro/glimmer/service/GlimmerService$IntroVideoResponseEvent;", "onUserStarStatusResponseEvent", "Lcom/disney/wdpro/glimmer/service/GlimmerService$UserStarStatusEvent;", "loadLastFrameImage", "lastFrameImageUrl", "changeStarTipsLayout", "isShow", "setBottomFeatures", "layout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "goGlimmerMainActivity", "backToLanding", "videoOnResume", "videoOnPause", "videoOnRelease", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlimmerEntryView extends ConstraintLayout {

    @Inject
    public ACPUtils acpUtils;
    private boolean alreadyHaveStar;

    @Inject
    public AnalyticsHelper analyticsHelper;

    @Inject
    public AuthenticationManager authenticationManager;
    private final ViewGlimmerEntryBinding binding;

    @Inject
    public CocosJSManager cocosJSManager;
    private CountDownTimer countDownTimer;

    @Inject
    public GlimmerService glimmerService;
    private final ActivityResultLauncher loginResultLauncher;

    @Inject
    public GlimmerNavigationEntriesProvider navigationEntriesProvider;
    private boolean videoAlreadyPlay;
    private boolean videoPlayed;

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.widget.GlimmerEntryView$onUserStarStatusResponseEvent$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerEntryView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerEntryView.this.hidePageLoading();
            GlimmerEntryView.this.goGlimmerMainActivity();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.widget.GlimmerEntryView$requestUserStarsService$1, reason: invalid class name and case insensitive filesystem */
    static final class C03711 extends SuspendLambda implements Function2 {
        int label;

        C03711(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerEntryView.this.new C03711(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GlimmerEntryView$requestUserStarsService$1$event$1 glimmerEntryView$requestUserStarsService$1$event$1 = new GlimmerEntryView$requestUserStarsService$1$event$1(GlimmerEntryView.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, glimmerEntryView$requestUserStarsService$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerEntryView.this.onUserStarStatusResponseEvent((GlimmerService.UserStarStatusEvent) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.widget.GlimmerEntryView$requestVideoData$1, reason: invalid class name and case insensitive filesystem */
    static final class C03721 extends SuspendLambda implements Function2 {
        int label;

        C03721(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerEntryView.this.new C03721(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GlimmerEntryView$requestVideoData$1$event$1 glimmerEntryView$requestVideoData$1$event$1 = new GlimmerEntryView$requestVideoData$1$event$1(GlimmerEntryView.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, glimmerEntryView$requestVideoData$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerEntryView.this.onIntroVideoResponseEvent((GlimmerService.IntroVideoResponseEvent) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GlimmerEntryView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = ((FragmentActivity) context).registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GlimmerEntryView.loginResultLauncher$lambda$0(this.f$0, context, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.loginResultLauncher = activityResultLauncherRegisterForActivityResult;
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.glimmer.di.GlimmerComponentProvider");
        ((GlimmerComponentProvider) application).getGlimmerComponent().inject(this);
        ViewGlimmerEntryBinding viewGlimmerEntryBindingInflate = ViewGlimmerEntryBinding.inflate(LayoutInflater.from(context), this, true);
        this.binding = viewGlimmerEntryBindingInflate;
        initAcpData();
        initBottomView();
        initListener();
        viewGlimmerEntryBindingInflate.videoView.hideSkip();
        showPageLoading();
    }

    public /* synthetic */ GlimmerEntryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void autoPlayVideo(String url) {
        CustomVideoPlayView customVideoPlayView = this.binding.videoView;
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        customVideoPlayView.downloadVideoAndPlay((FragmentActivity) context, url, "intro_video", false, new Function1() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GlimmerEntryView.autoPlayVideo$lambda$9(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit autoPlayVideo$lambda$9(GlimmerEntryView glimmerEntryView, boolean z) {
        Object context = glimmerEntryView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((FragmentActivity) context), Dispatchers.getIO(), null, new GlimmerEntryView$autoPlayVideo$1$1(glimmerEntryView, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeStarTipsLayout(boolean isShow) {
        RelativeLayout relativeLayout = this.binding.starTipLayout;
        if (isShow) {
            relativeLayout.setVisibility(0);
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GlimmerEntryView.changeStarTipsLayout$lambda$13$lambda$12(this.f$0, view);
                }
            });
            return;
        }
        relativeLayout.setVisibility(8);
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changeStarTipsLayout$lambda$13$lambda$12(GlimmerEntryView glimmerEntryView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        glimmerEntryView.changeStarTipsLayout(false);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goGlimmerMainActivity() {
        setVisibility(8);
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNAVIGATION_STAR_SELECTION_C(), new NavigateStarSelectionModel(new NavigateStarSelectionData(this.alreadyHaveStar ? "hub" : "customize-star")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hidePageLoading() {
        this.binding.loadingLayout.getRoot().setVisibility(8);
    }

    private final void hideVideoLayout() {
        this.binding.videoView.setVisibility(8);
        hidePageLoading();
    }

    private final void initAcpData() {
        ViewGlimmerEntryBinding viewGlimmerEntryBinding = this.binding;
        GlimmerIntroVideo glimmerIntroVideo = getAcpUtils().getGlimmerIntroVideo();
        if (glimmerIntroVideo != null) {
            CustomVideoPlayView customVideoPlayView = viewGlimmerEntryBinding.videoView;
            String skip = glimmerIntroVideo.getSkip();
            if (skip == null) {
                skip = getContext().getString(R$string.glimmer_video_skip);
                Intrinsics.checkNotNullExpressionValue(skip, "getString(...)");
            }
            customVideoPlayView.setSkipText(skip);
            viewGlimmerEntryBinding.starTipsTextView.setText(glimmerIntroVideo.getIntroVideoLandingPopupText());
            viewGlimmerEntryBinding.starTipsBottomTextView.setText(glimmerIntroVideo.getIntroVideoLandingPopupClickBlank());
            viewGlimmerEntryBinding.ownedStarTextView.setText(glimmerIntroVideo.getIntroVideoLandingHaveStar());
            viewGlimmerEntryBinding.bottomSubtitleTextView.setText(glimmerIntroVideo.getIntroVideoLandingLearnMore());
            viewGlimmerEntryBinding.titleTipsTextView.setText(glimmerIntroVideo.getIntroVideoLandingText());
            Glide.with(this.binding.getRoot().getContext()).load(glimmerIntroVideo.getIntroVideoLandingPopupImage()).into(this.binding.starTipsImageView);
        }
        ColorUtils colorUtils = ColorUtils.INSTANCE;
        AppCompatTextView starTipsTextView = viewGlimmerEntryBinding.starTipsTextView;
        Intrinsics.checkNotNullExpressionValue(starTipsTextView, "starTipsTextView");
        colorUtils.setTextViewStyles(starTipsTextView, new float[]{0.0f, 0.31f, 0.91f, 1.0f});
        Glide.with(getContext()).asGif().load(Integer.valueOf(R$drawable.glimmer_loading)).into(viewGlimmerEntryBinding.loadingLayout.loadingImage);
    }

    private final void initBottomView() {
        LinearLayoutCompat bottomSubtitleLayout = this.binding.bottomSubtitleLayout;
        Intrinsics.checkNotNullExpressionValue(bottomSubtitleLayout, "bottomSubtitleLayout");
        setBottomFeatures(bottomSubtitleLayout);
        LinearLayoutCompat ownedStarLayout = this.binding.ownedStarLayout;
        Intrinsics.checkNotNullExpressionValue(ownedStarLayout, "ownedStarLayout");
        setBottomFeatures(ownedStarLayout);
    }

    private final void initListener() {
        final ViewGlimmerEntryBinding viewGlimmerEntryBinding = this.binding;
        viewGlimmerEntryBinding.videoView.setOnButtonClickListener(new CustomVideoPlayView.OnButtonClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$initListener$1$1$1
            @Override // com.disney.wdpro.glimmer.widget.CustomVideoPlayView.OnButtonClickListener
            public void onSkipClick() {
                this.this$0.binding.videoView.videoRelease();
                this.this$0.showLastFrameView();
            }
        });
        viewGlimmerEntryBinding.closeImageview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerEntryView.initListener$lambda$6$lambda$4(this.f$0, view);
            }
        });
        viewGlimmerEntryBinding.clickAreaView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerEntryView.initListener$lambda$6$lambda$5(viewGlimmerEntryBinding, this, view);
            }
        });
        viewGlimmerEntryBinding.videoView.getVideoPlayerView().addOnStateChangeListener(new VideoView.OnStateChangeListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$initListener$1$4
            @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
            public void onPlayStateChanged(int i) {
                if (i == 5) {
                    this.this$0.showLastFrameView();
                }
            }

            @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
            public void onPlayerStateChanged(int i) {
            }
        });
        this.binding.bottomSubtitleTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerEntryView.initListener$lambda$7(this.f$0, view);
            }
        });
        this.binding.ownedStarLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerEntryView.initListener$lambda$8(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6$lambda$4(GlimmerEntryView glimmerEntryView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Context context = glimmerEntryView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$6$lambda$5(ViewGlimmerEntryBinding viewGlimmerEntryBinding, GlimmerEntryView glimmerEntryView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        RelativeLayout starTipLayout = viewGlimmerEntryBinding.starTipLayout;
        Intrinsics.checkNotNullExpressionValue(starTipLayout, "starTipLayout");
        if (starTipLayout.getVisibility() == 8 && glimmerEntryView.videoPlayed) {
            viewGlimmerEntryBinding.videoView.getVideoPlayerView().release();
            glimmerEntryView.goGlimmerMainActivity();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$7(GlimmerEntryView glimmerEntryView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!glimmerEntryView.videoPlayed) {
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        glimmerAnalyticsUtils.trackWithCTAClick(glimmerEntryView.getAnalyticsHelper(), glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createVideoEndMap(), "learn_anniversary"));
        Object target = glimmerEntryView.getNavigationEntriesProvider().getHybridNavigationEntry(glimmerEntryView.getAcpUtils().getGlimmerH5Links().getKnowMoreAbout10thCelebration(), true).getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
        glimmerEntryView.getContext().startActivity((Intent) target);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$8(GlimmerEntryView glimmerEntryView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!glimmerEntryView.videoPlayed) {
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        glimmerAnalyticsUtils.trackWithCTAClick(glimmerEntryView.getAnalyticsHelper(), glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createVideoEndMap(), "had_already"));
        Object target = glimmerEntryView.getNavigationEntriesProvider().getHybridLoginNavigationEntry("API_GW").getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
        glimmerEntryView.loginResultLauncher.launch((Intent) target);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void loadLastFrameImage(String lastFrameImageUrl) {
        Glide.with(this.binding.getRoot().getContext()).asGif().load(Integer.valueOf(R$drawable.bg_last_frame)).into(this.binding.lastFrameImageviewFront);
        if (lastFrameImageUrl != null) {
            if (StringsKt.endsWith$default(lastFrameImageUrl, ".gif", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(Glide.with(this.binding.getRoot().getContext()).asGif().load(lastFrameImageUrl).into(this.binding.lastFrameImageview));
            } else {
                Intrinsics.checkNotNull(Glide.with(this.binding.getRoot().getContext()).load(lastFrameImageUrl).into(this.binding.lastFrameImageview));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void loginResultLauncher$lambda$0(GlimmerEntryView glimmerEntryView, Context context, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            glimmerEntryView.handlerStarFlowLogic(true);
        } else if (activityResult.getResultCode() == 0) {
            ActivityManager.getInstance().clearTop(GlimmerMainActivity.class, false);
            ((FragmentActivity) context).startActivity((Intent) glimmerEntryView.getNavigationEntriesProvider().getHybridNavigationEntry(glimmerEntryView.getAcpUtils().getGlimmerH5Links().getKnowMoreAbout10thCelebration(), false).getTarget());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onIntroVideoResponseEvent(GlimmerService.IntroVideoResponseEvent event) {
        GlimmerIntroVideo glimmerIntroVideo;
        IntroVideoData data;
        String networkError = null;
        if (event.isSuccess()) {
            IntroVideoResponse introVideoResponse = (IntroVideoResponse) event.getPayload();
            Boolean success = introVideoResponse != null ? introVideoResponse.getSuccess() : null;
            Intrinsics.checkNotNull(success);
            if (success.booleanValue()) {
                IntroVideoResponse introVideoResponse2 = (IntroVideoResponse) event.getPayload();
                if (introVideoResponse2 == null || (data = introVideoResponse2.getData()) == null) {
                    return;
                }
                LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
                Context context = this.binding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                boolean zIsSimpleChinese = languageChangeManager.isSimpleChinese(context);
                String videoCnUrl = zIsSimpleChinese ? data.getVideoCnUrl() : data.getVideoEnUrl();
                loadLastFrameImage(zIsSimpleChinese ? data.getImageCnUrl() : data.getImageEnUrl());
                autoPlayVideo(videoCnUrl);
                return;
            }
        }
        hidePageLoading();
        GlimmerBannerManager companion = GlimmerBannerManager.Companion.getInstance();
        Object context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context2;
        Properties glimmerContentProperties = getAcpUtils().getGlimmerContentProperties();
        if (glimmerContentProperties != null && (glimmerIntroVideo = glimmerContentProperties.getGlimmerIntroVideo()) != null) {
            networkError = glimmerIntroVideo.getNetworkError();
        }
        companion.showErrorBanner(fragmentActivity, networkError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUserStarStatusResponseEvent(GlimmerService.UserStarStatusEvent event) {
        UserStartStatusData data;
        if (event.isSuccess()) {
            UserStartStatusResponse userStartStatusResponse = (UserStartStatusResponse) event.getPayload();
            Boolean success = userStartStatusResponse != null ? userStartStatusResponse.getSuccess() : null;
            Intrinsics.checkNotNull(success);
            if (success.booleanValue()) {
                LinearLayoutCompat bottomSubtitleLayout = this.binding.bottomSubtitleLayout;
                Intrinsics.checkNotNullExpressionValue(bottomSubtitleLayout, "bottomSubtitleLayout");
                setBottomFeatures(bottomSubtitleLayout);
                UserStartStatusResponse userStartStatusResponse2 = (UserStartStatusResponse) event.getPayload();
                if (userStartStatusResponse2 != null && (data = userStartStatusResponse2.getData()) != null && data.getAlreadyHaveStar()) {
                    this.alreadyHaveStar = true;
                    Object context = getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((FragmentActivity) context), null, null, new AnonymousClass1(null), 3, null);
                    return;
                }
                this.alreadyHaveStar = false;
                if (!this.videoAlreadyPlay) {
                    requestVideoData();
                    return;
                }
                hidePageLoading();
                changeStarTipsLayout(true);
                this.countDownTimer = new CountDownTimer() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView.onUserStarStatusResponseEvent.2
                    {
                        super(3000L, 1000L);
                    }

                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        GlimmerEntryView.this.changeStarTipsLayout(false);
                    }

                    @Override // android.os.CountDownTimer
                    public void onTick(long j) {
                    }
                }.start();
                return;
            }
        }
        getAuthenticationManager().logout();
        handlerStarFlowLogic(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestUserStarsService() {
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((FragmentActivity) context), null, null, new C03711(null), 3, null);
    }

    private final void requestVideoData() {
        this.videoAlreadyPlay = true;
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((FragmentActivity) context), null, null, new C03721(null), 3, null);
    }

    private final void setBottomFeatures(LinearLayoutCompat layout) {
        int i;
        int i2 = getResources().getDisplayMetrics().widthPixels;
        ViewGroup.LayoutParams layoutParams = layout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat.LayoutParams");
        LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) layoutParams;
        ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
        if (this.binding.ownedStarLayout.getVisibility() == 0) {
            i = (int) (i2 * 0.45f);
        } else {
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            Context context = layout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ((LinearLayout.LayoutParams) layoutParams2).leftMargin = densityUtils.dipToPx(context, 30.0f);
            Context context2 = layout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ((LinearLayout.LayoutParams) layoutParams2).rightMargin = densityUtils.dipToPx(context2, 30.0f);
            i = -2;
        }
        ((LinearLayout.LayoutParams) layoutParams2).width = i;
        ((LinearLayout.LayoutParams) layoutParams2).height = -1;
        int dimensionPixelSize = layout.getResources().getDimensionPixelSize(R.dimen.margin_little);
        int dimensionPixelSize2 = layout.getResources().getDimensionPixelSize(R.dimen.margin_little);
        layout.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        layout.setLayoutParams(layoutParams2);
    }

    private final void showLastFrameImage() {
        this.binding.lastFrameLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLastFrameView() {
        GlimmerIntroVideo glimmerIntroVideo;
        this.videoPlayed = true;
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        glimmerAnalyticsUtils.trackWithPageView(getAnalyticsHelper(), glimmerAnalyticsUtils.createVideoEndMap());
        NetworkStateUtils networkStateUtils = NetworkStateUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!networkStateUtils.checkNetworkAvailable(context)) {
            GlimmerBannerManager companion = GlimmerBannerManager.Companion.getInstance();
            Object context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context2;
            Properties glimmerContentProperties = getAcpUtils().getGlimmerContentProperties();
            companion.showErrorBanner(fragmentActivity, (glimmerContentProperties == null || (glimmerIntroVideo = glimmerContentProperties.getGlimmerIntroVideo()) == null) ? null : glimmerIntroVideo.getNetworkError());
        }
        hideVideoLayout();
        showLastFrameImage();
    }

    private final void showPageLoading() {
        this.binding.loadingLayout.getRoot().setVisibility(0);
    }

    public final void backToLanding() {
        setVisibility(0);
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

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final CocosJSManager getCocosJSManager() {
        CocosJSManager cocosJSManager = this.cocosJSManager;
        if (cocosJSManager != null) {
            return cocosJSManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cocosJSManager");
        return null;
    }

    public final GlimmerService getGlimmerService() {
        GlimmerService glimmerService = this.glimmerService;
        if (glimmerService != null) {
            return glimmerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glimmerService");
        return null;
    }

    public final GlimmerNavigationEntriesProvider getNavigationEntriesProvider() {
        GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider = this.navigationEntriesProvider;
        if (glimmerNavigationEntriesProvider != null) {
            return glimmerNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    public final void handlerStarFlowLogic(boolean fromLogin) {
        if (!getAuthenticationManager().isUserAuthenticated()) {
            this.binding.ownedStarLayout.setVisibility(0);
            this.binding.bottomSubtitleLayout.setGravity(17);
            requestVideoData();
        } else {
            this.binding.ownedStarLayout.setVisibility(8);
            this.binding.bottomSubtitleLayout.setGravity(17);
            if (fromLogin) {
                showPageLoading();
            }
            requestUserStarsService();
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setCocosJSManager(CocosJSManager cocosJSManager) {
        Intrinsics.checkNotNullParameter(cocosJSManager, "<set-?>");
        this.cocosJSManager = cocosJSManager;
    }

    public final void setGlimmerService(GlimmerService glimmerService) {
        Intrinsics.checkNotNullParameter(glimmerService, "<set-?>");
        this.glimmerService = glimmerService;
    }

    public final void setNavigationEntriesProvider(GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(glimmerNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = glimmerNavigationEntriesProvider;
    }

    public final void videoOnPause() {
        this.binding.videoView.getVideoPlayerView().pause();
    }

    public final void videoOnRelease() {
        this.binding.videoView.getVideoPlayerView().release();
    }

    public final void videoOnResume() {
        this.binding.videoView.getVideoPlayerView().resume();
    }
}
