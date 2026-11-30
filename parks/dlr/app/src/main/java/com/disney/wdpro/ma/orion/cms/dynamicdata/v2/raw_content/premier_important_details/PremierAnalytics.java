package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalytics;", "", "action", "", "data", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalyticData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalyticData;)V", "getAction", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierAnalyticData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PremierAnalytics {

    @Nullable
    private final String action;

    @Nullable
    private final PremierAnalyticData data;

    public PremierAnalytics(@Nullable String str, @Nullable PremierAnalyticData premierAnalyticData) {
        this.action = str;
        this.data = premierAnalyticData;
    }

    public static /* synthetic */ PremierAnalytics copy$default(PremierAnalytics premierAnalytics, String str, PremierAnalyticData premierAnalyticData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = premierAnalytics.action;
        }
        if ((i & 2) != 0) {
            premierAnalyticData = premierAnalytics.data;
        }
        return premierAnalytics.copy(str, premierAnalyticData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PremierAnalyticData getData() {
        return this.data;
    }

    @NotNull
    public final PremierAnalytics copy(@Nullable String action, @Nullable PremierAnalyticData data) {
        return new PremierAnalytics(action, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAnalytics)) {
            return false;
        }
        PremierAnalytics premierAnalytics = (PremierAnalytics) other;
        return Intrinsics.areEqual(this.action, premierAnalytics.action) && Intrinsics.areEqual(this.data, premierAnalytics.data);
    }

    @Nullable
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final PremierAnalyticData getData() {
        return this.data;
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PremierAnalyticData premierAnalyticData = this.data;
        return iHashCode + (premierAnalyticData != null ? premierAnalyticData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierAnalytics(action=" + this.action + ", data=" + this.data + ")";
    }
}
