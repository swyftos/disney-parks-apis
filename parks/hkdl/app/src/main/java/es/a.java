package es;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import zr.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Les/a;", "Landroidx/lifecycle/r1;", "Lzr/b;", "paymentEvent", "", "F", "(Lzr/b;)V", "onCleared", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCheckInViewmodel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCheckInViewmodel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n230#3,2:93\n*S KotlinDebug\n*F\n+ 1 ResortCheckInViewmodel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel\n*L\n74#1:93,2\n*E\n"})
public final class a extends r1 {

    /* JADX INFO: renamed from: es.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel$sendPaymentEvent$1", f = "ResortCheckInViewmodel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0068a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ b $paymentEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0068a(b bVar, Continuation<? super C0068a> continuation) {
            super(2, continuation);
            this.$paymentEvent = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0068a(this.$paymentEvent, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            a.E(a.this);
            this.label = 1;
            throw null;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ zr.a E(a aVar) {
        aVar.getClass();
        return null;
    }

    public final void F(b paymentEvent) {
        Intrinsics.checkNotNullParameter(paymentEvent, "paymentEvent");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C0068a(paymentEvent, null), 3, (Object) null);
    }

    protected void onCleared() {
        throw null;
    }
}
