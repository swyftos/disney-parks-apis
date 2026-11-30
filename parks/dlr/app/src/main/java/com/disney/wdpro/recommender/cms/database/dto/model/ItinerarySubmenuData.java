package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b\u0080\u0001\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001a\u0010C\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001a\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001a\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001a\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001a\u0010[\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001a\u0010^\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001a\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001a\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\tR\u001a\u0010p\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR\u0013\u0010s\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\u0007R\u001a\u0010u\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0007\"\u0004\bw\u0010\tR\u001a\u0010x\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u0007\"\u0004\bz\u0010\tR\u0014\u0010{\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b|\u0010\u0007R\u0014\u0010}\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b~\u0010\u0007R\u0015\u0010\u007f\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007R\u0016\u0010\u0081\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0007R\u0016\u0010\u0083\u0001\u001a\u00020\u0005X\u0086D¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItinerarySubmenuData;", "", "<init>", "()V", "modifyPlanCta", "", "getModifyPlanCta", "()Ljava/lang/String;", "setModifyPlanCta", "(Ljava/lang/String;)V", "modifyPlanDeepLink", "getModifyPlanDeepLink", "setModifyPlanDeepLink", "modifyPlanIcon", "getModifyPlanIcon", "setModifyPlanIcon", "cancelWalkUpDeeplink", "getCancelWalkUpDeeplink", "setCancelWalkUpDeeplink", "cancelWalkUpDescription", "getCancelWalkUpDescription", "setCancelWalkUpDescription", "cancelWalkUpIcon", "getCancelWalkUpIcon", "setCancelWalkUpIcon", "changeGuestsVQDeeplink", "getChangeGuestsVQDeeplink", "setChangeGuestsVQDeeplink", "changeGuestsDescription", "getChangeGuestsDescription", "setChangeGuestsDescription", "changeGuestsIcon", "getChangeGuestsIcon", "setChangeGuestsIcon", "getDirectionsDeeplink", "getGetDirectionsDeeplink", "setGetDirectionsDeeplink", "getDirectionsDescription", "getGetDirectionsDescription", "setGetDirectionsDescription", "getDirectionsIcon", "getGetDirectionsIcon", "setGetDirectionsIcon", "modifyPartyDescription", "getModifyPartyDescription", "setModifyPartyDescription", "modifyPartyIcon", "getModifyPartyIcon", "setModifyPartyIcon", "modifyPlanMinAppVersion", "getModifyPlanMinAppVersion", "setModifyPlanMinAppVersion", "redeemDescription", "getRedeemDescription", "setRedeemDescription", "redeemIcon", "getRedeemIcon", "setRedeemIcon", "removePlanDescription", "getRemovePlanDescription", "setRemovePlanDescription", "removePlanIcon", "getRemovePlanIcon", "setRemovePlanIcon", "removeReminderDescription", "getRemoveReminderDescription", "setRemoveReminderDescription", "removeReminderIcon", "getRemoveReminderIcon", "setRemoveReminderIcon", "swapPlanDescription", "getSwapPlanDescription", "setSwapPlanDescription", "swapPlanIcon", "getSwapPlanIcon", "setSwapPlanIcon", "viewDetailsDescription", "getViewDetailsDescription", "setViewDetailsDescription", "viewDetailsIcon", "getViewDetailsIcon", "setViewDetailsIcon", "viewMenuDeeplink", "getViewMenuDeeplink", "setViewMenuDeeplink", "viewMenuDescription", "getViewMenuDescription", "setViewMenuDescription", "viewMenuIcon", "getViewMenuIcon", "setViewMenuIcon", "viewPartyHeaderAccessibility", "getViewPartyHeaderAccessibility", "setViewPartyHeaderAccessibility", "viewPartyGuestAccessibility", "getViewPartyGuestAccessibility", "setViewPartyGuestAccessibility", "viewPartyDescription", "getViewPartyDescription", "setViewPartyDescription", "viewPartyIcon", "getViewPartyIcon", "setViewPartyIcon", "viewReservationDetailsDescription", "getViewReservationDetailsDescription", "setViewReservationDetailsDescription", "viewReservationDetailsIcon", "getViewReservationDetailsIcon", "setViewReservationDetailsIcon", "viewVirtualQueuesDescription", "getViewVirtualQueuesDescription", "setViewVirtualQueuesDescription", "viewVirtualQueuesIcon", "getViewVirtualQueuesIcon", "setViewVirtualQueuesIcon", "updateCheckInDescription", "getUpdateCheckInDescription", "completedRecommendationIcon", "getCompletedRecommendationIcon", "setCompletedRecommendationIcon", "completedRecommendationDescription", "getCompletedRecommendationDescription", "setCompletedRecommendationDescription", "digitalKeyIcon", "getDigitalKeyIcon", "digitalKeyDeepLink", "getDigitalKeyDeepLink", "digitalKeyDescription", "getDigitalKeyDescription", "resortCheckInIcon", "getResortCheckInIcon", "resortCheckInDescription", "getResortCheckInDescription", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ItinerarySubmenuData {

    @NotNull
    private String modifyPlanCta = "";

    @NotNull
    private String modifyPlanDeepLink = "";

    @NotNull
    private String modifyPlanIcon = "";

    @NotNull
    private String cancelWalkUpDeeplink = "";

    @NotNull
    private String cancelWalkUpDescription = "";

    @NotNull
    private String cancelWalkUpIcon = "";

    @NotNull
    private String changeGuestsVQDeeplink = "";

    @NotNull
    private String changeGuestsDescription = "";

    @NotNull
    private String changeGuestsIcon = "";

    @NotNull
    private String getDirectionsDeeplink = "";

    @NotNull
    private String getDirectionsDescription = "";

    @NotNull
    private String getDirectionsIcon = "";

    @NotNull
    private String modifyPartyDescription = "";

    @NotNull
    private String modifyPartyIcon = "";

    @NotNull
    private String modifyPlanMinAppVersion = "";

    @NotNull
    private String redeemDescription = "";

    @NotNull
    private String redeemIcon = "";

    @NotNull
    private String removePlanDescription = "";

    @NotNull
    private String removePlanIcon = "";

    @NotNull
    private String removeReminderDescription = "";

    @NotNull
    private String removeReminderIcon = "";

    @NotNull
    private String swapPlanDescription = "";

    @NotNull
    private String swapPlanIcon = "";

    @NotNull
    private String viewDetailsDescription = "";

    @NotNull
    private String viewDetailsIcon = "";

    @NotNull
    private String viewMenuDeeplink = "";

    @NotNull
    private String viewMenuDescription = "";

    @NotNull
    private String viewMenuIcon = "";

    @NotNull
    private String viewPartyHeaderAccessibility = "";

    @NotNull
    private String viewPartyGuestAccessibility = "";

    @NotNull
    private String viewPartyDescription = "";

    @NotNull
    private String viewPartyIcon = "";

    @NotNull
    private String viewReservationDetailsDescription = "";

    @NotNull
    private String viewReservationDetailsIcon = "";

    @NotNull
    private String viewVirtualQueuesDescription = "";

    @NotNull
    private String viewVirtualQueuesIcon = "";

    @Nullable
    private final String updateCheckInDescription = "";

    @NotNull
    private String completedRecommendationIcon = "";

    @NotNull
    private String completedRecommendationDescription = "";

    @NotNull
    private final String digitalKeyIcon = "";

    @NotNull
    private final String digitalKeyDeepLink = "";

    @NotNull
    private final String digitalKeyDescription = "";

    @NotNull
    private final String resortCheckInIcon = "";

    @NotNull
    private final String resortCheckInDescription = "";

    @NotNull
    public final String getCancelWalkUpDeeplink() {
        return this.cancelWalkUpDeeplink;
    }

    @NotNull
    public final String getCancelWalkUpDescription() {
        return this.cancelWalkUpDescription;
    }

    @NotNull
    public final String getCancelWalkUpIcon() {
        return this.cancelWalkUpIcon;
    }

    @NotNull
    public final String getChangeGuestsDescription() {
        return this.changeGuestsDescription;
    }

    @NotNull
    public final String getChangeGuestsIcon() {
        return this.changeGuestsIcon;
    }

    @NotNull
    public final String getChangeGuestsVQDeeplink() {
        return this.changeGuestsVQDeeplink;
    }

    @NotNull
    public final String getCompletedRecommendationDescription() {
        return this.completedRecommendationDescription;
    }

    @NotNull
    public final String getCompletedRecommendationIcon() {
        return this.completedRecommendationIcon;
    }

    @NotNull
    public final String getDigitalKeyDeepLink() {
        return this.digitalKeyDeepLink;
    }

    @NotNull
    public final String getDigitalKeyDescription() {
        return this.digitalKeyDescription;
    }

    @NotNull
    public final String getDigitalKeyIcon() {
        return this.digitalKeyIcon;
    }

    @NotNull
    public final String getGetDirectionsDeeplink() {
        return this.getDirectionsDeeplink;
    }

    @NotNull
    public final String getGetDirectionsDescription() {
        return this.getDirectionsDescription;
    }

    @NotNull
    public final String getGetDirectionsIcon() {
        return this.getDirectionsIcon;
    }

    @NotNull
    public final String getModifyPartyDescription() {
        return this.modifyPartyDescription;
    }

    @NotNull
    public final String getModifyPartyIcon() {
        return this.modifyPartyIcon;
    }

    @NotNull
    public final String getModifyPlanCta() {
        return this.modifyPlanCta;
    }

    @NotNull
    public final String getModifyPlanDeepLink() {
        return this.modifyPlanDeepLink;
    }

    @NotNull
    public final String getModifyPlanIcon() {
        return this.modifyPlanIcon;
    }

    @NotNull
    public final String getModifyPlanMinAppVersion() {
        return this.modifyPlanMinAppVersion;
    }

    @NotNull
    public final String getRedeemDescription() {
        return this.redeemDescription;
    }

    @NotNull
    public final String getRedeemIcon() {
        return this.redeemIcon;
    }

    @NotNull
    public final String getRemovePlanDescription() {
        return this.removePlanDescription;
    }

    @NotNull
    public final String getRemovePlanIcon() {
        return this.removePlanIcon;
    }

    @NotNull
    public final String getRemoveReminderDescription() {
        return this.removeReminderDescription;
    }

    @NotNull
    public final String getRemoveReminderIcon() {
        return this.removeReminderIcon;
    }

    @NotNull
    public final String getResortCheckInDescription() {
        return this.resortCheckInDescription;
    }

    @NotNull
    public final String getResortCheckInIcon() {
        return this.resortCheckInIcon;
    }

    @NotNull
    public final String getSwapPlanDescription() {
        return this.swapPlanDescription;
    }

    @NotNull
    public final String getSwapPlanIcon() {
        return this.swapPlanIcon;
    }

    @Nullable
    public final String getUpdateCheckInDescription() {
        return this.updateCheckInDescription;
    }

    @NotNull
    public final String getViewDetailsDescription() {
        return this.viewDetailsDescription;
    }

    @NotNull
    public final String getViewDetailsIcon() {
        return this.viewDetailsIcon;
    }

    @NotNull
    public final String getViewMenuDeeplink() {
        return this.viewMenuDeeplink;
    }

    @NotNull
    public final String getViewMenuDescription() {
        return this.viewMenuDescription;
    }

    @NotNull
    public final String getViewMenuIcon() {
        return this.viewMenuIcon;
    }

    @NotNull
    public final String getViewPartyDescription() {
        return this.viewPartyDescription;
    }

    @NotNull
    public final String getViewPartyGuestAccessibility() {
        return this.viewPartyGuestAccessibility;
    }

    @NotNull
    public final String getViewPartyHeaderAccessibility() {
        return this.viewPartyHeaderAccessibility;
    }

    @NotNull
    public final String getViewPartyIcon() {
        return this.viewPartyIcon;
    }

    @NotNull
    public final String getViewReservationDetailsDescription() {
        return this.viewReservationDetailsDescription;
    }

    @NotNull
    public final String getViewReservationDetailsIcon() {
        return this.viewReservationDetailsIcon;
    }

    @NotNull
    public final String getViewVirtualQueuesDescription() {
        return this.viewVirtualQueuesDescription;
    }

    @NotNull
    public final String getViewVirtualQueuesIcon() {
        return this.viewVirtualQueuesIcon;
    }

    public final void setCancelWalkUpDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancelWalkUpDeeplink = str;
    }

    public final void setCancelWalkUpDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancelWalkUpDescription = str;
    }

    public final void setCancelWalkUpIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancelWalkUpIcon = str;
    }

    public final void setChangeGuestsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.changeGuestsDescription = str;
    }

    public final void setChangeGuestsIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.changeGuestsIcon = str;
    }

    public final void setChangeGuestsVQDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.changeGuestsVQDeeplink = str;
    }

    public final void setCompletedRecommendationDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.completedRecommendationDescription = str;
    }

    public final void setCompletedRecommendationIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.completedRecommendationIcon = str;
    }

    public final void setGetDirectionsDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getDirectionsDeeplink = str;
    }

    public final void setGetDirectionsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getDirectionsDescription = str;
    }

    public final void setGetDirectionsIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getDirectionsIcon = str;
    }

    public final void setModifyPartyDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPartyDescription = str;
    }

    public final void setModifyPartyIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPartyIcon = str;
    }

    public final void setModifyPlanCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPlanCta = str;
    }

    public final void setModifyPlanDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPlanDeepLink = str;
    }

    public final void setModifyPlanIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPlanIcon = str;
    }

    public final void setModifyPlanMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifyPlanMinAppVersion = str;
    }

    public final void setRedeemDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redeemDescription = str;
    }

    public final void setRedeemIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redeemIcon = str;
    }

    public final void setRemovePlanDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removePlanDescription = str;
    }

    public final void setRemovePlanIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removePlanIcon = str;
    }

    public final void setRemoveReminderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removeReminderDescription = str;
    }

    public final void setRemoveReminderIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removeReminderIcon = str;
    }

    public final void setSwapPlanDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swapPlanDescription = str;
    }

    public final void setSwapPlanIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swapPlanIcon = str;
    }

    public final void setViewDetailsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewDetailsDescription = str;
    }

    public final void setViewDetailsIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewDetailsIcon = str;
    }

    public final void setViewMenuDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewMenuDeeplink = str;
    }

    public final void setViewMenuDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewMenuDescription = str;
    }

    public final void setViewMenuIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewMenuIcon = str;
    }

    public final void setViewPartyDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewPartyDescription = str;
    }

    public final void setViewPartyGuestAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewPartyGuestAccessibility = str;
    }

    public final void setViewPartyHeaderAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewPartyHeaderAccessibility = str;
    }

    public final void setViewPartyIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewPartyIcon = str;
    }

    public final void setViewReservationDetailsDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewReservationDetailsDescription = str;
    }

    public final void setViewReservationDetailsIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewReservationDetailsIcon = str;
    }

    public final void setViewVirtualQueuesDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewVirtualQueuesDescription = str;
    }

    public final void setViewVirtualQueuesIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.viewVirtualQueuesIcon = str;
    }
}
