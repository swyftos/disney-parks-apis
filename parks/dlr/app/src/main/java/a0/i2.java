package a0;

import androidx.compose.runtime.snapshots.SnapshotStateList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.g4;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004MIECB1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010\u0012J'\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010!\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020\rH\u0007¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u00020\u00192\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u00192\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b(\u0010'J)\u0010+\u001a\u00020\u00192\u0018\u0010*\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u00102\u0018\u0010*\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010!\u001a\u00028\u0000H\u0000¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00102\u0006\u0010!\u001a\u00028\u0000H\u0001¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\rH\u0000¢\u0006\u0004\b3\u0010\u001eJ\u0017\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0014H\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0010H\u0000¢\u0006\u0004\b;\u0010\u0012J\u000f\u0010<\u001a\u00020\u0010H\u0000¢\u0006\u0004\b<\u0010\u0012J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u00102\u0018\u0010@\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030?R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008G¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010>R+\u0010!\u001a\u00028\u00002\u0006\u0010L\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u00100R7\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000R8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010\\\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010Y\u001a\u0004\bZ\u0010\u000f\"\u0004\b[\u0010\u001eR+\u0010^\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010Y\u001a\u0004\b]\u0010\u000f\"\u0004\b\u0001\u0010\u001eR+\u0010c\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00198B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010N\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR,\u0010g\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u00000d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001e\u0010i\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR+\u0010m\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00198G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010N\u001a\u0004\bk\u0010`\"\u0004\bl\u0010bR\"\u0010q\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bn\u0010-\u001a\u0004\bo\u0010\u000f\"\u0004\bp\u0010\u001eR\u001b\u0010t\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010r\u001a\u0004\bs\u0010\u000fR\u0011\u0010v\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bu\u0010PR\u0011\u0010x\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bw\u0010`R$\u0010\"\u001a\u00020\r2\u0006\u0010y\u001a\u00020\r8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010\u000f\"\u0004\b{\u0010\u001eR)\u0010\u007f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030)R\b\u0012\u0004\u0012\u00028\u00000\u00000|8F¢\u0006\u0006\u001a\u0004\b}\u0010~R\u001d\u0010\u0082\u0001\u001a\u00020\u00198FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0081\u0001\u0010\u0012\u001a\u0005\b\u0080\u0001\u0010`¨\u0006\u0084\u0001²\u0006\r\u0010\u0083\u0001\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, d2 = {"La0/i2;", "S", "", "La0/u2;", "transitionState", "parentTransition", "", "label", "<init>", "(La0/u2;La0/i2;Ljava/lang/String;)V", "(La0/u2;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "", "m", "()J", "", "C", "()V", "frameTimeNanos", "", "durationScale", "E", "(JF)V", "scaledPlayTimeNanos", "", "scaleToEnd", "F", "(JZ)V", "H", "(J)V", "D", "G", "targetState", "playTimeNanos", "M", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "transition", "g", "(La0/i2;)Z", "K", "La0/i2$d;", "animation", "f", "(La0/i2$d;)Z", "J", "(La0/i2$d;)V", "Y", "(Ljava/lang/Object;)V", "h", "(Ljava/lang/Object;Ln1/m;I)V", "N", "La0/k1$b;", "animationState", "O", "(La0/k1$b;)V", "fraction", "L", "(F)V", "n", "X", "toString", "()Ljava/lang/String;", "La0/i2$a;", "deferredAnimation", "I", "(La0/i2$a;)V", "a", "La0/u2;", "b", "La0/i2;", "getParentTransition", "()La0/i2;", "c", "Ljava/lang/String;", "r", "<set-?>", "d", "Ln1/b2;", "w", "()Ljava/lang/Object;", "T", "La0/i2$b;", "e", "u", "()La0/i2$b;", "R", "(La0/i2$b;)V", "segment", "Ln1/a2;", "z", "V", "_playTimeNanos", "v", "startTimeNanos", "y", "()Z", "U", "(Z)V", "updateChildrenNeeded", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "i", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_animations", "j", "_transitions", "k", "B", "Q", "isSeeking", "l", "s", "setLastSeekedTimeNanos$animation_core", "lastSeekedTimeNanos", "Ln1/v4;", "x", "totalDurationNanos", "p", "currentState", "A", "isRunning", "value", "t", "P", "", "o", "()Ljava/util/List;", "animations", "q", "getHasInitialValueAnimations$annotations", "hasInitialValueAnimations", "runFrameLoop", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n85#2:2181\n117#2,2:2182\n85#2:2184\n117#2,2:2185\n85#2:2201\n85#2:2332\n79#3:2175\n112#3,2:2176\n79#3:2178\n112#3,2:2179\n103#4:2187\n35#4,5:2188\n104#4:2193\n103#4:2194\n35#4,5:2195\n104#4:2200\n35#4,5:2202\n35#4,5:2207\n35#4,5:2212\n35#4,5:2217\n35#4,5:2222\n35#4,5:2227\n35#4,5:2232\n35#4,5:2237\n35#4,5:2268\n35#4,5:2273\n35#4,5:2278\n35#4,5:2283\n35#4,5:2288\n35#4,5:2293\n35#4,5:2298\n35#4,5:2303\n35#4,5:2308\n35#4,5:2313\n270#4,2:2318\n35#4,5:2320\n272#4:2325\n35#4,5:2326\n1282#5,6:2242\n1282#5,3:2255\n1285#5,3:2259\n1282#5,6:2262\n607#6:2248\n604#6,6:2249\n605#7:2258\n1#8:2331\n66#9,5:2333\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition\n*L\n923#1:2169\n923#1:2170,2\n930#1:2172\n930#1:2173,2\n960#1:2181\n960#1:2182,2\n976#1:2184\n976#1:2185,2\n1003#1:2201\n1187#1:2332\n937#1:2175\n937#1:2176,2\n957#1:2178\n957#1:2179,2\n992#1:2187\n992#1:2188,5\n992#1:2193\n993#1:2194\n993#1:2195,5\n993#1:2200\n1007#1:2202,5\n1008#1:2207,5\n1041#1:2212,5\n1050#1:2217,5\n1088#1:2222,5\n1126#1:2227,5\n1139#1:2232,5\n1173#1:2237,5\n1230#1:2268,5\n1231#1:2273,5\n1246#1:2278,5\n1247#1:2283,5\n1255#1:2288,5\n1256#1:2293,5\n1261#1:2298,5\n1262#1:2303,5\n1272#1:2308,5\n1273#1:2313,5\n1277#1:2318,2\n1277#1:2320,5\n1277#1:2325\n1286#1:2326,5\n1187#1:2242,6\n1195#1:2255,3\n1195#1:2259,3\n1196#1:2262,6\n1195#1:2248\n1195#1:2249,6\n1195#1:2258\n1212#1:2333,5\n*E\n"})
public final class i2<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u2<S> transitionState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final i2<?> parentTransition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final String label;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 targetState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 segment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.a2 _playTimeNanos;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.a2 startTimeNanos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 updateChildrenNeeded;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final SnapshotStateList<i2<S>.d<?, ?>> _animations;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final SnapshotStateList<i2<?>> _transitions;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 isSeeking;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lastSeekedTimeNanos;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v4 totalDurationNanos;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u0015B%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142#\u0010\u000f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b¢\u0006\u0002\b\u000e2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R{\u0010(\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"2.\u0010#\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010&\"\u0004\b$\u0010'¨\u0006)"}, d2 = {"La0/i2$a;", "T", "La0/s;", "V", "", "La0/w2;", "typeConverter", "", "label", "<init>", "(La0/i2;La0/w2;Ljava/lang/String;)V", "Lkotlin/Function1;", "La0/i2$b;", "La0/h0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "Ln1/v4;", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ln1/v4;", "", "d", "()V", "La0/w2;", "getTypeConverter", "()La0/w2;", "b", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "La0/i2$a$a;", "La0/i2;", "<set-?>", "c", "Ln1/b2;", "()La0/i2$a$a;", "(La0/i2$a$a;)V", "data", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$DeferredAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$DeferredAnimation\n*L\n1626#1:2169\n1626#1:2170,2\n*E\n"})
    public final class a<T, V extends s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final w2<T, V> typeConverter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final String label;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.b2 data = q4.d(null, null, 2, null);

        /* JADX INFO: renamed from: a0.i2$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004Bm\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0015\u0010\u0016R-\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR?\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R=\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0014\u0010&\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"La0/i2$a$a;", "T", "La0/s;", "V", "Ln1/v4;", "La0/i2$d;", "La0/i2;", "animation", "Lkotlin/Function1;", "La0/i2$b;", "La0/h0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "<init>", "(La0/i2$a;La0/i2$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "segment", "", "A", "(La0/i2$b;)V", "a", "La0/i2$d;", "k", "()La0/i2$d;", "b", "Lkotlin/jvm/functions/Function1;", "s", "()Lkotlin/jvm/functions/Function1;", "z", "(Lkotlin/jvm/functions/Function1;)V", "c", "q", "v", "getValue", "()Ljava/lang/Object;", "value", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public final class C0002a<T, V extends s> implements v4<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            @NotNull
            private final i2<S>.d<T, V> animation;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            @NotNull
            private Function1<? super b<S>, ? extends h0<T>> transitionSpec;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            @NotNull
            private Function1<? super S, ? extends T> targetValueByState;

            public C0002a(@NotNull i2<S>.d<T, V> dVar, @NotNull Function1<? super b<S>, ? extends h0<T>> function1, Function1<? super S, ? extends T> function2) {
                this.animation = dVar;
                this.transitionSpec = function1;
                this.targetValueByState = function2;
            }

            public final void A(@NotNull b<S> segment) {
                Object objInvoke = this.targetValueByState.invoke(segment.c());
                if (!i2.this.B()) {
                    this.animation.T((T) objInvoke, (h0) this.transitionSpec.invoke(segment));
                } else {
                    this.animation.R((T) this.targetValueByState.invoke(segment.d()), (T) objInvoke, (h0) this.transitionSpec.invoke(segment));
                }
            }

            @Override // p008n1.v4
            public T getValue() {
                A(i2.this.u());
                return this.animation.getValue();
            }

            @NotNull
            public final i2<S>.d<T, V> k() {
                return this.animation;
            }

            @NotNull
            public final Function1<S, T> q() {
                return this.targetValueByState;
            }

            @NotNull
            public final Function1<b<S>, h0<T>> s() {
                return this.transitionSpec;
            }

            public final void v(@NotNull Function1<? super S, ? extends T> function1) {
                this.targetValueByState = function1;
            }

            public final void z(@NotNull Function1<? super b<S>, ? extends h0<T>> function1) {
                this.transitionSpec = function1;
            }
        }

        public a(@NotNull w2<T, V> w2Var, String str) {
            this.typeConverter = w2Var;
            this.label = str;
        }

        @NotNull
        public final v4<T> a(@NotNull Function1<? super b<S>, ? extends h0<T>> transitionSpec, @NotNull Function1<? super S, ? extends T> targetValueByState) {
            i2<S>.C0002a<T, V>.a<T, V> c0002aB = b();
            if (c0002aB == null) {
                i2<S> i2Var = i2.this;
                c0002aB = new C0002a<>(i2Var.new d(targetValueByState.invoke(i2Var.p()), n.i(this.typeConverter, targetValueByState.invoke(i2.this.p())), this.typeConverter, this.label), transitionSpec, targetValueByState);
                i2<S> i2Var2 = i2.this;
                c(c0002aB);
                i2Var2.f(c0002aB.k());
            }
            i2<S> i2Var3 = i2.this;
            c0002aB.v(targetValueByState);
            c0002aB.z(transitionSpec);
            c0002aB.A(i2Var3.u());
            return c0002aB;
        }

        @Nullable
        public final i2<S>.C0002a<T, V>.a<T, V> b() {
            return (C0002a) this.data.getValue();
        }

        public final void c(@Nullable i2<S>.C0002a<T, V>.a<T, V> c0002a) {
            this.data.setValue(c0002a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void d() {
            i2<S>.C0002a<T, V>.a<T, V> c0002aB = b();
            if (c0002aB != null) {
                i2<S> i2Var = i2.this;
                c0002aB.k().R(c0002aB.q().invoke(i2Var.u().d()), c0002aB.q().invoke(i2Var.u().c()), (h0) c0002aB.s().invoke(i2Var.u()));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"La0/i2$b;", "S", "", "targetState", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "d", "()Ljava/lang/Object;", "initialState", "c", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b<S> {
        default boolean b(S s5, S s6) {
            return Intrinsics.areEqual(s5, d()) && Intrinsics.areEqual(s6, c());
        }

        S c();

        S d();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"La0/i2$c;", "S", "La0/i2$b;", "initialState", "targetState", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "b", "c", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c<S> implements b<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final S initialState;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final S targetState;

        public c(S s5, S s6) {
            this.initialState = s5;
            this.targetState = s6;
        }

        @Override // a0.i2.b
        public S c() {
            return this.targetState;
        }

        @Override // a0.i2.b
        public S d() {
            return this.initialState;
        }

        public boolean equals(@Nullable Object other) {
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

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010\u001aJ\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J%\u0010\u0001\u001a\u00020\u000f2\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b\u0001\u0010*J-\u0010+\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b+\u0010,R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010&R+\u0010'\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R7\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(2\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u00010(8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00106\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CRC\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010#R$\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR+\u0010Y\u001a\u00020\r2\u0006\u00104\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bT\u00106\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR+\u0010_\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010\u001fR\u0016\u0010a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010`R+\u0010e\u001a\u00028\u00012\u0006\u00104\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bb\u00106\u001a\u0004\bc\u00108\"\u0004\bd\u0010:R\u0016\u0010h\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR+\u0010n\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010\u0018R\u0016\u0010p\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010`R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006t"}, d2 = {"La0/i2$d;", "T", "La0/s;", "V", "Ln1/v4;", "initialValue", "initialVelocityVector", "La0/w2;", "typeConverter", "", "label", "<init>", "(La0/i2;Ljava/lang/Object;La0/s;La0/w2;Ljava/lang/String;)V", "", "isInterrupted", "", "P", "(Ljava/lang/Object;Z)V", "", "playTimeNanos", "scaleToEnd", "D", "(JZ)V", "G", "(J)V", "S", "()V", "E", "", "fraction", "F", "(F)V", "La0/k1$b;", "animationState", "L", "(La0/k1$b;)V", "k", "toString", "()Ljava/lang/String;", "targetValue", "La0/h0;", "animationSpec", "(Ljava/lang/Object;La0/h0;)V", "R", "(Ljava/lang/Object;Ljava/lang/Object;La0/h0;)V", "a", "La0/w2;", "getTypeConverter", "()La0/w2;", "b", "Ljava/lang/String;", "getLabel", "<set-?>", "c", "Ln1/b2;", "B", "()Ljava/lang/Object;", "N", "(Ljava/lang/Object;)V", "La0/o1;", "d", "La0/o1;", "defaultSpring", "e", "s", "()La0/h0;", "I", "(La0/h0;)V", "La0/d2;", "f", "q", "()La0/d2;", "H", "(La0/d2;)V", "animation", "g", "La0/k1$b;", "z", "()La0/k1$b;", "setInitialValueState$animation_core", "initialValueState", "h", "La0/d2;", "initialValueAnimation", "i", "C", "()Z", "K", "(Z)V", "isFinished", "j", "Ln1/y1;", "A", "()F", "M", "resetSnapValue", "Z", "useOnlyInitialValue", "l", "getValue", "O", "value", "m", "La0/s;", "velocityVector", "n", "Ln1/a2;", "v", "()J", "J", "durationNanos", "o", "isSeeking", "p", "La0/h0;", "interruptionSpec", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,2168:1\n85#2:2169\n117#2,2:2170\n85#2:2172\n117#2,2:2173\n85#2:2175\n117#2,2:2176\n85#2:2178\n117#2,2:2179\n85#2:2184\n117#2,2:2185\n81#3:2181\n114#3,2:2182\n79#4:2187\n112#4,2:2188\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n*L\n1310#1:2169\n1310#1:2170,2\n1318#1:2172\n1318#1:2173,2\n1326#1:2175\n1326#1:2176,2\n1340#1:2178\n1340#1:2179,2\n1353#1:2184\n1353#1:2185,2\n1341#1:2181\n1341#1:2182,2\n1357#1:2187\n1357#1:2188,2\n*E\n"})
    public final class d<T, V extends s> implements v4<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final w2<T, V> typeConverter;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final String label;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.b2 targetValue;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final o1<T> defaultSpring;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.b2 animationSpec;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.b2 animation;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private k1.b initialValueState;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private d2<T, V> initialValueAnimation;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.b2 isFinished;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.y1 resetSnapValue;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private boolean useOnlyInitialValue;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.b2 value;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private V velocityVector;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final p008n1.a2 durationNanos;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private boolean isSeeking;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final h0<T> interruptionSpec;

        public d(@NotNull T t5, @NotNull V v5, @NotNull w2<T, V> w2Var, String str) {
            Object objInvoke;
            this.typeConverter = w2Var;
            this.label = str;
            this.targetValue = q4.d(t5, null, 2, null);
            o1<T> o1VarJ = l.j(0.0f, 0.0f, null, 7, null);
            this.defaultSpring = o1VarJ;
            this.animationSpec = q4.d(o1VarJ, null, 2, null);
            this.animation = q4.d(new d2(s(), w2Var, t5, B(), v5), null, 2, null);
            this.isFinished = q4.d(Boolean.TRUE, null, 2, null);
            this.resetSnapValue = p008n1.r2.a(-1.0f);
            this.value = q4.d(t5, null, 2, null);
            this.velocityVector = v5;
            this.durationNanos = g4.a(q().getDurationNanos());
            Float f6 = e4.h().get(w2Var);
            if (f6 != null) {
                float fFloatValue = f6.floatValue();
                s sVar = (s) w2Var.a().invoke(t5);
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

        private final void H(d2<T, V> d2Var) {
            this.animation.setValue(d2Var);
        }

        private final void I(h0<T> h0Var) {
            this.animationSpec.setValue(h0Var);
        }

        private final void N(T t5) {
            this.targetValue.setValue(t5);
        }

        private final void P(T initialValue, boolean isInterrupted) {
            d2<T, V> d2Var = this.initialValueAnimation;
            if (Intrinsics.areEqual(d2Var != null ? d2Var.f() : null, B())) {
                H(new d2<>(this.interruptionSpec, this.typeConverter, initialValue, initialValue, t.g(this.velocityVector)));
                this.useOnlyInitialValue = true;
                J(q().getDurationNanos());
                return;
            }
            k kVarS = (!isInterrupted || this.isSeeking || (s() instanceof o1)) ? s() : this.interruptionSpec;
            if (i2.this.t() > 0) {
                kVarS = l.c(kVarS, i2.this.t());
            }
            H(new d2<>(kVarS, this.typeConverter, initialValue, B(), this.velocityVector));
            J(q().getDurationNanos());
            this.useOnlyInitialValue = false;
            i2.this.C();
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void Q(d dVar, Object obj, boolean z5, int i6, Object obj2) {
            if ((i6 & 1) != 0) {
                obj = dVar.getValue();
            }
            if ((i6 & 2) != 0) {
                z5 = false;
            }
            dVar.P(obj, z5);
        }

        public final float A() {
            return this.resetSnapValue.a();
        }

        public final boolean C() {
            return ((Boolean) this.isFinished.getValue()).booleanValue();
        }

        public final void D(long playTimeNanos, boolean scaleToEnd) {
            if (scaleToEnd) {
                playTimeNanos = q().getDurationNanos();
            }
            O(q().e(playTimeNanos));
            this.velocityVector = (V) q().g(playTimeNanos);
            if (q().b(playTimeNanos)) {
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
            d2<T, V> d2Var = this.initialValueAnimation;
            if (d2Var != null) {
                q().j(d2Var.f());
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
            Object objI = fraction == -4.0f ? q().i() : q().f();
            q().j(objI);
            q().k(objI);
            O(objI);
            J(q().getDurationNanos());
        }

        public final void G(long playTimeNanos) {
            if (A() == -1.0f) {
                this.isSeeking = true;
                if (Intrinsics.areEqual(q().f(), q().i())) {
                    O(q().f());
                } else {
                    O(q().e(playTimeNanos));
                    this.velocityVector = (V) q().g(playTimeNanos);
                }
            }
        }

        public final void J(long j6) {
            this.durationNanos.x(j6);
        }

        public final void K(boolean z5) {
            this.isFinished.setValue(Boolean.valueOf(z5));
        }

        public final void L(@NotNull k1.b animationState) {
            if (!Intrinsics.areEqual(q().f(), q().i())) {
                this.initialValueAnimation = q();
                this.initialValueState = animationState;
            }
            H(new d2<>(this.interruptionSpec, this.typeConverter, getValue(), getValue(), t.g(this.velocityVector)));
            J(q().getDurationNanos());
            this.useOnlyInitialValue = true;
        }

        public final void M(float f6) {
            this.resetSnapValue.n(f6);
        }

        public void O(T t5) {
            this.value.setValue(t5);
        }

        public final void R(T initialValue, T targetValue, @NotNull h0<T> animationSpec) {
            N(targetValue);
            I(animationSpec);
            if (Intrinsics.areEqual(q().i(), initialValue) && Intrinsics.areEqual(q().f(), targetValue)) {
                return;
            }
            Q(this, initialValue, false, 2, null);
        }

        public final void S() {
            d2<T, V> d2Var;
            k1.b bVar = this.initialValueState;
            if (bVar == null || (d2Var = this.initialValueAnimation) == null) {
                return;
            }
            long jRoundToLong = MathKt.roundToLong(bVar.getDurationNanos() * ((double) bVar.getValue()));
            T tE = d2Var.e(jRoundToLong);
            if (this.useOnlyInitialValue) {
                q().k(tE);
            }
            q().j(tE);
            J(q().getDurationNanos());
            if (A() == -2.0f || this.useOnlyInitialValue) {
                O(tE);
            } else {
                G(i2.this.t());
            }
            if (jRoundToLong < bVar.getDurationNanos()) {
                bVar.k(false);
            } else {
                this.initialValueState = null;
                this.initialValueAnimation = null;
            }
        }

        public final void T(T targetValue, @NotNull h0<T> animationSpec) {
            if (this.useOnlyInitialValue) {
                d2<T, V> d2Var = this.initialValueAnimation;
                if (Intrinsics.areEqual(targetValue, d2Var != null ? d2Var.f() : null)) {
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
                O(q().e((long) (q().getDurationNanos() * A())));
            } else if (A() == -3.0f) {
                O(targetValue);
            }
            this.useOnlyInitialValue = false;
            M(-1.0f);
        }

        @Override // p008n1.v4
        public T getValue() {
            return this.value.getValue();
        }

        public final void k() {
            this.initialValueAnimation = null;
            this.initialValueState = null;
            this.useOnlyInitialValue = false;
        }

        @NotNull
        public final d2<T, V> q() {
            return (d2) this.animation.getValue();
        }

        @NotNull
        public final h0<T> s() {
            return (h0) this.animationSpec.getValue();
        }

        @NotNull
        public String toString() {
            return "current value: " + getValue() + ", target: " + B() + ", spec: " + s();
        }

        public final long v() {
            return this.durationNanos.d();
        }

        @Nullable
        /* JADX INFO: renamed from: z, reason: from getter */
        public final k1.b getInitialValueState() {
            return this.initialValueState;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", f = "Transition.kt", i = {0, 0}, l = {1202}, m = "invokeSuspend", n = {"$this$launch", "durationScale"}, s = {"L$0", "F$0"})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f181o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f182p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f183q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ i2<S> f184r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(i2<S> i2Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f184r = i2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(i2 i2Var, float f6, long j6) {
            if (!i2Var.B()) {
                i2Var.E(j6, f6);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f184r, continuation);
            eVar.f183q = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            final float fE;
            kotlinx.coroutines.p0 p0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f182p;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) this.f183q;
                fE = c2.E(p0Var2.getCoroutineContext());
                p0Var = p0Var2;
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fE = this.f181o;
                p0Var = (kotlinx.coroutines.p0) this.f183q;
                ResultKt.throwOnFailure(obj);
            }
            while (kotlinx.coroutines.q0.i(p0Var)) {
                final i2<S> i2Var = this.f184r;
                Function1 function1 = new Function1() { // from class: a0.j2
                    public final Object invoke(Object obj2) {
                        return i2.e.c(i2Var, fE, ((Long) obj2).longValue());
                    }
                };
                this.f183q = p0Var;
                this.f181o = fE;
                this.f182p = 1;
                if (p008n1.t1.c(function1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/i2$f", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/Transition\n*L\n1#1,69:1\n1212#2:70\n*E\n"})
    public static final class f implements p008n1.v0 {
        @Override // p008n1.v0
        public void dispose() {
        }
    }

    public i2(@NotNull u2<S> u2Var, @Nullable i2<?> i2Var, @Nullable String str) {
        this.transitionState = u2Var;
        this.parentTransition = i2Var;
        this.label = str;
        this.targetState = q4.d(p(), null, 2, null);
        this.segment = q4.d(new c(p(), p()), null, 2, null);
        this._playTimeNanos = g4.a(0L);
        this.startTimeNanos = g4.a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.updateChildrenNeeded = q4.d(bool, null, 2, null);
        this._animations = j4.f();
        this._transitions = j4.f();
        this.isSeeking = q4.d(bool, null, 2, null);
        this.totalDurationNanos = j4.d(new Function0() { // from class: a0.h2
            public final Object invoke() {
                return Long.valueOf(i2.W(this.f137a));
            }
        });
        u2Var.f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        U(true);
        if (B()) {
            SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i6 = 0; i6 < size; i6++) {
                i2<S>.d<?, ?> dVar = snapshotStateList.get(i6);
                jMax = Math.max(jMax, dVar.v());
                dVar.G(this.lastSeekedTimeNanos);
            }
            U(false);
        }
    }

    private final void R(b<S> bVar) {
        this.segment.setValue(bVar);
    }

    private final void U(boolean z5) {
        this.updateChildrenNeeded.setValue(Boolean.valueOf(z5));
    }

    private final void V(long j6) {
        this._playTimeNanos.x(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long W(i2 i2Var) {
        return i2Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(i2 i2Var) {
        return !Intrinsics.areEqual(i2Var.w(), i2Var.p()) || i2Var.A() || i2Var.y();
    }

    private static final boolean j(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 k(kotlinx.coroutines.p0 p0Var, i2 i2Var, p008n1.w0 w0Var) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new e(i2Var, null), 1, (Object) null);
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(i2 i2Var, Object obj, int i6, p008n1.m mVar, int i7) {
        i2Var.h(obj, mVar, p008n1.b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private final long m() {
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jMax = Math.max(jMax, snapshotStateList.get(i6).v());
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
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
        boolean z5 = true;
        if (v() == Long.MIN_VALUE) {
            H(scaledPlayTimeNanos);
        } else if (!this.transitionState.c()) {
            this.transitionState.e(true);
        }
        U(false);
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            i2<S>.d<?, ?> dVar = snapshotStateList.get(i6);
            if (!dVar.C()) {
                dVar.D(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!dVar.C()) {
                z5 = false;
            }
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            i2<?> i2Var = snapshotStateList2.get(i7);
            if (!Intrinsics.areEqual(i2Var.w(), i2Var.p())) {
                i2Var.F(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!Intrinsics.areEqual(i2Var.w(), i2Var.p())) {
                z5 = false;
            }
        }
        if (z5) {
            G();
        }
    }

    public final void G() {
        S(Long.MIN_VALUE);
        u2<S> u2Var = this.transitionState;
        if (u2Var instanceof a1) {
            ((a1) u2Var).d(w());
        }
        P(0L);
        this.transitionState.e(false);
        SnapshotStateList<i2<?>> snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).G();
        }
    }

    public final void H(long frameTimeNanos) {
        S(frameTimeNanos);
        this.transitionState.e(true);
    }

    public final void I(@NotNull i2<S>.a<?, ?> deferredAnimation) {
        i2<S>.d<?, ?> dVarK;
        i2<S>.C0002a<?, ?>.a<?, V> c0002aB = deferredAnimation.b();
        if (c0002aB == 0 || (dVarK = c0002aB.k()) == null) {
            return;
        }
        J(dVarK);
    }

    public final void J(@NotNull i2<S>.d<?, ?> animation) {
        this._animations.remove(animation);
    }

    public final boolean K(@NotNull i2<?> transition) {
        return this._transitions.remove(transition);
    }

    public final void L(float fraction) {
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).F(fraction);
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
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
                u2<S> u2Var = this.transitionState;
                if (u2Var instanceof a1) {
                    ((a1) u2Var).d(initialState);
                }
            }
            T(targetState);
            Q(true);
            R(new c(initialState, targetState));
        }
        SnapshotStateList<i2<?>> snapshotStateList = this._transitions;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            i2<?> i2Var = snapshotStateList.get(i6);
            Intrinsics.checkNotNull(i2Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (i2Var.B()) {
                i2Var.M(i2Var.p(), i2Var.w(), playTimeNanos);
            }
        }
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList2 = this._animations;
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
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).G(playTimeNanos);
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            i2<?> i2Var = snapshotStateList2.get(i7);
            if (!Intrinsics.areEqual(i2Var.w(), i2Var.p())) {
                i2Var.N(playTimeNanos);
            }
        }
    }

    public final void O(@NotNull k1.b animationState) {
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).L(animationState);
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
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

    public final void Q(boolean z5) {
        this.isSeeking.setValue(Boolean.valueOf(z5));
    }

    public final void S(long j6) {
        this.startTimeNanos.x(j6);
    }

    public final void T(S s5) {
        this.targetState.setValue(s5);
    }

    public final void X() {
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).S();
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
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
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).E();
        }
    }

    public final boolean f(@NotNull i2<S>.d<?, ?> animation) {
        return this._animations.add(animation);
    }

    public final boolean g(@NotNull i2<?> transition) {
        return this._transitions.add(transition);
    }

    public final void h(final S s5, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1493585151);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(s5) : mVarA.P(s5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(this) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1493585151, i7, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1180)");
            }
            if (B()) {
                mVarA.s(467781377);
                mVarA.q();
            } else {
                mVarA.s(466120769);
                Y(s5);
                int i8 = i7 & 112;
                boolean z5 = i8 == 32;
                Object objN = mVarA.N();
                if (z5 || objN == p008n1.m.INSTANCE.a()) {
                    objN = j4.d(new Function0() { // from class: a0.e2
                        public final Object invoke() {
                            return Boolean.valueOf(i2.i(this.f124a));
                        }
                    });
                    mVarA.G(objN);
                }
                if (j((v4) objN)) {
                    mVarA.s(466528884);
                    Object objN2 = mVarA.N();
                    p008n1.m.Companion companion = p008n1.m.INSTANCE;
                    if (objN2 == companion.a()) {
                        objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                        mVarA.G(objN2);
                    }
                    final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN2;
                    boolean zP = mVarA.P(p0Var) | (i8 == 32);
                    Object objN3 = mVarA.N();
                    if (zP || objN3 == companion.a()) {
                        objN3 = new Function1() { // from class: a0.f2
                            public final Object invoke(Object obj) {
                                return i2.k(p0Var, this, (p008n1.w0) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    p008n1.Function0.b(p0Var, this, (Function1) objN3, mVarA, i8);
                    mVarA.q();
                } else {
                    mVarA.s(467771457);
                    mVarA.q();
                }
                mVarA.q();
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        p008n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: a0.g2
                public final Object invoke(Object obj, Object obj2) {
                    return i2.l(this.f133a, s5, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void n() {
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            snapshotStateList.get(i6).k();
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            snapshotStateList2.get(i7).n();
        }
    }

    @NotNull
    public final List<i2<S>.d<?, ?>> o() {
        return this._animations;
    }

    public final S p() {
        return this.transitionState.a();
    }

    public final boolean q() {
        SnapshotStateList<i2<S>.d<?, ?>> snapshotStateList = this._animations;
        int size = snapshotStateList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (snapshotStateList.get(i6).getInitialValueState() != null) {
                return true;
            }
        }
        SnapshotStateList<i2<?>> snapshotStateList2 = this._transitions;
        int size2 = snapshotStateList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            if (snapshotStateList2.get(i7).q()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getLastSeekedTimeNanos() {
        return this.lastSeekedTimeNanos;
    }

    public final long t() {
        i2<?> i2Var = this.parentTransition;
        return i2Var != null ? i2Var.t() : z();
    }

    @NotNull
    public String toString() {
        List<i2<S>.d<?, ?>> listO = o();
        int size = listO.size();
        String str = "Transition animation values: ";
        for (int i6 = 0; i6 < size; i6++) {
            str = str + listO.get(i6) + ", ";
        }
        return str;
    }

    @NotNull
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
    public i2(@NotNull u2<S> u2Var, @Nullable String str) {
        this(u2Var, null, str);
    }

    public i2(S s5, @Nullable String str) {
        this(new a1(s5), null, str);
    }
}
