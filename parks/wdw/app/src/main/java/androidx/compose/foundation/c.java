package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b!\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0002\u008d\u0001BM\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u0011\u0010$\u001a\u0004\u0018\u00010#H&¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\u0014*\u00020&H\u0016¢\u0006\u0004\b'\u0010(JU\u0010)\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0004¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010\u001eJ\u000f\u0010,\u001a\u00020\u0014H\u0016¢\u0006\u0004\b,\u0010\u001eJ\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010\u001eJ\u000f\u0010.\u001a\u00020\u0014H\u0004¢\u0006\u0004\b.\u0010\u001eJ'\u00105\u001a\u00020\u00142\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0014H\u0016¢\u0006\u0004\b7\u0010\u001eJ\u0015\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\f2\u0006\u00109\u001a\u000208H$¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\f2\u0006\u00109\u001a\u000208H$¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u00020\u0014H\u0014¢\u0006\u0004\b>\u0010\u001eJ\u0015\u0010?\u001a\u00020\f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b?\u0010;J\u0011\u0010@\u001a\u00020\u0014*\u00020&¢\u0006\u0004\b@\u0010(J\u0011\u0010A\u001a\u0004\u0018\u00010\u0014H\u0004¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00142\u0006\u0010D\u001a\u00020CH\u0004¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00142\u0006\u0010D\u001a\u00020CH\u0004¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0014H\u0004¢\u0006\u0004\bH\u0010\u001eJ\u001c\u0010J\u001a\u00020\u0014*\u00020I2\u0006\u0010D\u001a\u00020CH\u0084@¢\u0006\u0004\bJ\u0010KR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR$\u0010\u000e\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010\u0019R0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010_\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b]\u0010Q\u001a\u0004\b^\u0010\u0019R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010OR\u0018\u0010h\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020m0u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010}\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010MR\u0016\u0010\u007f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010QR\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0089\u0001\u001a\u00030\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0013\u0010\u008b\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0019¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/foundation/c;", "Lz2/m;", "Lz2/x1;", "Lr2/e;", "Lz2/c2;", "Lz2/k2;", "Lz2/h;", "Lz2/k1;", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Lg3/j;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lf0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Lg3/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "x3", "()Z", "isFocused", "t3", "(Z)V", "v3", "()V", "p3", "f3", "h3", "i3", "Lt2/v0;", "e3", "()Lt2/v0;", "Lg3/g0;", "c3", "(Lg3/g0;)V", "y3", "(Lf0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Lg3/j;Lkotlin/jvm/functions/Function0;)V", "v2", "p1", "w2", "g3", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "Lx3/r;", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "t0", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "J1", "(Landroid/view/KeyEvent;)Z", "r3", "s3", "q3", "m0", "C0", "w3", "()Lkotlin/Unit;", "Lh2/e;", "offset", "o3", "(J)V", "n3", "m3", "Ld0/k1;", "l3", "(Ld0/k1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lf0/m;", "d", "Landroidx/compose/foundation/k1;", "e", "Z", "f", "Ljava/lang/String;", "g", "Lg3/j;", "value", "h", "j3", "i", "Lkotlin/jvm/functions/Function0;", "k3", "()Lkotlin/jvm/functions/Function0;", "j", "q2", "shouldAutoInvalidate", "Landroidx/compose/foundation/t0;", "k", "Landroidx/compose/foundation/t0;", "focusableNode", "l", "localIndicationNodeFactory", "m", "Lt2/v0;", "pointerInputNode", "Lz2/j;", "n", "Lz2/j;", "indicationNode", "Lf0/o$b;", "o", "Lf0/o$b;", "pressInteraction", "Lf0/g;", "p", "Lf0/g;", "hoverInteraction", "Landroidx/collection/m0;", "q", "Landroidx/collection/m0;", "currentKeyPressInteractions", "r", "J", "centerOffset", "s", "userProvidedInteractionSource", "t", "lazilyCreateIndication", "Lkotlinx/coroutines/f2;", "u", "Lkotlinx/coroutines/f2;", "delayJob", "", "v", "Ljava/lang/Object;", "V0", "()Ljava/lang/Object;", "traverseKey", "M0", "shouldMergeDescendantSemantics", "w", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1799:1\n1#2:1800\n397#3,3:1801\n354#3,6:1804\n364#3,3:1811\n367#3,9:1815\n400#3:1824\n397#3,3:1825\n354#3,6:1828\n364#3,3:1835\n367#3,9:1839\n400#3:1848\n1399#4:1810\n1270#4:1814\n1399#4:1834\n1270#4:1838\n159#5:1849\n30#6:1850\n53#7,3:1851\n97#8,4:1854\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/AbstractClickableNode\n*L\n1489#1:1801,3\n1489#1:1804,6\n1489#1:1811,3\n1489#1:1815,9\n1489#1:1824\n1505#1:1825,3\n1505#1:1828,6\n1505#1:1835,3\n1505#1:1839,9\n1505#1:1848\n1489#1:1810\n1489#1:1814\n1505#1:1834\n1505#1:1838\n1544#1:1849\n1544#1:1850\n1544#1:1851,3\n1452#1:1854,4\n*E\n"})
public abstract class c extends z2.m implements z2.x1, r2.e, z2.c2, z2.k2, z2.h, z2.k1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f3004x = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.m interactionSource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k1 indicationNodeFactory;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean useLocalIndication;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private String onClickLabel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p002g3.j role;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> onClick;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0 focusableNode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k1 localIndicationNodeFactory;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t2.v0 pointerInputNode;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private z2.j indicationNode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.o.b pressInteraction;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.g hoverInteraction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.collection.m0<f0.o.b> currentKeyPressInteractions;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long centerOffset;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f0.m userProvidedInteractionSource;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean lazilyCreateIndication;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private kotlinx.coroutines.f2 delayJob;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3025o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.m f3026p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.g f3027q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f0.m mVar, f0.g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f3026p = mVar;
            this.f3027q = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f3026p, this.f3027q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3025o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = this.f3026p;
                f0.g gVar = this.f3027q;
                this.f3025o = 1;
                if (mVar.a(gVar, this) == coroutine_suspended) {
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
    static final class C0029c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3028o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.m f3029p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.h f3030q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0029c(f0.m mVar, f0.h hVar, Continuation<? super C0029c> continuation) {
            super(2, continuation);
            this.f3029p = mVar;
            this.f3030q = hVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0029c(this.f3029p, this.f3030q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3028o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = this.f3029p;
                f0.h hVar = this.f3030q;
                this.f3028o = 1;
                if (mVar.a(hVar, this) == coroutine_suspended) {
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

        public final void invoke(boolean z5) {
            ((c) ((CallableReference) this).receiver).t3(z5);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", i = {0, 1, 2}, l = {1725, 1727, 1734, 1735, 1745}, m = "invokeSuspend", n = {"delayJob", "success", "release"}, s = {"L$0", "Z$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f3031o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f3032p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f3033q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p001d0.k1 f3034r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f3035s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ f0.m f3036t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ c f3037u;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", i = {1}, l = {1719, 1722}, m = "invokeSuspend", n = {"press"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f3038o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f3039p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ c f3040q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ long f3041r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ f0.m f3042s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, long j6, f0.m mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f3040q = cVar;
                this.f3041r = j6;
                this.f3042s = mVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f3040q, this.f3041r, this.f3042s, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                f0.o.b bVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f3039p;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.f3040q.f3()) {
                        long jA = c0.a();
                        this.f3039p = 1;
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
                    bVar = (f0.o.b) this.f3038o;
                    ResultKt.throwOnFailure(obj);
                }
                this.f3040q.pressInteraction = bVar;
                return Unit.INSTANCE;
                f0.o.b bVar2 = new f0.o.b(this.f3041r, null);
                f0.m mVar = this.f3042s;
                this.f3038o = bVar2;
                this.f3039p = 2;
                if (mVar.a(bVar2, this) != coroutine_suspended) {
                    bVar = bVar2;
                    this.f3040q.pressInteraction = bVar;
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p001d0.k1 k1Var, long j6, f0.m mVar, c cVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f3034r = k1Var;
            this.f3035s = j6;
            this.f3036t = mVar;
            this.f3037u = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f3034r, this.f3035s, this.f3036t, this.f3037u, continuation);
            eVar.f3033q = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.a(r2, r16) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.a(r5, r16) == r1) goto L41;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.c.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionCancel$1$1$1", f = "Clickable.kt", i = {}, l = {1706}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3043o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3044p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.m f3045q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(f0.o.b bVar, f0.m mVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f3044p = bVar;
            this.f3045q = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f3044p, this.f3045q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3043o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.o.a aVar = new f0.o.a(this.f3044p);
                f0.m mVar = this.f3045q;
                this.f3043o = 1;
                if (mVar.a(aVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f3046o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f3047p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f3049r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ f0.m f3050s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j6, f0.m mVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f3049r = j6;
            this.f3050s = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new g(this.f3049r, this.f3050s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        
            if (r8.a(r1, r7) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.f3047p
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L26
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r8)
                goto L64
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                java.lang.Object r1 = r7.f3046o
                f0.o$c r1 = (f0.o.c) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L57
            L26:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3e
            L2a:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.compose.foundation.c r8 = androidx.compose.foundation.c.this
                kotlinx.coroutines.f2 r8 = androidx.compose.foundation.c.X2(r8)
                if (r8 == 0) goto L3e
                r7.f3047p = r5
                java.lang.Object r8 = kotlinx.coroutines.i2.g(r8, r7)
                if (r8 != r0) goto L3e
                goto L63
            L3e:
                f0.o$b r8 = new f0.o$b
                long r5 = r7.f3049r
                r8.<init>(r5, r2)
                f0.o$c r1 = new f0.o$c
                r1.<init>(r8)
                f0.m r5 = r7.f3050s
                r7.f3046o = r1
                r7.f3047p = r4
                java.lang.Object r8 = r5.a(r8, r7)
                if (r8 != r0) goto L57
                goto L63
            L57:
                f0.m r8 = r7.f3050s
                r7.f3046o = r2
                r7.f3047p = r3
                java.lang.Object r7 = r8.a(r1, r7)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.c.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$2$1", f = "Clickable.kt", i = {}, l = {1688}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3051o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3052p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.m f3053q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(f0.o.b bVar, f0.m mVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f3052p = bVar;
            this.f3053q = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f3052p, this.f3053q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3051o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.o.c cVar = new f0.o.c(this.f3052p);
                f0.m mVar = this.f3053q;
                this.f3051o = 1;
                if (mVar.a(cVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3054o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.m f3055p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3056q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ c f3057r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(f0.m mVar, f0.o.b bVar, c cVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f3055p = mVar;
            this.f3056q = bVar;
            this.f3057r = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f3055p, this.f3056q, this.f3057r, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r7.a(r1, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.f3054o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L3b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2e
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                long r4 = androidx.compose.foundation.c0.a()
                r6.f3054o = r3
                java.lang.Object r7 = kotlinx.coroutines.z0.b(r4, r6)
                if (r7 != r0) goto L2e
                goto L3a
            L2e:
                f0.m r7 = r6.f3055p
                f0.o$b r1 = r6.f3056q
                r6.f3054o = r2
                java.lang.Object r7 = r7.a(r1, r6)
                if (r7 != r0) goto L3b
            L3a:
                return r0
            L3b:
                androidx.compose.foundation.c r7 = r6.f3057r
                f0.o$b r6 = r6.f3056q
                androidx.compose.foundation.c.b3(r7, r6)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.c.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$1$2", f = "Clickable.kt", i = {}, l = {1667}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3058o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.m f3059p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3060q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(f0.m mVar, f0.o.b bVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f3059p = mVar;
            this.f3060q = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f3059p, this.f3060q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3058o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = this.f3059p;
                f0.o.b bVar = this.f3060q;
                this.f3058o = 1;
                if (mVar.a(bVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3061o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3063q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(f0.o.b bVar, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f3063q = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new k(this.f3063q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3061o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = c.this.interactionSource;
                if (mVar != null) {
                    f0.o.a aVar = new f0.o.a(this.f3063q);
                    this.f3061o = 1;
                    if (mVar.a(aVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3064o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3066q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(f0.o.b bVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f3066q = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new l(this.f3066q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3064o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = c.this.interactionSource;
                if (mVar != null) {
                    f0.o.b bVar = this.f3066q;
                    this.f3064o = 1;
                    if (mVar.a(bVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3067o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f0.o.b f3069q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(f0.o.b bVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f3069q = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new m(this.f3069q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3067o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f0.m mVar = c.this.interactionSource;
                if (mVar != null) {
                    f0.o.c cVar = new f0.o.c(this.f3069q);
                    this.f3067o = 1;
                    if (mVar.a(cVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3070o;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new n(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3070o != 0) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3072o;

        o(Continuation<? super o> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new o(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f3072o != 0) {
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

    public /* synthetic */ c(f0.m mVar, k1 k1Var, boolean z5, boolean z6, String str, p002g3.j jVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, k1Var, z5, z6, str, jVar, function0);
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
            f0.g gVar = new f0.g();
            f0.m mVar = this.interactionSource;
            if (mVar != null) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(mVar, gVar, null), 3, (Object) null);
            }
            this.hoverInteraction = gVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i3() {
        f0.g gVar = this.hoverInteraction;
        if (gVar != null) {
            f0.h hVar = new f0.h(gVar);
            f0.m mVar = this.interactionSource;
            if (mVar != null) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0029c(mVar, hVar, null), 3, (Object) null);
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
                this.interactionSource = f0.l.a();
            }
            this.focusableNode.f3(this.interactionSource);
            f0.m mVar = this.interactionSource;
            Intrinsics.checkNotNull(mVar);
            z2.j jVarB = k1Var.b(mVar);
            M2(jVarB);
            this.indicationNode = jVarB;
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
            androidx.collection.m0<f0.o.b> m0Var = this.currentKeyPressInteractions;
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
                                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k((f0.o.b) objArr[(i6 << 3) + i8], null), 3, (Object) null);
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
        e1 e1Var = (e1) z2.i.a(cVar, h1.c());
        if (!(e1Var instanceof k1)) {
            g0.e.a(z.r(e1Var));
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
        z2.j jVar = this.indicationNode;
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

    @Override // z2.c2
    public final void C0(@NotNull p002g3.g0 g0Var) {
        p002g3.j jVar = this.role;
        if (jVar != null) {
            Intrinsics.checkNotNull(jVar);
            p002g3.d0.q0(g0Var, jVar.getValue());
        }
        p002g3.d0.B(g0Var, this.onClickLabel, new Function0() { // from class: androidx.compose.foundation.b
            public final Object invoke() {
                return Boolean.valueOf(c.d3(this.f2985a));
            }
        });
        if (this.enabled) {
            this.focusableNode.C0(g0Var);
        } else {
            p002g3.d0.k(g0Var);
        }
        c3(g0Var);
    }

    @Override // r2.e
    public final boolean J1(@NotNull KeyEvent event) {
        boolean z5;
        p3();
        long jA = r2.d.a(event);
        if (this.enabled && z.q(event)) {
            if (this.currentKeyPressInteractions.a(jA)) {
                z5 = false;
            } else {
                f0.o.b bVar = new f0.o.b(this.centerOffset, null);
                this.currentKeyPressInteractions.q(jA, bVar);
                if (this.interactionSource != null) {
                    kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(bVar, null), 3, (Object) null);
                }
                z5 = true;
            }
            return r3(event) || z5;
        }
        if (this.enabled && z.o(event)) {
            f0.o.b bVarN = this.currentKeyPressInteractions.n(jA);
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

    @Override // z2.c2
    /* JADX INFO: renamed from: M0 */
    public final boolean getMergeDescendants() {
        return true;
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: V0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public void c3(@NotNull p002g3.g0 g0Var) {
    }

    public void d1(@NotNull t2.o pointerEvent, @NotNull t2.q pass, long bounds) {
        t2.v0 v0VarE3;
        long jB = x3.s.b(bounds);
        this.centerOffset = h2.e.e((((long) Float.floatToRawIntBits(x3.n.i(jB))) << 32) | (((long) Float.floatToRawIntBits(x3.n.j(jB))) & 4294967295L));
        p3();
        if (this.enabled && pass == t2.q.Main) {
            int type = pointerEvent.getType();
            t2.s.Companion companion = t2.s.INSTANCE;
            if (t2.s.i(type, companion.a())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new n(null), 3, (Object) null);
            } else if (t2.s.i(type, companion.b())) {
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new o(null), 3, (Object) null);
            }
        }
        if (this.pointerInputNode == null && (v0VarE3 = e3()) != null) {
            this.pointerInputNode = (t2.v0) M2(v0VarE3);
        }
        t2.v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.d1(pointerEvent, pass, bounds);
        }
    }

    @Nullable
    public abstract t2.v0 e3();

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[LOOP:0: B:13:0x0029->B:23:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[EDGE_INSN: B:27:0x0068->B:24:0x0068 BREAK  A[LOOP:0: B:13:0x0029->B:23:0x0065], SYNTHETIC] */
    protected final void g3() {
        f0.m mVar = this.interactionSource;
        if (mVar != null) {
            f0.o.b bVar = this.pressInteraction;
            if (bVar != null) {
                mVar.b(new f0.o.a(bVar));
            }
            f0.g gVar = this.hoverInteraction;
            if (gVar != null) {
                mVar.b(new f0.h(gVar));
            }
            androidx.collection.m0<f0.o.b> m0Var = this.currentKeyPressInteractions;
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
                                mVar.b(new f0.o.a((f0.o.b) objArr[(i6 << 3) + i8]));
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

    @NotNull
    protected final Function0<Unit> k3() {
        return this.onClick;
    }

    @Nullable
    protected final Object l3(@NotNull p001d0.k1 k1Var, long j6, @NotNull Continuation<? super Unit> continuation) {
        Object objG;
        f0.m mVar = this.interactionSource;
        return (mVar == null || (objG = kotlinx.coroutines.q0.g(new e(k1Var, j6, mVar, this, null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objG;
    }

    @Override // r2.e
    public final boolean m0(@NotNull KeyEvent event) {
        return false;
    }

    protected final void m3() {
        f0.m mVar = this.interactionSource;
        if (mVar != null) {
            kotlinx.coroutines.f2 f2Var = this.delayJob;
            if (f2Var == null || !f2Var.isActive()) {
                f0.o.b bVar = this.pressInteraction;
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
        f0.m mVar = this.interactionSource;
        if (mVar != null) {
            kotlinx.coroutines.f2 f2Var = this.delayJob;
            if (f2Var == null || !f2Var.isActive()) {
                cVar = this;
                f0.o.b bVar = cVar.pressInteraction;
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
        f0.m mVar = this.interactionSource;
        if (mVar != null) {
            f0.o.b bVar = new f0.o.b(offset, null);
            if (f3()) {
                this.delayJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new i(mVar, bVar, this, null), 3, (Object) null);
            } else {
                this.pressInteraction = bVar;
                kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(mVar, bVar, null), 3, (Object) null);
            }
        }
    }

    @Override // z2.k1
    public void p1() {
        if (this.useLocalIndication) {
            z2.l1.a(this, new Function0() { // from class: androidx.compose.foundation.a
                public final Object invoke() {
                    return c.u3(this.f2978a);
                }
            });
        }
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    protected void q3() {
    }

    protected abstract boolean r3(@NotNull KeyEvent event);

    protected abstract boolean s3(@NotNull KeyEvent event);

    public void t0() {
        f0.g gVar;
        f0.m mVar = this.interactionSource;
        if (mVar != null && (gVar = this.hoverInteraction) != null) {
            mVar.b(new f0.h(gVar));
        }
        this.hoverInteraction = null;
        t2.v0 v0Var = this.pointerInputNode;
        if (v0Var != null) {
            v0Var.t0();
        }
    }

    @Override // androidx.compose.ui.e.c
    public final void v2() {
        p1();
        if (!this.lazilyCreateIndication) {
            p3();
        }
        if (this.enabled) {
            M2(this.focusableNode);
        }
    }

    @Override // androidx.compose.ui.e.c
    public final void w2() {
        g3();
        if (this.userProvidedInteractionSource == null) {
            this.interactionSource = null;
        }
        z2.j jVar = this.indicationNode;
        if (jVar != null) {
            P2(jVar);
        }
        this.indicationNode = null;
    }

    @Nullable
    protected final Unit w3() {
        t2.v0 v0Var = this.pointerInputNode;
        if (v0Var == null) {
            return null;
        }
        v0Var.x1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    protected final void y3(@Nullable f0.m interactionSource, @Nullable k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, @Nullable String onClickLabel, @Nullable p002g3.j role, @NotNull Function0<Unit> onClick) {
        boolean z5;
        boolean z6;
        if (Intrinsics.areEqual(this.userProvidedInteractionSource, interactionSource)) {
            z5 = false;
        } else {
            g3();
            this.userProvidedInteractionSource = interactionSource;
            this.interactionSource = interactionSource;
            z5 = true;
        }
        if (!Intrinsics.areEqual(this.indicationNodeFactory, indicationNodeFactory)) {
            this.indicationNodeFactory = indicationNodeFactory;
            z5 = true;
        }
        if (this.useLocalIndication != useLocalIndication) {
            this.useLocalIndication = useLocalIndication;
            if (useLocalIndication) {
                p1();
            }
            z5 = true;
        }
        if (this.enabled != enabled) {
            if (enabled) {
                M2(this.focusableNode);
            } else {
                P2(this.focusableNode);
                g3();
            }
            z2.d2.b(this);
            this.enabled = enabled;
        }
        if (!Intrinsics.areEqual(this.onClickLabel, onClickLabel)) {
            this.onClickLabel = onClickLabel;
            z2.d2.b(this);
        }
        if (!Intrinsics.areEqual(this.role, role)) {
            this.role = role;
            z2.d2.b(this);
        }
        this.onClick = onClick;
        if (this.lazilyCreateIndication != x3()) {
            boolean zX3 = x3();
            this.lazilyCreateIndication = zX3;
            z6 = (zX3 || this.indicationNode != null) ? z5 : true;
        }
        if (z6) {
            v3();
        }
        this.focusableNode.f3(this.interactionSource);
    }

    private c(f0.m mVar, k1 k1Var, boolean z5, boolean z6, String str, p002g3.j jVar, Function0<Unit> function0) {
        this.interactionSource = mVar;
        this.indicationNodeFactory = k1Var;
        this.useLocalIndication = z5;
        this.onClickLabel = str;
        this.role = jVar;
        this.enabled = z6;
        this.onClick = function0;
        this.focusableNode = new t0(this.interactionSource, androidx.compose.ui.focus.s.INSTANCE.c(), new d(this), null);
        this.currentKeyPressInteractions = androidx.collection.y.a();
        this.centerOffset = h2.e.INSTANCE.c();
        this.userProvidedInteractionSource = this.interactionSource;
        this.lazilyCreateIndication = x3();
        this.traverseKey = INSTANCE;
    }
}
