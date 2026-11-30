package n1;

import ac.a;
import android.os.Trace;
import androidx.compose.ui.graphics.j0;
import apptentive.com.android.feedback.Apptentive;
import h2.k;
import hb.n;
import hb.s;
import j2.f;
import java.util.concurrent.CancellationException;
import jb.g;
import jb.m;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;
import yb.ErrorResult;
import yb.ImageRequest;
import yb.SuccessResult;
import zb.j;
import zm0.c0;
import zm0.d0;
import zm0.i;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \b2\u00020\u00012\u00020\u0002:\u0004$\u0081\u0001 B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0007*\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\tR/\u00101\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010/R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R(\u0010>\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u0001088\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010F\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00188\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bC\u0010TR0\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010TR\"\u0010a\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010h\u001a\u00020b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bc\u0010L\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR.\u0010u\u001a\u0004\u0018\u00010\u00032\b\u00109\u001a\u0004\u0018\u00010\u00038\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010\u0006R\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00030v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010wR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030y8\u0006¢\u0006\f\n\u0004\bl\u0010z\u001a\u0004\b{\u0010|R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00100v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010wR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100y8\u0006¢\u0006\f\n\u0004\b~\u0010z\u001a\u0004\b~\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u007f¨\u0006\u0082\u0001"}, d2 = {"Lib/e;", "Ll2/d;", "Ln1/q3;", "Lib/e$b;", "input", "<init>", "(Lib/e$b;)V", "", "y", "()V", "Lyb/f;", "request", "", "isPreview", "M", "(Lyb/f;Z)Lyb/f;", "Lib/e$c;", "state", "N", "(Lib/e$c;)V", "Lyb/k;", "L", "(Lyb/k;)Lib/e$c;", "Lzm0/i;", "Lh2/k;", "z", "()Lzm0/i;", "Lj2/f;", "m", "(Lj2/f;)V", "", "alpha", "a", "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/j0;)Z", "d", "f", "e", "A", "<set-?>", "g", "Ln1/b2;", "u", "()Ll2/d;", "F", "(Ll2/d;)V", "painter", "h", "i", "Landroidx/compose/ui/graphics/j0;", "j", "Z", "isRemembered", "Lkotlinx/coroutines/f2;", "value", "k", "Lkotlinx/coroutines/f2;", "H", "(Lkotlinx/coroutines/f2;)V", "rememberJob", "Lzm0/c0;", "l", "Lzm0/c0;", "drawSizeFlow", "J", "C", "(J)V", "drawSize", "Lkotlinx/coroutines/p0;", "n", "Lkotlinx/coroutines/p0;", "w", "()Lkotlinx/coroutines/p0;", "I", "(Lkotlinx/coroutines/p0;)V", "scope", "Lkotlin/Function1;", "o", "Lkotlin/jvm/functions/Function1;", "getTransform$coil_compose_core_release", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "transform", "p", "getOnState$coil_compose_core_release", "E", "onState", "Lx2/h;", "q", "Lx2/h;", "getContentScale$coil_compose_core_release", "()Lx2/h;", "B", "(Lx2/h;)V", "contentScale", "Landroidx/compose/ui/graphics/t0;", "r", "t", "()I", "D", "(I)V", "filterQuality", "Lib/h;", "s", "Lib/h;", "v", "()Lib/h;", "G", "(Lib/h;)V", "previewHandler", "Lib/e$b;", "get_input$coil_compose_core_release", "()Lib/e$b;", "K", "_input", "Lzm0/d0;", "Lzm0/d0;", "inputFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getInput", "()Lkotlinx/coroutines/flow/StateFlow;", "stateFlow", "x", "()J", "intrinsicSize", "c", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 5 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,419:1\n85#2:420\n113#2,2:421\n1#3:423\n26#4,5:424\n410#5,9:429\n148#6:438\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n*L\n158#1:420\n158#1:421,2\n220#1:424,5\n278#1:429,9\n340#1:438\n*E\n"})
public final class e extends l2.d implements q3 {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Function1<c, c> z = new Function1() { // from class: ib.d
        public final Object invoke(Object obj) {
            return e.o((e.c) obj);
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private j0 colorFilter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isRemembered;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private f2 rememberJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private c0<k> drawSizeFlow;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public p0 scope;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    private Function1<? super c, Unit> onState;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    private h previewHandler;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    private Input _input;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final d0<Input> inputFlow;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Input> input;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    private final d0<c> stateFlow;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<c> state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final b2 painter = j4.i((Object) null, (i4) null, 2, (Object) null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long drawSize = k.b.a();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private Function1<? super c, ? extends c> transform = z;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private h contentScale = h.a.e();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int filterQuality = f.c0.b();

    /* JADX INFO: renamed from: ib.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lib/e$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lib/e$c;", "DefaultTransform", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Function1<c, c> a() {
            return e.z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ib.e$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lib/e$b;", "", "Lhb/s;", "imageLoader", "Lyb/f;", "request", "Lib/c;", "modelEqualityDelegate", "<init>", "(Lhb/s;Lyb/f;Lib/c;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lhb/s;", "()Lhb/s;", "b", "Lyb/f;", "()Lyb/f;", "c", "Lib/c;", "getModelEqualityDelegate", "()Lib/c;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class Input {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final s imageLoader;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final ImageRequest request;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final n1.c modelEqualityDelegate;

        public Input(@NotNull s sVar, @NotNull ImageRequest imageRequest, @NotNull n1.c cVar) {
            this.imageLoader = sVar;
            this.request = imageRequest;
            this.modelEqualityDelegate = cVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final s getImageLoader() {
            return this.imageLoader;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final ImageRequest getRequest() {
            return this.request;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.imageLoader, input.imageLoader) && Intrinsics.areEqual(this.modelEqualityDelegate, input.modelEqualityDelegate) && this.modelEqualityDelegate.equals(this.request, input.request);
        }

        public int hashCode() {
            return (((this.imageLoader.hashCode() * 31) + this.modelEqualityDelegate.hashCode()) * 31) + this.modelEqualityDelegate.hashCode(this.request);
        }

        @NotNull
        public String toString() {
            return "Input(imageLoader=" + this.imageLoader + ", request=" + this.request + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0006\u0003\u0007\bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lib/e$c;", "", "Ll2/d;", "c", "()Ll2/d;", "painter", "a", "d", "b", "Lib/e$c$a;", "Lib/e$c$b;", "Lib/e$c$c;", "Lib/e$c$d;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public interface c {

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lib/e$c$a;", "Lib/e$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll2/d;", "c", "()Ll2/d;", "painter", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public static final /* data */ class a implements c {

            @NotNull
            public static final a a = new a();

            private a() {
            }

            @Override // ib.e.c
            @Nullable
            /* JADX INFO: renamed from: c */
            public l2.d getPainter() {
                return null;
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1625786264;
            }

            @NotNull
            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: ib.e$c$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lib/e$c$b;", "Lib/e$c;", "Ll2/d;", "painter", "Lyb/e;", "result", "<init>", "(Ll2/d;Lyb/e;)V", "a", "(Ll2/d;Lyb/e;)Lib/e$c$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll2/d;", "c", "()Ll2/d;", "b", "Lyb/e;", "d", "()Lyb/e;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public static final /* data */ class Error implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            private final l2.d painter;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final ErrorResult result;

            public Error(@Nullable l2.d dVar, @NotNull ErrorResult eVar) {
                this.painter = dVar;
                this.result = eVar;
            }

            public static /* synthetic */ Error b(Error error, l2.d dVar, ErrorResult eVar, int i, Object obj) {
                if ((i & 1) != 0) {
                    dVar = error.painter;
                }
                if ((i & 2) != 0) {
                    eVar = error.result;
                }
                return error.a(dVar, eVar);
            }

            @NotNull
            public final Error a(@Nullable l2.d painter, @NotNull ErrorResult result) {
                return new Error(painter, result);
            }

            @Override // ib.e.c
            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public l2.d getPainter() {
                return this.painter;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final ErrorResult getResult() {
                return this.result;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.painter, error.painter) && Intrinsics.areEqual(this.result, error.result);
            }

            public int hashCode() {
                l2.d dVar = this.painter;
                return ((dVar == null ? 0 : dVar.hashCode()) * 31) + this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        /* JADX INFO: renamed from: ib.e$c$c, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lib/e$c$c;", "Lib/e$c;", "Ll2/d;", "painter", "<init>", "(Ll2/d;)V", "a", "(Ll2/d;)Lib/e$c$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll2/d;", "c", "()Ll2/d;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public static final /* data */ class Loading implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            private final l2.d painter;

            public Loading(@Nullable l2.d dVar) {
                this.painter = dVar;
            }

            @NotNull
            public final Loading a(@Nullable l2.d painter) {
                return new Loading(painter);
            }

            @Override // ib.e.c
            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public l2.d getPainter() {
                return this.painter;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.painter, ((Loading) other).painter);
            }

            public int hashCode() {
                l2.d dVar = this.painter;
                if (dVar == null) {
                    return 0;
                }
                return dVar.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(painter=" + this.painter + ")";
            }
        }

        /* JADX INFO: renamed from: ib.e$c$d, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lib/e$c$d;", "Lib/e$c;", "Ll2/d;", "painter", "Lyb/t;", "result", "<init>", "(Ll2/d;Lyb/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ll2/d;", "c", "()Ll2/d;", "b", "Lyb/t;", "()Lyb/t;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        public static final /* data */ class Success implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            private final l2.d painter;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            private final SuccessResult result;

            public Success(@NotNull l2.d dVar, @NotNull SuccessResult tVar) {
                this.painter = dVar;
                this.result = tVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final SuccessResult getResult() {
                return this.result;
            }

            @Override // ib.e.c
            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public l2.d getPainter() {
                return this.painter;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.painter, success.painter) && Intrinsics.areEqual(this.result, success.result);
            }

            public int hashCode() {
                return (this.painter.hashCode() * 31) + this.result.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        l2.d getPainter();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.compose.AsyncImagePainter$launchJob$1", f = "AsyncImagePainter.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1}, l = {234, 238}, m = "invokeSuspend", n = {"previewHandler", "request", "previewHandler", "request"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object o;
        Object p;
        Object q;
        int r;
        final /* synthetic */ Input t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Input input, Continuation<? super d> continuation) {
            super(2, continuation);
            this.t = input;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.t, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
        
            if (r6 == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            e eVar;
            c cVarL;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.r;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h previewHandler = e.this.getPreviewHandler();
                if (previewHandler != null) {
                    ImageRequest imageRequestM = e.this.M(this.t.getRequest(), true);
                    s imageLoader = this.t.getImageLoader();
                    this.o = SpillingKt.nullOutSpilledVariable(previewHandler);
                    this.p = SpillingKt.nullOutSpilledVariable(imageRequestM);
                    this.r = 1;
                    obj = previewHandler.a(imageLoader, imageRequestM, this);
                } else {
                    ImageRequest imageRequestM2 = e.this.M(this.t.getRequest(), false);
                    e eVar2 = e.this;
                    s imageLoader2 = this.t.getImageLoader();
                    this.o = SpillingKt.nullOutSpilledVariable(previewHandler);
                    this.p = SpillingKt.nullOutSpilledVariable(imageRequestM2);
                    this.q = eVar2;
                    this.r = 2;
                    obj = imageLoader2.d(imageRequestM2, this);
                    if (obj != coroutine_suspended) {
                        eVar = eVar2;
                        cVarL = eVar.L((yb.k) obj);
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                cVarL = (c) obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eVar = (e) this.q;
                ResultKt.throwOnFailure(obj);
                cVarL = eVar.L((yb.k) obj);
            }
            e.this.N(cVarL);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ib.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"ib/e$e", "Lac/a;", "Lhb/n;", "placeholder", "", "onStart", "(Lhb/n;)V", "error", "onError", "result", "onSuccess", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$4\n+ 2 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n+ 3 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$2\n+ 4 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$3\n*L\n1#1,749:1\n280#2,3:750\n412#3:753\n413#4:754\n*E\n"})
    public static final class C0046e implements a {
        final /* synthetic */ ImageRequest a;
        final /* synthetic */ e b;

        public C0046e(ImageRequest imageRequest, e eVar) {
            this.a = imageRequest;
            this.b = eVar;
        }

        @Override // ac.a
        public void onError(n error) {
        }

        @Override // ac.a
        public void onStart(n placeholder) {
            this.b.N(new c.Loading(placeholder != null ? n.a(placeholder, this.a.getContext(), this.b.getFilterQuality()) : null));
        }

        @Override // ac.a
        public void onSuccess(n result) {
        }
    }

    public e(@NotNull Input input) {
        this._input = input;
        d0<Input> d0VarA = s0.a(input);
        this.inputFlow = d0VarA;
        this.input = zm0.k.c(d0VarA);
        d0<c> d0VarA2 = s0.a(c.a.a);
        this.stateFlow = d0VarA2;
        this.state = zm0.k.c(d0VarA2);
    }

    private final void C(long j) {
        if (k.h(this.drawSize, j)) {
            return;
        }
        this.drawSize = j;
        c0<k> c0Var = this.drawSizeFlow;
        if (c0Var != null) {
            c0Var.h(k.c(j));
        }
    }

    private final void F(l2.d dVar) {
        this.painter.setValue(dVar);
    }

    private final void H(f2 f2Var) {
        f2 f2Var2 = this.rememberJob;
        if (f2Var2 != null) {
            f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
        }
        this.rememberJob = f2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final c L(yb.k kVar) throws NoWhenBranchMatchedException {
        if (kVar instanceof SuccessResult) {
            SuccessResult tVar = (SuccessResult) kVar;
            return new c.Success(n.a(tVar.getImage(), tVar.getRequest().getContext(), this.filterQuality), tVar);
        }
        if (!(kVar instanceof ErrorResult)) {
            throw new NoWhenBranchMatchedException();
        }
        ErrorResult eVar = (ErrorResult) kVar;
        n image = eVar.getImage();
        return new c.Error(image != null ? n.a(image, eVar.getRequest().getContext(), this.filterQuality) : null, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageRequest M(ImageRequest request, boolean isPreview) {
        j sizeResolver = request.getSizeResolver();
        if (sizeResolver instanceof l) {
            ((l) sizeResolver).f(z());
        }
        ImageRequest.a aVarO = ImageRequest.A(request, null, 1, null).o(new C0046e(request, this));
        if (request.getDefined().getSizeResolver() == null) {
            aVarO.n(j.c);
        }
        if (request.getDefined().getScale() == null) {
            aVarO.l(m.p(this.contentScale));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarO.k(zb.c.INEXACT);
        }
        if (isPreview) {
            aVarO.b(EmptyCoroutineContext.INSTANCE);
        }
        return aVarO.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(c state) {
        c cVar = (c) this.stateFlow.getValue();
        c cVar2 = (c) this.transform.invoke(state);
        this.stateFlow.setValue(cVar2);
        l2.d dVarA = g.a(cVar, cVar2, this.contentScale);
        if (dVarA == null) {
            dVarA = cVar2.getPainter();
        }
        F(dVarA);
        if (cVar.getPainter() != cVar2.getPainter()) {
            q3 painter = cVar.getPainter();
            q3 q3Var = painter instanceof q3 ? painter : null;
            if (q3Var != null) {
                q3Var.f();
            }
            l2.d painter2 = cVar2.getPainter();
            q3 q3Var2 = painter2 instanceof q3 ? (q3) painter2 : null;
            if (q3Var2 != null) {
                q3Var2.d();
            }
        }
        Function1<? super c, Unit> function1 = this.onState;
        if (function1 != null) {
            function1.invoke(cVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c o(c cVar) {
        return cVar;
    }

    private final l2.d u() {
        return (l2.d) this.painter.getValue();
    }

    private final void y() {
        Input input = this._input;
        if (input == null) {
            return;
        }
        H(g.a(w(), new d(input, null)));
    }

    private final i<k> z() {
        c0<k> c0VarB = this.drawSizeFlow;
        if (c0VarB == null) {
            c0VarB = zm0.j0.b(1, 0, ym0.a.DROP_OLDEST, 2, (Object) null);
            long j = this.drawSize;
            if (j != 9205357640488583168L) {
                c0VarB.h(k.c(j));
            }
            this.drawSizeFlow = c0VarB;
        }
        return c0VarB;
    }

    public final void A() {
        if (this._input == null) {
            H(null);
        } else if (this.isRemembered) {
            y();
        }
    }

    public final void B(@NotNull h hVar) {
        this.contentScale = hVar;
    }

    public final void D(int i) {
        this.filterQuality = i;
    }

    public final void E(@Nullable Function1<? super c, Unit> function1) {
        this.onState = function1;
    }

    public final void G(@Nullable h hVar) {
        this.previewHandler = hVar;
    }

    public final void I(@NotNull p0 p0Var) {
        this.scope = p0Var;
    }

    public final void J(@NotNull Function1<? super c, ? extends c> function1) {
        this.transform = function1;
    }

    public final void K(@Nullable Input input) {
        if (Intrinsics.areEqual(this._input, input)) {
            return;
        }
        this._input = input;
        A();
        if (input != null) {
            this.inputFlow.setValue(input);
        }
    }

    protected boolean a(float alpha) {
        this.alpha = alpha;
        return true;
    }

    protected boolean b(@Nullable j0 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    public void d() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            q3 q3VarU = u();
            q3 q3Var = q3VarU instanceof q3 ? q3VarU : null;
            if (q3Var != null) {
                q3Var.d();
            }
            y();
            this.isRemembered = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public void e() {
        H(null);
        l2.d dVarU = u();
        q3 q3Var = dVarU instanceof q3 ? (q3) dVarU : null;
        if (q3Var != null) {
            q3Var.e();
        }
        this.isRemembered = false;
    }

    public void f() {
        H(null);
        l2.d dVarU = u();
        q3 q3Var = dVarU instanceof q3 ? (q3) dVarU : null;
        if (q3Var != null) {
            q3Var.f();
        }
        this.isRemembered = false;
    }

    public long k() {
        l2.d dVarU = u();
        return dVarU != null ? dVarU.k() : k.b.a();
    }

    protected void m(@NotNull f fVar) {
        C(fVar.b());
        l2.d dVarU = u();
        if (dVarU != null) {
            dVarU.j(fVar, fVar.b(), this.alpha, this.colorFilter);
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getFilterQuality() {
        return this.filterQuality;
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: from getter */
    public final h getPreviewHandler() {
        return this.previewHandler;
    }

    @NotNull
    public final p0 w() {
        p0 p0Var = this.scope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scope");
        return null;
    }

    @NotNull
    public final StateFlow<c> x() {
        return this.state;
    }
}
