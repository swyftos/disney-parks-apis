package co.ujet.android.libs.easyvideoplayer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import co.ujet.android.R;
import com.adobe.marketing.mobile.MediaConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0003Z[\\B\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011B#\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\r\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010!\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010)J\u0019\u0010-\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u00020\u00172\b\b\u0001\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010)J\u0019\u00101\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b1\u0010.J\u0019\u00102\u001a\u00020\u00172\b\b\u0001\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u0010)J\u0019\u00103\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b3\u0010.J\u0019\u00105\u001a\u00020\u00172\b\b\u0001\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u0010)J\u0019\u00106\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b6\u0010.J\u0019\u00107\u001a\u00020\u00172\b\b\u0001\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u0010)J\u0017\u0010:\u001a\u00020\u00172\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u00020\u00172\b\b\u0001\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u0010)J\u0017\u0010=\u001a\u00020\u00172\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b=\u0010;J\u0019\u0010>\u001a\u00020\u00172\b\b\u0001\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010)J\u0017\u0010?\u001a\u00020\u00172\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b?\u0010;J\u0019\u0010@\u001a\u00020\u00172\b\b\u0001\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b@\u0010)J\u0019\u0010B\u001a\u00020\u00172\b\b\u0001\u0010A\u001a\u00020\u0012H\u0016¢\u0006\u0004\bB\u0010)J\u0019\u0010D\u001a\u00020\u00172\b\b\u0001\u0010C\u001a\u00020\u0012H\u0016¢\u0006\u0004\bD\u0010)J\u0017\u0010F\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u0015H\u0016¢\u0006\u0004\bF\u0010\u0019J\u0017\u0010H\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u0015H\u0016¢\u0006\u0004\bH\u0010\u0019J\u0019\u0010J\u001a\u00020\u00172\b\b\u0001\u0010I\u001a\u00020\u0012H\u0016¢\u0006\u0004\bJ\u0010)J\u000f\u0010K\u001a\u00020\u0012H\u0017¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0012H\u0017¢\u0006\u0004\bM\u0010LJ\u0017\u0010O\u001a\u00020\u00172\u0006\u0010N\u001a\u00020\u0015H\u0016¢\u0006\u0004\bO\u0010\u0019J\u0017\u0010Q\u001a\u00020\u00172\u0006\u0010P\u001a\u00020\u0015H\u0016¢\u0006\u0004\bQ\u0010\u0019R\u001c\u0010V\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bR\u0010S\u0012\u0004\bT\u0010UR\u001c\u0010Y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bW\u0010S\u0012\u0004\bX\u0010U¨\u0006]"}, d2 = {"Lco/ujet/android/libs/easyvideoplayer/EasyVideoPlayer;", "Landroid/widget/FrameLayout;", "Lco/ujet/android/libs/easyvideoplayer/IUserMethods;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnBufferingUpdateListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnVideoSizeChangedListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enabled", "", "setControlsEnabled", "(Z)V", MediaConstants.PlayerState.FULLSCREEN, "setFullscreen", "Landroid/net/Uri;", "source", "setSource", "(Landroid/net/Uri;)V", "Lco/ujet/android/libs/easyvideoplayer/EasyVideoCallback;", "callback", "setCallback", "(Lco/ujet/android/libs/easyvideoplayer/EasyVideoCallback;)V", "Lco/ujet/android/libs/easyvideoplayer/EasyVideoProgressCallback;", "setProgressCallback", "(Lco/ujet/android/libs/easyvideoplayer/EasyVideoProgressCallback;)V", "action", "setLeftAction", "(I)V", "setRightAction", "", MessagingConstants.ContentCard.UIKeys.TEXT, "setCustomLabelText", "(Ljava/lang/CharSequence;)V", "textRes", "setCustomLabelTextRes", "setBottomLabelText", "setBottomLabelTextRes", "setRetryText", "res", "setRetryTextRes", "setSubmitText", "setSubmitTextRes", "Landroid/graphics/drawable/Drawable;", "drawable", "setRestartDrawable", "(Landroid/graphics/drawable/Drawable;)V", "setRestartDrawableRes", "setPlayDrawable", "setPlayDrawableRes", "setPauseDrawable", "setPauseDrawableRes", "color", "setThemeColor", "colorRes", "setThemeColorRes", "hide", "setHideControlsOnPlay", "autoPlay", "setAutoPlay", "pos", "setInitialPosition", "getCurrentPosition", "()I", "getDuration", "autoFullscreen", "setAutoFullscreen", "loop", "setLoop", "y", "I", "getMLeftAction$annotations", "()V", "mLeftAction", "z", "getMRightAction$annotations", "mRightAction", "Companion", "LeftAction", "RightAction", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nEasyVideoPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EasyVideoPlayer.kt\nco/ujet/android/libs/easyvideoplayer/EasyVideoPlayer\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1057:1\n108#2:1058\n80#2,22:1059\n108#2:1082\n80#2,22:1083\n1#3:1081\n*S KotlinDebug\n*F\n+ 1 EasyVideoPlayer.kt\nco/ujet/android/libs/easyvideoplayer/EasyVideoPlayer\n*L\n170#1:1058\n170#1:1059,22\n292#1:1082\n292#1:1083,22\n*E\n"})
public final class EasyVideoPlayer extends FrameLayout implements IUserMethods, TextureView.SurfaceTextureListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnErrorListener, View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static final /* synthetic */ int P = 0;
    public CharSequence A;
    public CharSequence B;
    public Drawable C;
    public Drawable D;
    public Drawable E;
    public CharSequence F;
    public CharSequence G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public boolean N;
    public final EasyVideoPlayer$mUpdateCounters$1 O;
    public TextureView a;
    public Surface b;
    public View c;
    public View d;
    public FrameLayout e;
    public SeekBar f;
    public TextView g;
    public TextView h;
    public ImageButton i;
    public TextView j;
    public ImageButton k;
    public TextView l;
    public TextView m;
    public TextView n;
    public MediaPlayer o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public Handler u;
    public Uri v;
    public EasyVideoCallback w;
    public EasyVideoProgressCallback x;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int mLeftAction;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public int mRightAction;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lco/ujet/android/libs/easyvideoplayer/EasyVideoPlayer$Companion;", "", "", "LEFT_ACTION_NONE", "I", "LEFT_ACTION_RESTART", "LEFT_ACTION_RETRY", "RIGHT_ACTION_CUSTOM_LABEL", "RIGHT_ACTION_NONE", "RIGHT_ACTION_SUBMIT", "UPDATE_INTERVAL", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    @Instrumented
    public static final class Companion {
        public static final void a(String str, Object... objArr) {
            int i = EasyVideoPlayer.P;
            try {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                LogInstrumentation.d("EasyVideoPlayer", str2);
            } catch (Exception unused) {
            }
        }

        public static final void a(SeekBar seekBar, int i) {
            int i2 = EasyVideoPlayer.P;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
            Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(color)");
            seekBar.setThumbTintList(colorStateListValueOf);
            seekBar.setProgressTintList(colorStateListValueOf);
            seekBar.setSecondaryProgressTintList(colorStateListValueOf);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lco/ujet/android/libs/easyvideoplayer/EasyVideoPlayer$LeftAction;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface LeftAction {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lco/ujet/android/libs/easyvideoplayer/EasyVideoPlayer$RightAction;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface RightAction {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$mUpdateCounters$1] */
    public EasyVideoPlayer(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mLeftAction = 1;
        this.mRightAction = 3;
        this.H = true;
        this.J = -1;
        this.O = new Runnable() { // from class: co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$mUpdateCounters$1
            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer;
                EasyVideoPlayer easyVideoPlayer = this.a;
                if (easyVideoPlayer.u == null || !easyVideoPlayer.q || easyVideoPlayer.f == null || (mediaPlayer = easyVideoPlayer.o) == null) {
                    return;
                }
                int duration = mediaPlayer.getDuration();
                MediaPlayer mediaPlayer2 = this.a.o;
                int iCoerceAtMost = mediaPlayer2 != null ? RangesKt.coerceAtMost(mediaPlayer2.getCurrentPosition(), duration) : -1;
                TextView textView = this.a.g;
                if (textView != null) {
                    textView.setText(Util.a(iCoerceAtMost));
                }
                TextView textView2 = this.a.h;
                if (textView2 != null) {
                    textView2.setText(Util.a(duration));
                }
                SeekBar seekBar = this.a.f;
                if (seekBar != null) {
                    seekBar.setProgress(iCoerceAtMost);
                }
                SeekBar seekBar2 = this.a.f;
                if (seekBar2 != null) {
                    seekBar2.setMax(duration);
                }
                EasyVideoProgressCallback easyVideoProgressCallback = this.a.x;
                if (easyVideoProgressCallback != null) {
                    easyVideoProgressCallback.a();
                }
                Handler handler = this.a.u;
                if (handler != null) {
                    handler.postDelayed(this, 100L);
                }
            }
        };
        a(context, (AttributeSet) null);
    }

    private static /* synthetic */ void getMLeftAction$annotations() {
    }

    private static /* synthetic */ void getMRightAction$annotations() {
    }

    private final void setControlsEnabled(boolean enabled) {
        SeekBar seekBar = this.f;
        if (seekBar != null) {
            seekBar.setEnabled(enabled);
        }
        ImageButton imageButton = this.k;
        if (imageButton != null) {
            imageButton.setEnabled(enabled);
        }
        TextView textView = this.l;
        if (textView != null) {
            textView.setEnabled(enabled);
        }
        ImageButton imageButton2 = this.i;
        if (imageButton2 != null) {
            imageButton2.setEnabled(enabled);
        }
        TextView textView2 = this.j;
        if (textView2 != null) {
            textView2.setEnabled(enabled);
        }
        ImageButton imageButton3 = this.k;
        if (imageButton3 != null) {
            imageButton3.setAlpha(enabled ? 1.0f : 0.4f);
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setAlpha(enabled ? 1.0f : 0.4f);
        }
        ImageButton imageButton4 = this.i;
        if (imageButton4 != null) {
            imageButton4.setAlpha(enabled ? 1.0f : 0.4f);
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setEnabled(enabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFullscreen(boolean fullscreen) {
        if (this.M) {
            ViewCompat.setFitsSystemWindows(this.c, !fullscreen);
            int i = (fullscreen ? 1 : 0) | 1792;
            if (fullscreen) {
                i = (fullscreen ? 1 : 0) | 3846;
            }
            FrameLayout frameLayout = this.e;
            if (frameLayout == null) {
                return;
            }
            frameLayout.setSystemUiVisibility(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0021 A[PHI: r0
  0x0021: PHI (r0v2 android.widget.TextView) = (r0v1 android.widget.TextView), (r0v7 android.widget.TextView) binds: [B:17:0x001e, B:14:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        int i = this.mLeftAction;
        if (i == 0) {
            textView = this.j;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (i == 1) {
            textView = this.j;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else if (i == 2 && (textView3 = this.j) != null) {
            textView3.setVisibility(0);
        }
        int i2 = this.mRightAction;
        if (i2 == 3) {
            TextView textView4 = this.l;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            textView2 = this.m;
            if (textView2 == null) {
                return;
            }
        } else {
            if (i2 != 4) {
                if (i2 != 5) {
                    return;
                }
                TextView textView5 = this.l;
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
                TextView textView6 = this.m;
                if (textView6 == null) {
                    return;
                }
                textView6.setVisibility(0);
                return;
            }
            TextView textView7 = this.l;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            textView2 = this.m;
            if (textView2 == null) {
                return;
            }
        }
        textView2.setVisibility(8);
    }

    public final void c() {
        Drawable drawableWrap;
        Drawable drawableWrap2;
        Drawable drawableMutate;
        Drawable drawableMutate2;
        Drawable drawableMutate3;
        int i = this.L;
        int i2 = 1.0d - (((((double) Color.blue(i)) * 0.114d) + ((((double) Color.green(i)) * 0.587d) + (((double) Color.red(i)) * 0.299d))) / 255.0d) >= 0.5d ? -1 : -16777216;
        View view = this.c;
        if (view != null) {
            int i3 = this.L;
            view.setBackgroundColor(Color.argb(Math.round(Color.alpha(i3) * 0.8f), Color.red(i3), Color.green(i3), Color.blue(i3)));
        }
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            a(imageButton, i2);
        }
        ImageButton imageButton2 = this.k;
        if (imageButton2 != null) {
            a(imageButton2, i2);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
        SeekBar seekBar = this.f;
        if (seekBar != null) {
            Companion.a(seekBar, i2);
        }
        TextView textView3 = this.j;
        if (textView3 != null) {
            textView3.setTextColor(i2);
        }
        TextView textView4 = this.j;
        if (textView4 != null) {
            a(textView4, i2);
        }
        TextView textView5 = this.l;
        if (textView5 != null) {
            textView5.setTextColor(i2);
        }
        TextView textView6 = this.l;
        if (textView6 != null) {
            a(textView6, i2);
        }
        TextView textView7 = this.m;
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        TextView textView8 = this.n;
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        Drawable drawable = this.D;
        Drawable drawableWrap3 = null;
        if (drawable == null || (drawableMutate3 = drawable.mutate()) == null) {
            drawableWrap = null;
        } else {
            drawableWrap = DrawableCompat.wrap(drawableMutate3.mutate());
            Intrinsics.checkNotNullExpressionValue(drawableWrap, "wrap(drawable.mutate())");
            DrawableCompat.setTint(drawableWrap, i2);
        }
        this.D = drawableWrap;
        Drawable drawable2 = this.C;
        if (drawable2 == null || (drawableMutate2 = drawable2.mutate()) == null) {
            drawableWrap2 = null;
        } else {
            drawableWrap2 = DrawableCompat.wrap(drawableMutate2.mutate());
            Intrinsics.checkNotNullExpressionValue(drawableWrap2, "wrap(drawable.mutate())");
            DrawableCompat.setTint(drawableWrap2, i2);
        }
        this.C = drawableWrap2;
        Drawable drawable3 = this.E;
        if (drawable3 != null && (drawableMutate = drawable3.mutate()) != null) {
            drawableWrap3 = DrawableCompat.wrap(drawableMutate.mutate());
            Intrinsics.checkNotNullExpressionValue(drawableWrap3, "wrap(drawable.mutate())");
            DrawableCompat.setTint(drawableWrap3, i2);
        }
        this.E = drawableWrap3;
    }

    public final boolean d() {
        View view;
        return (this.K || (view = this.c) == null || view.getAlpha() <= 0.5f) ? false : true;
    }

    public final boolean e() {
        MediaPlayer mediaPlayer = this.o;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public final void f() {
        if (!this.p || this.v == null || this.o == null || this.q) {
            return;
        }
        EasyVideoCallback easyVideoCallback = this.w;
        if (easyVideoCallback != null) {
            easyVideoCallback.d(this);
        }
        try {
            MediaPlayer mediaPlayer = this.o;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(this.b);
            }
            h();
        } catch (IOException e) {
            EasyVideoCallback easyVideoCallback2 = this.w;
            if (easyVideoCallback2 != null) {
                easyVideoCallback2.a(this, e);
            }
        }
    }

    public final void g() {
        this.q = false;
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Throwable unused) {
            }
            this.o = null;
        }
        Handler handler = this.u;
        if (handler != null) {
            handler.removeCallbacks(this.O);
            this.u = null;
        }
        Companion.a("Released player and Handler", new Object[0]);
    }

    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return -1;
    }

    public int getDuration() {
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[PHI: r0 r1
  0x0122: PHI (r0v21 android.content.res.AssetFileDescriptor) = (r0v19 android.content.res.AssetFileDescriptor), (r0v34 android.content.res.AssetFileDescriptor) binds: [B:55:0x0120, B:42:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r1v12 android.media.MediaPlayer) = (r1v10 android.media.MediaPlayer), (r1v18 android.media.MediaPlayer) binds: [B:55:0x0120, B:42:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x00e6, please report this as an issue */
    public final void h() throws IOException {
        Uri uri;
        String scheme;
        Uri uri2;
        String scheme2;
        Uri uri3;
        MediaPlayer mediaPlayer;
        Uri uri4;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        MediaPlayer mediaPlayer2;
        Uri uri5;
        String scheme3;
        Uri uri6;
        String path;
        Uri uri7 = this.v;
        if ((uri7 != null ? uri7.getScheme() : null) == null) {
            uri = this.v;
            if (uri != null) {
                scheme = uri.getScheme();
            } else {
                scheme = null;
            }
            if (scheme == null) {
                uri2 = this.v;
                if (uri2 != null) {
                    scheme2 = uri2.getScheme();
                } else {
                    scheme2 = null;
                }
                if (scheme2 != null) {
                    uri4 = this.v;
                    if (Intrinsics.areEqual(uri4 != null ? uri4.getScheme() : null, "asset")) {
                        Companion.a("Loading assets URI: " + this.v, new Object[0]);
                        assetFileDescriptorOpenFd = getContext().getAssets().openFd(StringsKt.replace$default(String.valueOf(this.v), "asset://", "", false, 4, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(mS….replace(\"asset://\", \"\"))");
                        mediaPlayer2 = this.o;
                        if (mediaPlayer2 != null) {
                            mediaPlayer2.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                        }
                        assetFileDescriptorOpenFd.close();
                    }
                }
                Companion.a("Loading local URI: " + this.v, new Object[0]);
                uri3 = this.v;
                if (uri3 != null && (mediaPlayer = this.o) != null) {
                    mediaPlayer.setDataSource(getContext(), uri3);
                }
            } else {
                uri5 = this.v;
                if (uri5 != null) {
                    scheme3 = uri5.getScheme();
                } else {
                    scheme3 = null;
                }
                if (Intrinsics.areEqual(scheme3, "file") || (uri6 = this.v) == null || (path = uri6.getPath()) == null || !StringsKt.contains$default(path, "/android_assets/", false, 2, (Object) null)) {
                    uri2 = this.v;
                    if (uri2 != null) {
                        scheme2 = uri2.getScheme();
                    } else {
                        scheme2 = null;
                    }
                    if (scheme2 != null) {
                        uri4 = this.v;
                        if (Intrinsics.areEqual(uri4 != null ? uri4.getScheme() : null, "asset")) {
                            Companion.a("Loading assets URI: " + this.v, new Object[0]);
                            assetFileDescriptorOpenFd = getContext().getAssets().openFd(StringsKt.replace$default(String.valueOf(this.v), "asset://", "", false, 4, (Object) null));
                            Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(mS….replace(\"asset://\", \"\"))");
                            mediaPlayer2 = this.o;
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                            }
                            assetFileDescriptorOpenFd.close();
                        }
                    }
                    Companion.a("Loading local URI: " + this.v, new Object[0]);
                    uri3 = this.v;
                    if (uri3 != null) {
                        mediaPlayer.setDataSource(getContext(), uri3);
                    }
                } else {
                    Companion.a("Loading assets URI: " + this.v, new Object[0]);
                    assetFileDescriptorOpenFd = getContext().getAssets().openFd(StringsKt.replace$default(String.valueOf(this.v), "file:///android_assets/", "", false, 4, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(mS…///android_assets/\", \"\"))");
                    mediaPlayer2 = this.o;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                    }
                    assetFileDescriptorOpenFd.close();
                }
            }
        } else {
            Uri uri8 = this.v;
            if (!Intrinsics.areEqual(uri8 != null ? uri8.getScheme() : null, "http")) {
                Uri uri9 = this.v;
                if (!Intrinsics.areEqual(uri9 != null ? uri9.getScheme() : null, "https")) {
                    uri = this.v;
                    if (uri != null) {
                        scheme = uri.getScheme();
                    } else {
                        scheme = null;
                    }
                    if (scheme == null) {
                        uri2 = this.v;
                        if (uri2 != null) {
                            scheme2 = uri2.getScheme();
                        } else {
                            scheme2 = null;
                        }
                        if (scheme2 != null) {
                            uri4 = this.v;
                            if (Intrinsics.areEqual(uri4 != null ? uri4.getScheme() : null, "asset")) {
                                Companion.a("Loading assets URI: " + this.v, new Object[0]);
                                assetFileDescriptorOpenFd = getContext().getAssets().openFd(StringsKt.replace$default(String.valueOf(this.v), "asset://", "", false, 4, (Object) null));
                                Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(mS….replace(\"asset://\", \"\"))");
                                mediaPlayer2 = this.o;
                                if (mediaPlayer2 != null) {
                                    mediaPlayer2.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                                }
                                assetFileDescriptorOpenFd.close();
                            }
                        }
                        Companion.a("Loading local URI: " + this.v, new Object[0]);
                        uri3 = this.v;
                        if (uri3 != null) {
                            mediaPlayer.setDataSource(getContext(), uri3);
                        }
                    } else {
                        uri5 = this.v;
                        if (uri5 != null) {
                            scheme3 = uri5.getScheme();
                        } else {
                            scheme3 = null;
                        }
                        if (Intrinsics.areEqual(scheme3, "file")) {
                            uri2 = this.v;
                            if (uri2 != null) {
                                scheme2 = uri2.getScheme();
                            } else {
                                scheme2 = null;
                            }
                            if (scheme2 != null) {
                                uri4 = this.v;
                                if (Intrinsics.areEqual(uri4 != null ? uri4.getScheme() : null, "asset")) {
                                    Companion.a("Loading assets URI: " + this.v, new Object[0]);
                                    assetFileDescriptorOpenFd = getContext().getAssets().openFd(StringsKt.replace$default(String.valueOf(this.v), "asset://", "", false, 4, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(mS….replace(\"asset://\", \"\"))");
                                    mediaPlayer2 = this.o;
                                    if (mediaPlayer2 != null) {
                                        mediaPlayer2.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                                    }
                                    assetFileDescriptorOpenFd.close();
                                }
                            }
                            Companion.a("Loading local URI: " + this.v, new Object[0]);
                            uri3 = this.v;
                            if (uri3 != null) {
                                mediaPlayer.setDataSource(getContext(), uri3);
                            }
                        } else {
                            uri2 = this.v;
                            if (uri2 != null) {
                                scheme2 = uri2.getScheme();
                            } else {
                                scheme2 = null;
                            }
                            if (scheme2 != null) {
                                uri4 = this.v;
                                if (Intrinsics.areEqual(uri4 != null ? uri4.getScheme() : null, "asset")) {
                                    Companion.a("Loading assets URI: " + this.v, new Object[0]);
                                    assetFileDescriptorOpenFd = getContext().getAssets().openFd(StringsKt.replace$default(String.valueOf(this.v), "asset://", "", false, 4, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "context.assets.openFd(mS….replace(\"asset://\", \"\"))");
                                    mediaPlayer2 = this.o;
                                    if (mediaPlayer2 != null) {
                                        mediaPlayer2.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                                    }
                                    assetFileDescriptorOpenFd.close();
                                }
                            }
                            Companion.a("Loading local URI: " + this.v, new Object[0]);
                            uri3 = this.v;
                            if (uri3 != null) {
                                mediaPlayer.setDataSource(getContext(), uri3);
                            }
                        }
                    }
                }
            }
            Companion.a("Loading web URI: " + this.v, new Object[0]);
            MediaPlayer mediaPlayer3 = this.o;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setDataSource(String.valueOf(this.v));
            }
        }
        MediaPlayer mediaPlayer4 = this.o;
        if (mediaPlayer4 != null) {
            mediaPlayer4.prepareAsync();
        }
    }

    public final void i() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        if (this.K || d() || this.f == null) {
            return;
        }
        View view = this.c;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        View view3 = this.c;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.c;
        if (view4 == null || (viewPropertyAnimatorAnimate = view4.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (interpolator = viewPropertyAnimatorAlpha.setInterpolator(new DecelerateInterpolator())) == null || (listener = interpolator.setListener(new AnimatorListenerAdapter() { // from class: co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$showControls$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                EasyVideoPlayer easyVideoPlayer = this.a;
                if (easyVideoPlayer.M) {
                    easyVideoPlayer.setFullscreen(false);
                }
            }
        })) == null) {
            return;
        }
        listener.start();
    }

    public final void j() {
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.start();
        EasyVideoCallback easyVideoCallback = this.w;
        if (easyVideoCallback != null) {
            easyVideoCallback.a(this);
        }
        if (this.u == null) {
            this.u = new Handler();
        }
        Handler handler = this.u;
        if (handler != null) {
            handler.post(this.O);
        }
        ImageButton imageButton = this.k;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.E);
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        Companion.a("Buffering: %d%%", Integer.valueOf(i));
        SeekBar seekBar = this.f;
        if (seekBar != null) {
            if (i == 100) {
                seekBar.setSecondaryProgress(0);
            } else {
                seekBar.setSecondaryProgress((i / 100) * seekBar.getMax());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EasyVideoCallback easyVideoCallback;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R.id.btnPlayPause) {
            MediaPlayer mediaPlayer = this.o;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                if (this.o == null || !e()) {
                    return;
                }
                MediaPlayer mediaPlayer2 = this.o;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.pause();
                }
                EasyVideoCallback easyVideoCallback2 = this.w;
                if (easyVideoCallback2 != null) {
                    easyVideoCallback2.b(this);
                }
                Handler handler = this.u;
                if (handler == null) {
                    return;
                }
                handler.removeCallbacks(this.O);
                ImageButton imageButton = this.k;
                if (imageButton != null) {
                    imageButton.setImageDrawable(this.D);
                    return;
                }
                return;
            }
            if (this.H && !this.K) {
                a();
            }
        } else {
            if (id != R.id.btnRestart) {
                if (id == R.id.btnRetry) {
                    EasyVideoCallback easyVideoCallback3 = this.w;
                    if (easyVideoCallback3 != null) {
                        easyVideoCallback3.a(this, this.v);
                        return;
                    }
                    return;
                }
                if (id != R.id.btnSubmit || (easyVideoCallback = this.w) == null) {
                    return;
                }
                easyVideoCallback.b(this, this.v);
                return;
            }
            MediaPlayer mediaPlayer3 = this.o;
            if (mediaPlayer3 != null) {
                mediaPlayer3.seekTo(0);
            }
            if (e()) {
                return;
            }
        }
        j();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        EasyVideoCallback easyVideoCallback;
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        Companion.a("onCompletion()", new Object[0]);
        ImageButton imageButton = this.k;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.D);
        }
        if (this.N) {
            Handler handler = this.u;
            if (handler != null) {
                handler.removeCallbacks(this.O);
            }
            SeekBar seekBar = this.f;
            if (seekBar != null) {
                seekBar.setProgress(seekBar.getMax());
            }
            i();
        }
        EasyVideoCallback easyVideoCallback2 = this.w;
        if (easyVideoCallback2 != null) {
            easyVideoCallback2.c(this);
            if (!this.N || (easyVideoCallback = this.w) == null) {
                return;
            }
            easyVideoCallback.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Companion.a("Detached from window", new Object[0]);
        g();
        this.f = null;
        this.g = null;
        this.h = null;
        this.k = null;
        this.i = null;
        this.l = null;
        this.c = null;
        this.e = null;
        this.d = null;
        Handler handler = this.u;
        if (handler != null) {
            handler.removeCallbacks(this.O);
        }
        this.u = null;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        if (i == -38) {
            return false;
        }
        String str2 = "Preparation/playback error (" + i + "): ";
        if (i == -1010) {
            str = "Unsupported";
        } else if (i == -1007) {
            str = "Malformed";
        } else if (i == -1004) {
            str = "I/O error";
        } else if (i == -110) {
            str = "Timed out";
        } else if (i != 100) {
            str = i != 200 ? "Unknown error" : "Not valid for progressive playback";
        } else {
            str = "Server died";
        }
        Exception exc = new Exception(str2 + str);
        EasyVideoCallback easyVideoCallback = this.w;
        if (easyVideoCallback != null) {
            easyVideoCallback.a(this, exc);
        }
        return false;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setKeepScreenOn(true);
        this.u = new Handler();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.o = mediaPlayer;
        mediaPlayer.setOnPreparedListener(this);
        MediaPlayer mediaPlayer2 = this.o;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setOnBufferingUpdateListener(this);
        }
        MediaPlayer mediaPlayer3 = this.o;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setOnCompletionListener(this);
        }
        MediaPlayer mediaPlayer4 = this.o;
        if (mediaPlayer4 != null) {
            mediaPlayer4.setOnVideoSizeChangedListener(this);
        }
        MediaPlayer mediaPlayer5 = this.o;
        if (mediaPlayer5 != null) {
            mediaPlayer5.setOnErrorListener(this);
        }
        MediaPlayer mediaPlayer6 = this.o;
        if (mediaPlayer6 != null) {
            mediaPlayer6.setAudioStreamType(3);
        }
        MediaPlayer mediaPlayer7 = this.o;
        if (mediaPlayer7 != null) {
            mediaPlayer7.setLooping(this.N);
        }
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        TextureView textureView = new TextureView(getContext());
        this.a = textureView;
        addView(textureView, layoutParams);
        TextureView textureView2 = this.a;
        if (textureView2 != null) {
            textureView2.setSurfaceTextureListener(this);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        View viewInflate = layoutInflaterFrom.inflate(R.layout.ujet_evp_include_progress, (ViewGroup) this, false);
        this.d = viewInflate;
        addView(viewInflate);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e = frameLayout;
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type android.widget.FrameLayout");
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{androidx.appcompat.R.attr.selectableItemBackground});
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            frameLayout.setForeground(drawable);
            addView(this.e, new ViewGroup.LayoutParams(-1, -1));
            this.c = layoutInflaterFrom.inflate(R.layout.ujet_evp_include_controls, (ViewGroup) this, false);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 80;
            addView(this.c, layoutParams2);
            if (this.K) {
                FrameLayout frameLayout2 = this.e;
                if (frameLayout2 != null) {
                    frameLayout2.setOnClickListener(null);
                }
                View view = this.c;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                FrameLayout frameLayout3 = this.e;
                if (frameLayout3 != null) {
                    frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            EasyVideoPlayer.a(this.f$0, view2);
                        }
                    });
                }
            }
            View view2 = this.c;
            View viewFindViewById = view2 != null ? view2.findViewById(R.id.seeker) : null;
            SeekBar seekBar = viewFindViewById instanceof SeekBar ? (SeekBar) viewFindViewById : null;
            this.f = seekBar;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            View view3 = this.c;
            View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.position) : null;
            TextView textView = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
            this.g = textView;
            if (textView != null) {
                textView.setText(Util.a(0L));
            }
            View view4 = this.c;
            View viewFindViewById3 = view4 != null ? view4.findViewById(R.id.duration) : null;
            TextView textView2 = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
            this.h = textView2;
            if (textView2 != null) {
                textView2.setText(Util.a(0L));
            }
            View view5 = this.c;
            View viewFindViewById4 = view5 != null ? view5.findViewById(R.id.btnRestart) : null;
            ImageButton imageButton = viewFindViewById4 instanceof ImageButton ? (ImageButton) viewFindViewById4 : null;
            this.i = imageButton;
            if (imageButton != null) {
                imageButton.setOnClickListener(this);
            }
            ImageButton imageButton2 = this.i;
            if (imageButton2 != null) {
                imageButton2.setImageDrawable(this.C);
            }
            View view6 = this.c;
            View viewFindViewById5 = view6 != null ? view6.findViewById(R.id.btnRetry) : null;
            TextView textView3 = viewFindViewById5 instanceof TextView ? (TextView) viewFindViewById5 : null;
            this.j = textView3;
            if (textView3 != null) {
                textView3.setOnClickListener(this);
            }
            TextView textView4 = this.j;
            if (textView4 != null) {
                textView4.setText(this.A);
            }
            View view7 = this.c;
            View viewFindViewById6 = view7 != null ? view7.findViewById(R.id.btnPlayPause) : null;
            ImageButton imageButton3 = viewFindViewById6 instanceof ImageButton ? (ImageButton) viewFindViewById6 : null;
            this.k = imageButton3;
            if (imageButton3 != null) {
                imageButton3.setOnClickListener(this);
            }
            ImageButton imageButton4 = this.k;
            if (imageButton4 != null) {
                imageButton4.setImageDrawable(this.D);
            }
            View view8 = this.c;
            View viewFindViewById7 = view8 != null ? view8.findViewById(R.id.btnSubmit) : null;
            TextView textView5 = viewFindViewById7 instanceof TextView ? (TextView) viewFindViewById7 : null;
            this.l = textView5;
            if (textView5 != null) {
                textView5.setOnClickListener(this);
            }
            TextView textView6 = this.l;
            if (textView6 != null) {
                textView6.setText(this.B);
            }
            View view9 = this.c;
            View viewFindViewById8 = view9 != null ? view9.findViewById(R.id.labelCustom) : null;
            TextView textView7 = viewFindViewById8 instanceof TextView ? (TextView) viewFindViewById8 : null;
            this.m = textView7;
            if (textView7 != null) {
                textView7.setText(this.F);
            }
            View view10 = this.c;
            View viewFindViewById9 = view10 != null ? view10.findViewById(R.id.labelBottom) : null;
            this.n = viewFindViewById9 instanceof TextView ? (TextView) viewFindViewById9 : null;
            setBottomLabelText(this.G);
            c();
            setControlsEnabled(false);
            b();
            f();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        Companion.a("onPrepared()", new Object[0]);
        View view = this.d;
        if (view != null) {
            view.setVisibility(4);
        }
        this.q = true;
        EasyVideoCallback easyVideoCallback = this.w;
        if (easyVideoCallback != null) {
            easyVideoCallback.e(this);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(Util.a(mediaPlayer.getDuration()));
        }
        SeekBar seekBar = this.f;
        if (seekBar != null) {
            seekBar.setProgress(0);
        }
        SeekBar seekBar2 = this.f;
        if (seekBar2 != null) {
            seekBar2.setMax(mediaPlayer.getDuration());
        }
        setControlsEnabled(true);
        int iMax = (int) Math.max(this.J, 0.0d);
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText(Util.a(iMax));
        }
        int i = this.J;
        if (i > 0) {
            MediaPlayer mediaPlayer2 = this.o;
            if (mediaPlayer2 != null) {
                mediaPlayer2.seekTo(i);
            }
            this.J = -1;
            if (e()) {
                return;
            }
            j();
            return;
        }
        if (!this.I) {
            MediaPlayer mediaPlayer3 = this.o;
            if (mediaPlayer3 != null) {
                mediaPlayer3.start();
            }
            MediaPlayer mediaPlayer4 = this.o;
            if (mediaPlayer4 != null) {
                mediaPlayer4.pause();
                return;
            }
            return;
        }
        if (!this.K && this.H) {
            a();
        }
        j();
        int i2 = this.J;
        if (i2 > 0) {
            MediaPlayer mediaPlayer5 = this.o;
            if (mediaPlayer5 != null) {
                mediaPlayer5.seekTo(i2);
            }
            this.J = -1;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (!z || (mediaPlayer = this.o) == null) {
            return;
        }
        mediaPlayer.seekTo(i);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        boolean zE = e();
        this.r = zE;
        if (!zE || (mediaPlayer = this.o) == null) {
            return;
        }
        mediaPlayer.pause();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (!this.r || (mediaPlayer = this.o) == null) {
            return;
        }
        mediaPlayer.start();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Companion.a("Surface texture available: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
        this.s = i;
        this.t = i2;
        this.p = true;
        Surface surface = new Surface(surfaceTexture);
        this.b = surface;
        if (!this.q) {
            f();
            return;
        }
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Companion.a("Surface texture destroyed", new Object[0]);
        this.p = false;
        this.b = null;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Companion.a("Surface texture changed: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer != null) {
            int videoWidth = mediaPlayer.getVideoWidth();
            MediaPlayer mediaPlayer2 = this.o;
            if (mediaPlayer2 != null) {
                a(i, i2, videoWidth, mediaPlayer2.getVideoHeight());
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        Companion.a("Video size changed: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
        a(this.s, this.t, i, i2);
    }

    public void setAutoFullscreen(boolean autoFullscreen) {
        this.M = autoFullscreen;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.I = autoPlay;
    }

    public void setBottomLabelText(CharSequence text) {
        this.G = text;
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(text);
        }
        if (text != null) {
            String string = text.toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare(string.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (string.subSequence(i, length + 1).toString().length() != 0) {
                TextView textView2 = this.n;
                if (textView2 == null) {
                    return;
                }
                textView2.setVisibility(0);
                return;
            }
        }
        TextView textView3 = this.n;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    public void setBottomLabelTextRes(int textRes) {
        setBottomLabelText(getResources().getText(textRes));
    }

    public void setCallback(EasyVideoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.w = callback;
    }

    public void setCustomLabelText(CharSequence text) {
        this.F = text;
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(text);
        }
        setRightAction(5);
    }

    public void setCustomLabelTextRes(int textRes) {
        setCustomLabelText(getResources().getText(textRes));
    }

    public void setHideControlsOnPlay(boolean hide) {
        this.H = hide;
    }

    public void setInitialPosition(int pos) {
        this.J = pos;
    }

    public void setLeftAction(int action) {
        if (action < 0 || action > 2) {
            throw new IllegalArgumentException("Invalid left action specified.");
        }
        this.mLeftAction = action;
        b();
    }

    public void setLoop(boolean loop) {
        this.N = loop;
        MediaPlayer mediaPlayer = this.o;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(loop);
        }
    }

    public void setPauseDrawable(Drawable drawable) {
        ImageButton imageButton;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.E = drawable;
        if (!e() || (imageButton = this.k) == null) {
            return;
        }
        imageButton.setImageDrawable(drawable);
    }

    public void setPauseDrawableRes(int res) {
        Drawable drawable = AppCompatResources.getDrawable(getContext(), res);
        if (drawable != null) {
            setPauseDrawable(drawable);
        }
    }

    public void setPlayDrawable(Drawable drawable) {
        ImageButton imageButton;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.D = drawable;
        if (e() || (imageButton = this.k) == null) {
            return;
        }
        imageButton.setImageDrawable(drawable);
    }

    public void setPlayDrawableRes(int res) {
        Drawable drawable = AppCompatResources.getDrawable(getContext(), res);
        if (drawable != null) {
            setPlayDrawable(drawable);
        }
    }

    public void setProgressCallback(EasyVideoProgressCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.x = callback;
    }

    public void setRestartDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.C = drawable;
        ImageButton imageButton = this.i;
        if (imageButton != null) {
            imageButton.setImageDrawable(drawable);
        }
    }

    public void setRestartDrawableRes(int res) {
        Drawable drawable = AppCompatResources.getDrawable(getContext(), res);
        if (drawable != null) {
            setRestartDrawable(drawable);
        }
    }

    public void setRetryText(CharSequence text) {
        this.A = text;
        TextView textView = this.j;
        if (textView == null) {
            return;
        }
        textView.setText(text);
    }

    public void setRetryTextRes(int res) {
        setRetryText(getResources().getText(res));
    }

    public void setRightAction(int action) {
        if (action < 3 || action > 5) {
            throw new IllegalArgumentException("Invalid right action specified.");
        }
        this.mRightAction = action;
        b();
    }

    public void setSource(Uri source) {
        MediaPlayer mediaPlayer;
        Intrinsics.checkNotNullParameter(source, "source");
        boolean z = this.v != null;
        if (z && (mediaPlayer = this.o) != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable unused) {
            }
            Handler handler = this.u;
            if (handler != null) {
                handler.removeCallbacks(this.O);
                ImageButton imageButton = this.k;
                if (imageButton != null) {
                    imageButton.setImageDrawable(this.E);
                }
            }
        }
        this.v = source;
        if (this.o != null) {
            if (!z) {
                f();
                return;
            }
            setControlsEnabled(false);
            SeekBar seekBar = this.f;
            if (seekBar != null) {
                seekBar.setProgress(0);
            }
            SeekBar seekBar2 = this.f;
            if (seekBar2 != null) {
                seekBar2.setEnabled(false);
            }
            MediaPlayer mediaPlayer2 = this.o;
            if (mediaPlayer2 != null) {
                mediaPlayer2.reset();
            }
            EasyVideoCallback easyVideoCallback = this.w;
            if (easyVideoCallback != null) {
                easyVideoCallback.d(this);
            }
            try {
                h();
            } catch (IOException e) {
                EasyVideoCallback easyVideoCallback2 = this.w;
                if (easyVideoCallback2 != null) {
                    easyVideoCallback2.a(this, e);
                }
            }
        }
    }

    public void setSubmitText(CharSequence text) {
        this.B = text;
        TextView textView = this.l;
        if (textView == null) {
            return;
        }
        textView.setText(text);
    }

    public void setSubmitTextRes(int res) {
        setSubmitText(getResources().getText(res));
    }

    public void setThemeColor(int color) {
        this.L = color;
        c();
    }

    public void setThemeColorRes(int colorRes) {
        setThemeColor(ContextCompat.getColor(getContext(), colorRes));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$mUpdateCounters$1] */
    public EasyVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mLeftAction = 1;
        this.mRightAction = 3;
        this.H = true;
        this.J = -1;
        this.O = new Runnable() { // from class: co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$mUpdateCounters$1
            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer;
                EasyVideoPlayer easyVideoPlayer = this.a;
                if (easyVideoPlayer.u == null || !easyVideoPlayer.q || easyVideoPlayer.f == null || (mediaPlayer = easyVideoPlayer.o) == null) {
                    return;
                }
                int duration = mediaPlayer.getDuration();
                MediaPlayer mediaPlayer2 = this.a.o;
                int iCoerceAtMost = mediaPlayer2 != null ? RangesKt.coerceAtMost(mediaPlayer2.getCurrentPosition(), duration) : -1;
                TextView textView = this.a.g;
                if (textView != null) {
                    textView.setText(Util.a(iCoerceAtMost));
                }
                TextView textView2 = this.a.h;
                if (textView2 != null) {
                    textView2.setText(Util.a(duration));
                }
                SeekBar seekBar = this.a.f;
                if (seekBar != null) {
                    seekBar.setProgress(iCoerceAtMost);
                }
                SeekBar seekBar2 = this.a.f;
                if (seekBar2 != null) {
                    seekBar2.setMax(duration);
                }
                EasyVideoProgressCallback easyVideoProgressCallback = this.a.x;
                if (easyVideoProgressCallback != null) {
                    easyVideoProgressCallback.a();
                }
                Handler handler = this.a.u;
                if (handler != null) {
                    handler.postDelayed(this, 100L);
                }
            }
        };
        a(context, attributeSet);
    }

    public final void a(int i, int i2, int i3, int i4) {
        int i5;
        double d = ((double) i4) / ((double) i3);
        int i6 = (int) (((double) i) * d);
        if (i2 > i6) {
            i5 = i;
        } else {
            i5 = (int) (((double) i2) / d);
            i6 = i2;
        }
        int i7 = (i - i5) / 2;
        int i8 = (i2 - i6) / 2;
        Matrix matrix = new Matrix();
        TextureView textureView = this.a;
        if (textureView != null) {
            textureView.getTransform(matrix);
        }
        matrix.setScale(i5 / i, i6 / i2);
        matrix.postTranslate(i7, i8);
        TextureView textureView2 = this.a;
        if (textureView2 != null) {
            textureView2.setTransform(matrix);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v3, types: [co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$mUpdateCounters$1] */
    public EasyVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mLeftAction = 1;
        this.mRightAction = 3;
        this.H = true;
        this.J = -1;
        this.O = new Runnable() { // from class: co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$mUpdateCounters$1
            @Override // java.lang.Runnable
            public final void run() {
                MediaPlayer mediaPlayer;
                EasyVideoPlayer easyVideoPlayer = this.a;
                if (easyVideoPlayer.u == null || !easyVideoPlayer.q || easyVideoPlayer.f == null || (mediaPlayer = easyVideoPlayer.o) == null) {
                    return;
                }
                int duration = mediaPlayer.getDuration();
                MediaPlayer mediaPlayer2 = this.a.o;
                int iCoerceAtMost = mediaPlayer2 != null ? RangesKt.coerceAtMost(mediaPlayer2.getCurrentPosition(), duration) : -1;
                TextView textView = this.a.g;
                if (textView != null) {
                    textView.setText(Util.a(iCoerceAtMost));
                }
                TextView textView2 = this.a.h;
                if (textView2 != null) {
                    textView2.setText(Util.a(duration));
                }
                SeekBar seekBar = this.a.f;
                if (seekBar != null) {
                    seekBar.setProgress(iCoerceAtMost);
                }
                SeekBar seekBar2 = this.a.f;
                if (seekBar2 != null) {
                    seekBar2.setMax(duration);
                }
                EasyVideoProgressCallback easyVideoProgressCallback = this.a.x;
                if (easyVideoProgressCallback != null) {
                    easyVideoProgressCallback.a();
                }
                Handler handler = this.a.u;
                if (handler != null) {
                    handler.postDelayed(this, 100L);
                }
            }
        };
        a(context, attributeSet);
    }

    public final void a() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        if (this.K || !d() || this.f == null) {
            return;
        }
        View view = this.c;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.c;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.c;
        if (view4 == null || (viewPropertyAnimatorAnimate = view4.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (interpolator = viewPropertyAnimatorAlpha.setInterpolator(new DecelerateInterpolator())) == null || (listener = interpolator.setListener(new AnimatorListenerAdapter() { // from class: co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer$hideControls$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                this.a.setFullscreen(true);
                View view5 = this.a.c;
                if (view5 != null) {
                    view5.setVisibility(4);
                }
            }
        })) == null) {
            return;
        }
        listener.start();
    }

    public final void a(Context context, AttributeSet attributeSet) {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        setBackgroundColor(-16777216);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.UjetEasyVideoPlayer, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…       0, 0\n            )");
            try {
                String string = typedArrayObtainStyledAttributes.getString(R.styleable.UjetEasyVideoPlayer_ujet_evp_source);
                if (string != null) {
                    int length = string.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = Intrinsics.compare(string.charAt(!z ? i : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    if (string.subSequence(i, length + 1).toString().length() > 0) {
                        this.v = Uri.parse(string);
                    }
                }
                this.mLeftAction = typedArrayObtainStyledAttributes.getInteger(R.styleable.UjetEasyVideoPlayer_ujet_evp_leftAction, 1);
                this.mRightAction = typedArrayObtainStyledAttributes.getInteger(R.styleable.UjetEasyVideoPlayer_ujet_evp_rightAction, 3);
                this.F = typedArrayObtainStyledAttributes.getText(R.styleable.UjetEasyVideoPlayer_ujet_evp_customLabelText);
                this.A = typedArrayObtainStyledAttributes.getText(R.styleable.UjetEasyVideoPlayer_ujet_evp_retryText);
                this.B = typedArrayObtainStyledAttributes.getText(R.styleable.UjetEasyVideoPlayer_ujet_evp_submitText);
                this.G = typedArrayObtainStyledAttributes.getText(R.styleable.UjetEasyVideoPlayer_ujet_evp_bottomText);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.UjetEasyVideoPlayer_ujet_evp_restartDrawable, -1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.UjetEasyVideoPlayer_ujet_evp_playDrawable, -1);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.UjetEasyVideoPlayer_ujet_evp_pauseDrawable, -1);
                if (resourceId != -1) {
                    this.C = AppCompatResources.getDrawable(context, resourceId);
                }
                if (resourceId2 != -1) {
                    this.D = AppCompatResources.getDrawable(context, resourceId2);
                }
                if (resourceId3 != -1) {
                    this.E = AppCompatResources.getDrawable(context, resourceId3);
                }
                this.H = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetEasyVideoPlayer_ujet_evp_hideControlsOnPlay, true);
                this.I = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetEasyVideoPlayer_ujet_evp_autoPlay, false);
                this.K = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetEasyVideoPlayer_ujet_evp_disableControls, false);
                int i2 = R.styleable.UjetEasyVideoPlayer_ujet_evp_themeColor;
                TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{androidx.appcompat.R.attr.colorPrimary});
                try {
                    int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
                    typedArrayObtainStyledAttributes2.recycle();
                    this.L = typedArrayObtainStyledAttributes.getColor(i2, color);
                    this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetEasyVideoPlayer_ujet_evp_autoFullscreen, false);
                    this.N = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetEasyVideoPlayer_ujet_evp_loop, false);
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            this.mLeftAction = 1;
            this.mRightAction = 3;
            this.H = true;
            this.I = false;
            this.K = false;
            TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(new int[]{androidx.appcompat.R.attr.colorPrimary});
            try {
                int color2 = typedArrayObtainStyledAttributes3.getColor(0, 0);
                typedArrayObtainStyledAttributes3.recycle();
                this.L = color2;
                this.M = false;
                this.N = false;
            } catch (Throwable th3) {
                typedArrayObtainStyledAttributes3.recycle();
                throw th3;
            }
        }
        if (this.A == null) {
            this.A = context.getResources().getText(R.string.ujet_evp_retry);
        }
        if (this.B == null) {
            this.B = context.getResources().getText(R.string.ujet_common_submit);
        }
        if (this.C == null) {
            this.C = AppCompatResources.getDrawable(context, R.drawable.ujet_evp_action_restart);
        }
        if (this.D == null) {
            this.D = AppCompatResources.getDrawable(context, R.drawable.ujet_evp_action_play);
        }
        if (this.E == null) {
            this.E = AppCompatResources.getDrawable(context, R.drawable.ujet_evp_action_pause);
        }
    }

    public static final void a(EasyVideoPlayer easyVideoPlayer, View view) {
        Intrinsics.checkNotNullParameter(easyVideoPlayer, "this$0");
        if (easyVideoPlayer.K) {
            return;
        }
        if (easyVideoPlayer.d()) {
            easyVideoPlayer.a();
        } else {
            easyVideoPlayer.i();
        }
    }

    public static void a(View view, int i) {
        if (view.getBackground() instanceof RippleDrawable) {
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
            ((RippleDrawable) background).setColor(ColorStateList.valueOf(Color.argb(Math.round(Color.alpha(i) * 0.3f), Color.red(i), Color.green(i), Color.blue(i))));
        }
    }
}
