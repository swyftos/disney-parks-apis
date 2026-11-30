package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.j3;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001;B\u007f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ}\u0010\u001c\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0004*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000208038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106¨\u0006<"}, d2 = {"Landroidx/compose/foundation/f0;", "Lz2/h;", "Landroidx/compose/foundation/c;", "Lkotlin/Function0;", "", "onClick", "", "onLongClickLabel", "onLongClick", "onDoubleClick", "", "hapticFeedbackEnabled", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "useLocalIndication", "enabled", "onClickLabel", "Lg3/j;", "role", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLf0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Lg3/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F3", "()V", "Lt2/v0;", "e3", "()Lt2/v0;", "H3", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lf0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Lg3/j;)V", "Lg3/g0;", "c3", "(Lg3/g0;)V", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "r3", "(Landroid/view/KeyEvent;)Z", "s3", "q3", "x2", "y", "Ljava/lang/String;", "z", "Lkotlin/jvm/functions/Function0;", "A", "B", "Z", "E3", "()Z", "G3", "(Z)V", "Landroidx/collection/m0;", "Lkotlinx/coroutines/f2;", "C", "Landroidx/collection/m0;", "longKeyPressJobs", "Landroidx/compose/foundation/f0$a;", "D", "doubleKeyClickStates", "a", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n+ 2 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1799:1\n397#2,3:1800\n354#2,6:1803\n364#2,3:1810\n367#2,9:1814\n400#2:1823\n397#2,3:1824\n354#2,6:1827\n364#2,3:1834\n367#2,9:1838\n400#2:1847\n1399#3:1809\n1270#3:1813\n1399#3:1833\n1270#3:1837\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n*L\n1308#1:1800,3\n1308#1:1803,6\n1308#1:1810,3\n1308#1:1814,9\n1308#1:1823\n1312#1:1824,3\n1312#1:1827,6\n1312#1:1834,3\n1312#1:1838,9\n1312#1:1847\n1308#1:1809\n1308#1:1813\n1312#1:1833\n1312#1:1837\n*E\n"})
final class f0 extends androidx.compose.foundation.c implements z2.h {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @Nullable
    private Function0<Unit> onDoubleClick;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean hapticFeedbackEnabled;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final androidx.collection.m0<kotlinx.coroutines.f2> longKeyPressJobs;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final androidx.collection.m0<a> doubleKeyClickStates;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private String onLongClickLabel;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function0<Unit> onLongClick;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/f0$a;", "", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Lkotlinx/coroutines/f2;)V", "a", "Lkotlinx/coroutines/f2;", "b", "()Lkotlinx/coroutines/f2;", "", "Z", "()Z", "c", "(Z)V", "doubleTapMinTimeMillisElapsed", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final kotlinx.coroutines.f2 job;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean doubleTapMinTimeMillisElapsed;

        public a(@NotNull kotlinx.coroutines.f2 f2Var) {
            this.job = f2Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDoubleTapMinTimeMillisElapsed() {
            return this.doubleTapMinTimeMillisElapsed;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final kotlinx.coroutines.f2 getJob() {
            return this.job;
        }

        public final void c(boolean z5) {
            this.doubleTapMinTimeMillisElapsed = z5;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "offset", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3", f = "Clickable.kt", i = {}, l = {1121}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function3<p001d0.k1, h2.e, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f3116o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f3117p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            /* synthetic */ long f3118q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ f0 f3119r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f0 f0Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f3119r = f0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m10invoked4ec7I((p001d0.k1) obj, ((h2.e) obj2).getPackedValue(), (Continuation) obj3);
            }

            /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m10invoked4ec7I(p001d0.k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f3119r, continuation);
                aVar.f3117p = k1Var;
                aVar.f3118q = j6;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f3116o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p001d0.k1 k1Var = (p001d0.k1) this.f3117p;
                    long j6 = this.f3118q;
                    if (this.f3119r.getEnabled()) {
                        f0 f0Var = this.f3119r;
                        this.f3116o = 1;
                        if (f0Var.l3(k1Var, j6, this) == coroutine_suspended) {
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
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(f0 f0Var, h2.e eVar) {
            Function0 function0 = f0Var.onDoubleClick;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(f0 f0Var, h2.e eVar) {
            Function0 function0 = f0Var.onLongClick;
            if (function0 != null) {
                function0.invoke();
            }
            if (f0Var.getHapticFeedbackEnabled()) {
                ((o2.a) z2.i.a(f0Var, androidx.compose.ui.platform.g1.j())).a(o2.b.INSTANCE.f());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(f0 f0Var, h2.e eVar) {
            if (f0Var.getEnabled()) {
                f0Var.k3().invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            Function1 function1;
            Function1 function2;
            if (!f0.this.getEnabled() || f0.this.onDoubleClick == null) {
                function1 = null;
            } else {
                final f0 f0Var = f0.this;
                function1 = new Function1() { // from class: androidx.compose.foundation.g0
                    public final Object invoke(Object obj) {
                        return f0.b.d(f0Var, (h2.e) obj);
                    }
                };
            }
            if (!f0.this.getEnabled() || f0.this.onLongClick == null) {
                function2 = null;
            } else {
                final f0 f0Var2 = f0.this;
                function2 = new Function1() { // from class: androidx.compose.foundation.h0
                    public final Object invoke(Object obj) {
                        return f0.b.e(f0Var2, (h2.e) obj);
                    }
                };
            }
            a aVar = new a(f0.this, null);
            final f0 f0Var3 = f0.this;
            Object objJ = p001d0.e2.j(j0Var, function1, function2, aVar, new Function1() { // from class: androidx.compose.foundation.i0
                public final Object invoke(Object obj) {
                    return f0.b.f(f0Var3, (h2.e) obj);
                }
            }, continuation);
            return objJ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJ : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyDownEvent$1", f = "Clickable.kt", i = {}, l = {1212}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f3120o;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f3120o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                long jF = ((j3) z2.i.a(f0.this, androidx.compose.ui.platform.g1.s())).f();
                this.f3120o = 1;
                if (kotlinx.coroutines.z0.b(jF, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Function0 function0 = f0.this.onLongClick;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyUpEvent$2", f = "Clickable.kt", i = {0, 0}, l = {1268, 1272}, m = "invokeSuspend", n = {"minTime", "timeout"}, s = {"J$0", "J$1"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f3122o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        long f3123p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f3124q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f3126s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j6, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f3126s = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new d(this.f3126s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
        
            if (kotlinx.coroutines.z0.b(r4 - r6, r10) == r0) goto L18;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.f3124q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L63
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                long r4 = r10.f3123p
                long r6 = r10.f3122o
                kotlin.ResultKt.throwOnFailure(r11)
                goto L46
            L22:
                kotlin.ResultKt.throwOnFailure(r11)
                androidx.compose.foundation.f0 r11 = androidx.compose.foundation.f0.this
                n1.w2 r1 = androidx.compose.ui.platform.g1.s()
                java.lang.Object r11 = z2.i.a(r11, r1)
                androidx.compose.ui.platform.j3 r11 = (androidx.compose.ui.platform.j3) r11
                long r6 = r11.a()
                long r4 = r11.e()
                r10.f3122o = r6
                r10.f3123p = r4
                r10.f3124q = r3
                java.lang.Object r11 = kotlinx.coroutines.z0.b(r6, r10)
                if (r11 != r0) goto L46
                goto L62
            L46:
                androidx.compose.foundation.f0 r11 = androidx.compose.foundation.f0.this
                androidx.collection.m0 r11 = androidx.compose.foundation.f0.A3(r11)
                long r8 = r10.f3126s
                java.lang.Object r11 = r11.b(r8)
                androidx.compose.foundation.f0$a r11 = (androidx.compose.foundation.f0.a) r11
                if (r11 == 0) goto L59
                r11.c(r3)
            L59:
                long r4 = r4 - r6
                r10.f3124q = r2
                java.lang.Object r11 = kotlinx.coroutines.z0.b(r4, r10)
                if (r11 != r0) goto L63
            L62:
                return r0
            L63:
                androidx.compose.foundation.f0 r10 = androidx.compose.foundation.f0.this
                kotlin.jvm.functions.Function0 r10 = r10.k3()
                r10.invoke()
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.f0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ f0(Function0 function0, String str, Function0 function1, Function0 function2, boolean z5, f0.m mVar, k1 k1Var, boolean z6, boolean z7, String str2, p002g3.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, str, function1, function2, z5, mVar, k1Var, z6, z7, str2, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D3(f0 f0Var) {
        Function0<Unit> function0 = f0Var.onLongClick;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004a A[LOOP:0: B:5:0x0018->B:15:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:2: B:20:0x0065->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0056 A[EDGE_INSN: B:34:0x0056->B:17:0x0056 BREAK  A[LOOP:0: B:5:0x0018->B:15:0x004a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[EDGE_INSN: B:39:0x0099->B:31:0x0099 BREAK  A[LOOP:2: B:20:0x0065->B:30:0x0096], SYNTHETIC] */
    private final void F3() {
        long j6;
        long j7;
        long j8;
        androidx.collection.m0<kotlinx.coroutines.f2> m0Var = this.longKeyPressJobs;
        Object[] objArr = m0Var.values;
        long[] jArr = m0Var.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            j6 = 128;
            j7 = 255;
            while (true) {
                long j9 = jArr[i6];
                j8 = -9187201950435737472L;
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i6 != length) {
                        break;
                        break;
                    }
                    i6++;
                } else {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j9 & 255) < 128) {
                            kotlinx.coroutines.f2.a.b((kotlinx.coroutines.f2) objArr[(i6 << 3) + i8], (CancellationException) null, 1, (Object) null);
                        }
                        j9 >>= 8;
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
        } else {
            j6 = 128;
            j7 = 255;
            j8 = -9187201950435737472L;
        }
        m0Var.g();
        androidx.collection.m0<a> m0Var2 = this.doubleKeyClickStates;
        Object[] objArr2 = m0Var2.values;
        long[] jArr2 = m0Var2.metadata;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i9 = 0;
            while (true) {
                long j10 = jArr2[i9];
                if ((((~j10) << 7) & j10 & j8) == j8) {
                    if (i9 != length2) {
                        break;
                        break;
                    }
                    i9++;
                } else {
                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((j10 & j7) < j6) {
                            kotlinx.coroutines.f2.a.b(((a) objArr2[(i9 << 3) + i11]).getJob(), (CancellationException) null, 1, (Object) null);
                        }
                        j10 >>= 8;
                    }
                    if (i10 != 8) {
                        break;
                    } else if (i9 != length2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
        }
        m0Var2.g();
    }

    /* JADX INFO: renamed from: E3, reason: from getter */
    public final boolean getHapticFeedbackEnabled() {
        return this.hapticFeedbackEnabled;
    }

    public final void G3(boolean z5) {
        this.hapticFeedbackEnabled = z5;
    }

    public final void H3(@NotNull Function0<Unit> onClick, @Nullable String onLongClickLabel, @Nullable Function0<Unit> onLongClick, @Nullable Function0<Unit> onDoubleClick, @Nullable f0.m interactionSource, @Nullable k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, @Nullable String onClickLabel, @Nullable p002g3.j role) {
        boolean z5;
        if (!Intrinsics.areEqual(this.onLongClickLabel, onLongClickLabel)) {
            this.onLongClickLabel = onLongClickLabel;
            z2.d2.b(this);
        }
        if ((this.onLongClick == null) != (onLongClick == null)) {
            g3();
            z2.d2.b(this);
            z5 = true;
        } else {
            z5 = false;
        }
        this.onLongClick = onLongClick;
        if ((this.onDoubleClick == null) != (onDoubleClick == null)) {
            z5 = true;
        }
        this.onDoubleClick = onDoubleClick;
        boolean z6 = getEnabled() == enabled ? z5 : true;
        y3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, onClickLabel, role, onClick);
        if (z6) {
            w3();
        }
    }

    @Override // androidx.compose.foundation.c
    public void c3(@NotNull p002g3.g0 g0Var) {
        if (this.onLongClick != null) {
            p002g3.d0.F(g0Var, this.onLongClickLabel, new Function0() { // from class: androidx.compose.foundation.e0
                public final Object invoke() {
                    return Boolean.valueOf(f0.D3(this.f3106a));
                }
            });
        }
    }

    @Override // androidx.compose.foundation.c
    @NotNull
    public t2.v0 e3() {
        return t2.t0.a(new b());
    }

    @Override // androidx.compose.foundation.c
    protected void q3() {
        F3();
    }

    @Override // androidx.compose.foundation.c
    protected boolean r3(@NotNull KeyEvent event) {
        boolean z5;
        long jA = r2.d.a(event);
        if (this.onLongClick == null || this.longKeyPressJobs.b(jA) != null) {
            z5 = false;
        } else {
            this.longKeyPressJobs.q(jA, kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c(null), 3, (Object) null));
            z5 = true;
        }
        a aVarB = this.doubleKeyClickStates.b(jA);
        if (aVarB != null) {
            if (aVarB.getJob().isActive()) {
                kotlinx.coroutines.f2.a.b(aVarB.getJob(), (CancellationException) null, 1, (Object) null);
                if (!aVarB.getDoubleTapMinTimeMillisElapsed()) {
                    k3().invoke();
                    this.doubleKeyClickStates.n(jA);
                    return z5;
                }
            } else {
                this.doubleKeyClickStates.n(jA);
            }
        }
        return z5;
    }

    @Override // androidx.compose.foundation.c
    protected boolean s3(@NotNull KeyEvent event) {
        Function0<Unit> function0;
        long jA = r2.d.a(event);
        boolean z5 = false;
        if (this.longKeyPressJobs.b(jA) != null) {
            kotlinx.coroutines.f2 f2VarB = this.longKeyPressJobs.b(jA);
            if (f2VarB != null) {
                if (f2VarB.isActive()) {
                    kotlinx.coroutines.f2.a.b(f2VarB, (CancellationException) null, 1, (Object) null);
                } else {
                    z5 = true;
                }
            }
            this.longKeyPressJobs.n(jA);
        }
        if (this.onDoubleClick != null) {
            if (this.doubleKeyClickStates.b(jA) != null) {
                if (!z5 && (function0 = this.onDoubleClick) != null) {
                    function0.invoke();
                }
                this.doubleKeyClickStates.n(jA);
            } else if (!z5) {
                this.doubleKeyClickStates.q(jA, new a(kotlinx.coroutines.i.d(l2(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(jA, null), 3, (Object) null)));
            }
        } else if (!z5) {
            k3().invoke();
        }
        return true;
    }

    @Override // androidx.compose.ui.e.c
    public void x2() {
        super.x2();
        F3();
    }

    private f0(Function0<Unit> function0, String str, Function0<Unit> function1, Function0<Unit> function2, boolean z5, f0.m mVar, k1 k1Var, boolean z6, boolean z7, String str2, p002g3.j jVar) {
        super(mVar, k1Var, z6, z7, str2, jVar, function0, null);
        this.onLongClickLabel = str;
        this.onLongClick = function1;
        this.onDoubleClick = function2;
        this.hapticFeedbackEnabled = z5;
        this.longKeyPressJobs = androidx.collection.y.a();
        this.doubleKeyClickStates = androidx.collection.y.a();
    }
}
