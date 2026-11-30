package kotlin;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lb1/o0;", "Lb1/y;", "Lu3/h;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Le0/k;", "interactionSource", "Lk1/n3;", "a", "(ZLe0/k;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "F", "b", "c", "d", "e", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/DefaultButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n1282#2,6:614\n1282#2,6:620\n1282#2,6:626\n1282#2,6:632\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/DefaultButtonElevation\n*L\n502#1:614,6\n503#1:620,6\n545#1:626,6\n547#1:632,6\n*E\n"})
final class o0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float disabledElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.DefaultButtonElevation$elevation$1$1", f = "Button.kt", i = {}, l = {504}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9458j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k f9459k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f9460l;

        /* JADX INFO: renamed from: b1.o0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0134a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f9461a;

            C0134a(SnapshotStateList<j> snapshotStateList) {
                this.f9461a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f9461a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f9461a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f9461a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f9461a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f9461a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f9461a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f9461a.remove(((o.a) jVar).getPress());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9459k = kVar;
            this.f9460l = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9459k, this.f9460l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9458j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f9459k.c();
                C0134a c0134a = new C0134a(this.f9460l);
                this.f9458j = 1;
                if (iVarC.collect(c0134a, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", f = "Button.kt", i = {}, l = {551, 560}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9462j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z.b<u3.h, z.o> f9463k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f9464l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f9465m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ o0 f9466n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ j f9467o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z.b<u3.h, z.o> bVar, float f6, boolean z6, o0 o0Var, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9463k = bVar;
            this.f9464l = f6;
            this.f9465m = z6;
            this.f9466n = o0Var;
            this.f9467o = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f9463k, this.f9464l, this.f9465m, this.f9466n, this.f9467o, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.t(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
        
            if (kotlin.x1.d(r7, r1, r3, r4, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9462j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!u3.h.l(this.f9463k.k().getValue(), this.f9464l)) {
                    if (this.f9465m) {
                        float value = this.f9463k.k().getValue();
                        j dVar = null;
                        if (u3.h.l(value, this.f9466n.pressedElevation)) {
                            dVar = new o.b(e2.e.INSTANCE.c(), null);
                        } else if (u3.h.l(value, this.f9466n.hoveredElevation)) {
                            dVar = new g();
                        } else if (u3.h.l(value, this.f9466n.focusedElevation)) {
                            dVar = new d();
                        }
                        z.b<u3.h, z.o> bVar = this.f9463k;
                        float f6 = this.f9464l;
                        j jVar = this.f9467o;
                        this.f9462j = 2;
                    } else {
                        z.b<u3.h, z.o> bVar2 = this.f9463k;
                        u3.h hVarE = u3.h.e(this.f9464l);
                        this.f9462j = 1;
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

    public /* synthetic */ o0(float f6, float f7, float f8, float f9, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10);
    }

    @Override // kotlin.y
    public n3<u3.h> a(boolean z6, k kVar, Composer composer, int i6) {
        float f6;
        z.b bVar;
        composer.v(-1588756907);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1588756907, i6, -1, "androidx.compose.material.DefaultButtonElevation.elevation (Button.kt:500)");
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
        composer.t();
        return n3VarG;
    }

    private o0(float f6, float f7, float f8, float f9, float f10) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.disabledElevation = f8;
        this.hoveredElevation = f9;
        this.focusedElevation = f10;
    }
}
