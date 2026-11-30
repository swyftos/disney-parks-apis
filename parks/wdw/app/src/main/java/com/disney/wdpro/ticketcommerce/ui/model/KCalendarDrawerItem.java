package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010.R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001dR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u0010\u001dR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010\u001dR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010\u001dR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b>\u0010\u001b\"\u0004\b?\u0010\u001dR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bC\u0010E\"\u0004\bF\u0010GR$\u0010H\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010\u0019\u001a\u0004\bI\u0010\u001b\"\u0004\bJ\u0010\u001d¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/KCalendarDrawerItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "textViewMultiDayDetails", "pricePerDay", CouchbaseResourceConstants.PRICE_PER_TICKET, "ticketDates", "Ljava/math/BigDecimal;", "bdPricePerDay", "bdPricePerTicket", "", "numberOfDays", "dateSelectedText", "startDate", "endDate", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "validityDatesDisclaimer", CouchbaseResourceConstants.TRAY_PRICE_RANGE, CouchbaseResourceConstants.TRAY_LINK_TEXT, CouchbaseResourceConstants.TRAY_LINK, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getViewType", "()I", "Ljava/lang/String;", "getTextViewMultiDayDetails", "()Ljava/lang/String;", "setTextViewMultiDayDetails", "(Ljava/lang/String;)V", "getPricePerDay", "setPricePerDay", "getPricePerTicket", "setPricePerTicket", "getTicketDates", "setTicketDates", "Ljava/math/BigDecimal;", "getBdPricePerDay", "()Ljava/math/BigDecimal;", "setBdPricePerDay", "(Ljava/math/BigDecimal;)V", "getBdPricePerTicket", "setBdPricePerTicket", "I", "getNumberOfDays", "setNumberOfDays", "(I)V", "getDateSelectedText", "setDateSelectedText", "getStartDate", "setStartDate", "getEndDate", "setEndDate", "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "getAgeGroup", "()Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "setAgeGroup", "(Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;)V", "getValidityDatesDisclaimer", "setValidityDatesDisclaimer", "getTrayPriceRange", "setTrayPriceRange", "getTrayLinkText", "setTrayLinkText", "getTrayLink", "setTrayLink", "", "isRequestAccessibilityFocus", "Z", "()Z", "setRequestAccessibilityFocus", "(Z)V", "trayOneDayFromPricing", "getTrayOneDayFromPricing", "setTrayOneDayFromPricing", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KCalendarDrawerItem implements g {

    @NotNull
    private AgeGroup ageGroup;

    @Nullable
    private BigDecimal bdPricePerDay;

    @Nullable
    private BigDecimal bdPricePerTicket;

    @NotNull
    private String dateSelectedText;

    @NotNull
    private String endDate;
    private boolean isRequestAccessibilityFocus;
    private int numberOfDays;

    @NotNull
    private String pricePerDay;

    @NotNull
    private String pricePerTicket;

    @NotNull
    private String startDate;

    @NotNull
    private String textViewMultiDayDetails;

    @NotNull
    private String ticketDates;

    @NotNull
    private String trayLink;

    @NotNull
    private String trayLinkText;

    @Nullable
    private String trayOneDayFromPricing;

    @Nullable
    private String trayPriceRange;

    @Nullable
    private String validityDatesDisclaimer;

    public KCalendarDrawerItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable BigDecimal bigDecimal, @Nullable BigDecimal bigDecimal2, int i, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull AgeGroup ageGroup, @Nullable String str8, @Nullable String str9, @NotNull String str10, @NotNull String str11) {
        Intrinsics.checkNotNullParameter(str, "textViewMultiDayDetails");
        Intrinsics.checkNotNullParameter(str2, "pricePerDay");
        Intrinsics.checkNotNullParameter(str3, CouchbaseResourceConstants.PRICE_PER_TICKET);
        Intrinsics.checkNotNullParameter(str4, "ticketDates");
        Intrinsics.checkNotNullParameter(str5, "dateSelectedText");
        Intrinsics.checkNotNullParameter(str6, "startDate");
        Intrinsics.checkNotNullParameter(str7, "endDate");
        Intrinsics.checkNotNullParameter(ageGroup, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
        Intrinsics.checkNotNullParameter(str10, CouchbaseResourceConstants.TRAY_LINK_TEXT);
        Intrinsics.checkNotNullParameter(str11, CouchbaseResourceConstants.TRAY_LINK);
        this.textViewMultiDayDetails = str;
        this.pricePerDay = str2;
        this.pricePerTicket = str3;
        this.ticketDates = str4;
        this.bdPricePerDay = bigDecimal;
        this.bdPricePerTicket = bigDecimal2;
        this.numberOfDays = i;
        this.dateSelectedText = str5;
        this.startDate = str6;
        this.endDate = str7;
        this.ageGroup = ageGroup;
        this.validityDatesDisclaimer = str8;
        this.trayPriceRange = str9;
        this.trayLinkText = str10;
        this.trayLink = str11;
    }

    @NotNull
    public final AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    public final BigDecimal getBdPricePerDay() {
        return this.bdPricePerDay;
    }

    @Nullable
    public final BigDecimal getBdPricePerTicket() {
        return this.bdPricePerTicket;
    }

    @NotNull
    public final String getDateSelectedText() {
        return this.dateSelectedText;
    }

    @NotNull
    public final String getEndDate() {
        return this.endDate;
    }

    public final int getNumberOfDays() {
        return this.numberOfDays;
    }

    @NotNull
    public final String getPricePerDay() {
        return this.pricePerDay;
    }

    @NotNull
    public final String getPricePerTicket() {
        return this.pricePerTicket;
    }

    @NotNull
    public final String getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getTextViewMultiDayDetails() {
        return this.textViewMultiDayDetails;
    }

    @NotNull
    public final String getTicketDates() {
        return this.ticketDates;
    }

    @NotNull
    public final String getTrayLink() {
        return this.trayLink;
    }

    @NotNull
    public final String getTrayLinkText() {
        return this.trayLinkText;
    }

    @Nullable
    public final String getTrayOneDayFromPricing() {
        return this.trayOneDayFromPricing;
    }

    @Nullable
    public final String getTrayPriceRange() {
        return this.trayPriceRange;
    }

    @Nullable
    public final String getValidityDatesDisclaimer() {
        return this.validityDatesDisclaimer;
    }

    public int getViewType() {
        return 9;
    }

    /* JADX INFO: renamed from: isRequestAccessibilityFocus, reason: from getter */
    public final boolean getIsRequestAccessibilityFocus() {
        return this.isRequestAccessibilityFocus;
    }

    public final void setAgeGroup(@NotNull AgeGroup ageGroup) {
        Intrinsics.checkNotNullParameter(ageGroup, "<set-?>");
        this.ageGroup = ageGroup;
    }

    public final void setBdPricePerDay(@Nullable BigDecimal bigDecimal) {
        this.bdPricePerDay = bigDecimal;
    }

    public final void setBdPricePerTicket(@Nullable BigDecimal bigDecimal) {
        this.bdPricePerTicket = bigDecimal;
    }

    public final void setDateSelectedText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateSelectedText = str;
    }

    public final void setEndDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endDate = str;
    }

    public final void setNumberOfDays(int i) {
        this.numberOfDays = i;
    }

    public final void setPricePerDay(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pricePerDay = str;
    }

    public final void setPricePerTicket(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pricePerTicket = str;
    }

    public final void setRequestAccessibilityFocus(boolean z) {
        this.isRequestAccessibilityFocus = z;
    }

    public final void setStartDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.startDate = str;
    }

    public final void setTextViewMultiDayDetails(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.textViewMultiDayDetails = str;
    }

    public final void setTicketDates(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ticketDates = str;
    }

    public final void setTrayLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trayLink = str;
    }

    public final void setTrayLinkText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trayLinkText = str;
    }

    public final void setTrayOneDayFromPricing(@Nullable String str) {
        this.trayOneDayFromPricing = str;
    }

    public final void setTrayPriceRange(@Nullable String str) {
        this.trayPriceRange = str;
    }

    public final void setValidityDatesDisclaimer(@Nullable String str) {
        this.validityDatesDisclaimer = str;
    }
}
