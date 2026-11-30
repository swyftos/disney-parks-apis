package com.disney.wdpro.tangram.config.storage;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram/config/storage/PageEntity;", "", "id", "", "pageBean", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/tangram/config/model/PageBean;)V", "getId", "()Ljava/lang/String;", "getPageBean", "()Lcom/disney/wdpro/tangram/config/model/PageBean;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageEntity {
    private final String id;
    private final PageBean pageBean;

    /* JADX WARN: Multi-variable type inference failed */
    public PageEntity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PageEntity(String id) {
        this(id, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(id, "id");
    }

    public PageEntity(String id, PageBean pageBean) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.pageBean = pageBean;
    }

    public /* synthetic */ PageEntity(String str, PageBean pageBean, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : pageBean);
    }

    public static /* synthetic */ PageEntity copy$default(PageEntity pageEntity, String str, PageBean pageBean, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageEntity.id;
        }
        if ((i & 2) != 0) {
            pageBean = pageEntity.pageBean;
        }
        return pageEntity.copy(str, pageBean);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PageBean getPageBean() {
        return this.pageBean;
    }

    public final PageEntity copy(String id, PageBean pageBean) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new PageEntity(id, pageBean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageEntity)) {
            return false;
        }
        PageEntity pageEntity = (PageEntity) other;
        return Intrinsics.areEqual(this.id, pageEntity.id) && Intrinsics.areEqual(this.pageBean, pageEntity.pageBean);
    }

    public final String getId() {
        return this.id;
    }

    public final PageBean getPageBean() {
        return this.pageBean;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        PageBean pageBean = this.pageBean;
        return iHashCode + (pageBean == null ? 0 : pageBean.hashCode());
    }

    public String toString() {
        return "PageEntity(id=" + this.id + ", pageBean=" + this.pageBean + ")";
    }
}
