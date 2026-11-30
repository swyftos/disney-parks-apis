package p001d0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.g;
import x3.d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000bJ\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0015*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u0015*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u000e*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u000e*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u001c\u0010\u0011J\u0014\u0010\u001d\u001a\u00020\u000e*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u0014\u0010\u001e\u001a\u00020\u0012*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010 \u001a\u00020\u0012*\u00020\u000eH\u0097\u0001¢\u0006\u0004\b \u0010\u001fJ\u0014\u0010#\u001a\u00020\"*\u00020!H\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020!*\u00020\"H\u0097\u0001¢\u0006\u0004\b%\u0010$R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00102\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b1\u00100¨\u00063"}, d2 = {"Ld0/l1;", "Ld0/k1;", "Lx3/d;", "density", "<init>", "(Lx3/d;)V", "", "g", "()V", "j", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "u1", "Lx3/h;", "", "T1", "(F)F", "Lx3/v;", "v1", "(J)F", "", "r1", "(F)I", "Y1", "(J)I", "v0", "(I)F", "w0", "P", "V", "(F)J", "X0", "Lx3/k;", "Lh2/k;", "K0", "(J)J", "O", "b", "Z", "isReleased", "c", "isCanceled", "Lwo0/a;", "d", "Lwo0/a;", "mutex", "getDensity", "()F", "Q1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l1 implements k1, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ d f10634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isCanceled;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final wo0.a mutex = g.a(false);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {527}, m = "reset", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f10638o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10640q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10638o = obj;
            this.f10640q |= androidx.customview.widget.a.INVALID_ID;
            return l1.this.q(this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {540}, m = "tryAwaitRelease", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f10641o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10643q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10641o = obj;
            this.f10643q |= androidx.customview.widget.a.INVALID_ID;
            return l1.this.u1(this);
        }
    }

    public l1(@NotNull d dVar) {
        this.f10634a = dVar;
    }

    @Override // x3.d
    public long K0(long j6) {
        return this.f10634a.K0(j6);
    }

    @Override // x3.d
    public long O(long j6) {
        return this.f10634a.O(j6);
    }

    @Override // x3.l
    public float P(long j6) {
        return this.f10634a.P(j6);
    }

    @Override // x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.f10634a.getFontScale();
    }

    @Override // x3.d
    public float T1(float f6) {
        return this.f10634a.T1(f6);
    }

    @Override // x3.d
    public long V(float f6) {
        return this.f10634a.V(f6);
    }

    @Override // x3.l
    public long X0(float f6) {
        return this.f10634a.X0(f6);
    }

    @Override // x3.d
    public int Y1(long j6) {
        return this.f10634a.Y1(j6);
    }

    public final void g() {
        this.isCanceled = true;
        if (this.mutex.n()) {
            wo0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        }
    }

    @Override // x3.d
    public float getDensity() {
        return this.f10634a.getDensity();
    }

    public final void j() {
        this.isReleased = true;
        if (this.mutex.n()) {
            wo0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object q(@NotNull Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10640q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f10640q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f10638o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10640q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            wo0.a aVar2 = this.mutex;
            aVar.f10640q = 1;
            if (wo0.a.a.a(aVar2, (Object) null, aVar, 1, (Object) null) == coroutine_suspended) {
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

    @Override // x3.d
    public int r1(float f6) {
        return this.f10634a.r1(f6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p001d0.k1
    @Nullable
    public Object u1(@NotNull Continuation<? super Boolean> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f10643q;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f10643q = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f10641o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f10643q;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.isReleased && !this.isCanceled) {
                wo0.a aVar = this.mutex;
                bVar.f10643q = 1;
                if (wo0.a.a.a(aVar, (Object) null, bVar, 1, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(this.isReleased);
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        wo0.a.a.c(this.mutex, (Object) null, 1, (Object) null);
        return Boxing.boxBoolean(this.isReleased);
    }

    @Override // x3.d
    public float v0(int i6) {
        return this.f10634a.v0(i6);
    }

    @Override // x3.d
    public float v1(long j6) {
        return this.f10634a.v1(j6);
    }

    @Override // x3.d
    public float w0(float f6) {
        return this.f10634a.w0(f6);
    }
}
