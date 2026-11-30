package n1;

import apptentive.com.android.feedback.Apptentive;
import hb.n;
import hb.s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.ErrorResult;
import yb.ImageRequest;
import yb.SuccessResult;
import yb.k;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\tJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lib/h;", "", "Lhb/s;", "imageLoader", "Lyb/f;", "request", "Lib/e$c;", "a", "(Lhb/s;Lyb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public interface h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @JvmField
    @NotNull
    public static final h b = a.c;

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class a implements h {
        public static final a c = new a();

        /* JADX INFO: renamed from: ib.h$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
        @DebugMetadata(c = "coil3.compose.AsyncImagePreviewHandler$Companion$Default$1", f = "LocalAsyncImagePreviewHandler.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {38}, m = "handle", n = {"imageLoader", "request"}, s = {"L$0", "L$1"})
        static final class C0047a extends ContinuationImpl {
            Object o;
            Object p;
            /* synthetic */ Object q;
            int s;

            C0047a(Continuation<? super C0047a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.q = obj;
                this.s |= Integer.MIN_VALUE;
                return a.this.a(null, null, this);
            }
        }

        a() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // n1.h
        public final Object a(s sVar, ImageRequest imageRequest, Continuation<? super e.c> continuation) throws NoWhenBranchMatchedException {
            C0047a c0047a;
            if (continuation instanceof C0047a) {
                c0047a = (C0047a) continuation;
                int i = c0047a.s;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0047a.s = i - Integer.MIN_VALUE;
                } else {
                    c0047a = new C0047a(continuation);
                }
            } else {
                c0047a = new C0047a(continuation);
            }
            Object objD = c0047a.q;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0047a.s;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objD);
                c0047a.o = SpillingKt.nullOutSpilledVariable(sVar);
                c0047a.p = imageRequest;
                c0047a.s = 1;
                objD = sVar.d(imageRequest, c0047a);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                imageRequest = (ImageRequest) c0047a.p;
                ResultKt.throwOnFailure(objD);
            }
            k kVar = (k) objD;
            if (kVar instanceof SuccessResult) {
                SuccessResult successResult = (SuccessResult) kVar;
                return new e.c.Success(n.b(successResult.getImage(), imageRequest.getContext(), 0, 2, null), successResult);
            }
            if (!(kVar instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            ErrorResult errorResult = (ErrorResult) kVar;
            n image = errorResult.getImage();
            return new e.c.Error(image != null ? n.b(image, imageRequest.getContext(), 0, 2, null) : null, errorResult);
        }
    }

    /* JADX INFO: renamed from: ib.h$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lib/h$b;", "", "<init>", "()V", "Lib/h;", "Default", "Lib/h;", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    @Nullable
    Object a(@NotNull s sVar, @NotNull ImageRequest imageRequest, @NotNull Continuation<? super e.c> continuation);
}
