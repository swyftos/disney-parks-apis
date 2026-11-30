package a1;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.h3;
import com.baidu.location.LocationConst;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p009o0.m3;
import q2.PointerInputChange;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u0011\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012\u001a,\u0010\u0015\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0017\u001a\u00020\u000f*\u00020\rH\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u0018\u0010\"\u001a\u00020\u0002*\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "", "", "updateTouchMode", "q", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "La1/p;", "mouseSelectionObserver", "Lo0/m3;", "textDragObserver", "n", "(Landroidx/compose/ui/Modifier;La1/p;Lo0/m3;)Landroidx/compose/ui/Modifier;", "Lq2/c;", "observer", "Lq2/o;", "down", "o", "(Lq2/c;Lo0/m3;Lq2/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La1/l;", "clicksCounter", "k", "(Lq2/c;La1/p;La1/l;Lq2/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lq2/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/h3;", "viewConfiguration", "Lq2/a0;", "change1", "change2", "i", "(Landroidx/compose/ui/platform/h3;Lq2/a0;Lq2/a0;)Z", "j", "(Lq2/o;)Z", "isPrecisePointer", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,451:1\n35#2,5:452\n35#2,5:457\n35#2,5:462\n35#2,5:467\n35#2,5:472\n35#2,5:477\n35#2,5:482\n88#2:487\n35#2,5:488\n89#2:493\n88#2:494\n35#2,5:495\n89#2:500\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt\n*L\n136#1:452,5\n166#1:457,5\n192#1:462,5\n249#1:467,5\n330#1:472,5\n365#1:477,5\n394#1:482,5\n433#1:487\n433#1:488,5\n433#1:493\n450#1:494\n450#1:495,5\n450#1:500\n*E\n"})
public final class n0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0}, l = {432}, m = "awaitDown", n = {"$this$awaitDown"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f138j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f139k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f140l;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f139k = obj;
            this.f140l |= Integer.MIN_VALUE;
            return n0.h(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 1, 1, 1}, l = {159, 184}, m = "mouseSelection", n = {"$this$mouseSelection", "observer", "$this$mouseSelection", "observer", "dragConsumed"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f141j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f142k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f143l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f144m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f145n;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f144m = obj;
            this.f145n |= Integer.MIN_VALUE;
            return n0.k(null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m3 f147b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", f = "SelectionGestures.kt", i = {0}, l = {107, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED, 115}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nSelectionGestures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$selectionGestureInput$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,451:1\n88#2:452\n35#2,5:453\n89#2:458\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.kt\nandroidx/compose/foundation/text/selection/SelectionGesturesKt$selectionGestureInput$1$1\n*L\n111#1:452\n111#1:453,5\n111#1:458\n*E\n"})
        static final class a extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f148j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f149k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p f150l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ l f151m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ m3 f152n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p pVar, l lVar, m3 m3Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f150l = pVar;
                this.f151m = lVar;
                this.f152n = m3Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(q2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f150l, this.f151m, this.f152n, continuation);
                aVar.f149k = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
            
                if (a1.n0.k(r1, r2, r4, r10, r9) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008a, code lost:
            
                if (a1.n0.o(r1, r3, r10, r9) == r0) goto L32;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                q2.c cVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f148j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    cVar = (q2.c) this.f149k;
                    this.f149k = cVar;
                    this.f148j = 1;
                    obj = n0.h(cVar, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i6 == 1) {
                    cVar = (q2.c) this.f149k;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i6 != 2 && i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                q2.o oVar = (q2.o) obj;
                if (n0.j(oVar) && q2.t.b(oVar.getButtons())) {
                    List<PointerInputChange> listC = oVar.c();
                    int size = listC.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size) {
                            p pVar = this.f150l;
                            l lVar = this.f151m;
                            this.f149k = null;
                            this.f148j = 2;
                        } else {
                            if (listC.get(i7).p()) {
                                break;
                            }
                            i7++;
                        }
                    }
                }
                if (!n0.j(oVar)) {
                    m3 m3Var = this.f152n;
                    this.f149k = null;
                    this.f148j = 3;
                }
                return Unit.INSTANCE;
            }
        }

        c(p pVar, m3 m3Var) {
            this.f146a = pVar;
            this.f147b = m3Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(q2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objD = p002c0.y0.d(j0Var, new a(this.f146a, new l(j0Var.getViewConfiguration()), this.f147b, null), continuation);
            return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0, 0, 0, 1, 1}, l = {126, 130}, m = "touchSelection", n = {"$this$touchSelection", "observer", "firstDown", "$this$touchSelection", "observer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f153j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f154k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f155l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f156m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f157n;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f156m = obj;
            this.f157n |= Integer.MIN_VALUE;
            return n0.o(null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f158a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1$1", f = "SelectionGestures.kt", i = {0}, l = {94}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        static final class a extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f159j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f160k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f161l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f161l = function1;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(q2.c cVar, Continuation<? super Unit> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f161l, continuation);
                aVar.f160k = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r4.f159j
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.f160k
                    q2.c r1 = (q2.c) r1
                    kotlin.ResultKt.throwOnFailure(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1b:
                    kotlin.ResultKt.throwOnFailure(r5)
                    java.lang.Object r5 = r4.f160k
                    q2.c r5 = (q2.c) r5
                    r1 = r5
                L23:
                    q2.q r5 = q2.q.Initial
                    r4.f160k = r1
                    r4.f159j = r2
                    java.lang.Object r5 = r1.t0(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    q2.o r5 = (q2.o) r5
                    kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r3 = r4.f161l
                    boolean r5 = a1.n0.j(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                    r3.invoke(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: a1.n0.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Boolean, Unit> function1) {
            this.f158a = function1;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(q2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objX0 = j0Var.X0(new a(this.f158a, null), continuation);
            return objX0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objX0 : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062 A[LOOP:0: B:19:0x0053->B:23:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(q2.c r7, kotlin.coroutines.Continuation<? super q2.o> r8) {
        /*
            boolean r0 = r8 instanceof a1.n0.a
            if (r0 == 0) goto L13
            r0 = r8
            a1.n0$a r0 = (a1.n0.a) r0
            int r1 = r0.f140l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f140l = r1
            goto L18
        L13:
            a1.n0$a r0 = new a1.n0$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f139k
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f140l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f138j
            q2.c r7 = (q2.c) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
        L38:
            q2.q r8 = q2.q.Main
            r0.f138j = r7
            r0.f140l = r3
            java.lang.Object r8 = r7.t0(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            q2.o r8 = (q2.o) r8
            java.util.List r2 = r8.c()
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L53:
            if (r5 >= r4) goto L65
            java.lang.Object r6 = r2.get(r5)
            q2.a0 r6 = (q2.PointerInputChange) r6
            boolean r6 = q2.p.b(r6)
            if (r6 != 0) goto L62
            goto L38
        L62:
            int r5 = r5 + 1
            goto L53
        L65:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.n0.h(q2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(h3 h3Var, PointerInputChange pointerInputChange, PointerInputChange pointerInputChange2) {
        return e2.e.k(e2.e.p(pointerInputChange.getPosition(), pointerInputChange2.getPosition())) < p002c0.l0.D(h3Var, pointerInputChange.getType());
    }

    public static final boolean j(q2.o oVar) {
        List<PointerInputChange> listC = oVar.c();
        int size = listC.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!q2.o0.g(listC.get(i6).getType(), q2.o0.INSTANCE.b())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (r13 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(q2.c cVar, final p pVar, l lVar, q2.o oVar, Continuation<? super Unit> continuation) {
        b bVar;
        final g0 g0VarL;
        q2.c cVar2;
        Ref.BooleanRef booleanRef;
        List<PointerInputChange> listC;
        int size;
        PointerInputChange pointerInputChange;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f145n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f145n = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objB = bVar.f144m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f145n;
        int i8 = 0;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objB);
            lVar.d(oVar);
            PointerInputChange pointerInputChange2 = oVar.c().get(0);
            if (!i2.G(oVar)) {
                int iA = lVar.a();
                if (iA != 1) {
                    g0VarL = iA != 2 ? g0.INSTANCE.m() : g0.INSTANCE.n();
                } else {
                    g0VarL = g0.INSTANCE.l();
                }
                if (pVar.a(pointerInputChange2.getPosition(), g0VarL, lVar.a())) {
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    booleanRef2.element = !Intrinsics.areEqual(g0VarL, g0.INSTANCE.l());
                    long id = pointerInputChange2.getId();
                    Function1 function1 = new Function1() { // from class: a1.m0
                        public final Object invoke(Object obj) {
                            return n0.m(pVar, g0VarL, booleanRef2, (PointerInputChange) obj);
                        }
                    };
                    bVar.f141j = cVar;
                    bVar.f142k = pVar;
                    bVar.f143l = booleanRef2;
                    bVar.f145n = 2;
                    objB = p002c0.l0.B(cVar, id, function1, bVar);
                    if (objB != coroutine_suspended) {
                        cVar2 = cVar;
                        booleanRef = booleanRef2;
                        if (((Boolean) objB).booleanValue()) {
                            listC = cVar2.A1().c();
                            size = listC.size();
                            while (i8 < size) {
                                pointerInputChange = listC.get(i8);
                                if (q2.p.c(pointerInputChange)) {
                                    pointerInputChange.a();
                                }
                                i8++;
                            }
                        }
                        pVar.c();
                    }
                    return coroutine_suspended;
                }
            } else if (pVar.e(pointerInputChange2.getPosition())) {
                long id2 = pointerInputChange2.getId();
                Function1 function2 = new Function1() { // from class: a1.l0
                    public final Object invoke(Object obj) {
                        return n0.l(pVar, (PointerInputChange) obj);
                    }
                };
                bVar.f141j = cVar;
                bVar.f142k = pVar;
                bVar.f145n = 1;
                objB = p002c0.l0.B(cVar, id2, function2, bVar);
            }
        } else if (i7 == 1) {
            pVar = (p) bVar.f142k;
            cVar = (q2.c) bVar.f141j;
            ResultKt.throwOnFailure(objB);
            if (((Boolean) objB).booleanValue()) {
                List<PointerInputChange> listC2 = cVar.A1().c();
                int size2 = listC2.size();
                while (i8 < size2) {
                    PointerInputChange pointerInputChange3 = listC2.get(i8);
                    if (q2.p.c(pointerInputChange3)) {
                        pointerInputChange3.a();
                    }
                    i8++;
                }
            }
            pVar.c();
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) bVar.f143l;
            pVar = (p) bVar.f142k;
            cVar2 = (q2.c) bVar.f141j;
            ResultKt.throwOnFailure(objB);
            if (((Boolean) objB).booleanValue() && booleanRef.element) {
                listC = cVar2.A1().c();
                size = listC.size();
                while (i8 < size) {
                    pointerInputChange = listC.get(i8);
                    if (q2.p.c(pointerInputChange)) {
                        pointerInputChange.a();
                    }
                    i8++;
                }
            }
            pVar.c();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(p pVar, PointerInputChange pointerInputChange) {
        if (pVar.d(pointerInputChange.getPosition())) {
            pointerInputChange.a();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(p pVar, g0 g0Var, Ref.BooleanRef booleanRef, PointerInputChange pointerInputChange) {
        if (pVar.b(pointerInputChange.getPosition(), g0Var)) {
            pointerInputChange.a();
            booleanRef.element = true;
        }
        return Unit.INSTANCE;
    }

    public static final Modifier n(Modifier modifier, p pVar, m3 m3Var) {
        return q2.t0.d(modifier, pVar, m3Var, new c(pVar, m3Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        if (r11 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object o(q2.c cVar, final m3 m3Var, q2.o oVar, Continuation<? super Unit> continuation) {
        d dVar;
        PointerInputChange pointerInputChange;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i6 = dVar.f157n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                dVar.f157n = i6 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objL = dVar.f156m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = dVar.f157n;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(objL);
                pointerInputChange = (PointerInputChange) CollectionsKt.first(oVar.c());
                long id = pointerInputChange.getId();
                dVar.f153j = cVar;
                dVar.f154k = m3Var;
                dVar.f155l = pointerInputChange;
                dVar.f157n = 1;
                objL = p002c0.l0.l(cVar, id, dVar);
                if (objL == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) dVar.f155l;
                m3Var = (m3) dVar.f154k;
                q2.c cVar2 = (q2.c) dVar.f153j;
                ResultKt.throwOnFailure(objL);
                pointerInputChange = pointerInputChange2;
                cVar = cVar2;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m3Var = (m3) dVar.f154k;
                cVar = (q2.c) dVar.f153j;
                ResultKt.throwOnFailure(objL);
            }
            if (((Boolean) objL).booleanValue()) {
                List<PointerInputChange> listC = cVar.A1().c();
                int size = listC.size();
                for (int i8 = 0; i8 < size; i8++) {
                    PointerInputChange pointerInputChange3 = listC.get(i8);
                    if (q2.p.c(pointerInputChange3)) {
                        pointerInputChange3.a();
                    }
                }
                m3Var.onStop();
            } else {
                m3Var.onCancel();
            }
            return Unit.INSTANCE;
            PointerInputChange pointerInputChange4 = (PointerInputChange) objL;
            if (pointerInputChange4 != null && i(cVar.getViewConfiguration(), pointerInputChange, pointerInputChange4)) {
                m3Var.c(pointerInputChange4.getPosition());
                long id2 = pointerInputChange4.getId();
                Function1 function1 = new Function1() { // from class: a1.k0
                    public final Object invoke(Object obj) {
                        return n0.p(m3Var, (PointerInputChange) obj);
                    }
                };
                dVar.f153j = cVar;
                dVar.f154k = m3Var;
                dVar.f155l = null;
                dVar.f157n = 2;
                objL = p002c0.l0.B(cVar, id2, function1, dVar);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e7) {
            m3Var.onCancel();
            throw e7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(m3 m3Var, PointerInputChange pointerInputChange) {
        m3Var.b(q2.p.h(pointerInputChange));
        pointerInputChange.a();
        return Unit.INSTANCE;
    }

    public static final Modifier q(Modifier modifier, Function1<? super Boolean, Unit> function1) {
        return q2.t0.c(modifier, 8675309, new e(function1));
    }
}
