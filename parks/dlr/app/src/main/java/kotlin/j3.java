package kotlin;

import a0.o;
import a0.q3;
import f0.d;
import f0.g;
import f0.j;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lc1/j3;", "", "Lx3/h;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf0/j;", "d", "(Lf0/j;)F", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(FFFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "to", "b", "(Lf0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln1/v4;", "c", "()Ln1/v4;", "a", "F", "La0/b;", "La0/o;", "La0/b;", "animatable", "Lf0/j;", "lastTargetInteraction", "g", "targetInteraction", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float defaultElevation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float pressedElevation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float hoveredElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float focusedElevation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0.b<h, o> animatable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j lastTargetInteraction;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j targetInteraction;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", i = {0}, l = {384}, m = "animateElevation", n = {"to"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f9215o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f9216p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f9218r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9216p = obj;
            this.f9218r |= androidx.customview.widget.a.INVALID_ID;
            return j3.this.b(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", i = {}, l = {370}, m = "snapElevation", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f9219o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f9221q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9219o = obj;
            this.f9221q |= androidx.customview.widget.a.INVALID_ID;
            return j3.this.e(this);
        }
    }

    public /* synthetic */ j3(float f6, float f7, float f8, float f9, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9);
    }

    private final float d(j jVar) {
        if (jVar instanceof f0.o.b) {
            return this.pressedElevation;
        }
        if (jVar instanceof g) {
            return this.hoveredElevation;
        }
        return jVar instanceof d ? this.focusedElevation : this.defaultElevation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f9221q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f9221q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f9219o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f9221q;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                float fD = d(this.targetInteraction);
                if (!h.j(this.animatable.l().getValue(), fD)) {
                    a0.b<h, o> bVar2 = this.animatable;
                    h hVarE = h.e(fD);
                    bVar.f9221q = 1;
                    if (bVar2.u(hVarE, bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.lastTargetInteraction = this.targetInteraction;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.lastTargetInteraction = this.targetInteraction;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@Nullable j jVar, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f9218r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f9218r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f9216p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f9218r;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                float fD = d(jVar);
                this.targetInteraction = jVar;
                if (!h.j(this.animatable.l().getValue(), fD)) {
                    a0.b<h, o> bVar = this.animatable;
                    j jVar2 = this.lastTargetInteraction;
                    aVar.f9215o = jVar;
                    aVar.f9218r = 1;
                    if (j2.d(bVar, fD, jVar2, jVar, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) aVar.f9215o;
                ResultKt.throwOnFailure(obj);
            }
            this.lastTargetInteraction = jVar;
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this.lastTargetInteraction = jVar;
            throw th;
        }
    }

    @NotNull
    public final v4<h> c() {
        return this.animatable.h();
    }

    @Nullable
    public final Object f(float f6, float f7, float f8, float f9, @NotNull Continuation<? super Unit> continuation) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.hoveredElevation = f8;
        this.focusedElevation = f9;
        Object objE = e(continuation);
        return objE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objE : Unit.INSTANCE;
    }

    private j3(float f6, float f7, float f8, float f9) {
        this.defaultElevation = f6;
        this.pressedElevation = f7;
        this.hoveredElevation = f8;
        this.focusedElevation = f9;
        this.animatable = new a0.b<>(h.e(this.defaultElevation), q3.Q(h.INSTANCE), null, null, 12, null);
    }
}
