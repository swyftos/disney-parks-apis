package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0003\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016\u0012\b\b\u0003\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0017\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016HÆ\u0003J\t\u0010B\u001a\u00020\u0018HÆ\u0003JÔ\u0001\u0010C\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0003\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00162\b\b\u0003\u0010\u0017\u001a\u00020\u0018HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0012HÖ\u0001J\t\u0010I\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006J"}, d2 = {"Lcom/disney/wdpro/support/dashboard/OrderStatusListItem;", "", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "analyticsListValue", "", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", CBSpecialEventsConstants.TITLE, "Lcom/disney/wdpro/support/dashboard/Text;", "subtitle", "storeName", "viewOrderDetail", "thumbnailUrl", "poiCode", "redemptionStatus", "", "orderId", "txnhubId", "swipeAnalytics", "", "updatedAt", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/Integer;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/util/Map;J)V", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getAnalyticsListValue", "()Ljava/lang/String;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getSubtitle", "getStoreName", "getViewOrderDetail", "getThumbnailUrl", "getPoiCode", "getRedemptionStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOrderId", "getTxnhubId", "getSwipeAnalytics", "()Ljava/util/Map;", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/Integer;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/util/Map;J)Lcom/disney/wdpro/support/dashboard/OrderStatusListItem;", "equals", "", "other", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderStatusListItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final ImageDefinition imageDefinition;

    @Nullable
    private final CTA moduleCta;

    @Nullable
    private final Text orderId;

    @Nullable
    private final Text poiCode;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final Integer redemptionStatus;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final Text storeName;

    @Nullable
    private final Text subtitle;

    @Nullable
    private final Map<String, String> swipeAnalytics;

    @Nullable
    private final Text thumbnailUrl;

    @NotNull
    private final Text title;

    @Nullable
    private final Text txnhubId;
    private final long updatedAt;

    @Nullable
    private final Text viewOrderDetail;

    @JsonCreator
    public OrderStatusListItem(@JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("analyticsListValue") @Nullable String str, @JsonProperty("imageDefinition") @NotNull ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull Text text, @JsonProperty("subtitle") @Nullable Text text2, @JsonProperty("storeName") @Nullable Text text3, @JsonProperty("viewOrderDetail") @Nullable Text text4, @JsonProperty("thumbnailUrl") @Nullable Text text5, @JsonProperty("poiCode") @Nullable Text text6, @JsonProperty("redemptionStatus") @Nullable Integer num, @JsonProperty("orderId") @Nullable Text text7, @JsonProperty("txnhubId") @Nullable Text text8, @JsonProperty("swipeAnalytics") @Nullable Map<String, String> map, @JsonProperty("updatedAt") long j) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(text, CBSpecialEventsConstants.TITLE);
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.analyticsListValue = str;
        this.imageDefinition = imageDefinition;
        this.title = text;
        this.subtitle = text2;
        this.storeName = text3;
        this.viewOrderDetail = text4;
        this.thumbnailUrl = text5;
        this.poiCode = text6;
        this.redemptionStatus = num;
        this.orderId = text7;
        this.txnhubId = text8;
        this.swipeAnalytics = map;
        this.updatedAt = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderStatusListItem copy$default(OrderStatusListItem orderStatusListItem, CTA cta, CTA cta2, CTA cta3, String str, ImageDefinition imageDefinition, Text text, Text text2, Text text3, Text text4, Text text5, Text text6, Integer num, Text text7, Text text8, Map map, long j, int i, Object obj) {
        long j2;
        Map map2;
        CTA cta4 = (i & 1) != 0 ? orderStatusListItem.primaryCta : cta;
        CTA cta5 = (i & 2) != 0 ? orderStatusListItem.secondaryCta : cta2;
        CTA cta6 = (i & 4) != 0 ? orderStatusListItem.moduleCta : cta3;
        String str2 = (i & 8) != 0 ? orderStatusListItem.analyticsListValue : str;
        ImageDefinition imageDefinition2 = (i & 16) != 0 ? orderStatusListItem.imageDefinition : imageDefinition;
        Text text9 = (i & 32) != 0 ? orderStatusListItem.title : text;
        Text text10 = (i & 64) != 0 ? orderStatusListItem.subtitle : text2;
        Text text11 = (i & 128) != 0 ? orderStatusListItem.storeName : text3;
        Text text12 = (i & 256) != 0 ? orderStatusListItem.viewOrderDetail : text4;
        Text text13 = (i & 512) != 0 ? orderStatusListItem.thumbnailUrl : text5;
        Text text14 = (i & 1024) != 0 ? orderStatusListItem.poiCode : text6;
        Integer num2 = (i & 2048) != 0 ? orderStatusListItem.redemptionStatus : num;
        Text text15 = (i & 4096) != 0 ? orderStatusListItem.orderId : text7;
        Text text16 = (i & 8192) != 0 ? orderStatusListItem.txnhubId : text8;
        CTA cta7 = cta4;
        Map map3 = (i & 16384) != 0 ? orderStatusListItem.swipeAnalytics : map;
        if ((i & 32768) != 0) {
            map2 = map3;
            j2 = orderStatusListItem.updatedAt;
        } else {
            j2 = j;
            map2 = map3;
        }
        return orderStatusListItem.copy(cta7, cta5, cta6, str2, imageDefinition2, text9, text10, text11, text12, text13, text14, num2, text15, text16, map2, j2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getPoiCode() {
        return this.poiCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getRedemptionStatus() {
        return this.redemptionStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Text getOrderId() {
        return this.orderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Text getTxnhubId() {
        return this.txnhubId;
    }

    @Nullable
    public final Map<String, String> component15() {
        return this.swipeAnalytics;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getStoreName() {
        return this.storeName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Text getViewOrderDetail() {
        return this.viewOrderDetail;
    }

    @NotNull
    public final OrderStatusListItem copy(@JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("imageDefinition") @NotNull ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @NotNull Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("storeName") @Nullable Text storeName, @JsonProperty("viewOrderDetail") @Nullable Text viewOrderDetail, @JsonProperty("thumbnailUrl") @Nullable Text thumbnailUrl, @JsonProperty("poiCode") @Nullable Text poiCode, @JsonProperty("redemptionStatus") @Nullable Integer redemptionStatus, @JsonProperty("orderId") @Nullable Text orderId, @JsonProperty("txnhubId") @Nullable Text txnhubId, @JsonProperty("swipeAnalytics") @Nullable Map<String, String> swipeAnalytics, @JsonProperty("updatedAt") long updatedAt) {
        Intrinsics.checkNotNullParameter(imageDefinition, "imageDefinition");
        Intrinsics.checkNotNullParameter(title, CBSpecialEventsConstants.TITLE);
        return new OrderStatusListItem(primaryCta, secondaryCta, moduleCta, analyticsListValue, imageDefinition, title, subtitle, storeName, viewOrderDetail, thumbnailUrl, poiCode, redemptionStatus, orderId, txnhubId, swipeAnalytics, updatedAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderStatusListItem)) {
            return false;
        }
        OrderStatusListItem orderStatusListItem = (OrderStatusListItem) other;
        return Intrinsics.areEqual(this.primaryCta, orderStatusListItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, orderStatusListItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, orderStatusListItem.moduleCta) && Intrinsics.areEqual(this.analyticsListValue, orderStatusListItem.analyticsListValue) && Intrinsics.areEqual(this.imageDefinition, orderStatusListItem.imageDefinition) && Intrinsics.areEqual(this.title, orderStatusListItem.title) && Intrinsics.areEqual(this.subtitle, orderStatusListItem.subtitle) && Intrinsics.areEqual(this.storeName, orderStatusListItem.storeName) && Intrinsics.areEqual(this.viewOrderDetail, orderStatusListItem.viewOrderDetail) && Intrinsics.areEqual(this.thumbnailUrl, orderStatusListItem.thumbnailUrl) && Intrinsics.areEqual(this.poiCode, orderStatusListItem.poiCode) && Intrinsics.areEqual(this.redemptionStatus, orderStatusListItem.redemptionStatus) && Intrinsics.areEqual(this.orderId, orderStatusListItem.orderId) && Intrinsics.areEqual(this.txnhubId, orderStatusListItem.txnhubId) && Intrinsics.areEqual(this.swipeAnalytics, orderStatusListItem.swipeAnalytics) && this.updatedAt == orderStatusListItem.updatedAt;
    }

    @Nullable
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @NotNull
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final Text getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final Text getPoiCode() {
        return this.poiCode;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final Integer getRedemptionStatus() {
        return this.redemptionStatus;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final Text getStoreName() {
        return this.storeName;
    }

    @Nullable
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final Map<String, String> getSwipeAnalytics() {
        return this.swipeAnalytics;
    }

    @Nullable
    public final Text getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @NotNull
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    public final Text getTxnhubId() {
        return this.txnhubId;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    public final Text getViewOrderDetail() {
        return this.viewOrderDetail;
    }

    public int hashCode() {
        CTA cta = this.primaryCta;
        int iHashCode = (cta == null ? 0 : cta.hashCode()) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode2 = (iHashCode + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode3 = (iHashCode2 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str = this.analyticsListValue;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.imageDefinition.hashCode()) * 31) + this.title.hashCode()) * 31;
        Text text = this.subtitle;
        int iHashCode5 = (iHashCode4 + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.storeName;
        int iHashCode6 = (iHashCode5 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.viewOrderDetail;
        int iHashCode7 = (iHashCode6 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.thumbnailUrl;
        int iHashCode8 = (iHashCode7 + (text4 == null ? 0 : text4.hashCode())) * 31;
        Text text5 = this.poiCode;
        int iHashCode9 = (iHashCode8 + (text5 == null ? 0 : text5.hashCode())) * 31;
        Integer num = this.redemptionStatus;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Text text6 = this.orderId;
        int iHashCode11 = (iHashCode10 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.txnhubId;
        int iHashCode12 = (iHashCode11 + (text7 == null ? 0 : text7.hashCode())) * 31;
        Map<String, String> map = this.swipeAnalytics;
        return ((iHashCode12 + (map != null ? map.hashCode() : 0)) * 31) + Long.hashCode(this.updatedAt);
    }

    @NotNull
    public String toString() {
        return "OrderStatusListItem(primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", analyticsListValue=" + this.analyticsListValue + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", storeName=" + this.storeName + ", viewOrderDetail=" + this.viewOrderDetail + ", thumbnailUrl=" + this.thumbnailUrl + ", poiCode=" + this.poiCode + ", redemptionStatus=" + this.redemptionStatus + ", orderId=" + this.orderId + ", txnhubId=" + this.txnhubId + ", swipeAnalytics=" + this.swipeAnalytics + ", updatedAt=" + this.updatedAt + ")";
    }

    public /* synthetic */ OrderStatusListItem(CTA cta, CTA cta2, CTA cta3, String str, ImageDefinition imageDefinition, Text text, Text text2, Text text3, Text text4, Text text5, Text text6, Integer num, Text text7, Text text8, Map map, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cta, (i & 2) != 0 ? null : cta2, (i & 4) != 0 ? null : cta3, (i & 8) != 0 ? null : str, imageDefinition, text, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : text3, (i & 256) != 0 ? null : text4, (i & 512) != 0 ? null : text5, (i & 1024) != 0 ? null : text6, (i & 2048) != 0 ? null : num, (i & 4096) != 0 ? null : text7, (i & 8192) != 0 ? null : text8, (i & 16384) != 0 ? null : map, (i & 32768) != 0 ? System.currentTimeMillis() : j);
    }
}
