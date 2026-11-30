package com.disney.media.ar.plus;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.appcompat.app.d;
import androidx.core.app.ActivityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.e0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.media.ar.plus.MainActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.snap.camerakit.Session;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.g;
import com.snap.camerakit.lenses.LensesComponent;
import com.snap.camerakit.lenses.LensesKt;
import com.snap.camerakit.support.widget.SnapButtonView;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wk.i1;
import wk.j1;
import wk.k1;
import wk.l1;
import wk.r0;
import wk.t0;
import wl0.r;
import zl0.t;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0004J-\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010<\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0016\u0010>\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0018\u0010@\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00107R\u0016\u0010B\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00107¨\u0006C"}, d2 = {"Lcom/disney/media/ar/plus/MainActivity;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/e0;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "N2", "()Z", C4Constants.LogDomain.DEFAULT, "I2", "O2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onResume", "onDestroy", C4Constants.LogDomain.DEFAULT, "requestCode", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "permissions", C4Constants.LogDomain.DEFAULT, "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "a", "Ljava/util/concurrent/ExecutorService;", "singleThreadExecutor", "Landroid/view/ViewGroup;", "b", "Landroid/view/ViewGroup;", "mainLayout", "Lzl0/t;", "c", "Lzl0/t;", "imageProcessorSource", "Lcom/snap/camerakit/Session;", "d", "Lcom/snap/camerakit/Session;", "cameraKitSession", "e", "Ljava/lang/String;", "appliedLensId", "f", "Z", "cameraFacingFront", "g", "capturePhoto", "Ljava/io/Closeable;", "h", "Ljava/io/Closeable;", "miniPreviewOutput", "i", "availableLensesQuery", "j", "lensesProcessorEvents", "k", "lensesCarouselEvents", "l", "videoRecording", "m", "lensesPrefetch", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/disney/media/ar/plus/MainActivity\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,470:1\n12767#2,2:471\n216#3,2:473\n1#4:475\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/disney/media/ar/plus/MainActivity\n*L\n376#1:471,2\n203#1:473,2\n*E\n"})
public final class MainActivity extends d implements e0, TraceFieldInterface {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ViewGroup mainLayout;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private t imageProcessorSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Session cameraKitSession;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String appliedLensId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private Closeable videoRecording;
    public Trace n;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean cameraFacingFront = true;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean capturePhoto = true;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private Closeable miniPreviewOutput = new Closeable() { // from class: wk.j0
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            MainActivity.c2();
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private Closeable availableLensesQuery = new Closeable() { // from class: wk.k0
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            MainActivity.Y1();
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private Closeable lensesProcessorEvents = new Closeable() { // from class: wk.l0
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            MainActivity.b2();
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private Closeable lensesCarouselEvents = new Closeable() { // from class: wk.m0
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            MainActivity.Z1();
        }
    };

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private Closeable lensesPrefetch = new Closeable() { // from class: wk.n0
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            MainActivity.a2();
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/media/ar/plus/MainActivity$a", "Lcom/snap/camerakit/support/widget/SnapButtonView$b;", "Lcom/snap/camerakit/support/widget/SnapButtonView$a;", "captureType", C4Constants.LogDomain.DEFAULT, "onStart", "(Lcom/snap/camerakit/support/widget/SnapButtonView$a;)V", "onEnd", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements SnapButtonView.b {

        /* JADX INFO: renamed from: com.disney.media.ar.plus.MainActivity$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class C0021a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[SnapButtonView.a.values().length];
                try {
                    iArr[SnapButtonView.a.CONTINUOUS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SnapButtonView.a.SNAPSHOT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit c(MainActivity mainActivity, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            PreviewActivity.Companion companion = PreviewActivity.INSTANCE;
            ViewGroup viewGroup = mainActivity.mainLayout;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
                viewGroup = null;
            }
            companion.b(mainActivity, viewGroup, wk.a.a(mainActivity, bitmap), "image/jpeg");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit d(MainActivity mainActivity, File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            PreviewActivity.Companion companion = PreviewActivity.INSTANCE;
            ViewGroup viewGroup = mainActivity.mainLayout;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
                viewGroup = null;
            }
            companion.b(mainActivity, viewGroup, file, "video/mp4");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public void onEnd(SnapButtonView.a captureType) throws NoWhenBranchMatchedException, IOException {
            Intrinsics.checkNotNullParameter(captureType, "captureType");
            int i = C0021a.a[captureType.ordinal()];
            t tVar = null;
            if (i == 1) {
                Closeable closeable = MainActivity.this.videoRecording;
                if (closeable != null) {
                    closeable.close();
                }
                MainActivity.this.videoRecording = null;
                return;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            final MainActivity mainActivity = MainActivity.this;
            Function1 function1 = new Function1() { // from class: wk.q0
                public final Object invoke(Object obj) {
                    return MainActivity.a.c(mainActivity, (Bitmap) obj);
                }
            };
            if (MainActivity.this.capturePhoto) {
                t tVar2 = MainActivity.this.imageProcessorSource;
                if (tVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
                } else {
                    tVar = tVar2;
                }
                tVar.W(function1);
                return;
            }
            t tVar3 = MainActivity.this.imageProcessorSource;
            if (tVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            } else {
                tVar = tVar3;
            }
            tVar.Z(function1);
        }

        public void onStart(SnapButtonView.a captureType) {
            Intrinsics.checkNotNullParameter(captureType, "captureType");
            if (captureType == SnapButtonView.a.CONTINUOUS && MainActivity.this.videoRecording == null) {
                MainActivity mainActivity = MainActivity.this;
                t tVar = mainActivity.imageProcessorSource;
                if (tVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
                    tVar = null;
                }
                final MainActivity mainActivity2 = MainActivity.this;
                mainActivity.videoRecording = tVar.e0(new Function1() { // from class: wk.p0
                    public final Object invoke(Object obj) {
                        return MainActivity.a.d(mainActivity2, (File) obj);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/media/ar/plus/MainActivity$b", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", C4Constants.LogDomain.DEFAULT, "onDoubleTap", "(Landroid/view/MotionEvent;)Z", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ Function0<Unit> a;

        b(Function0<Unit> function0) {
            this.a = function0;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            this.a.invoke();
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/media/ar/plus/MainActivity$c", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", C4Constants.LogDomain.DEFAULT, "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            t tVar = MainActivity.this.imageProcessorSource;
            if (tVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
                tVar = null;
            }
            tVar.m0(detector.getScaleFactor());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A2(ImageButton imageButton, LensesComponent.Carousel.Event.Deactivated deactivated) {
        Intrinsics.checkNotNullParameter(deactivated, "it");
        imageButton.setVisibility(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(final LensesComponent lensesComponent, View view) {
        LensesComponent.Repository repository = lensesComponent.getRepository();
        String[] strArr = r0.c;
        repository.get(new LensesComponent.Repository.QueryCriteria.Available((String[]) Arrays.copyOf(strArr, strArr.length)), new Consumer() { // from class: wk.p
            public final void accept(Object obj) {
                MainActivity.C2(lensesComponent, (LensesComponent.Repository.Result) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(final LensesComponent lensesComponent, LensesComponent.Repository.Result result) {
        Intrinsics.checkNotNull(result);
        LensesKt.whenHasSome(result, new Function1() { // from class: wk.v
            public final Object invoke(Object obj) {
                return MainActivity.D2(lensesComponent, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D2(LensesComponent lensesComponent, List list) {
        Intrinsics.checkNotNullParameter(list, "lenses");
        LensesComponent.Carousel.DefaultImpls.activate$default(lensesComponent.getCarousel(), (LensesComponent.Lens) CollectionsKt.first(list), (Consumer) null, 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void E2(MainActivity mainActivity, String str, View view) {
        Object systemService = mainActivity.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData clipDataNewPlainText = ClipData.newPlainText("version_info", str);
        Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
        ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
        Toast.makeText((Context) mainActivity, (CharSequence) ("Copied to clipboard: " + str), 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(MainActivity mainActivity, TextureView textureView, boolean z) throws IOException {
        mainActivity.miniPreviewOutput.close();
        if (z) {
            textureView.setVisibility(0);
            Session session = mainActivity.cameraKitSession;
            if (session == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
                session = null;
            }
            Session.Processor processor = session.getProcessor();
            Intrinsics.checkNotNull(textureView);
            mainActivity.miniPreviewOutput = wl0.b.b(processor, textureView, (Set) null, 2, (Object) null);
        } else {
            textureView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(Function1 function1, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(MainActivity mainActivity, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        mainActivity.capturePhoto = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    private final void I2() {
        ViewGroup viewGroup = this.mainLayout;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup = null;
        }
        viewGroup.post(new Runnable() { // from class: wk.b
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.J2(this.a);
            }
        });
        ViewGroup viewGroup3 = this.mainLayout;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup3 = null;
        }
        viewGroup3.findViewById(j1.capture_button).setOnCaptureRequestListener(new a());
        final Function0 function0 = new Function0() { // from class: wk.m
            public final Object invoke() {
                return MainActivity.K2(this.a);
            }
        };
        final GestureDetector gestureDetector = new GestureDetector((Context) this, (GestureDetector.OnGestureListener) new b(function0));
        final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(this, new c());
        ViewGroup viewGroup4 = this.mainLayout;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup4 = null;
        }
        viewGroup4.findViewById(j1.preview_gesture_handler).setOnTouchListener(new View.OnTouchListener() { // from class: wk.x
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MainActivity.L2(gestureDetector, scaleGestureDetector, view, motionEvent);
            }
        });
        ViewGroup viewGroup5 = this.mainLayout;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
        } else {
            viewGroup2 = viewGroup5;
        }
        viewGroup2.findViewById(j1.button_flip_camera).setOnClickListener(new View.OnClickListener() { // from class: wk.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.M2(function0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(MainActivity mainActivity) {
        mainActivity.O2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(MainActivity mainActivity) {
        mainActivity.cameraFacingFront = !mainActivity.cameraFacingFront;
        mainActivity.O2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L2(GestureDetector gestureDetector, ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        gestureDetector.onTouchEvent(motionEvent);
        scaleGestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean N2() {
        for (String str : r0.a) {
            if (androidx.core.content.a.checkSelfPermission(getBaseContext(), str) != 0) {
                return false;
            }
        }
        return true;
    }

    private final void O2() {
        t tVar = this.imageProcessorSource;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            tVar = null;
        }
        tVar.R(this.cameraFacingFront);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d2(final MainActivity mainActivity, t0 t0Var, ViewStub viewStub, Session.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$Session");
        wl0.t tVar = mainActivity.imageProcessorSource;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            tVar = null;
        }
        builder.imageProcessorSource(tVar);
        builder.userProcessorSource(t0Var);
        Intrinsics.checkNotNull(viewStub);
        builder.attachTo(viewStub, true);
        builder.configureLenses(new Consumer() { // from class: wk.u
            public final void accept(Object obj) {
                MainActivity.e2(this.a, (LensesComponent.Builder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e2(MainActivity mainActivity, LensesComponent.Builder builder) {
        ViewGroup viewGroup = mainActivity.mainLayout;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup = null;
        }
        builder.dispatchTouchEventsTo(viewGroup.findViewById(j1.preview_gesture_handler));
        builder.configureCarousel(new Consumer() { // from class: wk.w
            public final void accept(Object obj) {
                MainActivity.f2((LensesComponent.Carousel.Configuration) obj);
            }
        });
        builder.configureHints(new Consumer() { // from class: wk.y
            public final void accept(Object obj) {
                MainActivity.h2((LensesComponent.Hints.Configuration) obj);
            }
        });
        builder.configureLoadingOverlay(new Consumer() { // from class: wk.z
            public final void accept(Object obj) {
                MainActivity.i2((LensesComponent.LoadingOverlay.Configuration) obj);
            }
        });
        builder.configureCache(new Consumer() { // from class: wk.a0
            public final void accept(Object obj) {
                MainActivity.j2((LensesComponent.Cache.Configuration) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(LensesComponent.Carousel.Configuration configuration) {
        configuration.setActivateOnStart(true);
        configuration.setActivateOnTap(true);
        configuration.setDeactivateOnClose(true);
        configuration.setObservedGroupIds(ArraysKt.toSet(r0.c));
        configuration.setHeightDimenRes(Integer.valueOf(i1.lenses_carousel_height));
        configuration.setMarginBottomDimenRes(Integer.valueOf(i1.lenses_carousel_margin_bottom));
        configuration.setCloseButtonMarginBottomDimenRes(Integer.valueOf(i1.lenses_carousel_close_button_margin_bottom));
        configuration.configureEachItem(new Consumer() { // from class: wk.h0
            public final void accept(Object obj) {
                MainActivity.g2((LensesComponent.Carousel.ItemOptions) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(LensesComponent.Carousel.ItemOptions itemOptions) {
        if (Intrinsics.areEqual(itemOptions.getLens().getGroupId(), "com.snap.camerakit.lenses.bundled") || itemOptions.getIndex() == 1) {
            itemOptions.moveToLeft();
        } else {
            itemOptions.moveToRight();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(LensesComponent.Hints.Configuration configuration) {
        configuration.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(LensesComponent.LoadingOverlay.Configuration configuration) {
        configuration.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(LensesComponent.Cache.Configuration configuration) {
        configuration.setLensContentMaxSize(134217728L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(final MainActivity mainActivity, View view) {
        Session session = mainActivity.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        LensesComponent.Repository repository = session.getLenses().getRepository();
        String[] strArr = r0.c;
        repository.observe(new LensesComponent.Repository.QueryCriteria.Available((String[]) Arrays.copyOf(strArr, strArr.length)), new Consumer() { // from class: wk.o
            public final void accept(Object obj) {
                MainActivity.l2(this.a, (LensesComponent.Repository.Result) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(final MainActivity mainActivity, LensesComponent.Repository.Result result) {
        Intrinsics.checkNotNull(result);
        LensesKt.whenHasSome(result, new Function1() { // from class: wk.f0
            public final Object invoke(Object obj) {
                return MainActivity.m2(this.a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m2(MainActivity mainActivity, final List list) throws IOException {
        Intrinsics.checkNotNullParameter(list, "lenses");
        mainActivity.lensesPrefetch.close();
        Session session = mainActivity.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        mainActivity.lensesPrefetch = session.getLenses().getPrefetcher().run(list, new Consumer() { // from class: wk.g0
            public final void accept(Object obj) {
                MainActivity.n2(list, (Boolean) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(List list, Boolean bool) {
        LogInstrumentation.d("MainActivity", "Finished prefetch of [" + list.size() + "] lenses with success: " + bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o2(MainActivity mainActivity, final LensesComponent.Lens lens) {
        Intrinsics.checkNotNullParameter(lens, "lens");
        LensesComponent.Lens.LaunchData launchDataInvoke = LensesKt.invoke(LensesComponent.Lens.LaunchData.Companion, new Function1() { // from class: wk.r
            public final Object invoke(Object obj) {
                return MainActivity.p2(lens, (LensesComponent.Lens.LaunchData.Builder) obj);
            }
        });
        Session session = mainActivity.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        session.getLenses().getProcessor().apply(lens, launchDataInvoke, new Consumer() { // from class: wk.s
            public final void accept(Object obj) {
                MainActivity.q2(lens, (Boolean) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p2(LensesComponent.Lens lens, LensesComponent.Lens.LaunchData.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$LaunchData");
        for (Map.Entry entry : lens.getVendorData().entrySet()) {
            builder.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(LensesComponent.Lens lens, Boolean bool) {
        LogInstrumentation.d("MainActivity", "Apply lens [" + lens + "] success: " + bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(Ref.BooleanRef booleanRef, final MainActivity mainActivity, final TextView textView, final Function1 function1, final LensesComponent.Processor.Event event) {
        LogInstrumentation.d("MainActivity", "Observed lenses processor event: " + event);
        if (booleanRef.element) {
            booleanRef.element = false;
            return;
        }
        ViewGroup viewGroup = mainActivity.mainLayout;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup = null;
        }
        viewGroup.post(new Runnable() { // from class: wk.t
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.s2(event, mainActivity, textView, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(LensesComponent.Processor.Event event, final MainActivity mainActivity, final TextView textView, final Function1 function1) {
        Intrinsics.checkNotNull(event);
        LensesKt.whenApplied(event, new Function1() { // from class: wk.b0
            public final Object invoke(Object obj) {
                return MainActivity.t2(this.a, textView, function1, (LensesComponent.Processor.Event.Applied) obj);
            }
        });
        LensesKt.whenIdle(event, new Function1() { // from class: wk.c0
            public final Object invoke(Object obj) {
                return MainActivity.u2(this.a, textView, (LensesComponent.Processor.Event.Idle) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t2(MainActivity mainActivity, TextView textView, Function1 function1, LensesComponent.Processor.Event.Applied applied) {
        Intrinsics.checkNotNullParameter(applied, "it");
        mainActivity.appliedLensId = applied.getLens().getId();
        textView.setText(applied.getLens().getName());
        if (!applied.getLens().getVendorData().isEmpty()) {
            function1.invoke(applied.getLens());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u2(MainActivity mainActivity, TextView textView, LensesComponent.Processor.Event.Idle idle) {
        Intrinsics.checkNotNullParameter(idle, "it");
        mainActivity.appliedLensId = null;
        textView.setText((CharSequence) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v2(final MainActivity mainActivity, final Function1 function1, LensesComponent.Repository.Result result) {
        LogInstrumentation.d("MainActivity", "Available lenses: " + result);
        Intrinsics.checkNotNull(result);
        LensesKt.whenHasSome(result, new Function1() { // from class: wk.n
            public final Object invoke(Object obj) {
                return MainActivity.w2(this.a, function1, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w2(MainActivity mainActivity, Function1 function1, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "lenses");
        String str = mainActivity.appliedLensId;
        if (str != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((LensesComponent.Lens) next).getId(), str));
            LensesComponent.Lens lens = (LensesComponent.Lens) next;
            if (lens != null) {
                function1.invoke(lens);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(MainActivity mainActivity, final ImageButton imageButton, final LensesComponent.Carousel.Event event) {
        LogInstrumentation.d("MainActivity", "Observed lenses carousel event: " + event);
        ViewGroup viewGroup = mainActivity.mainLayout;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup = null;
        }
        viewGroup.post(new Runnable() { // from class: wk.q
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.y2(event, imageButton);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(LensesComponent.Carousel.Event event, final ImageButton imageButton) {
        Intrinsics.checkNotNull(event);
        LensesKt.whenActivated(event, new Function1() { // from class: wk.d0
            public final Object invoke(Object obj) {
                return MainActivity.z2(imageButton, (LensesComponent.Carousel.Event.Activated) obj);
            }
        });
        LensesKt.whenDeactivated(event, new Function1() { // from class: wk.e0
            public final Object invoke(Object obj) {
                return MainActivity.A2(imageButton, (LensesComponent.Carousel.Event.Deactivated) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z2(ImageButton imageButton, LensesComponent.Carousel.Event.Activated activated) {
        Intrinsics.checkNotNullParameter(activated, "it");
        imageButton.setVisibility(8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("MainActivity");
        ViewGroup viewGroup = null;
        try {
            TraceMachine.enterMethod(this.n, "MainActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MainActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        if (!r.b(this)) {
            Toast.makeText((Context) this, l1.camera_kit_unsupported, 0).show();
            finish();
            TraceMachine.exitMethod();
            return;
        }
        Bundle bundle = getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
        if (bundle != null ? bundle.getBoolean(getString(l1.lock_portrait_orientation)) : false) {
            setRequestedOrientation(1);
        }
        if (savedInstanceState != null) {
            this.appliedLensId = savedInstanceState.getString("applied_lens_id");
            this.cameraFacingFront = savedInstanceState.getBoolean("camera_facing_front");
        }
        setContentView(k1.activity_main);
        DrawerLayout drawerLayoutFindViewById = findViewById(j1.root_layout);
        View viewFindViewById = drawerLayoutFindViewById.findViewById(j1.main_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mainLayout = (ViewGroup) viewFindViewById;
        final ViewStub viewStub = (ViewStub) findViewById(j1.camerakit_stub);
        ExecutorService executorService = this.singleThreadExecutor;
        Intrinsics.checkNotNullExpressionValue(executorService, "singleThreadExecutor");
        File cacheDir = getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        this.imageProcessorSource = new t(this, this, executorService, cacheDir, (Function0) null, 16, (DefaultConstructorMarker) null);
        final t0 t0Var = new t0("Jane Doe", new Date(136985835000L));
        this.cameraKitSession = g.a(Session.Companion, this, new Function1() { // from class: wk.o0
            public final Object invoke(Object obj) {
                return MainActivity.d2(this.a, t0Var, viewStub, (Session.Builder) obj);
            }
        });
        final Function1 function1 = new Function1() { // from class: wk.d
            public final Object invoke(Object obj) {
                return MainActivity.o2(this.a, (LensesComponent.Lens) obj);
            }
        };
        ViewGroup viewGroup2 = this.mainLayout;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            viewGroup2 = null;
        }
        final TextView textView = (TextView) viewGroup2.findViewById(j1.lens_attribution);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Session session = this.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        this.lensesProcessorEvents = session.getLenses().getProcessor().observe(new Consumer() { // from class: wk.e
            public final void accept(Object obj) {
                MainActivity.r2(booleanRef, this, textView, function1, (LensesComponent.Processor.Event) obj);
            }
        });
        Session session2 = this.cameraKitSession;
        if (session2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session2 = null;
        }
        LensesComponent.Repository repository = session2.getLenses().getRepository();
        String[] strArr = r0.c;
        this.availableLensesQuery = repository.observe(new LensesComponent.Repository.QueryCriteria.Available((String[]) Arrays.copyOf(strArr, strArr.length)), new Consumer() { // from class: wk.f
            public final void accept(Object obj) {
                MainActivity.v2(this.a, function1, (LensesComponent.Repository.Result) obj);
            }
        });
        final ImageButton imageButton = (ImageButton) findViewById(j1.button_lens);
        Session session3 = this.cameraKitSession;
        if (session3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session3 = null;
        }
        final LensesComponent lenses = session3.getLenses();
        this.lensesCarouselEvents = lenses.getCarousel().observe(new Consumer() { // from class: wk.g
            public final void accept(Object obj) {
                MainActivity.x2(this.a, imageButton, (LensesComponent.Carousel.Event) obj);
            }
        });
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: wk.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.B2(lenses, view);
            }
        });
        TextView textView2 = (TextView) drawerLayoutFindViewById.findViewById(j1.version_info);
        final String string = getString(l1.version_info, "1.0", 1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView2.setText(string);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: wk.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.E2(this.a, string, view);
            }
        });
        ViewGroup viewGroup3 = this.mainLayout;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
        } else {
            viewGroup = viewGroup3;
        }
        final TextureView textureView = (TextureView) viewGroup.findViewById(j1.mini_preview);
        final Function1 function2 = new Function1() { // from class: wk.j
            public final Object invoke(Object obj) {
                return MainActivity.F2(this.a, textureView, ((Boolean) obj).booleanValue());
            }
        };
        ToggleButton toggleButton = (ToggleButton) drawerLayoutFindViewById.findViewById(j1.mini_preview_toggle);
        function2.invoke(Boolean.valueOf(toggleButton.isChecked()));
        toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wk.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MainActivity.G2(function2, compoundButton, z);
            }
        });
        ToggleButton toggleButton2 = (ToggleButton) drawerLayoutFindViewById.findViewById(j1.capture_photo_toggle);
        this.capturePhoto = toggleButton2.isChecked();
        toggleButton2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: wk.l
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MainActivity.H2(this.a, compoundButton, z);
            }
        });
        ((Button) drawerLayoutFindViewById.findViewById(j1.lenses_prefetch_button)).setOnClickListener(new View.OnClickListener() { // from class: wk.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.k2(this.a, view);
            }
        });
        TraceMachine.exitMethod();
    }

    protected void onDestroy() throws IOException {
        this.miniPreviewOutput.close();
        this.availableLensesQuery.close();
        this.lensesProcessorEvents.close();
        this.lensesCarouselEvents.close();
        this.lensesPrefetch.close();
        Session session = this.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        session.close();
        this.singleThreadExecutor.shutdown();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode != 10 || N2()) {
            return;
        }
        Toast.makeText((Context) this, l1.required_permissions_not_granted, 0).show();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*androidx.fragment.app.r*/.onResume();
        if (N2()) {
            I2();
        } else {
            ActivityCompat.requestPermissions(this, (String[]) ArraysKt.plus(r0.a, r0.b), 10);
        }
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        String str = this.appliedLensId;
        if (str != null) {
            outState.putString("applied_lens_id", str);
        }
        outState.putBoolean("camera_facing_front", this.cameraFacingFront);
        super/*androidx.activity.s*/.onSaveInstanceState(outState);
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
