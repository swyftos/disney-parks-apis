package k1;

import ab.n;
import ab.s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import rb.ErrorResult;
import rb.ImageRequest;
import rb.SuccessResult;
import rb.l;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\tJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lbb/h;", "", "Lab/s;", "imageLoader", "Lrb/f;", "request", "Lbb/e$c;", "a", "(Lab/s;Lrb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    @JvmField
    public static final h b = a.c;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements h {
        public static final a c = new a();

        /* JADX INFO: renamed from: bb.h$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "coil3.compose.AsyncImagePreviewHandler$Companion$Default$1", f = "LocalAsyncImagePreviewHandler.kt", i = {0, 0}, l = {38}, m = "handle", n = {"imageLoader", "request"}, s = {"L$0", "L$1"})
        static final class C0012a extends ContinuationImpl {
            Object j;
            Object k;
            /* synthetic */ Object l;
            int n;

            C0012a(Continuation<? super C0012a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.l = obj;
                this.n |= Integer.MIN_VALUE;
                return a.this.a(null, null, this);
            }
        }

        a() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // k1.h
        public final Object a(s sVar, ImageRequest imageRequest, Continuation<? super e.c> continuation) throws NoWhenBranchMatchedException {
            C0012a c0012a;
            if (continuation instanceof C0012a) {
                c0012a = (C0012a) continuation;
                int i = c0012a.n;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0012a.n = i - Integer.MIN_VALUE;
                } else {
                    c0012a = new C0012a(continuation);
                }
            } else {
                c0012a = new C0012a(continuation);
            }
            Object objE = c0012a.l;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0012a.n;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                c0012a.j = SpillingKt.nullOutSpilledVariable(sVar);
                c0012a.k = imageRequest;
                c0012a.n = 1;
                objE = sVar.e(imageRequest, c0012a);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                imageRequest = (ImageRequest) c0012a.k;
                ResultKt.throwOnFailure(objE);
            }
            l lVar = (l) objE;
            if (lVar instanceof SuccessResult) {
                SuccessResult successResult = (SuccessResult) lVar;
                return new e.c.Success(n.b(successResult.getImage(), imageRequest.getContext(), 0, 2, null), successResult);
            }
            if (!(lVar instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            ErrorResult errorResult = (ErrorResult) lVar;
            n image = errorResult.getImage();
            return new e.c.Error(image != null ? n.b(image, imageRequest.getContext(), 0, 2, null) : null, errorResult);
        }
    }

    /* JADX INFO: renamed from: bb.h$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lbb/h$b;", "", "<init>", "()V", "Lbb/h;", "Default", "Lbb/h;", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    Object a(s sVar, ImageRequest imageRequest, Continuation<? super e.c> continuation);
}
