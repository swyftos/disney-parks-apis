package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "Ljava/io/Serializable;", "linkCategory", "", "trackStateStem", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTrackStateStem", "()Ljava/lang/String;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutAnalyticsConfiguration implements Serializable {

    @JvmField
    @Nullable
    public final String linkCategory;

    @Nullable
    private final String trackStateStem;

    public UniversalCheckoutAnalyticsConfiguration(@Nullable String str, @Nullable String str2) {
        this.linkCategory = str;
        this.trackStateStem = str2;
    }

    @Nullable
    public final String getTrackStateStem() {
        return this.trackStateStem;
    }
}
