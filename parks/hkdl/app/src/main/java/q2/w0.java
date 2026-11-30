package q2;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.h3;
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
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001(B=\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J?\u0010\u001a\u001a\u00020\u00122\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001a\u0010\rJ'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J?\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2'\u0010%\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#\u0012\u0006\u0012\u0004\u0018\u00010\u00050!¢\u0006\u0002\b$H\u0096@¢\u0006\u0004\b&\u0010'R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\"\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R9\u0010/\u001a%\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120#\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010!¢\u0006\u0002\b$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010>\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030;R\u00020\u00000:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u00060\u0005j\u0002`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010)R\"\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030;R\u00020\u00000:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010=R\u0018\u0010E\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00108R\u0016\u0010H\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010\u000b\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010PR\u0014\u0010W\u001a\u00020T8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010XR\u0014\u0010\\\u001a\u00020Z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010X¨\u0006]"}, d2 = {"Lq2/w0;", "Landroidx/compose/ui/Modifier$c;", "Lq2/v0;", "Lq2/j0;", "Lu3/d;", "", "key1", "key2", "", "keys", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "pointerInputEventHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "", "R2", "(Lq2/o;Lq2/q;)V", "w2", "()V", "F", "e2", "x1", "T2", "Lu3/r;", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "R", "Lkotlin/Function2;", "Lq2/c;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "X0", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "b", "c", "[Ljava/lang/Object;", "d", "Lkotlin/jvm/functions/Function2;", "_deprecatedPointerInputHandler", "e", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "_pointerInputEventHandler", "Lkotlinx/coroutines/f2;", "f", "Lkotlinx/coroutines/f2;", "pointerInputJob", "g", "Lq2/o;", "currentEvent", "Lm1/c;", "Lq2/w0$a;", "h", "Lm1/c;", "pointerHandlers", "Landroidx/compose/ui/platform/SynchronizedObject;", "i", "pointerHandlersLock", "j", "dispatchingPointerHandlers", "k", "lastPointerEvent", "l", "J", "boundsSize", "value", "S2", "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "setPointerInputEventHandler", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "", "getDensity", "()F", "density", "R1", "fontScale", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "()J", "size", "Le2/k;", "l1", "extendedTouchPadding", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n682#1:958\n683#1,4:961\n687#1:973\n690#1,3:982\n1107#2:919\n1085#2,2:920\n1107#2:923\n1085#2,2:924\n26#3:922\n32#3:940\n32#3:959\n32#3:1016\n57#4:926\n61#4:931\n60#5:927\n85#5:930\n70#5:932\n90#5:935\n53#5,3:937\n22#6:928\n22#6:933\n54#7:929\n59#7:934\n33#8:936\n144#9:941\n424#9,8:942\n448#9,8:950\n144#9:960\n424#9,8:965\n448#9,8:974\n643#9,2:1017\n88#10:985\n35#10,5:986\n89#10:991\n88#10:992\n35#10,5:993\n89#10:998\n440#10,2:999\n35#10,3:1001\n39#10:1005\n442#10:1006\n1#11:1004\n318#12,9:1007\n327#12,2:1019\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\n*L\n699#1:958\n699#1:961,4\n699#1:973\n699#1:982,3\n550#1:919\n550#1:920,2\n560#1:923\n560#1:924,2\n552#1:922\n682#1:940\n699#1:959\n773#1:1016\n580#1:926\n581#1:931\n580#1:927\n580#1:930\n581#1:932\n581#1:935\n582#1:937,3\n580#1:928\n581#1:933\n580#1:929\n581#1:934\n582#1:936\n682#1:941\n686#1:942,8\n687#1:950,8\n699#1:960\n699#1:965,8\n699#1:974,8\n774#1:1017,2\n729#1:985\n729#1:986,5\n729#1:991\n739#1:992\n739#1:993,5\n739#1:998\n743#1:999,2\n743#1:1001,3\n743#1:1005\n743#1:1006\n743#1:1004\n771#1:1007,9\n771#1:1019,2\n*E\n"})
public final class w0 extends Modifier.c implements v0, j0, u3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Object key1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object key2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object[] keys;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Function2<? super j0, ? super Continuation<? super Unit>, ? extends Object> _deprecatedPointerInputHandler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private PointerInputEventHandler _pointerInputEventHandler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private f2 pointerInputJob;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private o currentEvent = t0.f21046a;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final m1.c<a<?>> pointerHandlers;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Object pointerHandlersLock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final m1.c<a<?>> dispatchingPointerHandlers;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private o lastPointerEvent;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long boundsSize;

    @Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010 \u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2'\u0010\u001f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c¢\u0006\u0002\b\u001eH\u0096@¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2'\u0010\u001f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c¢\u0006\u0002\b\u001eH\u0096@¢\u0006\u0004\b\"\u0010!J\u0014\u0010%\u001a\u00020$*\u00020#H\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010(\u001a\u00020$*\u00020'H\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010+\u001a\u00020**\u00020#H\u0097\u0001¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\u00020**\u00020'H\u0097\u0001¢\u0006\u0004\b-\u0010.J\u0014\u0010/\u001a\u00020#*\u00020*H\u0097\u0001¢\u0006\u0004\b/\u00100J\u0014\u00101\u001a\u00020#*\u00020$H\u0097\u0001¢\u0006\u0004\b1\u0010&J\u0014\u00102\u001a\u00020#*\u00020'H\u0097\u0001¢\u0006\u0004\b2\u0010)J\u0014\u00103\u001a\u00020'*\u00020$H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00105\u001a\u00020'*\u00020#H\u0097\u0001¢\u0006\u0004\b5\u00104J\u0014\u00108\u001a\u000207*\u000206H\u0097\u0001¢\u0006\u0004\b8\u00109J\u0014\u0010:\u001a\u000206*\u000207H\u0097\u0001¢\u0006\u0004\b:\u00109R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010I\u001a\u00020D8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010V\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010OR\u0014\u0010Y\u001a\u00020$8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020$8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010X¨\u0006\\"}, d2 = {"Lq2/w0$a;", "R", "Lq2/c;", "Lu3/d;", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(Lq2/w0;Lkotlin/coroutines/Continuation;)V", "Lq2/o;", "event", "Lq2/q;", "pass", "", "N", "(Lq2/o;Lq2/q;)V", "", "cause", "K", "(Ljava/lang/Throwable;)V", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "t0", "(Lq2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "", "timeMillis", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "a1", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e0", "Lu3/h;", "", "V1", "(F)F", "Lu3/v;", "u1", "(J)F", "", "o1", "(F)I", "Z1", "(J)I", "z0", "(I)F", "A0", "M", "Q", "(F)J", "V0", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "b", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/n;", "c", "Lkotlinx/coroutines/n;", "pointerAwaiter", "d", "Lq2/q;", "awaitPass", "Lkotlin/coroutines/CoroutineContext;", "e", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "A1", "()Lq2/o;", "currentEvent", "Lu3/r;", "a", "()J", "size", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "l1", "extendedTouchPadding", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,918:1\n32#2:919\n648#3,2:920\n318#4,11:922\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine\n*L\n845#1:919\n845#1:920,2\n850#1:922,11\n*E\n"})
    private final class a<R> implements q2.c, u3.d, Continuation<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ w0 f21068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Continuation<R> completion;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private kotlinx.coroutines.n<? super o> pointerAwaiter;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private q awaitPass = q.Main;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final CoroutineContext context = EmptyCoroutineContext.INSTANCE;

        /* JADX INFO: renamed from: q2.w0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {0}, l = {890}, m = "withTimeout", n = {"job"}, s = {"L$0"})
        static final class C0266a<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f21074j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f21075k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ a<R> f21076l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f21077m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0266a(a<R> aVar, Continuation<? super C0266a> continuation) {
                super(continuation);
                this.f21076l = aVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.f21075k = obj;
                this.f21077m |= Integer.MIN_VALUE;
                return this.f21076l.e0(0L, null, this);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {882, 883}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f21078j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ long f21079k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ a<R> f21080l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(long j6, a<R> aVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f21079k = j6;
                this.f21080l = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f21079k, this.f21080l, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (kotlinx.coroutines.z0.b(8, r8) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f21078j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j6 = this.f21079k - 8;
                    this.f21078j = 1;
                    if (z0.b(j6, this) != coroutine_suspended) {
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
                kotlinx.coroutines.n nVar = ((a) this.f21080l).pointerAwaiter;
                if (nVar != null) {
                    Result.Companion companion = Result.Companion;
                    nVar.resumeWith(Result.constructor-impl(ResultKt.createFailure(new r(this.f21079k))));
                }
                return Unit.INSTANCE;
                this.f21078j = 2;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", f = "SuspendingPointerInputFilter.kt", i = {}, l = {860}, m = "withTimeoutOrNull", n = {}, s = {})
        static final class c<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            /* synthetic */ Object f21081j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ a<R> f21082k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f21083l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(a<R> aVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f21082k = aVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.f21081j = obj;
                this.f21083l |= Integer.MIN_VALUE;
                return this.f21082k.a1(0L, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super R> continuation) {
            this.f21068a = w0.this;
            this.completion = continuation;
        }

        @Override // u3.d
        public float A0(float f6) {
            return this.f21068a.A0(f6);
        }

        @Override // q2.c
        public o A1() {
            return w0.this.currentEvent;
        }

        @Override // u3.d
        public long J0(long j6) {
            return this.f21068a.J0(j6);
        }

        public final void K(Throwable cause) {
            kotlinx.coroutines.n<? super o> nVar = this.pointerAwaiter;
            if (nVar != null) {
                nVar.cancel(cause);
            }
            this.pointerAwaiter = null;
        }

        @Override // u3.d
        public long L(long j6) {
            return this.f21068a.L(j6);
        }

        @Override // u3.l
        public float M(long j6) {
            return this.f21068a.M(j6);
        }

        public final void N(o event, q pass) {
            kotlinx.coroutines.n<? super o> nVar;
            if (pass != this.awaitPass || (nVar = this.pointerAwaiter) == null) {
                return;
            }
            this.pointerAwaiter = null;
            nVar.resumeWith(Result.constructor-impl(event));
        }

        @Override // u3.d
        public long Q(float f6) {
            return this.f21068a.Q(f6);
        }

        @Override // u3.l
        /* JADX INFO: renamed from: R1 */
        public float getFontScale() {
            return this.f21068a.getFontScale();
        }

        @Override // u3.l
        public long V0(float f6) {
            return this.f21068a.V0(f6);
        }

        @Override // u3.d
        public float V1(float f6) {
            return this.f21068a.V1(f6);
        }

        @Override // u3.d
        public int Z1(long j6) {
            return this.f21068a.Z1(j6);
        }

        @Override // q2.c
        public long a() {
            return w0.this.boundsSize;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // q2.c
        public <T> Object a1(long j6, Function2<? super q2.c, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
            c cVar;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i6 = cVar.f21083l;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    cVar.f21083l = i6 - Integer.MIN_VALUE;
                } else {
                    cVar = new c(this, continuation);
                }
            } else {
                cVar = new c(this, continuation);
            }
            Object obj = cVar.f21081j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = cVar.f21083l;
            try {
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                cVar.f21083l = 1;
                Object objE0 = e0(j6, function2, cVar);
                return objE0 == coroutine_suspended ? coroutine_suspended : objE0;
            } catch (r unused) {
                return null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // q2.c
        public <T> Object e0(long j6, Function2<? super q2.c, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
            C0266a c0266a;
            Throwable th;
            f2 f2Var;
            kotlinx.coroutines.n<? super o> nVar;
            if (continuation instanceof C0266a) {
                c0266a = (C0266a) continuation;
                int i6 = c0266a.f21077m;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    c0266a.f21077m = i6 - Integer.MIN_VALUE;
                } else {
                    c0266a = new C0266a(this, continuation);
                }
            } else {
                c0266a = new C0266a(this, continuation);
            }
            Object objInvoke = c0266a.f21075k;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = c0266a.f21077m;
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f2Var = (f2) c0266a.f21074j;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    f2Var.cancel(q2.d.f20951a);
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    f2Var.cancel(q2.d.f20951a);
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
                c0266a.f21074j = f2VarD;
                c0266a.f21077m = 1;
                objInvoke = function2.invoke(this, c0266a);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                f2Var = f2VarD;
                f2Var.cancel(q2.d.f20951a);
                return objInvoke;
            } catch (Throwable th3) {
                th = th3;
                f2Var = f2VarD;
                f2Var.cancel(q2.d.f20951a);
                throw th;
            }
        }

        public CoroutineContext getContext() {
            return this.context;
        }

        @Override // u3.d
        public float getDensity() {
            return this.f21068a.getDensity();
        }

        @Override // q2.c
        public h3 getViewConfiguration() {
            return w0.this.getViewConfiguration();
        }

        @Override // q2.c
        public long l1() {
            return w0.this.l1();
        }

        @Override // u3.d
        public int o1(float f6) {
            return this.f21068a.o1(f6);
        }

        public void resumeWith(Object result) {
            Object obj = w0.this.pointerHandlersLock;
            w0 w0Var = w0.this;
            synchronized (obj) {
                w0Var.pointerHandlers.s(this);
                Unit unit = Unit.INSTANCE;
            }
            this.completion.resumeWith(result);
        }

        @Override // q2.c
        public Object t0(q qVar, Continuation<? super o> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
            pVar.D();
            this.awaitPass = qVar;
            this.pointerAwaiter = pVar;
            Object objV = pVar.v();
            if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objV;
        }

        @Override // u3.d
        public float u1(long j6) {
            return this.f21068a.u1(j6);
        }

        @Override // u3.d
        public float z0(int i6) {
            return this.f21068a.z0(i6);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21084a;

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
            f21084a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a<R> f21085a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a<R> aVar) {
            super(1);
            this.f21085a = aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th) {
            this.f21085a.K(th);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1", f = "SuspendingPointerInputFilter.kt", i = {}, l = {718, 720}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$onPointerEvent$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,918:1\n1#2:919\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f21086j;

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
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f21086j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (w0.this._deprecatedPointerInputHandler != null) {
                    Function2 function2 = w0.this._deprecatedPointerInputHandler;
                    Intrinsics.checkNotNull(function2);
                    w0 w0Var = w0.this;
                    this.f21086j = 1;
                } else {
                    PointerInputEventHandler pointerInputEventHandler = w0.this.get_pointerInputEventHandler();
                    w0 w0Var2 = w0.this;
                    this.f21086j = 2;
                }
            } else {
                if (i6 != 1 && i6 != 2) {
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

    public w0(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.key1 = obj;
        this.key2 = obj2;
        this.keys = objArr;
        this._pointerInputEventHandler = pointerInputEventHandler;
        m1.c<a<?>> cVar = new m1.c<>(new a[16], 0);
        this.pointerHandlers = cVar;
        this.pointerHandlersLock = cVar;
        this.dispatchingPointerHandlers = new m1.c<>(new a[16], 0);
        this.boundsSize = u3.r.INSTANCE.a();
    }

    private final void R2(o pointerEvent, q pass) {
        synchronized (this.pointerHandlersLock) {
            m1.c<a<?>> cVar = this.dispatchingPointerHandlers;
            cVar.f(cVar.getSize(), this.pointerHandlers);
        }
        try {
            int i6 = b.f21084a[pass.ordinal()];
            if (i6 == 1 || i6 == 2) {
                m1.c<a<?>> cVar2 = this.dispatchingPointerHandlers;
                a<?>[] aVarArr = cVar2.content;
                int size = cVar2.getSize();
                for (int i7 = 0; i7 < size; i7++) {
                    aVarArr[i7].N(pointerEvent, pass);
                }
            } else {
                if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                m1.c<a<?>> cVar3 = this.dispatchingPointerHandlers;
                int size2 = cVar3.getSize() - 1;
                a<?>[] aVarArr2 = cVar3.content;
                if (size2 < aVarArr2.length) {
                    while (size2 >= 0) {
                        aVarArr2[size2].N(pointerEvent, pass);
                        size2--;
                    }
                }
            }
            this.dispatchingPointerHandlers.i();
        } catch (Throwable th) {
            this.dispatchingPointerHandlers.i();
            throw th;
        }
    }

    @Override // w2.j, w2.x1
    public void F() {
        x1();
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return w2.k.p(this).getDensity().getFontScale();
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public PointerInputEventHandler get_pointerInputEventHandler() {
        return this._pointerInputEventHandler;
    }

    public final void T2(Object key1, Object key2, Object[] keys, PointerInputEventHandler pointerInputEventHandler) {
        boolean z6 = !Intrinsics.areEqual(this.key1, key1);
        this.key1 = key1;
        if (!Intrinsics.areEqual(this.key2, key2)) {
            z6 = true;
        }
        this.key2 = key2;
        Object[] objArr = this.keys;
        if (objArr != null && keys == null) {
            z6 = true;
        }
        if (objArr == null && keys != null) {
            z6 = true;
        }
        if (objArr != null && keys != null && !Arrays.equals(keys, objArr)) {
            z6 = true;
        }
        this.keys = keys;
        if (get_pointerInputEventHandler().getClass() == pointerInputEventHandler.getClass() ? z6 : true) {
            x1();
        }
        this._pointerInputEventHandler = pointerInputEventHandler;
    }

    @Override // w2.x1
    public void U1(o pointerEvent, q pass, long bounds) {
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
        boolean z6 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                z6 = true;
                break;
            } else if (!p.d(listC.get(i6))) {
                break;
            } else {
                i6++;
            }
        }
        if (z6) {
            pointerEvent = null;
        }
        this.lastPointerEvent = pointerEvent;
    }

    @Override // q2.j0
    public <R> Object X0(Function2<? super q2.c, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.D();
        a aVar = new a(pVar);
        synchronized (this.pointerHandlersLock) {
            this.pointerHandlers.c(aVar);
            Continuation continuationCreateCoroutine = ContinuationKt.createCoroutine(function2, aVar, aVar);
            Result.Companion companion = Result.Companion;
            continuationCreateCoroutine.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        pVar.u(new c(aVar));
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objV;
    }

    @Override // q2.j0
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getBoundsSize() {
        return this.boundsSize;
    }

    @Override // w2.x1
    public void e2() {
        x1();
    }

    @Override // u3.d
    public float getDensity() {
        return w2.k.p(this).getDensity().getDensity();
    }

    @Override // q2.j0
    public h3 getViewConfiguration() {
        return w2.k.p(this).getViewConfiguration();
    }

    public long l1() {
        long jJ0 = J0(getViewConfiguration().g());
        long boundsSize = getBoundsSize();
        return e2.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jJ0 >> 32)) - ((int) (boundsSize >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jJ0 & 4294967295L)) - ((int) (boundsSize & 4294967295L))) / 2.0f)) & 4294967295L));
    }

    @Override // w2.x1
    public void w0() {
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

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        x1();
        super.w2();
    }

    @Override // q2.v0
    public void x1() {
        f2 f2Var = this.pointerInputJob;
        if (f2Var != null) {
            f2Var.cancel(new i0());
            this.pointerInputJob = null;
        }
    }
}
