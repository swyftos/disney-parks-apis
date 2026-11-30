package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0006\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\b\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013¨\u00064"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guestId", "", "guestName", "Lcom/disney/wdpro/recommender/services/model/GuestName;", "isManagedGuest", "", "isPrimaryGuest", "selected", "age", "avatarImageUrl", "mepSerialNumber", "type", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;", "parkPassParkId", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/GuestName;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getGuestName", "()Lcom/disney/wdpro/recommender/services/model/GuestName;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSelected", "()Z", "setSelected", "(Z)V", "getAge", "getAvatarImageUrl", "getMepSerialNumber", "getType", "()Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;", "getParkPassParkId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/GuestName;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ILinkedGuest$Type;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/LinkedGuest;", "equals", "other", "", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class LinkedGuest implements ILinkedGuest {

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
    private final String parkPassParkId;
    private boolean selected;

    @Nullable
    private final ILinkedGuest.Type type;

    public LinkedGuest(@NotNull String str, @Nullable GuestName guestName, @Nullable Boolean bool, @Nullable Boolean bool2, boolean z, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable ILinkedGuest.Type type, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        this.guestId = str;
        this.guestName = guestName;
        this.isManagedGuest = bool;
        this.isPrimaryGuest = bool2;
        this.selected = z;
        this.age = str2;
        this.avatarImageUrl = str3;
        this.mepSerialNumber = str4;
        this.type = type;
        this.parkPassParkId = str5;
    }

    public static /* synthetic */ LinkedGuest copy$default(LinkedGuest linkedGuest, String str, GuestName guestName, Boolean bool, Boolean bool2, boolean z, String str2, String str3, String str4, ILinkedGuest.Type type, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkedGuest.guestId;
        }
        if ((i & 2) != 0) {
            guestName = linkedGuest.guestName;
        }
        if ((i & 4) != 0) {
            bool = linkedGuest.isManagedGuest;
        }
        if ((i & 8) != 0) {
            bool2 = linkedGuest.isPrimaryGuest;
        }
        if ((i & 16) != 0) {
            z = linkedGuest.selected;
        }
        if ((i & 32) != 0) {
            str2 = linkedGuest.age;
        }
        if ((i & 64) != 0) {
            str3 = linkedGuest.avatarImageUrl;
        }
        if ((i & 128) != 0) {
            str4 = linkedGuest.mepSerialNumber;
        }
        if ((i & 256) != 0) {
            type = linkedGuest.type;
        }
        if ((i & 512) != 0) {
            str5 = linkedGuest.parkPassParkId;
        }
        ILinkedGuest.Type type2 = type;
        String str6 = str5;
        String str7 = str3;
        String str8 = str4;
        boolean z2 = z;
        String str9 = str2;
        return linkedGuest.copy(str, guestName, bool, bool2, z2, str9, str7, str8, type2, str6);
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
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GuestName getGuestName() {
        return this.guestName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsManagedGuest() {
        return this.isManagedGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAge() {
        return this.age;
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
    public final LinkedGuest copy(@NotNull String guestId, @Nullable GuestName guestName, @Nullable Boolean isManagedGuest, @Nullable Boolean isPrimaryGuest, boolean selected, @Nullable String age, @Nullable String avatarImageUrl, @Nullable String mepSerialNumber, @Nullable ILinkedGuest.Type type, @Nullable String parkPassParkId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        return new LinkedGuest(guestId, guestName, isManagedGuest, isPrimaryGuest, selected, age, avatarImageUrl, mepSerialNumber, type, parkPassParkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkedGuest)) {
            return false;
        }
        LinkedGuest linkedGuest = (LinkedGuest) other;
        return Intrinsics.areEqual(this.guestId, linkedGuest.guestId) && Intrinsics.areEqual(this.guestName, linkedGuest.guestName) && Intrinsics.areEqual(this.isManagedGuest, linkedGuest.isManagedGuest) && Intrinsics.areEqual(this.isPrimaryGuest, linkedGuest.isPrimaryGuest) && this.selected == linkedGuest.selected && Intrinsics.areEqual(this.age, linkedGuest.age) && Intrinsics.areEqual(this.avatarImageUrl, linkedGuest.avatarImageUrl) && Intrinsics.areEqual(this.mepSerialNumber, linkedGuest.mepSerialNumber) && this.type == linkedGuest.type && Intrinsics.areEqual(this.parkPassParkId, linkedGuest.parkPassParkId);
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

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public String getParkPassParkId() {
        return this.parkPassParkId;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    public boolean getSelected() {
        return this.selected;
    }

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    @Nullable
    public ILinkedGuest.Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.guestId.hashCode() * 31;
        GuestName guestName = this.guestName;
        int iHashCode2 = (iHashCode + (guestName == null ? 0 : guestName.hashCode())) * 31;
        Boolean bool = this.isManagedGuest;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryGuest;
        int iHashCode4 = (((iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        String str = this.age;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatarImageUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mepSerialNumber;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ILinkedGuest.Type type = this.type;
        int iHashCode8 = (iHashCode7 + (type == null ? 0 : type.hashCode())) * 31;
        String str4 = this.parkPassParkId;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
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

    @Override // com.disney.wdpro.recommender.services.model.ILinkedGuest
    public void setSelected(boolean z) {
        this.selected = z;
    }

    @NotNull
    public String toString() {
        return "LinkedGuest(guestId=" + this.guestId + ", guestName=" + this.guestName + ", isManagedGuest=" + this.isManagedGuest + ", isPrimaryGuest=" + this.isPrimaryGuest + ", selected=" + this.selected + ", age=" + this.age + ", avatarImageUrl=" + this.avatarImageUrl + ", mepSerialNumber=" + this.mepSerialNumber + ", type=" + this.type + ", parkPassParkId=" + this.parkPassParkId + ")";
    }

    public /* synthetic */ LinkedGuest(String str, GuestName guestName, Boolean bool, Boolean bool2, boolean z, String str2, String str3, String str4, ILinkedGuest.Type type, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, guestName, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : type, (i & 512) != 0 ? null : str5);
    }
}
