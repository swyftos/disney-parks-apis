package com.disney.wdpro.glimmer.widget;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.glimmer.databinding.LayoutVideoViewBinding;
import com.disney.wdpro.glimmer.di.GlimmerComponentProvider;
import com.disney.wdpro.glimmer.utils.GlimmerAnalyticsUtils;
import com.disney.wdpro.glimmer.utils.GlimmerBannerManager;
import com.disney.wdpro.glimmer.utils.VideoDownloader;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import com.disney.wdpro.media_player_lib.player.VideoView;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GlimmerIntroVideo;
import com.disney.wdpro.support.acp.model.Properties;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 82\u00020\u0001:\u000289B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0019J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0006\u0010 \u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#J\u0016\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020'J)\u0010(\u001a \u0012\f\u0012\n +*\u0004\u0018\u00010*0* +*\t\u0012\u0002\b\u00030)¨\u0006\u00010)¨\u0006\u0001¢\u0006\u0002\u0010,J<\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/2\b\u0010%\u001a\u0004\u0018\u00010#2\u0006\u00100\u001a\u00020#2\u0006\u0010&\u001a\u00020'2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001d02J\u0006\u00103\u001a\u00020\u001dJ\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u00020\u001dJ\u0006\u00107\u001a\u00020\u001dR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/glimmer/widget/CustomVideoPlayView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "viewBinding", "Lcom/disney/wdpro/glimmer/databinding/LayoutVideoViewBinding;", "onButtonClickListener", "Lcom/disney/wdpro/glimmer/widget/CustomVideoPlayView$OnButtonClickListener;", "downloader", "Lcom/disney/wdpro/glimmer/utils/VideoDownloader;", "setOnButtonClickListener", "", "listener", "initListeners", "videoRelease", "setSkipText", "text", "", "setUrlAndStartPlay", "url", "needControl", "", "getVideoPlayerView", "Lcom/disney/wdpro/media_player_lib/player/VideoView;", "Lcom/disney/wdpro/media_player_lib/player/AbstractPlayer;", "kotlin.jvm.PlatformType", "()Lcom/disney/wdpro/media_player_lib/player/VideoView;", "downloadVideoAndPlay", ActionFloatingViewItem.a, "Landroidx/fragment/app/FragmentActivity;", "saveVideoName", "downloadFailed", "Lkotlin/Function1;", "cancelCurrentDownload", "getBackLayout", "Landroid/widget/RelativeLayout;", "showSkip", "hideSkip", "Companion", "OnButtonClickListener", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomVideoPlayView extends ConstraintLayout {

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AnalyticsHelper analyticsHelper;
    private final VideoDownloader downloader;
    private OnButtonClickListener onButtonClickListener;
    private final LayoutVideoViewBinding viewBinding;

    public interface OnButtonClickListener {
        void onSkipClick();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomVideoPlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomVideoPlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.downloader = new VideoDownloader();
        ComponentCallbacks2 application = ((Activity) context).getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.glimmer.di.GlimmerComponentProvider");
        ((GlimmerComponentProvider) application).getGlimmerComponent().inject(this);
        LayoutVideoViewBinding layoutVideoViewBindingInflate = LayoutVideoViewBinding.inflate(LayoutInflater.from(context), this, true);
        this.viewBinding = layoutVideoViewBindingInflate;
        initListeners();
        layoutVideoViewBindingInflate.videoView.setScreenScaleType(0);
    }

    public /* synthetic */ CustomVideoPlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadVideoAndPlay$lambda$3(Function1 function1, FragmentActivity fragmentActivity, CustomVideoPlayView customVideoPlayView, boolean z, String str, String str2) {
        GlimmerIntroVideo glimmerIntroVideo;
        function1.invoke(Boolean.valueOf(str == null));
        if (str == null) {
            GlimmerBannerManager companion = GlimmerBannerManager.Companion.getInstance();
            Properties glimmerContentProperties = customVideoPlayView.getAcpUtils().getGlimmerContentProperties();
            companion.showErrorBanner(fragmentActivity, (glimmerContentProperties == null || (glimmerIntroVideo = glimmerContentProperties.getGlimmerIntroVideo()) == null) ? null : glimmerIntroVideo.getNetworkError());
        } else {
            if (z) {
                customVideoPlayView.hideSkip();
            }
            GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
            glimmerAnalyticsUtils.trackWithPageView(customVideoPlayView.getAnalyticsHelper(), glimmerAnalyticsUtils.createVideoStartMap());
            customVideoPlayView.setUrlAndStartPlay(str, z);
        }
        return Unit.INSTANCE;
    }

    private final void initListeners() {
        this.viewBinding.skipTextview.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.widget.CustomVideoPlayView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomVideoPlayView.initListeners$lambda$1$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$1$lambda$0(CustomVideoPlayView customVideoPlayView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnButtonClickListener onButtonClickListener = customVideoPlayView.onButtonClickListener;
        if (onButtonClickListener != null) {
            onButtonClickListener.onSkipClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void cancelCurrentDownload() {
        this.downloader.cancelCurrentDownload();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void downloadVideoAndPlay(final FragmentActivity activity, String url, String saveVideoName, final boolean needControl, final Function1 downloadFailed) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(saveVideoName, "saveVideoName");
        Intrinsics.checkNotNullParameter(downloadFailed, "downloadFailed");
        this.downloader.downloadVideo(activity, url, saveVideoName, new Function2() { // from class: com.disney.wdpro.glimmer.widget.CustomVideoPlayView$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CustomVideoPlayView.downloadVideoAndPlay$lambda$3(downloadFailed, activity, this, needControl, (String) obj, (String) obj2);
            }
        });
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

    public final RelativeLayout getBackLayout() {
        RelativeLayout backLayout = this.viewBinding.backLayout;
        Intrinsics.checkNotNullExpressionValue(backLayout, "backLayout");
        return backLayout;
    }

    public final VideoView getVideoPlayerView() {
        VideoView videoView = this.viewBinding.videoView;
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        return videoView;
    }

    public final void hideSkip() {
        this.viewBinding.skipTextview.setVisibility(8);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    public final void setOnButtonClickListener(OnButtonClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onButtonClickListener = listener;
    }

    public final void setSkipText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.viewBinding.skipTextview.setText(text);
    }

    public final void setUrlAndStartPlay(String url, boolean needControl) {
        Intrinsics.checkNotNullParameter(url, "url");
        VideoView videoView = this.viewBinding.videoView;
        if (needControl) {
            StandardVideoController standardVideoController = new StandardVideoController(videoView.getContext());
            Context context = videoView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlimmerSeekBarControlView glimmerSeekBarControlView = new GlimmerSeekBarControlView(context, null, 0, 6, null);
            Context context2 = videoView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            GlimmerCompleteView glimmerCompleteView = new GlimmerCompleteView(context2, null, 0, 6, null);
            standardVideoController.addControlComponent(glimmerSeekBarControlView);
            standardVideoController.addControlComponent(glimmerCompleteView);
            standardVideoController.setDismissTimeout(3000);
            videoView.setVideoController(standardVideoController);
        }
        videoView.setUrl(url);
        videoView.start();
    }

    public final void showSkip() {
        this.viewBinding.skipTextview.setVisibility(0);
    }

    public final void videoRelease() {
        this.viewBinding.videoView.release();
    }
}
