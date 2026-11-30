package t0;

import h2.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.y0;
import t2.c;
import t2.j0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0080@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lt2/j0;", "Lkotlin/Function1;", "Lh2/e;", "", "onDown", "c", "(Lt2/j0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt2/c;", "Lt2/a0;", "b", "(Lt2/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRightClickGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RightClickGestures.kt\nandroidx/compose/foundation/text/contextmenu/gestures/RightClickGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,51:1\n88#2:52\n35#2,5:53\n89#2:58\n*S KotlinDebug\n*F\n+ 1 RightClickGestures.kt\nandroidx/compose/foundation/text/contextmenu/gestures/RightClickGesturesKt\n*L\n46#1:52\n46#1:53,5\n46#1:58\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt", f = "RightClickGestures.kt", i = {0}, l = {45}, m = "awaitFirstRightClickDown", n = {"$this$awaitFirstRightClickDown"}, s = {"L$0"})
    static final class C0266a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f21031o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f21032p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f21033q;

        C0266a(Continuation<? super C0266a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21032p = obj;
            this.f21033q |= androidx.customview.widget.a.INVALID_ID;
            return a.b(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt$onRightClickDown$2", f = "RightClickGestures.kt", i = {0}, l = {32, 35}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
    static final class b extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f21034o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f21035p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<e, Unit> f21036q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super e, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f21036q = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f21036q, continuation);
            bVar.f21035p = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r8 == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.f21034o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L53
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.f21035p
                t2.c r1 = (t2.c) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L35
            L22:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.f21035p
                r1 = r8
                t2.c r1 = (t2.c) r1
                r7.f21035p = r1
                r7.f21034o = r3
                java.lang.Object r8 = t0.a.a(r1, r7)
                if (r8 != r0) goto L35
                goto L52
            L35:
                t2.a0 r8 = (t2.PointerInputChange) r8
                r8.a()
                kotlin.jvm.functions.Function1<h2.e, kotlin.Unit> r4 = r7.f21036q
                long r5 = r8.getPosition()
                h2.e r8 = h2.e.d(r5)
                r4.invoke(r8)
                r8 = 0
                r7.f21035p = r8
                r7.f21034o = r2
                java.lang.Object r8 = p001d0.e2.t(r1, r8, r7, r3, r8)
                if (r8 != r0) goto L53
            L52:
                return r0
            L53:
                t2.a0 r8 = (t2.PointerInputChange) r8
                if (r8 == 0) goto L5a
                r8.a()
            L5a:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: t0.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[LOOP:0: B:21:0x005d->B:25:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(t2.c r8, kotlin.coroutines.Continuation<? super t2.PointerInputChange> r9) {
        /*
            boolean r0 = r9 instanceof t0.a.C0266a
            if (r0 == 0) goto L13
            r0 = r9
            t0.a$a r0 = (t0.a.C0266a) r0
            int r1 = r0.f21033q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21033q = r1
            goto L18
        L13:
            t0.a$a r0 = new t0.a$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f21032p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f21033q
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f21031o
            t2.c r8 = (t2.c) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
        L38:
            r0.f21031o = r8
            r0.f21033q = r3
            r9 = 0
            java.lang.Object r9 = t2.c.D1(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            t2.o r9 = (t2.o) r9
            int r2 = r9.getButtons()
            boolean r2 = t2.t.c(r2)
            if (r2 == 0) goto L38
            java.util.List r2 = r9.c()
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L5d:
            if (r6 >= r4) goto L6f
            java.lang.Object r7 = r2.get(r6)
            t2.a0 r7 = (t2.PointerInputChange) r7
            boolean r7 = t2.p.a(r7)
            if (r7 != 0) goto L6c
            goto L38
        L6c:
            int r6 = r6 + 1
            goto L5d
        L6f:
            java.util.List r8 = r9.c()
            java.lang.Object r8 = r8.get(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.a.b(t2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public static final Object c(@NotNull j0 j0Var, @NotNull Function1<? super e, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objD = y0.d(j0Var, new b(function1, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }
}
