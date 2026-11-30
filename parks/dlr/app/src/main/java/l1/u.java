package l1;

import a0.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.c0;
import x1.d0;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\u0010B\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ll1/u;", "Ll1/r;", "La0/b;", "", "La0/o;", "anim", "<init>", "(La0/b;)V", "()V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "targetValue", "d", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "La0/b;", "()F", "distanceFraction", "", "c", "()Z", "isAnimating", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final z<u, Float> f18049c = c0.e(new Function2() { // from class: l1.s
        public final Object invoke(Object obj, Object obj2) {
            return u.h((d0) obj, (u) obj2);
        }
    }, new Function1() { // from class: l1.t
        public final Object invoke(Object obj) {
            return u.i(((Float) obj).floatValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0.b<Float, a0.o> anim;

    /* JADX INFO: renamed from: l1.u$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ll1/u$a;", "", "<init>", "()V", "Lx1/z;", "Ll1/u;", "", "Saver", "Lx1/z;", "a", "()Lx1/z;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<u, Float> a() {
            return u.f18049c;
        }

        private Companion() {
        }
    }

    private u(a0.b<Float, a0.o> bVar) {
        this.anim = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float h(d0 d0Var, u uVar) {
        return uVar.anim.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u i(float f6) {
        return new u(new a0.b(Float.valueOf(f6), q3.O(FloatCompanionObject.INSTANCE), null, null, 12, null));
    }

    @Override // l1.r
    public float a() {
        return this.anim.n().floatValue();
    }

    @Override // l1.r
    @Nullable
    public Object b(@NotNull Continuation<? super Unit> continuation) {
        Object objG = a0.b.g(this.anim, Boxing.boxFloat(0.0f), null, null, null, continuation, 14, null);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // l1.r
    public boolean c() {
        return this.anim.q();
    }

    @Override // l1.r
    @Nullable
    public Object d(float f6, @NotNull Continuation<? super Unit> continuation) {
        Object objU = this.anim.u(Boxing.boxFloat(f6), continuation);
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    @Override // l1.r
    @Nullable
    public Object e(@NotNull Continuation<? super Unit> continuation) {
        Object objG = a0.b.g(this.anim, Boxing.boxFloat(1.0f), null, null, null, continuation, 14, null);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public u() {
        this(new a0.b(Float.valueOf(0.0f), q3.O(FloatCompanionObject.INSTANCE), null, null, 12, null));
    }
}
