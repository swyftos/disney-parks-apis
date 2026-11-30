package cl;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0007B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lcl/c;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, "a", "()Ljava/lang/String;", "Lcl/c$a;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcl/c$a;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", C4Constants.LogDomain.DEFAULT, "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", CommerceConstants.WEB_PAYMENT_STATUS_SUCCESS, "FAILURE", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum a {
        SUCCESS,
        FAILURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private String message;

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public final String getMessage() {
            return this.message;
        }

        public final void setMessage(String str) {
            this.message = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"cl/c$b", "Lcom/disney/hkdlprofile/apiHelper/HKDLDAPICallInterface;", C4Constants.LogDomain.DEFAULT, "string", C4Constants.LogDomain.DEFAULT, "onSuccess", "(Ljava/lang/String;)V", "onFailure", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLocalProfileSessionDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalProfileSessionDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/LocalProfileSessionDataSource$signOut$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
    public static final class b implements HKDLDAPICallInterface {
        final /* synthetic */ Continuation<a> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Continuation<? super a> continuation) {
            this.a = continuation;
        }

        public void onFailure(String string) {
            Continuation<a> continuation = this.a;
            a aVar = a.FAILURE;
            aVar.setMessage(string);
            continuation.resumeWith(Result.constructor-impl(aVar));
        }

        public void onSuccess(String string) {
            Continuation<a> continuation = this.a;
            a aVar = a.SUCCESS;
            aVar.setMessage(string);
            continuation.resumeWith(Result.constructor-impl(aVar));
        }
    }

    @Inject
    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String a() {
        String portalToken;
        if (!HKDLProfileUtils.isLoggedIn(this.context).booleanValue() || (portalToken = HKDLProfileUtils.getPortalToken(this.context)) == null) {
            return null;
        }
        if (portalToken.length() <= 0) {
            return portalToken;
        }
        String strSubstring = portalToken.substring(portalToken.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!Intrinsics.areEqual(strSubstring, ";")) {
            return portalToken;
        }
        String strSubstring2 = portalToken.substring(0, portalToken.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public final Object b(Continuation<? super a> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HKDLProfileUtils.signOut(this.context, new b(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
