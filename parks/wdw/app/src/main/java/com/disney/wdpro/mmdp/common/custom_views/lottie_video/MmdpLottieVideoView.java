package com.disney.wdpro.mmdp.common.custom_views.lottie_video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import be.j;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.ConstantsKt;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AnimationExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.LottieAnimationViewExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.VideoDisneyViewExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.lottie.MmdpLottieAnimationCompositionOwner;
import com.disney.wdpro.mmdp.data.model.common.LottieVideoType;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationRepeatMode;
import com.disney.wdpro.support.util.b;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import com.disney.wdpro.support.widget.video.l;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J/\u0010!\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0013JC\u0010+\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010*\u001a\u00020\n¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0007¢\u0006\u0004\b-\u0010\u0013J\u000f\u0010.\u001a\u00020\u000fH\u0007¢\u0006\u0004\b.\u0010\u0013R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010/R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/mmdp/common/custom_views/lottie_video/MmdpLottieVideoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/lifecycle/d0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "contentDesc", "", "handleContentDescription", "(Ljava/lang/CharSequence;)V", "loadCompositionForLottieView", "()V", "assignMediaStreamListenerToVideoView", "displayPlaceholder", "Landroidx/lifecycle/u;", "lifecycle", "registerLifeCycle", "(Landroidx/lifecycle/u;)V", "play", "Landroid/view/View;", "fadeOutView", "fadeInView", "", "delay", "duration", "crossFade", "(Landroid/view/View;Landroid/view/View;JJ)V", "stop", "", "url", "Lcom/disney/wdpro/mmdp/data/model/common/LottieVideoType;", "type", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "repeatMode", "placeholderDrawable", "init", "(Landroidx/lifecycle/u;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/common/LottieVideoType;Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;Ljava/lang/CharSequence;I)V", "onResume", "onStop", "Lcom/disney/wdpro/mmdp/data/model/common/LottieVideoType;", "Ljava/lang/String;", "Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;", "compositionOwner", "Lcom/disney/wdpro/mmdp/common/lottie/MmdpLottieAnimationCompositionOwner;", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "Landroid/widget/ImageView;", "placeholderView", "Landroid/widget/ImageView;", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieVideoContainerView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "videoPlayerView", "Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLottieVideoView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLottieVideoView.kt\ncom/disney/wdpro/mmdp/common/custom_views/lottie_video/MmdpLottieVideoView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
public final class MmdpLottieVideoView extends ConstraintLayout implements d0 {
    private static final long LOTTIE_ANIMATION_DURATION = 350;
    private static final long LOTTIE_ANIMATION_START_DELAY = 0;
    private static final long VIDEO_FADE_OUT_ANIMATION_DURATION = 500;

    @Nullable
    private MmdpLottieAnimationCompositionOwner compositionOwner;

    @Nullable
    private LottieAnimationView lottieAnimationView;

    @Nullable
    private ConstraintLayout lottieVideoContainerView;

    @Nullable
    private ImageView placeholderView;

    @NotNull
    private MmdpAnimationRepeatMode repeatMode;

    @NotNull
    private LottieVideoType type;

    @NotNull
    private String url;

    @Nullable
    private VideoDisneyView videoPlayerView;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LottieVideoType.values().length];
            try {
                iArr[LottieVideoType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LottieVideoType.LOTTIE_ANIMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MmdpLottieVideoView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void assignMediaStreamListenerToVideoView() {
        VideoDisneyView videoDisneyView = this.videoPlayerView;
        if (videoDisneyView != null) {
            videoDisneyView.setVideoMediaStreamListener(new VideoAnimationListenerAdapter() { // from class: com.disney.wdpro.mmdp.common.custom_views.lottie_video.MmdpLottieVideoView.assignMediaStreamListenerToVideoView.1
                @Override // com.disney.wdpro.mmdp.common.custom_views.lottie_video.VideoAnimationListenerAdapter
                public void onPlaybackError() {
                    MmdpLottieVideoView.this.displayPlaceholder();
                }

                @Override // com.disney.wdpro.mmdp.common.custom_views.lottie_video.VideoAnimationListenerAdapter
                public /* bridge */ /* synthetic */ void onTimelineChanged(long j) {
                    super.onTimelineChanged(j);
                }

                @Override // com.disney.wdpro.mmdp.common.custom_views.lottie_video.VideoAnimationListenerAdapter
                public void onVideoStateStarted() {
                    VideoDisneyView videoDisneyView2 = MmdpLottieVideoView.this.videoPlayerView;
                    if (videoDisneyView2 != null) {
                        videoDisneyView2.setVisibility(0);
                    }
                    ImageView imageView = MmdpLottieVideoView.this.placeholderView;
                    if (imageView != null) {
                        AnimationExtensionsKt.animateFadeOutAndGoneWithEndAction$default(imageView, 500L, null, 2, null);
                    }
                }
            });
        }
    }

    private final void crossFade(View fadeOutView, View fadeInView, long delay, long duration) {
        AnimationExtensionsKt.animateFadeOutAndInvisibleWithEndAction$default(fadeOutView, delay, duration, null, 4, null);
        AnimationExtensionsKt.animateVisibleAndFadeInWithEndAction$default(fadeInView, delay, duration, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayPlaceholder() {
        VideoDisneyView videoDisneyView = this.videoPlayerView;
        if (videoDisneyView != null) {
            ViewExtensionsKt.setAsInvisible(videoDisneyView);
        }
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            ViewExtensionsKt.setAsInvisible(lottieAnimationView);
        }
        ImageView imageView = this.placeholderView;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
        }
        ImageView imageView2 = this.placeholderView;
        if (imageView2 != null) {
            ViewExtensionsKt.setAsVisible(imageView2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleContentDescription(CharSequence contentDesc) {
        if (contentDesc == null || contentDesc.length() == 0) {
            ConstraintLayout constraintLayout = this.lottieVideoContainerView;
            if (constraintLayout != null) {
                constraintLayout.setImportantForAccessibility(2);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.lottieVideoContainerView;
        if (constraintLayout2 != null) {
            constraintLayout2.setImportantForAccessibility(1);
        }
        setContentDescription(contentDesc);
    }

    public static /* synthetic */ void init$default(MmdpLottieVideoView mmdpLottieVideoView, u uVar, String str, LottieVideoType lottieVideoType, MmdpAnimationRepeatMode mmdpAnimationRepeatMode, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            charSequence = "";
        }
        CharSequence charSequence2 = charSequence;
        if ((i2 & 32) != 0) {
            i = R.drawable.placeholder_animation;
        }
        mmdpLottieVideoView.init(uVar, str, lottieVideoType, mmdpAnimationRepeatMode, charSequence2, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadCompositionForLottieView() {
        MmdpLottieAnimationCompositionOwner mmdpLottieAnimationCompositionOwner = this.compositionOwner;
        if (mmdpLottieAnimationCompositionOwner != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mmdpLottieAnimationCompositionOwner.loadCompositionUrl(context, this.url, new Function1() { // from class: com.disney.wdpro.mmdp.common.custom_views.lottie_video.a
                public final Object invoke(Object obj) {
                    return MmdpLottieVideoView.loadCompositionForLottieView$lambda$0(this.a, (Result) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit loadCompositionForLottieView$lambda$0(MmdpLottieVideoView mmdpLottieVideoView, Result result) throws NoWhenBranchMatchedException {
        MmdpLottieVideoView mmdpLottieVideoView2;
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(result, "it");
        if (result instanceof Result.Success) {
            LottieAnimationView lottieAnimationView2 = mmdpLottieVideoView.lottieAnimationView;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setComposition((j) ((Result.Success) result).getData());
            }
            LottieAnimationView lottieAnimationView3 = mmdpLottieVideoView.lottieAnimationView;
            if (lottieAnimationView3 != null) {
                LottieAnimationViewExtensionsKt.setRepeatCountBasedOnMode(lottieAnimationView3, mmdpLottieVideoView.repeatMode);
            }
            ImageView imageView = mmdpLottieVideoView.placeholderView;
            if (imageView == null || (lottieAnimationView = mmdpLottieVideoView.lottieAnimationView) == null) {
                mmdpLottieVideoView2 = mmdpLottieVideoView;
            } else {
                mmdpLottieVideoView2 = mmdpLottieVideoView;
                mmdpLottieVideoView2.crossFade(imageView, lottieAnimationView, LOTTIE_ANIMATION_START_DELAY, LOTTIE_ANIMATION_DURATION);
            }
            LottieAnimationView lottieAnimationView4 = mmdpLottieVideoView2.lottieAnimationView;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.u();
            }
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            mmdpLottieVideoView.displayPlaceholder();
            ConstantsKt.showLog("Lottie Exception occurred -- " + ((Result.Failure) result).getException().getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void play() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            loadCompositionForLottieView();
        } else {
            assignMediaStreamListenerToVideoView();
            VideoDisneyView videoDisneyView = this.videoPlayerView;
            if (videoDisneyView != null) {
                VideoDisneyViewExtensionsKt.initAndPlay(videoDisneyView, this.url, this.repeatMode);
            }
        }
    }

    private final void registerLifeCycle(u lifecycle) {
        this.compositionOwner = new MmdpLottieAnimationCompositionOwner(lifecycle);
        lifecycle.a(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void stop() throws NoWhenBranchMatchedException {
        if (b.u(getContext()).z()) {
            return;
        }
        displayPlaceholder();
        int i = WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            LottieAnimationView lottieAnimationView = this.lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.l();
                return;
            }
            return;
        }
        VideoDisneyView videoDisneyView = this.videoPlayerView;
        if (videoDisneyView != null) {
            videoDisneyView.setVideoMediaStreamListener((l) null);
        }
        VideoDisneyView videoDisneyView2 = this.videoPlayerView;
        if (videoDisneyView2 != null) {
            videoDisneyView2.release();
        }
    }

    public final void init(@NotNull u lifecycle, @NotNull String url, @NotNull LottieVideoType type, @NotNull MmdpAnimationRepeatMode repeatMode, @Nullable CharSequence contentDesc, int placeholderDrawable) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(repeatMode, "repeatMode");
        Picasso.get().load(placeholderDrawable).into(this.placeholderView);
        displayPlaceholder();
        String string = StringsKt.trim(url).toString();
        if (string.length() <= 0 || !Patterns.WEB_URL.matcher(string).matches()) {
            return;
        }
        this.type = type;
        this.url = string;
        this.repeatMode = repeatMode;
        handleContentDescription(contentDesc);
        registerLifeCycle(lifecycle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @t0(u.a.ON_RESUME)
    public final void onResume() throws NoWhenBranchMatchedException {
        play();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @t0(u.a.ON_STOP)
    public final void onStop() throws NoWhenBranchMatchedException {
        stop();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MmdpLottieVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MmdpLottieVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        LottieVideoType lottieVideoType;
        MmdpAnimationRepeatMode mmdpAnimationRepeatMode;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.mmdp_lottie_video_view, (ViewGroup) this, true);
        this.placeholderView = (ImageView) findViewById(R.id.placeholderView);
        this.lottieAnimationView = findViewById(R.id.lottieAnimationView);
        this.lottieVideoContainerView = findViewById(R.id.lottieVideoContainerView);
        this.videoPlayerView = findViewById(R.id.videoPlayerView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MmdpLottieVideoView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getInt(R.styleable.MmdpLottieVideoView_lottie_video_type, 0) == 0) {
            lottieVideoType = LottieVideoType.VIDEO;
        } else {
            lottieVideoType = LottieVideoType.LOTTIE_ANIMATION;
        }
        this.type = lottieVideoType;
        if (typedArrayObtainStyledAttributes.getInt(R.styleable.MmdpLottieVideoView_lottie_video_repeat_mode, 0) == 0) {
            mmdpAnimationRepeatMode = MmdpAnimationRepeatMode.ONCE;
        } else {
            mmdpAnimationRepeatMode = MmdpAnimationRepeatMode.LOOP;
        }
        this.repeatMode = mmdpAnimationRepeatMode;
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MmdpLottieVideoView_url);
        this.url = string == null ? "" : string;
        typedArrayObtainStyledAttributes.recycle();
    }
}
