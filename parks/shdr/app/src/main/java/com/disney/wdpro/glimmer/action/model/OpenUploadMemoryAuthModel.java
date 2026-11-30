package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/OpenUploadMemoryAuthModel;", "Lcom/disney/wdpro/glimmer/action/model/BaseModel;", "constellationId", "", "picUniqueId", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConstellationId", "()Ljava/lang/String;", "getPicUniqueId", "getUrl", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OpenUploadMemoryAuthModel extends BaseModel {
    private final String constellationId;
    private final String picUniqueId;
    private final String url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenUploadMemoryAuthModel(String constellationId, String picUniqueId, String url) {
        super(0, null, 3, null);
        Intrinsics.checkNotNullParameter(constellationId, "constellationId");
        Intrinsics.checkNotNullParameter(picUniqueId, "picUniqueId");
        Intrinsics.checkNotNullParameter(url, "url");
        this.constellationId = constellationId;
        this.picUniqueId = picUniqueId;
        this.url = url;
    }

    public static /* synthetic */ OpenUploadMemoryAuthModel copy$default(OpenUploadMemoryAuthModel openUploadMemoryAuthModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = openUploadMemoryAuthModel.constellationId;
        }
        if ((i & 2) != 0) {
            str2 = openUploadMemoryAuthModel.picUniqueId;
        }
        if ((i & 4) != 0) {
            str3 = openUploadMemoryAuthModel.url;
        }
        return openUploadMemoryAuthModel.copy(str, str2, str3);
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
    public final String getUrl() {
        return this.url;
    }

    public final OpenUploadMemoryAuthModel copy(String constellationId, String picUniqueId, String url) {
        Intrinsics.checkNotNullParameter(constellationId, "constellationId");
        Intrinsics.checkNotNullParameter(picUniqueId, "picUniqueId");
        Intrinsics.checkNotNullParameter(url, "url");
        return new OpenUploadMemoryAuthModel(constellationId, picUniqueId, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenUploadMemoryAuthModel)) {
            return false;
        }
        OpenUploadMemoryAuthModel openUploadMemoryAuthModel = (OpenUploadMemoryAuthModel) other;
        return Intrinsics.areEqual(this.constellationId, openUploadMemoryAuthModel.constellationId) && Intrinsics.areEqual(this.picUniqueId, openUploadMemoryAuthModel.picUniqueId) && Intrinsics.areEqual(this.url, openUploadMemoryAuthModel.url);
    }

    public final String getConstellationId() {
        return this.constellationId;
    }

    public final String getPicUniqueId() {
        return this.picUniqueId;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.constellationId.hashCode() * 31) + this.picUniqueId.hashCode()) * 31) + this.url.hashCode();
    }

    public String toString() {
        return "OpenUploadMemoryAuthModel(constellationId=" + this.constellationId + ", picUniqueId=" + this.picUniqueId + ", url=" + this.url + ")";
    }
}
