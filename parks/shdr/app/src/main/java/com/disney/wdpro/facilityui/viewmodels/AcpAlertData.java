package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/AcpAlertData;", "", "title", "", "content", "isBlockRootAlert", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getContent", "()Z", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcpAlertData {
    private final String content;
    private final boolean isBlockRootAlert;
    private final String title;

    public AcpAlertData(String title, String content, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.title = title;
        this.content = content;
        this.isBlockRootAlert = z;
    }

    public static /* synthetic */ AcpAlertData copy$default(AcpAlertData acpAlertData, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = acpAlertData.title;
        }
        if ((i & 2) != 0) {
            str2 = acpAlertData.content;
        }
        if ((i & 4) != 0) {
            z = acpAlertData.isBlockRootAlert;
        }
        return acpAlertData.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsBlockRootAlert() {
        return this.isBlockRootAlert;
    }

    public final AcpAlertData copy(String title, String content, boolean isBlockRootAlert) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        return new AcpAlertData(title, content, isBlockRootAlert);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcpAlertData)) {
            return false;
        }
        AcpAlertData acpAlertData = (AcpAlertData) other;
        return Intrinsics.areEqual(this.title, acpAlertData.title) && Intrinsics.areEqual(this.content, acpAlertData.content) && this.isBlockRootAlert == acpAlertData.isBlockRootAlert;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.isBlockRootAlert);
    }

    public final boolean isBlockRootAlert() {
        return this.isBlockRootAlert;
    }

    public String toString() {
        return "AcpAlertData(title=" + this.title + ", content=" + this.content + ", isBlockRootAlert=" + this.isBlockRootAlert + ")";
    }
}
