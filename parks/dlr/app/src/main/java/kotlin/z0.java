package kotlin;

import f0.d;
import f0.e;
import f0.g;
import f0.h;
import f0.k;
import f0.o;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import zm0.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lc1/z0;", "Lc1/i3;", "Lx3/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf0/k;", "interactionSource", "Ln1/v4;", "a", "(Lf0/k;Ln1/m;I)Ln1/v4;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "F", "b", "c", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n1282#2,6:399\n1282#2,6:405\n1282#2,6:411\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/DefaultFloatingActionButtonElevation\n*L\n262#1:399,6\n271#1:405,6\n280#1:411,6\n*E\n"})
final class z0 implements i3 {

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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10169o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j3 f10170p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z0 f10171q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j3 j3Var, z0 z0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10170p = j3Var;
            this.f10171q = z0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10170p, this.f10171q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10169o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                j3 j3Var = this.f10170p;
                float f6 = this.f10171q.defaultElevation;
                float f7 = this.f10171q.pressedElevation;
                float f8 = this.f10171q.hoveredElevation;
                float f9 = this.f10171q.focusedElevation;
                this.f10169o = 1;
                if (j3Var.f(f6, f7, f8, f9, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f10172o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f10173p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k f10174q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ j3 f10175r;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<f0.j> f10176a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p0 f10177b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j3 f10178c;

            /* JADX INFO: renamed from: c1.z0$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", f = "FloatingActionButton.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {})
            static final class C0132a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f10179o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ j3 f10180p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ f0.j f10181q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0132a(j3 j3Var, f0.j jVar, Continuation<? super C0132a> continuation) {
                    super(2, continuation);
                    this.f10180p = j3Var;
                    this.f10181q = jVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0132a(this.f10180p, this.f10181q, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10179o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        j3 j3Var = this.f10180p;
                        f0.j jVar = this.f10181q;
                        this.f10179o = 1;
                        if (j3Var.b(jVar, this) == coroutine_suspended) {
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

            a(List<f0.j> list, p0 p0Var, j3 j3Var) {
                this.f10176a = list;
                this.f10177b = p0Var;
                this.f10178c = j3Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(f0.j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f10176a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f10176a.remove(((h) jVar).getEnter());
                } else if (jVar instanceof d) {
                    this.f10176a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f10176a.remove(((e) jVar).getFocus());
                } else if (jVar instanceof o.b) {
                    this.f10176a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f10176a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f10176a.remove(((o.a) jVar).getPress());
                }
                i.d(this.f10177b, (CoroutineContext) null, (r0) null, new C0132a(this.f10178c, (f0.j) CollectionsKt.lastOrNull(this.f10176a), null), 3, (Object) null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar, j3 j3Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f10174q = kVar;
            this.f10175r = j3Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f10174q, this.f10175r, continuation);
            bVar.f10173p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f10172o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f10173p;
                ArrayList arrayList = new ArrayList();
                zm0.i<f0.j> iVarC = this.f10174q.c();
                a aVar = new a(arrayList, p0Var, this.f10175r);
                this.f10172o = 1;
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

    public /* synthetic */ z0(float f6, float f7, float f8, float f9, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9);
    }

    @Override // kotlin.i3
    @NotNull
    public v4<x3.h> a(@NotNull k kVar, @Nullable m mVar, int i6) {
        mVar.s(-478475335);
        if (w.P()) {
            w.Y(-478475335, i6, -1, "androidx.compose.material.DefaultFloatingActionButtonElevation.elevation (FloatingActionButton.kt:259)");
        }
        int i7 = i6 & 14;
        int i8 = i7 ^ 6;
        boolean z5 = (i8 > 4 && mVar.changed(kVar)) || (i6 & 6) == 4;
        Object objN = mVar.N();
        if (z5 || objN == m.INSTANCE.a()) {
            Object j3Var = new j3(this.defaultElevation, this.pressedElevation, this.hoveredElevation, this.focusedElevation, null);
            mVar.G(j3Var);
            objN = j3Var;
        }
        j3 j3Var2 = (j3) objN;
        boolean zP = mVar.P(j3Var2) | ((((i6 & 112) ^ 48) > 32 && mVar.changed(this)) || (i6 & 48) == 32);
        Object objN2 = mVar.N();
        if (zP || objN2 == m.INSTANCE.a()) {
            objN2 = new a(j3Var2, this, null);
            mVar.G(objN2);
        }
        Function0.g(this, (Function2) objN2, mVar, (i6 >> 3) & 14);
        boolean zP2 = mVar.P(j3Var2) | ((i8 > 4 && mVar.changed(kVar)) || (i6 & 6) == 4);
        Object objN3 = mVar.N();
        if (zP2 || objN3 == m.INSTANCE.a()) {
            objN3 = new b(kVar, j3Var2, null);
            mVar.G(objN3);
        }
        Function0.g(kVar, (Function2) objN3, mVar, i7);
        v4<x3.h> v4VarC = j3Var2.c();
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarC;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) other;
        if (x3.h.j(this.defaultElevation, z0Var.defaultElevation) && x3.h.j(this.pressedElevation, z0Var.pressedElevation) && x3.h.j(this.hoveredElevation, z0Var.hoveredElevation)) {
            return x3.h.j(this.focusedElevation, z0Var.focusedElevation);
        }
        return false;
    }

    public int hashCode() {
        return (((((x3.h.k(this.defaultElevation) * 31) + x3.h.k(this.pressedElevation)) * 31) + x3.h.k(this.hoveredElevation)) * 31) + x3.h.k(this.focusedElevation);
    }

    private z0(float f6, float f7, float f8, float f9) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.hoveredElevation = f8;
        this.focusedElevation = f9;
    }
}
