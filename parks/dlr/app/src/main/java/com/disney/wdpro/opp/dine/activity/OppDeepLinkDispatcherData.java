package com.disney.wdpro.opp.dine.activity;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/activity/OppDeepLinkDispatcherData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "facilityId", "facilityName", "regionId", "shouldPrepareOrder", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getOrderId", "()Ljava/lang/String;", "getFacilityId", "getFacilityName", "getRegionId", "getShouldPrepareOrder", "()Z", "writeToParcel", "", "flags", "", "describeContents", "CREATOR", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppDeepLinkDispatcherData implements Parcelable {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String facilityId;

    @Nullable
    private final String facilityName;

    @NotNull
    private final String orderId;

    @NotNull
    private final String regionId;
    private final boolean shouldPrepareOrder;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.activity.OppDeepLinkDispatcherData$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/activity/OppDeepLinkDispatcherData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/opp/dine/activity/OppDeepLinkDispatcherData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/opp/dine/activity/OppDeepLinkDispatcherData;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<OppDeepLinkDispatcherData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public OppDeepLinkDispatcherData createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OppDeepLinkDispatcherData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public OppDeepLinkDispatcherData[] newArray(int size) {
            return new OppDeepLinkDispatcherData[size];
        }
    }

    public OppDeepLinkDispatcherData(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        Intrinsics.checkNotNullParameter(str4, "regionId");
        this.orderId = str;
        this.facilityId = str2;
        this.facilityName = str3;
        this.regionId = str4;
        this.shouldPrepareOrder = z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }

    public final boolean getShouldPrepareOrder() {
        return this.shouldPrepareOrder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.orderId);
        parcel.writeString(this.facilityId);
        parcel.writeString(this.facilityName);
        parcel.writeString(this.regionId);
        parcel.writeByte(this.shouldPrepareOrder ? (byte) 1 : (byte) 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OppDeepLinkDispatcherData(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this(str, str2, str3, string4 == null ? "" : string4, parcel.readByte() != 0);
    }
}
