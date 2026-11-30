package ob;

import androidx.activity.l0;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p001nb.NetworkHeaders;
import p001nb.NetworkResponse;
import p001nb.r;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\tH\u0080@¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0080\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\t*\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\u0006*\u00060\u0014j\u0002`\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnb/n$a;", "", "line", "b", "(Lnb/n$a;Ljava/lang/String;)Lnb/n$a;", "Lfb/a$b;", "", "a", "(Lfb/a$b;)V", "Lnb/r;", "Lokio/e;", "e", "(Lnb/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnb/n;", "other", "d", "(Lnb/n;Lnb/n;)Lnb/n;", "Lnb/q;", "f", "(Lnb/q;)Lnb/r;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "c", "(Ljava/lang/AutoCloseable;)V", "coil-network-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/network/internal/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class e {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.internal.UtilsKt", f = "utils.kt", i = {0, 0, 0, 0}, l = {31}, m = "readBuffer", n = {"$this$readBuffer", NotificationUtils.BODY_DEFAULT, "buffer", "$i$a$-use-UtilsKt$readBuffer$2"}, s = {"L$0", "L$2", "L$3", "I$0"})
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        int n;
        /* synthetic */ Object o;
        int p;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            this.p |= Integer.MIN_VALUE;
            return e.e(null, this);
        }
    }

    public static final void a(fb.a.b bVar) {
        try {
            bVar.abort();
        } catch (Exception unused) {
        }
    }

    public static final NetworkHeaders.a b(NetworkHeaders.a aVar, String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, ':', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim(strSubstring).toString();
        String strSubstring2 = str.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        aVar.a(string, strSubstring2);
        return aVar;
    }

    public static final void c(AutoCloseable autoCloseable) {
        try {
            l0.a(autoCloseable);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final NetworkHeaders d(NetworkHeaders networkHeaders, NetworkHeaders networkHeaders2) {
        NetworkHeaders.a aVarD = networkHeaders.d();
        for (Map.Entry<String, List<String>> entry : networkHeaders2.b().entrySet()) {
            aVarD.d(entry.getKey(), entry.getValue());
        }
        return aVarD.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(r rVar, Continuation<? super okio.e> continuation) {
        a aVar;
        AutoCloseable autoCloseable;
        Throwable th;
        okio.e eVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.p = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.p;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (okio.e) aVar.m;
            autoCloseable = (AutoCloseable) aVar.k;
            try {
                ResultKt.throwOnFailure(obj);
                AutoCloseableKt.closeFinally(autoCloseable, (Throwable) null);
                return eVar;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(autoCloseable, th);
                    throw th3;
                }
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            okio.e eVar2 = new okio.e();
            aVar.j = SpillingKt.nullOutSpilledVariable(rVar);
            aVar.k = rVar;
            aVar.l = SpillingKt.nullOutSpilledVariable(rVar);
            aVar.m = eVar2;
            aVar.n = 0;
            aVar.p = 1;
            if (rVar.c(eVar2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            autoCloseable = rVar;
            eVar = eVar2;
            AutoCloseableKt.closeFinally(autoCloseable, (Throwable) null);
            return eVar;
        } catch (Throwable th4) {
            autoCloseable = rVar;
            th = th4;
            throw th;
        }
    }

    public static final r f(NetworkResponse networkResponse) {
        r body = networkResponse.getBody();
        if (body != null) {
            return body;
        }
        throw new IllegalStateException("body == null");
    }
}
