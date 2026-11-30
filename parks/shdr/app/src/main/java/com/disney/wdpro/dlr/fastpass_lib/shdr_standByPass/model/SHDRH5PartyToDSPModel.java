package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRH5PartyToDSPModel;", "Ljava/io/Serializable;", HybridConstant.SBP_CATEGORY_CODE, "", HybridConstant.SBP_FACILITY_ID_LIST, HybridConstant.SBP_FACILITY_NAME_LIST, HybridConstant.SBP_FACILITY_SEQUENCE, "", "partyId", "member", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/H5PartyMemberModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getCategoryCode", "()Ljava/lang/String;", "getFacilityIdList", "getFacilityNameList", "getSbpFacilitySequence", "()Ljava/util/List;", "getPartyId", "getMember", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRH5PartyToDSPModel implements Serializable {
    private final String categoryCode;
    private final String facilityIdList;
    private final String facilityNameList;
    private final List<H5PartyMemberModel> member;
    private final String partyId;
    private final List<String> sbpFacilitySequence;

    public SHDRH5PartyToDSPModel(String categoryCode, String facilityIdList, String facilityNameList, List<String> sbpFacilitySequence, String partyId, List<H5PartyMemberModel> member) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
        Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
        Intrinsics.checkNotNullParameter(sbpFacilitySequence, "sbpFacilitySequence");
        Intrinsics.checkNotNullParameter(partyId, "partyId");
        Intrinsics.checkNotNullParameter(member, "member");
        this.categoryCode = categoryCode;
        this.facilityIdList = facilityIdList;
        this.facilityNameList = facilityNameList;
        this.sbpFacilitySequence = sbpFacilitySequence;
        this.partyId = partyId;
        this.member = member;
    }

    public /* synthetic */ SHDRH5PartyToDSPModel(String str, String str2, String str3, List list, String str4, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, (i & 16) != 0 ? "" : str4, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SHDRH5PartyToDSPModel copy$default(SHDRH5PartyToDSPModel sHDRH5PartyToDSPModel, String str, String str2, String str3, List list, String str4, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sHDRH5PartyToDSPModel.categoryCode;
        }
        if ((i & 2) != 0) {
            str2 = sHDRH5PartyToDSPModel.facilityIdList;
        }
        if ((i & 4) != 0) {
            str3 = sHDRH5PartyToDSPModel.facilityNameList;
        }
        if ((i & 8) != 0) {
            list = sHDRH5PartyToDSPModel.sbpFacilitySequence;
        }
        if ((i & 16) != 0) {
            str4 = sHDRH5PartyToDSPModel.partyId;
        }
        if ((i & 32) != 0) {
            list2 = sHDRH5PartyToDSPModel.member;
        }
        String str5 = str4;
        List list3 = list2;
        return sHDRH5PartyToDSPModel.copy(str, str2, str3, list, str5, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityIdList() {
        return this.facilityIdList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityNameList() {
        return this.facilityNameList;
    }

    public final List<String> component4() {
        return this.sbpFacilitySequence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPartyId() {
        return this.partyId;
    }

    public final List<H5PartyMemberModel> component6() {
        return this.member;
    }

    public final SHDRH5PartyToDSPModel copy(String categoryCode, String facilityIdList, String facilityNameList, List<String> sbpFacilitySequence, String partyId, List<H5PartyMemberModel> member) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(facilityIdList, "facilityIdList");
        Intrinsics.checkNotNullParameter(facilityNameList, "facilityNameList");
        Intrinsics.checkNotNullParameter(sbpFacilitySequence, "sbpFacilitySequence");
        Intrinsics.checkNotNullParameter(partyId, "partyId");
        Intrinsics.checkNotNullParameter(member, "member");
        return new SHDRH5PartyToDSPModel(categoryCode, facilityIdList, facilityNameList, sbpFacilitySequence, partyId, member);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRH5PartyToDSPModel)) {
            return false;
        }
        SHDRH5PartyToDSPModel sHDRH5PartyToDSPModel = (SHDRH5PartyToDSPModel) other;
        return Intrinsics.areEqual(this.categoryCode, sHDRH5PartyToDSPModel.categoryCode) && Intrinsics.areEqual(this.facilityIdList, sHDRH5PartyToDSPModel.facilityIdList) && Intrinsics.areEqual(this.facilityNameList, sHDRH5PartyToDSPModel.facilityNameList) && Intrinsics.areEqual(this.sbpFacilitySequence, sHDRH5PartyToDSPModel.sbpFacilitySequence) && Intrinsics.areEqual(this.partyId, sHDRH5PartyToDSPModel.partyId) && Intrinsics.areEqual(this.member, sHDRH5PartyToDSPModel.member);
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

    public final List<H5PartyMemberModel> getMember() {
        return this.member;
    }

    public final String getPartyId() {
        return this.partyId;
    }

    public final List<String> getSbpFacilitySequence() {
        return this.sbpFacilitySequence;
    }

    public int hashCode() {
        return (((((((((this.categoryCode.hashCode() * 31) + this.facilityIdList.hashCode()) * 31) + this.facilityNameList.hashCode()) * 31) + this.sbpFacilitySequence.hashCode()) * 31) + this.partyId.hashCode()) * 31) + this.member.hashCode();
    }

    public String toString() {
        return "SHDRH5PartyToDSPModel(categoryCode=" + this.categoryCode + ", facilityIdList=" + this.facilityIdList + ", facilityNameList=" + this.facilityNameList + ", sbpFacilitySequence=" + this.sbpFacilitySequence + ", partyId=" + this.partyId + ", member=" + this.member + ")";
    }
}
