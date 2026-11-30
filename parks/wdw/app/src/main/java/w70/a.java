package w70;

import android.app.Activity;
import com.disney.wdpro.self_encode_core.encode.f;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.j0;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lw70/a;", "", "Lcom/disney/wdpro/self_encode_core/encode/e;", "encoder", "<init>", "(Lcom/disney/wdpro/self_encode_core/encode/e;)V", "Lcom/disney/wdpro/self_encode_core/encode/f;", "state", "", "d", "(Lcom/disney/wdpro/self_encode_core/encode/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La80/a;", "encodeRemote", "e", "(La80/a;)V", "Landroid/app/Activity;", "activity", "f", "(Landroid/app/Activity;)V", "b", "Lcom/disney/wdpro/self_encode_core/encode/e;", "Lpo0/c0;", "encoderState", "Lpo0/c0;", "c", "()Lpo0/c0;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final com.disney.wdpro.self_encode_core.encode.e encoder;

    @NotNull
    private final c0<f> encoderState;

    /* JADX INFO: renamed from: w70.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C0004a extends FunctionReferenceImpl implements Function2<f, Continuation<? super Unit>, Object>, SuspendFunction {
        C0004a(Object obj) {
            super(2, obj, a.class, "sendEncoderState", "sendEncoderState(Lcom/disney/wdpro/self_encode_core/encode/EncoderState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Continuation<? super Unit> continuation) {
            return ((a) ((CallableReference) this).receiver).d(fVar, continuation);
        }
    }

    @Inject
    public a(@NotNull com.disney.wdpro.self_encode_core.encode.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "encoder");
        this.encoder = eVar;
        this.encoderState = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d(f fVar, Continuation<? super Unit> continuation) {
        Object objEmit = this.encoderState.emit(fVar, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final void b(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.encoder.l(activity);
    }

    @NotNull
    public final c0<f> c() {
        return this.encoderState;
    }

    public final void e(@NotNull a80.a encodeRemote) {
        Intrinsics.checkNotNullParameter(encodeRemote, "encodeRemote");
        this.encoder.w(encodeRemote);
    }

    public final void f(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.encoder.y(activity, new C0004a(this));
    }
}
