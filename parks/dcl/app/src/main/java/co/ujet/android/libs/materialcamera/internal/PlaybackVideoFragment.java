package co.ujet.android.libs.materialcamera.internal;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.libs.easyvideoplayer.EasyVideoCallback;
import co.ujet.android.libs.easyvideoplayer.EasyVideoPlayer;
import co.ujet.android.libs.materialcamera.util.CameraUtil;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lco/ujet/android/libs/materialcamera/internal/PlaybackVideoFragment;", "Landroidx/fragment/app/Fragment;", "Lco/ujet/android/libs/materialcamera/internal/CameraUriInterface;", "Lco/ujet/android/libs/easyvideoplayer/EasyVideoCallback;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nPlaybackVideoFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackVideoFragment.kt\nco/ujet/android/libs/materialcamera/internal/PlaybackVideoFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n1#2:192\n*E\n"})
public final class PlaybackVideoFragment extends Fragment implements CameraUriInterface, EasyVideoCallback, TraceFieldInterface {
    public Trace _nr_trace;
    public EasyVideoPlayer a;
    public Uri b;
    public BaseCaptureInterface c;
    public Handler d;
    public final PlaybackVideoFragment$mCountdownRunnable$1 e = new Runnable() { // from class: co.ujet.android.libs.materialcamera.internal.PlaybackVideoFragment$mCountdownRunnable$1
        @Override // java.lang.Runnable
        public final void run() {
            PlaybackVideoFragment playbackVideoFragment = this.a;
            if (playbackVideoFragment.a != null) {
                BaseCaptureInterface baseCaptureInterface = playbackVideoFragment.c;
                long jT1 = (baseCaptureInterface != null ? baseCaptureInterface.T1() : 0L) - System.currentTimeMillis();
                if (jT1 <= 0) {
                    PlaybackVideoFragment playbackVideoFragment2 = this.a;
                    EasyVideoPlayer easyVideoPlayer = playbackVideoFragment2.a;
                    if (easyVideoPlayer != null) {
                        easyVideoPlayer.g();
                    }
                    playbackVideoFragment2.a = null;
                    BaseCaptureInterface baseCaptureInterface2 = playbackVideoFragment2.c;
                    if (baseCaptureInterface2 != null) {
                        baseCaptureInterface2.b(playbackVideoFragment2.b);
                        return;
                    }
                    return;
                }
                EasyVideoPlayer easyVideoPlayer2 = this.a.a;
                if (easyVideoPlayer2 != null) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("-%s", Arrays.copyOf(new Object[]{CameraUtil.a(jT1)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    easyVideoPlayer2.setBottomLabelText(str);
                }
                Handler handler = this.a.d;
                if (handler != null) {
                    handler.postDelayed(this, 200L);
                }
            }
        }
    };

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/libs/materialcamera/internal/PlaybackVideoFragment$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Override // co.ujet.android.libs.materialcamera.internal.CameraUriInterface
    public final Uri a() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return (Uri) arguments.getParcelable("output_uri");
        }
        return null;
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void b(EasyVideoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void c(EasyVideoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void d(EasyVideoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void e(EasyVideoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        this.c = (BaseCaptureInterface) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "PlaybackVideoFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PlaybackVideoFragment#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.ujet_mcam_fragment_videoplayback, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacks(this.e);
        }
        this.d = null;
        EasyVideoPlayer easyVideoPlayer = this.a;
        if (easyVideoPlayer != null) {
            easyVideoPlayer.g();
        }
        this.a = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.c = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        MediaPlayer mediaPlayer;
        super.onPause();
        EasyVideoPlayer easyVideoPlayer = this.a;
        if (easyVideoPlayer != null) {
            easyVideoPlayer.g();
        }
        EasyVideoPlayer easyVideoPlayer2 = this.a;
        if (easyVideoPlayer2 != null && (mediaPlayer = easyVideoPlayer2.o) != null) {
            easyVideoPlayer2.q = false;
            mediaPlayer.reset();
            easyVideoPlayer2.q = false;
        }
        this.a = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.setRequestedOrientation(-1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        EasyVideoPlayer easyVideoPlayer;
        BaseCaptureInterface baseCaptureInterface;
        BaseCaptureInterface baseCaptureInterface2;
        EasyVideoPlayer easyVideoPlayer2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EasyVideoPlayer easyVideoPlayer3 = (EasyVideoPlayer) view.findViewById(R.id.playbackView);
        if (easyVideoPlayer3 != null) {
            easyVideoPlayer3.setCallback(this);
            BaseCaptureInterface baseCaptureInterface3 = this.c;
            if (baseCaptureInterface3 != null) {
                easyVideoPlayer3.setSubmitTextRes(baseCaptureInterface3.Q0());
            }
            BaseCaptureInterface baseCaptureInterface4 = this.c;
            if (baseCaptureInterface4 != null) {
                easyVideoPlayer3.setRetryTextRes(baseCaptureInterface4.x0());
            }
            BaseCaptureInterface baseCaptureInterface5 = this.c;
            if (baseCaptureInterface5 != null) {
                easyVideoPlayer3.setPlayDrawableRes(baseCaptureInterface5.K());
            }
            BaseCaptureInterface baseCaptureInterface6 = this.c;
            if (baseCaptureInterface6 != null) {
                easyVideoPlayer3.setPauseDrawableRes(baseCaptureInterface6.P1());
            }
            easyVideoPlayer3.setRightAction(4);
        } else {
            easyVideoPlayer3 = null;
        }
        this.a = easyVideoPlayer3;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("allow_retry", true) && (easyVideoPlayer2 = this.a) != null) {
            easyVideoPlayer2.setLeftAction(2);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            int i = arguments2.getInt("primary_color");
            EasyVideoPlayer easyVideoPlayer4 = this.a;
            if (easyVideoPlayer4 != null) {
                easyVideoPlayer4.setThemeColor(i);
            }
        }
        Bundle arguments3 = getArguments();
        this.b = arguments3 != null ? (Uri) arguments3.getParcelable("output_uri") : null;
        BaseCaptureInterface baseCaptureInterface7 = this.c;
        if (baseCaptureInterface7 != null && baseCaptureInterface7.q1() && (baseCaptureInterface = this.c) != null && baseCaptureInterface.h1() && (baseCaptureInterface2 = this.c) != null && baseCaptureInterface2.U0()) {
            BaseCaptureInterface baseCaptureInterface8 = this.c;
            long jT1 = (baseCaptureInterface8 != null ? baseCaptureInterface8.T1() : 0L) - System.currentTimeMillis();
            EasyVideoPlayer easyVideoPlayer5 = this.a;
            if (easyVideoPlayer5 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("-%s", Arrays.copyOf(new Object[]{CameraUtil.a(jT1)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                easyVideoPlayer5.setBottomLabelText(str);
            }
            Handler handler = this.d;
            if (handler == null) {
                this.d = new Handler();
            } else {
                handler.removeCallbacks(this.e);
            }
            Handler handler2 = this.d;
            if (handler2 != null) {
                handler2.post(this.e);
            }
        }
        Uri uri = this.b;
        if (uri == null || (easyVideoPlayer = this.a) == null) {
            return;
        }
        easyVideoPlayer.setSource(uri);
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void a(EasyVideoPlayer player, Exception e) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(e, "e");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0, new Intent().putExtra("mcam_error", e));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void b(EasyVideoPlayer player, Uri source) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
        EasyVideoPlayer easyVideoPlayer = this.a;
        if (easyVideoPlayer != null) {
            easyVideoPlayer.g();
        }
        this.a = null;
        BaseCaptureInterface baseCaptureInterface = this.c;
        if (baseCaptureInterface != null) {
            baseCaptureInterface.b(this.b);
        }
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void a(EasyVideoPlayer player, Uri source) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
        BaseCaptureInterface baseCaptureInterface = this.c;
        if (baseCaptureInterface != null) {
            baseCaptureInterface.c(this.b);
        }
    }

    @Override // co.ujet.android.libs.easyvideoplayer.EasyVideoCallback
    public final void a(EasyVideoPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
    }
}
