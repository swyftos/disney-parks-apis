package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/GetAccessTokenModel;", "", "businessCode", "", "goLoginPage", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getBusinessCode", "()Ljava/lang/String;", "setBusinessCode", "(Ljava/lang/String;)V", "getGoLoginPage", "()Ljava/lang/Boolean;", "setGoLoginPage", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/hybrid_framework/model/GetAccessTokenModel;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GetAccessTokenModel {
    private String businessCode;
    private Boolean goLoginPage;

    public GetAccessTokenModel(String businessCode, Boolean bool) {
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        this.businessCode = businessCode;
        this.goLoginPage = bool;
    }

    public /* synthetic */ GetAccessTokenModel(String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "API_GW" : str, bool);
    }

    public static /* synthetic */ GetAccessTokenModel copy$default(GetAccessTokenModel getAccessTokenModel, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getAccessTokenModel.businessCode;
        }
        if ((i & 2) != 0) {
            bool = getAccessTokenModel.goLoginPage;
        }
        return getAccessTokenModel.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBusinessCode() {
        return this.businessCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getGoLoginPage() {
        return this.goLoginPage;
    }

    public final GetAccessTokenModel copy(String businessCode, Boolean goLoginPage) {
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        return new GetAccessTokenModel(businessCode, goLoginPage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetAccessTokenModel)) {
            return false;
        }
        GetAccessTokenModel getAccessTokenModel = (GetAccessTokenModel) other;
        return Intrinsics.areEqual(this.businessCode, getAccessTokenModel.businessCode) && Intrinsics.areEqual(this.goLoginPage, getAccessTokenModel.goLoginPage);
    }

    public final String getBusinessCode() {
        return this.businessCode;
    }

    public final Boolean getGoLoginPage() {
        return this.goLoginPage;
    }

    public int hashCode() {
        int iHashCode = this.businessCode.hashCode() * 31;
        Boolean bool = this.goLoginPage;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final void setBusinessCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.businessCode = str;
    }

    public final void setGoLoginPage(Boolean bool) {
        this.goLoginPage = bool;
    }

    public String toString() {
        return "GetAccessTokenModel(businessCode=" + this.businessCode + ", goLoginPage=" + this.goLoginPage + ")";
    }
}
