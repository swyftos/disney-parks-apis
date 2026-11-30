package com.disney.wdpro.support.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.support.R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class AnimatedImageView extends FrameLayout {
    private static final int CONNECT_TIME_OUT = 15;
    private static final int GIF_DURATION_ANIMATION = 5000;
    private static final int MAX_CACHE_SPACE = 5242880;
    private static final int READ_TIME_OUT = 20;
    private static final int WRITE_TIME_OUT = 20;
    private static HttpApiClient httpApiClient;
    private ImageView gifImageView;
    private LottieAnimationView lottieAnimationView;
    private ImageView staticImageView;
    private CroppableVideoView videoView;

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.AnimatedImageView$1, reason: invalid class name */
    @NBSInstrumented
    class AnonymousClass1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$imageUrl;
        final /* synthetic */ Options val$options;

        AnonymousClass1(String str, Options options) {
            this.val$imageUrl = str;
            this.val$options = options;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                final Response responseExecute = AnimatedImageView.httpApiClient.get(this.val$imageUrl, JSONObject.class).withResponseDecoder(new Decoder.JSONObjectDecoder()).execute();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.views.AnimatedImageView.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        AnimatedImageView.this.lottieAnimationView.setAnimation(((JSONObject) responseExecute.getPayload()).toString());
                        AnimatedImageViewListener animatedImageViewListener = AnonymousClass1.this.val$options.getAnimatedImageViewListener();
                        if (animatedImageViewListener == null || animatedImageViewListener.onBeforeStartAnimation(AnimatedImageView.this.lottieAnimationView.getDuration())) {
                            AnimatedImageView.this.lottieAnimationView.setVisibility(0);
                            AnimatedImageView.this.lottieAnimationView.loop(AnonymousClass1.this.val$options.isLooping());
                            AnimatedImageView.this.lottieAnimationView.playAnimation();
                            AnimatedImageView.this.lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.views.AnimatedImageView.1.1.1
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    AnimatedImageView.this.lottieAnimationView.setVisibility(8);
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    AnimatedImageView.this.animationEnded(anonymousClass1.val$options.getAnimatedImageViewListener());
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationStart(Animator animator) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    AnimatedImageView.this.animationStarted(anonymousClass1.val$options.getAnimatedImageViewListener(), AnimatedImageView.this.lottieAnimationView.getDuration());
                                }
                            });
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            } catch (IOException e) {
                AnimatedImageView.this.exception(this.val$options.getAnimatedImageViewListener());
                e.getMessage();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.AnimatedImageView$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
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
                $SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[AnimationType.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static abstract class AnimatedImageViewListener {
        public void onAnimationEnded() {
        }

        public void onAnimationStarted(long j) {
        }

        public abstract boolean onBeforeStartAnimation(long j);

        public void onException() {
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.disney.wdpro.support.views.AnimatedImageView$AnimationType, still in use, count: 1, list:
  (r0v0 com.disney.wdpro.support.views.AnimatedImageView$AnimationType) from 0x004b: INVOKE 
  (r3v6 java.util.HashMap)
  (wrap java.lang.String:SGET  A[WRAPPED] com.baidu.mapapi.http.wrapper.annotation.BodyData.TYPE_JSON java.lang.String)
  (r0v0 com.disney.wdpro.support.views.AnimatedImageView$AnimationType)
 INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class AnimationType {
        LOTTIE,
        GIF,
        VIDEO,
        UNKNOWN;

        private static final Map<String, AnimationType> fileTypes;
        private static final Pattern extensionPattern = Pattern.compile("\\.(\\w{3,4})($|\\?)", 2);

        static {
            HashMap map = new HashMap();
            fileTypes = map;
            map.put("gif", new AnimationType());
            map.put(BodyData.TYPE_JSON, new AnimationType());
            map.put("mp4", new AnimationType());
        }

        private AnimationType() {
            super(str, i);
        }

        public static AnimationType getFromUrl(String str) {
            if (!TextUtils.isEmpty(str)) {
                Matcher matcher = extensionPattern.matcher(str);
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

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }
    }

    private class GifRequest implements RequestListener<GifDrawable> {
        private final Options options;

        private GifRequest(Options options) {
            this.options = options;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(GlideException glideException, Object obj, Target<GifDrawable> target, boolean z) {
            AnimatedImageView.this.exception(this.options.getAnimatedImageViewListener());
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onResourceReady(GifDrawable gifDrawable, Object obj, Target<GifDrawable> target, DataSource dataSource, boolean z) {
            AnimatedImageViewListener animatedImageViewListener = this.options.getAnimatedImageViewListener();
            if (animatedImageViewListener != null && !animatedImageViewListener.onBeforeStartAnimation(5000L)) {
                return true;
            }
            if (this.options.isLooping()) {
                gifDrawable.setLoopCount(-1);
            } else {
                gifDrawable.setLoopCount(1);
            }
            AnimatedImageView.this.animationStarted(this.options.getAnimatedImageViewListener(), 5000L);
            new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.support.views.AnimatedImageView.GifRequest.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (!GifRequest.this.options.isLooping()) {
                        AnimatedImageView.this.gifImageView.setVisibility(8);
                        GifRequest gifRequest = GifRequest.this;
                        AnimatedImageView.this.animationEnded(gifRequest.options.getAnimatedImageViewListener());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 5000L);
            return false;
        }
    }

    public static class Options {
        private AnimatedImageViewListener animatedImageViewListener;
        private boolean centerCrop;
        private int duration;
        private boolean looping;
        private int placeholderImage;

        public Options centerCrop() {
            this.centerCrop = true;
            return this;
        }

        public AnimatedImageViewListener getAnimatedImageViewListener() {
            return this.animatedImageViewListener;
        }

        public int getDuration() {
            return this.duration;
        }

        public int getPlaceholderImage() {
            return this.placeholderImage;
        }

        public boolean isCenterCrop() {
            return this.centerCrop;
        }

        public boolean isLooping() {
            return this.looping;
        }

        public Options setDuration(int i) {
            this.duration = i;
            return this;
        }

        public Options withListener(AnimatedImageViewListener animatedImageViewListener) {
            this.animatedImageViewListener = animatedImageViewListener;
            return this;
        }

        public Options withLooping(boolean z) {
            this.looping = z;
            return this;
        }

        public Options withPlaceholder(int i) {
            this.placeholderImage = i;
            return this;
        }
    }

    public AnimatedImageView(Context context) {
        super(context);
    }

    public AnimatedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AnimatedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationEnded(AnimatedImageViewListener animatedImageViewListener) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onAnimationEnded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationStarted(AnimatedImageViewListener animatedImageViewListener, long j) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onAnimationStarted(j);
        }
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
    public void exception(AnimatedImageViewListener animatedImageViewListener) {
        if (animatedImageViewListener != null) {
            animatedImageViewListener.onException();
        }
    }

    private void init() {
        if (isInEditMode()) {
            return;
        }
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(R.layout.animated_view_layout, (ViewGroup) this, true);
        this.staticImageView = (ImageView) findViewById(R.id.animated_view_static_image_view);
        this.gifImageView = (ImageView) findViewById(R.id.animated_view_gif_image_view);
        this.lottieAnimationView = (LottieAnimationView) findViewById(R.id.animated_view_lottie_view);
        this.videoView = (CroppableVideoView) findViewById(R.id.animated_view_video_view);
        initOkHttp();
    }

    private void initOkHttp() {
        if (httpApiClient == null) {
            OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder builderCache = builderNewBuilder.connectTimeout(15L, timeUnit).readTimeout(20L, timeUnit).writeTimeout(20L, timeUnit).cache(new Cache(getContext().getCacheDir(), 5242880L));
            httpApiClient = new HttpApiClient(new HttpUrlAnimateConnectionClientAdapter(builderCache == null ? builderCache.build() : NBSOkHttp3Instrumentation.builderInit(builderCache)));
        }
    }

    private void setGifAnimation(String str, Options options) {
        Glide.with(getContext()).clear(this.gifImageView);
        this.gifImageView.setImageDrawable(null);
        this.gifImageView.setVisibility(0);
        Glide.with(getContext()).asGif().load(str).listener(new GifRequest(options)).into(this.gifImageView);
    }

    private void setLottieAnimation(String str, Options options) {
        new Thread(new AnonymousClass1(str, options)).start();
    }

    private void setVideoAnimation(final String str, final Options options) {
        this.videoView.setVisibility(0);
        try {
            this.videoView.setDataSource(getContext(), Uri.parse(str));
            this.videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.disney.wdpro.support.views.AnimatedImageView.2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    if (mediaPlayer.isPlaying()) {
                        return;
                    }
                    AnimatedImageView.this.videoView.setVisibility(8);
                    AnimatedImageView.this.animationEnded(options.getAnimatedImageViewListener());
                }
            });
            this.videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.disney.wdpro.support.views.AnimatedImageView.3
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    AnimatedImageView.this.videoView.setVisibility(8);
                    AnimatedImageView.this.exception(options.getAnimatedImageViewListener());
                    return true;
                }
            });
            this.videoView.setCenterCrop(options.isCenterCrop());
            this.videoView.prepareAsync(new MediaPlayer.OnPreparedListener() { // from class: com.disney.wdpro.support.views.AnimatedImageView.4
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    AnimatedImageViewListener animatedImageViewListener = options.getAnimatedImageViewListener();
                    if (animatedImageViewListener == null || animatedImageViewListener.onBeforeStartAnimation(mediaPlayer.getDuration())) {
                        mediaPlayer.setLooping(options.isLooping());
                        mediaPlayer.start();
                        int duration = mediaPlayer.getDuration();
                        if (str.startsWith("android.resource://")) {
                            duration = mediaPlayer.getDuration();
                        } else if (options.getDuration() != 0) {
                            duration = options.getDuration();
                        }
                        AnimatedImageView.this.animationStarted(options.getAnimatedImageViewListener(), duration);
                    }
                }
            });
        } catch (Exception unused) {
            this.videoView.setVisibility(8);
            exception(options.getAnimatedImageViewListener());
        }
    }

    public ImageView getStaticImageView() {
        return this.staticImageView;
    }

    public void setAnimationGif(int i) {
        setAnimationGif(i, new Options());
    }

    public void setAnimationGif(int i, Options options) {
        Glide.with(getContext()).clear(this.gifImageView);
        this.gifImageView.setImageDrawable(null);
        this.videoView.setVisibility(8);
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(0);
        Glide.with(getContext()).asGif().apply((BaseRequestOptions<?>) createGlideRequestOptions(options)).load(Integer.valueOf(i)).listener(new GifRequest(options)).into(this.gifImageView);
    }

    public void setAnimationUrl(String str) {
        setAnimationUrl(str, new Options());
    }

    public void setAnimationUrl(String str, Options options) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        this.videoView.setVisibility(8);
        int i = AnonymousClass5.$SwitchMap$com$disney$wdpro$support$views$AnimatedImageView$AnimationType[AnimationType.getFromUrl(str).ordinal()];
        if (i == 1) {
            setGifAnimation(str, options);
        } else if (i == 2) {
            setLottieAnimation(str, options);
        } else {
            if (i != 3) {
                return;
            }
            setVideoAnimation(str, options);
        }
    }

    public void setAnimationVideo(int i) {
        setAnimationVideo(i, new Options());
    }

    public void setAnimationVideo(int i, Options options) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        setVideoAnimation(String.format("android.resource://%s/%d", getContext().getPackageName(), Integer.valueOf(i)), options);
    }

    public void setAnimationVideo(String str, Options options) {
        this.lottieAnimationView.setVisibility(8);
        this.gifImageView.setVisibility(8);
        setVideoAnimation(str, options);
    }

    public void setImage(int i) {
        setImage(i, new Options());
    }

    public void setImage(int i, Options options) {
        Glide.with(getContext()).asDrawable().load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) createGlideRequestOptions(options)).into(this.staticImageView);
    }

    public void setImage(String str) {
        setImage(str, new Options());
    }

    public void setImage(String str, Options options) {
        Glide.with(getContext()).load(str).apply((BaseRequestOptions<?>) createGlideRequestOptions(options)).into(this.staticImageView);
    }
}
