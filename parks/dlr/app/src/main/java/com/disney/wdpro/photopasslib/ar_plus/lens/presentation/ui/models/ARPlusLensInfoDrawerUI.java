package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.photopass.services.dto.CBAffiliation;
import com.disney.wdpro.photopass.services.dto.CBAffiliationTag;
import com.disney.wdpro.photopass.services.dto.CBCta;
import com.disney.wdpro.photopass.services.dto.CBGate;
import com.disney.wdpro.photopass.services.dto.CBGatings;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\n\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\f¢\u0006\u0004\b\u001f\u0010 J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\nHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010H\u001a\u00020\nHÆ\u0003J\t\u0010I\u001a\u00020\nHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bHÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001e0\fHÆ\u0003Jå\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\fHÆ\u0001J\u0006\u0010O\u001a\u00020PJ\u0013\u0010Q\u001a\u00020\n2\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020PHÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001J\u0016\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020PR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010(R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0011\u0010\u0016\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u0011\u0010\u0017\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\f¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*¨\u0006["}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "Landroid/os/Parcelable;", ARPlusLensActivity.LENS_ID, "", "image", "imageAccessibility", "titleCBText", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "descriptionCBText", "isGeolocated", "", AnalyticsConstants.AFFILIATIONS, "", "Lcom/disney/wdpro/photopass/services/dto/CBAffiliation;", "affiliationTag", "Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "locationDescription", "locationCta", "hasTip", "tipsCTA", "Lcom/disney/wdpro/photopass/services/dto/CBCta;", "shareCTA", "useBiometricData", "shouldShowShare", "gatingLens", "Lcom/disney/wdpro/photopass/services/dto/CBGatings;", "regionsLens", "", "iconUri", "gates", "Lcom/disney/wdpro/photopass/services/dto/CBGate;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBText;ZLjava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/photopass/services/dto/CBCta;Lcom/disney/wdpro/photopass/services/dto/CBCta;ZZLcom/disney/wdpro/photopass/services/dto/CBGatings;Ljava/util/Set;Ljava/lang/String;Ljava/util/List;)V", "getLensId", "()Ljava/lang/String;", "getImage", "getImageAccessibility", "getTitleCBText", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getDescriptionCBText", "()Z", "getAffiliations", "()Ljava/util/List;", "getAffiliationTag", "()Lcom/disney/wdpro/photopass/services/dto/CBAffiliationTag;", "getLocationDescription", "getLocationCta", "getHasTip", "getTipsCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBCta;", "getShareCTA", "getUseBiometricData", "getShouldShowShare", "getGatingLens", "()Lcom/disney/wdpro/photopass/services/dto/CBGatings;", "getRegionsLens", "()Ljava/util/Set;", "getIconUri", "getGates", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ARPlusLensInfoDrawerUI implements Parcelable {

    @Nullable
    private final CBAffiliationTag affiliationTag;

    @NotNull
    private final List<CBAffiliation> affiliations;

    @Nullable
    private final CBText descriptionCBText;

    @NotNull
    private final List<CBGate> gates;

    @Nullable
    private final CBGatings gatingLens;
    private final boolean hasTip;

    @NotNull
    private final String iconUri;

    @NotNull
    private final String image;

    @NotNull
    private final String imageAccessibility;
    private final boolean isGeolocated;

    @NotNull
    private final String lensId;

    @NotNull
    private final String locationCta;

    @NotNull
    private final String locationDescription;

    @NotNull
    private final Set<String> regionsLens;

    @Nullable
    private final CBCta shareCTA;
    private final boolean shouldShowShare;

    @Nullable
    private final CBCta tipsCTA;

    @Nullable
    private final CBText titleCBText;
    private final boolean useBiometricData;

    @NotNull
    public static final Parcelable.Creator<ARPlusLensInfoDrawerUI> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ARPlusLensInfoDrawerUI> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [int] */
        /* JADX WARN: Type inference failed for: r11v5 */
        @Override // android.os.Parcelable.Creator
        public final ARPlusLensInfoDrawerUI createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            CBText serializable = parcel.readSerializable();
            CBText serializable2 = parcel.readSerializable();
            boolean z3 = false;
            if (parcel.readInt() != 0) {
                z3 = true;
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (?? r11 = z3; r11 != i; r11++) {
                arrayList.add(parcel.readSerializable());
            }
            CBAffiliationTag serializable3 = parcel.readSerializable();
            String string4 = parcel.readString();
            boolean z4 = true;
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                z4 = z3;
            }
            CBCta serializable4 = parcel.readSerializable();
            CBCta serializable5 = parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z = true;
                z2 = true;
            } else {
                z = z4;
                z2 = z3;
            }
            if (parcel.readInt() == 0) {
                z = false;
            }
            CBGatings serializable6 = parcel.readSerializable();
            int i2 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i2);
            int i3 = 0;
            while (i3 != i2) {
                linkedHashSet.add(parcel.readString());
                i3++;
                i2 = i2;
            }
            String string6 = parcel.readString();
            int i4 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i4);
            int i5 = 0;
            while (i5 != i4) {
                arrayList2.add(parcel.readSerializable());
                i5++;
                i4 = i4;
            }
            return new ARPlusLensInfoDrawerUI(string, string2, string3, serializable, serializable2, z3, arrayList, serializable3, string4, string5, z4, serializable4, serializable5, z2, z, serializable6, linkedHashSet, string6, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ARPlusLensInfoDrawerUI[] newArray(int i) {
            return new ARPlusLensInfoDrawerUI[i];
        }
    }

    public ARPlusLensInfoDrawerUI(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable CBText cBText, @Nullable CBText cBText2, boolean z, @NotNull List<CBAffiliation> list, @Nullable CBAffiliationTag cBAffiliationTag, @NotNull String str4, @NotNull String str5, boolean z2, @Nullable CBCta cBCta, @Nullable CBCta cBCta2, boolean z3, boolean z4, @Nullable CBGatings cBGatings, @NotNull Set<String> set, @NotNull String str6, @NotNull List<CBGate> list2) {
        Intrinsics.checkNotNullParameter(str, ARPlusLensActivity.LENS_ID);
        Intrinsics.checkNotNullParameter(str2, "image");
        Intrinsics.checkNotNullParameter(str3, "imageAccessibility");
        Intrinsics.checkNotNullParameter(list, AnalyticsConstants.AFFILIATIONS);
        Intrinsics.checkNotNullParameter(str4, "locationDescription");
        Intrinsics.checkNotNullParameter(str5, "locationCta");
        Intrinsics.checkNotNullParameter(set, "regionsLens");
        Intrinsics.checkNotNullParameter(str6, "iconUri");
        Intrinsics.checkNotNullParameter(list2, "gates");
        this.lensId = str;
        this.image = str2;
        this.imageAccessibility = str3;
        this.titleCBText = cBText;
        this.descriptionCBText = cBText2;
        this.isGeolocated = z;
        this.affiliations = list;
        this.affiliationTag = cBAffiliationTag;
        this.locationDescription = str4;
        this.locationCta = str5;
        this.hasTip = z2;
        this.tipsCTA = cBCta;
        this.shareCTA = cBCta2;
        this.useBiometricData = z3;
        this.shouldShowShare = z4;
        this.gatingLens = cBGatings;
        this.regionsLens = set;
        this.iconUri = str6;
        this.gates = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ARPlusLensInfoDrawerUI copy$default(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, String str, String str2, String str3, CBText cBText, CBText cBText2, boolean z, List list, CBAffiliationTag cBAffiliationTag, String str4, String str5, boolean z2, CBCta cBCta, CBCta cBCta2, boolean z3, boolean z4, CBGatings cBGatings, Set set, String str6, List list2, int i, Object obj) {
        List list3;
        String str7;
        String str8 = (i & 1) != 0 ? aRPlusLensInfoDrawerUI.lensId : str;
        String str9 = (i & 2) != 0 ? aRPlusLensInfoDrawerUI.image : str2;
        String str10 = (i & 4) != 0 ? aRPlusLensInfoDrawerUI.imageAccessibility : str3;
        CBText cBText3 = (i & 8) != 0 ? aRPlusLensInfoDrawerUI.titleCBText : cBText;
        CBText cBText4 = (i & 16) != 0 ? aRPlusLensInfoDrawerUI.descriptionCBText : cBText2;
        boolean z5 = (i & 32) != 0 ? aRPlusLensInfoDrawerUI.isGeolocated : z;
        List list4 = (i & 64) != 0 ? aRPlusLensInfoDrawerUI.affiliations : list;
        CBAffiliationTag cBAffiliationTag2 = (i & 128) != 0 ? aRPlusLensInfoDrawerUI.affiliationTag : cBAffiliationTag;
        String str11 = (i & 256) != 0 ? aRPlusLensInfoDrawerUI.locationDescription : str4;
        String str12 = (i & 512) != 0 ? aRPlusLensInfoDrawerUI.locationCta : str5;
        boolean z6 = (i & 1024) != 0 ? aRPlusLensInfoDrawerUI.hasTip : z2;
        CBCta cBCta3 = (i & 2048) != 0 ? aRPlusLensInfoDrawerUI.tipsCTA : cBCta;
        CBCta cBCta4 = (i & 4096) != 0 ? aRPlusLensInfoDrawerUI.shareCTA : cBCta2;
        boolean z7 = (i & 8192) != 0 ? aRPlusLensInfoDrawerUI.useBiometricData : z3;
        String str13 = str8;
        boolean z8 = (i & 16384) != 0 ? aRPlusLensInfoDrawerUI.shouldShowShare : z4;
        CBGatings cBGatings2 = (i & 32768) != 0 ? aRPlusLensInfoDrawerUI.gatingLens : cBGatings;
        Set set2 = (i & 65536) != 0 ? aRPlusLensInfoDrawerUI.regionsLens : set;
        String str14 = (i & 131072) != 0 ? aRPlusLensInfoDrawerUI.iconUri : str6;
        if ((i & 262144) != 0) {
            str7 = str14;
            list3 = aRPlusLensInfoDrawerUI.gates;
        } else {
            list3 = list2;
            str7 = str14;
        }
        return aRPlusLensInfoDrawerUI.copy(str13, str9, str10, cBText3, cBText4, z5, list4, cBAffiliationTag2, str11, str12, z6, cBCta3, cBCta4, z7, z8, cBGatings2, set2, str7, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLocationCta() {
        return this.locationCta;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasTip() {
        return this.hasTip;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CBCta getTipsCTA() {
        return this.tipsCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CBCta getShareCTA() {
        return this.shareCTA;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getUseBiometricData() {
        return this.useBiometricData;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShouldShowShare() {
        return this.shouldShowShare;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CBGatings getGatingLens() {
        return this.gatingLens;
    }

    @NotNull
    public final Set<String> component17() {
        return this.regionsLens;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getIconUri() {
        return this.iconUri;
    }

    @NotNull
    public final List<CBGate> component19() {
        return this.gates;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getTitleCBText() {
        return this.titleCBText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBText getDescriptionCBText() {
        return this.descriptionCBText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsGeolocated() {
        return this.isGeolocated;
    }

    @NotNull
    public final List<CBAffiliation> component7() {
        return this.affiliations;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBAffiliationTag getAffiliationTag() {
        return this.affiliationTag;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLocationDescription() {
        return this.locationDescription;
    }

    @NotNull
    public final ARPlusLensInfoDrawerUI copy(@NotNull String lensId, @NotNull String image, @NotNull String imageAccessibility, @Nullable CBText titleCBText, @Nullable CBText descriptionCBText, boolean isGeolocated, @NotNull List<CBAffiliation> affiliations, @Nullable CBAffiliationTag affiliationTag, @NotNull String locationDescription, @NotNull String locationCta, boolean hasTip, @Nullable CBCta tipsCTA, @Nullable CBCta shareCTA, boolean useBiometricData, boolean shouldShowShare, @Nullable CBGatings gatingLens, @NotNull Set<String> regionsLens, @NotNull String iconUri, @NotNull List<CBGate> gates) {
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(imageAccessibility, "imageAccessibility");
        Intrinsics.checkNotNullParameter(affiliations, AnalyticsConstants.AFFILIATIONS);
        Intrinsics.checkNotNullParameter(locationDescription, "locationDescription");
        Intrinsics.checkNotNullParameter(locationCta, "locationCta");
        Intrinsics.checkNotNullParameter(regionsLens, "regionsLens");
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        Intrinsics.checkNotNullParameter(gates, "gates");
        return new ARPlusLensInfoDrawerUI(lensId, image, imageAccessibility, titleCBText, descriptionCBText, isGeolocated, affiliations, affiliationTag, locationDescription, locationCta, hasTip, tipsCTA, shareCTA, useBiometricData, shouldShowShare, gatingLens, regionsLens, iconUri, gates);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ARPlusLensInfoDrawerUI)) {
            return false;
        }
        ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) other;
        return Intrinsics.areEqual(this.lensId, aRPlusLensInfoDrawerUI.lensId) && Intrinsics.areEqual(this.image, aRPlusLensInfoDrawerUI.image) && Intrinsics.areEqual(this.imageAccessibility, aRPlusLensInfoDrawerUI.imageAccessibility) && Intrinsics.areEqual(this.titleCBText, aRPlusLensInfoDrawerUI.titleCBText) && Intrinsics.areEqual(this.descriptionCBText, aRPlusLensInfoDrawerUI.descriptionCBText) && this.isGeolocated == aRPlusLensInfoDrawerUI.isGeolocated && Intrinsics.areEqual(this.affiliations, aRPlusLensInfoDrawerUI.affiliations) && Intrinsics.areEqual(this.affiliationTag, aRPlusLensInfoDrawerUI.affiliationTag) && Intrinsics.areEqual(this.locationDescription, aRPlusLensInfoDrawerUI.locationDescription) && Intrinsics.areEqual(this.locationCta, aRPlusLensInfoDrawerUI.locationCta) && this.hasTip == aRPlusLensInfoDrawerUI.hasTip && Intrinsics.areEqual(this.tipsCTA, aRPlusLensInfoDrawerUI.tipsCTA) && Intrinsics.areEqual(this.shareCTA, aRPlusLensInfoDrawerUI.shareCTA) && this.useBiometricData == aRPlusLensInfoDrawerUI.useBiometricData && this.shouldShowShare == aRPlusLensInfoDrawerUI.shouldShowShare && Intrinsics.areEqual(this.gatingLens, aRPlusLensInfoDrawerUI.gatingLens) && Intrinsics.areEqual(this.regionsLens, aRPlusLensInfoDrawerUI.regionsLens) && Intrinsics.areEqual(this.iconUri, aRPlusLensInfoDrawerUI.iconUri) && Intrinsics.areEqual(this.gates, aRPlusLensInfoDrawerUI.gates);
    }

    @Nullable
    public final CBAffiliationTag getAffiliationTag() {
        return this.affiliationTag;
    }

    @NotNull
    public final List<CBAffiliation> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final CBText getDescriptionCBText() {
        return this.descriptionCBText;
    }

    @NotNull
    public final List<CBGate> getGates() {
        return this.gates;
    }

    @Nullable
    public final CBGatings getGatingLens() {
        return this.gatingLens;
    }

    public final boolean getHasTip() {
        return this.hasTip;
    }

    @NotNull
    public final String getIconUri() {
        return this.iconUri;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @NotNull
    public final String getLensId() {
        return this.lensId;
    }

    @NotNull
    public final String getLocationCta() {
        return this.locationCta;
    }

    @NotNull
    public final String getLocationDescription() {
        return this.locationDescription;
    }

    @NotNull
    public final Set<String> getRegionsLens() {
        return this.regionsLens;
    }

    @Nullable
    public final CBCta getShareCTA() {
        return this.shareCTA;
    }

    public final boolean getShouldShowShare() {
        return this.shouldShowShare;
    }

    @Nullable
    public final CBCta getTipsCTA() {
        return this.tipsCTA;
    }

    @Nullable
    public final CBText getTitleCBText() {
        return this.titleCBText;
    }

    public final boolean getUseBiometricData() {
        return this.useBiometricData;
    }

    public int hashCode() {
        int iHashCode = ((((this.lensId.hashCode() * 31) + this.image.hashCode()) * 31) + this.imageAccessibility.hashCode()) * 31;
        CBText cBText = this.titleCBText;
        int iHashCode2 = (iHashCode + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBText cBText2 = this.descriptionCBText;
        int iHashCode3 = (((((iHashCode2 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31) + Boolean.hashCode(this.isGeolocated)) * 31) + this.affiliations.hashCode()) * 31;
        CBAffiliationTag cBAffiliationTag = this.affiliationTag;
        int iHashCode4 = (((((((iHashCode3 + (cBAffiliationTag == null ? 0 : cBAffiliationTag.hashCode())) * 31) + this.locationDescription.hashCode()) * 31) + this.locationCta.hashCode()) * 31) + Boolean.hashCode(this.hasTip)) * 31;
        CBCta cBCta = this.tipsCTA;
        int iHashCode5 = (iHashCode4 + (cBCta == null ? 0 : cBCta.hashCode())) * 31;
        CBCta cBCta2 = this.shareCTA;
        int iHashCode6 = (((((iHashCode5 + (cBCta2 == null ? 0 : cBCta2.hashCode())) * 31) + Boolean.hashCode(this.useBiometricData)) * 31) + Boolean.hashCode(this.shouldShowShare)) * 31;
        CBGatings cBGatings = this.gatingLens;
        return ((((((iHashCode6 + (cBGatings != null ? cBGatings.hashCode() : 0)) * 31) + this.regionsLens.hashCode()) * 31) + this.iconUri.hashCode()) * 31) + this.gates.hashCode();
    }

    public final boolean isGeolocated() {
        return this.isGeolocated;
    }

    @NotNull
    public String toString() {
        return "ARPlusLensInfoDrawerUI(lensId=" + this.lensId + ", image=" + this.image + ", imageAccessibility=" + this.imageAccessibility + ", titleCBText=" + this.titleCBText + ", descriptionCBText=" + this.descriptionCBText + ", isGeolocated=" + this.isGeolocated + ", affiliations=" + this.affiliations + ", affiliationTag=" + this.affiliationTag + ", locationDescription=" + this.locationDescription + ", locationCta=" + this.locationCta + ", hasTip=" + this.hasTip + ", tipsCTA=" + this.tipsCTA + ", shareCTA=" + this.shareCTA + ", useBiometricData=" + this.useBiometricData + ", shouldShowShare=" + this.shouldShowShare + ", gatingLens=" + this.gatingLens + ", regionsLens=" + this.regionsLens + ", iconUri=" + this.iconUri + ", gates=" + this.gates + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.lensId);
        dest.writeString(this.image);
        dest.writeString(this.imageAccessibility);
        dest.writeSerializable(this.titleCBText);
        dest.writeSerializable(this.descriptionCBText);
        dest.writeInt(this.isGeolocated ? 1 : 0);
        List<CBAffiliation> list = this.affiliations;
        dest.writeInt(list.size());
        Iterator<CBAffiliation> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable((Serializable) it.next());
        }
        dest.writeSerializable(this.affiliationTag);
        dest.writeString(this.locationDescription);
        dest.writeString(this.locationCta);
        dest.writeInt(this.hasTip ? 1 : 0);
        dest.writeSerializable(this.tipsCTA);
        dest.writeSerializable(this.shareCTA);
        dest.writeInt(this.useBiometricData ? 1 : 0);
        dest.writeInt(this.shouldShowShare ? 1 : 0);
        dest.writeSerializable(this.gatingLens);
        Set<String> set = this.regionsLens;
        dest.writeInt(set.size());
        Iterator<String> it2 = set.iterator();
        while (it2.hasNext()) {
            dest.writeString(it2.next());
        }
        dest.writeString(this.iconUri);
        List<CBGate> list2 = this.gates;
        dest.writeInt(list2.size());
        Iterator<CBGate> it3 = list2.iterator();
        while (it3.hasNext()) {
            dest.writeSerializable((Serializable) it3.next());
        }
    }
}
