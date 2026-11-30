package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007HÆ\u0003J\u001d\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007HÆ\u0003J]\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00072\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR%\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR%\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/CopyTemplateRequestBody;", "", "startDate", "", "planId", "firstDayItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "secondDayItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getStartDate", "()Ljava/lang/String;", "getPlanId", "getFirstDayItems", "()Ljava/util/ArrayList;", "getSecondDayItems", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CopyTemplateRequestBody {
    private final ArrayList<String> firstDayItems;
    private final String planId;
    private final ArrayList<String> secondDayItems;
    private final String startDate;

    public CopyTemplateRequestBody() {
        this(null, null, null, null, 15, null);
    }

    public CopyTemplateRequestBody(String str, String str2, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.startDate = str;
        this.planId = str2;
        this.firstDayItems = arrayList;
        this.secondDayItems = arrayList2;
    }

    public /* synthetic */ CopyTemplateRequestBody(String str, String str2, ArrayList arrayList, ArrayList arrayList2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new ArrayList() : arrayList, (i & 8) != 0 ? new ArrayList() : arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CopyTemplateRequestBody copy$default(CopyTemplateRequestBody copyTemplateRequestBody, String str, String str2, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = copyTemplateRequestBody.startDate;
        }
        if ((i & 2) != 0) {
            str2 = copyTemplateRequestBody.planId;
        }
        if ((i & 4) != 0) {
            arrayList = copyTemplateRequestBody.firstDayItems;
        }
        if ((i & 8) != 0) {
            arrayList2 = copyTemplateRequestBody.secondDayItems;
        }
        return copyTemplateRequestBody.copy(str, str2, arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    public final ArrayList<String> component3() {
        return this.firstDayItems;
    }

    public final ArrayList<String> component4() {
        return this.secondDayItems;
    }

    public final CopyTemplateRequestBody copy(String startDate, String planId, ArrayList<String> firstDayItems, ArrayList<String> secondDayItems) {
        return new CopyTemplateRequestBody(startDate, planId, firstDayItems, secondDayItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CopyTemplateRequestBody)) {
            return false;
        }
        CopyTemplateRequestBody copyTemplateRequestBody = (CopyTemplateRequestBody) other;
        return Intrinsics.areEqual(this.startDate, copyTemplateRequestBody.startDate) && Intrinsics.areEqual(this.planId, copyTemplateRequestBody.planId) && Intrinsics.areEqual(this.firstDayItems, copyTemplateRequestBody.firstDayItems) && Intrinsics.areEqual(this.secondDayItems, copyTemplateRequestBody.secondDayItems);
    }

    public final ArrayList<String> getFirstDayItems() {
        return this.firstDayItems;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final ArrayList<String> getSecondDayItems() {
        return this.secondDayItems;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        String str = this.startDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.planId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<String> arrayList = this.firstDayItems;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.secondDayItems;
        return iHashCode3 + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public String toString() {
        return "CopyTemplateRequestBody(startDate=" + this.startDate + ", planId=" + this.planId + ", firstDayItems=" + this.firstDayItems + ", secondDayItems=" + this.secondDayItems + ")";
    }
}
