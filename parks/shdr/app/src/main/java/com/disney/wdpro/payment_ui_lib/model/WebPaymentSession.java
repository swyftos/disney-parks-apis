package com.disney.wdpro.payment_ui_lib.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/payment_ui_lib/model/WebPaymentSession;", "Ljava/io/Serializable;", "href", "", "params", "Ljava/util/HashMap;", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getHref", "()Ljava/lang/String;", "getParams", "()Ljava/util/HashMap;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "payment-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WebPaymentSession implements Serializable {
    private final String href;
    private final HashMap<String, String> params;

    public WebPaymentSession(String href, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(href, "href");
        Intrinsics.checkNotNullParameter(params, "params");
        this.href = href;
        this.params = params;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebPaymentSession copy$default(WebPaymentSession webPaymentSession, String str, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webPaymentSession.href;
        }
        if ((i & 2) != 0) {
            map = webPaymentSession.params;
        }
        return webPaymentSession.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    public final HashMap<String, String> component2() {
        return this.params;
    }

    public final WebPaymentSession copy(String href, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(href, "href");
        Intrinsics.checkNotNullParameter(params, "params");
        return new WebPaymentSession(href, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebPaymentSession)) {
            return false;
        }
        WebPaymentSession webPaymentSession = (WebPaymentSession) other;
        return Intrinsics.areEqual(this.href, webPaymentSession.href) && Intrinsics.areEqual(this.params, webPaymentSession.params);
    }

    public final String getHref() {
        return this.href;
    }

    public final HashMap<String, String> getParams() {
        return this.params;
    }

    public int hashCode() {
        return (this.href.hashCode() * 31) + this.params.hashCode();
    }

    public String toString() {
        return "WebPaymentSession(href=" + this.href + ", params=" + this.params + ")";
    }
}
