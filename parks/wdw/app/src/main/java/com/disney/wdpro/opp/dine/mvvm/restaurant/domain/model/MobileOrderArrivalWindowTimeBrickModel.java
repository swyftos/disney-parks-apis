package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.adapter.MobileOrderArrivalWindowsTimeBrickDA;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.google.common.base.y;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yo.j;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u008f\u0001\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u0016J\u0010\u0010&\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u0016J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u0016J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u0016J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u0016J\u0012\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u0016J\u0010\u0010+\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0096\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b0\u0010\u0016J\u0010\u00101\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b1\u0010\u001aJ\u001a\u00104\u001a\u00020\u00102\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b4\u00105R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00106R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b9\u0010#R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b:\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b;\u0010\u0016R\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b<\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b=\u0010\u0016R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00106\u001a\u0004\b>\u0010\u0016\"\u0004\b?\u0010@R$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00106\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010@R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\b\u0011\u0010,R\"\u0010\u0012\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010C\u001a\u0004\b\u0012\u0010,\"\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0016R\u0014\u0010I\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0016R\u0011\u0010J\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bJ\u0010,¨\u0006K"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lyo/j;", "Landroid/os/Parcelable;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "startTimeText", "endTimeText", "Ljava/util/Date;", "startTimeDate", "endTimeDate", "analyticsStartTimestamp", "requestId", "offerId", "status", "startTimeTimestamp", "endTimeTimestamp", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isRestaurantClosed", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "component3", "()Ljava/util/Date;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "()Z", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "toString", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "Ljava/util/Date;", "getStartTimeDate", "getEndTimeDate", "getAnalyticsStartTimestamp", "getRequestId", "getOfferId", "getStatus", "getStartTimeTimestamp", "setStartTimeTimestamp", "(Ljava/lang/String;)V", "getEndTimeTimestamp", "setEndTimeTimestamp", "Z", "setSelected", "(Z)V", "getStartTime", "startTime", "getEndTime", "endTime", "isArrivalWindowOfferAvailable", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderArrivalWindowTimeBrickModel implements g, j, Parcelable {

    @NotNull
    private final String analyticsStartTimestamp;

    @Nullable
    private final Date endTimeDate;

    @Nullable
    private final String endTimeText;

    @Nullable
    private String endTimeTimestamp;
    private final boolean isRestaurantClosed;
    private boolean isSelected;

    @NotNull
    private final String offerId;

    @NotNull
    private final String requestId;

    @Nullable
    private final Date startTimeDate;

    @Nullable
    private final String startTimeText;

    @Nullable
    private String startTimeTimestamp;

    @Nullable
    private final String status;

    @NotNull
    public static final Parcelable.Creator<MobileOrderArrivalWindowTimeBrickModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MobileOrderArrivalWindowTimeBrickModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MobileOrderArrivalWindowTimeBrickModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Date date = (Date) parcel.readSerializable();
            Date date2 = (Date) parcel.readSerializable();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new MobileOrderArrivalWindowTimeBrickModel(string, string2, date, date2, string3, string4, string5, string6, string7, string8, z, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MobileOrderArrivalWindowTimeBrickModel[] newArray(int i) {
            return new MobileOrderArrivalWindowTimeBrickModel[i];
        }
    }

    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel() {
        this(null, null, null, null, null, null, null, null, null, null, false, false, 4095, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getStartTimeText() {
        return this.startTimeText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getEndTimeText() {
        return this.endTimeText;
    }

    public static /* synthetic */ MobileOrderArrivalWindowTimeBrickModel copy$default(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, String str, String str2, Date date, Date date2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderArrivalWindowTimeBrickModel.startTimeText;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderArrivalWindowTimeBrickModel.endTimeText;
        }
        if ((i & 4) != 0) {
            date = mobileOrderArrivalWindowTimeBrickModel.startTimeDate;
        }
        if ((i & 8) != 0) {
            date2 = mobileOrderArrivalWindowTimeBrickModel.endTimeDate;
        }
        if ((i & 16) != 0) {
            str3 = mobileOrderArrivalWindowTimeBrickModel.analyticsStartTimestamp;
        }
        if ((i & 32) != 0) {
            str4 = mobileOrderArrivalWindowTimeBrickModel.requestId;
        }
        if ((i & 64) != 0) {
            str5 = mobileOrderArrivalWindowTimeBrickModel.offerId;
        }
        if ((i & 128) != 0) {
            str6 = mobileOrderArrivalWindowTimeBrickModel.status;
        }
        if ((i & 256) != 0) {
            str7 = mobileOrderArrivalWindowTimeBrickModel.startTimeTimestamp;
        }
        if ((i & 512) != 0) {
            str8 = mobileOrderArrivalWindowTimeBrickModel.endTimeTimestamp;
        }
        if ((i & 1024) != 0) {
            z = mobileOrderArrivalWindowTimeBrickModel.isRestaurantClosed;
        }
        if ((i & 2048) != 0) {
            z2 = mobileOrderArrivalWindowTimeBrickModel.isSelected;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str3;
        String str14 = str4;
        return mobileOrderArrivalWindowTimeBrickModel.copy(str, str2, date, date2, str13, str14, str11, str12, str9, str10, z3, z4);
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getEndTimeTimestamp() {
        return this.endTimeTimestamp;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsRestaurantClosed() {
        return this.isRestaurantClosed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getStartTimeDate() {
        return this.startTimeDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getEndTimeDate() {
        return this.endTimeDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnalyticsStartTimestamp() {
        return this.analyticsStartTimestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStartTimeTimestamp() {
        return this.startTimeTimestamp;
    }

    @NotNull
    public final MobileOrderArrivalWindowTimeBrickModel copy(@Nullable String startTimeText, @Nullable String endTimeText, @Nullable Date startTimeDate, @Nullable Date endTimeDate, @NotNull String analyticsStartTimestamp, @NotNull String requestId, @NotNull String offerId, @Nullable String status, @Nullable String startTimeTimestamp, @Nullable String endTimeTimestamp, boolean isRestaurantClosed, boolean isSelected) {
        Intrinsics.checkNotNullParameter(analyticsStartTimestamp, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        return new MobileOrderArrivalWindowTimeBrickModel(startTimeText, endTimeText, startTimeDate, endTimeDate, analyticsStartTimestamp, requestId, offerId, status, startTimeTimestamp, endTimeTimestamp, isRestaurantClosed, isSelected);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderArrivalWindowTimeBrickModel)) {
            return false;
        }
        MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = (MobileOrderArrivalWindowTimeBrickModel) other;
        return Intrinsics.areEqual(this.startTimeText, mobileOrderArrivalWindowTimeBrickModel.startTimeText) && Intrinsics.areEqual(this.endTimeText, mobileOrderArrivalWindowTimeBrickModel.endTimeText) && Intrinsics.areEqual(this.startTimeDate, mobileOrderArrivalWindowTimeBrickModel.startTimeDate) && Intrinsics.areEqual(this.endTimeDate, mobileOrderArrivalWindowTimeBrickModel.endTimeDate) && Intrinsics.areEqual(this.analyticsStartTimestamp, mobileOrderArrivalWindowTimeBrickModel.analyticsStartTimestamp) && Intrinsics.areEqual(this.requestId, mobileOrderArrivalWindowTimeBrickModel.requestId) && Intrinsics.areEqual(this.offerId, mobileOrderArrivalWindowTimeBrickModel.offerId) && Intrinsics.areEqual(this.status, mobileOrderArrivalWindowTimeBrickModel.status) && Intrinsics.areEqual(this.startTimeTimestamp, mobileOrderArrivalWindowTimeBrickModel.startTimeTimestamp) && Intrinsics.areEqual(this.endTimeTimestamp, mobileOrderArrivalWindowTimeBrickModel.endTimeTimestamp) && this.isRestaurantClosed == mobileOrderArrivalWindowTimeBrickModel.isRestaurantClosed && this.isSelected == mobileOrderArrivalWindowTimeBrickModel.isSelected;
    }

    @NotNull
    public String getAnalyticsStartTimestamp() {
        return this.analyticsStartTimestamp;
    }

    @NotNull
    public String getEndTime() {
        String str = this.endTimeText;
        return str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str;
    }

    @Nullable
    public final Date getEndTimeDate() {
        return this.endTimeDate;
    }

    @Nullable
    public final String getEndTimeTimestamp() {
        return this.endTimeTimestamp;
    }

    @NotNull
    public String getOfferId() {
        return this.offerId;
    }

    @NotNull
    public String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public String getStartTime() {
        String str = this.startTimeText;
        return str == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str;
    }

    @Nullable
    public final Date getStartTimeDate() {
        return this.startTimeDate;
    }

    @Nullable
    public final String getStartTimeTimestamp() {
        return this.startTimeTimestamp;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public int getViewType() {
        return MobileOrderArrivalWindowsTimeBrickDA.VIEW_TYPE;
    }

    public int hashCode() {
        String str = this.startTimeText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endTimeText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Date date = this.startTimeDate;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.endTimeDate;
        int iHashCode4 = (((((((iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31) + this.analyticsStartTimestamp.hashCode()) * 31) + this.requestId.hashCode()) * 31) + this.offerId.hashCode()) * 31;
        String str3 = this.status;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.startTimeTimestamp;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.endTimeTimestamp;
        return ((((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRestaurantClosed)) * 31) + Boolean.hashCode(this.isSelected);
    }

    public final boolean isArrivalWindowOfferAvailable() {
        return !y.b(this.status) && StringsKt.equals("AVAILABLE", this.status, true);
    }

    public final boolean isRestaurantClosed() {
        return this.isRestaurantClosed;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public final void setEndTimeTimestamp(@Nullable String str) {
        this.endTimeTimestamp = str;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setStartTimeTimestamp(@Nullable String str) {
        this.startTimeTimestamp = str;
    }

    @NotNull
    public String toString() {
        return "MobileOrderArrivalWindowTimeBrickModel(startTimeText=" + this.startTimeText + ", endTimeText=" + this.endTimeText + ", startTimeDate=" + this.startTimeDate + ", endTimeDate=" + this.endTimeDate + ", analyticsStartTimestamp=" + this.analyticsStartTimestamp + ", requestId=" + this.requestId + ", offerId=" + this.offerId + ", status=" + this.status + ", startTimeTimestamp=" + this.startTimeTimestamp + ", endTimeTimestamp=" + this.endTimeTimestamp + ", isRestaurantClosed=" + this.isRestaurantClosed + ", isSelected=" + this.isSelected + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.startTimeText);
        dest.writeString(this.endTimeText);
        dest.writeSerializable(this.startTimeDate);
        dest.writeSerializable(this.endTimeDate);
        dest.writeString(this.analyticsStartTimestamp);
        dest.writeString(this.requestId);
        dest.writeString(this.offerId);
        dest.writeString(this.status);
        dest.writeString(this.startTimeTimestamp);
        dest.writeString(this.endTimeTimestamp);
        dest.writeInt(this.isRestaurantClosed ? 1 : 0);
        dest.writeInt(this.isSelected ? 1 : 0);
    }

    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str) {
        this(str, null, null, null, null, null, null, null, null, null, false, false, 4094, null);
    }

    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2) {
        this(str, str2, null, null, null, null, null, null, null, null, false, false, 4092, null);
    }

    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date) {
        this(str, str2, date, null, null, null, null, null, null, null, false, false, 4088, null);
    }

    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2) {
        this(str, str2, date, date2, null, null, null, null, null, null, false, false, 4080, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3) {
        this(str, str2, date, date2, str3, null, null, null, null, null, false, false, 4064, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4) {
        this(str, str2, date, date2, str3, str4, null, null, null, null, false, false, 4032, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        this(str, str2, date, date2, str3, str4, str5, null, null, null, false, false, 3968, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
        Intrinsics.checkNotNullParameter(str5, "offerId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6) {
        this(str, str2, date, date2, str3, str4, str5, str6, null, null, false, false, 3840, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
        Intrinsics.checkNotNullParameter(str5, "offerId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, date, date2, str3, str4, str5, str6, str7, null, false, false, 3584, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
        Intrinsics.checkNotNullParameter(str5, "offerId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, date, date2, str3, str4, str5, str6, str7, str8, false, false, 3072, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
        Intrinsics.checkNotNullParameter(str5, "offerId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z) {
        this(str, str2, date, date2, str3, str4, str5, str6, str7, str8, z, false, 2048, null);
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
        Intrinsics.checkNotNullParameter(str5, "offerId");
    }

    @JvmOverloads
    public MobileOrderArrivalWindowTimeBrickModel(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str3, "analyticsStartTimestamp");
        Intrinsics.checkNotNullParameter(str4, "requestId");
        Intrinsics.checkNotNullParameter(str5, "offerId");
        this.startTimeText = str;
        this.endTimeText = str2;
        this.startTimeDate = date;
        this.endTimeDate = date2;
        this.analyticsStartTimestamp = str3;
        this.requestId = str4;
        this.offerId = str5;
        this.status = str6;
        this.startTimeTimestamp = str7;
        this.endTimeTimestamp = str8;
        this.isRestaurantClosed = z;
        this.isSelected = z2;
    }

    public /* synthetic */ MobileOrderArrivalWindowTimeBrickModel(String str, String str2, Date date, Date date2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : date, (i & 8) != 0 ? null : date2, (i & 16) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, (i & 32) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str4, (i & 64) == 0 ? str5 : FetchHomeLocationsUseCaseImpl.EMPTY_STRING, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) == 0 ? str8 : null, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? false : z2);
    }
}
