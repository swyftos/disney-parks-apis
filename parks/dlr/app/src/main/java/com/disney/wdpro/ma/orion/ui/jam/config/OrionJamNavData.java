package com.disney.wdpro.ma.orion.ui.jam.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003Ja\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0006\u0010(\u001a\u00020)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020)HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\u0016\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamNavData;", "Landroid/os/Parcelable;", "pageDetailName", "", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "productId", "originalPartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "parkName", "bookingWindow", "hasSeenGenieIntro", "", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)V", "getPageDetailName", "()Ljava/lang/String;", "getOrionFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getProductId", "getOriginalPartyMembers", "()Ljava/util/Set;", "getParkName", "getBookingWindow", "getHasSeenGenieIntro", "()Z", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionJamNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionJamNavData> CREATOR = new Creator();

    @NotNull
    private final String bookingWindow;
    private final boolean hasSeenGenieIntro;

    @NotNull
    private final Set<OrionGuestModel> originalPartyMembers;

    @NotNull
    private final OrionFacilityInfo orionFacilityInfo;

    @NotNull
    private final String pageDetailName;

    @Nullable
    private final String parkName;

    @NotNull
    private final String productId;

    @NotNull
    private final OrionProductType productType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionJamNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionJamNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            String string2 = parcel.readString();
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new OrionJamNavData(string, orionFacilityInfoCreateFromParcel, string2, linkedHashSet, parcel.readString(), parcel.readString(), parcel.readInt() != 0, OrionProductType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionJamNavData[] newArray(int i) {
            return new OrionJamNavData[i];
        }
    }

    public OrionJamNavData(@NotNull String str, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str2, @NotNull Set<OrionGuestModel> set, @Nullable String str3, @NotNull String str4, boolean z, @NotNull OrionProductType orionProductType) {
        Intrinsics.checkNotNullParameter(str, "pageDetailName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(set, "originalPartyMembers");
        Intrinsics.checkNotNullParameter(str4, "bookingWindow");
        Intrinsics.checkNotNullParameter(orionProductType, ServicesConstants.PRODUCT_TYPE);
        this.pageDetailName = str;
        this.orionFacilityInfo = orionFacilityInfo;
        this.productId = str2;
        this.originalPartyMembers = set;
        this.parkName = str3;
        this.bookingWindow = str4;
        this.hasSeenGenieIntro = z;
        this.productType = orionProductType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionJamNavData copy$default(OrionJamNavData orionJamNavData, String str, OrionFacilityInfo orionFacilityInfo, String str2, Set set, String str3, String str4, boolean z, OrionProductType orionProductType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionJamNavData.pageDetailName;
        }
        if ((i & 2) != 0) {
            orionFacilityInfo = orionJamNavData.orionFacilityInfo;
        }
        if ((i & 4) != 0) {
            str2 = orionJamNavData.productId;
        }
        if ((i & 8) != 0) {
            set = orionJamNavData.originalPartyMembers;
        }
        if ((i & 16) != 0) {
            str3 = orionJamNavData.parkName;
        }
        if ((i & 32) != 0) {
            str4 = orionJamNavData.bookingWindow;
        }
        if ((i & 64) != 0) {
            z = orionJamNavData.hasSeenGenieIntro;
        }
        if ((i & 128) != 0) {
            orionProductType = orionJamNavData.productType;
        }
        boolean z2 = z;
        OrionProductType orionProductType2 = orionProductType;
        String str5 = str3;
        String str6 = str4;
        return orionJamNavData.copy(str, orionFacilityInfo, str2, set, str5, str6, z2, orionProductType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final Set<OrionGuestModel> component4() {
        return this.originalPartyMembers;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasSeenGenieIntro() {
        return this.hasSeenGenieIntro;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionProductType getProductType() {
        return this.productType;
    }

    @NotNull
    public final OrionJamNavData copy(@NotNull String pageDetailName, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String productId, @NotNull Set<OrionGuestModel> originalPartyMembers, @Nullable String parkName, @NotNull String bookingWindow, boolean hasSeenGenieIntro, @NotNull OrionProductType productType) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(originalPartyMembers, "originalPartyMembers");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        return new OrionJamNavData(pageDetailName, orionFacilityInfo, productId, originalPartyMembers, parkName, bookingWindow, hasSeenGenieIntro, productType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJamNavData)) {
            return false;
        }
        OrionJamNavData orionJamNavData = (OrionJamNavData) other;
        return Intrinsics.areEqual(this.pageDetailName, orionJamNavData.pageDetailName) && Intrinsics.areEqual(this.orionFacilityInfo, orionJamNavData.orionFacilityInfo) && Intrinsics.areEqual(this.productId, orionJamNavData.productId) && Intrinsics.areEqual(this.originalPartyMembers, orionJamNavData.originalPartyMembers) && Intrinsics.areEqual(this.parkName, orionJamNavData.parkName) && Intrinsics.areEqual(this.bookingWindow, orionJamNavData.bookingWindow) && this.hasSeenGenieIntro == orionJamNavData.hasSeenGenieIntro && this.productType == orionJamNavData.productType;
    }

    @NotNull
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    public final boolean getHasSeenGenieIntro() {
        return this.hasSeenGenieIntro;
    }

    @NotNull
    public final Set<OrionGuestModel> getOriginalPartyMembers() {
        return this.originalPartyMembers;
    }

    @NotNull
    public final OrionFacilityInfo getOrionFacilityInfo() {
        return this.orionFacilityInfo;
    }

    @NotNull
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final OrionProductType getProductType() {
        return this.productType;
    }

    public int hashCode() {
        int iHashCode = ((((((this.pageDetailName.hashCode() * 31) + this.orionFacilityInfo.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.originalPartyMembers.hashCode()) * 31;
        String str = this.parkName;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bookingWindow.hashCode()) * 31) + Boolean.hashCode(this.hasSeenGenieIntro)) * 31) + this.productType.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJamNavData(pageDetailName=" + this.pageDetailName + ", orionFacilityInfo=" + this.orionFacilityInfo + ", productId=" + this.productId + ", originalPartyMembers=" + this.originalPartyMembers + ", parkName=" + this.parkName + ", bookingWindow=" + this.bookingWindow + ", hasSeenGenieIntro=" + this.hasSeenGenieIntro + ", productType=" + this.productType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.pageDetailName);
        this.orionFacilityInfo.writeToParcel(dest, flags);
        dest.writeString(this.productId);
        Set<OrionGuestModel> set = this.originalPartyMembers;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it = set.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.parkName);
        dest.writeString(this.bookingWindow);
        dest.writeInt(this.hasSeenGenieIntro ? 1 : 0);
        dest.writeString(this.productType.name());
    }

    public /* synthetic */ OrionJamNavData(String str, OrionFacilityInfo orionFacilityInfo, String str2, Set set, String str3, String str4, boolean z, OrionProductType orionProductType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, orionFacilityInfo, str2, set, str3, str4, (i & 64) != 0 ? false : z, orionProductType);
    }
}
