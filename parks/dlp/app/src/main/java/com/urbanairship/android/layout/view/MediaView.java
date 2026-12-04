package com.urbanairship.android.layout.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.google.common.primitives.Ints;
import com.google.firebase.messaging.Constants;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.android.layout.environment.SharedState;
import com.urbanairship.android.layout.environment.State;
import com.urbanairship.android.layout.environment.ViewEnvironment;
import com.urbanairship.android.layout.model.Background;
import com.urbanairship.android.layout.model.ItemProperties;
import com.urbanairship.android.layout.model.MediaModel;
import com.urbanairship.android.layout.property.HorizontalPosition;
import com.urbanairship.android.layout.property.MediaFit;
import com.urbanairship.android.layout.property.MediaType;
import com.urbanairship.android.layout.property.VerticalPosition;
import com.urbanairship.android.layout.property.Video;
import com.urbanairship.android.layout.util.CachedImage;
import com.urbanairship.android.layout.util.ImageCache;
import com.urbanairship.android.layout.util.LayoutUtils;
import com.urbanairship.android.layout.util.StringExtensionsKt;
import com.urbanairship.android.layout.util.ThomasImageSizeResolver;
import com.urbanairship.android.layout.util.ViewExtensionsKt;
import com.urbanairship.android.layout.widget.CropImageView;
import com.urbanairship.android.layout.widget.ShrinkableView;
import com.urbanairship.android.layout.widget.TappableView;
import com.urbanairship.android.layout.widget.TouchAwareWebView;
import com.urbanairship.app.FilteredActivityListener;
import com.urbanairship.app.SimpleActivityListener;
import com.urbanairship.images.ImageLoader;
import com.urbanairship.images.ImageRequestOptions;
import com.urbanairship.util.ManifestUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u000f\b\u0000\u0018\u0000 +2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004+,-.B'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\bH\u0003J\b\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0014J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020 0*H\u0016R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001b\u001a\u00020\u001c*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/urbanairship/android/layout/view/MediaView;", "Landroid/widget/FrameLayout;", "Lcom/urbanairship/android/layout/view/BaseView;", "Lcom/urbanairship/android/layout/widget/TappableView;", "Lcom/urbanairship/android/layout/widget/ShrinkableView;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", TCEventPropertiesNames.TCD_MODEL, "Lcom/urbanairship/android/layout/model/MediaModel;", "viewEnvironment", "Lcom/urbanairship/android/layout/environment/ViewEnvironment;", "itemProperties", "Lcom/urbanairship/android/layout/model/ItemProperties;", "(Landroid/content/Context;Lcom/urbanairship/android/layout/model/MediaModel;Lcom/urbanairship/android/layout/environment/ViewEnvironment;Lcom/urbanairship/android/layout/model/ItemProperties;)V", "activityListener", "com/urbanairship/android/layout/view/MediaView$activityListener$1", "Lcom/urbanairship/android/layout/view/MediaView$activityListener$1;", "filteredActivityListener", "Lcom/urbanairship/app/FilteredActivityListener;", "imageView", "Lcom/urbanairship/android/layout/widget/CropImageView;", "newBackground", "Lcom/urbanairship/android/layout/model/Background;", "visibilityChangeListener", "Lcom/urbanairship/android/layout/view/BaseView$VisibilityChangeListener;", "webView", "Lcom/urbanairship/android/layout/widget/TouchAwareWebView;", "videoStyle", "", "getVideoStyle", "(Lcom/urbanairship/android/layout/model/MediaModel;)Ljava/lang/String;", "configureImageView", "", "configureWebView", "isShrinkable", "", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "", "taps", "Lkotlinx/coroutines/flow/Flow;", "Companion", "FixedAspectRatioFrameLayout", "MediaWebViewClient", "WebViewListener", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaView.kt\ncom/urbanairship/android/layout/view/MediaView\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,674:1\n17#2:675\n19#2:679\n49#2,3:680\n46#3:676\n51#3:678\n105#4:677\n93#5,13:683\n93#5,13:696\n*S KotlinDebug\n*F\n+ 1 MediaView.kt\ncom/urbanairship/android/layout/view/MediaView\n*L\n157#1:675\n157#1:679\n157#1:680,3\n157#1:676\n157#1:678\n157#1:677\n186#1:683,13\n276#1:696,13\n*E\n"})
public final class MediaView extends FrameLayout implements BaseView, TappableView, ShrinkableView {
    private final MediaView$activityListener$1 activityListener;
    private final FilteredActivityListener filteredActivityListener;
    private CropImageView imageView;
    private final ItemProperties itemProperties;
    private Background newBackground;
    private final ViewEnvironment viewEnvironment;
    private BaseView.VisibilityChangeListener visibilityChangeListener;
    private TouchAwareWebView webView;
    private static final String VIDEO_HTML_FORMAT = "<body style=\"margin:0\">\n    <video id=\"video\" playsinline %s %s %s %s height=\"100%%\" width=\"100%%\" src=\"%s\" style=\"%s\"></video>\n    <script>\n        let videoElement = document.getElementById(\"video\");\n\n        document.addEventListener(\"visibilitychange\", () => {\n          if (document.visibilityState === \"visible\") {\n            // Autoplaying code placeholder\n            %s\n          } else {\n            videoElement.pause();\n          }\n        });\n\n        videoElement.addEventListener(\"canplay\", (event) => {\n          VideoListenerInterface.onVideoReady();\n        });\n    </script>\n</body>";
    private static final String VIDEO_AUTO_PLAYING_JS_CODE = "videoElement.currentTime = 0;\nvideoElement.load();";
    private static final String IMAGE_HTML_FORMAT = "<body style=\"margin:0\">\n    <img height=\"100%%\" width=\"100%%\" src=\"%s\"/>\n</body>";
    private static final String YOUTUBE_HTML_FORMAT = "<body style=\"margin:0\">\n    <!-- 1. The <iframe> (and video player) will replace this <div> tag. -->\n    <div id=\"player\"></div>\n\n    <script>\n      // 2. This code loads the IFrame Player API code asynchronously.\n      var tag = document.createElement('script');\n\n      tag.src = \"https://www.youtube.com/iframe_api\";\n      var firstScriptTag = document.getElementsByTagName('script')[0];\n      firstScriptTag.parentNode.insertBefore(tag, firstScriptTag);\n\n      // 3. This function creates an <iframe> (and YouTube player)\n      //    after the API code downloads.\n      var player;\n      function onYouTubeIframeAPIReady() {\n        player = new YT.Player('player', {\n          height: '100%%',\n          width: '100%%',\n          videoId: '%s',\n          playerVars: {\n            'playsinline': 1,\n            'modestbranding': 1,\n            'controls': %s,\n            'autoplay': %s,\n            'mute': %s,\n            'loop': %s\n          },\n          events: {\n            'onReady': onPlayerReady\n          }\n        });\n      }\n\n      // 4. The API will call this function when the video player is ready.\n      function onPlayerReady(event) {\n        VideoListenerInterface.onVideoReady();\n        // Autoplaying code placeholder\n        %s\n      }\n    </script>\n</body>";
    private static final String YOUTUBE_AUTO_PLAYING_JS_CODE = "event.target.playVideo();\n\ndocument.addEventListener(\"visibilitychange\", () => {\n  if (document.visibilityState === \"visible\") {\n    event.target.seekTo(0, false);\n    event.target.playVideo();\n  } else {\n    event.target.pauseVideo();\n  }\n});";
    private static final Regex YOUTUBE_ID_RE = new Regex("embed/([a-zA-Z0-9_-]+).*");
    private static final String VIMEO_HTML_FORMAT = "<body style=\"margin:0\">\n\n  <iframe id=\"vimeoIframe\" src=\"%s&playsinline=1\"\n    width=\"100%%\" height=\"100%%\" frameborder=\"0\"\n    webkitallowfullscreen mozallowfullscreen allowfullscreen></iframe>\n\n  <script src=\"https://player.vimeo.com/api/player.js\"></script>\n  <script>\n    const vimeoIframe = document.querySelector('%%23vimeoIframe');\n    const vimeoPlayer = new Vimeo.Player(vimeoIframe);\n\n    vimeoPlayer.ready().then(function() {\n        VideoListenerInterface.onVideoReady();\n\n        // Autoplaying code placeholder\n        %s\n    });\n  </script>\n</body>";
    private static final String VIMEO_AUTO_PLAYING_JS_CODE = "vimeoPlayer.play();\n\ndocument.addEventListener(\"visibilitychange\", () => {\n  if (document.visibilityState === \"visible\") {\n    vimeoPlayer.setCurrentTime(0);\n    vimeoPlayer.play();\n  } else {\n    vimeoPlayer.pause();\n  }\n});";

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.VIMEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaType.YOUTUBE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HorizontalPosition.values().length];
            try {
                iArr2[HorizontalPosition.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HorizontalPosition.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HorizontalPosition.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[VerticalPosition.values().length];
            try {
                iArr3[VerticalPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[VerticalPosition.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[VerticalPosition.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[MediaFit.values().length];
            try {
                iArr4[MediaFit.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[MediaFit.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[MediaFit.CENTER_CROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[MediaFit.FIT_CROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    @Override // com.urbanairship.android.layout.widget.ShrinkableView
    public boolean isShrinkable() {
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.urbanairship.android.layout.view.MediaView$activityListener$1, com.urbanairship.app.ActivityListener] */
    public MediaView(@NotNull Context context, @NotNull final MediaModel mediaModel, @NotNull ViewEnvironment viewEnvironment, @Nullable ItemProperties itemProperties) throws NoWhenBranchMatchedException {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(mediaModel, TCEventPropertiesNames.TCD_MODEL);
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        this.viewEnvironment = viewEnvironment;
        this.itemProperties = itemProperties;
        ?? r2 = new SimpleActivityListener() { // from class: com.urbanairship.android.layout.view.MediaView$activityListener$1
            @Override // com.urbanairship.app.SimpleActivityListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                TouchAwareWebView touchAwareWebView = this.this$0.webView;
                if (touchAwareWebView != null) {
                    touchAwareWebView.onPause();
                }
            }

            @Override // com.urbanairship.app.SimpleActivityListener, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                TouchAwareWebView touchAwareWebView = this.this$0.webView;
                if (touchAwareWebView != null) {
                    touchAwareWebView.onResume();
                }
            }
        };
        this.activityListener = r2;
        this.filteredActivityListener = new FilteredActivityListener(r2, viewEnvironment.hostingActivityPredicate());
        setId(mediaModel.getViewId());
        setClipToOutline(true);
        int i = WhenMappings.$EnumSwitchMapping$0[mediaModel.getViewInfo().getMediaType().ordinal()];
        if (i == 1) {
            configureImageView(mediaModel);
        } else if (i == 2 || i == 3 || i == 4) {
            SharedState<State.Pager> pagerState = mediaModel.getPagerState();
            if (pagerState != null) {
                pagerState.update(new Function1() { // from class: com.urbanairship.android.layout.view.MediaView.1
                    public final State.Pager invoke(State.Pager pager) {
                        Intrinsics.checkNotNullParameter(pager, "state");
                        return pager.copyWithMediaPaused(true);
                    }
                });
            }
            configureWebView(mediaModel);
        }
        mediaModel.setListener$urbanairship_layout_release(new MediaModel.Listener() { // from class: com.urbanairship.android.layout.view.MediaView.2

            /* JADX INFO: renamed from: com.urbanairship.android.layout.view.MediaView$2$WhenMappings */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MediaType.values().length];
                    try {
                        iArr[MediaType.VIDEO.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[MediaType.YOUTUBE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[MediaType.VIMEO.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.urbanairship.android.layout.model.MediaModel.Listener
            public void onPause() {
                String str;
                TouchAwareWebView touchAwareWebView;
                int i2 = WhenMappings.$EnumSwitchMapping$0[mediaModel.getViewInfo().getMediaType().ordinal()];
                if (i2 == 1) {
                    str = "videoElement.pause();";
                } else if (i2 == 2) {
                    str = "player.pauseVideo();";
                } else {
                    str = i2 != 3 ? null : "vimeoPlayer.pause();";
                }
                if (str == null || (touchAwareWebView = this.webView) == null) {
                    return;
                }
                touchAwareWebView.evaluateJavascript(str, null);
            }

            @Override // com.urbanairship.android.layout.model.MediaModel.Listener
            public void onResume() {
                String str;
                TouchAwareWebView touchAwareWebView;
                Video video = mediaModel.getViewInfo().getVideo();
                if (video == null || !video.getAutoplay()) {
                    return;
                }
                int i2 = WhenMappings.$EnumSwitchMapping$0[mediaModel.getViewInfo().getMediaType().ordinal()];
                if (i2 == 1) {
                    str = "videoElement.play();";
                } else if (i2 == 2) {
                    str = "player.playVideo();";
                } else {
                    str = i2 != 3 ? null : "vimeoPlayer.play();";
                }
                if (str == null || (touchAwareWebView = this.webView) == null) {
                    return;
                }
                touchAwareWebView.evaluateJavascript(str, null);
            }

            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setVisibility(boolean visible) {
                this.setVisibility(visible ? 0 : 8);
            }

            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setEnabled(boolean enabled) {
                this.setEnabled(enabled);
            }

            /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.google.android.material.imageview.ShapeableImageView, com.urbanairship.android.layout.widget.CropImageView] */
            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setBackground(@Nullable Background old, @NotNull Background background) {
                Unit unit;
                Intrinsics.checkNotNullParameter(background, "new");
                TouchAwareWebView touchAwareWebView = this.webView;
                if (touchAwareWebView == null) {
                    ?? r4 = this.imageView;
                    if (r4 != 0) {
                        LayoutUtils.applyMediaImageBorderAndBackground(r4, r4.getBackground(), background.getBorder(), background.getColor());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                } else {
                    LayoutUtils.applyMediaVideoBorderAndBackground(this, touchAwareWebView.getBackground(), background.getBorder(), background.getColor());
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    this.newBackground = background;
                }
            }
        });
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/android/layout/view/MediaView$WebViewListener;", "", TCEventPropertiesNames.TCD_MODEL, "Lcom/urbanairship/android/layout/model/MediaModel;", "(Lcom/urbanairship/android/layout/model/MediaModel;)V", "onVideoReady", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class WebViewListener {
        private final MediaModel model;

        public WebViewListener(@NotNull MediaModel mediaModel) {
            Intrinsics.checkNotNullParameter(mediaModel, TCEventPropertiesNames.TCD_MODEL);
            this.model = mediaModel;
        }

        public final void onVideoReady() {
            SharedState<State.Pager> pagerState = this.model.getPagerState();
            if (pagerState != null) {
                pagerState.update(new Function1() { // from class: com.urbanairship.android.layout.view.MediaView$WebViewListener$onVideoReady$1
                    public final State.Pager invoke(State.Pager pager) {
                        Intrinsics.checkNotNullParameter(pager, "state");
                        return pager.copyWithMediaPaused(false);
                    }
                });
            }
        }
    }

    @Override // com.urbanairship.android.layout.widget.TappableView
    @NotNull
    public Flow<Unit> taps() {
        final Flow<MotionEvent> flow;
        TouchAwareWebView touchAwareWebView = this.webView;
        if (touchAwareWebView != null && (flow = touchAwareWebView.touchEvents()) != null) {
            final Flow<MotionEvent> flow2 = new Flow<MotionEvent>() { // from class: com.urbanairship.android.layout.view.MediaView$taps$$inlined$filter$1

                /* JADX INFO: renamed from: com.urbanairship.android.layout.view.MediaView$taps$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaView.kt\ncom/urbanairship/android/layout/view/MediaView\n*L\n1#1,218:1\n18#2:219\n19#2:221\n157#3:220\n*E\n"})
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.urbanairship.android.layout.view.MediaView$taps$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.urbanairship.android.layout.view.MediaView$taps$$inlined$filter$1$2", f = "MediaView.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Nullable
                    public final Object emit(Object obj, @NotNull Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            if (ViewExtensionsKt.isActionUp((MotionEvent) obj)) {
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Nullable
                public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                    Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
            return new Flow<Unit>() { // from class: com.urbanairship.android.layout.view.MediaView$taps$$inlined$map$1

                /* JADX INFO: renamed from: com.urbanairship.android.layout.view.MediaView$taps$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MediaView.kt\ncom/urbanairship/android/layout/view/MediaView\n*L\n1#1,218:1\n50#2:219\n157#3:220\n*E\n"})
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.urbanairship.android.layout.view.MediaView$taps$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    @DebugMetadata(c = "com.urbanairship.android.layout.view.MediaView$taps$$inlined$map$1$2", f = "MediaView.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Nullable
                    public final Object emit(Object obj, @NotNull Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Nullable
                public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                    Object objCollect = flow2.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            };
        }
        AppCompatImageView appCompatImageView = this.imageView;
        if (appCompatImageView != null) {
            return ViewExtensionsKt.debouncedClicks$default(appCompatImageView, 0L, 1, null);
        }
        Flow<Unit> flowEmptyFlow = FlowKt.emptyFlow();
        UALog.d("MediaView.clicks() was collected before child views were ready!", new Object[0]);
        return flowEmptyFlow;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        BaseView.VisibilityChangeListener visibilityChangeListener = this.visibilityChangeListener;
        if (visibilityChangeListener != null) {
            visibilityChangeListener.onVisibilityChanged(visibility);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.widget.ImageView, com.google.android.material.imageview.ShapeableImageView, com.urbanairship.android.layout.widget.CropImageView] */
    private final void configureImageView(final MediaModel model) throws NoWhenBranchMatchedException {
        String url;
        ImageCache imageCache = this.viewEnvironment.getImageCache();
        final CachedImage cachedImage = imageCache != null ? imageCache.get(model.getViewInfo().getUrl()) : null;
        if (cachedImage == null || (url = cachedImage.getPath()) == null) {
            url = model.getViewInfo().getUrl();
        }
        final String str = url;
        if (!StringsKt.endsWith$default(str, ".svg", false, 2, (Object) null)) {
            if (!isAttachedToWindow()) {
                addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.urbanairship.android.layout.view.MediaView$configureImageView$$inlined$doOnAttach$1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NotNull View view) {
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, android.widget.ImageView, com.google.android.material.imageview.ShapeableImageView, com.urbanairship.android.layout.widget.CropImageView] */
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
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NotNull View view) throws NoWhenBranchMatchedException {
                        this.removeOnAttachStateChangeListener(this);
                        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
                        Context context = this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ?? cropImageView = new CropImageView(context, null, 0, 6, null);
                        cropImageView.setId(model.getMediaViewId());
                        cropImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        cropImageView.setAdjustViewBounds(true);
                        cropImageView.setClipToOutline(true);
                        if (this.newBackground != null) {
                            LayoutUtils.applyMediaImageBorderAndBackground(cropImageView, cropImageView.getBackground(), model.getViewInfo().getBorder(), model.getViewInfo().getBackgroundColor());
                        }
                        if (model.getViewInfo().getMediaFit() == MediaFit.FIT_CROP) {
                            cropImageView.setParentLayoutParams(layoutParams);
                            cropImageView.setImagePosition(model.getViewInfo().getPosition());
                        } else {
                            cropImageView.setScaleType(model.getViewInfo().getMediaFit().getScaleType());
                        }
                        cropImageView.setImportantForAccessibility(2);
                        MediaModel mediaModel = model;
                        Context context2 = cropImageView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        StringExtensionsKt.ifNotEmpty(mediaModel.contentDescription(context2), new MediaView$configureImageView$1$iv$1$2(cropImageView, model));
                        this.imageView = cropImageView;
                        this.addView(cropImageView);
                        MediaView.configureImageView$lambda$5$loadImage(this, cachedImage, cropImageView, new Ref.BooleanRef(), str);
                    }
                });
                return;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ?? cropImageView = new CropImageView(context, null, 0, 6, null);
            cropImageView.setId(model.getMediaViewId());
            cropImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            cropImageView.setAdjustViewBounds(true);
            cropImageView.setClipToOutline(true);
            if (this.newBackground != null) {
                LayoutUtils.applyMediaImageBorderAndBackground(cropImageView, cropImageView.getBackground(), model.getViewInfo().getBorder(), model.getViewInfo().getBackgroundColor());
            }
            if (model.getViewInfo().getMediaFit() == MediaFit.FIT_CROP) {
                cropImageView.setParentLayoutParams(layoutParams);
                cropImageView.setImagePosition(model.getViewInfo().getPosition());
            } else {
                cropImageView.setScaleType(model.getViewInfo().getMediaFit().getScaleType());
            }
            cropImageView.setImportantForAccessibility(2);
            Context context2 = cropImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            StringExtensionsKt.ifNotEmpty(model.contentDescription(context2), new MediaView$configureImageView$1$iv$1$2(cropImageView, model));
            this.imageView = cropImageView;
            addView(cropImageView);
            configureImageView$lambda$5$loadImage(this, cachedImage, cropImageView, new Ref.BooleanRef(), str);
            return;
        }
        configureWebView(model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void configureImageView$lambda$5$loadImage(final MediaView mediaView, final CachedImage cachedImage, final CropImageView cropImageView, final Ref.BooleanRef booleanRef, final String str) {
        ImageRequestOptions.Builder builderNewBuilder = ImageRequestOptions.newBuilder(str);
        ItemProperties itemProperties = mediaView.itemProperties;
        ImageRequestOptions imageRequestOptionsBuild = builderNewBuilder.setImageSizeResolver(new ThomasImageSizeResolver(itemProperties != null ? itemProperties.getSize() : null, cachedImage != null ? cachedImage.getSize() : null)).setImageLoadedCallback(new ImageLoader.ImageLoadedCallback() { // from class: com.urbanairship.android.layout.view.MediaView$configureImageView$1$loadImage$options$1
            public final void onImageLoaded(boolean z) {
                if (z) {
                    booleanRef.element = true;
                    return;
                }
                final MediaView mediaView2 = mediaView;
                final Ref.BooleanRef booleanRef2 = booleanRef;
                final String str2 = str;
                final CachedImage cachedImage2 = cachedImage;
                final CropImageView cropImageView2 = cropImageView;
                mediaView2.visibilityChangeListener = new BaseView.VisibilityChangeListener() { // from class: com.urbanairship.android.layout.view.MediaView$configureImageView$1$loadImage$options$1.1
                    @Override // com.urbanairship.android.layout.view.BaseView.VisibilityChangeListener
                    public void onVisibilityChanged(int visibility) {
                        if (visibility == 0) {
                            Ref.BooleanRef booleanRef3 = booleanRef2;
                            if (booleanRef3.element) {
                                return;
                            }
                            MediaView.configureImageView$lambda$5$loadImage(mediaView2, cachedImage2, cropImageView2, booleanRef3, str2);
                        }
                    }
                };
            }
        }).build();
        Intrinsics.checkNotNullExpressionValue(imageRequestOptionsBuild, "build(...)");
        UAirship.shared().getImageLoader().load(mediaView.getContext(), cropImageView, imageRequestOptionsBuild);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void configureWebView(final MediaModel model) throws NoWhenBranchMatchedException {
        ViewGroup viewGroup;
        Video video;
        final FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout;
        Double aspectRatio;
        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout2;
        Double aspectRatio2;
        this.viewEnvironment.getActivityMonitor().addActivityListener(this.filteredActivityListener);
        WebViewListener webViewListener = new WebViewListener(model);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final TouchAwareWebView touchAwareWebView = new TouchAwareWebView(context, webViewListener);
        touchAwareWebView.setId(model.getMediaViewId());
        this.webView = touchAwareWebView;
        touchAwareWebView.setWebChromeClient(this.viewEnvironment.webChromeClientFactory().create());
        touchAwareWebView.addJavascriptInterface(touchAwareWebView.getJavascriptInterface(), "VideoListenerInterface");
        int i = WhenMappings.$EnumSwitchMapping$0[model.getViewInfo().getMediaType().ordinal()];
        if (i == 1) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            frameLayout.setLayoutParams(layoutParams);
            viewGroup = frameLayout;
        } else if (i == 2) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            fixedAspectRatioFrameLayout = new FixedAspectRatioFrameLayout(context2);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.gravity = 17;
            fixedAspectRatioFrameLayout.setLayoutParams(layoutParams2);
            if (!fixedAspectRatioFrameLayout.isAttachedToWindow()) {
                fixedAspectRatioFrameLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.urbanairship.android.layout.view.MediaView$configureWebView$lambda$10$$inlined$doOnAttach$1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(@NotNull View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(@NotNull View view) {
                        Double aspectRatio3;
                        fixedAspectRatioFrameLayout.removeOnAttachStateChangeListener(this);
                        ViewGroup.LayoutParams layoutParams3 = this.getLayoutParams();
                        boolean z = layoutParams3.width == -2;
                        boolean z2 = layoutParams3.height == -2;
                        if (z || z2) {
                            Video video2 = model.getViewInfo().getVideo();
                            if (video2 == null || (aspectRatio3 = video2.getAspectRatio()) == null) {
                                return;
                            }
                            fixedAspectRatioFrameLayout.setAspectRatio(Float.valueOf((float) aspectRatio3.doubleValue()));
                            return;
                        }
                        fixedAspectRatioFrameLayout.setAspectRatio(null);
                    }
                });
                viewGroup = fixedAspectRatioFrameLayout;
            } else {
                ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
                boolean z = layoutParams3.width == -2;
                boolean z2 = layoutParams3.height == -2;
                if (z || z2) {
                    Video video2 = model.getViewInfo().getVideo();
                    viewGroup = fixedAspectRatioFrameLayout;
                    if (video2 != null && (aspectRatio = video2.getAspectRatio()) != null) {
                        viewGroup = fixedAspectRatioFrameLayout;
                        fixedAspectRatioFrameLayout.setAspectRatio(Float.valueOf((float) aspectRatio.doubleValue()));
                        viewGroup = fixedAspectRatioFrameLayout;
                    }
                } else {
                    fixedAspectRatioFrameLayout.setAspectRatio(null);
                    viewGroup = fixedAspectRatioFrameLayout;
                }
            }
        } else if (i == 3 || i == 4) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            fixedAspectRatioFrameLayout2 = new FixedAspectRatioFrameLayout(context3);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams4.gravity = 17;
            fixedAspectRatioFrameLayout2.setLayoutParams(layoutParams4);
            Video video3 = model.getViewInfo().getVideo();
            viewGroup = fixedAspectRatioFrameLayout2;
            if (video3 != null && (aspectRatio2 = video3.getAspectRatio()) != null) {
                viewGroup = fixedAspectRatioFrameLayout2;
                fixedAspectRatioFrameLayout2.setAspectRatio(Float.valueOf((float) aspectRatio2.doubleValue()));
                viewGroup = fixedAspectRatioFrameLayout2;
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        viewGroup = fixedAspectRatioFrameLayout;
        viewGroup = fixedAspectRatioFrameLayout2;
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams5.gravity = 17;
        viewGroup.addView(this.webView, layoutParams5);
        final ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setIndeterminate(true);
        progressBar.setId(R.id.progress);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = 17;
        viewGroup.addView(progressBar, layoutParams6);
        touchAwareWebView.setBackgroundColor(0);
        WebSettings settings = touchAwareWebView.getSettings();
        if (model.getViewInfo().getMediaType() == MediaType.VIDEO && (video = model.getViewInfo().getVideo()) != null && video.getAutoplay()) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        settings.setJavaScriptEnabled(true);
        if (ManifestUtils.shouldEnableLocalStorage()) {
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
        }
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowContentAccess(false);
        final WeakReference weakReference = new WeakReference(touchAwareWebView);
        Runnable runnable = new Runnable() { // from class: com.urbanairship.android.layout.view.MediaView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MediaView.configureWebView$lambda$23(weakReference, model, this);
            }
        };
        setImportantForAccessibility(2);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        StringExtensionsKt.ifNotEmpty(model.contentDescription(context4), new Function1() { // from class: com.urbanairship.android.layout.view.MediaView.configureWebView.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                touchAwareWebView.setContentDescription(str);
                if (Intrinsics.areEqual(model.getViewInfo().getAccessibilityHidden(), Boolean.TRUE)) {
                    return;
                }
                touchAwareWebView.setImportantForAccessibility(1);
            }
        });
        touchAwareWebView.setVisibility(4);
        touchAwareWebView.setWebViewClient(new MediaWebViewClient(runnable) { // from class: com.urbanairship.android.layout.view.MediaView.configureWebView.3
            @Override // com.urbanairship.android.layout.view.MediaView.MediaWebViewClient
            protected void onPageFinished(@NotNull WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                webView.setVisibility(0);
                progressBar.setVisibility(8);
            }
        });
        addView(viewGroup);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureWebView$lambda$23(WeakReference weakReference, MediaModel mediaModel, MediaView mediaView) {
        String str;
        List groupValues;
        Intrinsics.checkNotNullParameter(weakReference, "$webViewWeakReference");
        Intrinsics.checkNotNullParameter(mediaModel, "$model");
        Intrinsics.checkNotNullParameter(mediaView, "this$0");
        TouchAwareWebView touchAwareWebView = (TouchAwareWebView) weakReference.get();
        if (touchAwareWebView != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[mediaModel.getViewInfo().getMediaType().ordinal()];
            if (i == 1) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(IMAGE_HTML_FORMAT, Arrays.copyOf(new Object[]{mediaModel.getViewInfo().getUrl()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                touchAwareWebView.loadData(str2, "text/html", "UTF-8");
                return;
            }
            if (i == 2) {
                Video video = mediaModel.getViewInfo().getVideo();
                if (video == null) {
                    video = Video.INSTANCE.defaultVideo();
                }
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str3 = String.format(VIDEO_HTML_FORMAT, Arrays.copyOf(new Object[]{video.getShowControls() ? "controls" : "", video.getAutoplay() ? "autoplay" : "", video.getMuted() ? "muted" : "", video.getLoop() ? "loop" : "", mediaModel.getViewInfo().getUrl(), mediaView.getVideoStyle(mediaModel), video.getAutoplay() ? VIDEO_AUTO_PLAYING_JS_CODE : ""}, 7));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                touchAwareWebView.loadData(str3, "text/html", "UTF-8");
                return;
            }
            if (i == 3) {
                Video video2 = mediaModel.getViewInfo().getVideo();
                if (video2 == null) {
                    video2 = Video.INSTANCE.defaultVideo();
                }
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String str4 = String.format(VIMEO_HTML_FORMAT, Arrays.copyOf(new Object[]{mediaModel.getViewInfo().getUrl(), video2.getAutoplay() ? VIMEO_AUTO_PLAYING_JS_CODE : ""}, 2));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                touchAwareWebView.loadData(str4, "text/html", "UTF-8");
                return;
            }
            if (i != 4) {
                return;
            }
            Video video3 = mediaModel.getViewInfo().getVideo();
            if (video3 == null) {
                video3 = Video.INSTANCE.defaultVideo();
            }
            Unit unit = null;
            MatchResult matchResultFind$default = Regex.find$default(YOUTUBE_ID_RE, mediaModel.getViewInfo().getUrl(), 0, 2, (Object) null);
            String str5 = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues.get(1);
            if (str5 != null) {
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                String str6 = YOUTUBE_HTML_FORMAT;
                Object obj = video3.getShowControls() ? "1" : "0";
                Object obj2 = video3.getAutoplay() ? "1" : "0";
                Object obj3 = video3.getMuted() ? "1" : "0";
                if (video3.getLoop()) {
                    str = "1, 'playlist': '" + str5 + '\'';
                } else {
                    str = "0";
                }
                String str7 = String.format(str6, Arrays.copyOf(new Object[]{str5, obj, obj2, obj3, str, video3.getAutoplay() ? YOUTUBE_AUTO_PLAYING_JS_CODE : ""}, 6));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                touchAwareWebView.loadData(str7, "text/html", "UTF-8");
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                String url = mediaModel.getViewInfo().getUrl();
                InstrumentationCallbacks.loadUrlCalled(touchAwareWebView);
                touchAwareWebView.loadUrl(url);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    private final String getVideoStyle(MediaModel mediaModel) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$3[mediaModel.getViewInfo().getMediaFit().ordinal()];
        if (i == 1) {
            return "object-fit: none;";
        }
        if (i == 2) {
            return "object-fit: contain;";
        }
        if (i == 3) {
            return "object-fit: cover;";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        boolean z = 1 == getLayoutDirection();
        int i2 = WhenMappings.$EnumSwitchMapping$1[mediaModel.getViewInfo().getPosition().getHorizontal().ordinal()];
        String str = "right";
        String str2 = "center";
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "center";
            } else if (z) {
                str = "left";
            }
        } else if (!z) {
            str = "left";
        }
        int i3 = WhenMappings.$EnumSwitchMapping$2[mediaModel.getViewInfo().getPosition().getVertical().ordinal()];
        if (i3 == 1) {
            str2 = "top";
        } else if (i3 == 2) {
            str2 = "bottom";
        } else if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "object-fit: cover; object-position: " + str + ' ' + str2 + ';';
    }

    private static abstract class MediaWebViewClient extends WebViewClient {

        @NotNull
        public static final Companion Companion = new Companion(null);
        private boolean error;
        private final Runnable onRetry;
        private long retryDelay;

        protected abstract void onPageFinished(WebView webView);

        public MediaWebViewClient(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "onRetry");
            this.onRetry = runnable;
            this.retryDelay = 1000L;
        }

        public final boolean getError() {
            return this.error;
        }

        public final void setError(boolean z) {
            this.error = z;
        }

        public final long getRetryDelay() {
            return this.retryDelay;
        }

        public final void setRetryDelay(long j) {
            this.retryDelay = j;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(@NotNull WebView webView, @NotNull String str) {
            InstrumentationCallbacks.onPageFinishedCalled(this, webView, str);
            Intrinsics.checkNotNullParameter(webView, "view");
            Intrinsics.checkNotNullParameter(str, TCEventPropertiesNames.TCE_URL);
            super.onPageFinished(webView, str);
            if (this.error) {
                webView.postDelayed(this.onRetry, this.retryDelay);
                this.retryDelay *= (long) 2;
            } else {
                onPageFinished(webView);
            }
            this.error = false;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest, @NotNull WebResourceError webResourceError) {
            Intrinsics.checkNotNullParameter(webView, "view");
            Intrinsics.checkNotNullParameter(webResourceRequest, "request");
            Intrinsics.checkNotNullParameter(webResourceError, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            this.error = true;
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/urbanairship/android/layout/view/MediaView$MediaWebViewClient$Companion;", "", "()V", "START_RETRY_DELAY", "", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/urbanairship/android/layout/view/MediaView$FixedAspectRatioFrameLayout;", "Landroid/widget/FrameLayout;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "(Landroid/content/Context;)V", "aspectRatio", "", "getAspectRatio", "()Ljava/lang/Float;", "setAspectRatio", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FixedAspectRatioFrameLayout extends FrameLayout {
        private Float aspectRatio;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedAspectRatioFrameLayout(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
            this.aspectRatio = Float.valueOf(1.77f);
        }

        @Nullable
        public final Float getAspectRatio() {
            return this.aspectRatio;
        }

        public final void setAspectRatio(@Nullable Float f) {
            this.aspectRatio = f;
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            Unit unit;
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
            boolean z = false;
            if (mode2 == 1073741824) {
                if (mode != 1073741824 || size == 0) {
                    z = true;
                }
            } else if (mode != 1073741824) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                return;
            }
            Float f = this.aspectRatio;
            if (f != null) {
                float fFloatValue = f.floatValue();
                if (z) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) (size2 * fFloatValue), Ints.MAX_POWER_OF_TWO);
                    iMakeMeasureSpec = heightMeasureSpec;
                } else {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (size / fFloatValue), Ints.MAX_POWER_OF_TWO);
                    iMakeMeasureSpec2 = widthMeasureSpec;
                }
                super.onMeasure(iMakeMeasureSpec2, iMakeMeasureSpec);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
        }
    }
}
