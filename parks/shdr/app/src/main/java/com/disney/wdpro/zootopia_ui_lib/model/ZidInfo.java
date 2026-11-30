package com.disney.wdpro.zootopia_ui_lib.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0092\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\t\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006A"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/ZidInfo;", "Ljava/io/Serializable;", "zid", "", "portrait", "nickName", "registerTime", "habitat", "address", "isActivated", "", "speciesShortName", "species", "speciesId", "avatarImages", "Lcom/disney/wdpro/zootopia_ui_lib/model/AvatarImages;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/model/AvatarImages;)V", "getZid", "()Ljava/lang/String;", "setZid", "(Ljava/lang/String;)V", "getPortrait", "setPortrait", "getNickName", "setNickName", "getRegisterTime", "setRegisterTime", "getHabitat", "setHabitat", "getAddress", "setAddress", "()Ljava/lang/Boolean;", "setActivated", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getSpeciesShortName", "setSpeciesShortName", "getSpecies", "setSpecies", "getSpeciesId", "setSpeciesId", "getAvatarImages", "()Lcom/disney/wdpro/zootopia_ui_lib/model/AvatarImages;", "setAvatarImages", "(Lcom/disney/wdpro/zootopia_ui_lib/model/AvatarImages;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/zootopia_ui_lib/model/AvatarImages;)Lcom/disney/wdpro/zootopia_ui_lib/model/ZidInfo;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZidInfo implements Serializable {
    private String address;
    private AvatarImages avatarImages;
    private String habitat;
    private Boolean isActivated;
    private String nickName;
    private String portrait;
    private String registerTime;
    private String species;
    private String speciesId;
    private String speciesShortName;
    private String zid;

    public ZidInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public ZidInfo(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, String str9, AvatarImages avatarImages) {
        this.zid = str;
        this.portrait = str2;
        this.nickName = str3;
        this.registerTime = str4;
        this.habitat = str5;
        this.address = str6;
        this.isActivated = bool;
        this.speciesShortName = str7;
        this.species = str8;
        this.speciesId = str9;
        this.avatarImages = avatarImages;
    }

    public /* synthetic */ ZidInfo(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, String str9, AvatarImages avatarImages, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? Boolean.FALSE : bool, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? "" : str9, (i & 1024) != 0 ? null : avatarImages);
    }

    public static /* synthetic */ ZidInfo copy$default(ZidInfo zidInfo, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, String str9, AvatarImages avatarImages, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zidInfo.zid;
        }
        if ((i & 2) != 0) {
            str2 = zidInfo.portrait;
        }
        if ((i & 4) != 0) {
            str3 = zidInfo.nickName;
        }
        if ((i & 8) != 0) {
            str4 = zidInfo.registerTime;
        }
        if ((i & 16) != 0) {
            str5 = zidInfo.habitat;
        }
        if ((i & 32) != 0) {
            str6 = zidInfo.address;
        }
        if ((i & 64) != 0) {
            bool = zidInfo.isActivated;
        }
        if ((i & 128) != 0) {
            str7 = zidInfo.speciesShortName;
        }
        if ((i & 256) != 0) {
            str8 = zidInfo.species;
        }
        if ((i & 512) != 0) {
            str9 = zidInfo.speciesId;
        }
        if ((i & 1024) != 0) {
            avatarImages = zidInfo.avatarImages;
        }
        String str10 = str9;
        AvatarImages avatarImages2 = avatarImages;
        String str11 = str7;
        String str12 = str8;
        String str13 = str6;
        Boolean bool2 = bool;
        String str14 = str5;
        String str15 = str3;
        return zidInfo.copy(str, str2, str15, str4, str14, str13, bool2, str11, str12, str10, avatarImages2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getZid() {
        return this.zid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSpeciesId() {
        return this.speciesId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AvatarImages getAvatarImages() {
        return this.avatarImages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPortrait() {
        return this.portrait;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRegisterTime() {
        return this.registerTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHabitat() {
        return this.habitat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsActivated() {
        return this.isActivated;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSpeciesShortName() {
        return this.speciesShortName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSpecies() {
        return this.species;
    }

    public final ZidInfo copy(String zid, String portrait, String nickName, String registerTime, String habitat, String address, Boolean isActivated, String speciesShortName, String species, String speciesId, AvatarImages avatarImages) {
        return new ZidInfo(zid, portrait, nickName, registerTime, habitat, address, isActivated, speciesShortName, species, speciesId, avatarImages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZidInfo)) {
            return false;
        }
        ZidInfo zidInfo = (ZidInfo) other;
        return Intrinsics.areEqual(this.zid, zidInfo.zid) && Intrinsics.areEqual(this.portrait, zidInfo.portrait) && Intrinsics.areEqual(this.nickName, zidInfo.nickName) && Intrinsics.areEqual(this.registerTime, zidInfo.registerTime) && Intrinsics.areEqual(this.habitat, zidInfo.habitat) && Intrinsics.areEqual(this.address, zidInfo.address) && Intrinsics.areEqual(this.isActivated, zidInfo.isActivated) && Intrinsics.areEqual(this.speciesShortName, zidInfo.speciesShortName) && Intrinsics.areEqual(this.species, zidInfo.species) && Intrinsics.areEqual(this.speciesId, zidInfo.speciesId) && Intrinsics.areEqual(this.avatarImages, zidInfo.avatarImages);
    }

    public final String getAddress() {
        return this.address;
    }

    public final AvatarImages getAvatarImages() {
        return this.avatarImages;
    }

    public final String getHabitat() {
        return this.habitat;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getPortrait() {
        return this.portrait;
    }

    public final String getRegisterTime() {
        return this.registerTime;
    }

    public final String getSpecies() {
        return this.species;
    }

    public final String getSpeciesId() {
        return this.speciesId;
    }

    public final String getSpeciesShortName() {
        return this.speciesShortName;
    }

    public final String getZid() {
        return this.zid;
    }

    public int hashCode() {
        String str = this.zid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.portrait;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.registerTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.habitat;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.address;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isActivated;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.speciesShortName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.species;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.speciesId;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        AvatarImages avatarImages = this.avatarImages;
        return iHashCode10 + (avatarImages != null ? avatarImages.hashCode() : 0);
    }

    public final Boolean isActivated() {
        return this.isActivated;
    }

    public final void setActivated(Boolean bool) {
        this.isActivated = bool;
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setAvatarImages(AvatarImages avatarImages) {
        this.avatarImages = avatarImages;
    }

    public final void setHabitat(String str) {
        this.habitat = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setPortrait(String str) {
        this.portrait = str;
    }

    public final void setRegisterTime(String str) {
        this.registerTime = str;
    }

    public final void setSpecies(String str) {
        this.species = str;
    }

    public final void setSpeciesId(String str) {
        this.speciesId = str;
    }

    public final void setSpeciesShortName(String str) {
        this.speciesShortName = str;
    }

    public final void setZid(String str) {
        this.zid = str;
    }

    public String toString() {
        return "ZidInfo(zid=" + this.zid + ", portrait=" + this.portrait + ", nickName=" + this.nickName + ", registerTime=" + this.registerTime + ", habitat=" + this.habitat + ", address=" + this.address + ", isActivated=" + this.isActivated + ", speciesShortName=" + this.speciesShortName + ", species=" + this.species + ", speciesId=" + this.speciesId + ", avatarImages=" + this.avatarImages + ")";
    }
}
