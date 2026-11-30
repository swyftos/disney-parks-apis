package k1;

import ab.n;
import ab.s;
import android.os.Trace;
import androidx.compose.ui.graphics.j0;
import cb.g;
import cb.m;
import e2.k;
import g2.f;
import java.util.concurrent.CancellationException;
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
import ln0.c0;
import ln0.d0;
import ln0.i;
import ln0.s0;
import rb.ErrorResult;
import rb.ImageRequest;
import rb.SuccessResult;
import rb.l;
import sb.j;
import tb.a;
import u2.h;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \b2\u00020\u00012\u00020\u0002:\u0003$& B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0007*\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\tJ\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\tJ\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\tR/\u00101\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010/R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R(\u0010>\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u0001088\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010F\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00188\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bC\u0010TR0\u0010Y\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010S\"\u0004\bX\u0010TR\"\u0010a\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010h\u001a\u00020b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bc\u0010L\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR.\u0010u\u001a\u0004\u0018\u00010\u00032\b\u00109\u001a\u0004\u0018\u00010\u00038\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010\u0006R\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00030v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010wR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030y8\u0006¢\u0006\f\n\u0004\bl\u0010z\u001a\u0004\b{\u0010|R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00100v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010wR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100y8\u0006¢\u0006\f\n\u0004\b~\u0010z\u001a\u0004\b~\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"Lbb/e;", "Li2/d;", "Lk1/x2;", "Lbb/e$b;", "input", "<init>", "(Lbb/e$b;)V", "", "y", "()V", "Lrb/f;", "request", "", "isPreview", "M", "(Lrb/f;Z)Lrb/f;", "Lbb/e$c;", "state", "N", "(Lbb/e$c;)V", "Lrb/l;", "L", "(Lrb/l;)Lbb/e$c;", "Lln0/i;", "Le2/k;", "z", "()Lln0/i;", "Lg2/f;", "m", "(Lg2/f;)V", "", "alpha", "a", "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/j0;)Z", "c", "e", "d", "A", "<set-?>", "g", "Lk1/o1;", "u", "()Li2/d;", "F", "(Li2/d;)V", "painter", "h", "i", "Landroidx/compose/ui/graphics/j0;", "j", "Z", "isRemembered", "Lkotlinx/coroutines/f2;", "value", "k", "Lkotlinx/coroutines/f2;", "H", "(Lkotlinx/coroutines/f2;)V", "rememberJob", "Lln0/c0;", "l", "Lln0/c0;", "drawSizeFlow", "J", "C", "(J)V", "drawSize", "Lkotlinx/coroutines/p0;", "n", "Lkotlinx/coroutines/p0;", "w", "()Lkotlinx/coroutines/p0;", "I", "(Lkotlinx/coroutines/p0;)V", "scope", "Lkotlin/Function1;", "o", "Lkotlin/jvm/functions/Function1;", "getTransform$coil_compose_core_release", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "transform", "p", "getOnState$coil_compose_core_release", "E", "onState", "Lu2/h;", "q", "Lu2/h;", "getContentScale$coil_compose_core_release", "()Lu2/h;", "B", "(Lu2/h;)V", "contentScale", "Landroidx/compose/ui/graphics/t0;", "r", "t", "()I", "D", "(I)V", "filterQuality", "Lbb/h;", "s", "Lbb/h;", "v", "()Lbb/h;", "G", "(Lbb/h;)V", "previewHandler", "Lbb/e$b;", "get_input$coil_compose_core_release", "()Lbb/e$b;", "K", "_input", "Lln0/d0;", "Lln0/d0;", "inputFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getInput", "()Lkotlinx/coroutines/flow/StateFlow;", "stateFlow", "x", "()J", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 5 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,419:1\n85#2:420\n113#2,2:421\n1#3:423\n26#4,5:424\n410#5,9:429\n148#6:438\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n*L\n158#1:420\n158#1:421,2\n220#1:424,5\n278#1:429,9\n340#1:438\n*E\n"})
public final class e extends i2.d implements x2 {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Function1<c, c> z = new Function1() { // from class: bb.d
        public final Object invoke(Object obj) {
            return e.o((e.c) obj);
        }
    };

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private j0 colorFilter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isRemembered;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private f2 rememberJob;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private c0<k> drawSizeFlow;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public p0 scope;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function1<? super c, Unit> onState;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private h previewHandler;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Input _input;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final d0<Input> inputFlow;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final StateFlow<Input> input;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final d0<c> stateFlow;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final StateFlow<c> state;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final o1 painter = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long drawSize = k.b.a();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Function1<? super c, ? extends c> transform = z;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private h contentScale = h.a.e();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int filterQuality = f.s0.b();

    /* JADX INFO: renamed from: bb.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbb/e$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lbb/e$c;", "DefaultTransform", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1<c, c> a() {
            return e.z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: bb.e$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lbb/e$b;", "", "Lab/s;", "imageLoader", "Lrb/f;", "request", "Lbb/c;", "modelEqualityDelegate", "<init>", "(Lab/s;Lrb/f;Lbb/c;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lab/s;", "()Lab/s;", "b", "Lrb/f;", "()Lrb/f;", "c", "Lbb/c;", "getModelEqualityDelegate", "()Lbb/c;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Input {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final s imageLoader;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final ImageRequest request;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final k1.c modelEqualityDelegate;

        public Input(s sVar, ImageRequest imageRequest, k1.c cVar) {
            this.imageLoader = sVar;
            this.request = imageRequest;
            this.modelEqualityDelegate = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final s getImageLoader() {
            return this.imageLoader;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ImageRequest getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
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

        public String toString() {
            return "Input(imageLoader=" + this.imageLoader + ", request=" + this.request + ", modelEqualityDelegate=" + this.modelEqualityDelegate + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\u0003R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lbb/e$c;", "", "Li2/d;", "b", "()Li2/d;", "painter", "a", "c", "d", "Lbb/e$c$a;", "Lbb/e$c$b;", "Lbb/e$c$c;", "Lbb/e$c$d;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lbb/e$c$a;", "Lbb/e$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Li2/d;", "b", "()Li2/d;", "painter", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class a implements c {
            public static final a a = new a();

            private a() {
            }

            @Override // bb.e.c
            /* JADX INFO: renamed from: b */
            public i2.d getPainter() {
                return null;
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1625786264;
            }

            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: bb.e$c$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lbb/e$c$b;", "Lbb/e$c;", "Li2/d;", "painter", "Lrb/e;", "result", "<init>", "(Li2/d;Lrb/e;)V", "a", "(Li2/d;Lrb/e;)Lbb/e$c$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Li2/d;", "b", "()Li2/d;", "Lrb/e;", "d", "()Lrb/e;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final i2.d painter;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final ErrorResult result;

            public Error(i2.d dVar, ErrorResult eVar) {
                this.painter = dVar;
                this.result = eVar;
            }

            public static /* synthetic */ Error c(Error error, i2.d dVar, ErrorResult eVar, int i, Object obj) {
                if ((i & 1) != 0) {
                    dVar = error.painter;
                }
                if ((i & 2) != 0) {
                    eVar = error.result;
                }
                return error.a(dVar, eVar);
            }

            public final Error a(i2.d painter, ErrorResult result) {
                return new Error(painter, result);
            }

            @Override // bb.e.c
            /* JADX INFO: renamed from: b, reason: from getter */
            public i2.d getPainter() {
                return this.painter;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final ErrorResult getResult() {
                return this.result;
            }

            public boolean equals(Object other) {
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
                i2.d dVar = this.painter;
                return ((dVar == null ? 0 : dVar.hashCode()) * 31) + this.result.hashCode();
            }

            public String toString() {
                return "Error(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        /* JADX INFO: renamed from: bb.e$c$c, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lbb/e$c$c;", "Lbb/e$c;", "Li2/d;", "painter", "<init>", "(Li2/d;)V", "a", "(Li2/d;)Lbb/e$c$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Li2/d;", "b", "()Li2/d;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final i2.d painter;

            public Loading(i2.d dVar) {
                this.painter = dVar;
            }

            public final Loading a(i2.d painter) {
                return new Loading(painter);
            }

            @Override // bb.e.c
            /* JADX INFO: renamed from: b, reason: from getter */
            public i2.d getPainter() {
                return this.painter;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.painter, ((Loading) other).painter);
            }

            public int hashCode() {
                i2.d dVar = this.painter;
                if (dVar == null) {
                    return 0;
                }
                return dVar.hashCode();
            }

            public String toString() {
                return "Loading(painter=" + this.painter + ")";
            }
        }

        /* JADX INFO: renamed from: bb.e$c$d, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lbb/e$c$d;", "Lbb/e$c;", "Li2/d;", "painter", "Lrb/u;", "result", "<init>", "(Li2/d;Lrb/u;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li2/d;", "b", "()Li2/d;", "Lrb/u;", "()Lrb/u;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final i2.d painter;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final SuccessResult result;

            public Success(i2.d dVar, SuccessResult uVar) {
                this.painter = dVar;
                this.result = uVar;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final SuccessResult getResult() {
                return this.result;
            }

            @Override // bb.e.c
            /* JADX INFO: renamed from: b, reason: from getter */
            public i2.d getPainter() {
                return this.painter;
            }

            public boolean equals(Object other) {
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

            public String toString() {
                return "Success(painter=" + this.painter + ", result=" + this.result + ")";
            }
        }

        /* JADX INFO: renamed from: b */
        i2.d getPainter();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.compose.AsyncImagePainter$launchJob$1", f = "AsyncImagePainter.kt", i = {0, 0, 1, 1}, l = {234, 238}, m = "invokeSuspend", n = {"previewHandler", "request", "previewHandler", "request"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        Object l;
        int m;
        final /* synthetic */ Input o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Input input, Continuation<? super d> continuation) {
            super(2, continuation);
            this.o = input;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(this.o, continuation);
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
            int i = this.m;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h previewHandler = e.this.getPreviewHandler();
                if (previewHandler != null) {
                    ImageRequest imageRequestM = e.this.M(this.o.getRequest(), true);
                    s imageLoader = this.o.getImageLoader();
                    this.j = SpillingKt.nullOutSpilledVariable(previewHandler);
                    this.k = SpillingKt.nullOutSpilledVariable(imageRequestM);
                    this.m = 1;
                    obj = previewHandler.a(imageLoader, imageRequestM, this);
                } else {
                    ImageRequest imageRequestM2 = e.this.M(this.o.getRequest(), false);
                    e eVar2 = e.this;
                    s imageLoader2 = this.o.getImageLoader();
                    this.j = SpillingKt.nullOutSpilledVariable(previewHandler);
                    this.k = SpillingKt.nullOutSpilledVariable(imageRequestM2);
                    this.l = eVar2;
                    this.m = 2;
                    obj = imageLoader2.e(imageRequestM2, this);
                    if (obj != coroutine_suspended) {
                        eVar = eVar2;
                        cVarL = eVar.L((l) obj);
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
                eVar = (e) this.l;
                ResultKt.throwOnFailure(obj);
                cVarL = eVar.L((l) obj);
            }
            e.this.N(cVarL);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: bb.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"bb/e$e", "Ltb/a;", "Lab/n;", "placeholder", "", "a", "(Lab/n;)V", "error", "d", "result", "c", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$4\n+ 2 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n+ 3 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$2\n+ 4 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$3\n*L\n1#1,749:1\n280#2,3:750\n412#3:753\n413#4:754\n*E\n"})
    public static final class C0011e implements a {
        final /* synthetic */ ImageRequest a;
        final /* synthetic */ e b;

        public C0011e(ImageRequest imageRequest, e eVar) {
            this.a = imageRequest;
            this.b = eVar;
        }

        @Override // tb.a
        public void a(n placeholder) {
            this.b.N(new c.Loading(placeholder != null ? n.a(placeholder, this.a.getContext(), this.b.getFilterQuality()) : null));
        }

        @Override // tb.a
        public void c(n result) {
        }

        @Override // tb.a
        public void d(n error) {
        }
    }

    public e(Input input) {
        this._input = input;
        d0<Input> d0VarA = s0.a(input);
        this.inputFlow = d0VarA;
        this.input = ln0.k.c(d0VarA);
        d0<c> d0VarA2 = s0.a(c.a.a);
        this.stateFlow = d0VarA2;
        this.state = ln0.k.c(d0VarA2);
    }

    private final void C(long j) {
        if (k.f(this.drawSize, j)) {
            return;
        }
        this.drawSize = j;
        c0<k> c0Var = this.drawSizeFlow;
        if (c0Var != null) {
            c0Var.h(k.c(j));
        }
    }

    private final void F(i2.d dVar) {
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
    public final c L(l lVar) throws NoWhenBranchMatchedException {
        if (lVar instanceof SuccessResult) {
            SuccessResult uVar = (SuccessResult) lVar;
            return new c.Success(n.a(uVar.getImage(), uVar.getRequest().getContext(), this.filterQuality), uVar);
        }
        if (!(lVar instanceof ErrorResult)) {
            throw new NoWhenBranchMatchedException();
        }
        ErrorResult eVar = (ErrorResult) lVar;
        n image = eVar.getImage();
        return new c.Error(image != null ? n.a(image, eVar.getRequest().getContext(), this.filterQuality) : null, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageRequest M(ImageRequest request, boolean isPreview) {
        j sizeResolver = request.getSizeResolver();
        if (sizeResolver instanceof l) {
            ((l) sizeResolver).m(z());
        }
        ImageRequest.a aVarT = ImageRequest.A(request, null, 1, null).t(new C0011e(request, this));
        if (request.getDefined().getSizeResolver() == null) {
            aVarT.s(j.c);
        }
        if (request.getDefined().getScale() == null) {
            aVarT.q(m.p(this.contentScale));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarT.p(sb.c.INEXACT);
        }
        if (isPreview) {
            aVarT.b(EmptyCoroutineContext.INSTANCE);
        }
        return aVarT.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(c state) {
        c cVar = (c) this.stateFlow.getValue();
        c cVar2 = (c) this.transform.invoke(state);
        this.stateFlow.setValue(cVar2);
        i2.d dVarA = g.a(cVar, cVar2, this.contentScale);
        if (dVarA == null) {
            dVarA = cVar2.getPainter();
        }
        F(dVarA);
        if (cVar.getPainter() != cVar2.getPainter()) {
            x2 painter = cVar.getPainter();
            x2 x2Var = painter instanceof x2 ? painter : null;
            if (x2Var != null) {
                x2Var.e();
            }
            i2.d painter2 = cVar2.getPainter();
            x2 x2Var2 = painter2 instanceof x2 ? (x2) painter2 : null;
            if (x2Var2 != null) {
                x2Var2.c();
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

    private final i2.d u() {
        return (i2.d) this.painter.getValue();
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
            c0VarB = ln0.j0.b(1, 0, kn0.a.DROP_OLDEST, 2, (Object) null);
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

    public final void B(h hVar) {
        this.contentScale = hVar;
    }

    public final void D(int i) {
        this.filterQuality = i;
    }

    public final void E(Function1<? super c, Unit> function1) {
        this.onState = function1;
    }

    public final void G(h hVar) {
        this.previewHandler = hVar;
    }

    public final void I(p0 p0Var) {
        this.scope = p0Var;
    }

    public final void J(Function1<? super c, ? extends c> function1) {
        this.transform = function1;
    }

    public final void K(Input input) {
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

    protected boolean b(j0 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    public void c() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            x2 x2VarU = u();
            x2 x2Var = x2VarU instanceof x2 ? x2VarU : null;
            if (x2Var != null) {
                x2Var.c();
            }
            y();
            this.isRemembered = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public void d() {
        H(null);
        i2.d dVarU = u();
        x2 x2Var = dVarU instanceof x2 ? (x2) dVarU : null;
        if (x2Var != null) {
            x2Var.d();
        }
        this.isRemembered = false;
    }

    public void e() {
        H(null);
        i2.d dVarU = u();
        x2 x2Var = dVarU instanceof x2 ? (x2) dVarU : null;
        if (x2Var != null) {
            x2Var.e();
        }
        this.isRemembered = false;
    }

    public long k() {
        i2.d dVarU = u();
        return dVarU != null ? dVarU.k() : k.b.a();
    }

    protected void m(f fVar) {
        C(fVar.b());
        i2.d dVarU = u();
        if (dVarU != null) {
            dVarU.j(fVar, fVar.b(), this.alpha, this.colorFilter);
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getFilterQuality() {
        return this.filterQuality;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final h getPreviewHandler() {
        return this.previewHandler;
    }

    public final p0 w() {
        p0 p0Var = this.scope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scope");
        return null;
    }

    public final StateFlow<c> x() {
        return this.state;
    }
}
