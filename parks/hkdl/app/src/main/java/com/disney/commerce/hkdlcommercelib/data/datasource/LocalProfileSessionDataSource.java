package com.disney.commerce.hkdlcommercelib.data.datasource;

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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalProfileSessionDataSource;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getSessionToken", C4Constants.LogDomain.DEFAULT, "signOut", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalProfileSessionDataSource$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocalProfileSessionDataSource {
    public static final int $stable = 8;
    private final Context context;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bj\u0002\b\u0004j\u0002\b\u0005¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/datasource/LocalProfileSessionDataSource$Result;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", CommerceConstants.WEB_PAYMENT_STATUS_SUCCESS, "FAILURE", "message", C4Constants.LogDomain.DEFAULT, "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum Result {
        SUCCESS,
        FAILURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private String message;

        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }

        public final String getMessage() {
            return this.message;
        }

        public final void setMessage(String str) {
            this.message = str;
        }
    }

    @Inject
    public LocalProfileSessionDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String getSessionToken() {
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

    public final Object signOut(Continuation<? super Result> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HKDLProfileUtils.signOut(this.context, new HKDLDAPICallInterface() { // from class: com.disney.commerce.hkdlcommercelib.data.datasource.LocalProfileSessionDataSource$signOut$2$1
            public void onFailure(String string) {
                Continuation<LocalProfileSessionDataSource.Result> continuation2 = safeContinuation;
                LocalProfileSessionDataSource.Result result = LocalProfileSessionDataSource.Result.FAILURE;
                result.setMessage(string);
                continuation2.resumeWith(Result.constructor-impl(result));
            }

            public void onSuccess(String string) {
                Continuation<LocalProfileSessionDataSource.Result> continuation2 = safeContinuation;
                LocalProfileSessionDataSource.Result result = LocalProfileSessionDataSource.Result.SUCCESS;
                result.setMessage(string);
                continuation2.resumeWith(Result.constructor-impl(result));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
