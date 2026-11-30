package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyArguments;", "Ljava/io/Serializable;", HybridConstant.SBP_CATEGORY_CODE, "", "needCheckLastSelection", "", HybridConstant.SBP_FACILITY_ID_LIST, HybridConstant.SBP_FACILITY_NAME_LIST, HybridConstant.SBP_FACILITY_SEQUENCE, "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCategoryCode", "()Ljava/lang/String;", "getNeedCheckLastSelection", "()Z", "getFacilityIdList", "getFacilityNameList", "getSbpFacilitySequence", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRCreatePartyArguments implements Serializable {
    private final String categoryCode;
    private final String facilityIdList;
    private final String facilityNameList;
    private final boolean needCheckLastSelection;
    private final List<String> sbpFacilitySequence;

    public SHDRCreatePartyArguments(String categoryCode, boolean z, String facilityIdList, String facilityNameList, List<String> sbpFacilitySequence) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
        Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
        Intrinsics.checkNotNullParameter(sbpFacilitySequence, "sbpFacilitySequence");
        this.categoryCode = categoryCode;
        this.needCheckLastSelection = z;
        this.facilityIdList = facilityIdList;
        this.facilityNameList = facilityNameList;
        this.sbpFacilitySequence = sbpFacilitySequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SHDRCreatePartyArguments copy$default(SHDRCreatePartyArguments sHDRCreatePartyArguments, String str, boolean z, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sHDRCreatePartyArguments.categoryCode;
        }
        if ((i & 2) != 0) {
            z = sHDRCreatePartyArguments.needCheckLastSelection;
        }
        if ((i & 4) != 0) {
            str2 = sHDRCreatePartyArguments.facilityIdList;
        }
        if ((i & 8) != 0) {
            str3 = sHDRCreatePartyArguments.facilityNameList;
        }
        if ((i & 16) != 0) {
            list = sHDRCreatePartyArguments.sbpFacilitySequence;
        }
        List list2 = list;
        String str4 = str2;
        return sHDRCreatePartyArguments.copy(str, z, str4, str3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNeedCheckLastSelection() {
        return this.needCheckLastSelection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityIdList() {
        return this.facilityIdList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityNameList() {
        return this.facilityNameList;
    }

    public final List<String> component5() {
        return this.sbpFacilitySequence;
    }

    public final SHDRCreatePartyArguments copy(String categoryCode, boolean needCheckLastSelection, String facilityIdList, String facilityNameList, List<String> sbpFacilitySequence) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
        Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
        Intrinsics.checkNotNullParameter(sbpFacilitySequence, "sbpFacilitySequence");
        return new SHDRCreatePartyArguments(categoryCode, needCheckLastSelection, facilityIdList, facilityNameList, sbpFacilitySequence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRCreatePartyArguments)) {
            return false;
        }
        SHDRCreatePartyArguments sHDRCreatePartyArguments = (SHDRCreatePartyArguments) other;
        return Intrinsics.areEqual(this.categoryCode, sHDRCreatePartyArguments.categoryCode) && this.needCheckLastSelection == sHDRCreatePartyArguments.needCheckLastSelection && Intrinsics.areEqual(this.facilityIdList, sHDRCreatePartyArguments.facilityIdList) && Intrinsics.areEqual(this.facilityNameList, sHDRCreatePartyArguments.facilityNameList) && Intrinsics.areEqual(this.sbpFacilitySequence, sHDRCreatePartyArguments.sbpFacilitySequence);
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final String getFacilityIdList() {
        return this.facilityIdList;
    }

    public final String getFacilityNameList() {
        return this.facilityNameList;
    }

    public final boolean getNeedCheckLastSelection() {
        return this.needCheckLastSelection;
    }

    public final List<String> getSbpFacilitySequence() {
        return this.sbpFacilitySequence;
    }

    public int hashCode() {
        return (((((((this.categoryCode.hashCode() * 31) + Boolean.hashCode(this.needCheckLastSelection)) * 31) + this.facilityIdList.hashCode()) * 31) + this.facilityNameList.hashCode()) * 31) + this.sbpFacilitySequence.hashCode();
    }

    public String toString() {
        return "SHDRCreatePartyArguments(categoryCode=" + this.categoryCode + ", needCheckLastSelection=" + this.needCheckLastSelection + ", facilityIdList=" + this.facilityIdList + ", facilityNameList=" + this.facilityNameList + ", sbpFacilitySequence=" + this.sbpFacilitySequence + ")";
    }
}
