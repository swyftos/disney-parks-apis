package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ.\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/OpenUploadMemoryAuthResultData;", "", "constellationId", "", "picUniqueId", "isAuthorize", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getConstellationId", "()Ljava/lang/String;", "setConstellationId", "(Ljava/lang/String;)V", "getPicUniqueId", "setPicUniqueId", "()Ljava/lang/Boolean;", "setAuthorize", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/glimmer/action/model/OpenUploadMemoryAuthResultData;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OpenUploadMemoryAuthResultData {
    private String constellationId;
    private Boolean isAuthorize;
    private String picUniqueId;

    public OpenUploadMemoryAuthResultData(String constellationId, String picUniqueId, Boolean bool) {
        Intrinsics.checkNotNullParameter(constellationId, "constellationId");
        Intrinsics.checkNotNullParameter(picUniqueId, "picUniqueId");
        this.constellationId = constellationId;
        this.picUniqueId = picUniqueId;
        this.isAuthorize = bool;
    }

    public /* synthetic */ OpenUploadMemoryAuthResultData(String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ OpenUploadMemoryAuthResultData copy$default(OpenUploadMemoryAuthResultData openUploadMemoryAuthResultData, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = openUploadMemoryAuthResultData.constellationId;
        }
        if ((i & 2) != 0) {
            str2 = openUploadMemoryAuthResultData.picUniqueId;
        }
        if ((i & 4) != 0) {
            bool = openUploadMemoryAuthResultData.isAuthorize;
        }
        return openUploadMemoryAuthResultData.copy(str, str2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConstellationId() {
        return this.constellationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPicUniqueId() {
        return this.picUniqueId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsAuthorize() {
        return this.isAuthorize;
    }

    public final OpenUploadMemoryAuthResultData copy(String constellationId, String picUniqueId, Boolean isAuthorize) {
        Intrinsics.checkNotNullParameter(constellationId, "constellationId");
        Intrinsics.checkNotNullParameter(picUniqueId, "picUniqueId");
        return new OpenUploadMemoryAuthResultData(constellationId, picUniqueId, isAuthorize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenUploadMemoryAuthResultData)) {
            return false;
        }
        OpenUploadMemoryAuthResultData openUploadMemoryAuthResultData = (OpenUploadMemoryAuthResultData) other;
        return Intrinsics.areEqual(this.constellationId, openUploadMemoryAuthResultData.constellationId) && Intrinsics.areEqual(this.picUniqueId, openUploadMemoryAuthResultData.picUniqueId) && Intrinsics.areEqual(this.isAuthorize, openUploadMemoryAuthResultData.isAuthorize);
    }

    public final String getConstellationId() {
        return this.constellationId;
    }

    public final String getPicUniqueId() {
        return this.picUniqueId;
    }

    public int hashCode() {
        int iHashCode = ((this.constellationId.hashCode() * 31) + this.picUniqueId.hashCode()) * 31;
        Boolean bool = this.isAuthorize;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isAuthorize() {
        return this.isAuthorize;
    }

    public final void setAuthorize(Boolean bool) {
        this.isAuthorize = bool;
    }

    public final void setConstellationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.constellationId = str;
    }

    public final void setPicUniqueId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.picUniqueId = str;
    }

    public String toString() {
        return "OpenUploadMemoryAuthResultData(constellationId=" + this.constellationId + ", picUniqueId=" + this.picUniqueId + ", isAuthorize=" + this.isAuthorize + ")";
    }
}
