package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/tangram/config/model/RemoteDataSourceBean;", "", "id", "", "code", "itemsList", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "createTime", "updateTime", "remark", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCode", "getItemsList", "()Ljava/util/List;", "getCreateTime", "getUpdateTime", "getRemark", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteDataSourceBean {
    private final String code;
    private final String createTime;
    private final String id;
    private final List<BaseData> itemsList;
    private final String remark;
    private final String updateTime;

    public RemoteDataSourceBean() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteDataSourceBean(String str, String code, List<? extends BaseData> list, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.id = str;
        this.code = code;
        this.itemsList = list;
        this.createTime = str2;
        this.updateTime = str3;
        this.remark = str4;
    }

    public /* synthetic */ RemoteDataSourceBean(String str, String str2, List list, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteDataSourceBean copy$default(RemoteDataSourceBean remoteDataSourceBean, String str, String str2, List list, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = remoteDataSourceBean.id;
        }
        if ((i & 2) != 0) {
            str2 = remoteDataSourceBean.code;
        }
        if ((i & 4) != 0) {
            list = remoteDataSourceBean.itemsList;
        }
        if ((i & 8) != 0) {
            str3 = remoteDataSourceBean.createTime;
        }
        if ((i & 16) != 0) {
            str4 = remoteDataSourceBean.updateTime;
        }
        if ((i & 32) != 0) {
            str5 = remoteDataSourceBean.remark;
        }
        String str6 = str4;
        String str7 = str5;
        return remoteDataSourceBean.copy(str, str2, list, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<BaseData> component3() {
        return this.itemsList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpdateTime() {
        return this.updateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    public final RemoteDataSourceBean copy(String id, String code, List<? extends BaseData> itemsList, String createTime, String updateTime, String remark) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new RemoteDataSourceBean(id, code, itemsList, createTime, updateTime, remark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteDataSourceBean)) {
            return false;
        }
        RemoteDataSourceBean remoteDataSourceBean = (RemoteDataSourceBean) other;
        return Intrinsics.areEqual(this.id, remoteDataSourceBean.id) && Intrinsics.areEqual(this.code, remoteDataSourceBean.code) && Intrinsics.areEqual(this.itemsList, remoteDataSourceBean.itemsList) && Intrinsics.areEqual(this.createTime, remoteDataSourceBean.createTime) && Intrinsics.areEqual(this.updateTime, remoteDataSourceBean.updateTime) && Intrinsics.areEqual(this.remark, remoteDataSourceBean.remark);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getId() {
        return this.id;
    }

    public final List<BaseData> getItemsList() {
        return this.itemsList;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.code.hashCode()) * 31;
        List<BaseData> list = this.itemsList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.createTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.updateTime;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.remark;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "RemoteDataSourceBean(id=" + this.id + ", code=" + this.code + ", itemsList=" + this.itemsList + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ", remark=" + this.remark + ")";
    }
}
