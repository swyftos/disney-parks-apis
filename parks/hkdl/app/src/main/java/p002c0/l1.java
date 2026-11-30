package p002c0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import rn0.g;
import u3.d;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000bJ\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0015*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u0015*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u000e*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u000e*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u0014\u0010\u001d\u001a\u00020\u000e*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u0014\u0010\u001e\u001a\u00020\u0012*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010 \u001a\u00020\u0012*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b \u0010\u001fJ\u0014\u0010#\u001a\u00020\"*\u00020!H\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020!*\u00020\"H\u0097\u0001¢\u0006\u0004\b%\u0010$R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00102\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b1\u00100¨\u00063"}, d2 = {"Lc0/l1;", "Lc0/k1;", "Lu3/d;", "density", "<init>", "(Lu3/d;)V", "", "e", "()V", "j", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "r1", "Lu3/h;", "", "V1", "(F)F", "Lu3/v;", "u1", "(J)F", "", "o1", "(F)I", "Z1", "(J)I", "z0", "(I)F", "A0", "M", "Q", "(F)J", "V0", "Lu3/k;", "Le2/k;", "J0", "(J)J", "L", "b", "Z", "isReleased", "c", "isCanceled", "Lrn0/a;", "d", "Lrn0/a;", "mutex", "getDensity", "()F", "R1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l1 implements k1, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ d f10377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isCanceled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final rn0.a mutex = g.a(false);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {527}, m = "reset", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f10381j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10383l;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10381j = obj;
            this.f10383l |= Integer.MIN_VALUE;
            return l1.this.q(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {540}, m = "tryAwaitRelease", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f10384j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f10386l;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10384j = obj;
            this.f10386l |= Integer.MIN_VALUE;
            return l1.this.r1(this);
        }
    }

    public l1(d dVar) {
        this.f10377a = dVar;
    }

    @Override // u3.d
    public float A0(float f6) {
        return this.f10377a.A0(f6);
    }

    @Override // u3.d
    public long J0(long j6) {
        return this.f10377a.J0(j6);
    }

    @Override // u3.d
    public long L(long j6) {
        return this.f10377a.L(j6);
    }

    @Override // u3.l
    public float M(long j6) {
        return this.f10377a.M(j6);
    }

    @Override // u3.d
    public long Q(float f6) {
        return this.f10377a.Q(f6);
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.f10377a.getFontScale();
    }

    @Override // u3.l
    public long V0(float f6) {
        return this.f10377a.V0(f6);
    }

    @Override // u3.d
    public float V1(float f6) {
        return this.f10377a.V1(f6);
    }

    @Override // u3.d
    public int Z1(long j6) {
        return this.f10377a.Z1(j6);
    }

    public final void e() {
        this.isCanceled = true;
        if (this.mutex.f()) {
            rn0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        }
    }

    @Override // u3.d
    public float getDensity() {
        return this.f10377a.getDensity();
    }

    public final void j() {
        this.isReleased = true;
        if (this.mutex.f()) {
            rn0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        }
    }

    @Override // u3.d
    public int o1(float f6) {
        return this.f10377a.o1(f6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10383l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f10383l = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f10381j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10383l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            rn0.a aVar2 = this.mutex;
            aVar.f10383l = 1;
            if (rn0.a.a.a(aVar2, (Object) null, aVar, 1, (Object) null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.isReleased = false;
        this.isCanceled = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p002c0.k1
    public Object r1(Continuation<? super Boolean> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f10386l;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f10386l = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f10384j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f10386l;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.isReleased && !this.isCanceled) {
                rn0.a aVar = this.mutex;
                bVar.f10386l = 1;
                if (rn0.a.a.a(aVar, (Object) null, bVar, 1, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(this.isReleased);
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        rn0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        return Boxing.boxBoolean(this.isReleased);
    }

    @Override // u3.d
    public float u1(long j6) {
        return this.f10377a.u1(j6);
    }

    @Override // u3.d
    public float z0(int i6) {
        return this.f10377a.z0(i6);
    }
}
