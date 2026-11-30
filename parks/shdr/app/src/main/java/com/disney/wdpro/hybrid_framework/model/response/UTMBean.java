package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/UTMBean;", "", "contentPosition", "", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getContentPosition", "()Ljava/lang/String;", "getContentDescription", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UTMBean {

    @SerializedName("content_description")
    private final String contentDescription;

    @SerializedName("content_position")
    private final String contentPosition;

    public UTMBean(String contentPosition, String contentDescription) {
        Intrinsics.checkNotNullParameter(contentPosition, "contentPosition");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.contentPosition = contentPosition;
        this.contentDescription = contentDescription;
    }

    public static /* synthetic */ UTMBean copy$default(UTMBean uTMBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uTMBean.contentPosition;
        }
        if ((i & 2) != 0) {
            str2 = uTMBean.contentDescription;
        }
        return uTMBean.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentPosition() {
        return this.contentPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final UTMBean copy(String contentPosition, String contentDescription) {
        Intrinsics.checkNotNullParameter(contentPosition, "contentPosition");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new UTMBean(contentPosition, contentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UTMBean)) {
            return false;
        }
        UTMBean uTMBean = (UTMBean) other;
        return Intrinsics.areEqual(this.contentPosition, uTMBean.contentPosition) && Intrinsics.areEqual(this.contentDescription, uTMBean.contentDescription);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getContentPosition() {
        return this.contentPosition;
    }

    public int hashCode() {
        return (this.contentPosition.hashCode() * 31) + this.contentDescription.hashCode();
    }

    public String toString() {
        return "UTMBean(contentPosition=" + this.contentPosition + ", contentDescription=" + this.contentDescription + ")";
    }
}
