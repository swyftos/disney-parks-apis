package p001d0;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.PointerInputChange;
import t2.c;
import t2.j0;
import t2.q;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001e\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u000f\u001a\u00020\u0006*\u00020\t2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lt2/c;", "", "a", "(Lt2/c;)Z", "Lt2/q;", "pass", "", "b", "(Lt2/c;Lt2/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/j0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "d", "(Lt2/j0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nForEachGesture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForEachGesture.kt\nandroidx/compose/foundation/gestures/ForEachGestureKt\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,120:1\n326#2:121\n326#2:136\n103#3:122\n35#3,5:123\n104#3:128\n103#3:129\n35#3,5:130\n104#3:135\n*S KotlinDebug\n*F\n+ 1 ForEachGesture.kt\nandroidx/compose/foundation/gestures/ForEachGestureKt\n*L\n45#1:121\n98#1:136\n71#1:122\n71#1:123,5\n71#1:128\n85#1:129\n85#1:130,5\n85#1:135\n*E\n"})
public final class y0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt", f = "ForEachGesture.kt", i = {0, 0}, l = {84}, m = "awaitAllPointersUp", n = {"$this$awaitAllPointersUp", "pass"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f10992o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f10993p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f10994q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10995r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10994q = obj;
            this.f10995r |= androidx.customview.widget.a.INVALID_ID;
            return y0.b(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", f = "ForEachGesture.kt", i = {0, 1, 2}, l = {102, 105, 110}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, s = {"L$0", "L$0", "L$0"})
    static final class b extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10996o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10997p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f10998q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<c, Continuation<? super Unit>, Object> f10999r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(CoroutineContext coroutineContext, Function2<? super c, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10998q = coroutineContext;
            this.f10999r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f10998q, this.f10999r, continuation);
            bVar.f10997p = obj;
            return bVar;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(4:40|21|(2:24|25)|34) */
        /* JADX WARN: Code duplicated, block: B:24:0x0051  */
        /* JADX WARN: Code duplicated, block: B:32:0x0069  */
        /* JADX WARN: Code duplicated, block: B:35:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x0075  */
        /* JADX WARN: Code duplicated, block: B:40:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
        
            r1 = r9;
            r9 = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
        
            if (p001d0.y0.c(r1, null, r8, 1, null) == r0) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, t2.c] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, t2.c] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005a -> B:12:0x0029). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0071 -> B:12:0x0029). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ?? r9;
            Function2<c, Continuation<? super Unit>, Object> function2;
            ?? r6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r7 = this.f10996o;
            try {
                if (r7 == 0) {
                    ResultKt.throwOnFailure(obj);
                    r9 = (c) this.f10997p;
                    if (i2.p(this.f10998q)) {
                        return Unit.INSTANCE;
                    }
                    function2 = this.f10999r;
                    this.f10997p = r9;
                    this.f10996o = 1;
                    if (function2.invoke((Object) r9, this) != coroutine_suspended) {
                        r7 = r9;
                        this.f10997p = r7;
                        this.f10996o = 2;
                        Object objC = y0.c(r7, null, this, 1, null);
                        r6 = r7;
                    }
                    r6 = r7;
                    return coroutine_suspended;
                }
                if (r7 == 1) {
                    c cVar = (c) this.f10997p;
                    ResultKt.throwOnFailure(obj);
                    r7 = cVar;
                    this.f10997p = r7;
                    this.f10996o = 2;
                    Object objC2 = y0.c(r7, null, this, 1, null);
                    r6 = r7;
                } else if (r7 == 2) {
                    c cVar2 = (c) this.f10997p;
                    ResultKt.throwOnFailure(obj);
                    r6 = cVar2;
                } else {
                    if (r7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c cVar3 = (c) this.f10997p;
                    ResultKt.throwOnFailure(obj);
                    r6 = cVar3;
                }
            } catch (CancellationException e6) {
                e = e6;
                if (!i2.p(this.f10998q)) {
                    throw e;
                }
                this.f10997p = r7;
                this.f10996o = 3;
            }
            r6 = r7;
            r9 = r6;
            if (i2.p(this.f10998q)) {
                return Unit.INSTANCE;
            }
            function2 = this.f10999r;
            this.f10997p = r9;
            this.f10996o = 1;
            if (function2.invoke((Object) r9, this) != coroutine_suspended) {
                r7 = r9;
                this.f10997p = r7;
                this.f10996o = 2;
                Object objC3 = y0.c(r7, null, this, 1, null);
                r6 = r7;
            }
            r6 = r7;
            return coroutine_suspended;
        }

        public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final boolean a(@NotNull c cVar) {
        List<PointerInputChange> listC = cVar.A1().c();
        int size = listC.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            if (listC.get(i6).getPressed()) {
                z5 = true;
                break;
            }
        }
        return !z5;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f A[LOOP:0: B:20:0x0060->B:24:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0045 A[EDGE_INSN: B:28:0x0045->B:16:0x0045 BREAK  A[LOOP:0: B:20:0x0060->B:24:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:19:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public static final java.lang.Object b(@org.jetbrains.annotations.NotNull t2.c r7, @org.jetbrains.annotations.NotNull t2.q r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof d0.y0.a
            if (r0 == 0) goto L13
            r0 = r9
            d0.y0$a r0 = (d0.y0.a) r0
            int r1 = r0.f10995r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10995r = r1
            goto L18
        L13:
            d0.y0$a r0 = new d0.y0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f10994q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10995r
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.f10993p
            t2.q r7 = (t2.q) r7
            java.lang.Object r8 = r0.f10992o
            t2.c r8 = (t2.c) r8
            kotlin.ResultKt.throwOnFailure(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L52
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = a(r7)
            if (r9 != 0) goto L72
        L45:
            r0.f10992o = r7
            r0.f10993p = r8
            r0.f10995r = r3
            java.lang.Object r9 = r7.W1(r8, r0)
            if (r9 != r1) goto L52
            return r1
        L52:
            t2.o r9 = (t2.o) r9
            java.util.List r9 = r9.c()
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
        L60:
            if (r4 >= r2) goto L72
            java.lang.Object r5 = r9.get(r4)
            t2.a0 r5 = (t2.PointerInputChange) r5
            boolean r5 = r5.getPressed()
            if (r5 == 0) goto L6f
            goto L45
        L6f:
            int r4 = r4 + 1
            goto L60
        L72:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p001d0.y0.b(t2.c, t2.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object c(c cVar, q qVar, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            qVar = q.Final;
        }
        return b(cVar, qVar, continuation);
    }

    @Nullable
    public static final Object d(@NotNull j0 j0Var, @NotNull Function2<? super c, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objC1 = j0Var.c1(new b(continuation.getContext(), function2, null), continuation);
        return objC1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC1 : Unit.INSTANCE;
    }
}
