package com.disney.wdpro.park.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÂ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/model/ZendeskUrl;", "", "prod", "", "nonProd", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProd", "()Ljava/lang/String;", "NON_PROD_HOST", "zendeskHost", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ZendeskUrl {
    public static final int $stable = 0;
    private final String NON_PROD_HOST;
    private final String nonProd;
    private final String prod;

    /* JADX WARN: Illegal instructions before constructor call */
    public ZendeskUrl() {
        String str = null;
        this(str, str, 3, str);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getNonProd() {
        return this.nonProd;
    }

    public static /* synthetic */ ZendeskUrl copy$default(ZendeskUrl zendeskUrl, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zendeskUrl.prod;
        }
        if ((i & 2) != 0) {
            str2 = zendeskUrl.nonProd;
        }
        return zendeskUrl.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProd() {
        return this.prod;
    }

    public final ZendeskUrl copy(@JsonProperty("prod") String prod, @JsonProperty("non-prod") String nonProd) {
        return new ZendeskUrl(prod, nonProd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZendeskUrl)) {
            return false;
        }
        ZendeskUrl zendeskUrl = (ZendeskUrl) other;
        return Intrinsics.areEqual(this.prod, zendeskUrl.prod) && Intrinsics.areEqual(this.nonProd, zendeskUrl.nonProd);
    }

    public final String getProd() {
        return this.prod;
    }

    public int hashCode() {
        String str = this.prod;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nonProd;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String nonProd(String zendeskHost) {
        Intrinsics.checkNotNullParameter(zendeskHost, "zendeskHost");
        String str = this.nonProd;
        if (str != null) {
            return StringsKt.replace$default(str, this.NON_PROD_HOST, zendeskHost, false, 4, (Object) null);
        }
        return null;
    }

    public String toString() {
        return "ZendeskUrl(prod=" + this.prod + ", nonProd=" + this.nonProd + ")";
    }

    public ZendeskUrl(@JsonProperty("prod") String str, @JsonProperty("non-prod") String str2) {
        this.prod = str;
        this.nonProd = str2;
        this.NON_PROD_HOST = "{zendeskhost}";
    }

    public /* synthetic */ ZendeskUrl(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
