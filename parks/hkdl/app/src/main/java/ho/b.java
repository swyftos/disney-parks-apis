package ho;

import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 72\u00020\u0001:\u000258J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u0004R\u0017\u0010\"\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u0004R\u0017\u0010&\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b'\u0010\u0014R\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\r\u001a\u0004\b)\u0010\u0004R\u0017\u0010*\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010\u0012\u001a\u0004\b+\u0010\u0014R\u0017\u0010,\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010\u0012\u001a\u0004\b-\u0010\u0014R\u0017\u0010.\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010\u0012\u001a\u0004\b/\u0010\u0014R\u0017\u00100\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010\u0012\u001a\u0004\b1\u0010\u0014R\u0019\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lho/b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "siteId", "Ljava/lang/String;", "getSiteId", "originUrl", "getOriginUrl", "returnToOriginOnError", "Z", "getReturnToOriginOnError", "()Z", "", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "bypassPayment", "Ljava/lang/Boolean;", "getBypassPayment", "()Ljava/lang/Boolean;", "useMock", "getUseMock", "orderType", "getOrderType", "bypassWebLoader", "getBypassWebLoader", "retrieveUrl", "getRetrieveUrl", "showTimer", "getShowTimer", "confirmationReturnBackCtaUrl", "getConfirmationReturnBackCtaUrl", "useAbandonApi", "getUseAbandonApi", "showErrorModal", "getShowErrorModal", "suppressConfBackLink", "getSuppressConfBackLink", "showExpandedState", "getShowExpandedState", "Lho/b$b;", "orderConfiguration", "Lho/b$b;", "a", "()Lho/b$b;", "Companion", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final /* data */ class b {
    private final Boolean bypassPayment;
    private final boolean bypassWebLoader;
    private final String confirmationReturnBackCtaUrl;
    private final List<Object> items;
    private final String orderType;
    private final String originUrl;
    private final String retrieveUrl;
    private final boolean returnToOriginOnError;
    private final boolean showErrorModal;
    private final boolean showExpandedState;
    private final boolean showTimer;
    private final String siteId;
    private final boolean suppressConfBackLink;
    private final boolean useAbandonApi;
    private final Boolean useMock;

    /* JADX INFO: renamed from: ho.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lho/b$b;", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class C0083b {
    }

    public final C0083b a() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return Intrinsics.areEqual(this.siteId, bVar.siteId) && Intrinsics.areEqual(this.originUrl, bVar.originUrl) && this.returnToOriginOnError == bVar.returnToOriginOnError && Intrinsics.areEqual(this.items, bVar.items) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.bypassPayment, bVar.bypassPayment) && Intrinsics.areEqual(this.useMock, bVar.useMock) && Intrinsics.areEqual(this.orderType, bVar.orderType) && Intrinsics.areEqual((Object) null, (Object) null) && this.bypassWebLoader == bVar.bypassWebLoader && Intrinsics.areEqual(this.retrieveUrl, bVar.retrieveUrl) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && this.showTimer == bVar.showTimer && Intrinsics.areEqual(this.confirmationReturnBackCtaUrl, bVar.confirmationReturnBackCtaUrl) && this.useAbandonApi == bVar.useAbandonApi && this.showErrorModal == bVar.showErrorModal && this.suppressConfBackLink == bVar.suppressConfBackLink && this.showExpandedState == bVar.showExpandedState;
    }

    public int hashCode() {
        String str = this.siteId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.originUrl.hashCode()) * 31) + Boolean.hashCode(this.returnToOriginOnError)) * 31;
        List<Object> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 961;
        Boolean bool = this.bypassPayment;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.useMock;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.orderType;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 961) + Boolean.hashCode(this.bypassWebLoader)) * 31;
        String str3 = this.retrieveUrl;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 923521) + Boolean.hashCode(this.showTimer)) * 31;
        String str4 = this.confirmationReturnBackCtaUrl;
        return ((((((((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.useAbandonApi)) * 31) + Boolean.hashCode(this.showErrorModal)) * 31) + Boolean.hashCode(this.suppressConfBackLink)) * 31) + Boolean.hashCode(this.showExpandedState);
    }

    public String toString() {
        String json = GsonInstrumentation.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
