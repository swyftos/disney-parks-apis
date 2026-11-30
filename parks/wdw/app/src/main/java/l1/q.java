package l1;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.r2;
import p008n1.y1;
import x3.y;
import x3.z;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%H\u0096@¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER+\u0010L\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u0018\"\u0004\bK\u0010BR+\u0010P\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010I\u001a\u0004\bN\u0010\u0018\"\u0004\bO\u0010BR\u0014\u0010R\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0018R\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0018R\u0014\u0010Z\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010,¨\u0006["}, d2 = {"Ll1/q;", "Lz2/m;", "Ls2/a;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Ll1/r;", "state", "Lx3/h;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLl1/r;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lh2/e;", "available", "a3", "(J)J", "", "velocity", "i3", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z2", "()F", "Y2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "X2", "v2", "()V", "Ls2/e;", "source", "P1", "(JI)J", "consumed", "g0", "(JJI)J", "Lx3/y;", "E0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q3", "c", "Z", "h3", "()Z", "m3", "(Z)V", "d", "Lkotlin/jvm/functions/Function0;", "getOnRefresh", "()Lkotlin/jvm/functions/Function0;", "l3", "(Lkotlin/jvm/functions/Function0;)V", "e", "getEnabled", "k3", "f", "Ll1/r;", "e3", "()Ll1/r;", "n3", "(Ll1/r;)V", "g", "F", "getThreshold-D9Ej5fM", "o3", "(F)V", "Lz2/j;", "h", "Lz2/j;", "nestedScrollNode", "<set-?>", "i", "Ln1/y1;", "g3", "p3", "verticalOffset", "j", "c3", "j3", "distancePulled", "b3", "adjustedDistancePulled", "", "f3", "()I", "thresholdPx", "d3", NotificationCompat.CATEGORY_PROGRESS, "q2", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,755:1\n81#2:756\n114#2,2:757\n81#2:759\n114#2,2:760\n1#3:762\n69#4:763\n69#4:766\n70#5:764\n70#5:767\n53#5,3:770\n22#6:765\n22#6:768\n30#7:769\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n*L\n246#1:756\n246#1:757,2\n247#1:759\n247#1:760,2\n269#1:763\n316#1:766\n269#1:764\n316#1:767\n322#1:770,3\n269#1:765\n316#1:768\n322#1:769\n*E\n"})
public final class q extends z2.m implements s2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isRefreshing;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> onRefresh;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private r state;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float threshold;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private z2.j nestedScrollNode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 verticalOffset;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 distancePulled;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {}, l = {384}, m = "animateToHidden", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17382o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f17384q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17382o = obj;
            this.f17384q |= androidx.customview.widget.a.INVALID_ID;
            return q.this.X2(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {}, l = {371}, m = "animateToThreshold", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17385o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f17387q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17385o = obj;
            this.f17387q |= androidx.customview.widget.a.INVALID_ID;
            return q.this.Y2(this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onAttach$1", f = "PullToRefresh.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17388o;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f17388o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                r state = q.this.getState();
                float f6 = q.this.getIsRefreshing() ? 1.0f : 0.0f;
                this.f17388o = 1;
                if (state.d(f6, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPostScroll$1", f = "PullToRefresh.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17390o;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f17390o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!q.this.getState().c()) {
                    r state = q.this.getState();
                    float fG3 = q.this.g3() / q.this.f3();
                    this.f17390o = 1;
                    if (state.d(fG3, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {}, l = {298}, m = "onPreFling-QWom1Mo", n = {}, s = {})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f17392o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f17393p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f17395r;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17393p = obj;
            this.f17395r |= androidx.customview.widget.a.INVALID_ID;
            return q.this.E0(0L, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {0}, l = {345}, m = "onRelease", n = {"consumed"}, s = {"F$0"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f17396o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f17397p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f17399r;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f17397p = obj;
            this.f17399r |= androidx.customview.widget.a.INVALID_ID;
            return q.this.i3(0.0f, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$update$1", f = "PullToRefresh.kt", i = {}, l = {304, 306}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f17400o;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new g(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.X2(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.Y2(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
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
                int r1 = r4.f17400o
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
                goto L3c
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                l1.q r5 = l1.q.this
                boolean r5 = r5.getIsRefreshing()
                if (r5 != 0) goto L31
                l1.q r5 = l1.q.this
                r4.f17400o = r3
                java.lang.Object r4 = l1.q.S2(r5, r4)
                if (r4 != r0) goto L3c
                goto L3b
            L31:
                l1.q r5 = l1.q.this
                r4.f17400o = r2
                java.lang.Object r4 = l1.q.T2(r5, r4)
                if (r4 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: l1.q.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ q(boolean z5, Function0 function0, boolean z6, r rVar, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z5, function0, z6, rVar, f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object X2(Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f17384q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f17384q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f17382o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f17384q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                r rVar = this.state;
                aVar.f17384q = 1;
                if (rVar.b(aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            j3(0.0f);
            p3(0.0f);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this.j3(0.0f);
            this.p3(0.0f);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Y2(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f17387q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f17387q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f17385o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f17387q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                r rVar = this.state;
                bVar.f17387q = 1;
                if (rVar.e(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (getIsAttached()) {
                j3(f3());
                p3(f3());
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (getIsAttached()) {
                j3(f3());
                p3(f3());
            }
            throw th;
        }
    }

    private final float Z2() {
        if (b3() <= f3()) {
            return b3();
        }
        float fCoerceIn = RangesKt.coerceIn(Math.abs(d3()) - 1.0f, 0.0f, 2.0f);
        return f3() + (f3() * (fCoerceIn - (((float) Math.pow(fCoerceIn, 2)) / 4)));
    }

    private final long a3(long available) {
        float fC3;
        if (this.isRefreshing) {
            fC3 = 0.0f;
        } else {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(c3() + Float.intBitsToFloat((int) (available & 4294967295L)), 0.0f);
            fC3 = fCoerceAtLeast - c3();
            j3(fCoerceAtLeast);
            p3(Z2());
        }
        return h2.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fC3)) & 4294967295L));
    }

    private final float b3() {
        return c3() * 0.5f;
    }

    private final float c3() {
        return this.distancePulled.a();
    }

    private final float d3() {
        return b3() / f3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f3() {
        return z2.k.l(this).r1(this.threshold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float g3() {
        return this.verticalOffset.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i3(float f6, Continuation<? super Float> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i6 = fVar.f17399r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f17399r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.f17397p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = fVar.f17399r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.isRefreshing) {
                return Boxing.boxFloat(0.0f);
            }
            if (b3() > f3()) {
                this.onRefresh.invoke();
            }
            if (c3() == 0.0f || f6 < 0.0f) {
                f6 = 0.0f;
            }
            fVar.f17396o = f6;
            fVar.f17399r = 1;
            if (X2(fVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f6 = fVar.f17396o;
            ResultKt.throwOnFailure(obj);
        }
        j3(0.0f);
        return Boxing.boxFloat(f6);
    }

    private final void j3(float f6) {
        this.distancePulled.o(f6);
    }

    private final void p3(float f6) {
        this.verticalOffset.o(f6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // s2.a
    @Nullable
    public Object E0(long j6, @NotNull Continuation<? super y> continuation) {
        e eVar;
        float f6;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i6 = eVar.f17395r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f17395r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objI3 = eVar.f17393p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f17395r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objI3);
            float fI = y.i(j6);
            eVar.f17392o = 0.0f;
            eVar.f17395r = 1;
            objI3 = i3(fI, eVar);
            if (objI3 == coroutine_suspended) {
                return coroutine_suspended;
            }
            f6 = 0.0f;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f6 = eVar.f17392o;
            ResultKt.throwOnFailure(objI3);
        }
        return y.b(z.a(f6, ((Number) objI3).floatValue()));
    }

    @Override // s2.a
    public long P1(long available, int source) {
        if (!this.state.c() && this.enabled) {
            return (!s2.e.e(source, s2.e.INSTANCE.c()) || Float.intBitsToFloat((int) (4294967295L & available)) >= 0.0f) ? h2.e.INSTANCE.c() : a3(available);
        }
        return h2.e.INSTANCE.c();
    }

    @NotNull
    /* JADX INFO: renamed from: e3, reason: from getter */
    public final r getState() {
        return this.state;
    }

    @Override // s2.a
    public long g0(long consumed, long available, int source) {
        if (!this.state.c() && this.enabled && s2.e.e(source, s2.e.INSTANCE.c())) {
            long jA3 = a3(available);
            kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new d(null), 3, (Object) null);
            return jA3;
        }
        return h2.e.INSTANCE.c();
    }

    /* JADX INFO: renamed from: h3, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    public final void k3(boolean z5) {
        this.enabled = z5;
    }

    public final void l3(@NotNull Function0<Unit> function0) {
        this.onRefresh = function0;
    }

    public final void m3(boolean z5) {
        this.isRefreshing = z5;
    }

    public final void n3(@NotNull r rVar) {
        this.state = rVar;
    }

    public final void o3(float f6) {
        this.threshold = f6;
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void q3() {
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new g(null), 3, (Object) null);
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        M2(this.nestedScrollNode);
        kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
        p3(this.isRefreshing ? f3() : 0.0f);
    }

    private q(boolean z5, Function0<Unit> function0, boolean z6, r rVar, float f6) {
        this.isRefreshing = z5;
        this.onRefresh = function0;
        this.enabled = z6;
        this.state = rVar;
        this.threshold = f6;
        this.nestedScrollNode = s2.d.c(this, null);
        this.verticalOffset = r2.a(0.0f);
        this.distancePulled = r2.a(0.0f);
    }
}
