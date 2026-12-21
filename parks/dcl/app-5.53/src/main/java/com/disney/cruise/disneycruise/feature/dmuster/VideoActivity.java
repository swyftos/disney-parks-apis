package com.disney.cruise.disneycruise.feature.dmuster;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.view.CommonVideoPlayerView;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/VideoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView$OnEvenListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPlayerError", "onStop", "onDestroy", "finish", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/dmuster/VideoViewModel;", "videoViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getVideoViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setVideoViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "videoViewModel", "Lcom/disney/cruise/disneycruise/feature/dmuster/VideoViewModel;", "Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView;", "videoPlayerView", "Lcom/go/disney/disneycruise/common/view/CommonVideoPlayerView;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class VideoActivity extends AppCompatActivity implements CommonVideoPlayerView.OnEvenListener, TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Trace _nr_trace;
    private CommonVideoPlayerView videoPlayerView;
    private VideoViewModel videoViewModel;

    @Inject
    public DclViewModelFactory<VideoViewModel> videoViewModelFactory;

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
        return INSTANCE.getNavigationEntry(context, uri);
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    public final DclViewModelFactory<VideoViewModel> getVideoViewModelFactory() {
        DclViewModelFactory<VideoViewModel> dclViewModelFactory = this.videoViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoViewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("VideoActivity");
        VideoViewModel videoViewModel = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "VideoActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "VideoActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(R$layout.activity_video);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
        windowInsetsControllerCompat.setSystemBarsBehavior(2);
        this.videoPlayerView = findViewById(R$id.videoPlayerView);
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).getDclOnBoardAuthenticationComponent().inject(this);
        this.videoViewModel = (VideoViewModel) ViewModelProviders.of(this, getVideoViewModelFactory()).get(VideoViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            VideoViewModel videoViewModel2 = this.videoViewModel;
            if (videoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoViewModel");
                videoViewModel2 = null;
            }
            videoViewModel2.extractExtras(extras);
            CommonVideoPlayerView commonVideoPlayerView = this.videoPlayerView;
            if (commonVideoPlayerView != null) {
                VideoViewModel videoViewModel3 = this.videoViewModel;
                if (videoViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoViewModel");
                } else {
                    videoViewModel = videoViewModel3;
                }
                CommonVideoPlayerView.initVideoPlayer$default(commonVideoPlayerView, videoViewModel.getUrl(), 0L, (DefaultTrackSelector) null, (DefaultLoadControl) null, (DefaultRenderersFactory) null, 30, (Object) null);
            }
        }
        CommonVideoPlayerView commonVideoPlayerView2 = this.videoPlayerView;
        if (commonVideoPlayerView2 != null) {
            commonVideoPlayerView2.setEventListener(this);
        }
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.feature.dmuster.VideoActivity.onCreate.3
            {
                super(true);
            }

            public void handleOnBackPressed() {
                CommonVideoPlayerView commonVideoPlayerView3 = VideoActivity.this.videoPlayerView;
                if (commonVideoPlayerView3 != null) {
                    commonVideoPlayerView3.pause();
                }
                setEnabled(false);
                VideoActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
        TraceMachine.exitMethod();
    }

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        CommonVideoPlayerView commonVideoPlayerView = this.videoPlayerView;
        if (commonVideoPlayerView != null) {
            commonVideoPlayerView.resume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPlayerError() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Video cannot be played");
        builder.setNegativeButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.dmuster.VideoActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VideoActivity.onPlayerError$lambda$2(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlayerError$lambda$2(VideoActivity videoActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        videoActivity.finish();
    }

    protected void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped();
        super.onStop();
        CommonVideoPlayerView commonVideoPlayerView = this.videoPlayerView;
        if (commonVideoPlayerView != null) {
            commonVideoPlayerView.pause();
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        CommonVideoPlayerView commonVideoPlayerView = this.videoPlayerView;
        if (commonVideoPlayerView != null) {
            commonVideoPlayerView.releasePlayer();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R$anim.slide_in_from_left, R$anim.slide_out_to_right);
    }

    /* JADX INFO: compiled from: VideoActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/VideoActivity$Companion;", "", "<init>", "()V", "QUERY", "", "VIDEO_LINK_CATEGORY", "PAGE_VARIANT", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "query", "Landroid/net/Uri;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r1v7, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, Uri query) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(query, "query");
            Intent intent = new Intent(context, (Class<?>) VideoActivity.class);
            intent.putExtra("videoUrl", query);
            ?? Build2 = new IntentNavigationEntry.Builder(intent).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left)).build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "build(...)");
            return Build2;
        }
    }
}
