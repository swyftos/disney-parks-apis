package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.eac.CertificateBody;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003Ju\u0010\"\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\fHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012¨\u0006)"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/RemoteStructureBean;", "", "pages", "", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "styles", "Lcom/disney/wdpro/tangram/config/model/StyleScheme;", "dataSource", "Lcom/disney/wdpro/tangram/config/model/RemoteDataSourceBean;", "tab", "Lcom/disney/wdpro/tangram/config/model/TabBean;", "pageCategory", "", "segmentationId", "segmentationIds", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/tangram/config/model/TabBean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getPages", "()Ljava/util/List;", "getStyles", "getDataSource", "getTab", "()Lcom/disney/wdpro/tangram/config/model/TabBean;", "getPageCategory", "()Ljava/lang/String;", "getSegmentationId", "getSegmentationIds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteStructureBean {
    private final List<RemoteDataSourceBean> dataSource;
    private final String pageCategory;
    private final List<PageBean> pages;
    private final String segmentationId;
    private final List<String> segmentationIds;
    private final List<StyleScheme> styles;
    private final TabBean tab;

    public RemoteStructureBean() {
        this(null, null, null, null, null, null, null, CertificateBody.profileType, null);
    }

    public RemoteStructureBean(List<PageBean> list, List<StyleScheme> list2, List<RemoteDataSourceBean> list3, TabBean tabBean, String str, String str2, List<String> list4) {
        this.pages = list;
        this.styles = list2;
        this.dataSource = list3;
        this.tab = tabBean;
        this.pageCategory = str;
        this.segmentationId = str2;
        this.segmentationIds = list4;
    }

    public /* synthetic */ RemoteStructureBean(List list, List list2, List list3, TabBean tabBean, String str, String str2, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3, (i & 8) != 0 ? null : tabBean, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteStructureBean copy$default(RemoteStructureBean remoteStructureBean, List list, List list2, List list3, TabBean tabBean, String str, String str2, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = remoteStructureBean.pages;
        }
        if ((i & 2) != 0) {
            list2 = remoteStructureBean.styles;
        }
        if ((i & 4) != 0) {
            list3 = remoteStructureBean.dataSource;
        }
        if ((i & 8) != 0) {
            tabBean = remoteStructureBean.tab;
        }
        if ((i & 16) != 0) {
            str = remoteStructureBean.pageCategory;
        }
        if ((i & 32) != 0) {
            str2 = remoteStructureBean.segmentationId;
        }
        if ((i & 64) != 0) {
            list4 = remoteStructureBean.segmentationIds;
        }
        String str3 = str2;
        List list5 = list4;
        String str4 = str;
        List list6 = list3;
        return remoteStructureBean.copy(list, list2, list6, tabBean, str4, str3, list5);
    }

    public final List<PageBean> component1() {
        return this.pages;
    }

    public final List<StyleScheme> component2() {
        return this.styles;
    }

    public final List<RemoteDataSourceBean> component3() {
        return this.dataSource;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TabBean getTab() {
        return this.tab;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPageCategory() {
        return this.pageCategory;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSegmentationId() {
        return this.segmentationId;
    }

    public final List<String> component7() {
        return this.segmentationIds;
    }

    public final RemoteStructureBean copy(List<PageBean> pages, List<StyleScheme> styles, List<RemoteDataSourceBean> dataSource, TabBean tab, String pageCategory, String segmentationId, List<String> segmentationIds) {
        return new RemoteStructureBean(pages, styles, dataSource, tab, pageCategory, segmentationId, segmentationIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteStructureBean)) {
            return false;
        }
        RemoteStructureBean remoteStructureBean = (RemoteStructureBean) other;
        return Intrinsics.areEqual(this.pages, remoteStructureBean.pages) && Intrinsics.areEqual(this.styles, remoteStructureBean.styles) && Intrinsics.areEqual(this.dataSource, remoteStructureBean.dataSource) && Intrinsics.areEqual(this.tab, remoteStructureBean.tab) && Intrinsics.areEqual(this.pageCategory, remoteStructureBean.pageCategory) && Intrinsics.areEqual(this.segmentationId, remoteStructureBean.segmentationId) && Intrinsics.areEqual(this.segmentationIds, remoteStructureBean.segmentationIds);
    }

    public final List<RemoteDataSourceBean> getDataSource() {
        return this.dataSource;
    }

    public final String getPageCategory() {
        return this.pageCategory;
    }

    public final List<PageBean> getPages() {
        return this.pages;
    }

    public final String getSegmentationId() {
        return this.segmentationId;
    }

    public final List<String> getSegmentationIds() {
        return this.segmentationIds;
    }

    public final List<StyleScheme> getStyles() {
        return this.styles;
    }

    public final TabBean getTab() {
        return this.tab;
    }

    public int hashCode() {
        List<PageBean> list = this.pages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<StyleScheme> list2 = this.styles;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RemoteDataSourceBean> list3 = this.dataSource;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        TabBean tabBean = this.tab;
        int iHashCode4 = (iHashCode3 + (tabBean == null ? 0 : tabBean.hashCode())) * 31;
        String str = this.pageCategory;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.segmentationId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list4 = this.segmentationIds;
        return iHashCode6 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "RemoteStructureBean(pages=" + this.pages + ", styles=" + this.styles + ", dataSource=" + this.dataSource + ", tab=" + this.tab + ", pageCategory=" + this.pageCategory + ", segmentationId=" + this.segmentationId + ", segmentationIds=" + this.segmentationIds + ")";
    }
}
