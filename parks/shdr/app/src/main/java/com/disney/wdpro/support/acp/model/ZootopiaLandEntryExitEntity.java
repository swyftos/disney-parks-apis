package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/acp/model/ZootopiaLandEntryExitEntity;", "Ljava/io/Serializable;", "entryWaittimeCheckValue", "", "landNameCopy", "entryCopy", "exitCopy", "landEntryFacilityID", "landExitFacilityID", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEntryWaittimeCheckValue", "()Ljava/lang/String;", "setEntryWaittimeCheckValue", "(Ljava/lang/String;)V", "getLandNameCopy", "setLandNameCopy", "getEntryCopy", "setEntryCopy", "getExitCopy", "setExitCopy", "getLandEntryFacilityID", "setLandEntryFacilityID", "getLandExitFacilityID", "setLandExitFacilityID", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ZootopiaLandEntryExitEntity implements Serializable {
    private String entryCopy;
    private String entryWaittimeCheckValue;
    private String exitCopy;
    private String landEntryFacilityID;
    private String landExitFacilityID;
    private String landNameCopy;

    public ZootopiaLandEntryExitEntity(String entryWaittimeCheckValue, String landNameCopy, String entryCopy, String exitCopy, String landEntryFacilityID, String landExitFacilityID) {
        Intrinsics.checkNotNullParameter(entryWaittimeCheckValue, "entryWaittimeCheckValue");
        Intrinsics.checkNotNullParameter(landNameCopy, "landNameCopy");
        Intrinsics.checkNotNullParameter(entryCopy, "entryCopy");
        Intrinsics.checkNotNullParameter(exitCopy, "exitCopy");
        Intrinsics.checkNotNullParameter(landEntryFacilityID, "landEntryFacilityID");
        Intrinsics.checkNotNullParameter(landExitFacilityID, "landExitFacilityID");
        this.entryWaittimeCheckValue = entryWaittimeCheckValue;
        this.landNameCopy = landNameCopy;
        this.entryCopy = entryCopy;
        this.exitCopy = exitCopy;
        this.landEntryFacilityID = landEntryFacilityID;
        this.landExitFacilityID = landExitFacilityID;
    }

    public static /* synthetic */ ZootopiaLandEntryExitEntity copy$default(ZootopiaLandEntryExitEntity zootopiaLandEntryExitEntity, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zootopiaLandEntryExitEntity.entryWaittimeCheckValue;
        }
        if ((i & 2) != 0) {
            str2 = zootopiaLandEntryExitEntity.landNameCopy;
        }
        if ((i & 4) != 0) {
            str3 = zootopiaLandEntryExitEntity.entryCopy;
        }
        if ((i & 8) != 0) {
            str4 = zootopiaLandEntryExitEntity.exitCopy;
        }
        if ((i & 16) != 0) {
            str5 = zootopiaLandEntryExitEntity.landEntryFacilityID;
        }
        if ((i & 32) != 0) {
            str6 = zootopiaLandEntryExitEntity.landExitFacilityID;
        }
        String str7 = str5;
        String str8 = str6;
        return zootopiaLandEntryExitEntity.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntryWaittimeCheckValue() {
        return this.entryWaittimeCheckValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLandNameCopy() {
        return this.landNameCopy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntryCopy() {
        return this.entryCopy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExitCopy() {
        return this.exitCopy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLandEntryFacilityID() {
        return this.landEntryFacilityID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLandExitFacilityID() {
        return this.landExitFacilityID;
    }

    public final ZootopiaLandEntryExitEntity copy(String entryWaittimeCheckValue, String landNameCopy, String entryCopy, String exitCopy, String landEntryFacilityID, String landExitFacilityID) {
        Intrinsics.checkNotNullParameter(entryWaittimeCheckValue, "entryWaittimeCheckValue");
        Intrinsics.checkNotNullParameter(landNameCopy, "landNameCopy");
        Intrinsics.checkNotNullParameter(entryCopy, "entryCopy");
        Intrinsics.checkNotNullParameter(exitCopy, "exitCopy");
        Intrinsics.checkNotNullParameter(landEntryFacilityID, "landEntryFacilityID");
        Intrinsics.checkNotNullParameter(landExitFacilityID, "landExitFacilityID");
        return new ZootopiaLandEntryExitEntity(entryWaittimeCheckValue, landNameCopy, entryCopy, exitCopy, landEntryFacilityID, landExitFacilityID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZootopiaLandEntryExitEntity)) {
            return false;
        }
        ZootopiaLandEntryExitEntity zootopiaLandEntryExitEntity = (ZootopiaLandEntryExitEntity) other;
        return Intrinsics.areEqual(this.entryWaittimeCheckValue, zootopiaLandEntryExitEntity.entryWaittimeCheckValue) && Intrinsics.areEqual(this.landNameCopy, zootopiaLandEntryExitEntity.landNameCopy) && Intrinsics.areEqual(this.entryCopy, zootopiaLandEntryExitEntity.entryCopy) && Intrinsics.areEqual(this.exitCopy, zootopiaLandEntryExitEntity.exitCopy) && Intrinsics.areEqual(this.landEntryFacilityID, zootopiaLandEntryExitEntity.landEntryFacilityID) && Intrinsics.areEqual(this.landExitFacilityID, zootopiaLandEntryExitEntity.landExitFacilityID);
    }

    public final String getEntryCopy() {
        return this.entryCopy;
    }

    public final String getEntryWaittimeCheckValue() {
        return this.entryWaittimeCheckValue;
    }

    public final String getExitCopy() {
        return this.exitCopy;
    }

    public final String getLandEntryFacilityID() {
        return this.landEntryFacilityID;
    }

    public final String getLandExitFacilityID() {
        return this.landExitFacilityID;
    }

    public final String getLandNameCopy() {
        return this.landNameCopy;
    }

    public int hashCode() {
        return (((((((((this.entryWaittimeCheckValue.hashCode() * 31) + this.landNameCopy.hashCode()) * 31) + this.entryCopy.hashCode()) * 31) + this.exitCopy.hashCode()) * 31) + this.landEntryFacilityID.hashCode()) * 31) + this.landExitFacilityID.hashCode();
    }

    public final void setEntryCopy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entryCopy = str;
    }

    public final void setEntryWaittimeCheckValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entryWaittimeCheckValue = str;
    }

    public final void setExitCopy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exitCopy = str;
    }

    public final void setLandEntryFacilityID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.landEntryFacilityID = str;
    }

    public final void setLandExitFacilityID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.landExitFacilityID = str;
    }

    public final void setLandNameCopy(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.landNameCopy = str;
    }

    public String toString() {
        return "ZootopiaLandEntryExitEntity(entryWaittimeCheckValue=" + this.entryWaittimeCheckValue + ", landNameCopy=" + this.landNameCopy + ", entryCopy=" + this.entryCopy + ", exitCopy=" + this.exitCopy + ", landEntryFacilityID=" + this.landEntryFacilityID + ", landExitFacilityID=" + this.landExitFacilityID + ")";
    }
}
