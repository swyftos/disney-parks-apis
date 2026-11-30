package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/H5PartyMemberModel;", "Ljava/io/Serializable;", "originalVisualId", "", "name", "nameEn", "guestName", "isAP", "", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getOriginalVisualId", "()Ljava/lang/String;", "getName", "getNameEn", "getGuestName", "()Z", "getImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class H5PartyMemberModel implements Serializable {
    private final String guestName;
    private final String imageUrl;
    private final boolean isAP;
    private final String name;
    private final String nameEn;
    private final String originalVisualId;

    public H5PartyMemberModel() {
        this(null, null, null, null, false, null, 63, null);
    }

    public H5PartyMemberModel(String originalVisualId, String name, String nameEn, String guestName, boolean z, String imageUrl) {
        Intrinsics.checkNotNullParameter(originalVisualId, "originalVisualId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.originalVisualId = originalVisualId;
        this.name = name;
        this.nameEn = nameEn;
        this.guestName = guestName;
        this.isAP = z;
        this.imageUrl = imageUrl;
    }

    public /* synthetic */ H5PartyMemberModel(String str, String str2, String str3, String str4, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? "" : str5);
    }

    public static /* synthetic */ H5PartyMemberModel copy$default(H5PartyMemberModel h5PartyMemberModel, String str, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = h5PartyMemberModel.originalVisualId;
        }
        if ((i & 2) != 0) {
            str2 = h5PartyMemberModel.name;
        }
        if ((i & 4) != 0) {
            str3 = h5PartyMemberModel.nameEn;
        }
        if ((i & 8) != 0) {
            str4 = h5PartyMemberModel.guestName;
        }
        if ((i & 16) != 0) {
            z = h5PartyMemberModel.isAP;
        }
        if ((i & 32) != 0) {
            str5 = h5PartyMemberModel.imageUrl;
        }
        boolean z2 = z;
        String str6 = str5;
        return h5PartyMemberModel.copy(str, str2, str3, str4, z2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginalVisualId() {
        return this.originalVisualId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameEn() {
        return this.nameEn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAP() {
        return this.isAP;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final H5PartyMemberModel copy(String originalVisualId, String name, String nameEn, String guestName, boolean isAP, String imageUrl) {
        Intrinsics.checkNotNullParameter(originalVisualId, "originalVisualId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameEn, "nameEn");
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new H5PartyMemberModel(originalVisualId, name, nameEn, guestName, isAP, imageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5PartyMemberModel)) {
            return false;
        }
        H5PartyMemberModel h5PartyMemberModel = (H5PartyMemberModel) other;
        return Intrinsics.areEqual(this.originalVisualId, h5PartyMemberModel.originalVisualId) && Intrinsics.areEqual(this.name, h5PartyMemberModel.name) && Intrinsics.areEqual(this.nameEn, h5PartyMemberModel.nameEn) && Intrinsics.areEqual(this.guestName, h5PartyMemberModel.guestName) && this.isAP == h5PartyMemberModel.isAP && Intrinsics.areEqual(this.imageUrl, h5PartyMemberModel.imageUrl);
    }

    public final String getGuestName() {
        return this.guestName;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    public final String getOriginalVisualId() {
        return this.originalVisualId;
    }

    public int hashCode() {
        return (((((((((this.originalVisualId.hashCode() * 31) + this.name.hashCode()) * 31) + this.nameEn.hashCode()) * 31) + this.guestName.hashCode()) * 31) + Boolean.hashCode(this.isAP)) * 31) + this.imageUrl.hashCode();
    }

    public final boolean isAP() {
        return this.isAP;
    }

    public String toString() {
        return "H5PartyMemberModel(originalVisualId=" + this.originalVisualId + ", name=" + this.name + ", nameEn=" + this.nameEn + ", guestName=" + this.guestName + ", isAP=" + this.isAP + ", imageUrl=" + this.imageUrl + ")";
    }
}
