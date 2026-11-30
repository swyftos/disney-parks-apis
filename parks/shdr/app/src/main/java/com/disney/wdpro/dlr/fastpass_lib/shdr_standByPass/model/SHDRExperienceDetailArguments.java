package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f\u0012\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u0019\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fHÆ\u0003J\u001d\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fHÆ\u0003J\u008d\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR%\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00061"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "Ljava/io/Serializable;", "originalExperienceId", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "offerId", Constant.START_TIME, "Ljava/util/Date;", "endTime", HybridConstant.SBP_CATEGORY_CODE, "startDate", "guests", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "Lkotlin/collections/ArrayList;", "guestsWithConflicts", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/model/FinderItem;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/util/Date;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getOriginalExperienceId", "()Ljava/lang/String;", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "getOfferId", "getStartTime", "()Ljava/util/Date;", "getEndTime", "getCategoryCode", "getStartDate", "getGuests", "()Ljava/util/ArrayList;", "getGuestsWithConflicts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRExperienceDetailArguments implements Serializable {
    private final String categoryCode;
    private final Date endTime;
    private final FinderItem finderItem;
    private final ArrayList<SHDRGuestInfo> guests;
    private final ArrayList<SHDRGuestInfo> guestsWithConflicts;
    private final String offerId;
    private final String originalExperienceId;
    private final Date startDate;
    private final Date startTime;

    public SHDRExperienceDetailArguments(String originalExperienceId, FinderItem finderItem, String str, Date date, Date date2, String categoryCode, Date startDate, ArrayList<SHDRGuestInfo> guests, ArrayList<SHDRGuestInfo> arrayList) {
        Intrinsics.checkNotNullParameter(originalExperienceId, "originalExperienceId");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(guests, "guests");
        this.originalExperienceId = originalExperienceId;
        this.finderItem = finderItem;
        this.offerId = str;
        this.startTime = date;
        this.endTime = date2;
        this.categoryCode = categoryCode;
        this.startDate = startDate;
        this.guests = guests;
        this.guestsWithConflicts = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SHDRExperienceDetailArguments copy$default(SHDRExperienceDetailArguments sHDRExperienceDetailArguments, String str, FinderItem finderItem, String str2, Date date, Date date2, String str3, Date date3, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sHDRExperienceDetailArguments.originalExperienceId;
        }
        if ((i & 2) != 0) {
            finderItem = sHDRExperienceDetailArguments.finderItem;
        }
        if ((i & 4) != 0) {
            str2 = sHDRExperienceDetailArguments.offerId;
        }
        if ((i & 8) != 0) {
            date = sHDRExperienceDetailArguments.startTime;
        }
        if ((i & 16) != 0) {
            date2 = sHDRExperienceDetailArguments.endTime;
        }
        if ((i & 32) != 0) {
            str3 = sHDRExperienceDetailArguments.categoryCode;
        }
        if ((i & 64) != 0) {
            date3 = sHDRExperienceDetailArguments.startDate;
        }
        if ((i & 128) != 0) {
            arrayList = sHDRExperienceDetailArguments.guests;
        }
        if ((i & 256) != 0) {
            arrayList2 = sHDRExperienceDetailArguments.guestsWithConflicts;
        }
        ArrayList arrayList3 = arrayList;
        ArrayList arrayList4 = arrayList2;
        String str4 = str3;
        Date date4 = date3;
        Date date5 = date2;
        String str5 = str2;
        return sHDRExperienceDetailArguments.copy(str, finderItem, str5, date, date5, str4, date4, arrayList3, arrayList4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getStartDate() {
        return this.startDate;
    }

    public final ArrayList<SHDRGuestInfo> component8() {
        return this.guests;
    }

    public final ArrayList<SHDRGuestInfo> component9() {
        return this.guestsWithConflicts;
    }

    public final SHDRExperienceDetailArguments copy(String originalExperienceId, FinderItem finderItem, String offerId, Date startTime, Date endTime, String categoryCode, Date startDate, ArrayList<SHDRGuestInfo> guests, ArrayList<SHDRGuestInfo> guestsWithConflicts) {
        Intrinsics.checkNotNullParameter(originalExperienceId, "originalExperienceId");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new SHDRExperienceDetailArguments(originalExperienceId, finderItem, offerId, startTime, endTime, categoryCode, startDate, guests, guestsWithConflicts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRExperienceDetailArguments)) {
            return false;
        }
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = (SHDRExperienceDetailArguments) other;
        return Intrinsics.areEqual(this.originalExperienceId, sHDRExperienceDetailArguments.originalExperienceId) && Intrinsics.areEqual(this.finderItem, sHDRExperienceDetailArguments.finderItem) && Intrinsics.areEqual(this.offerId, sHDRExperienceDetailArguments.offerId) && Intrinsics.areEqual(this.startTime, sHDRExperienceDetailArguments.startTime) && Intrinsics.areEqual(this.endTime, sHDRExperienceDetailArguments.endTime) && Intrinsics.areEqual(this.categoryCode, sHDRExperienceDetailArguments.categoryCode) && Intrinsics.areEqual(this.startDate, sHDRExperienceDetailArguments.startDate) && Intrinsics.areEqual(this.guests, sHDRExperienceDetailArguments.guests) && Intrinsics.areEqual(this.guestsWithConflicts, sHDRExperienceDetailArguments.guestsWithConflicts);
    }

    public final String getCategoryCode() {
        return this.categoryCode;
    }

    public final Date getEndTime() {
        return this.endTime;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final ArrayList<SHDRGuestInfo> getGuests() {
        return this.guests;
    }

    public final ArrayList<SHDRGuestInfo> getGuestsWithConflicts() {
        return this.guestsWithConflicts;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    public final Date getStartDate() {
        return this.startDate;
    }

    public final Date getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iHashCode = ((this.originalExperienceId.hashCode() * 31) + this.finderItem.hashCode()) * 31;
        String str = this.offerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.startTime;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.endTime;
        int iHashCode4 = (((((((iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31) + this.categoryCode.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.guests.hashCode()) * 31;
        ArrayList<SHDRGuestInfo> arrayList = this.guestsWithConflicts;
        return iHashCode4 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "SHDRExperienceDetailArguments(originalExperienceId=" + this.originalExperienceId + ", finderItem=" + this.finderItem + ", offerId=" + this.offerId + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", categoryCode=" + this.categoryCode + ", startDate=" + this.startDate + ", guests=" + this.guests + ", guestsWithConflicts=" + this.guestsWithConflicts + ")";
    }
}
