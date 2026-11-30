package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/SectionData;", "Ljava/io/Serializable;", "title", "", "sectionItems", "", "Lcom/disney/wdpro/myplanrevamp/model/SectionItems;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSectionItems", "()Ljava/util/List;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SectionData implements Serializable {
    private final List<SectionItems> sectionItems;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public SectionData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SectionData(String str, List<SectionItems> list) {
        this.title = str;
        this.sectionItems = list;
    }

    public /* synthetic */ SectionData(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SectionData copy$default(SectionData sectionData, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sectionData.title;
        }
        if ((i & 2) != 0) {
            list = sectionData.sectionItems;
        }
        return sectionData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<SectionItems> component2() {
        return this.sectionItems;
    }

    public final SectionData copy(String title, List<SectionItems> sectionItems) {
        return new SectionData(title, sectionItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionData)) {
            return false;
        }
        SectionData sectionData = (SectionData) other;
        return Intrinsics.areEqual(this.title, sectionData.title) && Intrinsics.areEqual(this.sectionItems, sectionData.sectionItems);
    }

    public final List<SectionItems> getSectionItems() {
        return this.sectionItems;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SectionItems> list = this.sectionItems;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SectionData(title=" + this.title + ", sectionItems=" + this.sectionItems + ")";
    }
}
