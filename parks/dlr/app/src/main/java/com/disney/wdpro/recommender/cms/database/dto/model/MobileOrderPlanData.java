package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010\u0007\n\u0002\b\t\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\t¨\u0006>"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/MobileOrderPlanData;", "", "<init>", "()V", "arrivalHeader", "", "getArrivalHeader", "()Ljava/lang/String;", "setArrivalHeader", "(Ljava/lang/String;)V", "checkStatusCta", "getCheckStatusCta", "setCheckStatusCta", "recommendedArrivalHeader", "getRecommendedArrivalHeader", "setRecommendedArrivalHeader", "expiredDescription", "getExpiredDescription", "setExpiredDescription", "myOrdersCta", "getMyOrdersCta", "setMyOrdersCta", "myOrdersDeeplink", "getMyOrdersDeeplink", "setMyOrdersDeeplink", "prepareOrderDeeplink", "getPrepareOrderDeeplink", "setPrepareOrderDeeplink", "orderStatusDeeplink", "getOrderStatusDeeplink", "setOrderStatusDeeplink", "placeOrderCta", "getPlaceOrderCta", "setPlaceOrderCta", "placeOrderDeeplink", "getPlaceOrderDeeplink", "setPlaceOrderDeeplink", "showCheckOrderStatusStates", "getShowCheckOrderStatusStates", "setShowCheckOrderStatusStates", "showEarlyOrderStatusStates", "getShowEarlyOrderStatusStates", "setShowEarlyOrderStatusStates", "showExpiredStatusStates", "getShowExpiredStatusStates", "setShowExpiredStatusStates", "showPlaceOrderStatusStates", "getShowPlaceOrderStatusStates", "setShowPlaceOrderStatusStates", "statusImage", "getStatusImage", "setStatusImage", "statusImageAspectRatio", "", "getStatusImageAspectRatio", "()F", "setStatusImageAspectRatio", "(F)V", "statusImageAccessibility", "getStatusImageAccessibility", "setStatusImageAccessibility", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class MobileOrderPlanData {

    @NotNull
    public static final String KEY = "mobileOrderPlanData";
    private float statusImageAspectRatio;

    @NotNull
    private String arrivalHeader = "";

    @NotNull
    private String checkStatusCta = "";

    @NotNull
    private String recommendedArrivalHeader = "";

    @NotNull
    private String expiredDescription = "";

    @NotNull
    private String myOrdersCta = "";

    @NotNull
    private String myOrdersDeeplink = "";

    @NotNull
    private String prepareOrderDeeplink = "";

    @NotNull
    private String orderStatusDeeplink = "";

    @NotNull
    private String placeOrderCta = "";

    @NotNull
    private String placeOrderDeeplink = "";

    @NotNull
    private String showCheckOrderStatusStates = "";

    @NotNull
    private String showEarlyOrderStatusStates = "";

    @NotNull
    private String showExpiredStatusStates = "";

    @NotNull
    private String showPlaceOrderStatusStates = "";

    @NotNull
    private String statusImage = "";

    @NotNull
    private String statusImageAccessibility = "";

    @NotNull
    public final String getArrivalHeader() {
        return this.arrivalHeader;
    }

    @NotNull
    public final String getCheckStatusCta() {
        return this.checkStatusCta;
    }

    @NotNull
    public final String getExpiredDescription() {
        return this.expiredDescription;
    }

    @NotNull
    public final String getMyOrdersCta() {
        return this.myOrdersCta;
    }

    @NotNull
    public final String getMyOrdersDeeplink() {
        return this.myOrdersDeeplink;
    }

    @NotNull
    public final String getOrderStatusDeeplink() {
        return this.orderStatusDeeplink;
    }

    @NotNull
    public final String getPlaceOrderCta() {
        return this.placeOrderCta;
    }

    @NotNull
    public final String getPlaceOrderDeeplink() {
        return this.placeOrderDeeplink;
    }

    @NotNull
    public final String getPrepareOrderDeeplink() {
        return this.prepareOrderDeeplink;
    }

    @NotNull
    public final String getRecommendedArrivalHeader() {
        return this.recommendedArrivalHeader;
    }

    @NotNull
    public final String getShowCheckOrderStatusStates() {
        return this.showCheckOrderStatusStates;
    }

    @NotNull
    public final String getShowEarlyOrderStatusStates() {
        return this.showEarlyOrderStatusStates;
    }

    @NotNull
    public final String getShowExpiredStatusStates() {
        return this.showExpiredStatusStates;
    }

    @NotNull
    public final String getShowPlaceOrderStatusStates() {
        return this.showPlaceOrderStatusStates;
    }

    @NotNull
    public final String getStatusImage() {
        return this.statusImage;
    }

    @NotNull
    public final String getStatusImageAccessibility() {
        return this.statusImageAccessibility;
    }

    public final float getStatusImageAspectRatio() {
        return this.statusImageAspectRatio;
    }

    public final void setArrivalHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.arrivalHeader = str;
    }

    public final void setCheckStatusCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.checkStatusCta = str;
    }

    public final void setExpiredDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expiredDescription = str;
    }

    public final void setMyOrdersCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myOrdersCta = str;
    }

    public final void setMyOrdersDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.myOrdersDeeplink = str;
    }

    public final void setOrderStatusDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.orderStatusDeeplink = str;
    }

    public final void setPlaceOrderCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.placeOrderCta = str;
    }

    public final void setPlaceOrderDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.placeOrderDeeplink = str;
    }

    public final void setPrepareOrderDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prepareOrderDeeplink = str;
    }

    public final void setRecommendedArrivalHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recommendedArrivalHeader = str;
    }

    public final void setShowCheckOrderStatusStates(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showCheckOrderStatusStates = str;
    }

    public final void setShowEarlyOrderStatusStates(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showEarlyOrderStatusStates = str;
    }

    public final void setShowExpiredStatusStates(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showExpiredStatusStates = str;
    }

    public final void setShowPlaceOrderStatusStates(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showPlaceOrderStatusStates = str;
    }

    public final void setStatusImage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.statusImage = str;
    }

    public final void setStatusImageAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.statusImageAccessibility = str;
    }

    public final void setStatusImageAspectRatio(float f) {
        this.statusImageAspectRatio = f;
    }
}
