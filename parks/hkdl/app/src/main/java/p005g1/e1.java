package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.baidu.location.LocationConst;
import e0.c;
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
import p008k1.o1;
import z.p3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001e"}, d2 = {"Lg1/e1;", "", "Lu3/h;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Le0/k;", "interactionSource", "Lk1/n3;", "e", "(ZLe0/k;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1282#2,6:848\n1282#2,6:854\n1282#2,6:860\n1282#2,6:866\n1282#2,6:872\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardElevation\n*L\n658#1:848,6\n668#1:854,6\n669#1:860,6\n721#1:866,6\n723#1:872,6\n*E\n"})
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float draggedElevation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$1$1", f = "Card.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13029j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k f13030k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f13031l;

        /* JADX INFO: renamed from: g1.e1$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0186a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f13032a;

            C0186a(SnapshotStateList<j> snapshotStateList) {
                this.f13032a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f13032a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f13032a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f13032a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f13032a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f13032a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f13032a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f13032a.remove(((o.a) jVar).getPress());
                } else if (jVar instanceof e0.b) {
                    this.f13032a.add(jVar);
                } else if (jVar instanceof c) {
                    this.f13032a.remove(((c) jVar).getStart());
                } else if (jVar instanceof e0.a) {
                    this.f13032a.remove(((e0.a) jVar).getStart());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13030k = kVar;
            this.f13031l = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13030k, this.f13031l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13029j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f13030k.c();
                C0186a c0186a = new C0186a(this.f13031l);
                this.f13029j = 1;
                if (iVarC.collect(c0186a, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$2$1", f = "Card.kt", i = {}, l = {727, 737}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13033j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<u3.h, z.o> f13034k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f13035l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f13036m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ e1 f13037n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ j f13038o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z.b<u3.h, z.o> bVar, float f6, boolean z6, e1 e1Var, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13034k = bVar;
            this.f13035l = f6;
            this.f13036m = z6;
            this.f13037n = e1Var;
            this.f13038o = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f13034k, this.f13035l, this.f13036m, this.f13037n, this.f13038o, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.t(r1, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00af, code lost:
        
            if (h1.j1.d(r7, r1, r3, r4, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13033j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!u3.h.l(this.f13034k.k().getValue(), this.f13035l)) {
                    if (this.f13036m) {
                        float value = this.f13034k.k().getValue();
                        j bVar = null;
                        if (u3.h.l(value, this.f13037n.pressedElevation)) {
                            bVar = new o.b(e2.e.INSTANCE.c(), null);
                        } else if (u3.h.l(value, this.f13037n.hoveredElevation)) {
                            bVar = new g();
                        } else if (u3.h.l(value, this.f13037n.focusedElevation)) {
                            bVar = new d();
                        } else if (u3.h.l(value, this.f13037n.draggedElevation)) {
                            bVar = new e0.b();
                        }
                        z.b<u3.h, z.o> bVar2 = this.f13034k;
                        float f6 = this.f13035l;
                        j jVar = this.f13038o;
                        this.f13033j = 2;
                    } else {
                        z.b<u3.h, z.o> bVar3 = this.f13034k;
                        u3.h hVarE = u3.h.e(this.f13035l);
                        this.f13033j = 1;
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

    public /* synthetic */ e1(float f6, float f7, float f8, float f9, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10, f11);
    }

    private final n3<u3.h> e(boolean z6, k kVar, Composer composer, int i6) {
        float f6;
        z.b bVar;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1421890746, i6, -1, "androidx.compose.material3.CardElevation.animateElevation (Card.kt:666)");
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
        } else if (jVar instanceof d) {
            f6 = this.focusedElevation;
        } else {
            f6 = jVar instanceof e0.b ? this.draggedElevation : this.defaultElevation;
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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) other;
        return u3.h.l(this.defaultElevation, e1Var.defaultElevation) && u3.h.l(this.pressedElevation, e1Var.pressedElevation) && u3.h.l(this.focusedElevation, e1Var.focusedElevation) && u3.h.l(this.hoveredElevation, e1Var.hoveredElevation) && u3.h.l(this.disabledElevation, e1Var.disabledElevation);
    }

    public final n3<u3.h> f(boolean z6, k kVar, Composer composer, int i6) {
        composer.v(-1763481333);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1763481333, i6, -1, "androidx.compose.material3.CardElevation.shadowElevation (Card.kt:655)");
        }
        if (kVar != null) {
            composer.v(167824247);
            composer.t();
            n3<u3.h> n3VarE = e(z6, kVar, composer, i6 & 1022);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return n3VarE;
        }
        composer.v(167751211);
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            objO = k0.d(u3.h.e(this.defaultElevation), null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        composer.t();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return o1Var;
    }

    public int hashCode() {
        return (((((((u3.h.m(this.defaultElevation) * 31) + u3.h.m(this.pressedElevation)) * 31) + u3.h.m(this.focusedElevation)) * 31) + u3.h.m(this.hoveredElevation)) * 31) + u3.h.m(this.disabledElevation);
    }

    private e1(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.focusedElevation = f8;
        this.hoveredElevation = f9;
        this.draggedElevation = f10;
        this.disabledElevation = f11;
    }
}
