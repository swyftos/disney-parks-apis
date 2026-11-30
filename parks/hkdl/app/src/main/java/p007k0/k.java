package p007k0;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.l;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.baidu.location.LocationConst;
import d0.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import p002c0.f2;
import p002c0.j1;
import p002c0.s;
import p002c0.u;
import p002c0.y0;
import p006j0.g0;
import p006j0.l1;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import q2.c;
import q2.j0;
import q2.t0;
import u3.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aà\u0001\u0010)\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2,\u0010(\u001a(\u0012\u0004\u0012\u00020$\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0#¢\u0006\u0002\b'H\u0001¢\u0006\u0004\b)\u0010*\u001a~\u0010.\u001a\b\u0012\u0004\u0012\u00020-0+2\u0006\u0010\u0003\u001a\u00020\u00022,\u0010(\u001a(\u0012\u0004\u0012\u00020$\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0#¢\u0006\u0002\b'2#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0+H\u0003¢\u0006\u0004\b.\u0010/\u001a\u001b\u00100\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lk0/d1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/foundation/layout/r2;", "contentPadding", "", "reverseLayout", "Lc0/j1;", "orientation", "Lc0/f2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "", "beyondViewportPageCount", "Lu3/h;", "pageSpacing", "Lk0/o;", "pageSize", "Lp2/a;", "pageNestedScrollConnection", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "key", "Ly1/e$b;", "horizontalAlignment", "Ly1/e$c;", "verticalAlignment", "Ld0/o;", "snapPosition", "Lkotlin/Function2;", "Lk0/r0;", "page", "", "Lkotlin/ExtensionFunctionType;", "pageContent", "f", "(Landroidx/compose/ui/Modifier;Lk0/d1;Landroidx/compose/foundation/layout/r2;ZLc0/j1;Lc0/f2;ZLandroidx/compose/foundation/OverscrollEffect;IFLk0/o;Lp2/a;Lkotlin/jvm/functions/Function1;Ly1/e$b;Ly1/e$c;Ld0/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "Lkotlin/Function0;", "pageCount", "Lk0/h0;", "k", "(Lk0/d1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "j", "(Landroidx/compose/ui/Modifier;Lk0/d1;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,410:1\n113#2:411\n97#3,4:412\n1282#4,6:416\n1282#4,3:429\n1285#4,3:433\n1282#4,6:436\n1282#4,6:442\n1282#4,6:449\n1282#4,6:455\n607#5:422\n604#5,6:423\n605#6:432\n75#7:448\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n*L\n88#1:411\n104#1:412,4\n110#1:416,6\n114#1:429,3\n114#1:433,3\n130#1:436,6\n136#1:442,6\n140#1:449,6\n262#1:455,6\n114#1:422\n114#1:423,6\n114#1:432\n138#1:448\n*E\n"})
public final class k {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d1 f18872a;

        /* JADX INFO: renamed from: k0.k$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
        static final class C0233a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f18873j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ j0 f18874k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ d1 f18875l;

            /* JADX INFO: renamed from: k0.k$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", i = {0, 1, 1, 1}, l = {288, 292}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "downEvent", "upEventOrCancellation"}, s = {"L$0", "L$0", "L$1", "L$2"})
            @SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt$dragDirectionDetector$1$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,410:1\n88#2:411\n35#2,5:412\n89#2:417\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt$dragDirectionDetector$1$1$1\n*L\n293#1:411\n293#1:412,5\n293#1:417\n*E\n"})
            static final class C0234a extends RestrictedSuspendLambda implements Function2<c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                Object f18876j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                Object f18877k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                int f18878l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                private /* synthetic */ Object f18879m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                final /* synthetic */ d1 f18880n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0234a(d1 d1Var, Continuation<? super C0234a> continuation) {
                    super(2, continuation);
                    this.f18880n = d1Var;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(c cVar, Continuation<? super Unit> continuation) {
                    return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0234a c0234a = new C0234a(this.f18880n, continuation);
                    c0234a.f18879m = obj;
                    return c0234a;
                }

                /* JADX WARN: Code duplicated, block: B:20:0x0078  */
                /* JADX WARN: Code duplicated, block: B:23:0x0085 A[LOOP:0: B:19:0x0076->B:23:0x0085, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:27:0x0088 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:28:0x0055 A[EDGE_INSN: B:28:0x0055->B:14:0x0055 BREAK  A[LOOP:0: B:19:0x0076->B:23:0x0085], SYNTHETIC] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0065 -> B:18:0x0068). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    /*
                        r10 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r10.f18878l
                        r2 = 2
                        r3 = 0
                        r4 = 1
                        if (r1 == 0) goto L2f
                        if (r1 == r4) goto L27
                        if (r1 != r2) goto L1f
                        java.lang.Object r1 = r10.f18877k
                        q2.a0 r1 = (q2.PointerInputChange) r1
                        java.lang.Object r4 = r10.f18876j
                        q2.a0 r4 = (q2.PointerInputChange) r4
                        java.lang.Object r5 = r10.f18879m
                        q2.c r5 = (q2.c) r5
                        kotlin.ResultKt.throwOnFailure(r11)
                        goto L68
                    L1f:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L27:
                        java.lang.Object r1 = r10.f18879m
                        q2.c r1 = (q2.c) r1
                        kotlin.ResultKt.throwOnFailure(r11)
                        goto L44
                    L2f:
                        kotlin.ResultKt.throwOnFailure(r11)
                        java.lang.Object r11 = r10.f18879m
                        r1 = r11
                        q2.c r1 = (q2.c) r1
                        q2.q r11 = q2.q.Initial
                        r10.f18879m = r1
                        r10.f18878l = r4
                        java.lang.Object r11 = p002c0.d2.e(r1, r3, r11, r10)
                        if (r11 != r0) goto L44
                        goto L67
                    L44:
                        q2.a0 r11 = (q2.PointerInputChange) r11
                        k0.d1 r4 = r10.f18880n
                        e2.e$a r5 = e2.e.INSTANCE
                        long r5 = r5.c()
                        r4.j0(r5)
                        r4 = 0
                        r5 = r1
                        r1 = r4
                        r4 = r11
                    L55:
                        if (r1 != 0) goto L94
                        q2.q r11 = q2.q.Initial
                        r10.f18879m = r5
                        r10.f18876j = r4
                        r10.f18877k = r1
                        r10.f18878l = r2
                        java.lang.Object r11 = r5.t0(r11, r10)
                        if (r11 != r0) goto L68
                    L67:
                        return r0
                    L68:
                        q2.o r11 = (q2.o) r11
                        java.util.List r6 = r11.c()
                        r7 = r6
                        java.util.Collection r7 = (java.util.Collection) r7
                        int r7 = r7.size()
                        r8 = r3
                    L76:
                        if (r8 >= r7) goto L88
                        java.lang.Object r9 = r6.get(r8)
                        q2.a0 r9 = (q2.PointerInputChange) r9
                        boolean r9 = q2.p.c(r9)
                        if (r9 != 0) goto L85
                        goto L55
                    L85:
                        int r8 = r8 + 1
                        goto L76
                    L88:
                        java.util.List r11 = r11.c()
                        java.lang.Object r11 = r11.get(r3)
                        r1 = r11
                        q2.a0 r1 = (q2.PointerInputChange) r1
                        goto L55
                    L94:
                        k0.d1 r10 = r10.f18880n
                        long r0 = r1.getPosition()
                        long r2 = r4.getPosition()
                        long r0 = e2.e.p(r0, r2)
                        r10.j0(r0)
                        kotlin.Unit r10 = kotlin.Unit.INSTANCE
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: k0.k.a.C0233a.C0234a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0233a(j0 j0Var, d1 d1Var, Continuation<? super C0233a> continuation) {
                super(2, continuation);
                this.f18874k = j0Var;
                this.f18875l = d1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0233a(this.f18874k, this.f18875l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f18873j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j0 j0Var = this.f18874k;
                    C0234a c0234a = new C0234a(this.f18875l, null);
                    this.f18873j = 1;
                    if (y0.d(j0Var, c0234a, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a(d1 d1Var) {
            this.f18872a = d1Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = q0.g(new C0233a(j0Var, this.f18872a, null), continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0124  */
    /* JADX WARN: Code duplicated, block: B:102:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x013c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x014b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0150  */
    /* JADX WARN: Code duplicated, block: B:118:0x0158  */
    /* JADX WARN: Code duplicated, block: B:120:0x015d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0161  */
    /* JADX WARN: Code duplicated, block: B:124:0x0167  */
    /* JADX WARN: Code duplicated, block: B:125:0x016a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0173  */
    /* JADX WARN: Code duplicated, block: B:131:0x0178  */
    /* JADX WARN: Code duplicated, block: B:133:0x017c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0184  */
    /* JADX WARN: Code duplicated, block: B:139:0x018c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0191  */
    /* JADX WARN: Code duplicated, block: B:143:0x0195  */
    /* JADX WARN: Code duplicated, block: B:145:0x019d  */
    /* JADX WARN: Code duplicated, block: B:149:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:159:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:160:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:164:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:165:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:167:0x01de  */
    /* JADX WARN: Code duplicated, block: B:170:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:172:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:174:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:176:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:177:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:181:0x020a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0216  */
    /* JADX WARN: Code duplicated, block: B:188:0x0220 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0222  */
    /* JADX WARN: Code duplicated, block: B:190:0x0224  */
    /* JADX WARN: Code duplicated, block: B:192:0x0227  */
    /* JADX WARN: Code duplicated, block: B:193:0x022e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0236  */
    /* JADX WARN: Code duplicated, block: B:198:0x0240  */
    /* JADX WARN: Code duplicated, block: B:199:0x0243  */
    /* JADX WARN: Code duplicated, block: B:201:0x0246  */
    /* JADX WARN: Code duplicated, block: B:204:0x0260  */
    /* JADX WARN: Code duplicated, block: B:205:0x0263  */
    /* JADX WARN: Code duplicated, block: B:208:0x026a  */
    /* JADX WARN: Code duplicated, block: B:210:0x0272  */
    /* JADX WARN: Code duplicated, block: B:213:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:217:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:220:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:222:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:225:0x0325  */
    /* JADX WARN: Code duplicated, block: B:226:0x0328  */
    /* JADX WARN: Code duplicated, block: B:229:0x0331  */
    /* JADX WARN: Code duplicated, block: B:230:0x0334  */
    /* JADX WARN: Code duplicated, block: B:233:0x033d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0340  */
    /* JADX WARN: Code duplicated, block: B:237:0x0348  */
    /* JADX WARN: Code duplicated, block: B:241:0x0352  */
    /* JADX WARN: Code duplicated, block: B:244:0x036e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0371  */
    /* JADX WARN: Code duplicated, block: B:248:0x037d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0383  */
    /* JADX WARN: Code duplicated, block: B:253:0x0391  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:257:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:258:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:261:0x0434  */
    /* JADX WARN: Code duplicated, block: B:263:0x043a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0449  */
    /* JADX WARN: Code duplicated, block: B:268:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX WARN: Instruction removed from duplicated block: B:201:0x0246, please report this as an issue */
    public static final void f(final Modifier modifier, d1 d1Var, final r2 r2Var, final boolean z6, final j1 j1Var, final f2 f2Var, final boolean z7, final OverscrollEffect overscrollEffect, int i6, float f6, final o oVar, p2.a aVar, final Function1<? super Integer, ? extends Object> function1, final e.b bVar, final e.c cVar, final o oVar2, final Function4<? super r0, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Composer composer, final int i7, final int i8, final int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        boolean z8;
        p2.a aVar2;
        Composer composer2;
        final float f7;
        final int i30;
        d3 d3VarF;
        int i31;
        float fH;
        boolean z9;
        int i32;
        boolean z10;
        Object objO;
        int i33;
        int i34;
        int i35;
        Object objO2;
        Composer.Companion companion;
        boolean z11;
        Object objO3;
        j1 j1Var2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objO4;
        s sVar;
        boolean z16;
        boolean zChanged;
        Object objO5;
        Modifier modifierB;
        boolean z17;
        final d1 d1Var2 = d1Var;
        Composer composerD = composer.D(-572816025);
        if ((i9 & 1) != 0) {
            i10 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i10 = (composerD.changed(modifier) ? 4 : 2) | i7;
        } else {
            i10 = i7;
        }
        if ((i9 & 2) != 0) {
            i10 |= 48;
        } else if ((i7 & 48) == 0) {
            i10 |= composerD.changed(d1Var2) ? 32 : 16;
        }
        if ((i9 & 4) == 0) {
            if ((i7 & 384) == 0) {
                i10 |= composerD.changed(r2Var) ? 256 : 128;
            }
            if ((i9 & 8) != 0) {
                i10 |= 3072;
            } else if ((i7 & 3072) == 0) {
                if (composerD.w(z6)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i10 |= i11;
            }
            if ((i9 & 16) != 0) {
                i10 |= 24576;
            } else if ((i7 & 24576) == 0) {
                if (composerD.z(j1Var.ordinal())) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i10 |= i12;
            }
            if ((i9 & 32) != 0) {
                i10 |= 196608;
            } else if ((i7 & 196608) == 0) {
                if (composerD.changed(f2Var)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i10 |= i13;
            }
            if ((i9 & 64) != 0) {
                i10 |= 1572864;
            } else if ((i7 & 1572864) == 0) {
                if (composerD.w(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i10 |= i14;
            }
            if ((i9 & 128) != 0) {
                if ((12582912 & i7) == 0) {
                    if (composerD.changed(overscrollEffect)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i10 |= i15;
                }
                i16 = i9 & 256;
                if (i16 != 0) {
                    i10 |= 100663296;
                    i17 = i6;
                } else {
                    i17 = i6;
                    if ((i7 & 100663296) == 0) {
                        if (composerD.z(i17)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i10 |= i18;
                    }
                }
                i19 = i9 & 512;
                if (i19 != 0) {
                    i10 |= 805306368;
                } else if ((i7 & 805306368) == 0) {
                    if (composerD.x(f6)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i10 |= i20;
                }
                if ((i9 & 1024) != 0) {
                    i21 = i8 | 6;
                } else if ((i8 & 6) == 0) {
                    if (composerD.changed(oVar)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i8 | i22;
                } else {
                    i21 = i8;
                }
                if ((i9 & 2048) != 0) {
                    i21 |= 48;
                } else if ((i8 & 48) == 0) {
                    if (composerD.R(aVar)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i21 |= i23;
                }
                i24 = i21;
                if ((i9 & 4096) != 0) {
                    if ((i8 & 384) == 0) {
                        i24 |= composerD.R(function1) ? 256 : 128;
                    }
                    if ((i9 & 8192) != 0) {
                        if ((i8 & 3072) == 0) {
                            i24 |= composerD.changed(bVar) ? 2048 : 1024;
                        }
                        if ((i9 & 16384) != 0) {
                            if ((i8 & 24576) == 0) {
                                i24 |= composerD.changed(cVar) ? 16384 : 8192;
                            }
                            if ((i9 & 32768) != 0) {
                                i26 = i24 | 196608;
                            } else {
                                i25 = i24;
                                if ((i8 & 196608) == 0) {
                                    if (composerD.changed(oVar2)) {
                                        i27 = 131072;
                                    } else {
                                        i27 = 65536;
                                    }
                                    i26 = i25 | i27;
                                } else {
                                    i26 = i25;
                                }
                            }
                            if ((i9 & 65536) != 0) {
                                i26 |= 1572864;
                            } else if ((i8 & 1572864) == 0) {
                                if (composerD.R(function4)) {
                                    i28 = 1048576;
                                } else {
                                    i28 = 524288;
                                }
                                i26 |= i28;
                            }
                            i29 = i26;
                            if ((i10 & 306783379) == 306783378 || (599187 & i29) != 599186) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (composerD.g(z8, i10 & 1)) {
                                if (i16 != 0) {
                                    i31 = 0;
                                } else {
                                    i31 = i17;
                                }
                                if (i19 != 0) {
                                    fH = h.h(0);
                                } else {
                                    fH = f6;
                                }
                                if (d.P()) {
                                    d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                                }
                                if (i31 >= 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (!z9) {
                                    f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                                }
                                i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                                if (i32 == 32) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                objO = composerD.O();
                                if (z10 || objO == Composer.INSTANCE.a()) {
                                    objO = new Function0() { // from class: k0.f
                                        public final Object invoke() {
                                            return Integer.valueOf(k.g(d1Var2));
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                int i36 = i10 >> 3;
                                i33 = i36 & 14;
                                int i37 = i29 >> 15;
                                i34 = i10;
                                i35 = i31;
                                Function0<h0> function0K = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i37 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                                objO2 = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO2 == companion.a()) {
                                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                    composerD.I(objO2);
                                }
                                p0 p0Var = (p0) objO2;
                                if (i32 == 32) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                objO3 = composerD.O();
                                if (z11 || objO3 == companion.a()) {
                                    objO3 = new Function0() { // from class: k0.g
                                        public final Object invoke() {
                                            return Integer.valueOf(k.h(d1Var2));
                                        }
                                    };
                                    composerD.I(objO3);
                                }
                                int i38 = i34 >> 9;
                                int i39 = i29 << 15;
                                g0 g0VarA = Function0.a(function0K, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var, (Function0) objO3, composerD, (i34 & 65520) | (i38 & 458752) | (i38 & 3670016) | ((i29 << 21) & 29360128) | (i39 & 234881024) | (i39 & 1879048192), i37 & 14);
                                float f8 = fH;
                                j1Var2 = j1.Vertical;
                                if (j1Var == j1Var2) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                LazyLayoutSemanticState lazyLayoutSemanticStateA = w0.a(d1Var2, z12, composerD, i33);
                                if (i32 == 32) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if ((i34 & 458752) == 131072) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                z15 = z14 | z13;
                                objO4 = composerD.O();
                                if (z15 || objO4 == companion.a()) {
                                    objO4 = new j1(f2Var, d1Var2);
                                    composerD.I(objO4);
                                }
                                j1 j1Var3 = (j1) objO4;
                                sVar = (s) composerD.p(u.c());
                                if (i32 == 32) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                zChanged = z16 | composerD.changed(sVar);
                                objO5 = composerD.O();
                                if (zChanged || objO5 == companion.a()) {
                                    objO5 = new r(d1Var2, sVar);
                                    composerD.I(objO5);
                                }
                                r rVar = (r) objO5;
                                if (z7) {
                                    composerD.v(-853761213);
                                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                                    composerD.t();
                                } else {
                                    composerD.v(-853331429);
                                    composerD.t();
                                    modifierB = Modifier.INSTANCE;
                                }
                                Modifier modifierC = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K, lazyLayoutSemanticStateA, j1Var, z7, z6, composerD, (i36 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                                if (j1Var == j1Var2) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                Modifier modifierA = w2.a(c0.m(modifierC, d1Var2, z17, p0Var, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var3, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar);
                                d1Var2 = d1Var2;
                                aVar2 = aVar;
                                p006j0.Function0.b(function0K, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA, composerD, 0, 0);
                                composer2 = composerD;
                                if (d.P()) {
                                    d.X();
                                }
                                f7 = f8;
                                i30 = i35;
                            } else {
                                aVar2 = aVar;
                                composer2 = composerD;
                                composer2.r();
                                f7 = f6;
                                i30 = i17;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                final p2.a aVar3 = aVar2;
                                d3VarF.a(new Function2() { // from class: k0.h
                                    public final Object invoke(Object obj, Object obj2) {
                                        return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar3, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i24 |= 24576;
                        if ((i9 & 32768) != 0) {
                            i26 = i24 | 196608;
                        } else {
                            i25 = i24;
                            if ((i8 & 196608) == 0) {
                                if (composerD.changed(oVar2)) {
                                    i27 = 131072;
                                } else {
                                    i27 = 65536;
                                }
                                i26 = i25 | i27;
                            } else {
                                i26 = i25;
                            }
                        }
                        if ((i9 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i28 = 1048576;
                            } else {
                                i28 = 524288;
                            }
                            i26 |= i28;
                        }
                        i29 = i26;
                        if ((i10 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (composerD.g(z8, i10 & 1)) {
                            if (i16 != 0) {
                                i31 = 0;
                            } else {
                                i31 = i17;
                            }
                            if (i19 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (d.P()) {
                                d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                            }
                            if (i31 >= 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (!z9) {
                                f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                            }
                            i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                            if (i32 == 32) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO = composerD.O();
                            if (z10) {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            }
                            int i310 = i10 >> 3;
                            i33 = i310 & 14;
                            int i311 = i29 >> 15;
                            i34 = i10;
                            i35 = i31;
                            Function0<h0> function0K2 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO2);
                            }
                            p0 p0Var2 = (p0) objO2;
                            if (i32 == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            }
                            int i312 = i34 >> 9;
                            int i313 = i29 << 15;
                            g0 g0VarA2 = Function0.a(function0K2, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var2, (Function0) objO3, composerD, (i34 & 65520) | (i312 & 458752) | (i312 & 3670016) | ((i29 << 21) & 29360128) | (i313 & 234881024) | (i313 & 1879048192), i311 & 14);
                            float f9 = fH;
                            j1Var2 = j1.Vertical;
                            if (j1Var == j1Var2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            LazyLayoutSemanticState lazyLayoutSemanticStateA2 = w0.a(d1Var2, z12, composerD, i33);
                            if (i32 == 32) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((i34 & 458752) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | z13;
                            objO4 = composerD.O();
                            if (z15) {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            } else {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            }
                            j1 j1Var4 = (j1) objO4;
                            sVar = (s) composerD.p(u.c());
                            if (i32 == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zChanged = z16 | composerD.changed(sVar);
                            objO5 = composerD.O();
                            if (zChanged) {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            } else {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            }
                            r rVar2 = (r) objO5;
                            if (z7) {
                                composerD.v(-853761213);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                                composerD.t();
                            } else {
                                composerD.v(-853331429);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            Modifier modifierC2 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K2, lazyLayoutSemanticStateA2, j1Var, z7, z6, composerD, (i310 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                            if (j1Var == j1Var2) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            Modifier modifierA2 = w2.a(c0.m(modifierC2, d1Var2, z17, p0Var2, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var4, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar2);
                            d1Var2 = d1Var2;
                            aVar2 = aVar;
                            p006j0.Function0.b(function0K2, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA2, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA2, composerD, 0, 0);
                            composer2 = composerD;
                            if (d.P()) {
                                d.X();
                            }
                            f7 = f9;
                            i30 = i35;
                        } else {
                            aVar2 = aVar;
                            composer2 = composerD;
                            composer2.r();
                            f7 = f6;
                            i30 = i17;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            final p2.a aVar4 = aVar2;
                            d3VarF.a(new Function2() { // from class: k0.h
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar4, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i24 |= 3072;
                    if ((i9 & 16384) != 0) {
                        if ((i8 & 24576) == 0) {
                            i24 |= composerD.changed(cVar) ? 16384 : 8192;
                        }
                        if ((i9 & 32768) != 0) {
                            i26 = i24 | 196608;
                        } else {
                            i25 = i24;
                            if ((i8 & 196608) == 0) {
                                if (composerD.changed(oVar2)) {
                                    i27 = 131072;
                                } else {
                                    i27 = 65536;
                                }
                                i26 = i25 | i27;
                            } else {
                                i26 = i25;
                            }
                        }
                        if ((i9 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i28 = 1048576;
                            } else {
                                i28 = 524288;
                            }
                            i26 |= i28;
                        }
                        i29 = i26;
                        if ((i10 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (composerD.g(z8, i10 & 1)) {
                            if (i16 != 0) {
                                i31 = 0;
                            } else {
                                i31 = i17;
                            }
                            if (i19 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (d.P()) {
                                d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                            }
                            if (i31 >= 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (!z9) {
                                f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                            }
                            i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                            if (i32 == 32) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO = composerD.O();
                            if (z10) {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            }
                            int i314 = i10 >> 3;
                            i33 = i314 & 14;
                            int i315 = i29 >> 15;
                            i34 = i10;
                            i35 = i31;
                            Function0<h0> function0K3 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i315 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO2);
                            }
                            p0 p0Var3 = (p0) objO2;
                            if (i32 == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            }
                            int i316 = i34 >> 9;
                            int i317 = i29 << 15;
                            g0 g0VarA3 = Function0.a(function0K3, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var3, (Function0) objO3, composerD, (i34 & 65520) | (i316 & 458752) | (i316 & 3670016) | ((i29 << 21) & 29360128) | (i317 & 234881024) | (i317 & 1879048192), i315 & 14);
                            float f10 = fH;
                            j1Var2 = j1.Vertical;
                            if (j1Var == j1Var2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            LazyLayoutSemanticState lazyLayoutSemanticStateA3 = w0.a(d1Var2, z12, composerD, i33);
                            if (i32 == 32) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((i34 & 458752) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | z13;
                            objO4 = composerD.O();
                            if (z15) {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            } else {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            }
                            j1 j1Var5 = (j1) objO4;
                            sVar = (s) composerD.p(u.c());
                            if (i32 == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zChanged = z16 | composerD.changed(sVar);
                            objO5 = composerD.O();
                            if (zChanged) {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            } else {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            }
                            r rVar3 = (r) objO5;
                            if (z7) {
                                composerD.v(-853761213);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                                composerD.t();
                            } else {
                                composerD.v(-853331429);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            Modifier modifierC3 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K3, lazyLayoutSemanticStateA3, j1Var, z7, z6, composerD, (i314 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                            if (j1Var == j1Var2) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            Modifier modifierA3 = w2.a(c0.m(modifierC3, d1Var2, z17, p0Var3, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var5, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar3);
                            d1Var2 = d1Var2;
                            aVar2 = aVar;
                            p006j0.Function0.b(function0K3, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA3, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA3, composerD, 0, 0);
                            composer2 = composerD;
                            if (d.P()) {
                                d.X();
                            }
                            f7 = f10;
                            i30 = i35;
                        } else {
                            aVar2 = aVar;
                            composer2 = composerD;
                            composer2.r();
                            f7 = f6;
                            i30 = i17;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            final p2.a aVar5 = aVar2;
                            d3VarF.a(new Function2() { // from class: k0.h
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar5, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i24 |= 24576;
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i318 = i10 >> 3;
                        i33 = i318 & 14;
                        int i319 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K4 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i319 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var4 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i3110 = i34 >> 9;
                        int i3111 = i29 << 15;
                        g0 g0VarA4 = Function0.a(function0K4, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var4, (Function0) objO3, composerD, (i34 & 65520) | (i3110 & 458752) | (i3110 & 3670016) | ((i29 << 21) & 29360128) | (i3111 & 234881024) | (i3111 & 1879048192), i319 & 14);
                        float f11 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA4 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var6 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar4 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC4 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K4, lazyLayoutSemanticStateA4, j1Var, z7, z6, composerD, (i318 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA4 = w2.a(c0.m(modifierC4, d1Var2, z17, p0Var4, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var6, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar4);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K4, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA4, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA4, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f11;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar6 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar6, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 384;
                if ((i9 & 8192) != 0) {
                    if ((i8 & 3072) == 0) {
                        i24 |= composerD.changed(bVar) ? 2048 : 1024;
                    }
                    if ((i9 & 16384) != 0) {
                        if ((i8 & 24576) == 0) {
                            i24 |= composerD.changed(cVar) ? 16384 : 8192;
                        }
                        if ((i9 & 32768) != 0) {
                            i26 = i24 | 196608;
                        } else {
                            i25 = i24;
                            if ((i8 & 196608) == 0) {
                                if (composerD.changed(oVar2)) {
                                    i27 = 131072;
                                } else {
                                    i27 = 65536;
                                }
                                i26 = i25 | i27;
                            } else {
                                i26 = i25;
                            }
                        }
                        if ((i9 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i28 = 1048576;
                            } else {
                                i28 = 524288;
                            }
                            i26 |= i28;
                        }
                        i29 = i26;
                        if ((i10 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (composerD.g(z8, i10 & 1)) {
                            if (i16 != 0) {
                                i31 = 0;
                            } else {
                                i31 = i17;
                            }
                            if (i19 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (d.P()) {
                                d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                            }
                            if (i31 >= 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (!z9) {
                                f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                            }
                            i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                            if (i32 == 32) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO = composerD.O();
                            if (z10) {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            }
                            int i3112 = i10 >> 3;
                            i33 = i3112 & 14;
                            int i3113 = i29 >> 15;
                            i34 = i10;
                            i35 = i31;
                            Function0<h0> function0K5 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO2);
                            }
                            p0 p0Var5 = (p0) objO2;
                            if (i32 == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            }
                            int i3114 = i34 >> 9;
                            int i3115 = i29 << 15;
                            g0 g0VarA5 = Function0.a(function0K5, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var5, (Function0) objO3, composerD, (i34 & 65520) | (i3114 & 458752) | (i3114 & 3670016) | ((i29 << 21) & 29360128) | (i3115 & 234881024) | (i3115 & 1879048192), i3113 & 14);
                            float f12 = fH;
                            j1Var2 = j1.Vertical;
                            if (j1Var == j1Var2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            LazyLayoutSemanticState lazyLayoutSemanticStateA5 = w0.a(d1Var2, z12, composerD, i33);
                            if (i32 == 32) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((i34 & 458752) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | z13;
                            objO4 = composerD.O();
                            if (z15) {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            } else {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            }
                            j1 j1Var7 = (j1) objO4;
                            sVar = (s) composerD.p(u.c());
                            if (i32 == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zChanged = z16 | composerD.changed(sVar);
                            objO5 = composerD.O();
                            if (zChanged) {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            } else {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            }
                            r rVar5 = (r) objO5;
                            if (z7) {
                                composerD.v(-853761213);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                                composerD.t();
                            } else {
                                composerD.v(-853331429);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            Modifier modifierC5 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K5, lazyLayoutSemanticStateA5, j1Var, z7, z6, composerD, (i3112 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                            if (j1Var == j1Var2) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            Modifier modifierA5 = w2.a(c0.m(modifierC5, d1Var2, z17, p0Var5, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var7, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar5);
                            d1Var2 = d1Var2;
                            aVar2 = aVar;
                            p006j0.Function0.b(function0K5, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA5, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA5, composerD, 0, 0);
                            composer2 = composerD;
                            if (d.P()) {
                                d.X();
                            }
                            f7 = f12;
                            i30 = i35;
                        } else {
                            aVar2 = aVar;
                            composer2 = composerD;
                            composer2.r();
                            f7 = f6;
                            i30 = i17;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            final p2.a aVar7 = aVar2;
                            d3VarF.a(new Function2() { // from class: k0.h
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar7, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i24 |= 24576;
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i3116 = i10 >> 3;
                        i33 = i3116 & 14;
                        int i3117 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K6 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var6 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i3118 = i34 >> 9;
                        int i3119 = i29 << 15;
                        g0 g0VarA6 = Function0.a(function0K6, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var6, (Function0) objO3, composerD, (i34 & 65520) | (i3118 & 458752) | (i3118 & 3670016) | ((i29 << 21) & 29360128) | (i3119 & 234881024) | (i3119 & 1879048192), i3117 & 14);
                        float f13 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA6 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var8 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar6 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC6 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K6, lazyLayoutSemanticStateA6, j1Var, z7, z6, composerD, (i3116 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA6 = w2.a(c0.m(modifierC6, d1Var2, z17, p0Var6, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var8, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar6);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K6, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA6, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA6, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f13;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar8 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar8, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 3072;
                if ((i9 & 16384) != 0) {
                    if ((i8 & 24576) == 0) {
                        i24 |= composerD.changed(cVar) ? 16384 : 8192;
                    }
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i31110 = i10 >> 3;
                        i33 = i31110 & 14;
                        int i31111 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K7 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var7 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i31112 = i34 >> 9;
                        int i31113 = i29 << 15;
                        g0 g0VarA7 = Function0.a(function0K7, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var7, (Function0) objO3, composerD, (i34 & 65520) | (i31112 & 458752) | (i31112 & 3670016) | ((i29 << 21) & 29360128) | (i31113 & 234881024) | (i31113 & 1879048192), i31111 & 14);
                        float f14 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA7 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var9 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar7 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC7 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K7, lazyLayoutSemanticStateA7, j1Var, z7, z6, composerD, (i31110 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA7 = w2.a(c0.m(modifierC7, d1Var2, z17, p0Var7, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var9, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar7);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K7, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA7, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA7, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f14;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar9 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar9, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i31114 = i10 >> 3;
                    i33 = i31114 & 14;
                    int i31115 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K8 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var8 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i31116 = i34 >> 9;
                    int i31117 = i29 << 15;
                    g0 g0VarA8 = Function0.a(function0K8, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var8, (Function0) objO3, composerD, (i34 & 65520) | (i31116 & 458752) | (i31116 & 3670016) | ((i29 << 21) & 29360128) | (i31117 & 234881024) | (i31117 & 1879048192), i31115 & 14);
                    float f15 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA8 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var10 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar8 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC8 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K8, lazyLayoutSemanticStateA8, j1Var, z7, z6, composerD, (i31114 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA8 = w2.a(c0.m(modifierC8, d1Var2, z17, p0Var8, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var10, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar8);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K8, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA8, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA8, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f15;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar10 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar10, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 12582912;
            i16 = i9 & 256;
            if (i16 != 0) {
                i10 |= 100663296;
                i17 = i6;
            } else {
                i17 = i6;
                if ((i7 & 100663296) == 0) {
                    if (composerD.z(i17)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i10 |= i18;
                }
            }
            i19 = i9 & 512;
            if (i19 != 0) {
                i10 |= 805306368;
            } else if ((i7 & 805306368) == 0) {
                if (composerD.x(f6)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i10 |= i20;
            }
            if ((i9 & 1024) != 0) {
                i21 = i8 | 6;
            } else if ((i8 & 6) == 0) {
                if (composerD.changed(oVar)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i8 | i22;
            } else {
                i21 = i8;
            }
            if ((i9 & 2048) != 0) {
                i21 |= 48;
            } else if ((i8 & 48) == 0) {
                if (composerD.R(aVar)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i21 |= i23;
            }
            i24 = i21;
            if ((i9 & 4096) != 0) {
                if ((i8 & 384) == 0) {
                    i24 |= composerD.R(function1) ? 256 : 128;
                }
                if ((i9 & 8192) != 0) {
                    if ((i8 & 3072) == 0) {
                        i24 |= composerD.changed(bVar) ? 2048 : 1024;
                    }
                    if ((i9 & 16384) != 0) {
                        if ((i8 & 24576) == 0) {
                            i24 |= composerD.changed(cVar) ? 16384 : 8192;
                        }
                        if ((i9 & 32768) != 0) {
                            i26 = i24 | 196608;
                        } else {
                            i25 = i24;
                            if ((i8 & 196608) == 0) {
                                if (composerD.changed(oVar2)) {
                                    i27 = 131072;
                                } else {
                                    i27 = 65536;
                                }
                                i26 = i25 | i27;
                            } else {
                                i26 = i25;
                            }
                        }
                        if ((i9 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i28 = 1048576;
                            } else {
                                i28 = 524288;
                            }
                            i26 |= i28;
                        }
                        i29 = i26;
                        if ((i10 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (composerD.g(z8, i10 & 1)) {
                            if (i16 != 0) {
                                i31 = 0;
                            } else {
                                i31 = i17;
                            }
                            if (i19 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (d.P()) {
                                d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                            }
                            if (i31 >= 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (!z9) {
                                f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                            }
                            i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                            if (i32 == 32) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO = composerD.O();
                            if (z10) {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            }
                            int i31118 = i10 >> 3;
                            i33 = i31118 & 14;
                            int i31119 = i29 >> 15;
                            i34 = i10;
                            i35 = i31;
                            Function0<h0> function0K9 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO2);
                            }
                            p0 p0Var9 = (p0) objO2;
                            if (i32 == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            }
                            int i311110 = i34 >> 9;
                            int i311111 = i29 << 15;
                            g0 g0VarA9 = Function0.a(function0K9, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var9, (Function0) objO3, composerD, (i34 & 65520) | (i311110 & 458752) | (i311110 & 3670016) | ((i29 << 21) & 29360128) | (i311111 & 234881024) | (i311111 & 1879048192), i31119 & 14);
                            float f16 = fH;
                            j1Var2 = j1.Vertical;
                            if (j1Var == j1Var2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            LazyLayoutSemanticState lazyLayoutSemanticStateA9 = w0.a(d1Var2, z12, composerD, i33);
                            if (i32 == 32) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((i34 & 458752) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | z13;
                            objO4 = composerD.O();
                            if (z15) {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            } else {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            }
                            j1 j1Var11 = (j1) objO4;
                            sVar = (s) composerD.p(u.c());
                            if (i32 == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zChanged = z16 | composerD.changed(sVar);
                            objO5 = composerD.O();
                            if (zChanged) {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            } else {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            }
                            r rVar9 = (r) objO5;
                            if (z7) {
                                composerD.v(-853761213);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                                composerD.t();
                            } else {
                                composerD.v(-853331429);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            Modifier modifierC9 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K9, lazyLayoutSemanticStateA9, j1Var, z7, z6, composerD, (i31118 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                            if (j1Var == j1Var2) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            Modifier modifierA9 = w2.a(c0.m(modifierC9, d1Var2, z17, p0Var9, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var11, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar9);
                            d1Var2 = d1Var2;
                            aVar2 = aVar;
                            p006j0.Function0.b(function0K9, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA9, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA9, composerD, 0, 0);
                            composer2 = composerD;
                            if (d.P()) {
                                d.X();
                            }
                            f7 = f16;
                            i30 = i35;
                        } else {
                            aVar2 = aVar;
                            composer2 = composerD;
                            composer2.r();
                            f7 = f6;
                            i30 = i17;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            final p2.a aVar11 = aVar2;
                            d3VarF.a(new Function2() { // from class: k0.h
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar11, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i24 |= 24576;
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i311112 = i10 >> 3;
                        i33 = i311112 & 14;
                        int i311113 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K10 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var10 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i311114 = i34 >> 9;
                        int i311115 = i29 << 15;
                        g0 g0VarA10 = Function0.a(function0K10, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var10, (Function0) objO3, composerD, (i34 & 65520) | (i311114 & 458752) | (i311114 & 3670016) | ((i29 << 21) & 29360128) | (i311115 & 234881024) | (i311115 & 1879048192), i311113 & 14);
                        float f17 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA10 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var12 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar10 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC10 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K10, lazyLayoutSemanticStateA10, j1Var, z7, z6, composerD, (i311112 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA10 = w2.a(c0.m(modifierC10, d1Var2, z17, p0Var10, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var12, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar10);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K10, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA10, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA10, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f17;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar12 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar12, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 3072;
                if ((i9 & 16384) != 0) {
                    if ((i8 & 24576) == 0) {
                        i24 |= composerD.changed(cVar) ? 16384 : 8192;
                    }
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i311116 = i10 >> 3;
                        i33 = i311116 & 14;
                        int i311117 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K11 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var11 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i311118 = i34 >> 9;
                        int i311119 = i29 << 15;
                        g0 g0VarA11 = Function0.a(function0K11, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var11, (Function0) objO3, composerD, (i34 & 65520) | (i311118 & 458752) | (i311118 & 3670016) | ((i29 << 21) & 29360128) | (i311119 & 234881024) | (i311119 & 1879048192), i311117 & 14);
                        float f18 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA11 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var13 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar11 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC11 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K11, lazyLayoutSemanticStateA11, j1Var, z7, z6, composerD, (i311116 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA11 = w2.a(c0.m(modifierC11, d1Var2, z17, p0Var11, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var13, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar11);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K11, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA11, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA11, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f18;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar13 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar13, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i3111110 = i10 >> 3;
                    i33 = i3111110 & 14;
                    int i3111111 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K12 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var12 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i3111112 = i34 >> 9;
                    int i3111113 = i29 << 15;
                    g0 g0VarA12 = Function0.a(function0K12, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var12, (Function0) objO3, composerD, (i34 & 65520) | (i3111112 & 458752) | (i3111112 & 3670016) | ((i29 << 21) & 29360128) | (i3111113 & 234881024) | (i3111113 & 1879048192), i3111111 & 14);
                    float f19 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA12 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var14 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar12 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC12 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K12, lazyLayoutSemanticStateA12, j1Var, z7, z6, composerD, (i3111110 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA12 = w2.a(c0.m(modifierC12, d1Var2, z17, p0Var12, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var14, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar12);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K12, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA12, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA12, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f19;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar14 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar14, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 384;
            if ((i9 & 8192) != 0) {
                if ((i8 & 3072) == 0) {
                    i24 |= composerD.changed(bVar) ? 2048 : 1024;
                }
                if ((i9 & 16384) != 0) {
                    if ((i8 & 24576) == 0) {
                        i24 |= composerD.changed(cVar) ? 16384 : 8192;
                    }
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i3111114 = i10 >> 3;
                        i33 = i3111114 & 14;
                        int i3111115 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K13 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var13 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i3111116 = i34 >> 9;
                        int i3111117 = i29 << 15;
                        g0 g0VarA13 = Function0.a(function0K13, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var13, (Function0) objO3, composerD, (i34 & 65520) | (i3111116 & 458752) | (i3111116 & 3670016) | ((i29 << 21) & 29360128) | (i3111117 & 234881024) | (i3111117 & 1879048192), i3111115 & 14);
                        float f110 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA13 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var15 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar13 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC13 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K13, lazyLayoutSemanticStateA13, j1Var, z7, z6, composerD, (i3111114 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA13 = w2.a(c0.m(modifierC13, d1Var2, z17, p0Var13, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var15, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar13);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K13, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA13, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA13, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f110;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar15 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar15, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i3111118 = i10 >> 3;
                    i33 = i3111118 & 14;
                    int i3111119 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K14 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var14 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i31111110 = i34 >> 9;
                    int i31111111 = i29 << 15;
                    g0 g0VarA14 = Function0.a(function0K14, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var14, (Function0) objO3, composerD, (i34 & 65520) | (i31111110 & 458752) | (i31111110 & 3670016) | ((i29 << 21) & 29360128) | (i31111111 & 234881024) | (i31111111 & 1879048192), i3111119 & 14);
                    float f111 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA14 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var16 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar14 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC14 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K14, lazyLayoutSemanticStateA14, j1Var, z7, z6, composerD, (i3111118 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA14 = w2.a(c0.m(modifierC14, d1Var2, z17, p0Var14, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var16, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar14);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K14, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA14, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA14, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f111;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar16 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar16, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 3072;
            if ((i9 & 16384) != 0) {
                if ((i8 & 24576) == 0) {
                    i24 |= composerD.changed(cVar) ? 16384 : 8192;
                }
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i31111112 = i10 >> 3;
                    i33 = i31111112 & 14;
                    int i31111113 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K15 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var15 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i31111114 = i34 >> 9;
                    int i31111115 = i29 << 15;
                    g0 g0VarA15 = Function0.a(function0K15, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var15, (Function0) objO3, composerD, (i34 & 65520) | (i31111114 & 458752) | (i31111114 & 3670016) | ((i29 << 21) & 29360128) | (i31111115 & 234881024) | (i31111115 & 1879048192), i31111113 & 14);
                    float f112 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA15 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var17 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar15 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC15 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K15, lazyLayoutSemanticStateA15, j1Var, z7, z6, composerD, (i31111112 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA15 = w2.a(c0.m(modifierC15, d1Var2, z17, p0Var15, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var17, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar15);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K15, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA15, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA15, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f112;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar17 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar17, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i9 & 32768) != 0) {
                i26 = i24 | 196608;
            } else {
                i25 = i24;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(oVar2)) {
                        i27 = 131072;
                    } else {
                        i27 = 65536;
                    }
                    i26 = i25 | i27;
                } else {
                    i26 = i25;
                }
            }
            if ((i9 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i26 |= i28;
            }
            i29 = i26;
            if ((i10 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i10 & 1)) {
                if (i16 != 0) {
                    i31 = 0;
                } else {
                    i31 = i17;
                }
                if (i19 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (d.P()) {
                    d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                }
                if (i31 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                }
                i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i32 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                }
                int i31111116 = i10 >> 3;
                i33 = i31111116 & 14;
                int i31111117 = i29 >> 15;
                i34 = i10;
                i35 = i31;
                Function0<h0> function0K16 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0 p0Var16 = (p0) objO2;
                if (i32 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                }
                int i31111118 = i34 >> 9;
                int i31111119 = i29 << 15;
                g0 g0VarA16 = Function0.a(function0K16, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var16, (Function0) objO3, composerD, (i34 & 65520) | (i31111118 & 458752) | (i31111118 & 3670016) | ((i29 << 21) & 29360128) | (i31111119 & 234881024) | (i31111119 & 1879048192), i31111117 & 14);
                float f113 = fH;
                j1Var2 = j1.Vertical;
                if (j1Var == j1Var2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                LazyLayoutSemanticState lazyLayoutSemanticStateA16 = w0.a(d1Var2, z12, composerD, i33);
                if (i32 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i34 & 458752) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objO4 = composerD.O();
                if (z15) {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                } else {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                }
                j1 j1Var18 = (j1) objO4;
                sVar = (s) composerD.p(u.c());
                if (i32 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zChanged = z16 | composerD.changed(sVar);
                objO5 = composerD.O();
                if (zChanged) {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                } else {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                }
                r rVar16 = (r) objO5;
                if (z7) {
                    composerD.v(-853761213);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                    composerD.t();
                } else {
                    composerD.v(-853331429);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierC16 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K16, lazyLayoutSemanticStateA16, j1Var, z7, z6, composerD, (i31111116 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                if (j1Var == j1Var2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                Modifier modifierA16 = w2.a(c0.m(modifierC16, d1Var2, z17, p0Var16, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var18, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar16);
                d1Var2 = d1Var2;
                aVar2 = aVar;
                p006j0.Function0.b(function0K16, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA16, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA16, composerD, 0, 0);
                composer2 = composerD;
                if (d.P()) {
                    d.X();
                }
                f7 = f113;
                i30 = i35;
            } else {
                aVar2 = aVar;
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                i30 = i17;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final p2.a aVar18 = aVar2;
                d3VarF.a(new Function2() { // from class: k0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar18, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        if ((i9 & 8) != 0) {
            i10 |= 3072;
        } else if ((i7 & 3072) == 0) {
            if (composerD.w(z6)) {
                i11 = 2048;
            } else {
                i11 = 1024;
            }
            i10 |= i11;
        }
        if ((i9 & 16) != 0) {
            i10 |= 24576;
        } else if ((i7 & 24576) == 0) {
            if (composerD.z(j1Var.ordinal())) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i10 |= i12;
        }
        if ((i9 & 32) != 0) {
            i10 |= 196608;
        } else if ((i7 & 196608) == 0) {
            if (composerD.changed(f2Var)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i10 |= i13;
        }
        if ((i9 & 64) != 0) {
            i10 |= 1572864;
        } else if ((i7 & 1572864) == 0) {
            if (composerD.w(z7)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i10 |= i14;
        }
        if ((i9 & 128) != 0) {
            if ((12582912 & i7) == 0) {
                if (composerD.changed(overscrollEffect)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i10 |= i15;
            }
            i16 = i9 & 256;
            if (i16 != 0) {
                i10 |= 100663296;
                i17 = i6;
            } else {
                i17 = i6;
                if ((i7 & 100663296) == 0) {
                    if (composerD.z(i17)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i10 |= i18;
                }
            }
            i19 = i9 & 512;
            if (i19 != 0) {
                i10 |= 805306368;
            } else if ((i7 & 805306368) == 0) {
                if (composerD.x(f6)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i10 |= i20;
            }
            if ((i9 & 1024) != 0) {
                i21 = i8 | 6;
            } else if ((i8 & 6) == 0) {
                if (composerD.changed(oVar)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i8 | i22;
            } else {
                i21 = i8;
            }
            if ((i9 & 2048) != 0) {
                i21 |= 48;
            } else if ((i8 & 48) == 0) {
                if (composerD.R(aVar)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i21 |= i23;
            }
            i24 = i21;
            if ((i9 & 4096) != 0) {
                if ((i8 & 384) == 0) {
                    i24 |= composerD.R(function1) ? 256 : 128;
                }
                if ((i9 & 8192) != 0) {
                    if ((i8 & 3072) == 0) {
                        i24 |= composerD.changed(bVar) ? 2048 : 1024;
                    }
                    if ((i9 & 16384) != 0) {
                        if ((i8 & 24576) == 0) {
                            i24 |= composerD.changed(cVar) ? 16384 : 8192;
                        }
                        if ((i9 & 32768) != 0) {
                            i26 = i24 | 196608;
                        } else {
                            i25 = i24;
                            if ((i8 & 196608) == 0) {
                                if (composerD.changed(oVar2)) {
                                    i27 = 131072;
                                } else {
                                    i27 = 65536;
                                }
                                i26 = i25 | i27;
                            } else {
                                i26 = i25;
                            }
                        }
                        if ((i9 & 65536) != 0) {
                            i26 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (composerD.R(function4)) {
                                i28 = 1048576;
                            } else {
                                i28 = 524288;
                            }
                            i26 |= i28;
                        }
                        i29 = i26;
                        if ((i10 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (composerD.g(z8, i10 & 1)) {
                            if (i16 != 0) {
                                i31 = 0;
                            } else {
                                i31 = i17;
                            }
                            if (i19 != 0) {
                                fH = h.h(0);
                            } else {
                                fH = f6;
                            }
                            if (d.P()) {
                                d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                            }
                            if (i31 >= 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (!z9) {
                                f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                            }
                            i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                            if (i32 == 32) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO = composerD.O();
                            if (z10) {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            } else {
                                objO = new Function0() { // from class: k0.f
                                    public final Object invoke() {
                                        return Integer.valueOf(k.g(d1Var2));
                                    }
                                };
                                composerD.I(objO);
                            }
                            int i311111110 = i10 >> 3;
                            i33 = i311111110 & 14;
                            int i311111111 = i29 >> 15;
                            i34 = i10;
                            i35 = i31;
                            Function0<h0> function0K17 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO2);
                            }
                            p0 p0Var17 = (p0) objO2;
                            if (i32 == 32) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            objO3 = composerD.O();
                            if (z11) {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            } else {
                                objO3 = new Function0() { // from class: k0.g
                                    public final Object invoke() {
                                        return Integer.valueOf(k.h(d1Var2));
                                    }
                                };
                                composerD.I(objO3);
                            }
                            int i311111112 = i34 >> 9;
                            int i311111113 = i29 << 15;
                            g0 g0VarA17 = Function0.a(function0K17, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var17, (Function0) objO3, composerD, (i34 & 65520) | (i311111112 & 458752) | (i311111112 & 3670016) | ((i29 << 21) & 29360128) | (i311111113 & 234881024) | (i311111113 & 1879048192), i311111111 & 14);
                            float f114 = fH;
                            j1Var2 = j1.Vertical;
                            if (j1Var == j1Var2) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            LazyLayoutSemanticState lazyLayoutSemanticStateA17 = w0.a(d1Var2, z12, composerD, i33);
                            if (i32 == 32) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if ((i34 & 458752) == 131072) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            z15 = z14 | z13;
                            objO4 = composerD.O();
                            if (z15) {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            } else {
                                objO4 = new j1(f2Var, d1Var2);
                                composerD.I(objO4);
                            }
                            j1 j1Var19 = (j1) objO4;
                            sVar = (s) composerD.p(u.c());
                            if (i32 == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            zChanged = z16 | composerD.changed(sVar);
                            objO5 = composerD.O();
                            if (zChanged) {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            } else {
                                objO5 = new r(d1Var2, sVar);
                                composerD.I(objO5);
                            }
                            r rVar17 = (r) objO5;
                            if (z7) {
                                composerD.v(-853761213);
                                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                                composerD.t();
                            } else {
                                composerD.v(-853331429);
                                composerD.t();
                                modifierB = Modifier.INSTANCE;
                            }
                            Modifier modifierC17 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K17, lazyLayoutSemanticStateA17, j1Var, z7, z6, composerD, (i311111110 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                            if (j1Var == j1Var2) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            Modifier modifierA17 = w2.a(c0.m(modifierC17, d1Var2, z17, p0Var17, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var19, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar17);
                            d1Var2 = d1Var2;
                            aVar2 = aVar;
                            p006j0.Function0.b(function0K17, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA17, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA17, composerD, 0, 0);
                            composer2 = composerD;
                            if (d.P()) {
                                d.X();
                            }
                            f7 = f114;
                            i30 = i35;
                        } else {
                            aVar2 = aVar;
                            composer2 = composerD;
                            composer2.r();
                            f7 = f6;
                            i30 = i17;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            final p2.a aVar19 = aVar2;
                            d3VarF.a(new Function2() { // from class: k0.h
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar19, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i24 |= 24576;
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i311111114 = i10 >> 3;
                        i33 = i311111114 & 14;
                        int i311111115 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K18 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311111115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var18 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i311111116 = i34 >> 9;
                        int i311111117 = i29 << 15;
                        g0 g0VarA18 = Function0.a(function0K18, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var18, (Function0) objO3, composerD, (i34 & 65520) | (i311111116 & 458752) | (i311111116 & 3670016) | ((i29 << 21) & 29360128) | (i311111117 & 234881024) | (i311111117 & 1879048192), i311111115 & 14);
                        float f115 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA18 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var110 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar18 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC18 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K18, lazyLayoutSemanticStateA18, j1Var, z7, z6, composerD, (i311111114 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA18 = w2.a(c0.m(modifierC18, d1Var2, z17, p0Var18, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var110, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar18);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K18, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA18, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA18, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f115;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar110 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar110, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 3072;
                if ((i9 & 16384) != 0) {
                    if ((i8 & 24576) == 0) {
                        i24 |= composerD.changed(cVar) ? 16384 : 8192;
                    }
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i311111118 = i10 >> 3;
                        i33 = i311111118 & 14;
                        int i311111119 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K19 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311111119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var19 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i3111111110 = i34 >> 9;
                        int i3111111111 = i29 << 15;
                        g0 g0VarA19 = Function0.a(function0K19, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var19, (Function0) objO3, composerD, (i34 & 65520) | (i3111111110 & 458752) | (i3111111110 & 3670016) | ((i29 << 21) & 29360128) | (i3111111111 & 234881024) | (i3111111111 & 1879048192), i311111119 & 14);
                        float f116 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA19 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var111 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar19 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC19 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K19, lazyLayoutSemanticStateA19, j1Var, z7, z6, composerD, (i311111118 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA19 = w2.a(c0.m(modifierC19, d1Var2, z17, p0Var19, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var111, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar19);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K19, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA19, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA19, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f116;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar111 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar111, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i3111111112 = i10 >> 3;
                    i33 = i3111111112 & 14;
                    int i3111111113 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K110 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111111113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var110 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i3111111114 = i34 >> 9;
                    int i3111111115 = i29 << 15;
                    g0 g0VarA110 = Function0.a(function0K110, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var110, (Function0) objO3, composerD, (i34 & 65520) | (i3111111114 & 458752) | (i3111111114 & 3670016) | ((i29 << 21) & 29360128) | (i3111111115 & 234881024) | (i3111111115 & 1879048192), i3111111113 & 14);
                    float f117 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA110 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var112 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar110 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC110 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K110, lazyLayoutSemanticStateA110, j1Var, z7, z6, composerD, (i3111111112 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA110 = w2.a(c0.m(modifierC110, d1Var2, z17, p0Var110, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var112, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar110);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K110, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA110, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA110, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f117;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar112 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar112, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 384;
            if ((i9 & 8192) != 0) {
                if ((i8 & 3072) == 0) {
                    i24 |= composerD.changed(bVar) ? 2048 : 1024;
                }
                if ((i9 & 16384) != 0) {
                    if ((i8 & 24576) == 0) {
                        i24 |= composerD.changed(cVar) ? 16384 : 8192;
                    }
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i3111111116 = i10 >> 3;
                        i33 = i3111111116 & 14;
                        int i3111111117 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K111 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111111117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var111 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i3111111118 = i34 >> 9;
                        int i3111111119 = i29 << 15;
                        g0 g0VarA111 = Function0.a(function0K111, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var111, (Function0) objO3, composerD, (i34 & 65520) | (i3111111118 & 458752) | (i3111111118 & 3670016) | ((i29 << 21) & 29360128) | (i3111111119 & 234881024) | (i3111111119 & 1879048192), i3111111117 & 14);
                        float f118 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA111 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var113 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar111 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC111 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K111, lazyLayoutSemanticStateA111, j1Var, z7, z6, composerD, (i3111111116 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA111 = w2.a(c0.m(modifierC111, d1Var2, z17, p0Var111, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var113, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar111);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K111, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA111, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA111, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f118;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar113 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar113, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i31111111110 = i10 >> 3;
                    i33 = i31111111110 & 14;
                    int i31111111111 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K112 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var112 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i31111111112 = i34 >> 9;
                    int i31111111113 = i29 << 15;
                    g0 g0VarA112 = Function0.a(function0K112, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var112, (Function0) objO3, composerD, (i34 & 65520) | (i31111111112 & 458752) | (i31111111112 & 3670016) | ((i29 << 21) & 29360128) | (i31111111113 & 234881024) | (i31111111113 & 1879048192), i31111111111 & 14);
                    float f119 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA112 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var114 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar112 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC112 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K112, lazyLayoutSemanticStateA112, j1Var, z7, z6, composerD, (i31111111110 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA112 = w2.a(c0.m(modifierC112, d1Var2, z17, p0Var112, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var114, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar112);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K112, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA112, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA112, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f119;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar114 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar114, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 3072;
            if ((i9 & 16384) != 0) {
                if ((i8 & 24576) == 0) {
                    i24 |= composerD.changed(cVar) ? 16384 : 8192;
                }
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i31111111114 = i10 >> 3;
                    i33 = i31111111114 & 14;
                    int i31111111115 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K113 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111111115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var113 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i31111111116 = i34 >> 9;
                    int i31111111117 = i29 << 15;
                    g0 g0VarA113 = Function0.a(function0K113, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var113, (Function0) objO3, composerD, (i34 & 65520) | (i31111111116 & 458752) | (i31111111116 & 3670016) | ((i29 << 21) & 29360128) | (i31111111117 & 234881024) | (i31111111117 & 1879048192), i31111111115 & 14);
                    float f1110 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA113 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var115 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar113 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC113 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K113, lazyLayoutSemanticStateA113, j1Var, z7, z6, composerD, (i31111111114 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA113 = w2.a(c0.m(modifierC113, d1Var2, z17, p0Var113, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var115, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar113);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K113, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA113, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA113, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f1110;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar115 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar115, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i9 & 32768) != 0) {
                i26 = i24 | 196608;
            } else {
                i25 = i24;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(oVar2)) {
                        i27 = 131072;
                    } else {
                        i27 = 65536;
                    }
                    i26 = i25 | i27;
                } else {
                    i26 = i25;
                }
            }
            if ((i9 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i26 |= i28;
            }
            i29 = i26;
            if ((i10 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i10 & 1)) {
                if (i16 != 0) {
                    i31 = 0;
                } else {
                    i31 = i17;
                }
                if (i19 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (d.P()) {
                    d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                }
                if (i31 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                }
                i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i32 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                }
                int i31111111118 = i10 >> 3;
                i33 = i31111111118 & 14;
                int i31111111119 = i29 >> 15;
                i34 = i10;
                i35 = i31;
                Function0<h0> function0K114 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111111119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0 p0Var114 = (p0) objO2;
                if (i32 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                }
                int i311111111110 = i34 >> 9;
                int i311111111111 = i29 << 15;
                g0 g0VarA114 = Function0.a(function0K114, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var114, (Function0) objO3, composerD, (i34 & 65520) | (i311111111110 & 458752) | (i311111111110 & 3670016) | ((i29 << 21) & 29360128) | (i311111111111 & 234881024) | (i311111111111 & 1879048192), i31111111119 & 14);
                float f1111 = fH;
                j1Var2 = j1.Vertical;
                if (j1Var == j1Var2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                LazyLayoutSemanticState lazyLayoutSemanticStateA114 = w0.a(d1Var2, z12, composerD, i33);
                if (i32 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i34 & 458752) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objO4 = composerD.O();
                if (z15) {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                } else {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                }
                j1 j1Var116 = (j1) objO4;
                sVar = (s) composerD.p(u.c());
                if (i32 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zChanged = z16 | composerD.changed(sVar);
                objO5 = composerD.O();
                if (zChanged) {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                } else {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                }
                r rVar114 = (r) objO5;
                if (z7) {
                    composerD.v(-853761213);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                    composerD.t();
                } else {
                    composerD.v(-853331429);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierC114 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K114, lazyLayoutSemanticStateA114, j1Var, z7, z6, composerD, (i31111111118 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                if (j1Var == j1Var2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                Modifier modifierA114 = w2.a(c0.m(modifierC114, d1Var2, z17, p0Var114, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var116, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar114);
                d1Var2 = d1Var2;
                aVar2 = aVar;
                p006j0.Function0.b(function0K114, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA114, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA114, composerD, 0, 0);
                composer2 = composerD;
                if (d.P()) {
                    d.X();
                }
                f7 = f1111;
                i30 = i35;
            } else {
                aVar2 = aVar;
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                i30 = i17;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final p2.a aVar116 = aVar2;
                d3VarF.a(new Function2() { // from class: k0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar116, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 12582912;
        i16 = i9 & 256;
        if (i16 != 0) {
            i10 |= 100663296;
            i17 = i6;
        } else {
            i17 = i6;
            if ((i7 & 100663296) == 0) {
                if (composerD.z(i17)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i10 |= i18;
            }
        }
        i19 = i9 & 512;
        if (i19 != 0) {
            i10 |= 805306368;
        } else if ((i7 & 805306368) == 0) {
            if (composerD.x(f6)) {
                i20 = 536870912;
            } else {
                i20 = 268435456;
            }
            i10 |= i20;
        }
        if ((i9 & 1024) != 0) {
            i21 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            if (composerD.changed(oVar)) {
                i22 = 4;
            } else {
                i22 = 2;
            }
            i21 = i8 | i22;
        } else {
            i21 = i8;
        }
        if ((i9 & 2048) != 0) {
            i21 |= 48;
        } else if ((i8 & 48) == 0) {
            if (composerD.R(aVar)) {
                i23 = 32;
            } else {
                i23 = 16;
            }
            i21 |= i23;
        }
        i24 = i21;
        if ((i9 & 4096) != 0) {
            if ((i8 & 384) == 0) {
                i24 |= composerD.R(function1) ? 256 : 128;
            }
            if ((i9 & 8192) != 0) {
                if ((i8 & 3072) == 0) {
                    i24 |= composerD.changed(bVar) ? 2048 : 1024;
                }
                if ((i9 & 16384) != 0) {
                    if ((i8 & 24576) == 0) {
                        i24 |= composerD.changed(cVar) ? 16384 : 8192;
                    }
                    if ((i9 & 32768) != 0) {
                        i26 = i24 | 196608;
                    } else {
                        i25 = i24;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(oVar2)) {
                                i27 = 131072;
                            } else {
                                i27 = 65536;
                            }
                            i26 = i25 | i27;
                        } else {
                            i26 = i25;
                        }
                    }
                    if ((i9 & 65536) != 0) {
                        i26 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (composerD.R(function4)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i26 |= i28;
                    }
                    i29 = i26;
                    if ((i10 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (composerD.g(z8, i10 & 1)) {
                        if (i16 != 0) {
                            i31 = 0;
                        } else {
                            i31 = i17;
                        }
                        if (i19 != 0) {
                            fH = h.h(0);
                        } else {
                            fH = f6;
                        }
                        if (d.P()) {
                            d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                        }
                        if (i31 >= 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z9) {
                            f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                        }
                        i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        if (i32 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO = composerD.O();
                        if (z10) {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function0() { // from class: k0.f
                                public final Object invoke() {
                                    return Integer.valueOf(k.g(d1Var2));
                                }
                            };
                            composerD.I(objO);
                        }
                        int i311111111112 = i10 >> 3;
                        i33 = i311111111112 & 14;
                        int i311111111113 = i29 >> 15;
                        i34 = i10;
                        i35 = i31;
                        Function0<h0> function0K115 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311111111113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO2);
                        }
                        p0 p0Var115 = (p0) objO2;
                        if (i32 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function0() { // from class: k0.g
                                public final Object invoke() {
                                    return Integer.valueOf(k.h(d1Var2));
                                }
                            };
                            composerD.I(objO3);
                        }
                        int i311111111114 = i34 >> 9;
                        int i311111111115 = i29 << 15;
                        g0 g0VarA115 = Function0.a(function0K115, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var115, (Function0) objO3, composerD, (i34 & 65520) | (i311111111114 & 458752) | (i311111111114 & 3670016) | ((i29 << 21) & 29360128) | (i311111111115 & 234881024) | (i311111111115 & 1879048192), i311111111113 & 14);
                        float f1112 = fH;
                        j1Var2 = j1.Vertical;
                        if (j1Var == j1Var2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        LazyLayoutSemanticState lazyLayoutSemanticStateA115 = w0.a(d1Var2, z12, composerD, i33);
                        if (i32 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if ((i34 & 458752) == 131072) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14 | z13;
                        objO4 = composerD.O();
                        if (z15) {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        } else {
                            objO4 = new j1(f2Var, d1Var2);
                            composerD.I(objO4);
                        }
                        j1 j1Var117 = (j1) objO4;
                        sVar = (s) composerD.p(u.c());
                        if (i32 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        zChanged = z16 | composerD.changed(sVar);
                        objO5 = composerD.O();
                        if (zChanged) {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        } else {
                            objO5 = new r(d1Var2, sVar);
                            composerD.I(objO5);
                        }
                        r rVar115 = (r) objO5;
                        if (z7) {
                            composerD.v(-853761213);
                            modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                            composerD.t();
                        } else {
                            composerD.v(-853331429);
                            composerD.t();
                            modifierB = Modifier.INSTANCE;
                        }
                        Modifier modifierC115 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K115, lazyLayoutSemanticStateA115, j1Var, z7, z6, composerD, (i311111111112 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                        if (j1Var == j1Var2) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        Modifier modifierA115 = w2.a(c0.m(modifierC115, d1Var2, z17, p0Var115, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var117, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar115);
                        d1Var2 = d1Var2;
                        aVar2 = aVar;
                        p006j0.Function0.b(function0K115, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA115, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA115, composerD, 0, 0);
                        composer2 = composerD;
                        if (d.P()) {
                            d.X();
                        }
                        f7 = f1112;
                        i30 = i35;
                    } else {
                        aVar2 = aVar;
                        composer2 = composerD;
                        composer2.r();
                        f7 = f6;
                        i30 = i17;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final p2.a aVar117 = aVar2;
                        d3VarF.a(new Function2() { // from class: k0.h
                            public final Object invoke(Object obj, Object obj2) {
                                return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar117, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i311111111116 = i10 >> 3;
                    i33 = i311111111116 & 14;
                    int i311111111117 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K116 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311111111117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var116 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i311111111118 = i34 >> 9;
                    int i311111111119 = i29 << 15;
                    g0 g0VarA116 = Function0.a(function0K116, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var116, (Function0) objO3, composerD, (i34 & 65520) | (i311111111118 & 458752) | (i311111111118 & 3670016) | ((i29 << 21) & 29360128) | (i311111111119 & 234881024) | (i311111111119 & 1879048192), i311111111117 & 14);
                    float f1113 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA116 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var118 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar116 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC116 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K116, lazyLayoutSemanticStateA116, j1Var, z7, z6, composerD, (i311111111116 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA116 = w2.a(c0.m(modifierC116, d1Var2, z17, p0Var116, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var118, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar116);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K116, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA116, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA116, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f1113;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar118 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar118, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 3072;
            if ((i9 & 16384) != 0) {
                if ((i8 & 24576) == 0) {
                    i24 |= composerD.changed(cVar) ? 16384 : 8192;
                }
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i3111111111110 = i10 >> 3;
                    i33 = i3111111111110 & 14;
                    int i3111111111111 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K117 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111111111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var117 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i3111111111112 = i34 >> 9;
                    int i3111111111113 = i29 << 15;
                    g0 g0VarA117 = Function0.a(function0K117, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var117, (Function0) objO3, composerD, (i34 & 65520) | (i3111111111112 & 458752) | (i3111111111112 & 3670016) | ((i29 << 21) & 29360128) | (i3111111111113 & 234881024) | (i3111111111113 & 1879048192), i3111111111111 & 14);
                    float f1114 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA117 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var119 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar117 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC117 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K117, lazyLayoutSemanticStateA117, j1Var, z7, z6, composerD, (i3111111111110 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA117 = w2.a(c0.m(modifierC117, d1Var2, z17, p0Var117, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var119, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar117);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K117, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA117, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA117, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f1114;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar119 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar119, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i9 & 32768) != 0) {
                i26 = i24 | 196608;
            } else {
                i25 = i24;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(oVar2)) {
                        i27 = 131072;
                    } else {
                        i27 = 65536;
                    }
                    i26 = i25 | i27;
                } else {
                    i26 = i25;
                }
            }
            if ((i9 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i26 |= i28;
            }
            i29 = i26;
            if ((i10 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i10 & 1)) {
                if (i16 != 0) {
                    i31 = 0;
                } else {
                    i31 = i17;
                }
                if (i19 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (d.P()) {
                    d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                }
                if (i31 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                }
                i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i32 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                }
                int i3111111111114 = i10 >> 3;
                i33 = i3111111111114 & 14;
                int i3111111111115 = i29 >> 15;
                i34 = i10;
                i35 = i31;
                Function0<h0> function0K118 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111111111115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0 p0Var118 = (p0) objO2;
                if (i32 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                }
                int i3111111111116 = i34 >> 9;
                int i3111111111117 = i29 << 15;
                g0 g0VarA118 = Function0.a(function0K118, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var118, (Function0) objO3, composerD, (i34 & 65520) | (i3111111111116 & 458752) | (i3111111111116 & 3670016) | ((i29 << 21) & 29360128) | (i3111111111117 & 234881024) | (i3111111111117 & 1879048192), i3111111111115 & 14);
                float f1115 = fH;
                j1Var2 = j1.Vertical;
                if (j1Var == j1Var2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                LazyLayoutSemanticState lazyLayoutSemanticStateA118 = w0.a(d1Var2, z12, composerD, i33);
                if (i32 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i34 & 458752) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objO4 = composerD.O();
                if (z15) {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                } else {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                }
                j1 j1Var1110 = (j1) objO4;
                sVar = (s) composerD.p(u.c());
                if (i32 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zChanged = z16 | composerD.changed(sVar);
                objO5 = composerD.O();
                if (zChanged) {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                } else {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                }
                r rVar118 = (r) objO5;
                if (z7) {
                    composerD.v(-853761213);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                    composerD.t();
                } else {
                    composerD.v(-853331429);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierC118 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K118, lazyLayoutSemanticStateA118, j1Var, z7, z6, composerD, (i3111111111114 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                if (j1Var == j1Var2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                Modifier modifierA118 = w2.a(c0.m(modifierC118, d1Var2, z17, p0Var118, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var1110, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar118);
                d1Var2 = d1Var2;
                aVar2 = aVar;
                p006j0.Function0.b(function0K118, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA118, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA118, composerD, 0, 0);
                composer2 = composerD;
                if (d.P()) {
                    d.X();
                }
                f7 = f1115;
                i30 = i35;
            } else {
                aVar2 = aVar;
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                i30 = i17;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final p2.a aVar1110 = aVar2;
                d3VarF.a(new Function2() { // from class: k0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar1110, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i24 |= 384;
        if ((i9 & 8192) != 0) {
            if ((i8 & 3072) == 0) {
                i24 |= composerD.changed(bVar) ? 2048 : 1024;
            }
            if ((i9 & 16384) != 0) {
                if ((i8 & 24576) == 0) {
                    i24 |= composerD.changed(cVar) ? 16384 : 8192;
                }
                if ((i9 & 32768) != 0) {
                    i26 = i24 | 196608;
                } else {
                    i25 = i24;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(oVar2)) {
                            i27 = 131072;
                        } else {
                            i27 = 65536;
                        }
                        i26 = i25 | i27;
                    } else {
                        i26 = i25;
                    }
                }
                if ((i9 & 65536) != 0) {
                    i26 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (composerD.R(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i26 |= i28;
                }
                i29 = i26;
                if ((i10 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (composerD.g(z8, i10 & 1)) {
                    if (i16 != 0) {
                        i31 = 0;
                    } else {
                        i31 = i17;
                    }
                    if (i19 != 0) {
                        fH = h.h(0);
                    } else {
                        fH = f6;
                    }
                    if (d.P()) {
                        d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                    }
                    if (i31 >= 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                    }
                    i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    if (i32 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO = composerD.O();
                    if (z10) {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: k0.f
                            public final Object invoke() {
                                return Integer.valueOf(k.g(d1Var2));
                            }
                        };
                        composerD.I(objO);
                    }
                    int i3111111111118 = i10 >> 3;
                    i33 = i3111111111118 & 14;
                    int i3111111111119 = i29 >> 15;
                    i34 = i10;
                    i35 = i31;
                    Function0<h0> function0K119 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i3111111111119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO2);
                    }
                    p0 p0Var119 = (p0) objO2;
                    if (i32 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: k0.g
                            public final Object invoke() {
                                return Integer.valueOf(k.h(d1Var2));
                            }
                        };
                        composerD.I(objO3);
                    }
                    int i31111111111110 = i34 >> 9;
                    int i31111111111111 = i29 << 15;
                    g0 g0VarA119 = Function0.a(function0K119, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var119, (Function0) objO3, composerD, (i34 & 65520) | (i31111111111110 & 458752) | (i31111111111110 & 3670016) | ((i29 << 21) & 29360128) | (i31111111111111 & 234881024) | (i31111111111111 & 1879048192), i3111111111119 & 14);
                    float f1116 = fH;
                    j1Var2 = j1.Vertical;
                    if (j1Var == j1Var2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    LazyLayoutSemanticState lazyLayoutSemanticStateA119 = w0.a(d1Var2, z12, composerD, i33);
                    if (i32 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i34 & 458752) == 131072) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = z14 | z13;
                    objO4 = composerD.O();
                    if (z15) {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    } else {
                        objO4 = new j1(f2Var, d1Var2);
                        composerD.I(objO4);
                    }
                    j1 j1Var1111 = (j1) objO4;
                    sVar = (s) composerD.p(u.c());
                    if (i32 == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    zChanged = z16 | composerD.changed(sVar);
                    objO5 = composerD.O();
                    if (zChanged) {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    } else {
                        objO5 = new r(d1Var2, sVar);
                        composerD.I(objO5);
                    }
                    r rVar119 = (r) objO5;
                    if (z7) {
                        composerD.v(-853761213);
                        modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                        composerD.t();
                    } else {
                        composerD.v(-853331429);
                        composerD.t();
                        modifierB = Modifier.INSTANCE;
                    }
                    Modifier modifierC119 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K119, lazyLayoutSemanticStateA119, j1Var, z7, z6, composerD, (i3111111111118 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                    if (j1Var == j1Var2) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    Modifier modifierA119 = w2.a(c0.m(modifierC119, d1Var2, z17, p0Var119, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var1111, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar119);
                    d1Var2 = d1Var2;
                    aVar2 = aVar;
                    p006j0.Function0.b(function0K119, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA119, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA119, composerD, 0, 0);
                    composer2 = composerD;
                    if (d.P()) {
                        d.X();
                    }
                    f7 = f1116;
                    i30 = i35;
                } else {
                    aVar2 = aVar;
                    composer2 = composerD;
                    composer2.r();
                    f7 = f6;
                    i30 = i17;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final p2.a aVar1111 = aVar2;
                    d3VarF.a(new Function2() { // from class: k0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar1111, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i9 & 32768) != 0) {
                i26 = i24 | 196608;
            } else {
                i25 = i24;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(oVar2)) {
                        i27 = 131072;
                    } else {
                        i27 = 65536;
                    }
                    i26 = i25 | i27;
                } else {
                    i26 = i25;
                }
            }
            if ((i9 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i26 |= i28;
            }
            i29 = i26;
            if ((i10 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i10 & 1)) {
                if (i16 != 0) {
                    i31 = 0;
                } else {
                    i31 = i17;
                }
                if (i19 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (d.P()) {
                    d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                }
                if (i31 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                }
                i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i32 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                }
                int i31111111111112 = i10 >> 3;
                i33 = i31111111111112 & 14;
                int i31111111111113 = i29 >> 15;
                i34 = i10;
                i35 = i31;
                Function0<h0> function0K1110 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111111111113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0 p0Var1110 = (p0) objO2;
                if (i32 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                }
                int i31111111111114 = i34 >> 9;
                int i31111111111115 = i29 << 15;
                g0 g0VarA1110 = Function0.a(function0K1110, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var1110, (Function0) objO3, composerD, (i34 & 65520) | (i31111111111114 & 458752) | (i31111111111114 & 3670016) | ((i29 << 21) & 29360128) | (i31111111111115 & 234881024) | (i31111111111115 & 1879048192), i31111111111113 & 14);
                float f1117 = fH;
                j1Var2 = j1.Vertical;
                if (j1Var == j1Var2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                LazyLayoutSemanticState lazyLayoutSemanticStateA1110 = w0.a(d1Var2, z12, composerD, i33);
                if (i32 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i34 & 458752) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objO4 = composerD.O();
                if (z15) {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                } else {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                }
                j1 j1Var1112 = (j1) objO4;
                sVar = (s) composerD.p(u.c());
                if (i32 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zChanged = z16 | composerD.changed(sVar);
                objO5 = composerD.O();
                if (zChanged) {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                } else {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                }
                r rVar1110 = (r) objO5;
                if (z7) {
                    composerD.v(-853761213);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                    composerD.t();
                } else {
                    composerD.v(-853331429);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierC1110 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K1110, lazyLayoutSemanticStateA1110, j1Var, z7, z6, composerD, (i31111111111112 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                if (j1Var == j1Var2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                Modifier modifierA1110 = w2.a(c0.m(modifierC1110, d1Var2, z17, p0Var1110, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var1112, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar1110);
                d1Var2 = d1Var2;
                aVar2 = aVar;
                p006j0.Function0.b(function0K1110, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA1110, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA1110, composerD, 0, 0);
                composer2 = composerD;
                if (d.P()) {
                    d.X();
                }
                f7 = f1117;
                i30 = i35;
            } else {
                aVar2 = aVar;
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                i30 = i17;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final p2.a aVar1112 = aVar2;
                d3VarF.a(new Function2() { // from class: k0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar1112, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i24 |= 3072;
        if ((i9 & 16384) != 0) {
            if ((i8 & 24576) == 0) {
                i24 |= composerD.changed(cVar) ? 16384 : 8192;
            }
            if ((i9 & 32768) != 0) {
                i26 = i24 | 196608;
            } else {
                i25 = i24;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(oVar2)) {
                        i27 = 131072;
                    } else {
                        i27 = 65536;
                    }
                    i26 = i25 | i27;
                } else {
                    i26 = i25;
                }
            }
            if ((i9 & 65536) != 0) {
                i26 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (composerD.R(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i26 |= i28;
            }
            i29 = i26;
            if ((i10 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (composerD.g(z8, i10 & 1)) {
                if (i16 != 0) {
                    i31 = 0;
                } else {
                    i31 = i17;
                }
                if (i19 != 0) {
                    fH = h.h(0);
                } else {
                    fH = f6;
                }
                if (d.P()) {
                    d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
                }
                if (i31 >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9) {
                    f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
                }
                i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                if (i32 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO = composerD.O();
                if (z10) {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: k0.f
                        public final Object invoke() {
                            return Integer.valueOf(k.g(d1Var2));
                        }
                    };
                    composerD.I(objO);
                }
                int i31111111111116 = i10 >> 3;
                i33 = i31111111111116 & 14;
                int i31111111111117 = i29 >> 15;
                i34 = i10;
                i35 = i31;
                Function0<h0> function0K1111 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i31111111111117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO2);
                }
                p0 p0Var1111 = (p0) objO2;
                if (i32 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: k0.g
                        public final Object invoke() {
                            return Integer.valueOf(k.h(d1Var2));
                        }
                    };
                    composerD.I(objO3);
                }
                int i31111111111118 = i34 >> 9;
                int i31111111111119 = i29 << 15;
                g0 g0VarA1111 = Function0.a(function0K1111, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var1111, (Function0) objO3, composerD, (i34 & 65520) | (i31111111111118 & 458752) | (i31111111111118 & 3670016) | ((i29 << 21) & 29360128) | (i31111111111119 & 234881024) | (i31111111111119 & 1879048192), i31111111111117 & 14);
                float f1118 = fH;
                j1Var2 = j1.Vertical;
                if (j1Var == j1Var2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                LazyLayoutSemanticState lazyLayoutSemanticStateA1111 = w0.a(d1Var2, z12, composerD, i33);
                if (i32 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i34 & 458752) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z14 | z13;
                objO4 = composerD.O();
                if (z15) {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                } else {
                    objO4 = new j1(f2Var, d1Var2);
                    composerD.I(objO4);
                }
                j1 j1Var1113 = (j1) objO4;
                sVar = (s) composerD.p(u.c());
                if (i32 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zChanged = z16 | composerD.changed(sVar);
                objO5 = composerD.O();
                if (zChanged) {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                } else {
                    objO5 = new r(d1Var2, sVar);
                    composerD.I(objO5);
                }
                r rVar1111 = (r) objO5;
                if (z7) {
                    composerD.v(-853761213);
                    modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                    composerD.t();
                } else {
                    composerD.v(-853331429);
                    composerD.t();
                    modifierB = Modifier.INSTANCE;
                }
                Modifier modifierC1111 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K1111, lazyLayoutSemanticStateA1111, j1Var, z7, z6, composerD, (i31111111111116 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
                if (j1Var == j1Var2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                Modifier modifierA1111 = w2.a(c0.m(modifierC1111, d1Var2, z17, p0Var1111, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var1113, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar1111);
                d1Var2 = d1Var2;
                aVar2 = aVar;
                p006j0.Function0.b(function0K1111, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA1111, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA1111, composerD, 0, 0);
                composer2 = composerD;
                if (d.P()) {
                    d.X();
                }
                f7 = f1118;
                i30 = i35;
            } else {
                aVar2 = aVar;
                composer2 = composerD;
                composer2.r();
                f7 = f6;
                i30 = i17;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final p2.a aVar1113 = aVar2;
                d3VarF.a(new Function2() { // from class: k0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar1113, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i24 |= 24576;
        if ((i9 & 32768) != 0) {
            i26 = i24 | 196608;
        } else {
            i25 = i24;
            if ((i8 & 196608) == 0) {
                if (composerD.changed(oVar2)) {
                    i27 = 131072;
                } else {
                    i27 = 65536;
                }
                i26 = i25 | i27;
            } else {
                i26 = i25;
            }
        }
        if ((i9 & 65536) != 0) {
            i26 |= 1572864;
        } else if ((i8 & 1572864) == 0) {
            if (composerD.R(function4)) {
                i28 = 1048576;
            } else {
                i28 = 524288;
            }
            i26 |= i28;
        }
        i29 = i26;
        if ((i10 & 306783379) == 306783378) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (composerD.g(z8, i10 & 1)) {
            if (i16 != 0) {
                i31 = 0;
            } else {
                i31 = i17;
            }
            if (i19 != 0) {
                fH = h.h(0);
            } else {
                fH = f6;
            }
            if (d.P()) {
                d.Y(-572816025, i10, i29, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:102)");
            }
            if (i31 >= 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!z9) {
                f0.e.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i31);
            }
            i32 = i10 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
            if (i32 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO = composerD.O();
            if (z10) {
                objO = new Function0() { // from class: k0.f
                    public final Object invoke() {
                        return Integer.valueOf(k.g(d1Var2));
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: k0.f
                    public final Object invoke() {
                        return Integer.valueOf(k.g(d1Var2));
                    }
                };
                composerD.I(objO);
            }
            int i311111111111110 = i10 >> 3;
            i33 = i311111111111110 & 14;
            int i311111111111111 = i29 >> 15;
            i34 = i10;
            i35 = i31;
            Function0<h0> function0K1112 = k(d1Var2, function4, function1, (Function0) objO, composerD, i33 | (i311111111111111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896));
            objO2 = composerD.O();
            companion = Composer.INSTANCE;
            if (objO2 == companion.a()) {
                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO2);
            }
            p0 p0Var1112 = (p0) objO2;
            if (i32 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            objO3 = composerD.O();
            if (z11) {
                objO3 = new Function0() { // from class: k0.g
                    public final Object invoke() {
                        return Integer.valueOf(k.h(d1Var2));
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: k0.g
                    public final Object invoke() {
                        return Integer.valueOf(k.h(d1Var2));
                    }
                };
                composerD.I(objO3);
            }
            int i311111111111112 = i34 >> 9;
            int i311111111111113 = i29 << 15;
            g0 g0VarA1112 = Function0.a(function0K1112, d1Var2, r2Var, z6, j1Var, i35, fH, oVar, bVar, cVar, oVar2, p0Var1112, (Function0) objO3, composerD, (i34 & 65520) | (i311111111111112 & 458752) | (i311111111111112 & 3670016) | ((i29 << 21) & 29360128) | (i311111111111113 & 234881024) | (i311111111111113 & 1879048192), i311111111111111 & 14);
            float f1119 = fH;
            j1Var2 = j1.Vertical;
            if (j1Var == j1Var2) {
                z12 = true;
            } else {
                z12 = false;
            }
            LazyLayoutSemanticState lazyLayoutSemanticStateA1112 = w0.a(d1Var2, z12, composerD, i33);
            if (i32 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i34 & 458752) == 131072) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z14 | z13;
            objO4 = composerD.O();
            if (z15) {
                objO4 = new j1(f2Var, d1Var2);
                composerD.I(objO4);
            } else {
                objO4 = new j1(f2Var, d1Var2);
                composerD.I(objO4);
            }
            j1 j1Var1114 = (j1) objO4;
            sVar = (s) composerD.p(u.c());
            if (i32 == 32) {
                z16 = true;
            } else {
                z16 = false;
            }
            zChanged = z16 | composerD.changed(sVar);
            objO5 = composerD.O();
            if (zChanged) {
                objO5 = new r(d1Var2, sVar);
                composerD.I(objO5);
            } else {
                objO5 = new r(d1Var2, sVar);
                composerD.I(objO5);
            }
            r rVar1112 = (r) objO5;
            if (z7) {
                composerD.v(-853761213);
                modifierB = androidx.compose.foundation.lazy.layout.d.b(Modifier.INSTANCE, p.a(d1Var2, i35, composerD, i33 | ((i34 >> 21) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA)), d1Var2.getBeyondBoundsInfo(), z6, j1Var);
                composerD.t();
            } else {
                composerD.v(-853331429);
                composerD.t();
                modifierB = Modifier.INSTANCE;
            }
            Modifier modifierC1112 = l.c(modifier.then(d1Var2.getRemeasurementModifier()).then(d1Var2.getAwaitLayoutModifier()), function0K1112, lazyLayoutSemanticStateA1112, j1Var, z7, z6, composerD, (i311111111111110 & 7168) | ((i34 >> 6) & 57344) | ((i34 << 6) & 458752));
            if (j1Var == j1Var2) {
                z17 = true;
            } else {
                z17 = false;
            }
            Modifier modifierA1112 = w2.a(c0.m(modifierC1112, d1Var2, z17, p0Var1112, z7).then(modifierB), d1Var2, j1Var, z7, z6, j1Var1114, d1Var2.getInternalInteractionSource(), false, overscrollEffect, rVar1112);
            d1Var2 = d1Var2;
            aVar2 = aVar;
            p006j0.Function0.b(function0K1112, androidx.compose.ui.input.nestedscroll.a.b(j(modifierA1112, d1Var2), aVar2, null, 2, null), d1Var2.getPrefetchState(), g0VarA1112, composerD, 0, 0);
            composer2 = composerD;
            if (d.P()) {
                d.X();
            }
            f7 = f1119;
            i30 = i35;
        } else {
            aVar2 = aVar;
            composer2 = composerD;
            composer2.r();
            f7 = f6;
            i30 = i17;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            final p2.a aVar1114 = aVar2;
            d3VarF.a(new Function2() { // from class: k0.h
                public final Object invoke(Object obj, Object obj2) {
                    return k.i(modifier, d1Var2, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i30, f7, oVar, aVar1114, function1, bVar, cVar, oVar2, function4, i7, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(d1 d1Var) {
        return d1Var.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(d1 d1Var) {
        return d1Var.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, d1 d1Var, r2 r2Var, boolean z6, j1 j1Var, f2 f2Var, boolean z7, OverscrollEffect overscrollEffect, int i6, float f6, o oVar, p2.a aVar, Function1 function1, e.b bVar, e.c cVar, o oVar2, Function4 function4, int i7, int i8, int i9, Composer composer, int i10) {
        f(modifier, d1Var, r2Var, z6, j1Var, f2Var, z7, overscrollEffect, i6, f6, oVar, aVar, function1, bVar, cVar, oVar2, function4, composer, k2.a(i7 | 1), k2.a(i8), i9);
        return Unit.INSTANCE;
    }

    private static final Modifier j(Modifier modifier, d1 d1Var) {
        return modifier.then(t0.c(Modifier.INSTANCE, d1Var, new a(d1Var)));
    }

    private static final Function0<h0> k(final d1 d1Var, Function4<? super r0, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Function1<? super Integer, ? extends Object> function1, final Function0<Integer> function0, Composer composer, int i6) {
        if (d.P()) {
            d.Y(1052364153, i6, -1, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:258)");
        }
        final n3 n3VarO = d0.o(function4, composer, (i6 >> 3) & 14);
        final n3 n3VarO2 = d0.o(function1, composer, (i6 >> 6) & 14);
        boolean zChanged = ((((i6 & 14) ^ 6) > 4 && composer.changed(d1Var)) || (i6 & 6) == 4) | composer.changed(n3VarO) | composer.changed(n3VarO2) | ((((i6 & 7168) ^ 3072) > 2048 && composer.changed(function0)) || (i6 & 3072) == 2048);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            final n3 n3VarD = d0.d(d0.n(), new Function0() { // from class: k0.i
                public final Object invoke() {
                    return k.l(n3VarO, n3VarO2, function0);
                }
            });
            objO = new PropertyReference0Impl(d0.d(d0.n(), new Function0() { // from class: k0.j
                public final Object invoke() {
                    return k.m(n3VarD, d1Var);
                }
            })) { // from class: k0.k.b
                public Object get() {
                    return ((n3) ((CallableReference) this).receiver).getValue();
                }
            };
            composer.I(objO);
        }
        KProperty0 kProperty0 = (KProperty0) objO;
        if (d.P()) {
            d.X();
        }
        return kProperty0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 l(n3 n3Var, n3 n3Var2, Function0 function0) {
        return new f0((Function4) n3Var.getValue(), (Function1) n3Var2.getValue(), ((Number) function0.invoke()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 m(n3 n3Var, d1 d1Var) {
        f0 f0Var = (f0) n3Var.getValue();
        return new h0(d1Var, f0Var, new l1(d1Var.C(), f0Var));
    }
}
