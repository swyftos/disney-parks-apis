package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "Ljava/io/Serializable;", HybridConstant.SBP_CATEGORY_CODE, "", "guests", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "Lkotlin/collections/ArrayList;", HybridConstant.SBP_FACILITY_SEQUENCE, "", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;)V", "getCategoryCode", "()Ljava/lang/String;", "getGuests", "()Ljava/util/ArrayList;", "getSbpFacilitySequence", "()Ljava/util/List;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRChooseAnExperienceArguments implements Serializable {
    private final String categoryCode;
    private final ArrayList<SHDRGuestInfo> guests;
    private final List<String> sbpFacilitySequence;

    public SHDRChooseAnExperienceArguments(String categoryCode, ArrayList<SHDRGuestInfo> guests, List<String> sbpFacilitySequence) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(sbpFacilitySequence, "sbpFacilitySequence");
        this.categoryCode = categoryCode;
        this.guests = guests;
        this.sbpFacilitySequence = sbpFacilitySequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SHDRChooseAnExperienceArguments copy$default(SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments, String str, ArrayList arrayList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sHDRChooseAnExperienceArguments.categoryCode;
        }
        if ((i & 2) != 0) {
            arrayList = sHDRChooseAnExperienceArguments.guests;
        }
        if ((i & 4) != 0) {
            list = sHDRChooseAnExperienceArguments.sbpFacilitySequence;
        }
        return sHDRChooseAnExperienceArguments.copy(str, arrayList, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final ArrayList<SHDRGuestInfo> component2() {
        return this.guests;
    }

    public final List<String> component3() {
        return this.sbpFacilitySequence;
    }

    public final SHDRChooseAnExperienceArguments copy(String categoryCode, ArrayList<SHDRGuestInfo> guests, List<String> sbpFacilitySequence) {
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(sbpFacilitySequence, "sbpFacilitySequence");
        return new SHDRChooseAnExperienceArguments(categoryCode, guests, sbpFacilitySequence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRChooseAnExperienceArguments)) {
            return false;
        }
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = (SHDRChooseAnExperienceArguments) other;
        return Intrinsics.areEqual(this.categoryCode, sHDRChooseAnExperienceArguments.categoryCode) && Intrinsics.areEqual(this.guests, sHDRChooseAnExperienceArguments.guests) && Intrinsics.areEqual(this.sbpFacilitySequence, sHDRChooseAnExperienceArguments.sbpFacilitySequence);
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final ArrayList<SHDRGuestInfo> getGuests() {
        return this.guests;
    }

    public final List<String> getSbpFacilitySequence() {
        return this.sbpFacilitySequence;
    }

    public int hashCode() {
        return (((this.categoryCode.hashCode() * 31) + this.guests.hashCode()) * 31) + this.sbpFacilitySequence.hashCode();
    }

    public String toString() {
        return "SHDRChooseAnExperienceArguments(categoryCode=" + this.categoryCode + ", guests=" + this.guests + ", sbpFacilitySequence=" + this.sbpFacilitySequence + ")";
    }
}
