package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00106J\u0010\u0010K\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00106JÊ\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\u00072\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020\u0017HÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\b\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\n\u0010#R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u00104R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u00109\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u00109\u001a\u0004\b:\u00106\"\u0004\b;\u00108¨\u0006S"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guestId", "", "guestName", "Lcom/disney/wdpro/recommender/services/model/GuestName;", "selected", "", "isManagedGuest", "age", "isPrimaryGuest", "avatarImageUrl", "mepSerialNumber", "type", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;", "parkPassParkId", "profileType", "Lcom/disney/wdpro/recommender/services/model/ProfileType;", "packageReservationNumber", "missingEntitlement", "Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;", "packageGuestName", "packageIndexCount", "", "totalPackageCount", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/GuestName;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ProfileType;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getGuestId", "()Ljava/lang/String;", "getGuestName", "()Lcom/disney/wdpro/recommender/services/model/GuestName;", "getSelected", "()Z", "setSelected", "(Z)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAge", "getAvatarImageUrl", "getMepSerialNumber", "getType", "()Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;", "getParkPassParkId", "getProfileType", "()Lcom/disney/wdpro/recommender/services/model/ProfileType;", "getPackageReservationNumber", "getMissingEntitlement", "()Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;", "setMissingEntitlement", "(Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;)V", "getPackageGuestName", "setPackageGuestName", "(Ljava/lang/String;)V", "getPackageIndexCount", "()Ljava/lang/Integer;", "setPackageIndexCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTotalPackageCount", "setTotalPackageCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/GuestName;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ProfileType;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/IneligibleGuest$MissingEntitlement;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "equals", "other", "", "hashCode", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3LinkedGuest implements ILinkedGuest {

    @Nullable
    private final String age;

    @Nullable
    private final String avatarImageUrl;

    @NotNull
    private final String guestId;

    @Nullable
    private final GuestName guestName;

    @Nullable
    private final Boolean isManagedGuest;

    @Nullable
    private final Boolean isPrimaryGuest;

    @Nullable
    private final String mepSerialNumber;

    @Nullable
    private IneligibleGuest.MissingEntitlement missingEntitlement;

    @Nullable
    private String packageGuestName;

    @Nullable
    private Integer packageIndexCount;

    @Nullable
    private final String packageReservationNumber;

    @Nullable
    private final String parkPassParkId;

    @Nullable
    private final ProfileType profileType;
    private boolean selected;

    @Nullable
    private Integer totalPackageCount;

    @Nullable
    private final ILinkedGuest.Type type;

    public V3LinkedGuest(@NotNull String str, @Nullable GuestName guestName, boolean z, @Nullable Boolean bool, @Nullable String str2, @Nullable Boolean bool2, @Nullable String str3, @Nullable String str4, @Nullable ILinkedGuest.Type type, @Nullable String str5, @Nullable ProfileType profileType, @Nullable String str6, @Nullable IneligibleGuest.MissingEntitlement missingEntitlement, @Nullable String str7, @Nullable Integer num, @Nullable Integer num2) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        this.guestId = str;
        this.guestName = guestName;
        this.selected = z;
        this.isManagedGuest = bool;
        this.age = str2;
        this.isPrimaryGuest = bool2;
        this.avatarImageUrl = str3;
        this.mepSerialNumber = str4;
        this.type = type;
        this.parkPassParkId = str5;
        this.profileType = profileType;
        this.packageReservationNumber = str6;
        this.missingEntitlement = missingEntitlement;
        this.packageGuestName = str7;
        this.packageIndexCount = num;
        this.totalPackageCount = num2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getParkPassParkId() {
        return this.parkPassParkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ProfileType getProfileType() {
        return this.profileType;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPackageReservationNumber() {
        return this.packageReservationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final IneligibleGuest.MissingEntitlement getMissingEntitlement() {
        return this.missingEntitlement;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPackageGuestName() {
        return this.packageGuestName;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getPackageIndexCount() {
        return this.packageIndexCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getTotalPackageCount() {
        return this.totalPackageCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestName getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsManagedGuest() {
        return this.isManagedGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAge() {
        return this.age;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ILinkedGuest.Type getType() {
        return this.type;
    }

    @NotNull
    public final V3LinkedGuest copy(@NotNull String guestId, @Nullable GuestName guestName, boolean selected, @Nullable Boolean isManagedGuest, @Nullable String age, @Nullable Boolean isPrimaryGuest, @Nullable String avatarImageUrl, @Nullable String mepSerialNumber, @Nullable ILinkedGuest.Type type, @Nullable String parkPassParkId, @Nullable ProfileType profileType, @Nullable String packageReservationNumber, @Nullable IneligibleGuest.MissingEntitlement missingEntitlement, @Nullable String packageGuestName, @Nullable Integer packageIndexCount, @Nullable Integer totalPackageCount) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        return new V3LinkedGuest(guestId, guestName, selected, isManagedGuest, age, isPrimaryGuest, avatarImageUrl, mepSerialNumber, type, parkPassParkId, profileType, packageReservationNumber, missingEntitlement, packageGuestName, packageIndexCount, totalPackageCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3LinkedGuest)) {
            return false;
        }
        V3LinkedGuest v3LinkedGuest = (V3LinkedGuest) other;
        return Intrinsics.areEqual(this.guestId, v3LinkedGuest.guestId) && Intrinsics.areEqual(this.guestName, v3LinkedGuest.guestName) && this.selected == v3LinkedGuest.selected && Intrinsics.areEqual(this.isManagedGuest, v3LinkedGuest.isManagedGuest) && Intrinsics.areEqual(this.age, v3LinkedGuest.age) && Intrinsics.areEqual(this.isPrimaryGuest, v3LinkedGuest.isPrimaryGuest) && Intrinsics.areEqual(this.avatarImageUrl, v3LinkedGuest.avatarImageUrl) && Intrinsics.areEqual(this.mepSerialNumber, v3LinkedGuest.mepSerialNumber) && this.type == v3LinkedGuest.type && Intrinsics.areEqual(this.parkPassParkId, v3LinkedGuest.parkPassParkId) && this.profileType == v3LinkedGuest.profileType && Intrinsics.areEqual(this.packageReservationNumber, v3LinkedGuest.packageReservationNumber) && this.missingEntitlement == v3LinkedGuest.missingEntitlement && Intrinsics.areEqual(this.packageGuestName, v3LinkedGuest.packageGuestName) && Intrinsics.areEqual(this.packageIndexCount, v3LinkedGuest.packageIndexCount) && Intrinsics.areEqual(this.totalPackageCount, v3LinkedGuest.totalPackageCount);
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public String getAge() {
        return this.age;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @NotNull
    public String getGuestId() {
        return this.guestId;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public GuestName getGuestName() {
        return this.guestName;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public String getMepSerialNumber() {
        return this.mepSerialNumber;
    }

    @Nullable
    public final IneligibleGuest.MissingEntitlement getMissingEntitlement() {
        return this.missingEntitlement;
    }

    @Nullable
    public final String getPackageGuestName() {
        return this.packageGuestName;
    }

    @Nullable
    public final Integer getPackageIndexCount() {
        return this.packageIndexCount;
    }

    @Nullable
    public final String getPackageReservationNumber() {
        return this.packageReservationNumber;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public String getParkPassParkId() {
        return this.parkPassParkId;
    }

    @Nullable
    public final ProfileType getProfileType() {
        return this.profileType;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    public boolean getSelected() {
        return this.selected;
    }

    @Nullable
    public final Integer getTotalPackageCount() {
        return this.totalPackageCount;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public ILinkedGuest.Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.guestId.hashCode() * 31;
        GuestName guestName = this.guestName;
        int iHashCode2 = (((iHashCode + (guestName == null ? 0 : guestName.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        Boolean bool = this.isManagedGuest;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.age;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryGuest;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.avatarImageUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mepSerialNumber;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ILinkedGuest.Type type = this.type;
        int iHashCode8 = (iHashCode7 + (type == null ? 0 : type.hashCode())) * 31;
        String str4 = this.parkPassParkId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ProfileType profileType = this.profileType;
        int iHashCode10 = (iHashCode9 + (profileType == null ? 0 : profileType.hashCode())) * 31;
        String str5 = this.packageReservationNumber;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        IneligibleGuest.MissingEntitlement missingEntitlement = this.missingEntitlement;
        int iHashCode12 = (iHashCode11 + (missingEntitlement == null ? 0 : missingEntitlement.hashCode())) * 31;
        String str6 = this.packageGuestName;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.packageIndexCount;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalPackageCount;
        return iHashCode14 + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public Boolean isManagedGuest() {
        return this.isManagedGuest;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public Boolean isPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    public final void setMissingEntitlement(@Nullable IneligibleGuest.MissingEntitlement missingEntitlement) {
        this.missingEntitlement = missingEntitlement;
    }

    public final void setPackageGuestName(@Nullable String str) {
        this.packageGuestName = str;
    }

    public final void setPackageIndexCount(@Nullable Integer num) {
        this.packageIndexCount = num;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    public void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setTotalPackageCount(@Nullable Integer num) {
        this.totalPackageCount = num;
    }

    @NotNull
    public String toString() {
        return "V3LinkedGuest(guestId=" + this.guestId + ", guestName=" + this.guestName + ", selected=" + this.selected + ", isManagedGuest=" + this.isManagedGuest + ", age=" + this.age + ", isPrimaryGuest=" + this.isPrimaryGuest + ", avatarImageUrl=" + this.avatarImageUrl + ", mepSerialNumber=" + this.mepSerialNumber + ", type=" + this.type + ", parkPassParkId=" + this.parkPassParkId + ", profileType=" + this.profileType + ", packageReservationNumber=" + this.packageReservationNumber + ", missingEntitlement=" + this.missingEntitlement + ", packageGuestName=" + this.packageGuestName + ", packageIndexCount=" + this.packageIndexCount + ", totalPackageCount=" + this.totalPackageCount + ")";
    }

    public /* synthetic */ V3LinkedGuest(String str, GuestName guestName, boolean z, Boolean bool, String str2, Boolean bool2, String str3, String str4, ILinkedGuest.Type type, String str5, ProfileType profileType, String str6, IneligibleGuest.MissingEntitlement missingEntitlement, String str7, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, guestName, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : type, (i & 512) != 0 ? null : str5, (i & ItinerarySummaryParkAdapter.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : profileType, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : missingEntitlement, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : num, (i & 32768) != 0 ? null : num2);
    }
}
