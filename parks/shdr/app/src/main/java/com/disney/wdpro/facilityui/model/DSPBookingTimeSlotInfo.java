package com.disney.wdpro.facilityui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "<init>", "()V", "Available", "NotAvailable", "Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo$Available;", "Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo$NotAvailable;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class DSPBookingTimeSlotInfo implements Parcelable, Serializable {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo$Available;", "Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo;", "playTimeStr", "", "timeWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlayTimeStr", "()Ljava/lang/String;", "getTimeWindow", "component1", "component2", UIProperty.action_type_copy, "describeContents", "", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Available extends DSPBookingTimeSlotInfo {
        public static final Parcelable.Creator<Available> CREATOR = new Creator();
        private final String playTimeStr;
        private final String timeWindow;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Available> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Available createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Available(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Available[] newArray(int i) {
                return new Available[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(String playTimeStr, String timeWindow) {
            super(null);
            Intrinsics.checkNotNullParameter(playTimeStr, "playTimeStr");
            Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
            this.playTimeStr = playTimeStr;
            this.timeWindow = timeWindow;
        }

        public static /* synthetic */ Available copy$default(Available available, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = available.playTimeStr;
            }
            if ((i & 2) != 0) {
                str2 = available.timeWindow;
            }
            return available.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlayTimeStr() {
            return this.playTimeStr;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTimeWindow() {
            return this.timeWindow;
        }

        public final Available copy(String playTimeStr, String timeWindow) {
            Intrinsics.checkNotNullParameter(playTimeStr, "playTimeStr");
            Intrinsics.checkNotNullParameter(timeWindow, "timeWindow");
            return new Available(playTimeStr, timeWindow);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Available)) {
                return false;
            }
            Available available = (Available) other;
            return Intrinsics.areEqual(this.playTimeStr, available.playTimeStr) && Intrinsics.areEqual(this.timeWindow, available.timeWindow);
        }

        public final String getPlayTimeStr() {
            return this.playTimeStr;
        }

        public final String getTimeWindow() {
            return this.timeWindow;
        }

        public int hashCode() {
            return (this.playTimeStr.hashCode() * 31) + this.timeWindow.hashCode();
        }

        public String toString() {
            return "Available(playTimeStr=" + this.playTimeStr + ", timeWindow=" + this.timeWindow + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.playTimeStr);
            dest.writeString(this.timeWindow);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo$NotAvailable;", "Lcom/disney/wdpro/facilityui/model/DSPBookingTimeSlotInfo;", "notAvailableStr", "", "<init>", "(Ljava/lang/String;)V", "getNotAvailableStr", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "describeContents", "", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NotAvailable extends DSPBookingTimeSlotInfo {
        public static final Parcelable.Creator<NotAvailable> CREATOR = new Creator();
        private final String notAvailableStr;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<NotAvailable> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotAvailable createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new NotAvailable(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NotAvailable[] newArray(int i) {
                return new NotAvailable[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotAvailable(String notAvailableStr) {
            super(null);
            Intrinsics.checkNotNullParameter(notAvailableStr, "notAvailableStr");
            this.notAvailableStr = notAvailableStr;
        }

        public static /* synthetic */ NotAvailable copy$default(NotAvailable notAvailable, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notAvailable.notAvailableStr;
            }
            return notAvailable.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNotAvailableStr() {
            return this.notAvailableStr;
        }

        public final NotAvailable copy(String notAvailableStr) {
            Intrinsics.checkNotNullParameter(notAvailableStr, "notAvailableStr");
            return new NotAvailable(notAvailableStr);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotAvailable) && Intrinsics.areEqual(this.notAvailableStr, ((NotAvailable) other).notAvailableStr);
        }

        public final String getNotAvailableStr() {
            return this.notAvailableStr;
        }

        public int hashCode() {
            return this.notAvailableStr.hashCode();
        }

        public String toString() {
            return "NotAvailable(notAvailableStr=" + this.notAvailableStr + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.notAvailableStr);
        }
    }

    private DSPBookingTimeSlotInfo() {
    }

    public /* synthetic */ DSPBookingTimeSlotInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
