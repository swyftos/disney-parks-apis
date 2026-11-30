package com.disney.media.ar.plus;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.e0;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import b7.b0;
import b7.d0;
import b7.l0;
import b7.w0;
import b7.y;
import com.bumptech.glide.request.h;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.media.ar.plus.PreviewActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import e6.r;
import e6.z;
import j6.k;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.j;
import wk.j1;
import wk.k1;
import wk.l1;
import xg.a;
import zg.q;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0011\u0010\u0004R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010&¨\u0006?"}, d2 = {"Lcom/disney/media/ar/plus/PreviewActivity;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/e0;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "t1", "s1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onStart", "onStop", "onBackPressed", "onDestroy", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "a", "Ljava/util/concurrent/ExecutorService;", "singleThreadExecutor", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/Future;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "mediaExportTask", "Landroidx/media3/ui/PlayerView;", "c", "Landroidx/media3/ui/PlayerView;", "videoPreview", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "imagePreview", "Landroid/net/Uri;", "e", "Landroid/net/Uri;", "mediaUri", "Ljava/io/File;", "f", "Ljava/io/File;", "mediaFile", C4Constants.LogDomain.DEFAULT, "g", "Ljava/lang/String;", "mediaMimeType", "Landroidx/media3/exoplayer/ExoPlayer;", "h", "Landroidx/media3/exoplayer/ExoPlayer;", "player", C4Constants.LogDomain.DEFAULT, "i", "I", "playerWindowIndex", C4Constants.LogDomain.DEFAULT, "j", "J", "playerPosition", "k", "exportedMediaUri", "m", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nPreviewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.kt\ncom/disney/media/ar/plus/PreviewActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,278:1\n1#2:279\n*E\n"})
public final class PreviewActivity extends androidx.appcompat.app.d implements e0, TraceFieldInterface {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AtomicReference<Future<?>> mediaExportTask = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private PlayerView videoPreview;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ImageView imagePreview;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Uri mediaUri;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private File mediaFile;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String mediaMimeType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private ExoPlayer player;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int playerWindowIndex;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long playerPosition;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private Uri exportedMediaUri;
    public Trace l;

    /* JADX INFO: renamed from: com.disney.media.ar.plus.PreviewActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/media/ar/plus/PreviewActivity$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "sharedTransitionView", "Ljava/io/File;", "file", C4Constants.LogDomain.DEFAULT, "mimeType", C4Constants.LogDomain.DEFAULT, "b", "(Landroid/app/Activity;Landroid/view/View;Ljava/io/File;Ljava/lang/String;)V", "BUNDLE_ARG_PLAYER_WINDOW_INDEX", "Ljava/lang/String;", "BUNDLE_ARG_PLAYER_POSITION", "BUNDLE_ARG_EXPORTED_MEDIA_URI", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Activity activity, View view, File file, String str) {
            activity.getApplication().startActivity(new Intent(activity, (Class<?>) PreviewActivity.class).setAction("android.intent.action.VIEW").setDataAndType(Uri.fromFile(file), str).addFlags(268435456), ActivityOptions.makeSceneTransitionAnimation(activity, view, activity.getString(l1.transition_shared_dummy)).toBundle());
        }

        @JvmStatic
        public final void b(@NotNull final Activity activity, @NotNull final View sharedTransitionView, @NotNull final File file, @NotNull final String mimeType) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sharedTransitionView, "sharedTransitionView");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            activity.runOnUiThread(new Runnable() { // from class: wk.h1
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewActivity.Companion.c(activity, sharedTransitionView, file, mimeType);
                }
            });
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"com/disney/media/ar/plus/PreviewActivity$b", "Lb7/l0;", C4Constants.LogDomain.DEFAULT, "windowIndex", "Lb7/d0$b;", "mediaPeriodId", "Lb7/y;", "loadEventInfo", "Lb7/b0;", "mediaLoadData", C4Constants.LogDomain.DEFAULT, "onLoadCompleted", "(ILb7/d0$b;Lb7/y;Lb7/b0;)V", "Ljava/io/IOException;", "error", C4Constants.LogDomain.DEFAULT, "wasCanceled", "onLoadError", "(ILb7/d0$b;Lb7/y;Lb7/b0;Ljava/io/IOException;Z)V", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements l0 {
        final /* synthetic */ w0 a;
        final /* synthetic */ PreviewActivity b;

        b(w0 w0Var, PreviewActivity previewActivity) {
            this.a = w0Var;
            this.b = previewActivity;
        }

        public void onLoadCompleted(int windowIndex, d0.b mediaPeriodId, y loadEventInfo, b0 mediaLoadData) {
            Intrinsics.checkNotNullParameter(loadEventInfo, "loadEventInfo");
            Intrinsics.checkNotNullParameter(mediaLoadData, "mediaLoadData");
            this.a.q(this);
            this.b.startPostponedEnterTransition();
        }

        public void onLoadError(int windowIndex, d0.b mediaPeriodId, y loadEventInfo, b0 mediaLoadData, IOException error, boolean wasCanceled) {
            Intrinsics.checkNotNullParameter(loadEventInfo, "loadEventInfo");
            Intrinsics.checkNotNullParameter(mediaLoadData, "mediaLoadData");
            Intrinsics.checkNotNullParameter(error, "error");
            this.a.q(this);
            this.b.finish();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/media/ar/plus/PreviewActivity$c", "Le6/z$d;", C4Constants.LogDomain.DEFAULT, "onRenderedFirstFrame", "()V", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c implements z.d {
        c() {
        }

        public void onRenderedFirstFrame() {
            View view = PreviewActivity.this.videoPreview;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
                view = null;
            }
            view.setBackgroundColor(-16777216);
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J7\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/media/ar/plus/PreviewActivity$d", "Lcom/bumptech/glide/request/h;", "Landroid/graphics/drawable/Drawable;", "Lzg/q;", "e", C4Constants.LogDomain.DEFAULT, "model", "Lph/j;", "target", C4Constants.LogDomain.DEFAULT, "isFirstResource", "onLoadFailed", "(Lzg/q;Ljava/lang/Object;Lph/j;Z)Z", "resource", "Lxg/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lph/j;Lxg/a;Z)Z", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class d implements h<Drawable> {
        d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(Drawable resource, Object model, j<Drawable> target, a dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            PreviewActivity.this.startPostponedEnterTransition();
            ImageView imageView = PreviewActivity.this.imagePreview;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
                imageView = null;
            }
            imageView.setBackgroundColor(-16777216);
            return false;
        }

        public boolean onLoadFailed(q e, Object model, j<Drawable> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(target, "target");
            PreviewActivity.this.finish();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n1(PreviewActivity previewActivity) {
        File file = previewActivity.mediaFile;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaFile");
            file = null;
        }
        file.delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(PreviewActivity previewActivity, View view) {
        previewActivity.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(final PreviewActivity previewActivity, final View view) {
        view.setEnabled(false);
        Future<?> andSet = previewActivity.mediaExportTask.getAndSet(previewActivity.singleThreadExecutor.submit(new Runnable() { // from class: wk.f1
            @Override // java.lang.Runnable
            public final void run() {
                PreviewActivity.q1(this.a, view);
            }
        }));
        if (andSet != null) {
            andSet.cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void q1(PreviewActivity previewActivity, final View view) {
        Uri uriC = previewActivity.exportedMediaUri;
        Uri uri = null;
        String str = null;
        if (uriC == null) {
            File file = previewActivity.mediaFile;
            if (file == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaFile");
                file = null;
            }
            String str2 = previewActivity.mediaMimeType;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaMimeType");
                str2 = null;
            }
            uriC = wk.a.c(previewActivity, file, str2);
        }
        if (uriC != null) {
            String str3 = previewActivity.mediaMimeType;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaMimeType");
            } else {
                str = str3;
            }
            wk.a.b(previewActivity, uriC, str);
            uri = uriC;
        }
        previewActivity.exportedMediaUri = uri;
        view.post(new Runnable() { // from class: wk.g1
            @Override // java.lang.Runnable
            public final void run() {
                PreviewActivity.r1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r1(View view) {
        view.setEnabled(true);
    }

    private final void s1() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            this.playerWindowIndex = exoPlayer.getCurrentMediaItemIndex();
            this.playerPosition = exoPlayer.getCurrentPosition();
            exoPlayer.release();
            PlayerView playerView = this.videoPreview;
            if (playerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
                playerView = null;
            }
            playerView.setPlayer((z) null);
            this.player = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t1() {
        ImageView imageView = null;
        Uri uri = null;
        if (this.player == null) {
            String str = this.mediaMimeType;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaMimeType");
                str = null;
            }
            if (Intrinsics.areEqual(str, "video/mp4")) {
                ExoPlayer exoPlayerJ = new ExoPlayer.b(this).j();
                Intrinsics.checkNotNullExpressionValue(exoPlayerJ, "build(...)");
                PlayerView playerView = this.videoPreview;
                if (playerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoPreview");
                    playerView = null;
                }
                playerView.setPlayer(exoPlayerJ);
                w0.b bVar = new w0.b(new k.a(this));
                Uri uri2 = this.mediaUri;
                if (uri2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediaUri");
                } else {
                    uri = uri2;
                }
                w0 w0VarJ = bVar.j(r.b(uri));
                Intrinsics.checkNotNullExpressionValue(w0VarJ, "createMediaSource(...)");
                w0VarJ.e(new Handler(Looper.getMainLooper()), new b(w0VarJ, this));
                exoPlayerJ.i(new c());
                exoPlayerJ.setRepeatMode(2);
                exoPlayerJ.setPlayWhenReady(true);
                exoPlayerJ.seekTo(this.playerWindowIndex, this.playerPosition);
                exoPlayerJ.g(w0VarJ);
                exoPlayerJ.prepare();
                this.player = exoPlayerJ;
                return;
            }
        }
        String str2 = this.mediaMimeType;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaMimeType");
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "image/jpeg")) {
            ImageView imageView2 = this.imagePreview;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
            } else {
                imageView = imageView2;
            }
            imageView.post(new Runnable() { // from class: wk.c1
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewActivity.u1(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(PreviewActivity previewActivity) {
        com.bumptech.glide.k kVarW = com.bumptech.glide.b.w(previewActivity);
        Uri uri = previewActivity.mediaUri;
        ImageView imageView = null;
        if (uri == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaUri");
            uri = null;
        }
        com.bumptech.glide.j jVarB0 = kVarW.k(uri).B0(previewActivity.new d());
        if (previewActivity.getResources().getConfiguration().orientation == 2) {
            jVarB0.j();
        } else {
            jVarB0.c();
        }
        ImageView imageView2 = previewActivity.imagePreview;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePreview");
        } else {
            imageView = imageView2;
        }
        jVarB0.z0(imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        this.singleThreadExecutor.execute(new Runnable() { // from class: wk.b1
            @Override // java.lang.Runnable
            public final void run() {
                PreviewActivity.n1(this.a);
            }
        });
        getOnBackPressedDispatcher().l();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Uri data;
        TraceMachine.startTracing("PreviewActivity");
        try {
            TraceMachine.enterMethod(this.l, "PreviewActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "PreviewActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        String type = getIntent().getType();
        if (!Intrinsics.areEqual(getIntent().getAction(), "android.intent.action.VIEW") || type == null || (data = getIntent().getData()) == null) {
            finish();
        } else {
            this.mediaUri = data;
            String path = data.getPath();
            Intrinsics.checkNotNull(path);
            this.mediaFile = new File(path);
            this.mediaMimeType = type;
            if (savedInstanceState != null) {
                this.playerWindowIndex = savedInstanceState.getInt("player_window_index", 0);
                this.playerPosition = savedInstanceState.getLong("camera_facing_front", 0L);
                String string = savedInstanceState.getString("exported_media_uri");
                this.exportedMediaUri = string != null ? Uri.parse(string) : null;
            }
            postponeEnterTransition();
            setContentView(k1.activity_preview);
            PlayerView playerViewFindViewById = findViewById(j1.video_preview);
            Intrinsics.checkNotNullExpressionValue(playerViewFindViewById, "findViewById(...)");
            this.videoPreview = playerViewFindViewById;
            View viewFindViewById = findViewById(j1.image_preview);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.imagePreview = (ImageView) viewFindViewById;
            findViewById(j1.exit_button).setOnClickListener(new View.OnClickListener() { // from class: wk.d1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PreviewActivity.o1(this.a, view);
                }
            });
            findViewById(j1.export_button).setOnClickListener(new View.OnClickListener() { // from class: wk.e1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PreviewActivity.p1(this.a, view);
                }
            });
        }
        TraceMachine.exitMethod();
    }

    protected void onDestroy() {
        this.singleThreadExecutor.shutdown();
        super.onDestroy();
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Uri uri = this.exportedMediaUri;
        if (uri != null) {
            outState.putString("exported_media_uri", uri.toString());
        }
        outState.putInt("player_window_index", this.playerWindowIndex);
        outState.putLong("camera_facing_front", this.playerPosition);
        super/*androidx.activity.s*/.onSaveInstanceState(outState);
    }

    protected void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
        t1();
    }

    protected void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped();
        super.onStop();
        s1();
    }
}
