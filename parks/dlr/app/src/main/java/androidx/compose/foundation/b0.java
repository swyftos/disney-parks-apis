package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.j3;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.PointerInputChange;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"JS\u0010#\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0004¢\u0006\u0004\b)\u0010(R\u001a\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\"R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/compose/foundation/b0;", "Landroidx/compose/foundation/c;", "Lf0/m;", "interactionSource", "Landroidx/compose/foundation/k1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Lg3/j;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lf0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Lg3/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx3/r;", "size", "Lh2/k;", "z3", "(J)J", "Lt2/v0;", "e3", "()Lt2/v0;", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "t0", "()V", "A3", "(Lf0/m;Landroidx/compose/foundation/k1;ZZLjava/lang/String;Lg3/j;Lkotlin/jvm/functions/Function0;)V", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "r3", "(Landroid/view/KeyEvent;)Z", "s3", "y", "Z", "isSuspendingPointerInputEnabled$annotations", "isSuspendingPointerInputEnabled", "Lt2/a0;", "z", "Lt2/a0;", "downEvent", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1799:1\n1#2:1800\n57#3:1801\n61#3:1806\n60#4:1802\n85#4:1805\n70#4:1807\n90#4:1810\n53#4,3:1812\n22#5:1803\n22#5:1808\n54#6:1804\n59#6:1809\n33#7:1811\n88#8:1815\n35#8,5:1816\n89#8:1821\n103#8:1822\n35#8,5:1823\n104#8:1828\n103#8:1829\n35#8,5:1830\n104#8:1835\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableNode\n*L\n975#1:1801\n976#1:1806\n975#1:1802\n975#1:1805\n976#1:1807\n976#1:1810\n977#1:1812,3\n975#1:1803\n976#1:1808\n975#1:1804\n976#1:1809\n977#1:1811\n1003#1:1815\n1003#1:1816,5\n1003#1:1821\n1015#1:1822\n1015#1:1823,5\n1015#1:1828\n1027#1:1829\n1027#1:1830,5\n1027#1:1835\n*E\n"})
public class b0 extends c {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final boolean isSuspendingPointerInputEnabled;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private PointerInputChange downEvent;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.b0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ld0/k1;", "Lh2/e;", "offset", "", "<anonymous>", "(Ld0/k1;Lh2/e;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.foundation.ClickableNode$createPointerInputNodeIfNeeded$1$1", f = "Clickable.kt", i = {}, l = {959}, m = "invokeSuspend", n = {}, s = {})
        static final class C0028a extends SuspendLambda implements Function3<p001d0.k1, h2.e, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f2992o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f2993p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            /* synthetic */ long f2994q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ b0 f2995r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0028a(b0 b0Var, Continuation<? super C0028a> continuation) {
                super(3, continuation);
                this.f2995r = b0Var;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m9invoked4ec7I((p001d0.k1) obj, ((h2.e) obj2).getPackedValue(), (Continuation) obj3);
            }

            /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m9invoked4ec7I(p001d0.k1 k1Var, long j6, Continuation<? super Unit> continuation) {
                C0028a c0028a = new C0028a(this.f2995r, continuation);
                c0028a.f2993p = k1Var;
                c0028a.f2994q = j6;
                return c0028a.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f2992o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p001d0.k1 k1Var = (p001d0.k1) this.f2993p;
                    long j6 = this.f2994q;
                    if (this.f2995r.getEnabled()) {
                        b0 b0Var = this.f2995r;
                        this.f2992o = 1;
                        if (b0Var.l3(k1Var, j6, this) == coroutine_suspended) {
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

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(b0 b0Var, h2.e eVar) {
            if (b0Var.getEnabled()) {
                b0Var.k3().invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            C0028a c0028a = new C0028a(b0.this, null);
            final b0 b0Var = b0.this;
            Object objI = p001d0.e2.i(j0Var, c0028a, new Function1() { // from class: androidx.compose.foundation.a0
                public final Object invoke(Object obj) {
                    return b0.a.b(b0Var, (h2.e) obj);
                }
            }, continuation);
            return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
        }
    }

    public /* synthetic */ b0(f0.m mVar, k1 k1Var, boolean z5, boolean z6, String str, p002g3.j jVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, k1Var, z5, z6, str, jVar, function0);
    }

    private final long z3(long size) {
        long jK0 = z2.k.l(this).K0(((j3) z2.i.a(this, androidx.compose.ui.platform.g1.s())).h());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jK0 >> 32)) - ((int) (size >> 32))) / 2.0f;
        return h2.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jK0 & 4294967295L)) - ((int) (size & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    public final void A3(@Nullable f0.m interactionSource, @Nullable k1 indicationNodeFactory, boolean useLocalIndication, boolean enabled, @Nullable String onClickLabel, @Nullable p002g3.j role, @NotNull Function0<Unit> onClick) {
        y3(interactionSource, indicationNodeFactory, useLocalIndication, enabled, onClickLabel, role, onClick);
    }

    @Override // androidx.compose.foundation.c, z2.x1
    public void d1(@NotNull t2.o pointerEvent, @NotNull t2.q pass, long bounds) {
        super.d1(pointerEvent, pass, bounds);
        if (this.isSuspendingPointerInputEnabled) {
            return;
        }
        int i6 = 0;
        if (pass != t2.q.Main) {
            if (pass != t2.q.Final || this.downEvent == null) {
                return;
            }
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            while (i6 < size) {
                PointerInputChange pointerInputChange = listC.get(i6);
                if (pointerInputChange.p() && !Intrinsics.areEqual(pointerInputChange, this.downEvent)) {
                    this.downEvent = null;
                    m3();
                    return;
                }
                i6++;
            }
            return;
        }
        PointerInputChange pointerInputChange2 = this.downEvent;
        if (pointerInputChange2 == null) {
            if (p001d0.e2.n(pointerEvent, true, false, 2, null)) {
                PointerInputChange pointerInputChange3 = pointerEvent.c().get(0);
                pointerInputChange3.a();
                this.downEvent = pointerInputChange3;
                if (getEnabled()) {
                    o3(pointerInputChange3.getPosition());
                    return;
                }
                return;
            }
            return;
        }
        List<PointerInputChange> listC2 = pointerEvent.c();
        int size2 = listC2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            if (!t2.p.c(listC2.get(i7))) {
                long jZ3 = z3(bounds);
                List<PointerInputChange> listC3 = pointerEvent.c();
                int size3 = listC3.size();
                while (i6 < size3) {
                    PointerInputChange pointerInputChange4 = listC3.get(i6);
                    if (pointerInputChange4.p() || t2.p.g(pointerInputChange4, bounds, jZ3)) {
                        this.downEvent = null;
                        m3();
                        return;
                    }
                    i6++;
                }
                return;
            }
        }
        pointerEvent.c().get(0).a();
        if (getEnabled()) {
            n3(pointerInputChange2.getPosition());
            k3().invoke();
        }
        this.downEvent = null;
    }

    @Override // androidx.compose.foundation.c
    @Nullable
    public t2.v0 e3() {
        if (this.isSuspendingPointerInputEnabled) {
            return t2.t0.a(new a());
        }
        return null;
    }

    @Override // androidx.compose.foundation.c
    protected final boolean r3(@NotNull KeyEvent event) {
        return false;
    }

    @Override // androidx.compose.foundation.c
    protected final boolean s3(@NotNull KeyEvent event) {
        k3().invoke();
        return true;
    }

    @Override // androidx.compose.foundation.c, z2.x1
    public void t0() {
        super.t0();
        if (this.downEvent != null) {
            this.downEvent = null;
            m3();
        }
    }

    private b0(f0.m mVar, k1 k1Var, boolean z5, boolean z6, String str, p002g3.j jVar, Function0<Unit> function0) {
        super(mVar, k1Var, z5, z6, str, jVar, function0, null);
        this.isSuspendingPointerInputEnabled = (j0.isDetectTapGesturesImmediateCoroutineDispatchEnabled && j0.isNonSuspendingPointerInputInClickableEnabled) ? false : true;
    }
}
