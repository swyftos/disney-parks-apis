package androidx.compose.foundation;

import android.view.KeyEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b!\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002\u008d\u0001BM\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u0011\u0010$\u001a\u0004\u0018\u00010#H&¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u0014*\u00020&H\u0016¢\u0006\u0004\b'\u0010(JU\u0010)\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0004¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010\u001eJ\u000f\u0010,\u001a\u00020\u0014H\u0016¢\u0006\u0004\b,\u0010\u001eJ\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010\u001eJ\u000f\u0010.\u001a\u00020\u0014H\u0004¢\u0006\u0004\b.\u0010\u001eJ'\u00105\u001a\u00020\u00142\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0014H\u0016¢\u0006\u0004\b7\u0010\u001eJ\u0015\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\f2\u0006\u00109\u001a\u000208H$¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\f2\u0006\u00109\u001a\u000208H$¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u00020\u0014H\u0014¢\u0006\u0004\b>\u0010\u001eJ\u0015\u0010?\u001a\u00020\f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b?\u0010;J\u0011\u0010@\u001a\u00020\u0014*\u00020&¢\u0006\u0004\b@\u0010(J\u0011\u0010A\u001a\u0004\u0018\u00010\u0014H\u0004¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00142\u0006\u0010D\u001a\u00020CH\u0004¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00142\u0006\u0010D\u001a\u00020CH\u0004¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0014H\u0004¢\u0006\u0004\bH\u0010\u001eJ\u001c\u0010J\u001a\u00020\u0014*\u00020I2\u0006\u0010D\u001a\u00020CH\u0084@¢\u0006\u0004\bJ\u0010KR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR$\u0010\u000e\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010\u0019R0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010_\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b]\u0010Q\u001a\u0004\b^\u0010\u0019R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010OR\u0018\u0010h\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020m0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010}\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010MR\u0016\u0010\u007f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010QR\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0089\u0001\u001a\u00030\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0013\u0010\u008b\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0019¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/foundation/c;", "Lw2/m;", "Lw2/x1;", "Lo2/e;", "Lw2/c2;", "Lw2/k2;", "Lw2/h;", "Lw2/k1;", "Le0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Ld3/j;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Le0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Ld3/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "x3", "()Z", "isFocused", "t3", "(Z)V", "v3", "()V", "p3", "f3", "h3", "i3", "Lq2/v0;", "e3", "()Lq2/v0;", "Ld3/f0;", "c3", "(Ld3/f0;)V", "y3", "(Le0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Ld3/j;Lkotlin/jvm/functions/Function0;)V", "v2", "m1", "w2", "g3", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "Lu3/r;", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "Lo2/b;", "event", "K1", "(Landroid/view/KeyEvent;)Z", "r3", "s3", "q3", "k0", "D0", "w3", "()Lkotlin/Unit;", "Le2/e;", "offset", "o3", "(J)V", "n3", "m3", "Lc0/k1;", "l3", "(Lc0/k1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Le0/m;", "d", "Landroidx/compose/foundation/k1;", "e", "Z", "f", "Ljava/lang/String;", "g", "Ld3/j;", "value", "h", "j3", "i", "Lkotlin/jvm/functions/Function0;", "k3", "()Lkotlin/jvm/functions/Function0;", "j", "q2", "shouldAutoInvalidate", "Landroidx/compose/foundation/t0;", "k", "Landroidx/compose/foundation/t0;", "focusableNode", "l", "localIndicationNodeFactory", "m", "Lq2/v0;", "pointerInputNode", "Lw2/j;", "n", "Lw2/j;", "indicationNode", "Le0/o$b;", "o", "Le0/o$b;", "pressInteraction", "Le0/g;", "p", "Le0/g;", "hoverInteraction", "Landroidx/collection/m0;", "q", "Landroidx/collection/m0;", "currentKeyPressInteractions", "r", "J", "centerOffset", "s", "userProvidedInteractionSource", "t", "lazilyCreateIndication", "Lkotlinx/coroutines/f2;", "u", "Lkotlinx/coroutines/f2;", "delayJob", "", "v", "Ljava/lang/Object;", "T0", "()Ljava/lang/Object;", "traverseKey", "L0", "shouldMergeDescendantSemantics", "w", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1799:1\n1#2:1800\n397#3,3:1801\n354#3,6:1804\n364#3,3:1811\n367#3,9:1815\n400#3:1824\n397#3,3:1825\n354#3,6:1828\n364#3,3:1835\n367#3,9:1839\n400#3:1848\n1399#4:1810\n1270#4:1814\n1399#4:1834\n1270#4:1838\n159#5:1849\n30#6:1850\n53#7,3:1851\n97#8,4:1854\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n*L\n1489#1:1801,3\n1489#1:1804,6\n1489#1:1811,3\n1489#1:1815,9\n1489#1:1824\n1505#1:1825,3\n1505#1:1828,6\n1505#1:1835,3\n1505#1:1839,9\n1505#1:1848\n1489#1:1810\n1489#1:1814\n1505#1:1834\n1505#1:1838\n1544#1:1849\n1544#1:1850\n1544#1:1851,3\n1452#1:1854,4\n*E\n"})
public abstract class c extends w2.m implements w2.x1, o2.e, w2.c2, w2.k2, w2.h, w2.k1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f2832x = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e0.m interactionSource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private k1 indicationNodeFactory;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean useLocalIndication;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String onClickLabel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private p004d3.j role;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> onClick;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final t0 focusableNode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private k1 localIndicationNodeFactory;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private q2.v0 pointerInputNode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private w2.j indicationNode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private e0.o.b pressInteraction;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private e0.g hoverInteraction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.m0<e0.o.b> currentKeyPressInteractions;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long centerOffset;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private e0.m userProvidedInteractionSource;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean lazilyCreateIndication;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private kotlinx.coroutines.f2 delayJob;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey;

    /* JADX INFO: renamed from: androidx.compose.foundation.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/c$a;", "", "<init>", "()V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1", f = "Clickable.kt", i = {}, l = {1760}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2853j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0.m f2854k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.g f2855l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e0.m mVar, e0.g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f2854k = mVar;
            this.f2855l = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f2854k, this.f2855l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2853j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.m mVar = this.f2854k;
                e0.g gVar = this.f2855l;
                this.f2853j = 1;
                if (mVar.b(gVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1", f = "Clickable.kt", i = {}, l = {1770}, m = "invokeSuspend", n = {}, s = {})
    static final class C0032c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2856j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0.m f2857k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.h f2858l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0032c(e0.m mVar, e0.h hVar, Continuation<? super C0032c> continuation) {
            super(2, continuation);
            this.f2857k = mVar;
            this.f2858l = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0032c(this.f2857k, this.f2858l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2856j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.m mVar = this.f2857k;
                e0.h hVar = this.f2858l;
                this.f2856j = 1;
                if (mVar.b(hVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        d(Object obj) {
            super(1, obj, c.class, "onFocusChange", "onFocusChange(Z)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z6) {
            ((c) ((CallableReference) this).receiver).t3(z6);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", i = {0, 1, 2}, l = {1725, 1727, 1734, 1735, 1745}, m = "invokeSuspend", n = {"delayJob", "success", "release"}, s = {"L$0", "Z$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f2859j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f2860k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f2861l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ p002c0.k1 f2862m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ long f2863n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ e0.m f2864o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ c f2865p;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", i = {1}, l = {1719, 1722}, m = "invokeSuspend", n = {"press"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f2866j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f2867k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ c f2868l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ long f2869m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ e0.m f2870n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, long j6, e0.m mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f2868l = cVar;
                this.f2869m = j6;
                this.f2870n = mVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f2868l, this.f2869m, this.f2870n, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                e0.o.b bVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f2867k;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.f2868l.f3()) {
                        long jA = c0.a();
                        this.f2867k = 1;
                        if (kotlinx.coroutines.z0.b(jA, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar = (e0.o.b) this.f2866j;
                    ResultKt.throwOnFailure(obj);
                }
                this.f2868l.pressInteraction = bVar;
                return Unit.INSTANCE;
                e0.o.b bVar2 = new e0.o.b(this.f2869m, null);
                e0.m mVar = this.f2870n;
                this.f2866j = bVar2;
                this.f2867k = 2;
                if (mVar.b(bVar2, this) != coroutine_suspended) {
                    bVar = bVar2;
                    this.f2868l.pressInteraction = bVar;
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p002c0.k1 k1Var, long j6, e0.m mVar, c cVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f2862m = k1Var;
            this.f2863n = j6;
            this.f2864o = mVar;
            this.f2865p = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f2862m, this.f2863n, this.f2864o, this.f2865p, continuation);
            eVar.f2861l = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.b(r2, r16) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.b(r5, r16) == r1) goto L41;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.f2 f2VarD;
            Object objR1;
            boolean z6;
            e0.o.b bVar;
            e0.o.c cVar;
            e0.m mVar;
            e0.o.c cVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2860k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f2VarD = kotlinx.coroutines.i.d((kotlinx.coroutines.p0) this.f2861l, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(this.f2865p, this.f2863n, this.f2864o, null), 3, (Object) null);
                p002c0.k1 k1Var = this.f2862m;
                this.f2861l = f2VarD;
                this.f2860k = 1;
                objR1 = k1Var.r1(this);
                if (objR1 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                f2VarD = (kotlinx.coroutines.f2) this.f2861l;
                ResultKt.throwOnFailure(obj);
                objR1 = obj;
            } else if (i6 == 2) {
                z6 = this.f2859j;
                ResultKt.throwOnFailure(obj);
                if (z6) {
                    bVar = new e0.o.b(this.f2863n, null);
                    cVar = new e0.o.c(bVar);
                    mVar = this.f2864o;
                    this.f2861l = cVar;
                    this.f2860k = 3;
                    if (mVar.b(bVar, this) != coroutine_suspended) {
                        cVar2 = cVar;
                        e0.m mVar2 = this.f2864o;
                        this.f2861l = null;
                        this.f2860k = 4;
                    }
                    return coroutine_suspended;
                }
            } else if (i6 == 3) {
                cVar2 = (e0.o.c) this.f2861l;
                ResultKt.throwOnFailure(obj);
                e0.m mVar3 = this.f2864o;
                this.f2861l = null;
                this.f2860k = 4;
            } else {
                if (i6 != 4 && i6 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f2865p.pressInteraction = null;
            return Unit.INSTANCE;
            boolean zBooleanValue = ((Boolean) objR1).booleanValue();
            if (!f2VarD.isActive()) {
                e0.o.b bVar2 = this.f2865p.pressInteraction;
                if (bVar2 != null) {
                    e0.m mVar4 = this.f2864o;
                    e0.j cVar3 = zBooleanValue ? new e0.o.c(bVar2) : new e0.o.a(bVar2);
                    this.f2861l = null;
                    this.f2860k = 5;
                }
                this.f2865p.pressInteraction = null;
                return Unit.INSTANCE;
            }
            this.f2861l = null;
            this.f2859j = zBooleanValue;
            this.f2860k = 2;
            if (kotlinx.coroutines.i2.g(f2VarD, this) != coroutine_suspended) {
                z6 = zBooleanValue;
                if (z6) {
                    bVar = new e0.o.b(this.f2863n, null);
                    cVar = new e0.o.c(bVar);
                    mVar = this.f2864o;
                    this.f2861l = cVar;
                    this.f2860k = 3;
                    if (mVar.b(bVar, this) != coroutine_suspended) {
                        cVar2 = cVar;
                        e0.m mVar5 = this.f2864o;
                        this.f2861l = null;
                        this.f2860k = 4;
                    }
                }
                this.f2865p.pressInteraction = null;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionCancel$1$1$1", f = "Clickable.kt", i = {}, l = {1706}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2871j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2872k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.m f2873l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(e0.o.b bVar, e0.m mVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f2872k = bVar;
            this.f2873l = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f2872k, this.f2873l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2871j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.o.a aVar = new e0.o.a(this.f2872k);
                e0.m mVar = this.f2873l;
                this.f2871j = 1;
                if (mVar.b(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1", f = "Clickable.kt", i = {1}, l = {1676, 1681, 1682}, m = "invokeSuspend", n = {"release"}, s = {"L$0"})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f2874j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f2875k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f2877m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ e0.m f2878n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j6, e0.m mVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f2877m = j6;
            this.f2878n = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new g(this.f2877m, this.f2878n, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        
            if (r8.b(r1, r7) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            e0.o.c cVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2875k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.f2 f2Var = c.this.delayJob;
                if (f2Var != null) {
                    this.f2875k = 1;
                    if (kotlinx.coroutines.i2.g(f2Var, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i6 == 2) {
                cVar = (e0.o.c) this.f2874j;
                ResultKt.throwOnFailure(obj);
                e0.m mVar = this.f2878n;
                this.f2874j = null;
                this.f2875k = 3;
            } else {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            e0.o.b bVar = new e0.o.b(this.f2877m, null);
            cVar = new e0.o.c(bVar);
            e0.m mVar2 = this.f2878n;
            this.f2874j = cVar;
            this.f2875k = 2;
            if (mVar2.b(bVar, this) != coroutine_suspended) {
                e0.m mVar3 = this.f2878n;
                this.f2874j = null;
                this.f2875k = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$2$1", f = "Clickable.kt", i = {}, l = {1688}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2880k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.m f2881l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(e0.o.b bVar, e0.m mVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f2880k = bVar;
            this.f2881l = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f2880k, this.f2881l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2879j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.o.c cVar = new e0.o.c(this.f2880k);
                e0.m mVar = this.f2881l;
                this.f2879j = 1;
                if (mVar.b(cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$1", f = "Clickable.kt", i = {}, l = {1661, 1662}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2882j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0.m f2883k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2884l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ c f2885m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(e0.m mVar, e0.o.b bVar, c cVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f2883k = mVar;
            this.f2884l = bVar;
            this.f2885m = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f2883k, this.f2884l, this.f2885m, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r7.b(r1, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2882j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                long jA = c0.a();
                this.f2882j = 1;
                if (kotlinx.coroutines.z0.b(jA, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.f2885m.pressInteraction = this.f2884l;
            return Unit.INSTANCE;
            e0.m mVar = this.f2883k;
            e0.o.b bVar = this.f2884l;
            this.f2882j = 2;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$2", f = "Clickable.kt", i = {}, l = {1667}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2886j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ e0.m f2887k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2888l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(e0.m mVar, e0.o.b bVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f2887k = mVar;
            this.f2888l = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f2887k, this.f2888l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2886j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.m mVar = this.f2887k;
                e0.o.b bVar = this.f2888l;
                this.f2886j = 1;
                if (mVar.b(bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$1$1", f = "Clickable.kt", i = {}, l = {1506}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2889j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2891l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(e0.o.b bVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f2891l = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new k(this.f2891l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2889j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.m mVar = c.this.interactionSource;
                if (mVar != null) {
                    e0.o.a aVar = new e0.o.a(this.f2891l);
                    this.f2889j = 1;
                    if (mVar.b(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", f = "Clickable.kt", i = {}, l = {1592}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2892j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2894l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(e0.o.b bVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f2894l = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new l(this.f2894l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2892j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.m mVar = c.this.interactionSource;
                if (mVar != null) {
                    e0.o.b bVar = this.f2894l;
                    this.f2892j = 1;
                    if (mVar.b(bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2", f = "Clickable.kt", i = {}, l = {1603}, m = "invokeSuspend", n = {}, s = {})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2895j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e0.o.b f2897l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(e0.o.b bVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f2897l = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new m(this.f2897l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f2895j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                e0.m mVar = c.this.interactionSource;
                if (mVar != null) {
                    e0.o.c cVar = new e0.o.c(this.f2897l);
                    this.f2895j = 1;
                    if (mVar.b(cVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", f = "Clickable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2898j;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new n(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2898j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.h3();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", f = "Clickable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class o extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f2900j;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new o(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2900j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.this.i3();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ c(e0.m mVar, k1 k1Var, boolean z6, boolean z7, String str, p004d3.j jVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, k1Var, z6, z7, str, jVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d3(c cVar) {
        cVar.onClick.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f3() {
        return z.m(this) || c0.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h3() {
        if (this.hoverInteraction == null) {
            e0.g gVar = new e0.g();
            e0.m mVar = this.interactionSource;
            if (mVar != null) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(mVar, gVar, null), 3, (Object) null);
            }
            this.hoverInteraction = gVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i3() {
        e0.g gVar = this.hoverInteraction;
        if (gVar != null) {
            e0.h hVar = new e0.h(gVar);
            e0.m mVar = this.interactionSource;
            if (mVar != null) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0032c(mVar, hVar, null), 3, (Object) null);
            }
            this.hoverInteraction = null;
        }
    }

    private final void p3() {
        if (this.indicationNode != null) {
            return;
        }
        k1 k1Var = this.useLocalIndication ? this.localIndicationNodeFactory : this.indicationNodeFactory;
        if (k1Var != null) {
            if (this.interactionSource == null) {
                this.interactionSource = e0.l.a();
            }
            this.focusableNode.f3(this.interactionSource);
            e0.m mVar = this.interactionSource;
            Intrinsics.checkNotNull(mVar);
            w2.j jVarA = k1Var.a(mVar);
            M2(jVarA);
            this.indicationNode = jVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[LOOP:0: B:11:0x0019->B:21:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[EDGE_INSN: B:25:0x0062->B:22:0x0062 BREAK  A[LOOP:0: B:11:0x0019->B:21:0x005f], SYNTHETIC] */
    public final void t3(boolean isFocused) {
        if (isFocused) {
            p3();
            return;
        }
        if (this.interactionSource != null) {
            androidx.collection.m0<e0.o.b> m0Var = this.currentKeyPressInteractions;
            Object[] objArr = m0Var.values;
            long[] jArr = m0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k((e0.o.b) objArr[(i6 << 3) + i8], null), 3, (Object) null);
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        this.currentKeyPressInteractions.g();
        q3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u3(c cVar) {
        e1 e1Var = (e1) w2.i.a(cVar, h1.c());
        if (!(e1Var instanceof k1)) {
            f0.e.a(z.r(e1Var));
        }
        k1 k1Var = cVar.localIndicationNodeFactory;
        k1 k1Var2 = (k1) e1Var;
        cVar.localIndicationNodeFactory = k1Var2;
        if (k1Var != null && !Intrinsics.areEqual(k1Var2, k1Var)) {
            cVar.v3();
        }
        return Unit.INSTANCE;
    }

    private final void v3() {
        w2.j jVar = this.indicationNode;
        if (jVar == null && this.lazilyCreateIndication) {
            return;
        }
        if (jVar != null) {
            P2(jVar);
        }
        this.indicationNode = null;
        p3();
    }

    private final boolean x3() {
        return this.userProvidedInteractionSource == null;
    }

    @Override // w2.c2
    public final void D0(p004d3.f0 f0Var) {
        p004d3.j jVar = this.role;
        if (jVar != null) {
            Intrinsics.checkNotNull(jVar);
            p004d3.d0.m0(f0Var, jVar.getValue());
        }
        p004d3.d0.z(f0Var, this.onClickLabel, new Function0() { // from class: androidx.compose.foundation.b
            public final Object invoke() {
                return Boolean.valueOf(c.d3(this.f2810a));
            }
        });
        if (this.enabled) {
            this.focusableNode.D0(f0Var);
        } else {
            p004d3.d0.j(f0Var);
        }
        c3(f0Var);
    }

    @Override // o2.e
    public final boolean K1(KeyEvent event) {
        boolean z6;
        p3();
        long jA = o2.d.a(event);
        if (this.enabled && z.q(event)) {
            if (this.currentKeyPressInteractions.a(jA)) {
                z6 = false;
            } else {
                e0.o.b bVar = new e0.o.b(this.centerOffset, null);
                this.currentKeyPressInteractions.q(jA, bVar);
                if (this.interactionSource != null) {
                    kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(bVar, null), 3, (Object) null);
                }
                z6 = true;
            }
            return r3(event) || z6;
        }
        if (this.enabled && z.o(event)) {
            e0.o.b bVarN = this.currentKeyPressInteractions.n(jA);
            if (bVarN != null) {
                if (this.interactionSource != null) {
                    kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(bVarN, null), 3, (Object) null);
                }
                s3(event);
            }
            if (bVarN != null) {
                return true;
            }
        }
        return false;
    }

    @Override // w2.c2
    /* JADX INFO: renamed from: L0 */
    public final boolean getMergeDescendants() {
        return true;
    }

    @Override // w2.k2
    /* JADX INFO: renamed from: T0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public void U1(q2.o pointerEvent, q2.q pass, long bounds) {
        q2.v0 v0VarE3;
        long jB = u3.s.b(bounds);
        this.centerOffset = e2.e.e((((long) Float.floatToRawIntBits(u3.n.i(jB))) << 32) | (((long) Float.floatToRawIntBits(u3.n.j(jB))) & 4294967295L));
        p3();
        if (this.enabled && pass == q2.q.Main) {
            int type = pointerEvent.getType();
            q2.s.Companion companion = q2.s.INSTANCE;
            if (q2.s.i(type, companion.a())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new n(null), 3, (Object) null);
            } else if (q2.s.i(type, companion.b())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new o(null), 3, (Object) null);
            }
        }
        if (this.pointerInputNode == null && (v0VarE3 = e3()) != null) {
            this.pointerInputNode = (q2.v0) M2(v0VarE3);
        }
        q2.v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.U1(pointerEvent, pass, bounds);
        }
    }

    public void c3(p004d3.f0 f0Var) {
    }

    public abstract q2.v0 e3();

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[LOOP:0: B:13:0x0029->B:23:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[EDGE_INSN: B:27:0x0068->B:24:0x0068 BREAK  A[LOOP:0: B:13:0x0029->B:23:0x0065], SYNTHETIC] */
    protected final void g3() {
        e0.m mVar = this.interactionSource;
        if (mVar != null) {
            e0.o.b bVar = this.pressInteraction;
            if (bVar != null) {
                mVar.a(new e0.o.a(bVar));
            }
            e0.g gVar = this.hoverInteraction;
            if (gVar != null) {
                mVar.a(new e0.h(gVar));
            }
            androidx.collection.m0<e0.o.b> m0Var = this.currentKeyPressInteractions;
            Object[] objArr = m0Var.values;
            long[] jArr = m0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                mVar.a(new e0.o.a((e0.o.b) objArr[(i6 << 3) + i8]));
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
        }
        this.pressInteraction = null;
        this.hoverInteraction = null;
        this.currentKeyPressInteractions.g();
    }

    /* JADX INFO: renamed from: j3, reason: from getter */
    protected final boolean getEnabled() {
        return this.enabled;
    }

    @Override // o2.e
    public final boolean k0(KeyEvent event) {
        return false;
    }

    protected final Function0<Unit> k3() {
        return this.onClick;
    }

    protected final Object l3(p002c0.k1 k1Var, long j6, Continuation<? super Unit> continuation) {
        Object objG;
        e0.m mVar = this.interactionSource;
        return (mVar == null || (objG = kotlinx.coroutines.q0.g(new e(k1Var, j6, mVar, this, null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objG;
    }

    @Override // w2.k1
    public void m1() {
        if (this.useLocalIndication) {
            w2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.a
                public final Object invoke() {
                    return c.u3(this.f2805a);
                }
            });
        }
    }

    protected final void m3() {
        e0.m mVar = this.interactionSource;
        if (mVar != null) {
            kotlinx.coroutines.f2 f2Var = this.delayJob;
            if (f2Var == null || !f2Var.isActive()) {
                e0.o.b bVar = this.pressInteraction;
                if (bVar != null) {
                    kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new f(bVar, mVar, null), 3, (Object) null);
                }
            } else {
                kotlinx.coroutines.f2 f2Var2 = this.delayJob;
                if (f2Var2 != null) {
                    kotlinx.coroutines.f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
                }
            }
            this.pressInteraction = null;
        }
    }

    protected final void n3(long offset) {
        c cVar;
        e0.m mVar = this.interactionSource;
        if (mVar != null) {
            kotlinx.coroutines.f2 f2Var = this.delayJob;
            if (f2Var == null || !f2Var.isActive()) {
                cVar = this;
                e0.o.b bVar = cVar.pressInteraction;
                if (bVar != null) {
                    kotlinx.coroutines.i.d(cVar.l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(bVar, mVar, null), 3, (Object) null);
                }
            } else {
                cVar = this;
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, cVar.new g(offset, mVar, null), 3, (Object) null);
            }
            cVar.pressInteraction = null;
        }
    }

    protected final void o3(long offset) {
        e0.m mVar = this.interactionSource;
        if (mVar != null) {
            e0.o.b bVar = new e0.o.b(offset, null);
            if (f3()) {
                this.delayJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(mVar, bVar, this, null), 3, (Object) null);
            } else {
                this.pressInteraction = bVar;
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(mVar, bVar, null), 3, (Object) null);
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    protected void q3() {
    }

    protected abstract boolean r3(KeyEvent event);

    protected abstract boolean s3(KeyEvent event);

    @Override // androidx.compose.ui.Modifier.c
    public final void v2() {
        m1();
        if (!this.lazilyCreateIndication) {
            p3();
        }
        if (this.enabled) {
            M2(this.focusableNode);
        }
    }

    public void w0() {
        e0.g gVar;
        e0.m mVar = this.interactionSource;
        if (mVar != null && (gVar = this.hoverInteraction) != null) {
            mVar.a(new e0.h(gVar));
        }
        this.hoverInteraction = null;
        q2.v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.w0();
        }
    }

    @Override // androidx.compose.ui.Modifier.c
    public final void w2() {
        g3();
        if (this.userProvidedInteractionSource == null) {
            this.interactionSource = null;
        }
        w2.j jVar = this.indicationNode;
        if (jVar != null) {
            P2(jVar);
        }
        this.indicationNode = null;
    }

    protected final Unit w3() {
        q2.v0 v0Var = this.pointerInputNode;
        if (v0Var == null) {
            return null;
        }
        v0Var.x1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    protected final void y3(e0.m interactionSource, k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, String onClickLabel, p004d3.j role, Function0<Unit> onClick) {
        boolean z6;
        boolean z7;
        if (Intrinsics.areEqual(this.userProvidedInteractionSource, interactionSource)) {
            z6 = false;
        } else {
            g3();
            this.userProvidedInteractionSource = interactionSource;
            this.interactionSource = interactionSource;
            z6 = true;
        }
        if (!Intrinsics.areEqual(this.indicationNodeFactory, indicationNodeFactory)) {
            this.indicationNodeFactory = indicationNodeFactory;
            z6 = true;
        }
        if (this.useLocalIndication != useLocalIndication) {
            this.useLocalIndication = useLocalIndication;
            if (useLocalIndication) {
                m1();
            }
            z6 = true;
        }
        if (this.enabled != enabled) {
            if (enabled) {
                M2(this.focusableNode);
            } else {
                P2(this.focusableNode);
                g3();
            }
            w2.d2.b(this);
            this.enabled = enabled;
        }
        if (!Intrinsics.areEqual(this.onClickLabel, onClickLabel)) {
            this.onClickLabel = onClickLabel;
            w2.d2.b(this);
        }
        if (!Intrinsics.areEqual(this.role, role)) {
            this.role = role;
            w2.d2.b(this);
        }
        this.onClick = onClick;
        if (this.lazilyCreateIndication != x3()) {
            boolean zX3 = x3();
            this.lazilyCreateIndication = zX3;
            z7 = (zX3 || this.indicationNode != null) ? z6 : true;
        }
        if (z7) {
            v3();
        }
        this.focusableNode.f3(this.interactionSource);
    }

    private c(e0.m mVar, k1 k1Var, boolean z6, boolean z7, String str, p004d3.j jVar, Function0<Unit> function0) {
        this.interactionSource = mVar;
        this.indicationNodeFactory = k1Var;
        this.useLocalIndication = z6;
        this.onClickLabel = str;
        this.role = jVar;
        this.enabled = z7;
        this.onClick = function0;
        this.focusableNode = new t0(this.interactionSource, androidx.compose.ui.focus.s.INSTANCE.c(), new d(this), null);
        this.currentKeyPressInteractions = androidx.collection.y.a();
        this.centerOffset = e2.e.INSTANCE.c();
        this.userProvidedInteractionSource = this.interactionSource;
        this.lazilyCreateIndication = x3();
        this.traverseKey = INSTANCE;
    }
}
