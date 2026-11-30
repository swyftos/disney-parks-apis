package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "Ljava/io/Serializable;", "id", "", "imgUrl", "name", "ticketOrPassName", "isTicket", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getImgUrl", "getName", "getTicketOrPassName", "()Z", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRGuestInfo implements Serializable {
    private final String id;
    private final String imgUrl;
    private final boolean isTicket;
    private final String name;
    private final String ticketOrPassName;

    public SHDRGuestInfo(String id, String str, String name, String ticketOrPassName, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
        this.id = id;
        this.imgUrl = str;
        this.name = name;
        this.ticketOrPassName = ticketOrPassName;
        this.isTicket = z;
    }

    public static /* synthetic */ SHDRGuestInfo copy$default(SHDRGuestInfo sHDRGuestInfo, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sHDRGuestInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = sHDRGuestInfo.imgUrl;
        }
        if ((i & 4) != 0) {
            str3 = sHDRGuestInfo.name;
        }
        if ((i & 8) != 0) {
            str4 = sHDRGuestInfo.ticketOrPassName;
        }
        if ((i & 16) != 0) {
            z = sHDRGuestInfo.isTicket;
        }
        boolean z2 = z;
        String str5 = str3;
        return sHDRGuestInfo.copy(str, str2, str5, str4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTicketOrPassName() {
        return this.ticketOrPassName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsTicket() {
        return this.isTicket;
    }

    public final SHDRGuestInfo copy(String id, String imgUrl, String name, String ticketOrPassName, boolean isTicket) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ticketOrPassName, "ticketOrPassName");
        return new SHDRGuestInfo(id, imgUrl, name, ticketOrPassName, isTicket);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRGuestInfo)) {
            return false;
        }
        SHDRGuestInfo sHDRGuestInfo = (SHDRGuestInfo) other;
        return Intrinsics.areEqual(this.id, sHDRGuestInfo.id) && Intrinsics.areEqual(this.imgUrl, sHDRGuestInfo.imgUrl) && Intrinsics.areEqual(this.name, sHDRGuestInfo.name) && Intrinsics.areEqual(this.ticketOrPassName, sHDRGuestInfo.ticketOrPassName) && this.isTicket == sHDRGuestInfo.isTicket;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTicketOrPassName() {
        return this.ticketOrPassName;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.imgUrl;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31) + this.ticketOrPassName.hashCode()) * 31) + Boolean.hashCode(this.isTicket);
    }

    public final boolean isTicket() {
        return this.isTicket;
    }

    public String toString() {
        return "SHDRGuestInfo(id=" + this.id + ", imgUrl=" + this.imgUrl + ", name=" + this.name + ", ticketOrPassName=" + this.ticketOrPassName + ", isTicket=" + this.isTicket + ")";
    }
}
