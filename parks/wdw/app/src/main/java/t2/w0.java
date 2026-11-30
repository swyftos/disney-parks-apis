package t2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.j3;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001(B=\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J?\u0010\u001a\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001a\u0010\rJ'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J?\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2'\u0010%\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#\u0012\u0006\u0012\u0004\u0018\u00010\u00050!¢\u0006\u0002\b$H\u0096@¢\u0006\u0004\b&\u0010'R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\"\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R9\u0010/\u001a%\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120#\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010!¢\u0006\u0002\b$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010>\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030;R\u00020\u00000:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u00060\u0005j\u0002`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010)R\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030;R\u00020\u00000:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010=R\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00108R\u0016\u0010H\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010\u000b\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0014\u0010W\u001a\u00020T8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010XR\u0014\u0010\\\u001a\u00020Z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010X¨\u0006]"}, d2 = {"Lt2/w0;", "Landroidx/compose/ui/e$c;", "Lt2/v0;", "Lt2/j0;", "Lx3/d;", "", "key1", "key2", "", "keys", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "pointerInputEventHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "", "R2", "(Lt2/o;Lt2/q;)V", "w2", "()V", "E", "e2", "x1", "T2", "Lx3/r;", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "t0", "R", "Lkotlin/Function2;", "Lt2/c;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "c1", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "b", "c", "[Ljava/lang/Object;", "d", "Lkotlin/jvm/functions/Function2;", "_deprecatedPointerInputHandler", "e", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "_pointerInputEventHandler", "Lkotlinx/coroutines/f2;", "f", "Lkotlinx/coroutines/f2;", "pointerInputJob", "g", "Lt2/o;", "currentEvent", "Lp1/c;", "Lt2/w0$a;", "h", "Lp1/c;", "pointerHandlers", "Landroidx/compose/ui/platform/SynchronizedObject;", "i", "pointerHandlersLock", "j", "dispatchingPointerHandlers", "k", "lastPointerEvent", "l", "J", "boundsSize", "value", "S2", "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "setPointerInputEventHandler", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "", "getDensity", "()F", "density", "Q1", "fontScale", "Landroidx/compose/ui/platform/j3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/j3;", "viewConfiguration", "()J", "size", "Lh2/k;", "o1", "extendedTouchPadding", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n682#1:958\n683#1,4:961\n687#1:973\n690#1,3:982\n1107#2:919\n1085#2,2:920\n1107#2:923\n1085#2,2:924\n26#3:922\n32#3:940\n32#3:959\n32#3:1016\n57#4:926\n61#4:931\n60#5:927\n85#5:930\n70#5:932\n90#5:935\n53#5,3:937\n22#6:928\n22#6:933\n54#7:929\n59#7:934\n33#8:936\n144#9:941\n424#9,8:942\n448#9,8:950\n144#9:960\n424#9,8:965\n448#9,8:974\n643#9,2:1017\n88#10:985\n35#10,5:986\n89#10:991\n88#10:992\n35#10,5:993\n89#10:998\n440#10,2:999\n35#10,3:1001\n39#10:1005\n442#10:1006\n1#11:1004\n318#12,9:1007\n327#12,2:1019\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n*L\n699#1:958\n699#1:961,4\n699#1:973\n699#1:982,3\n550#1:919\n550#1:920,2\n560#1:923\n560#1:924,2\n552#1:922\n682#1:940\n699#1:959\n773#1:1016\n580#1:926\n581#1:931\n580#1:927\n580#1:930\n581#1:932\n581#1:935\n582#1:937,3\n580#1:928\n581#1:933\n580#1:929\n581#1:934\n582#1:936\n682#1:941\n686#1:942,8\n687#1:950,8\n699#1:960\n699#1:965,8\n699#1:974,8\n774#1:1017,2\n729#1:985\n729#1:986,5\n729#1:991\n739#1:992\n739#1:993,5\n739#1:998\n743#1:999,2\n743#1:1001,3\n743#1:1005\n743#1:1006\n743#1:1004\n771#1:1007,9\n771#1:1019,2\n*E\n"})
public final class w0 extends androidx.compose.ui.e.c implements v0, j0, x3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object key1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object key2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object[] keys;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<? super j0, ? super Continuation<? super Unit>, ? extends Object> _deprecatedPointerInputHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private PointerInputEventHandler _pointerInputEventHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 pointerInputJob;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o currentEvent = t0.f21166a;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<a<?>> pointerHandlers;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object pointerHandlersLock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<a<?>> dispatchingPointerHandlers;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private o lastPointerEvent;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long boundsSize;

    @Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010 \u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2'\u0010\u001f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c¢\u0006\u0002\b\u001eH\u0096@¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2'\u0010\u001f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c¢\u0006\u0002\b\u001eH\u0096@¢\u0006\u0004\b\"\u0010!J\u0014\u0010%\u001a\u00020$*\u00020#H\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010(\u001a\u00020$*\u00020'H\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010+\u001a\u00020**\u00020#H\u0097\u0001¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\u00020**\u00020'H\u0097\u0001¢\u0006\u0004\b-\u0010.J\u0014\u0010/\u001a\u00020#*\u00020*H\u0097\u0001¢\u0006\u0004\b/\u00100J\u0014\u00101\u001a\u00020#*\u00020$H\u0097\u0001¢\u0006\u0004\b1\u0010&J\u0014\u00102\u001a\u00020#*\u00020'H\u0097\u0001¢\u0006\u0004\b2\u0010)J\u0014\u00103\u001a\u00020'*\u00020$H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u00020'*\u00020#H\u0097\u0001¢\u0006\u0004\b5\u00104J\u0014\u00108\u001a\u000207*\u000206H\u0097\u0001¢\u0006\u0004\b8\u00109J\u0014\u0010:\u001a\u000206*\u000207H\u0097\u0001¢\u0006\u0004\b:\u00109R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010I\u001a\u00020D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010V\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010OR\u0014\u0010Y\u001a\u00020$8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020$8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010X¨\u0006\\"}, d2 = {"Lt2/w0$a;", "R", "Lt2/c;", "Lx3/d;", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(Lt2/w0;Lkotlin/coroutines/Continuation;)V", "Lt2/o;", NotificationCompat.CATEGORY_EVENT, "Lt2/q;", "pass", "", "M", "(Lt2/o;Lt2/q;)V", "", "cause", "L", "(Ljava/lang/Throwable;)V", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "W1", "(Lt2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "", "timeMillis", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "e1", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f0", "Lx3/h;", "", "T1", "(F)F", "Lx3/v;", "v1", "(J)F", "", "r1", "(F)I", "Y1", "(J)I", "v0", "(I)F", "w0", "P", "V", "(F)J", "X0", "Lx3/k;", "Lh2/k;", "K0", "(J)J", "O", "b", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/n;", "c", "Lkotlinx/coroutines/n;", "pointerAwaiter", "d", "Lt2/q;", "awaitPass", "Lkotlin/coroutines/CoroutineContext;", "e", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "A1", "()Lt2/o;", "currentEvent", "Lx3/r;", "a", "()J", "size", "Landroidx/compose/ui/platform/j3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/j3;", "viewConfiguration", "o1", "extendedTouchPadding", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n32#2:919\n648#3,2:920\n318#4,11:922\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n*L\n845#1:919\n845#1:920,2\n850#1:922,11\n*E\n"})
    private final class a<R> implements t2.c, x3.d, Continuation<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ w0 f21188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final Continuation<R> completion;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private kotlinx.coroutines.n<? super o> pointerAwaiter;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private q awaitPass = q.Main;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final CoroutineContext context = EmptyCoroutineContext.INSTANCE;

        /* JADX INFO: renamed from: t2.w0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {0}, l = {890}, m = "withTimeout", n = {"job"}, s = {"L$0"})
        static final class C0268a<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f21194o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f21195p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ a<R> f21196q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f21197r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0268a(a<R> aVar, Continuation<? super C0268a> continuation) {
                super(continuation);
                this.f21196q = aVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f21195p = obj;
                this.f21197r |= androidx.customview.widget.a.INVALID_ID;
                return this.f21196q.f0(0L, null, this);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {882, 883}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f21198o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ long f21199p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ a<R> f21200q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(long j6, a<R> aVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f21199p = j6;
                this.f21200q = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f21199p, this.f21200q, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (kotlinx.coroutines.z0.b(8, r8) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.f21198o
                    r2 = 8
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r4) goto L14
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L38
                L14:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1c:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L2f
                L20:
                    kotlin.ResultKt.throwOnFailure(r9)
                    long r6 = r8.f21199p
                    long r6 = r6 - r2
                    r8.f21198o = r5
                    java.lang.Object r9 = kotlinx.coroutines.z0.b(r6, r8)
                    if (r9 != r0) goto L2f
                    goto L37
                L2f:
                    r8.f21198o = r4
                    java.lang.Object r9 = kotlinx.coroutines.z0.b(r2, r8)
                    if (r9 != r0) goto L38
                L37:
                    return r0
                L38:
                    t2.w0$a<R> r9 = r8.f21200q
                    kotlinx.coroutines.n r9 = t2.w0.a.g(r9)
                    if (r9 == 0) goto L54
                    kotlin.Result$Companion r0 = kotlin.Result.Companion
                    t2.r r0 = new t2.r
                    long r1 = r8.f21199p
                    r0.<init>(r1)
                    java.lang.Object r8 = kotlin.ResultKt.createFailure(r0)
                    java.lang.Object r8 = kotlin.Result.constructor-impl(r8)
                    r9.resumeWith(r8)
                L54:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: t2.w0.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {}, l = {860}, m = "withTimeoutOrNull", n = {}, s = {})
        static final class c<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            /* synthetic */ Object f21201o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ a<R> f21202p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            int f21203q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(a<R> aVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f21202p = aVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f21201o = obj;
                this.f21203q |= androidx.customview.widget.a.INVALID_ID;
                return this.f21202p.e1(0L, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super R> continuation) {
            this.f21188a = w0.this;
            this.completion = continuation;
        }

        @Override // t2.c
        @NotNull
        public o A1() {
            return w0.this.currentEvent;
        }

        @Override // x3.d
        public long K0(long j6) {
            return this.f21188a.K0(j6);
        }

        public final void L(@Nullable Throwable cause) {
            kotlinx.coroutines.n<? super o> nVar = this.pointerAwaiter;
            if (nVar != null) {
                nVar.cancel(cause);
            }
            this.pointerAwaiter = null;
        }

        public final void M(@NotNull o event, @NotNull q pass) {
            kotlinx.coroutines.n<? super o> nVar;
            if (pass != this.awaitPass || (nVar = this.pointerAwaiter) == null) {
                return;
            }
            this.pointerAwaiter = null;
            nVar.resumeWith(Result.constructor-impl(event));
        }

        @Override // x3.d
        public long O(long j6) {
            return this.f21188a.O(j6);
        }

        @Override // x3.l
        public float P(long j6) {
            return this.f21188a.P(j6);
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1 */
        public float getFontScale() {
            return this.f21188a.getFontScale();
        }

        @Override // x3.d
        public float T1(float f6) {
            return this.f21188a.T1(f6);
        }

        @Override // x3.d
        public long V(float f6) {
            return this.f21188a.V(f6);
        }

        @Override // t2.c
        @Nullable
        public Object W1(@NotNull q qVar, @NotNull Continuation<? super o> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
            pVar.C();
            this.awaitPass = qVar;
            this.pointerAwaiter = pVar;
            Object objU = pVar.u();
            if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objU;
        }

        @Override // x3.l
        public long X0(float f6) {
            return this.f21188a.X0(f6);
        }

        @Override // x3.d
        public int Y1(long j6) {
            return this.f21188a.Y1(j6);
        }

        @Override // t2.c
        public long a() {
            return w0.this.boundsSize;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // t2.c
        @Nullable
        public <T> Object e1(long j6, @NotNull Function2<? super t2.c, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
            c cVar;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i6 = cVar.f21203q;
                if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    cVar.f21203q = i6 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    cVar = new c(this, continuation);
                }
            } else {
                cVar = new c(this, continuation);
            }
            Object obj = cVar.f21201o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = cVar.f21203q;
            try {
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                cVar.f21203q = 1;
                Object objF0 = f0(j6, function2, cVar);
                return objF0 == coroutine_suspended ? coroutine_suspended : objF0;
            } catch (r unused) {
                return null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // t2.c
        @Nullable
        public <T> Object f0(long j6, @NotNull Function2<? super t2.c, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
            C0268a c0268a;
            Throwable th;
            f2 f2Var;
            kotlinx.coroutines.n<? super o> nVar;
            if (continuation instanceof C0268a) {
                c0268a = (C0268a) continuation;
                int i6 = c0268a.f21197r;
                if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    c0268a.f21197r = i6 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    c0268a = new C0268a(this, continuation);
                }
            } else {
                c0268a = new C0268a(this, continuation);
            }
            Object objInvoke = c0268a.f21195p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = c0268a.f21197r;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f2Var = (f2) c0268a.f21194o;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    f2Var.cancel(t2.d.f21071a);
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    f2Var.cancel(t2.d.f21071a);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(objInvoke);
            if (j6 <= 0 && (nVar = this.pointerAwaiter) != null) {
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(new r(j6))));
            }
            f2 f2VarD = kotlinx.coroutines.i.d(w0.this.l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(j6, this, null), 3, (Object) null);
            try {
                c0268a.f21194o = f2VarD;
                c0268a.f21197r = 1;
                objInvoke = function2.invoke(this, c0268a);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                f2Var = f2VarD;
                f2Var.cancel(t2.d.f21071a);
                return objInvoke;
            } catch (Throwable th3) {
                th = th3;
                f2Var = f2VarD;
                f2Var.cancel(t2.d.f21071a);
                throw th;
            }
        }

        @NotNull
        public CoroutineContext getContext() {
            return this.context;
        }

        @Override // x3.d
        public float getDensity() {
            return this.f21188a.getDensity();
        }

        @Override // t2.c
        @NotNull
        public j3 getViewConfiguration() {
            return w0.this.getViewConfiguration();
        }

        @Override // t2.c
        public long o1() {
            return w0.this.o1();
        }

        @Override // x3.d
        public int r1(float f6) {
            return this.f21188a.r1(f6);
        }

        public void resumeWith(@NotNull Object result) {
            Object obj = w0.this.pointerHandlersLock;
            w0 w0Var = w0.this;
            synchronized (obj) {
                w0Var.pointerHandlers.s(this);
                Unit unit = Unit.INSTANCE;
            }
            this.completion.resumeWith(result);
        }

        @Override // x3.d
        public float v0(int i6) {
            return this.f21188a.v0(i6);
        }

        @Override // x3.d
        public float v1(long j6) {
            return this.f21188a.v1(j6);
        }

        @Override // x3.d
        public float w0(float f6) {
            return this.f21188a.w0(f6);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21204a;

        static {
            int[] iArr = new int[q.values().length];
            try {
                iArr[q.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[q.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21204a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ a<R> f21205l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<R> aVar) {
            super(1);
            this.f21205l = aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            this.f21205l.L(th);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {718, 720}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$onPointerEvent$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,918:1\n1#2:919\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f21206o;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w0.this.new d(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.f21206o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4b
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                t2.w0 r5 = t2.w0.this
                kotlin.jvm.functions.Function2 r5 = t2.w0.Q2(r5)
                if (r5 == 0) goto L3a
                t2.w0 r5 = t2.w0.this
                kotlin.jvm.functions.Function2 r5 = t2.w0.Q2(r5)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                t2.w0 r1 = t2.w0.this
                r4.f21206o = r3
                java.lang.Object r4 = r5.invoke(r1, r4)
                if (r4 != r0) goto L4b
                goto L4a
            L3a:
                t2.w0 r5 = t2.w0.this
                androidx.compose.ui.input.pointer.PointerInputEventHandler r5 = r5.get_pointerInputEventHandler()
                t2.w0 r1 = t2.w0.this
                r4.f21206o = r2
                java.lang.Object r4 = r5.invoke(r1, r4)
                if (r4 != r0) goto L4b
            L4a:
                return r0
            L4b:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: t2.w0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public w0(@Nullable Object obj, @Nullable Object obj2, @Nullable Object[] objArr, @NotNull PointerInputEventHandler pointerInputEventHandler) {
        this.key1 = obj;
        this.key2 = obj2;
        this.keys = objArr;
        this._pointerInputEventHandler = pointerInputEventHandler;
        p1.c<a<?>> cVar = new p1.c<>(new a[16], 0);
        this.pointerHandlers = cVar;
        this.pointerHandlersLock = cVar;
        this.dispatchingPointerHandlers = new p1.c<>(new a[16], 0);
        this.boundsSize = x3.r.INSTANCE.a();
    }

    private final void R2(o pointerEvent, q pass) {
        synchronized (this.pointerHandlersLock) {
            p1.c<a<?>> cVar = this.dispatchingPointerHandlers;
            cVar.g(cVar.getSize(), this.pointerHandlers);
        }
        try {
            int i6 = b.f21204a[pass.ordinal()];
            if (i6 == 1 || i6 == 2) {
                p1.c<a<?>> cVar2 = this.dispatchingPointerHandlers;
                a<?>[] aVarArr = cVar2.content;
                int size = cVar2.getSize();
                for (int i7 = 0; i7 < size; i7++) {
                    aVarArr[i7].M(pointerEvent, pass);
                }
            } else {
                if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                p1.c<a<?>> cVar3 = this.dispatchingPointerHandlers;
                int size2 = cVar3.getSize() - 1;
                a<?>[] aVarArr2 = cVar3.content;
                if (size2 < aVarArr2.length) {
                    while (size2 >= 0) {
                        aVarArr2[size2].M(pointerEvent, pass);
                        size2--;
                    }
                }
            }
            this.dispatchingPointerHandlers.j();
        } catch (Throwable th) {
            this.dispatchingPointerHandlers.j();
            throw th;
        }
    }

    @Override // z2.j, z2.x1
    public void E() {
        x1();
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return z2.k.p(this).getDensity().getFontScale();
    }

    @NotNull
    /* JADX INFO: renamed from: S2, reason: from getter */
    public PointerInputEventHandler get_pointerInputEventHandler() {
        return this._pointerInputEventHandler;
    }

    public final void T2(@Nullable Object key1, @Nullable Object key2, @Nullable Object[] keys, @NotNull PointerInputEventHandler pointerInputEventHandler) {
        boolean z5 = !Intrinsics.areEqual(this.key1, key1);
        this.key1 = key1;
        if (!Intrinsics.areEqual(this.key2, key2)) {
            z5 = true;
        }
        this.key2 = key2;
        Object[] objArr = this.keys;
        if (objArr != null && keys == null) {
            z5 = true;
        }
        if (objArr == null && keys != null) {
            z5 = true;
        }
        if (objArr != null && keys != null && !Arrays.equals(keys, objArr)) {
            z5 = true;
        }
        this.keys = keys;
        if (get_pointerInputEventHandler().getClass() == pointerInputEventHandler.getClass() ? z5 : true) {
            x1();
        }
        this._pointerInputEventHandler = pointerInputEventHandler;
    }

    @Override // t2.j0
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getBoundsSize() {
        return this.boundsSize;
    }

    @Override // t2.j0
    @Nullable
    public <R> Object c1(@NotNull Function2<? super t2.c, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        a aVar = new a(pVar);
        synchronized (this.pointerHandlersLock) {
            this.pointerHandlers.d(aVar);
            Continuation continuationCreateCoroutine = ContinuationKt.createCoroutine(function2, aVar, aVar);
            Result.Companion companion = Result.Companion;
            continuationCreateCoroutine.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        pVar.v(new c(aVar));
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU;
    }

    @Override // z2.x1
    public void d1(@NotNull o pointerEvent, @NotNull q pass, long bounds) {
        this.boundsSize = bounds;
        if (pass == q.Initial) {
            this.currentEvent = pointerEvent;
        }
        if (this.pointerInputJob == null) {
            this.pointerInputJob = kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new d(null), 1, (Object) null);
        }
        R2(pointerEvent, pass);
        List<PointerInputChange> listC = pointerEvent.c();
        int size = listC.size();
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                z5 = true;
                break;
            } else if (!p.d(listC.get(i6))) {
                break;
            } else {
                i6++;
            }
        }
        if (z5) {
            pointerEvent = null;
        }
        this.lastPointerEvent = pointerEvent;
    }

    @Override // z2.x1
    public void e2() {
        x1();
    }

    @Override // x3.d
    public float getDensity() {
        return z2.k.p(this).getDensity().getDensity();
    }

    @Override // t2.j0
    @NotNull
    public j3 getViewConfiguration() {
        return z2.k.p(this).getViewConfiguration();
    }

    public long o1() {
        long jK0 = K0(getViewConfiguration().h());
        long boundsSize = getBoundsSize();
        return h2.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jK0 >> 32)) - ((int) (boundsSize >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jK0 & 4294967295L)) - ((int) (boundsSize & 4294967295L))) / 2.0f)) & 4294967295L));
    }

    @Override // z2.x1
    public void t0() {
        o oVar = this.lastPointerEvent;
        if (oVar == null) {
            return;
        }
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (listC.get(i6).getPressed()) {
                List<PointerInputChange> listC2 = oVar.c();
                ArrayList arrayList = new ArrayList(listC2.size());
                int size2 = listC2.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    PointerInputChange pointerInputChange = listC2.get(i7);
                    arrayList.add(new PointerInputChange(pointerInputChange.getId(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), false, pointerInputChange.getPressure(), pointerInputChange.getUptimeMillis(), pointerInputChange.getPosition(), pointerInputChange.getPressed(), pointerInputChange.getPressed(), pointerInputChange.getType(), 0L, 1024, (DefaultConstructorMarker) null));
                }
                o oVar2 = new o(arrayList);
                this.currentEvent = oVar2;
                R2(oVar2, q.Initial);
                R2(oVar2, q.Main);
                R2(oVar2, q.Final);
                this.lastPointerEvent = null;
                return;
            }
        }
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        x1();
        super.w2();
    }

    @Override // t2.v0
    public void x1() {
        f2 f2Var = this.pointerInputJob;
        if (f2Var != null) {
            f2Var.cancel(new i0());
            this.pointerInputJob = null;
        }
    }
}
