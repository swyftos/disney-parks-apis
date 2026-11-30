package p004i1;

import a0.AnimationResult;
import a0.k;
import a0.o;
import androidx.collection.p;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.snapshots.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import x3.h;
import z2.z1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u001e\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001bJ0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R+\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u000fR\u0016\u00104\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u000fR\"\u00109\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b>\u0010-R\u0011\u0010C\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR$\u0010G\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010E\"\u0004\b3\u0010FR$\u0010H\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010E\"\u0004\b1\u0010FR\u001c\u0010K\u001a\u00020\u00048\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b;\u0010\t\"\u0004\bI\u0010JR\u001c\u0010M\u001a\u00020L8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b*\u0010E\"\u0004\b$\u0010F¨\u0006N"}, d2 = {"Li1/i;", "Li1/ci;", "state", "Lz2/z1;", "", "userOverride", "<init>", "(Li1/ci;Lz2/z1;)V", "w", "()Z", "", "new", "r", "(F)F", "", "F", "()V", "x", "", "D", "(F)I", "E", "angle", "y", "La0/k;", "animationSpec", "q", "(La0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "animate", "A", "(FLa0/k;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Li1/ci;", "v", "()Li1/ci;", "b", "Lz2/z1;", "getUserOverride", "()Lz2/z1;", "Lx3/h;", "<set-?>", "c", "Ln1/b2;", "u", "()F", "C", "(F)V", "currentDiameter", "d", "hourAngle", "e", "minuteAngle", "La0/b;", "La0/o;", "f", "La0/b;", "anim", "Landroidx/compose/foundation/t1;", "g", "Landroidx/compose/foundation/t1;", "mutex", "t", "currentAngle", "Landroidx/collection/p;", "s", "()Landroidx/collection/p;", "clockFaceValues", "value", "()I", "(I)V", "minute", "hour", "set24hour", "(Z)V", "is24hour", "Li1/bi;", "selection", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,2144:1\n113#2:2145\n85#3:2146\n117#3,2:2147\n604#4,7:2149\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n*L\n735#1:2145\n735#1:2146\n735#1:2147,2\n842#1:2149,7\n*E\n"})
public final class i implements ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ci state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1<Boolean> userOverride;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float hourAngle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float minuteAngle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private a0.b<Float, o> anim;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 currentDiameter = q4.d(h.e(h.h(0)), null, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t1 mutex = new t1();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La0/i;", "", "La0/o;", "<anonymous>", "()La0/i;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$animateToCurrent$2", f = "TimePicker.kt", i = {}, l = {754}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Float, o>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13711o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f13713q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f13714r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f6, k<Float> kVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f13713q = f6;
            this.f13714r = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return i.this.new a(this.f13713q, this.f13714r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13711o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            a0.b bVar = i.this.anim;
            Float fBoxFloat = Boxing.boxFloat(this.f13713q);
            k<Float> kVar = this.f13714r;
            this.f13711o = 1;
            Object objG = a0.b.g(bVar, fBoxFloat, kVar, null, null, this, 12, null);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(Continuation<? super AnimationResult<Float, o>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La0/i;", "", "La0/o;", "<anonymous>", "()La0/i;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$onGestureEnd$2", f = "TimePicker.kt", i = {}, l = {804}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Float, o>>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13715o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f13717q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k<Float> f13718r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f6, k<Float> kVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f13717q = f6;
            this.f13718r = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return i.this.new b(this.f13717q, this.f13718r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13715o;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            a0.b bVar = i.this.anim;
            Float fBoxFloat = Boxing.boxFloat(this.f13717q);
            k<Float> kVar = this.f13718r;
            this.f13715o = 1;
            Object objG = a0.b.g(bVar, fBoxFloat, kVar, null, null, this, 12, null);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(Continuation<? super AnimationResult<Float, o>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2", f = "TimePicker.kt", i = {}, l = {823, 826}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13719o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f13721q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f13722r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k<Float> f13723s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(float f6, boolean z5, k<Float> kVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f13721q = f6;
            this.f13722r = z5;
            this.f13723s = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return i.this.new c(this.f13721q, this.f13722r, this.f13723s, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a6, code lost:
        
            if (r12.u(r1, r11) == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13719o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (bi.f(i.this.c(), bi.INSTANCE.a())) {
                    i iVar = i.this;
                    iVar.hourAngle = (iVar.D(this.f13721q) % 12) * 0.5235988f;
                    ci state = i.this.getState();
                    i iVar2 = i.this;
                    state.d((iVar2.D(iVar2.hourAngle) % 12) + (th.g1(i.this) ? 12 : 0));
                } else {
                    i iVar3 = i.this;
                    iVar3.minuteAngle = iVar3.E(this.f13721q) * 0.10471976f;
                    ci state2 = i.this.getState();
                    i iVar4 = i.this;
                    state2.e(iVar4.E(iVar4.minuteAngle));
                }
                if (this.f13722r) {
                    i iVar5 = i.this;
                    float fR = iVar5.r(iVar5.y(this.f13721q));
                    a0.b bVar = i.this.anim;
                    Float fBoxFloat = Boxing.boxFloat(fR);
                    k<Float> kVar = this.f13723s;
                    this.f13719o = 2;
                    Object objG = a0.b.g(bVar, fBoxFloat, kVar, null, null, this, 12, null);
                    if (objG != coroutine_suspended) {
                        return objG;
                    }
                } else {
                    a0.b bVar2 = i.this.anim;
                    Float fBoxFloat2 = Boxing.boxFloat(i.this.y(this.f13721q));
                    this.f13719o = 1;
                }
                return coroutine_suspended;
            }
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<Object> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public i(@NotNull ci ciVar, @NotNull z1<Boolean> z1Var) {
        this.state = ciVar;
        this.userOverride = z1Var;
        this.hourAngle = ((ciVar.a() % 12) * 0.5235988f) - 1.5707964f;
        this.minuteAngle = (ciVar.f() * 0.10471976f) - 1.5707964f;
        this.anim = a0.c.b(this.hourAngle, 0.0f, 2, null);
    }

    public static /* synthetic */ Object B(i iVar, float f6, k kVar, boolean z5, Continuation continuation, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        return iVar.A(f6, kVar, z5, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int D(float f6) {
        return ((int) ((((double) f6) + (((double) 0.2617994f) + 1.5707963267948966d)) / ((double) 0.5235988f))) % 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E(float f6) {
        return ((int) ((((double) f6) + (((double) 0.05235988f) + 1.5707963267948966d)) / ((double) 0.10471976f))) % 60;
    }

    private final void F() {
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            this.state.e(f());
            Unit unit = Unit.INSTANCE;
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float r(float f6) {
        float fFloatValue = this.anim.n().floatValue() - f6;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return this.anim.n().floatValue() - fFloatValue;
    }

    private final boolean w() {
        int iC = c();
        bi.Companion companion = bi.INSTANCE;
        if (bi.f(iC, companion.a()) && x(this.anim.l().floatValue()) == x(this.hourAngle)) {
            return false;
        }
        return (bi.f(c(), companion.b()) && x(this.anim.l().floatValue()) == x(this.minuteAngle)) ? false : true;
    }

    private final float x(float f6) {
        double d6 = ((double) f6) % 6.283185307179586d;
        if (d6 < 0.0d) {
            d6 += 6.283185307179586d;
        }
        return (float) d6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float y(float angle) {
        float f6 = angle + 1.5707964f;
        return f6 < 0.0f ? f6 + 6.2831855f : f6;
    }

    @Nullable
    public final Object A(float f6, @NotNull k<Float> kVar, boolean z5, @NotNull Continuation<? super Unit> continuation) {
        this.userOverride.b(Boxing.boxBoolean(false));
        Object objD = this.mutex.d(r1.UserInput, new c(f6, z5, kVar, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    public final void C(float f6) {
        this.currentDiameter.setValue(h.e(f6));
    }

    @Override // p004i1.ci
    public int a() {
        return this.state.a();
    }

    @Override // p004i1.ci
    public void b(int i6) {
        this.state.b(i6);
    }

    @Override // p004i1.ci
    public int c() {
        return this.state.c();
    }

    @Override // p004i1.ci
    public void d(int i6) {
        this.hourAngle = ((i6 % 12) * 0.5235988f) - 1.5707964f;
        this.state.d(i6);
        if (bi.f(c(), bi.INSTANCE.a())) {
            this.anim = a0.c.b(this.hourAngle, 0.0f, 2, null);
        }
    }

    @Override // p004i1.ci
    public void e(int i6) {
        this.minuteAngle = (i6 * 0.10471976f) - 1.5707964f;
        this.state.e(i6);
        if (bi.f(c(), bi.INSTANCE.b())) {
            this.anim = a0.c.b(this.minuteAngle, 0.0f, 2, null);
        }
        F();
    }

    @Override // p004i1.ci
    public int f() {
        return this.state.f();
    }

    @Override // p004i1.ci
    /* JADX INFO: renamed from: g */
    public boolean getIs24hour() {
        return this.state.getIs24hour();
    }

    @Nullable
    public final Object q(@NotNull k<Float> kVar, @NotNull Continuation<? super Unit> continuation) {
        if (!w()) {
            return Unit.INSTANCE;
        }
        Object objD = this.mutex.d(r1.PreventUserInput, new a(bi.f(c(), bi.INSTANCE.a()) ? r(this.hourAngle) : r(this.minuteAngle), kVar, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    @NotNull
    public final p s() {
        return bi.f(c(), bi.INSTANCE.b()) ? th.f15208j : th.f15209k;
    }

    public final float t() {
        return this.anim.n().floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float u() {
        return ((h) this.currentDiameter.getValue()).getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final ci getState() {
        return this.state;
    }

    @Nullable
    public final Object z(@NotNull k<Float> kVar, @NotNull Continuation<? super Unit> continuation) {
        Object objD = this.mutex.d(r1.PreventUserInput, new b(r(bi.f(c(), bi.INSTANCE.a()) ? this.hourAngle : this.minuteAngle), kVar, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }
}
