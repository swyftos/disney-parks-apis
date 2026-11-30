package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b \u0010\u0015¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "formattedTime", "mealPeriod", "", "partySize", CBDineDetailConstants.CONFIRMATION_NUMBER, "accessibilityConfirmationNumber", CBDineDetailConstants.EXPERIENCE_TYPE, "confirmationNumberLabel", "reservationAtLabel", "reservationForLabel", "guestTotalLabel", "experienceTypeLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getViewType", "()I", "Ljava/lang/String;", "getFormattedTime", "()Ljava/lang/String;", "getMealPeriod", "I", "getPartySize", "getConfirmationNumber", "getAccessibilityConfirmationNumber", "getExperienceType", "getConfirmationNumberLabel", "getReservationAtLabel", "getReservationForLabel", "getGuestTotalLabel", "getExperienceTypeLabel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationInfoRecyclerModel implements g {

    @Nullable
    private final String accessibilityConfirmationNumber;

    @Nullable
    private final String confirmationNumber;

    @Nullable
    private final String confirmationNumberLabel;

    @Nullable
    private final String experienceType;

    @Nullable
    private final String experienceTypeLabel;

    @Nullable
    private final String formattedTime;

    @Nullable
    private final String guestTotalLabel;

    @Nullable
    private final String mealPeriod;
    private final int partySize;

    @Nullable
    private final String reservationAtLabel;

    @Nullable
    private final String reservationForLabel;

    public ReservationInfoRecyclerModel(@Nullable String str, @Nullable String str2, int i, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this.formattedTime = str;
        this.mealPeriod = str2;
        this.partySize = i;
        this.confirmationNumber = str3;
        this.accessibilityConfirmationNumber = str4;
        this.experienceType = str5;
        this.confirmationNumberLabel = str6;
        this.reservationAtLabel = str7;
        this.reservationForLabel = str8;
        this.guestTotalLabel = str9;
        this.experienceTypeLabel = str10;
    }

    @Nullable
    public final String getAccessibilityConfirmationNumber() {
        return this.accessibilityConfirmationNumber;
    }

    @Nullable
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    public final String getConfirmationNumberLabel() {
        return this.confirmationNumberLabel;
    }

    @Nullable
    public final String getExperienceType() {
        return this.experienceType;
    }

    @Nullable
    public final String getExperienceTypeLabel() {
        return this.experienceTypeLabel;
    }

    @Nullable
    public final String getFormattedTime() {
        return this.formattedTime;
    }

    @Nullable
    public final String getGuestTotalLabel() {
        return this.guestTotalLabel;
    }

    @Nullable
    public final String getMealPeriod() {
        return this.mealPeriod;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    @Nullable
    public final String getReservationAtLabel() {
        return this.reservationAtLabel;
    }

    @Nullable
    public final String getReservationForLabel() {
        return this.reservationForLabel;
    }

    public int getViewType() {
        return 102;
    }

    public /* synthetic */ ReservationInfoRecyclerModel(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9, (i2 & 1024) != 0 ? null : str10);
    }
}
