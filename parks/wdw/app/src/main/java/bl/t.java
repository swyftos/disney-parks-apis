package bl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.media.ar.plus.model.DisneyLens;
import com.disney.media.ar.plus.model.DisneyLensConfiguration;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.snap.camerakit.Session;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import com.snap.camerakit.lenses.LensesKt;
import com.snap.camerakit.support.widget.SnapButtonView;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wk.a1;
import wk.j1;
import wk.k1;
import wk.l1;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J+\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J3\u0010%\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00050\"H\u0016¢\u0006\u0004\b%\u0010&J-\u0010(\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050*H\u0016¢\u0006\u0004\b,\u0010-J\u001d\u00101\u001a\u00020\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00052\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010N\u001a\n K*\u0004\u0018\u00010J0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR!\u0010^\u001a\b\u0012\u0004\u0012\u00020Z0Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010QR\u0016\u0010b\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010QR\u0016\u0010d\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010QR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010l\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010o\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010r\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lbl/t;", "Landroidx/fragment/app/Fragment;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "V0", "b1", "W0", "Landroid/view/View;", "view", "d1", "(Landroid/view/View;)V", "m1", "Q0", "q1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "F0", "O0", "P0", "Lcom/snap/camerakit/support/widget/SnapButtonView$a;", "captureType", "Lal/a;", "captureAudio", "Lkotlin/Function1;", "Ljava/io/File;", "customAction", "o1", "(Lcom/snap/camerakit/support/widget/SnapButtonView$a;Lal/a;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Bitmap;", "r1", "(Lcom/snap/camerakit/support/widget/SnapButtonView$a;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "callback", "L0", "(Lkotlin/jvm/functions/Function0;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/media/ar/plus/model/DisneyLens;", "items", "t1", "(Ljava/util/List;)V", C4Constants.LogDomain.DEFAULT, "frontCameraEnabled", "c1", "(Z)V", "Lcom/snap/camerakit/lenses/LensesComponent$Lens;", "lens", "G0", "(Lcom/snap/camerakit/lenses/LensesComponent$Lens;)V", "a", "Landroid/view/ViewGroup;", "rootCameraView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "sdkErrorMessage", "Lzl0/t;", "c", "Lzl0/t;", "imageProcessorSource", "Lcom/snap/camerakit/Session;", "d", "Lcom/snap/camerakit/Session;", "cameraKitSession", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "e", "Ljava/util/concurrent/ExecutorService;", "singleThreadExecutor", "Ljava/io/Closeable;", "f", "Ljava/io/Closeable;", "videoRecording", "Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;", "g", "Lkotlin/Lazy;", "T0", "()Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;", "lensConfiguration", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "h", "U0", "()[Ljava/lang/String;", "lensGroup", "i", "lensesCarouselEvents", "j", "lensesProcessorEvents", "k", "availableLensesQuery", "Lxk/a;", "l", "Lxk/a;", "lensCarouselListener", "Lbl/w;", "m", "Lbl/w;", "lensViewModel", "n", "Landroid/view/View;", "mainView", "o", "Z", "viewInitialized", "q", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class t extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private ViewGroup rootCameraView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private TextView sdkErrorMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private zl0.t imageProcessorSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Session cameraKitSession;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private Closeable videoRecording;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private xk.a lensCarouselListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private w lensViewModel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private View mainView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean viewInitialized;
    public Trace p;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Lazy lensConfiguration = LazyKt.lazy(new Function0() { // from class: bl.p
        public final Object invoke() {
            return t.X0(this.a);
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Lazy lensGroup = LazyKt.lazy(new Function0() { // from class: bl.q
        public final Object invoke() {
            return t.Y0(this.a);
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private Closeable lensesCarouselEvents = new Closeable() { // from class: bl.r
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            t.Z0();
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private Closeable lensesProcessorEvents = new Closeable() { // from class: bl.s
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            t.a1();
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private Closeable availableLensesQuery = new Closeable() { // from class: bl.b
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            t.K0();
        }
    };

    /* JADX INFO: renamed from: bl.t$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lbl/t$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;", "disneyLensConfiguration", "Lxk/a;", "carouselListener", "Lbl/t;", "a", "(Lcom/disney/media/ar/plus/model/DisneyLensConfiguration;Lxk/a;)Lbl/t;", C4Constants.LogDomain.DEFAULT, "CONTENT_TYPE_JSON", "Ljava/lang/String;", "CONTENT_TYPE_JPEG", "LENS_CONFIGURATION", C4Constants.LogDomain.DEFAULT, "LAL_REQUEST_CODE_PERMISSIONS", "I", "TAG", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final t a(@NotNull DisneyLensConfiguration disneyLensConfiguration, @Nullable xk.a carouselListener) {
            Intrinsics.checkNotNullParameter(disneyLensConfiguration, "disneyLensConfiguration");
            t tVar = new t();
            tVar.lensCarouselListener = carouselListener;
            Bundle bundle = new Bundle();
            bundle.putParcelable("LENS_CONFIGURATION", disneyLensConfiguration);
            tVar.setArguments(bundle);
            return tVar;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class b {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"bl/t$c", "Lwl0/t;", "Lcom/snap/camerakit/c;", "processor", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/c;)Ljava/io/Closeable;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class c implements wl0.t<com.snap.camerakit.c> {

        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"bl/t$c$a", "Lcom/snap/camerakit/c$a;", "Lcom/snap/camerakit/c$a$a;", "prompt", "Lcom/snap/camerakit/c$a$b;", "requestUpdate", "Lcom/snap/camerakit/common/Consumer;", "Lcom/snap/camerakit/c$a$c;", "onResult", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/c$a$a;Lcom/snap/camerakit/c$a$b;Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class a implements com.snap.camerakit.c.a {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void c() {
            }

            public Closeable a(com.snap.camerakit.c.a.a prompt, com.snap.camerakit.c.a.b requestUpdate, Consumer<com.snap.camerakit.c.a.c> onResult) {
                Intrinsics.checkNotNullParameter(prompt, "prompt");
                Intrinsics.checkNotNullParameter(requestUpdate, "requestUpdate");
                Intrinsics.checkNotNullParameter(onResult, "onResult");
                onResult.accept(com.snap.camerakit.c.a.c.a.a);
                return new Closeable() { // from class: bl.u
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        t.c.a.c();
                    }
                };
            }
        }

        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Closeable c(com.snap.camerakit.c processor) {
            Intrinsics.checkNotNullParameter(processor, "processor");
            return processor.connectInput(new a());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"bl/t$d", "Lwl0/t;", "Lcom/snap/camerakit/f;", "processor", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/f;)Ljava/io/Closeable;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class d implements wl0.t<com.snap.camerakit.f> {

        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"bl/t$d$a", "Lcom/snap/camerakit/f$a;", "Lcom/snap/camerakit/common/Consumer;", "Landroid/graphics/Rect;", "onSafeRenderAreaAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class a implements com.snap.camerakit.f.a {
            final /* synthetic */ t a;

            a(t tVar) {
                this.a = tVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void c() {
            }

            public Closeable a(Consumer<Rect> onSafeRenderAreaAvailable) {
                Rect rectCarousel;
                Intrinsics.checkNotNullParameter(onSafeRenderAreaAvailable, "onSafeRenderAreaAvailable");
                xk.a aVar = this.a.lensCarouselListener;
                if (aVar != null && (rectCarousel = aVar.getRectCarousel()) != null) {
                    onSafeRenderAreaAvailable.accept(rectCarousel);
                }
                return new Closeable() { // from class: bl.v
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        t.d.a.c();
                    }
                };
            }
        }

        d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Closeable c(com.snap.camerakit.f processor) {
            Intrinsics.checkNotNullParameter(processor, "processor");
            return processor.connectInput(new a(t.this));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"bl/t$e", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", C4Constants.LogDomain.DEFAULT, "onDoubleTap", "(Landroid/view/MotionEvent;)Z", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class e extends GestureDetector.SimpleOnGestureListener {
        e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            t.this.O0();
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"bl/t$f", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "Landroid/view/ScaleGestureDetector;", "detector", C4Constants.LogDomain.DEFAULT, "onScale", "(Landroid/view/ScaleGestureDetector;)Z", "ar-plus-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class f extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        f() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            zl0.t tVar = t.this.imageProcessorSource;
            if (tVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
                tVar = null;
            }
            tVar.m0(detector.getScaleFactor());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(Function0 function0, Boolean bool) {
        function0.invoke();
    }

    private final void Q0() {
        Session session = this.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        LensesComponent.Repository repository = session.getLenses().getRepository();
        String[] strArrU0 = U0();
        repository.get(new LensesComponent.Repository.QueryCriteria.Available((String[]) Arrays.copyOf(strArrU0, strArrU0.length)), new Consumer() { // from class: bl.e
            public final void accept(Object obj) {
                t.R0(this.a, (LensesComponent.Repository.Result) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(final t tVar, LensesComponent.Repository.Result result) {
        Intrinsics.checkNotNull(result);
        LensesKt.whenHasSome(result, new Function1() { // from class: bl.j
            public final Object invoke(Object obj) {
                return t.S0(this.a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(t tVar, List list) {
        Intrinsics.checkNotNullParameter(list, "lenses");
        List<zk.a> listB = a.b(list, tVar.T0().d());
        xk.a aVar = tVar.lensCarouselListener;
        if (aVar != null) {
            aVar.getLenses(listB);
        }
        return Unit.INSTANCE;
    }

    private final DisneyLensConfiguration T0() {
        return (DisneyLensConfiguration) this.lensConfiguration.getValue();
    }

    private final String[] U0() {
        return (String[]) this.lensGroup.getValue();
    }

    private final void V0() {
        this.viewInitialized = true;
        View view = this.mainView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainView");
            view = null;
        }
        d1(view);
        m1();
        W0();
        b1();
    }

    private final void W0() {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null || wl0.r.b(activity)) {
            return;
        }
        Toast.makeText((Context) activity, l1.camera_kit_unsupported, 0).show();
        activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisneyLensConfiguration X0(t tVar) {
        DisneyLensConfiguration disneyLensConfiguration;
        Bundle arguments = tVar.getArguments();
        return (arguments == null || (disneyLensConfiguration = (DisneyLensConfiguration) arguments.getParcelable("LENS_CONFIGURATION")) == null) ? new DisneyLensConfiguration(false, false, null, 0, false, 0, false, null, null, 511, null) : disneyLensConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] Y0(t tVar) {
        DisneyLensConfiguration disneyLensConfigurationT0 = tVar.T0();
        return new String[]{disneyLensConfigurationT0.getLensesGroupId().getParkAppGroupId(disneyLensConfigurationT0.getPhotoPassARParkApp())};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1() {
    }

    private final void b1() {
        xk.a aVar = this.lensCarouselListener;
        if (aVar != null) {
            aVar.initializeListeners();
        }
    }

    private final void d1(final View view) {
        View viewFindViewById = view.findViewById(j1.root_camera_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootCameraView = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = view.findViewById(j1.sdk_error_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.sdkErrorMessage = (TextView) viewFindViewById2;
        w wVar = this.lensViewModel;
        ViewGroup viewGroup = null;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensViewModel");
            wVar = null;
        }
        wVar.r().observe(this, new s0() { // from class: bl.a
            public final void onChanged(Object obj) {
                t.e1(this.a, (String) obj);
            }
        });
        final ViewStub viewStub = (ViewStub) view.findViewById(j1.camera_view_stub);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ExecutorService executorService = this.singleThreadExecutor;
        Intrinsics.checkNotNullExpressionValue(executorService, "singleThreadExecutor");
        File cacheDir = view.getContext().getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        this.imageProcessorSource = new zl0.t(context, this, executorService, cacheDir, (Function0) null, 16, (DefaultConstructorMarker) null);
        Session.a aVar = Session.Companion;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.cameraKitSession = com.snap.camerakit.g.a(aVar, context2, new Function1() { // from class: bl.k
            public final Object invoke(Object obj) {
                return t.f1(this.a, viewStub, view, (Session.Builder) obj);
            }
        });
        ViewGroup viewGroup2 = this.rootCameraView;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootCameraView");
        } else {
            viewGroup = viewGroup2;
        }
        viewGroup.post(new Runnable() { // from class: bl.l
            @Override // java.lang.Runnable
            public final void run() {
                t.l1(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e1(t tVar, String str) {
        LogInstrumentation.e("DisneyLensCameraFragment", str);
        TextView textView = tVar.sdkErrorMessage;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkErrorMessage");
            textView = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.g(textView, false, 0L, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f1(final t tVar, ViewStub viewStub, View view, Session.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$Session");
        wl0.t tVar2 = tVar.imageProcessorSource;
        if (tVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            tVar2 = null;
        }
        builder.imageProcessorSource(tVar2);
        Intrinsics.checkNotNull(viewStub);
        builder.attachTo(viewStub, true);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        builder.locationProcessorSource(new a1(context, null, null, 6, null));
        builder.configureLenses(new Consumer() { // from class: bl.c
            public final void accept(Object obj) {
                t.g1(this.a, (LensesComponent.Builder) obj);
            }
        });
        builder.legalProcessorSource(new c());
        builder.safeRenderAreaProcessorSource(tVar.new d());
        builder.handleErrorsWith(new Consumer() { // from class: bl.d
            public final void accept(Object obj) {
                t.j1(this.a, (Throwable) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(t tVar, LensesComponent.Builder builder) {
        ViewGroup viewGroup = tVar.rootCameraView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootCameraView");
            viewGroup = null;
        }
        builder.dispatchTouchEventsTo(viewGroup.findViewById(j1.camera_gesture_handler));
        builder.configureCache(new Consumer() { // from class: bl.h
            public final void accept(Object obj) {
                t.i1((LensesComponent.Cache.Configuration) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(LensesComponent.Cache.Configuration configuration) {
        configuration.setLensContentMaxSize(268435456L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j1(t tVar, Throwable th) {
        String message;
        LogInstrumentation.e("DisneyLensCameraFragment", "<< Error on CameraKit: " + th);
        w wVar = tVar.lensViewModel;
        if (wVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lensViewModel");
            wVar = null;
        }
        if (th == null || (message = th.getMessage()) == null) {
            message = "Error on CameraKit";
        }
        wVar.s(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(t tVar) {
        if (tVar.T0().getEnableCarousel()) {
            tVar.Q0();
        }
        tVar.q1();
    }

    private final void m1() {
        Context context = getContext();
        if (context != null) {
            final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new f());
            final GestureDetector gestureDetector = new GestureDetector(context, new e());
            ViewGroup viewGroup = this.rootCameraView;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootCameraView");
                viewGroup = null;
            }
            viewGroup.findViewById(j1.camera_gesture_handler).setOnTouchListener(new View.OnTouchListener() { // from class: bl.n
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return t.n1(this.a, gestureDetector, scaleGestureDetector, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n1(t tVar, GestureDetector gestureDetector, ScaleGestureDetector scaleGestureDetector, View view, MotionEvent motionEvent) {
        if (tVar.T0().getEnableCameraFlipGesture()) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        scaleGestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p1(Function1 function1, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        function1.invoke(file);
        return Unit.INSTANCE;
    }

    private final void q1() {
        zl0.t tVar = this.imageProcessorSource;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            tVar = null;
        }
        tVar.R(T0().getCameraFacingFront());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s1(Function1 function1, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (function1 != null) {
            function1.invoke(bitmap);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(final List list, final t tVar, LensesComponent.Repository.Result result) {
        Intrinsics.checkNotNull(result);
        LensesKt.whenHasSome(result, new Function1() { // from class: bl.i
            public final Object invoke(Object obj) {
                return t.v1(list, tVar, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v1(List list, t tVar, List list2) {
        Intrinsics.checkNotNullParameter(list2, "lenses");
        List<zk.a> listB = a.b(list2, list);
        xk.a aVar = tVar.lensCarouselListener;
        if (aVar != null) {
            aVar.updateLenses(listB);
        }
        return Unit.INSTANCE;
    }

    public final void F0() {
        if (this.viewInitialized) {
            return;
        }
        V0();
    }

    public void G0(@NotNull LensesComponent.Lens lens) {
        Intrinsics.checkNotNullParameter(lens, "lens");
        Session session = this.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        LensesComponent.Processor.DefaultImpls.apply$default(session.getLenses().getProcessor(), lens, (Consumer) null, 2, (Object) null);
    }

    public void L0(@NotNull final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Session session = this.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        session.getLenses().getProcessor().clear(new Consumer() { // from class: bl.g
            public final void accept(Object obj) {
                t.M0(callback, (Boolean) obj);
            }
        });
    }

    public void O0() {
        T0().a();
        q1();
    }

    public void P0() {
        T0().b();
        zl0.t tVar = null;
        if (T0().getFlashMode() == 1) {
            zl0.t tVar2 = this.imageProcessorSource;
            if (tVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            } else {
                tVar = tVar2;
            }
            tVar.l0(new yl0.a.b(300L, TimeUnit.MILLISECONDS));
        } else {
            zl0.t tVar3 = this.imageProcessorSource;
            if (tVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
            } else {
                tVar = tVar3;
            }
            tVar.l0(yl0.a.a.a);
        }
        q1();
    }

    public void c1(boolean frontCameraEnabled) {
        if (frontCameraEnabled == (!T0().getCameraFacingFront())) {
            O0();
        } else {
            if (frontCameraEnabled) {
                return;
            }
            O0();
        }
    }

    public void o1(@NotNull SnapButtonView.a captureType, @NotNull al.a captureAudio, @NotNull final Function1<? super File, Unit> customAction) {
        Intrinsics.checkNotNullParameter(captureType, "captureType");
        Intrinsics.checkNotNullParameter(captureAudio, "captureAudio");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        if (captureType == SnapButtonView.a.CONTINUOUS && this.videoRecording == null) {
            zl0.t tVar = this.imageProcessorSource;
            if (tVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
                tVar = null;
            }
            this.videoRecording = tVar.e0(new Function1() { // from class: bl.m
                public final Object invoke(Object obj) {
                    return t.p1(customAction, (File) obj);
                }
            });
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this.p, "DisneyLensCameraFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DisneyLensCameraFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(k1.fragment_default_camera, container, false);
        this.lensViewModel = (w) new u1(this, new w.a()).a(w.class);
        Intrinsics.checkNotNull(viewInflate);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroy() throws IOException {
        Session session = this.cameraKitSession;
        if (session != null) {
            if (session == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
                session = null;
            }
            session.close();
        }
        this.singleThreadExecutor.shutdown();
        this.lensesCarouselEvents.close();
        this.lensesProcessorEvents.close();
        this.availableLensesQuery.close();
        super.onDestroy();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mainView = view;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void r1(@NotNull SnapButtonView.a captureType, @Nullable final Function1<? super Bitmap, Unit> customAction) throws NoWhenBranchMatchedException, IOException {
        Intrinsics.checkNotNullParameter(captureType, "captureType");
        int i = b.a[captureType.ordinal()];
        zl0.t tVar = null;
        if (i == 1) {
            Closeable closeable = this.videoRecording;
            if (closeable != null) {
                closeable.close();
            }
            this.videoRecording = null;
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Function1 function1 = new Function1() { // from class: bl.o
            public final Object invoke(Object obj) {
                return t.s1(customAction, (Bitmap) obj);
            }
        };
        zl0.t tVar2 = this.imageProcessorSource;
        if (tVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageProcessorSource");
        } else {
            tVar = tVar2;
        }
        tVar.Z(function1);
    }

    public void t1(@NotNull final List<DisneyLens> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Session session = this.cameraKitSession;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraKitSession");
            session = null;
        }
        LensesComponent.Repository repository = session.getLenses().getRepository();
        String[] strArrU0 = U0();
        repository.get(new LensesComponent.Repository.QueryCriteria.Available((String[]) Arrays.copyOf(strArrU0, strArrU0.length)), new Consumer() { // from class: bl.f
            public final void accept(Object obj) {
                t.u1(items, this, (LensesComponent.Repository.Result) obj);
            }
        });
    }
}
