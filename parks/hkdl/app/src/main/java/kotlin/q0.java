package kotlin;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import e0.d;
import e0.e;
import e0.g;
import e0.h;
import e0.k;
import e0.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.j;
import p008k1.Function0;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lb1/q0;", "Lb1/h2;", "Lu3/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Le0/k;", "interactionSource", "Lk1/n3;", "a", "(Le0/k;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "F", "b", "c", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n1282#2,6:399\n1282#2,6:405\n1282#2,6:411\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n*L\n262#1:399,6\n271#1:405,6\n280#1:411,6\n*E\n"})
final class q0 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float hoveredElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float focusedElevation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1$1", f = "FloatingActionButton.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9601j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ i2 f9602k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ q0 f9603l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i2 i2Var, q0 q0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9602k = i2Var;
            this.f9603l = q0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9602k, this.f9603l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9601j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i2 i2Var = this.f9602k;
                float f6 = this.f9603l.defaultElevation;
                float f7 = this.f9603l.pressedElevation;
                float f8 = this.f9603l.hoveredElevation;
                float f9 = this.f9603l.focusedElevation;
                this.f9601j = 1;
                if (i2Var.f(f6, f7, f8, f9, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", f = "FloatingActionButton.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9604j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f9605k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k f9606l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ i2 f9607m;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<e0.j> f9608a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f9609b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i2 f9610c;

            /* JADX INFO: renamed from: b1.q0$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", f = "FloatingActionButton.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
            static final class C0136a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f9611j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ i2 f9612k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ e0.j f9613l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0136a(i2 i2Var, e0.j jVar, Continuation<? super C0136a> continuation) {
                    super(2, continuation);
                    this.f9612k = i2Var;
                    this.f9613l = jVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0136a(this.f9612k, this.f9613l, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f9611j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        i2 i2Var = this.f9612k;
                        e0.j jVar = this.f9613l;
                        this.f9611j = 1;
                        if (i2Var.b(jVar, this) == coroutine_suspended) {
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

            a(List<e0.j> list, p0 p0Var, i2 i2Var) {
                this.f9608a = list;
                this.f9609b = p0Var;
                this.f9610c = i2Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(e0.j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f9608a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f9608a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f9608a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f9608a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f9608a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f9608a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f9608a.remove(((o.a) jVar).getPress());
                }
                i.d(this.f9609b, (CoroutineContext) null, (r0) null, new C0136a(this.f9610c, (e0.j) CollectionsKt.lastOrNull(this.f9608a), null), 3, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, i2 i2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9606l = kVar;
            this.f9607m = i2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f9606l, this.f9607m, continuation);
            bVar.f9605k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9604j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f9605k;
                ArrayList arrayList = new ArrayList();
                ln0.i<e0.j> iVarC = this.f9606l.c();
                a aVar = new a(arrayList, p0Var, this.f9607m);
                this.f9604j = 1;
                if (iVarC.collect(aVar, this) == coroutine_suspended) {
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

    public /* synthetic */ q0(float f6, float f7, float f8, float f9, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9);
    }

    @Override // kotlin.h2
    public n3<u3.h> a(k kVar, Composer composer, int i6) {
        composer.v(-478475335);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-478475335, i6, -1, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:259)");
        }
        int i7 = i6 & 14;
        int i8 = i7 ^ 6;
        boolean z6 = (i8 > 4 && composer.changed(kVar)) || (i6 & 6) == 4;
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            Object i2Var = new i2(this.defaultElevation, this.pressedElevation, this.hoveredElevation, this.focusedElevation, null);
            composer.I(i2Var);
            objO = i2Var;
        }
        i2 i2Var2 = (i2) objO;
        boolean zR = composer.R(i2Var2) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(this)) || (i6 & 48) == 32);
        Object objO2 = composer.O();
        if (zR || objO2 == Composer.INSTANCE.a()) {
            objO2 = new a(i2Var2, this, null);
            composer.I(objO2);
        }
        Function0.g(this, (Function2) objO2, composer, (i6 >> 3) & 14);
        boolean zR2 = composer.R(i2Var2) | ((i8 > 4 && composer.changed(kVar)) || (i6 & 6) == 4);
        Object objO3 = composer.O();
        if (zR2 || objO3 == Composer.INSTANCE.a()) {
            objO3 = new b(kVar, i2Var2, null);
            composer.I(objO3);
        }
        Function0.g(kVar, (Function2) objO3, composer, i7);
        n3<u3.h> n3VarC = i2Var2.c();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return n3VarC;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) other;
        if (u3.h.l(this.defaultElevation, q0Var.defaultElevation) && u3.h.l(this.pressedElevation, q0Var.pressedElevation) && u3.h.l(this.hoveredElevation, q0Var.hoveredElevation)) {
            return u3.h.l(this.focusedElevation, q0Var.focusedElevation);
        }
        return false;
    }

    public int hashCode() {
        return (((((u3.h.m(this.defaultElevation) * 31) + u3.h.m(this.pressedElevation)) * 31) + u3.h.m(this.hoveredElevation)) * 31) + u3.h.m(this.focusedElevation);
    }

    private q0(float f6, float f7, float f8, float f9) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.hoveredElevation = f8;
        this.focusedElevation = f9;
    }
}
