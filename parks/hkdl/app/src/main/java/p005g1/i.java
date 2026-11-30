package p005g1;

import androidx.collection.p;
import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.k0;
import androidx.compose.runtime.snapshots.g;
import com.baidu.location.LocationConst;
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
import p008k1.o1;
import u3.h;
import w2.z1;
import z.AnimationResult;
import z.k;
import z.o;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u001e\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001bJ0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R+\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u000fR\u0016\u00104\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u000fR\"\u00109\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b>\u0010-R\u0011\u0010C\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR$\u0010G\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010E\"\u0004\b3\u0010FR$\u0010H\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010E\"\u0004\b1\u0010FR\u001c\u0010K\u001a\u00020\u00048\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b;\u0010\t\"\u0004\bI\u0010JR\u001c\u0010M\u001a\u00020L8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b*\u0010E\"\u0004\b$\u0010F¨\u0006N"}, d2 = {"Lg1/i;", "Lg1/ug;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lw2/z1;", "", "userOverride", "<init>", "(Lg1/ug;Lw2/z1;)V", "w", "()Z", "", "new", "r", "(F)F", "", "F", "()V", "x", "", "D", "(F)I", "E", "angle", "y", "Lz/k;", "animationSpec", "q", "(Lz/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "animate", "A", "(FLz/k;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lg1/ug;", "v", "()Lg1/ug;", "b", "Lw2/z1;", "getUserOverride", "()Lw2/z1;", "Lu3/h;", "<set-?>", "c", "Lk1/o1;", "u", "()F", "C", "(F)V", "currentDiameter", "d", "hourAngle", "e", "minuteAngle", "Lz/b;", "Lz/o;", "f", "Lz/b;", "anim", "Landroidx/compose/foundation/t1;", "g", "Landroidx/compose/foundation/t1;", "mutex", "t", "currentAngle", "Landroidx/collection/p;", "s", "()Landroidx/collection/p;", "clockFaceValues", "value", "()I", "(I)V", "minute", "hour", "set24hour", "(Z)V", "is24hour", "Lg1/tg;", "selection", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,2144:1\n113#2:2145\n85#3:2146\n117#3,2:2147\n604#4,7:2149\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n*L\n735#1:2145\n735#1:2146\n735#1:2147,2\n842#1:2149,7\n*E\n"})
public final class i implements ug {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ug state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final z1<Boolean> userOverride;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float hourAngle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float minuteAngle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private z.b<Float, o> anim;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o1 currentDiameter = k0.d(h.e(h.h(0)), null, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t1 mutex = new t1();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/i;", "", "Lz/o;", "<anonymous>", "()Lz/i;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$animateToCurrent$2", f = "TimePicker.kt", i = {}, l = {754}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Float, o>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13534j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f13536l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f13537m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f6, k<Float> kVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f13536l = f6;
            this.f13537m = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return i.this.new a(this.f13536l, this.f13537m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13534j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            z.b bVar = i.this.anim;
            Float fBoxFloat = Boxing.boxFloat(this.f13536l);
            k<Float> kVar = this.f13537m;
            this.f13534j = 1;
            Object objF = z.b.f(bVar, fBoxFloat, kVar, null, null, this, 12, null);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        public final Object invoke(Continuation<? super AnimationResult<Float, o>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/i;", "", "Lz/o;", "<anonymous>", "()Lz/i;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$onGestureEnd$2", f = "TimePicker.kt", i = {}, l = {804}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Float, o>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13538j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f13540l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<Float> f13541m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f6, k<Float> kVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f13540l = f6;
            this.f13541m = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return i.this.new b(this.f13540l, this.f13541m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13538j;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            z.b bVar = i.this.anim;
            Float fBoxFloat = Boxing.boxFloat(this.f13540l);
            k<Float> kVar = this.f13541m;
            this.f13538j = 1;
            Object objF = z.b.f(bVar, fBoxFloat, kVar, null, null, this, 12, null);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        public final Object invoke(Continuation<? super AnimationResult<Float, o>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2", f = "TimePicker.kt", i = {}, l = {823, 826}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13542j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f13544l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f13545m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ k<Float> f13546n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(float f6, boolean z6, k<Float> kVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f13544l = f6;
            this.f13545m = z6;
            this.f13546n = kVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return i.this.new c(this.f13544l, this.f13545m, this.f13546n, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a6, code lost:
        
            if (r12.t(r1, r11) == r0) goto L28;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13542j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (tg.f(i.this.c(), tg.INSTANCE.a())) {
                    i iVar = i.this;
                    iVar.hourAngle = (iVar.D(this.f13544l) % 12) * 0.5235988f;
                    ug state = i.this.getState();
                    i iVar2 = i.this;
                    state.d((iVar2.D(iVar2.hourAngle) % 12) + (lg.g1(i.this) ? 12 : 0));
                } else {
                    i iVar3 = i.this;
                    iVar3.minuteAngle = iVar3.E(this.f13544l) * 0.10471976f;
                    ug state2 = i.this.getState();
                    i iVar4 = i.this;
                    state2.e(iVar4.E(iVar4.minuteAngle));
                }
                if (this.f13545m) {
                    i iVar5 = i.this;
                    float fR = iVar5.r(iVar5.y(this.f13544l));
                    z.b bVar = i.this.anim;
                    Float fBoxFloat = Boxing.boxFloat(fR);
                    k<Float> kVar = this.f13546n;
                    this.f13542j = 2;
                    Object objF = z.b.f(bVar, fBoxFloat, kVar, null, null, this, 12, null);
                    if (objF != coroutine_suspended) {
                        return objF;
                    }
                } else {
                    z.b bVar2 = i.this.anim;
                    Float fBoxFloat2 = Boxing.boxFloat(i.this.y(this.f13544l));
                    this.f13542j = 1;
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

    public i(ug ugVar, z1<Boolean> z1Var) {
        this.state = ugVar;
        this.userOverride = z1Var;
        this.hourAngle = ((ugVar.a() % 12) * 0.5235988f) - 1.5707964f;
        this.minuteAngle = (ugVar.f() * 0.10471976f) - 1.5707964f;
        this.anim = z.c.b(this.hourAngle, 0.0f, 2, null);
    }

    public static /* synthetic */ Object B(i iVar, float f6, k kVar, boolean z6, Continuation continuation, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return iVar.A(f6, kVar, z6, continuation);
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
        float fFloatValue = this.anim.m().floatValue() - f6;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return this.anim.m().floatValue() - fFloatValue;
    }

    private final boolean w() {
        int iC = c();
        tg.Companion companion = tg.INSTANCE;
        if (tg.f(iC, companion.a()) && x(this.anim.k().floatValue()) == x(this.hourAngle)) {
            return false;
        }
        return (tg.f(c(), companion.b()) && x(this.anim.k().floatValue()) == x(this.minuteAngle)) ? false : true;
    }

    private final float x(float f6) {
        double d7 = ((double) f6) % 6.283185307179586d;
        if (d7 < 0.0d) {
            d7 += 6.283185307179586d;
        }
        return (float) d7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float y(float angle) {
        float f6 = angle + 1.5707964f;
        return f6 < 0.0f ? f6 + 6.2831855f : f6;
    }

    public final Object A(float f6, k<Float> kVar, boolean z6, Continuation<? super Unit> continuation) {
        this.userOverride.b(Boxing.boxBoolean(false));
        Object objD = this.mutex.d(r1.UserInput, new c(f6, z6, kVar, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    public final void C(float f6) {
        this.currentDiameter.setValue(h.e(f6));
    }

    @Override // p005g1.ug
    public int a() {
        return this.state.a();
    }

    @Override // p005g1.ug
    public void b(int i6) {
        this.state.b(i6);
    }

    @Override // p005g1.ug
    public int c() {
        return this.state.c();
    }

    @Override // p005g1.ug
    public void d(int i6) {
        this.hourAngle = ((i6 % 12) * 0.5235988f) - 1.5707964f;
        this.state.d(i6);
        if (tg.f(c(), tg.INSTANCE.a())) {
            this.anim = z.c.b(this.hourAngle, 0.0f, 2, null);
        }
    }

    @Override // p005g1.ug
    public void e(int i6) {
        this.minuteAngle = (i6 * 0.10471976f) - 1.5707964f;
        this.state.e(i6);
        if (tg.f(c(), tg.INSTANCE.b())) {
            this.anim = z.c.b(this.minuteAngle, 0.0f, 2, null);
        }
        F();
    }

    @Override // p005g1.ug
    public int f() {
        return this.state.f();
    }

    @Override // p005g1.ug
    /* JADX INFO: renamed from: g */
    public boolean getIs24hour() {
        return this.state.getIs24hour();
    }

    public final Object q(k<Float> kVar, Continuation<? super Unit> continuation) {
        if (!w()) {
            return Unit.INSTANCE;
        }
        Object objD = this.mutex.d(r1.PreventUserInput, new a(tg.f(c(), tg.INSTANCE.a()) ? r(this.hourAngle) : r(this.minuteAngle), kVar, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    public final p s() {
        return tg.f(c(), tg.INSTANCE.b()) ? lg.f13958j : lg.f13959k;
    }

    public final float t() {
        return this.anim.m().floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float u() {
        return ((h) this.currentDiameter.getValue()).getValue();
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final ug getState() {
        return this.state;
    }

    public final Object z(k<Float> kVar, Continuation<? super Unit> continuation) {
        Object objD = this.mutex.d(r1.PreventUserInput, new b(r(tg.f(c(), tg.INSTANCE.a()) ? this.hourAngle : this.minuteAngle), kVar, null), continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }
}
