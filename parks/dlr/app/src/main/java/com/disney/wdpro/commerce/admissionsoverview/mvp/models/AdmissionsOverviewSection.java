package com.disney.wdpro.commerce.admissionsoverview.mvp.models;

import com.disney.wdpro.commerce.admissionsoverview.analytics.AnalyticsContextData;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u0014\u0010\u000fR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewSection;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", "", "title", "subtitle", "caption", "startingFromPrice", AnalyticsContextData.AFFILIATIONS, "productTypeId", "analyticsName", "<init>", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", "Lcom/google/common/base/p;", "getTitle", "()Lcom/google/common/base/p;", "getSubtitle", "getCaption", "getStartingFromPrice", "getAffiliation", "getProductTypeId", "getAnalyticsName", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewSection implements Serializable {

    @Nullable
    private final p<String> affiliation;

    @SerializedName("analyticsName")
    @Nullable
    private final p<String> analyticsName;

    @Nullable
    private final p<String> caption;

    @Nullable
    private final p<String> productTypeId;

    @Nullable
    private final p<String> startingFromPrice;

    @Nullable
    private final p<String> subtitle;

    @Nullable
    private final p<String> title;

    public AdmissionsOverviewSection() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    @Nullable
    public final p<String> getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    public final p<String> getAnalyticsName() {
        return this.analyticsName;
    }

    @Nullable
    public final p<String> getCaption() {
        return this.caption;
    }

    @Nullable
    public final p<String> getProductTypeId() {
        return this.productTypeId;
    }

    @Nullable
    public final p<String> getStartingFromPrice() {
        return this.startingFromPrice;
    }

    @Nullable
    public final p<String> getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final p<String> getTitle() {
        return this.title;
    }

    public AdmissionsOverviewSection(@Nullable p<String> pVar, @Nullable p<String> pVar2, @Nullable p<String> pVar3, @Nullable p<String> pVar4, @Nullable p<String> pVar5, @Nullable p<String> pVar6, @Nullable p<String> pVar7) {
        this.title = pVar;
        this.subtitle = pVar2;
        this.caption = pVar3;
        this.startingFromPrice = pVar4;
        this.affiliation = pVar5;
        this.productTypeId = pVar6;
        this.analyticsName = pVar7;
    }

    public /* synthetic */ AdmissionsOverviewSection(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pVar, (i & 2) != 0 ? null : pVar2, (i & 4) != 0 ? null : pVar3, (i & 8) != 0 ? null : pVar4, (i & 16) != 0 ? null : pVar5, (i & 32) != 0 ? null : pVar6, (i & 64) != 0 ? null : pVar7);
    }
}
