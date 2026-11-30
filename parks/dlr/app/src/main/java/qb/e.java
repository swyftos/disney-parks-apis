package qb;

import apptentive.com.android.feedback.Apptentive;
import hb.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.ImageRequest;
import yb.k;
import yb.m;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b%\u0010,R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/¨\u00060"}, d2 = {"Lqb/e;", "Lqb/d$a;", "Lyb/f;", "initialRequest", "", "Lqb/d;", "interceptors", "", "index", "request", "Lzb/h;", "size", "Lhb/j;", "eventListener", "", "isPlaceholderCached", "<init>", "(Lyb/f;Ljava/util/List;ILyb/f;Lzb/h;Lhb/j;Z)V", "interceptor", "", "a", "(Lyb/f;Lqb/d;)V", "b", "(ILyb/f;Lzb/h;)Lqb/e;", "Lyb/k;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyb/f;", "getInitialRequest", "()Lyb/f;", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "c", "I", "getIndex", "()I", "d", "getRequest", "e", "Lzb/h;", "getSize", "()Lzb/h;", "Lhb/j;", "()Lhb/j;", "g", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class e implements d.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final List<d> interceptors;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final ImageRequest request;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Size size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final j eventListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isPlaceholderCached;

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {31}, m = "proceed", n = {"interceptor", "next"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return e.this.f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull ImageRequest imageRequest, @NotNull List<? extends d> list, int i, @NotNull ImageRequest imageRequest2, @NotNull Size size, @NotNull j jVar, boolean z) {
        this.initialRequest = imageRequest;
        this.interceptors = list;
        this.index = i;
        this.request = imageRequest2;
        this.size = size;
        this.eventListener = jVar;
        this.isPlaceholderCached = z;
    }

    private final void a(ImageRequest request, d interceptor) {
        if (request.getContext() != this.initialRequest.getContext()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's context.").toString());
        }
        if (request.getData() == m.a) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot set the request's data to null.").toString());
        }
        if (request.getTarget() != this.initialRequest.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's target.").toString());
        }
        if (request.getSizeResolver() == this.initialRequest.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    private final e b(int index, ImageRequest request, Size size) {
        return new e(this.initialRequest, this.interceptors, index, request, size, this.eventListener, this.isPlaceholderCached);
    }

    static /* synthetic */ e c(e eVar, int i, ImageRequest imageRequest, Size size, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = eVar.index;
        }
        if ((i2 & 2) != 0) {
            imageRequest = eVar.getRequest();
        }
        if ((i2 & 4) != 0) {
            size = eVar.getSize();
        }
        return eVar.b(i, imageRequest, size);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final j getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object f(@NotNull Continuation<? super k> continuation) {
        a aVar;
        e eVar;
        d dVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar2 = this.interceptors.get(this.index);
            eVar = this;
            e eVarC = c(eVar, this.index + 1, null, null, 6, null);
            aVar.o = dVar2;
            aVar.p = SpillingKt.nullOutSpilledVariable(eVarC);
            aVar.s = 1;
            Object objA = dVar2.a(eVarC, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            dVar = dVar2;
            obj = objA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (d) aVar.o;
            ResultKt.throwOnFailure(obj);
            eVar = this;
        }
        k kVar = (k) obj;
        eVar.a(kVar.getRequest(), dVar);
        return kVar;
    }

    @Override // qb.d.a
    @NotNull
    public ImageRequest getRequest() {
        return this.request;
    }

    @Override // qb.d.a
    @NotNull
    public Size getSize() {
        return this.size;
    }
}
