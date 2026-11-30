package com.disney.wdpro.support.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.tracing.ActivityTrace;
import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: loaded from: classes3.dex */
public class AnimatedImageView extends FrameLayout {
    private static HttpApiClient httpApiClient;
    private ImageView gifImageView;
    private LottieAnimationView lottieAnimationView;
    private int repeatCounter;
    private ImageView staticImageView;
    private CroppableVideoView videoView;

    public static abstract class AnimatedImageViewListener {
        public void onAnimationEnded() {
        }

        public void onAnimationStarted() {
        }

        public void onAnimationStarted(long duration) {
        }

        public abstract boolean onBeforeStartAnimation(long duration);

        public void onException() {
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.disney.wdpro.support.views.AnimatedImageView$AnimationType, still in use, count: 1, list:
  (r0v0 com.disney.wdpro.support.views.AnimatedImageView$AnimationType) from 0x0050: INVOKE 
  (r3v7 java.util.HashMap)
  (wrap java.lang.String:SGET  A[WRAPPED] org.jivesoftware.smackx.json.packet.JsonPacketExtension.ELEMENT java.lang.String)
  (r0v0 com.disney.wdpro.support.views.AnimatedImageView$AnimationType)
 INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:67)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class AnimationType {
        LOTTIE,
        GIF,
        VIDEO,
        STATIC,
        UNKNOWN;

        private static final Map<String, AnimationType> fileTypes;
        private static final Pattern extensionPattern = Pattern.compile("\\.(\\w{3,4})($|\\?)", 2);

        private AnimationType() {
            super($enum$name, $enum$ordinal);
        }

        public static AnimationType valueOf(String name) {
            return (AnimationType) Enum.valueOf(AnimationType.class, name);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }

        static {
            HashMap map = new HashMap();
            fileTypes = map;
            map.put("gif", new AnimationType());
            map.put(JsonPacketExtension.ELEMENT, new AnimationType());
            map.put("mp4", new AnimationType());
        }

        public static AnimationType getFromUrl(String url) {
            if (!TextUtils.isEmpty(url)) {
                Matcher matcher = extensionPattern.matcher(url);
                if (matcher.find() && matcher.groupCount() >= 1) {
                    String lowerCase = matcher.group(1).toLowerCase();
                    Map<String, AnimationType> map = fileTypes;
                    if (map.containsKey(lowerCase)) {
                        return map.get(lowerCase);
                    }
                }
            }
            return UNKNOWN;
        }
    }

    public AnimatedImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public AnimatedImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.repeatCounter = 0;
        init();
    }

    private void init() {
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R$layout.animated_view_layout, (ViewGroup) this, true);
        this.staticImageView = (ImageView) findViewById(R$id.animated_view_static_image_view);
        this.gifImageView = (ImageView) findViewById(R$id.animated_view_gif_image_view);
        this.lottieAnimationView = (LottieAnimationView) findViewById(R$id.animated_view_lottie_view);
        this.videoView = (CroppableVideoView) findViewById(R$id.animated_view_video_view);
        initHttpApiClient();
    }

    private void initHttpApiClient() {
        if (httpApiClient == null) {
            httpApiClient = new HttpApiClient(new HttpUrlConnectionAnimatedImageViewAdapter());
        }
    }

    public ImageView getStaticImageView() {
        return this.staticImageView;
    }

    public void setImage(String imageUrl) {
        setImage(imageUrl, new Options());
    }

    public void setImage(String imageUrl, Options options) {
        this.staticImageView.setVisibility(0);
        Glide.with(getContext()).load(imageUrl).apply((BaseRequestOptions<?>) createGlideRequestOptions(options)).into(this.staticImageView);
    }

    public void setImage(int imageResource) {
        setImage(imageResource, new Options());
    }

    public void setImage(int imageResource, Options options) {
        this.staticImageView.setVisibility(0);
        Glide.with(getContext()).asDrawable().load(Integer.valueOf(imageResource)).apply((BaseRequestOptions<?>) createGlideRequestOptions(options)).into(this.staticImageView);
    }

    public void setAnimationGif(int animationRes) {
        setAnimationGif(animationRes, new Options());
    }

    public void setAnimationGif(int animationRes, final Options options) {
        Glide.with(getContext()).clear(this.gifImageView);
        this.gifImageView.setImageDrawable(null);
        this.videoView.setVisibility(8);
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(0);
        Glide.with(getContext()).asGif().apply((BaseRequestOptions<?>) createGlideRequestOptions(options)).load(Integer.valueOf(animationRes)).listener(new GifRequest(options)).into(this.gifImageView);
    }

    public void setAnimationVideo(int animationRes) {
        setAnimationVideo(animationRes, new Options());
    }

    public void setAnimationVideo(String animationFilePath) {
        setAnimationVideo(animationFilePath, new Options());
    }

    public void setAnimationVideo(int animationRes, final Options options) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        setUpAndStartVideo(String.format("android.resource://%s/%d", getContext().getPackageName(), Integer.valueOf(animationRes)), options);
    }

    public void setAnimationVideo(String animationFilePath, final Options options) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        setUpAndStartVideo(animationFilePath, options);
    }

    public void setAnimationUrl(String imageUrl) {
        setAnimationUrl(imageUrl, new Options());
    }

    public void setAnimationUrl(String imageUrl, Options options) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        this.videoView.setVisibility(8);
        setContentFromUrl(imageUrl, options, AnimationType.getFromUrl(imageUrl));
    }

    public void setContentFromUrl(String imageUrl, Options options, AnimationType animationType) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        this.videoView.setVisibility(8);
        this.staticImageView.setVisibility(8);
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[animationType.ordinal()];
        if (i == 1) {
            setGifAnimation(imageUrl, options);
            return;
        }
        if (i == 2) {
            setLottieAnimation(imageUrl, options);
            return;
        }
        if (i == 3) {
            setUpAndStartVideo(imageUrl, options);
        } else if (i == 4) {
            setImage(imageUrl, options);
        } else {
            if (i != 5) {
                return;
            }
            DLog.i("Unknown animation, no-op", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.AnimatedImageView$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType;

        static {
            int[] iArr = new int[AnimationType.values().length];
            $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType = iArr;
            try {
                iArr[AnimationType.GIF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[AnimationType.LOTTIE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[AnimationType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[AnimationType.STATIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[AnimationType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void setGifAnimation(final String imageUrl, final Options options) {
        Glide.with(getContext()).clear(this.gifImageView);
        this.gifImageView.setImageDrawable(null);
        this.gifImageView.setVisibility(0);
        Glide.with(getContext()).asGif().load(imageUrl).listener(new GifRequest(options)).into(this.gifImageView);
    }

    private void setLottieAnimation(final String imageUrl, final Options options) {
        if (imageUrl.startsWith("http") || imageUrl.startsWith("https")) {
            this.lottieAnimationView.setAnimationFromUrl(imageUrl);
        } else {
            try {
                this.lottieAnimationView.setAnimationFromJson(new JsonParser().parse(new FileReader(imageUrl)).toString(), null);
            } catch (Exception e) {
                DLog.e("Error parsing lottie file", e);
            }
        }
        final long duration = this.lottieAnimationView.getDuration();
        if (duration > options.duration) {
            duration = options.duration;
        }
        AnimatedImageViewListener animatedImageViewListener = options.getAnimatedImageViewListener();
        if (animatedImageViewListener == null || animatedImageViewListener.onBeforeStartAnimation(duration)) {
            this.lottieAnimationView.setVisibility(0);
            this.lottieAnimationView.setRepeatCount(options.getRepeatCount());
            this.lottieAnimationView.playAnimation();
            this.lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.AnimatedImageView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    AnimatedImageView.this.animationStarted(options.getAnimatedImageViewListener(), duration);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (!options.showViewAfterAnimation) {
                        AnimatedImageView.this.lottieAnimationView.setVisibility(8);
                    }
                    AnimatedImageView.this.animationEnded(options.getAnimatedImageViewListener());
                }
            });
        }
    }

    private boolean setUpAndStartVideo(final String imageUrl, final Options options) {
        this.videoView.setVisibility(0);
        try {
            this.videoView.setDataSource(getContext(), Uri.parse(imageUrl));
            this.videoView.setLooping(shouldLoop(options));
            this.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.disney.wdpro.support.views.AnimatedImageView$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    this.f$0.lambda$setUpAndStartVideo$0(options, mediaPlayer);
                }
            });
            this.videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.disney.wdpro.support.views.AnimatedImageView$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return this.f$0.lambda$setUpAndStartVideo$1(options, mediaPlayer, i, i2);
                }
            });
            this.videoView.setCenterCrop(options.isCenterCrop());
            this.videoView.prepareAsync(new MediaPlayer.OnPreparedListener() { // from class: com.disney.wdpro.support.views.AnimatedImageView$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.f$0.lambda$setUpAndStartVideo$2(options, mediaPlayer);
                }
            });
            return true;
        } catch (Exception unused) {
            this.videoView.setVisibility(8);
            exception(options.getAnimatedImageViewListener());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpAndStartVideo$0(Options options, MediaPlayer mediaPlayer) {
        if (!mediaPlayer.isLooping() && shouldRepeatVideo(options)) {
            mediaPlayer.seekTo(0);
            mediaPlayer.start();
        }
        if (mediaPlayer.isPlaying()) {
            return;
        }
        this.videoView.setVisibility(8);
        animationEnded(options.getAnimatedImageViewListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setUpAndStartVideo$1(Options options, MediaPlayer mediaPlayer, int i, int i2) {
        this.videoView.setVisibility(8);
        exception(options.getAnimatedImageViewListener());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpAndStartVideo$2(Options options, MediaPlayer mediaPlayer) {
        AnimatedImageViewListener animatedImageViewListener = options.getAnimatedImageViewListener();
        if (animatedImageViewListener == null || animatedImageViewListener.onBeforeStartAnimation(mediaPlayer.getDuration())) {
            mediaPlayer.setLooping(options.isLooping());
            mediaPlayer.start();
            animationStarted(options.getAnimatedImageViewListener(), mediaPlayer.getDuration());
        }
    }

    private boolean shouldLoop(Options options) {
        return options.repeatCount == -1;
    }

    private boolean shouldRepeatVideo(Options options) {
        if (shouldLoop(options)) {
            return true;
        }
        boolean zShouldRepeat = shouldRepeat(options);
        if (zShouldRepeat) {
            this.repeatCounter++;
            return zShouldRepeat;
        }
        this.repeatCounter = 0;
        return zShouldRepeat;
    }

    private boolean shouldRepeat(Options options) {
        return this.repeatCounter < options.repeatCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getGIFRepeatCount(Options options) {
        if (shouldLoop(options)) {
            return -1;
        }
        return options.repeatCount + 1;
    }

    private RequestOptions createGlideRequestOptions(Options options) {
        RequestOptions requestOptions = new RequestOptions();
        if (options.getPlaceholderImage() != 0) {
            requestOptions.placeholder(options.getPlaceholderImage());
        }
        if (options.isCenterCrop()) {
            requestOptions.centerCrop();
        }
        return requestOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationStarted(AnimatedImageViewListener animatedImageViewListener, long duration) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onAnimationStarted(duration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationStarted(AnimatedImageViewListener animatedImageViewListener) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onAnimationStarted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationEnded(AnimatedImageViewListener animatedImageViewListener) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onAnimationEnded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exception(AnimatedImageViewListener animatedImageViewListener) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onException();
        }
    }

    public LottieAnimationView getLottieAnimationView() {
        return this.lottieAnimationView;
    }

    private class GifRequest implements RequestListener<GifDrawable> {
        private final Options options;

        private GifRequest(Options options) {
            this.options = options;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(GlideException e, Object model, Target<GifDrawable> target, boolean isFirstResource) {
            AnimatedImageView.this.exception(this.options.getAnimatedImageViewListener());
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onResourceReady(GifDrawable resource, Object model, Target<GifDrawable> target, DataSource dataSource, boolean isFirstResource) {
            AnimatedImageViewListener animatedImageViewListener = this.options.getAnimatedImageViewListener();
            if (animatedImageViewListener != null && !animatedImageViewListener.onBeforeStartAnimation(this.options.duration)) {
                return true;
            }
            resource.setLoopCount(AnimatedImageView.this.getGIFRepeatCount(this.options));
            AnimatedImageView.this.animationStarted(this.options.getAnimatedImageViewListener());
            resource.registerAnimationCallback(new Animatable2Compat$AnimationCallback() { // from class: com.disney.wdpro.support.views.AnimatedImageView.GifRequest.1
                @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback
                public void onAnimationEnd(Drawable drawable) {
                    super.onAnimationEnd(drawable);
                    AnimatedImageView.this.gifImageView.setVisibility(8);
                    GifRequest gifRequest = GifRequest.this;
                    AnimatedImageView.this.animationEnded(gifRequest.options.getAnimatedImageViewListener());
                }
            });
            return false;
        }
    }

    public static class Options {
        private AnimatedImageViewListener animatedImageViewListener;
        private boolean centerCrop;
        private boolean looping;
        private int placeholderImage;
        private boolean showViewAfterAnimation;
        private int duration = ActivityTrace.MAX_TRACES;
        private int repeatCount = -1;

        public Options showViewAfterAnimation() {
            this.showViewAfterAnimation = true;
            return this;
        }

        public Options setRepeatCount(int repeatCount) {
            if (repeatCount < -1) {
                throw new IllegalArgumentException("repeatCount must be greater than or equal to ValueAnimator.INFINITE");
            }
            this.repeatCount = repeatCount;
            return this;
        }

        public boolean isCenterCrop() {
            return this.centerCrop;
        }

        public int getPlaceholderImage() {
            return this.placeholderImage;
        }

        public boolean isLooping() {
            return this.looping;
        }

        public AnimatedImageViewListener getAnimatedImageViewListener() {
            return this.animatedImageViewListener;
        }

        public int getRepeatCount() {
            return this.repeatCount;
        }
    }

    @Instrumented
    private class HttpUrlConnectionAnimatedImageViewAdapter extends HttpUrlConnectionClientAdapter {
        private HttpUrlConnectionAnimatedImageViewAdapter() {
        }

        @Override // com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter
        protected HttpURLConnection openUrlConnection(URL url) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(20000);
            return httpURLConnection;
        }
    }
}
