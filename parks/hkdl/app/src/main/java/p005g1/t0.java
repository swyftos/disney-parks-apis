package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.baidu.location.LocationConst;
import e0.d;
import e0.e;
import e0.g;
import e0.h;
import e0.j;
import e0.k;
import e0.o;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import ln0.i;
import p008k1.Function0;
import p008k1.n3;
import z.p3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001c"}, d2 = {"Lg1/t0;", "", "Lu3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Le0/k;", "interactionSource", "Lk1/n3;", "d", "(ZLe0/k;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "e", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1117:1\n1282#2,6:1118\n1282#2,6:1124\n1282#2,6:1130\n1282#2,6:1136\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonElevation\n*L\n949#1:1118,6\n950#1:1124,6\n992#1:1130,6\n994#1:1136,6\n*E\n"})
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ButtonElevation$animateElevation$1$1", f = "Button.kt", i = {}, l = {951}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14818j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k f14819k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f14820l;

        /* JADX INFO: renamed from: g1.t0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0197a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f14821a;

            C0197a(SnapshotStateList<j> snapshotStateList) {
                this.f14821a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f14821a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f14821a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f14821a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f14821a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f14821a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f14821a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f14821a.remove(((o.a) jVar).getPress());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14819k = kVar;
            this.f14820l = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14819k, this.f14820l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14818j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f14819k.c();
                C0197a c0197a = new C0197a(this.f14820l);
                this.f14818j = 1;
                if (iVarC.collect(c0197a, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", i = {}, l = {998, 1007}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14822j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<u3.h, z.o> f14823k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f14824l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f14825m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ t0 f14826n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ j f14827o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z.b<u3.h, z.o> bVar, float f6, boolean z6, t0 t0Var, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f14823k = bVar;
            this.f14824l = f6;
            this.f14825m = z6;
            this.f14826n = t0Var;
            this.f14827o = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f14823k, this.f14824l, this.f14825m, this.f14826n, this.f14827o, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.t(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (h1.j1.d(r7, r1, r3, r4, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14822j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!u3.h.l(this.f14823k.k().getValue(), this.f14824l)) {
                    if (this.f14825m) {
                        float value = this.f14823k.k().getValue();
                        j dVar = null;
                        if (u3.h.l(value, this.f14826n.pressedElevation)) {
                            dVar = new o.b(e2.e.INSTANCE.c(), null);
                        } else if (u3.h.l(value, this.f14826n.hoveredElevation)) {
                            dVar = new g();
                        } else if (u3.h.l(value, this.f14826n.focusedElevation)) {
                            dVar = new d();
                        }
                        z.b<u3.h, z.o> bVar = this.f14823k;
                        float f6 = this.f14824l;
                        j jVar = this.f14827o;
                        this.f14822j = 2;
                    } else {
                        z.b<u3.h, z.o> bVar2 = this.f14823k;
                        u3.h hVarE = u3.h.e(this.f14824l);
                        this.f14822j = 1;
                    }
                }
            } else {
                if (i6 != 1 && i6 != 2) {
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

    public /* synthetic */ t0(float f6, float f7, float f8, float f9, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10);
    }

    private final n3<u3.h> d(boolean z6, k kVar, Composer composer, int i6) {
        float f6;
        z.b bVar;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1312510462, i6, -1, "androidx.compose.material3.ButtonElevation.animateElevation (Button.kt:947)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = d0.f();
            composer.I(objO);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objO;
        boolean z7 = true;
        boolean z8 = (((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(kVar)) || (i6 & 48) == 32;
        Object objO2 = composer.O();
        if (z8 || objO2 == companion.a()) {
            objO2 = new a(kVar, snapshotStateList, null);
            composer.I(objO2);
        }
        Function0.g(kVar, (Function2) objO2, composer, (i6 >> 3) & 14);
        j jVar = (j) CollectionsKt.lastOrNull(snapshotStateList);
        if (!z6) {
            f6 = this.disabledElevation;
        } else if (jVar instanceof o.b) {
            f6 = this.pressedElevation;
        } else if (jVar instanceof g) {
            f6 = this.hoveredElevation;
        } else {
            f6 = jVar instanceof d ? this.focusedElevation : this.defaultElevation;
        }
        Object objO3 = composer.O();
        if (objO3 == companion.a()) {
            Object bVar2 = new z.b(u3.h.e(f6), p3.Q(u3.h.INSTANCE), null, null, 12, null);
            composer.I(bVar2);
            objO3 = bVar2;
        }
        z.b bVar3 = (z.b) objO3;
        u3.h hVarE = u3.h.e(f6);
        boolean zR = composer.R(bVar3) | composer.x(f6) | ((((i6 & 14) ^ 6) > 4 && composer.w(z6)) || (i6 & 6) == 4);
        if ((((i6 & 896) ^ 384) <= 256 || !composer.changed(this)) && (i6 & 384) != 256) {
            z7 = false;
        }
        boolean zR2 = zR | z7 | composer.R(jVar);
        Object objO4 = composer.O();
        if (zR2 || objO4 == companion.a()) {
            bVar = bVar3;
            Object bVar4 = new b(bVar, f6, z6, this, jVar, null);
            composer.I(bVar4);
            objO4 = bVar4;
        } else {
            bVar = bVar3;
        }
        Function0.g(hVarE, (Function2) objO4, composer, 0);
        n3<u3.h> n3VarG = bVar.g();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarG;
    }

    public final n3<u3.h> e(boolean z6, k kVar, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2045116089, i6, -1, "androidx.compose.material3.ButtonElevation.shadowElevation (Button.kt:939)");
        }
        n3<u3.h> n3VarD = d(z6, kVar, composer, i6 & 1022);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarD;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) other;
        return u3.h.l(this.defaultElevation, t0Var.defaultElevation) && u3.h.l(this.pressedElevation, t0Var.pressedElevation) && u3.h.l(this.focusedElevation, t0Var.focusedElevation) && u3.h.l(this.hoveredElevation, t0Var.hoveredElevation) && u3.h.l(this.disabledElevation, t0Var.disabledElevation);
    }

    public int hashCode() {
        return (((((((u3.h.m(this.defaultElevation) * 31) + u3.h.m(this.pressedElevation)) * 31) + u3.h.m(this.focusedElevation)) * 31) + u3.h.m(this.hoveredElevation)) * 31) + u3.h.m(this.disabledElevation);
    }

    private t0(float f6, float f7, float f8, float f9, float f10) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.focusedElevation = f8;
        this.hoveredElevation = f9;
        this.disabledElevation = f10;
    }
}
