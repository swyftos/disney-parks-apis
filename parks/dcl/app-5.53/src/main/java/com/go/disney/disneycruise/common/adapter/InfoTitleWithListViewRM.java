package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InfoTitleWithListViewRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Ba\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001a\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u001dR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010\u001dR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u00100¨\u00063"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/InfoTitleWithListViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "cta", "", "listItemWithPayForViewRMs", "ctaContentDescription", "headerContentDescription", "", "ctaId", "headerId", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getHeader", "setHeader", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "getCta", "()Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "setCta", "(Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;)V", "Ljava/util/List;", "getListItemWithPayForViewRMs", "()Ljava/util/List;", "setListItemWithPayForViewRMs", "(Ljava/util/List;)V", "getCtaContentDescription", "setCtaContentDescription", "getHeaderContentDescription", "setHeaderContentDescription", "Ljava/lang/Integer;", "getCtaId", "()Ljava/lang/Integer;", "setCtaId", "(Ljava/lang/Integer;)V", "getHeaderId", "setHeaderId", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class InfoTitleWithListViewRM implements RecyclerViewType, Serializable {
    private AssemblyButtonModel cta;
    private String ctaContentDescription;
    private Integer ctaId;
    private String header;
    private String headerContentDescription;
    private Integer headerId;
    private List<? extends RecyclerViewType> listItemWithPayForViewRMs;

    public InfoTitleWithListViewRM() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoTitleWithListViewRM)) {
            return false;
        }
        InfoTitleWithListViewRM infoTitleWithListViewRM = (InfoTitleWithListViewRM) other;
        return Intrinsics.areEqual(this.header, infoTitleWithListViewRM.header) && Intrinsics.areEqual(this.cta, infoTitleWithListViewRM.cta) && Intrinsics.areEqual(this.listItemWithPayForViewRMs, infoTitleWithListViewRM.listItemWithPayForViewRMs) && Intrinsics.areEqual(this.ctaContentDescription, infoTitleWithListViewRM.ctaContentDescription) && Intrinsics.areEqual(this.headerContentDescription, infoTitleWithListViewRM.headerContentDescription) && Intrinsics.areEqual(this.ctaId, infoTitleWithListViewRM.ctaId) && Intrinsics.areEqual(this.headerId, infoTitleWithListViewRM.headerId);
    }

    public int getViewType() {
        return 166;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AssemblyButtonModel assemblyButtonModel = this.cta;
        int iHashCode2 = (iHashCode + (assemblyButtonModel == null ? 0 : assemblyButtonModel.hashCode())) * 31;
        List<? extends RecyclerViewType> list = this.listItemWithPayForViewRMs;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.ctaContentDescription;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headerContentDescription;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.ctaId;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.headerId;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "InfoTitleWithListViewRM(header=" + this.header + ", cta=" + this.cta + ", listItemWithPayForViewRMs=" + this.listItemWithPayForViewRMs + ", ctaContentDescription=" + this.ctaContentDescription + ", headerContentDescription=" + this.headerContentDescription + ", ctaId=" + this.ctaId + ", headerId=" + this.headerId + ')';
    }

    public InfoTitleWithListViewRM(String str, AssemblyButtonModel assemblyButtonModel, List<? extends RecyclerViewType> list, String str2, String str3, Integer num, Integer num2) {
        this.header = str;
        this.cta = assemblyButtonModel;
        this.listItemWithPayForViewRMs = list;
        this.ctaContentDescription = str2;
        this.headerContentDescription = str3;
        this.ctaId = num;
        this.headerId = num2;
    }

    public /* synthetic */ InfoTitleWithListViewRM(String str, AssemblyButtonModel assemblyButtonModel, List list, String str2, String str3, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : assemblyButtonModel, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : num2);
    }

    public final String getHeader() {
        return this.header;
    }

    public final AssemblyButtonModel getCta() {
        return this.cta;
    }

    public final List<RecyclerViewType> getListItemWithPayForViewRMs() {
        return this.listItemWithPayForViewRMs;
    }

    public final String getCtaContentDescription() {
        return this.ctaContentDescription;
    }

    public final String getHeaderContentDescription() {
        return this.headerContentDescription;
    }

    public final Integer getCtaId() {
        return this.ctaId;
    }

    public final Integer getHeaderId() {
        return this.headerId;
    }
}
