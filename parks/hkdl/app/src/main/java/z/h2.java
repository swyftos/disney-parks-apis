package z;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.baidu.location.LocationConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004MIECB1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010\u0012J'\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020\rH\u0007¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u00020\u00192\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u00192\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b(\u0010'J)\u0010+\u001a\u00020\u00192\u0018\u0010*\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u00102\u0018\u0010*\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010!\u001a\u00028\u0000H\u0000¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010!\u001a\u00028\u0000H\u0001¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\rH\u0000¢\u0006\u0004\b3\u0010\u001eJ\u0017\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0014H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0010H\u0000¢\u0006\u0004\b;\u0010\u0012J\u000f\u0010<\u001a\u00020\u0010H\u0000¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u00102\u0018\u0010@\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030?R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008G¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010>R+\u0010!\u001a\u00028\u00002\u0006\u0010L\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u00100R7\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000R8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010\\\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010Y\u001a\u0004\bZ\u0010\u000f\"\u0004\b[\u0010\u001eR+\u0010^\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010Y\u001a\u0004\b]\u0010\u000f\"\u0004\b\u0001\u0010\u001eR+\u0010c\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010N\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR,\u0010g\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u00000d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001e\u0010i\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR+\u0010m\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00198G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010N\u001a\u0004\bk\u0010`\"\u0004\bl\u0010bR\"\u0010q\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010-\u001a\u0004\bo\u0010\u000f\"\u0004\bp\u0010\u001eR\u001b\u0010t\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010r\u001a\u0004\bs\u0010\u000fR\u0011\u0010v\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bu\u0010PR\u0011\u0010x\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bw\u0010`R$\u0010\"\u001a\u00020\r2\u0006\u0010y\u001a\u00020\r8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010\u000f\"\u0004\b{\u0010\u001eR)\u0010\u007f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u00000|8F¢\u0006\u0006\u001a\u0004\b}\u0010~R\u001d\u0010\u0082\u0001\u001a\u00020\u00198FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0081\u0001\u0010\u0012\u001a\u0005\b\u0080\u0001\u0010`¨\u0006\u0084\u0001²\u0006\r\u0010\u0083\u0001\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, d2 = {"Lz/h2;", "S", "", "Lz/t2;", "transitionState", "parentTransition", "", "label", "<init>", "(Lz/t2;Lz/h2;Ljava/lang/String;)V", "(Lz/t2;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "m", "()J", "", "C", "()V", "frameTimeNanos", "", "durationScale", "E", "(JF)V", "scaledPlayTimeNanos", "", "scaleToEnd", "F", "(JZ)V", "H", "(J)V", "D", "G", "targetState", "playTimeNanos", "M", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "transition", "g", "(Lz/h2;)Z", "K", "Lz/h2$d;", "animation", "f", "(Lz/h2$d;)Z", "J", "(Lz/h2$d;)V", "Y", "(Ljava/lang/Object;)V", "h", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "N", "Lz/j1$b;", "animationState", "O", "(Lz/j1$b;)V", "fraction", "L", "(F)V", "n", "X", "toString", "()Ljava/lang/String;", "Lz/h2$a;", "deferredAnimation", "I", "(Lz/h2$a;)V", "a", "Lz/t2;", "b", "Lz/h2;", "getParentTransition", "()Lz/h2;", "c", "Ljava/lang/String;", "r", "<set-?>", "d", "Lk1/o1;", "w", "()Ljava/lang/Object;", "T", "Lz/h2$b;", "e", "u", "()Lz/h2$b;", "R", "(Lz/h2$b;)V", "segment", "Lk1/n1;", "z", "V", "_playTimeNanos", "v", "startTimeNanos", "y", "()Z", "U", "(Z)V", "updateChildrenNeeded", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "i", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_animations", "j", "_transitions", "k", "B", "Q", "isSeeking", "l", "s", "setLastSeekedTimeNanos$animation_core", "lastSeekedTimeNanos", "Lk1/n3;", "x", "totalDurationNanos", "p", "currentState", "A", "isRunning", "value", "t", "P", "", "o", "()Ljava/util/List;", "animations", "q", "getHasInitialValueAnimations$annotations", "hasInitialValueAnimations", "runFrameLoop", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n85#2:2181\n117#2,2:2182\n85#2:2184\n117#2,2:2185\n85#2:2201\n85#2:2332\n79#3:2175\n112#3,2:2176\n79#3:2178\n112#3,2:2179\n103#4:2187\n35#4,5:2188\n104#4:2193\n103#4:2194\n35#4,5:2195\n104#4:2200\n35#4,5:2202\n35#4,5:2207\n35#4,5:2212\n35#4,5:2217\n35#4,5:2222\n35#4,5:2227\n35#4,5:2232\n35#4,5:2237\n35#4,5:2268\n35#4,5:2273\n35#4,5:2278\n35#4,5:2283\n35#4,5:2288\n35#4,5:2293\n35#4,5:2298\n35#4,5:2303\n35#4,5:2308\n35#4,5:2313\n270#4,2:2318\n35#4,5:2320\n272#4:2325\n35#4,5:2326\n1282#5,6:2242\n1282#5,3:2255\n1285#5,3:2259\n1282#5,6:2262\n607#6:2248\n604#6,6:2249\n605#7:2258\n1#8:2331\n66#9,5:2333\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition\n*L\n923#1:2169\n923#1:2170,2\n930#1:2172\n930#1:2173,2\n960#1:2181\n960#1:2182,2\n976#1:2184\n976#1:2185,2\n1003#1:2201\n1187#1:2332\n937#1:2175\n937#1:2176,2\n957#1:2178\n957#1:2179,2\n992#1:2187\n992#1:2188,5\n992#1:2193\n993#1:2194\n993#1:2195,5\n993#1:2200\n1007#1:2202,5\n1008#1:2207,5\n1041#1:2212,5\n1050#1:2217,5\n1088#1:2222,5\n1126#1:2227,5\n1139#1:2232,5\n1173#1:2237,5\n1230#1:2268,5\n1231#1:2273,5\n1246#1:2278,5\n1247#1:2283,5\n1255#1:2288,5\n1256#1:2293,5\n1261#1:2298,5\n1262#1:2303,5\n1272#1:2308,5\n1273#1:2313,5\n1277#1:2318,2\n1277#1:2320,5\n1277#1:2325\n1286#1:2326,5\n1187#1:2242,6\n1195#1:2255,3\n1195#1:2259,3\n1196#1:2262,6\n1195#1:2248\n1195#1:2249,6\n1195#1:2258\n1212#1:2333,5\n*E\n"})
public final class h2<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t2<S> transitionState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h2<?> parentTransition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String label;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 targetState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 segment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p008k1.n1 _playTimeNanos;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p008k1.n1 startTimeNanos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 updateChildrenNeeded;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<h2<S>.d<?, ?>> _animations;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<h2<?>> _transitions;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 isSeeking;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lastSeekedTimeNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final p008k1.n3 totalDurationNanos;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u0015B%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142#\u0010\u000f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b¢\u0006\u0002\b\u000e2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R{\u0010(\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"2.\u0010#\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010&\"\u0004\b$\u0010'¨\u0006)"}, d2 = {"Lz/h2$a;", "T", "Lz/s;", "V", "", "Lz/v2;", "typeConverter", "", "label", "<init>", "(Lz/h2;Lz/v2;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lz/h2$b;", "Lz/h0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "targetValueByState", "Lk1/n3;", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lk1/n3;", "", "d", "()V", "Lz/v2;", "getTypeConverter", "()Lz/v2;", "b", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lz/h2$a$a;", "Lz/h2;", "<set-?>", "c", "Lk1/o1;", "()Lz/h2$a$a;", "(Lz/h2$a$a;)V", "data", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$DeferredAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$DeferredAnimation\n*L\n1626#1:2169\n1626#1:2170,2\n*E\n"})
    public final class a<T, V extends s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final v2<T, V> typeConverter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 data = androidx.compose.runtime.k0.d(null, null, 2, null);

        /* JADX INFO: renamed from: z.h2$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004Bm\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0015\u0010\u0016R-\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR?\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R=\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0014\u0010&\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lz/h2$a$a;", "T", "Lz/s;", "V", "Lk1/n3;", "Lz/h2$d;", "Lz/h2;", "animation", "Lkotlin/Function1;", "Lz/h2$b;", "Lz/h0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "targetValueByState", "<init>", "(Lz/h2$a;Lz/h2$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "segment", "", "A", "(Lz/h2$b;)V", "a", "Lz/h2$d;", "f", "()Lz/h2$d;", "b", "Lkotlin/jvm/functions/Function1;", "q", "()Lkotlin/jvm/functions/Function1;", "u", "(Lkotlin/jvm/functions/Function1;)V", "c", "i", "t", "getValue", "()Ljava/lang/Object;", "value", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public final class C0316a<T, V extends s> implements p008k1.n3<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final h2<S>.d<T, V> animation;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private Function1<? super b<S>, ? extends h0<T>> transitionSpec;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private Function1<? super S, ? extends T> targetValueByState;

            public C0316a(h2<S>.d<T, V> dVar, Function1<? super b<S>, ? extends h0<T>> function1, Function1<? super S, ? extends T> function2) {
                this.animation = dVar;
                this.transitionSpec = function1;
                this.targetValueByState = function2;
            }

            public final void A(b<S> segment) {
                Object objInvoke = this.targetValueByState.invoke(segment.c());
                if (!h2.this.B()) {
                    this.animation.T((T) objInvoke, (h0) this.transitionSpec.invoke(segment));
                } else {
                    this.animation.R((T) this.targetValueByState.invoke(segment.d()), (T) objInvoke, (h0) this.transitionSpec.invoke(segment));
                }
            }

            public final h2<S>.d<T, V> f() {
                return this.animation;
            }

            @Override // p008k1.n3
            public T getValue() {
                A(h2.this.u());
                return this.animation.getValue();
            }

            public final Function1<S, T> i() {
                return this.targetValueByState;
            }

            public final Function1<b<S>, h0<T>> q() {
                return this.transitionSpec;
            }

            public final void t(Function1<? super S, ? extends T> function1) {
                this.targetValueByState = function1;
            }

            public final void u(Function1<? super b<S>, ? extends h0<T>> function1) {
                this.transitionSpec = function1;
            }
        }

        public a(v2<T, V> v2Var, String str) {
            this.typeConverter = v2Var;
            this.label = str;
        }

        public final p008k1.n3<T> a(Function1<? super b<S>, ? extends h0<T>> transitionSpec, Function1<? super S, ? extends T> targetValueByState) {
            h2<S>.C0316a<T, V>.a<T, V> c0316aB = b();
            if (c0316aB == null) {
                h2<S> h2Var = h2.this;
                c0316aB = new C0316a<>(h2Var.new d(targetValueByState.invoke(h2Var.p()), n.i(this.typeConverter, targetValueByState.invoke(h2.this.p())), this.typeConverter, this.label), transitionSpec, targetValueByState);
                h2<S> h2Var2 = h2.this;
                c(c0316aB);
                h2Var2.f(c0316aB.f());
            }
            h2<S> h2Var3 = h2.this;
            c0316aB.t(targetValueByState);
            c0316aB.u(transitionSpec);
            c0316aB.A(h2Var3.u());
            return c0316aB;
        }

        public final h2<S>.C0316a<T, V>.a<T, V> b() {
            return (C0316a) this.data.getValue();
        }

        public final void c(h2<S>.C0316a<T, V>.a<T, V> c0316a) {
            this.data.setValue(c0316a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void d() {
            h2<S>.C0316a<T, V>.a<T, V> c0316aB = b();
            if (c0316aB != null) {
                h2<S> h2Var = h2.this;
                c0316aB.f().R(c0316aB.i().invoke(h2Var.u().d()), c0316aB.i().invoke(h2Var.u().c()), (h0) c0316aB.q().invoke(h2Var.u()));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lz/h2$b;", "S", "", "targetState", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "d", "()Ljava/lang/Object;", "initialState", "c", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b<S> {
        default boolean b(S s6, S s7) {
            return Intrinsics.areEqual(s6, d()) && Intrinsics.areEqual(s7, c());
        }

        S c();

        S d();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lz/h2$c;", "S", "Lz/h2$b;", "initialState", "targetState", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "b", "c", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c<S> implements b<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final S initialState;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final S targetState;

        public c(S s6, S s7) {
            this.initialState = s6;
            this.targetState = s7;
        }

        @Override // z.h2.b
        public S c() {
            return this.targetState;
        }

        @Override // z.h2.b
        public S d() {
            return this.initialState;
        }

        public boolean equals(Object other) {
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(d(), bVar.d()) && Intrinsics.areEqual(c(), bVar.c());
        }

        public int hashCode() {
            S sD = d();
            int iHashCode = (sD != null ? sD.hashCode() : 0) * 31;
            S sC = c();
            return iHashCode + (sC != null ? sC.hashCode() : 0);
        }
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b/\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010\u001aJ\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J%\u0010\u0001\u001a\u00020\u000f2\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b\u0001\u0010*J-\u0010+\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b+\u0010,R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010&R+\u0010'\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R7\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(2\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u00010(8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00106\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CRC\u0010I\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u00106\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010O\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010#R$\u0010R\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR+\u0010W\u001a\u00020\r2\u0006\u00104\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR+\u0010]\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010\u001fR\u0016\u0010`\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R+\u0010d\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\ba\u00106\u001a\u0004\bb\u00108\"\u0004\bc\u0010:R\u0016\u0010g\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR+\u0010m\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010\u0018R\u0016\u0010o\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010_R\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006s"}, d2 = {"Lz/h2$d;", "T", "Lz/s;", "V", "Lk1/n3;", "initialValue", "initialVelocityVector", "Lz/v2;", "typeConverter", "", "label", "<init>", "(Lz/h2;Ljava/lang/Object;Lz/s;Lz/v2;Ljava/lang/String;)V", "", "isInterrupted", "", "P", "(Ljava/lang/Object;Z)V", "", "playTimeNanos", "scaleToEnd", "D", "(JZ)V", "G", "(J)V", "S", "()V", "E", "", "fraction", "F", "(F)V", "Lz/j1$b;", "animationState", "L", "(Lz/j1$b;)V", "f", "toString", "()Ljava/lang/String;", "targetValue", "Lz/h0;", "animationSpec", "(Ljava/lang/Object;Lz/h0;)V", "R", "(Ljava/lang/Object;Ljava/lang/Object;Lz/h0;)V", "a", "Lz/v2;", "getTypeConverter", "()Lz/v2;", "b", "Ljava/lang/String;", "getLabel", "<set-?>", "c", "Lk1/o1;", "B", "()Ljava/lang/Object;", "N", "(Ljava/lang/Object;)V", "Lz/n1;", "d", "Lz/n1;", "defaultSpring", "e", "q", "()Lz/h0;", "I", "(Lz/h0;)V", "Lz/c2;", "i", "()Lz/c2;", "H", "(Lz/c2;)V", "animation", "g", "Lz/j1$b;", "u", "()Lz/j1$b;", "setInitialValueState$animation_core", "initialValueState", "h", "Lz/c2;", "initialValueAnimation", "C", "()Z", "K", "(Z)V", "isFinished", "j", "Lk1/l1;", "A", "()F", "M", "resetSnapValue", "k", "Z", "useOnlyInitialValue", "l", "getValue", "O", "value", "m", "Lz/s;", "velocityVector", "n", "Lk1/n1;", "t", "()J", "J", "durationNanos", "o", "isSeeking", "p", "Lz/h0;", "interruptionSpec", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n85#2:2175\n117#2,2:2176\n85#2:2178\n117#2,2:2179\n85#2:2184\n117#2,2:2185\n81#3:2181\n114#3,2:2182\n79#4:2187\n112#4,2:2188\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n*L\n1310#1:2169\n1310#1:2170,2\n1318#1:2172\n1318#1:2173,2\n1326#1:2175\n1326#1:2176,2\n1340#1:2178\n1340#1:2179,2\n1353#1:2184\n1353#1:2185,2\n1341#1:2181\n1341#1:2182,2\n1357#1:2187\n1357#1:2188,2\n*E\n"})
    public final class d<T, V extends s> implements p008k1.n3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final v2<T, V> typeConverter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String label;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 targetValue;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final n1<T> defaultSpring;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 animationSpec;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 animation;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private j1.b initialValueState;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private c2<T, V> initialValueAnimation;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 isFinished;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final p008k1.l1 resetSnapValue;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private boolean useOnlyInitialValue;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final p008k1.o1 value;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private V velocityVector;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final p008k1.n1 durationNanos;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private boolean isSeeking;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final h0<T> interruptionSpec;

        public d(T t6, V v6, v2<T, V> v2Var, String str) {
            Object objInvoke;
            this.typeConverter = v2Var;
            this.label = str;
            this.targetValue = androidx.compose.runtime.k0.d(t6, null, 2, null);
            n1<T> n1VarJ = l.j(0.0f, 0.0f, null, 7, null);
            this.defaultSpring = n1VarJ;
            this.animationSpec = androidx.compose.runtime.k0.d(n1VarJ, null, 2, null);
            this.animation = androidx.compose.runtime.k0.d(new c2(q(), v2Var, t6, B(), v6), null, 2, null);
            this.isFinished = androidx.compose.runtime.k0.d(Boolean.TRUE, null, 2, null);
            this.resetSnapValue = p008k1.c2.a(-1.0f);
            this.value = androidx.compose.runtime.k0.d(t6, null, 2, null);
            this.velocityVector = v6;
            this.durationNanos = p008k1.j3.a(i().getDurationNanos());
            Float f6 = d4.h().get(v2Var);
            if (f6 != null) {
                float fFloatValue = f6.floatValue();
                s sVar = (s) v2Var.a().invoke(t6);
                int size = sVar.getSize();
                for (int i6 = 0; i6 < size; i6++) {
                    sVar.e(i6, fFloatValue);
                }
                objInvoke = this.typeConverter.b().invoke(sVar);
            } else {
                objInvoke = null;
            }
            this.interruptionSpec = l.j(0.0f, 0.0f, objInvoke, 3, null);
        }

        private final T B() {
            return this.targetValue.getValue();
        }

        private final void H(c2<T, V> c2Var) {
            this.animation.setValue(c2Var);
        }

        private final void I(h0<T> h0Var) {
            this.animationSpec.setValue(h0Var);
        }

        private final void N(T t6) {
            this.targetValue.setValue(t6);
        }

        private final void P(T initialValue, boolean isInterrupted) {
            c2<T, V> c2Var = this.initialValueAnimation;
            if (Intrinsics.areEqual(c2Var != null ? c2Var.f() : null, B())) {
                H(new c2<>(this.interruptionSpec, this.typeConverter, initialValue, initialValue, t.g(this.velocityVector)));
                this.useOnlyInitialValue = true;
                J(i().getDurationNanos());
                return;
            }
            k kVarQ = (!isInterrupted || this.isSeeking || (q() instanceof n1)) ? q() : this.interruptionSpec;
            if (h2.this.t() > 0) {
                kVarQ = l.c(kVarQ, h2.this.t());
            }
            H(new c2<>(kVarQ, this.typeConverter, initialValue, B(), this.velocityVector));
            J(i().getDurationNanos());
            this.useOnlyInitialValue = false;
            h2.this.C();
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void Q(d dVar, Object obj, boolean z6, int i6, Object obj2) {
            if ((i6 & 1) != 0) {
                obj = dVar.getValue();
            }
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            dVar.P(obj, z6);
        }

        public final float A() {
            return this.resetSnapValue.a();
        }

        public final boolean C() {
            return ((Boolean) this.isFinished.getValue()).booleanValue();
        }

        public final void D(long playTimeNanos, boolean scaleToEnd) {
            if (scaleToEnd) {
                playTimeNanos = i().getDurationNanos();
            }
            O(i().e(playTimeNanos));
            this.velocityVector = (V) i().g(playTimeNanos);
            if (i().b(playTimeNanos)) {
                K(true);
            }
        }

        public final void E() {
            M(-2.0f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void F(float fraction) {
            if (fraction != -4.0f && fraction != -5.0f) {
                M(fraction);
                return;
            }
            c2<T, V> c2Var = this.initialValueAnimation;
            if (c2Var != null) {
                i().j(c2Var.f());
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
            Object objI = fraction == -4.0f ? i().i() : i().f();
            i().j(objI);
            i().k(objI);
            O(objI);
            J(i().getDurationNanos());
        }

        public final void G(long playTimeNanos) {
            if (A() == -1.0f) {
                this.isSeeking = true;
                if (Intrinsics.areEqual(i().f(), i().i())) {
                    O(i().f());
                } else {
                    O(i().e(playTimeNanos));
                    this.velocityVector = (V) i().g(playTimeNanos);
                }
            }
        }

        public final void J(long j6) {
            this.durationNanos.y(j6);
        }

        public final void K(boolean z6) {
            this.isFinished.setValue(Boolean.valueOf(z6));
        }

        public final void L(j1.b animationState) {
            if (!Intrinsics.areEqual(i().f(), i().i())) {
                this.initialValueAnimation = i();
                this.initialValueState = animationState;
            }
            H(new c2<>(this.interruptionSpec, this.typeConverter, getValue(), getValue(), t.g(this.velocityVector)));
            J(i().getDurationNanos());
            this.useOnlyInitialValue = true;
        }

        public final void M(float f6) {
            this.resetSnapValue.o(f6);
        }

        public void O(T t6) {
            this.value.setValue(t6);
        }

        public final void R(T initialValue, T targetValue, h0<T> animationSpec) {
            N(targetValue);
            I(animationSpec);
            if (Intrinsics.areEqual(i().i(), initialValue) && Intrinsics.areEqual(i().f(), targetValue)) {
                return;
            }
            Q(this, initialValue, false, 2, null);
        }

        public final void S() {
            c2<T, V> c2Var;
            j1.b bVar = this.initialValueState;
            if (bVar == null || (c2Var = this.initialValueAnimation) == null) {
                return;
            }
            long jRoundToLong = MathKt.roundToLong(bVar.getDurationNanos() * ((double) bVar.getValue()));
            T tE = c2Var.e(jRoundToLong);
            if (this.useOnlyInitialValue) {
                i().k(tE);
            }
            i().j(tE);
            J(i().getDurationNanos());
            if (A() == -2.0f || this.useOnlyInitialValue) {
                O(tE);
            } else {
                G(h2.this.t());
            }
            if (jRoundToLong < bVar.getDurationNanos()) {
                bVar.k(false);
            } else {
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
        }

        public final void T(T targetValue, h0<T> animationSpec) {
            if (this.useOnlyInitialValue) {
                c2<T, V> c2Var = this.initialValueAnimation;
                if (Intrinsics.areEqual(targetValue, c2Var != null ? c2Var.f() : null)) {
                    return;
                }
            }
            if (Intrinsics.areEqual(B(), targetValue) && A() == -1.0f) {
                return;
            }
            N(targetValue);
            I(animationSpec);
            P(A() == -3.0f ? targetValue : getValue(), !C());
            K(A() == -3.0f);
            if (A() >= 0.0f) {
                O(i().e((long) (i().getDurationNanos() * A())));
            } else if (A() == -3.0f) {
                O(targetValue);
            }
            this.useOnlyInitialValue = false;
            M(-1.0f);
        }

        public final void f() {
            this.initialValueAnimation = null;
            this.initialValueState = null;
            this.useOnlyInitialValue = false;
        }

        @Override // p008k1.n3
        public T getValue() {
            return this.value.getValue();
        }

        public final c2<T, V> i() {
            return (c2) this.animation.getValue();
        }

        public final h0<T> q() {
            return (h0) this.animationSpec.getValue();
        }

        public final long t() {
            return this.durationNanos.d();
        }

        public String toString() {
            return "current value: " + getValue() + ", target: " + B() + ", spec: " + q();
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final j1.b getInitialValueState() {
            return this.initialValueState;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", f = "Transition.kt", i = {0, 0}, l = {1202}, m = "invokeSuspend", n = {"$this$launch", "durationScale"}, s = {"L$0", "F$0"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f24196j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f24197k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f24198l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ h2<S> f24199m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h2<S> h2Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f24199m = h2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(h2 h2Var, float f6, long j6) {
            if (!h2Var.B()) {
                h2Var.E(j6, f6);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f24199m, continuation);
            eVar.f24198l = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            final float fE;
            kotlinx.coroutines.p0 p0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f24197k;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) this.f24198l;
                fE = b2.E(p0Var2.getCoroutineContext());
                p0Var = p0Var2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fE = this.f24196j;
                p0Var = (kotlinx.coroutines.p0) this.f24198l;
                ResultKt.throwOnFailure(obj);
            }
            while (kotlinx.coroutines.q0.i(p0Var)) {
                final h2<S> h2Var = this.f24199m;
                Function1 function1 = new Function1() { // from class: z.i2
                    public final Object invoke(Object obj2) {
                        return h2.e.c(h2Var, fE, ((Long) obj2).longValue());
                    }
                };
                this.f24198l = p0Var;
                this.f24196j = fE;
                this.f24197k = 1;
                if (p008k1.g1.c(function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/h2$f", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/Transition\n*L\n1#1,69:1\n1212#2:70\n*E\n"})
    public static final class f implements p008k1.m0 {
        @Override // p008k1.m0
        public void dispose() {
        }
    }

    public h2(t2<S> t2Var, h2<?> h2Var, String str) {
        this.transitionState = t2Var;
        this.parentTransition = h2Var;
        this.label = str;
        this.targetState = androidx.compose.runtime.k0.d(p(), null, 2, null);
        this.segment = androidx.compose.runtime.k0.d(new c(p(), p()), null, 2, null);
        this._playTimeNanos = p008k1.j3.a(0L);
        this.startTimeNanos = p008k1.j3.a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.updateChildrenNeeded = androidx.compose.runtime.k0.d(bool, null, 2, null);
        this._animations = androidx.compose.runtime.d0.f();
        this._transitions = androidx.compose.runtime.d0.f();
        this.isSeeking = androidx.compose.runtime.k0.d(bool, null, 2, null);
        this.totalDurationNanos = androidx.compose.runtime.d0.e(new Function0() { // from class: z.g2
            public final Object invoke() {
                return Long.valueOf(h2.W(this.f24154a));
            }
        });
        t2Var.f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        U(true);
        if (B()) {
            SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i6 = 0; i6 < size; i6++) {
                h2<S>.d<?, ?> dVar = snapshotStateList.get(i6);
                jMax = Math.max(jMax, dVar.t());
                dVar.G(this.lastSeekedTimeNanos);
            }
            U(false);
        }
    }

    private final void R(b<S> bVar) {
        this.segment.setValue(bVar);
    }

    private final void U(boolean z6) {
        this.updateChildrenNeeded.setValue(Boolean.valueOf(z6));
    }

    private final void V(long j6) {
        this._playTimeNanos.y(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long W(h2 h2Var) {
        return h2Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(h2 h2Var) {
        return !Intrinsics.areEqual(h2Var.w(), h2Var.p()) || h2Var.A() || h2Var.y();
    }

    private static final boolean j(p008k1.n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 k(kotlinx.coroutines.p0 p0Var, h2 h2Var, p008k1.n0 n0Var) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new e(h2Var, null), 1, (Object) null);
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(h2 h2Var, Object obj, int i6, Composer composer, int i7) {
        h2Var.h(obj, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private final long m() {
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jMax = Math.max(jMax, snapshotStateList.get(i6).t());
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            jMax = Math.max(jMax, snapshotStateList2.get(i7).m());
        }
        return jMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean y() {
        return ((Boolean) this.updateChildrenNeeded.getValue()).booleanValue();
    }

    private final long z() {
        return this._playTimeNanos.d();
    }

    public final boolean A() {
        return v() != Long.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean B() {
        return ((Boolean) this.isSeeking.getValue()).booleanValue();
    }

    public final void D() {
        G();
        this.transitionState.g();
    }

    public final void E(long frameTimeNanos, float durationScale) {
        if (v() == Long.MIN_VALUE) {
            H(frameTimeNanos);
        }
        long jV = frameTimeNanos - v();
        if (durationScale != 0.0f) {
            jV = MathKt.roundToLong(jV / ((double) durationScale));
        }
        P(jV);
        F(jV, durationScale == 0.0f);
    }

    public final void F(long scaledPlayTimeNanos, boolean scaleToEnd) {
        boolean z6 = true;
        if (v() == Long.MIN_VALUE) {
            H(scaledPlayTimeNanos);
        } else if (!this.transitionState.c()) {
            this.transitionState.e(true);
        }
        U(false);
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            h2<S>.d<?, ?> dVar = snapshotStateList.get(i6);
            if (!dVar.C()) {
                dVar.D(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!dVar.C()) {
                z6 = false;
            }
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            h2<?> h2Var = snapshotStateList2.get(i7);
            if (!Intrinsics.areEqual(h2Var.w(), h2Var.p())) {
                h2Var.F(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!Intrinsics.areEqual(h2Var.w(), h2Var.p())) {
                z6 = false;
            }
        }
        if (z6) {
            G();
        }
    }

    public final void G() {
        S(Long.MIN_VALUE);
        t2<S> t2Var = this.transitionState;
        if (t2Var instanceof a1) {
            ((a1) t2Var).d(w());
        }
        P(0L);
        this.transitionState.e(false);
        SnapshotStateList<h2<?>> snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).G();
        }
    }

    public final void H(long frameTimeNanos) {
        S(frameTimeNanos);
        this.transitionState.e(true);
    }

    public final void I(h2<S>.a<?, ?> deferredAnimation) {
        h2<S>.d<?, ?> dVarF;
        h2<S>.C0316a<?, ?>.a<?, V> c0316aB = deferredAnimation.b();
        if (c0316aB == 0 || (dVarF = c0316aB.f()) == null) {
            return;
        }
        J(dVarF);
    }

    public final void J(h2<S>.d<?, ?> animation) {
        this._animations.remove(animation);
    }

    public final boolean K(h2<?> transition) {
        return this._transitions.remove(transition);
    }

    public final void L(float fraction) {
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).F(fraction);
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            snapshotStateList2.get(i7).L(fraction);
        }
    }

    @JvmName(name = "seek")
    public final void M(S initialState, S targetState, long playTimeNanos) {
        S(Long.MIN_VALUE);
        this.transitionState.e(false);
        if (!B() || !Intrinsics.areEqual(p(), initialState) || !Intrinsics.areEqual(w(), targetState)) {
            if (!Intrinsics.areEqual(p(), initialState)) {
                t2<S> t2Var = this.transitionState;
                if (t2Var instanceof a1) {
                    ((a1) t2Var).d(initialState);
                }
            }
            T(targetState);
            Q(true);
            R(new c(initialState, targetState));
        }
        SnapshotStateList<h2<?>> snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            h2<?> h2Var = snapshotStateList.get(i6);
            Intrinsics.checkNotNull(h2Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (h2Var.B()) {
                h2Var.M(h2Var.p(), h2Var.w(), playTimeNanos);
            }
        }
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList2 = this._animations;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            snapshotStateList2.get(i7).G(playTimeNanos);
        }
        this.lastSeekedTimeNanos = playTimeNanos;
    }

    public final void N(long playTimeNanos) {
        if (v() == Long.MIN_VALUE) {
            S(playTimeNanos);
        }
        P(playTimeNanos);
        U(false);
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).G(playTimeNanos);
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            h2<?> h2Var = snapshotStateList2.get(i7);
            if (!Intrinsics.areEqual(h2Var.w(), h2Var.p())) {
                h2Var.N(playTimeNanos);
            }
        }
    }

    public final void O(j1.b animationState) {
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).L(animationState);
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            snapshotStateList2.get(i7).O(animationState);
        }
    }

    public final void P(long j6) {
        if (this.parentTransition == null) {
            V(j6);
        }
    }

    public final void Q(boolean z6) {
        this.isSeeking.setValue(Boolean.valueOf(z6));
    }

    public final void S(long j6) {
        this.startTimeNanos.y(j6);
    }

    public final void T(S s6) {
        this.targetState.setValue(s6);
    }

    public final void X() {
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).S();
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            snapshotStateList2.get(i7).X();
        }
    }

    public final void Y(S targetState) {
        if (Intrinsics.areEqual(w(), targetState)) {
            return;
        }
        R(new c(w(), targetState));
        if (!Intrinsics.areEqual(p(), w())) {
            this.transitionState.d(w());
        }
        T(targetState);
        if (!A()) {
            U(true);
        }
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).E();
        }
    }

    public final boolean f(h2<S>.d<?, ?> animation) {
        return this._animations.add(animation);
    }

    public final boolean g(h2<?> transition) {
        return this._transitions.add(transition);
    }

    public final void h(final S s6, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1493585151);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(s6) : composerD.R(s6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(this) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1493585151, i7, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1180)");
            }
            if (B()) {
                composerD.v(467781377);
                composerD.t();
            } else {
                composerD.v(466120769);
                Y(s6);
                int i8 = i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                boolean z6 = i8 == 32;
                Object objO = composerD.O();
                if (z6 || objO == Composer.INSTANCE.a()) {
                    objO = androidx.compose.runtime.d0.e(new Function0() { // from class: z.d2
                        public final Object invoke() {
                            return Boolean.valueOf(h2.i(this.f24121a));
                        }
                    });
                    composerD.I(objO);
                }
                if (j((p008k1.n3) objO)) {
                    composerD.v(466528884);
                    Object objO2 = composerD.O();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objO2;
                    boolean zR = composerD.R(p0Var) | (i8 == 32);
                    Object objO3 = composerD.O();
                    if (zR || objO3 == companion.a()) {
                        objO3 = new Function1() { // from class: z.e2
                            public final Object invoke(Object obj) {
                                return h2.k(p0Var, this, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.b(p0Var, this, (Function1) objO3, composerD, i8);
                    composerD.t();
                } else {
                    composerD.v(467771457);
                    composerD.t();
                }
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        p008k1.d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: z.f2
                public final Object invoke(Object obj, Object obj2) {
                    return h2.l(this.f24146a, s6, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void n() {
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).f();
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            snapshotStateList2.get(i7).n();
        }
    }

    public final List<h2<S>.d<?, ?>> o() {
        return this._animations;
    }

    public final S p() {
        return this.transitionState.a();
    }

    public final boolean q() {
        SnapshotStateList<h2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (snapshotStateList.get(i6).getInitialValueState() != null) {
                return true;
            }
        }
        SnapshotStateList<h2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            if (snapshotStateList2.get(i7).q()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getLastSeekedTimeNanos() {
        return this.lastSeekedTimeNanos;
    }

    public final long t() {
        h2<?> h2Var = this.parentTransition;
        return h2Var != null ? h2Var.t() : z();
    }

    public String toString() {
        List<h2<S>.d<?, ?>> listO = o();
        int size = listO.size();
        String str = "Transition animation values: ";
        for (int i6 = 0; i6 < size; i6++) {
            str = str + listO.get(i6) + ", ";
        }
        return str;
    }

    public final b<S> u() {
        return (b) this.segment.getValue();
    }

    public final long v() {
        return this.startTimeNanos.d();
    }

    public final S w() {
        return (S) this.targetState.getValue();
    }

    public final long x() {
        return ((Number) this.totalDurationNanos.getValue()).longValue();
    }

    @PublishedApi
    public h2(t2<S> t2Var, String str) {
        this(t2Var, null, str);
    }

    public h2(S s6, String str) {
        this(new a1(s6), null, str);
    }
}
