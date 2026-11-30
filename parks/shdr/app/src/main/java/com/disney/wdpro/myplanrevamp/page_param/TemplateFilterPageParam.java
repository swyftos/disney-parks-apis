package com.disney.wdpro.myplanrevamp.page_param;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/page_param/TemplateFilterPageParam;", "Ljava/io/Serializable;", "pageTitleStr", "", "filterResetButton", "filterDoneButton", "tagFilterList", "", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPageTitleStr", "()Ljava/lang/String;", "setPageTitleStr", "(Ljava/lang/String;)V", "getFilterResetButton", "setFilterResetButton", "getFilterDoneButton", "setFilterDoneButton", "getTagFilterList", "()Ljava/util/List;", "setTagFilterList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TemplateFilterPageParam implements Serializable {
    private String filterDoneButton;
    private String filterResetButton;
    private String pageTitleStr;
    private List<TagFilter> tagFilterList;

    public TemplateFilterPageParam(String str, String str2, String str3, List<TagFilter> tagFilterList) {
        Intrinsics.checkNotNullParameter(tagFilterList, "tagFilterList");
        this.pageTitleStr = str;
        this.filterResetButton = str2;
        this.filterDoneButton = str3;
        this.tagFilterList = tagFilterList;
    }

    public /* synthetic */ TemplateFilterPageParam(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateFilterPageParam copy$default(TemplateFilterPageParam templateFilterPageParam, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateFilterPageParam.pageTitleStr;
        }
        if ((i & 2) != 0) {
            str2 = templateFilterPageParam.filterResetButton;
        }
        if ((i & 4) != 0) {
            str3 = templateFilterPageParam.filterDoneButton;
        }
        if ((i & 8) != 0) {
            list = templateFilterPageParam.tagFilterList;
        }
        return templateFilterPageParam.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitleStr() {
        return this.pageTitleStr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFilterResetButton() {
        return this.filterResetButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFilterDoneButton() {
        return this.filterDoneButton;
    }

    public final List<TagFilter> component4() {
        return this.tagFilterList;
    }

    public final TemplateFilterPageParam copy(String pageTitleStr, String filterResetButton, String filterDoneButton, List<TagFilter> tagFilterList) {
        Intrinsics.checkNotNullParameter(tagFilterList, "tagFilterList");
        return new TemplateFilterPageParam(pageTitleStr, filterResetButton, filterDoneButton, tagFilterList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateFilterPageParam)) {
            return false;
        }
        TemplateFilterPageParam templateFilterPageParam = (TemplateFilterPageParam) other;
        return Intrinsics.areEqual(this.pageTitleStr, templateFilterPageParam.pageTitleStr) && Intrinsics.areEqual(this.filterResetButton, templateFilterPageParam.filterResetButton) && Intrinsics.areEqual(this.filterDoneButton, templateFilterPageParam.filterDoneButton) && Intrinsics.areEqual(this.tagFilterList, templateFilterPageParam.tagFilterList);
    }

    public final String getFilterDoneButton() {
        return this.filterDoneButton;
    }

    public final String getFilterResetButton() {
        return this.filterResetButton;
    }

    public final String getPageTitleStr() {
        return this.pageTitleStr;
    }

    public final List<TagFilter> getTagFilterList() {
        return this.tagFilterList;
    }

    public int hashCode() {
        String str = this.pageTitleStr;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.filterResetButton;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filterDoneButton;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.tagFilterList.hashCode();
    }

    public final void setFilterDoneButton(String str) {
        this.filterDoneButton = str;
    }

    public final void setFilterResetButton(String str) {
        this.filterResetButton = str;
    }

    public final void setPageTitleStr(String str) {
        this.pageTitleStr = str;
    }

    public final void setTagFilterList(List<TagFilter> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tagFilterList = list;
    }

    public String toString() {
        return "TemplateFilterPageParam(pageTitleStr=" + this.pageTitleStr + ", filterResetButton=" + this.filterResetButton + ", filterDoneButton=" + this.filterDoneButton + ", tagFilterList=" + this.tagFilterList + ")";
    }
}
