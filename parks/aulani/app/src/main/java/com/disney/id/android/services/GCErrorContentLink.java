package com.disney.id.android.services;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GCResponse.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/services/GCErrorContentLink;", "", "href", "", "label", "start", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getHref", "()Ljava/lang/String;", "setHref", "(Ljava/lang/String;)V", "getLabel", "setLabel", "getStart", "()Ljava/lang/Integer;", "setStart", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/disney/id/android/services/GCErrorContentLink;", "equals", "", "other", "hashCode", "toString", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class GCErrorContentLink {
    private String href;
    private String label;
    private Integer start;

    public static /* synthetic */ GCErrorContentLink copy$default(GCErrorContentLink gCErrorContentLink, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gCErrorContentLink.href;
        }
        if ((i & 2) != 0) {
            str2 = gCErrorContentLink.label;
        }
        if ((i & 4) != 0) {
            num = gCErrorContentLink.start;
        }
        return gCErrorContentLink.copy(str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHref() {
        return this.href;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStart() {
        return this.start;
    }

    public final GCErrorContentLink copy(String href, String label, Integer start) {
        return new GCErrorContentLink(href, label, start);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GCErrorContentLink)) {
            return false;
        }
        GCErrorContentLink gCErrorContentLink = (GCErrorContentLink) other;
        return Intrinsics.areEqual(this.href, gCErrorContentLink.href) && Intrinsics.areEqual(this.label, gCErrorContentLink.label) && Intrinsics.areEqual(this.start, gCErrorContentLink.start);
    }

    public int hashCode() {
        String str = this.href;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.start;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "GCErrorContentLink(href=" + this.href + ", label=" + this.label + ", start=" + this.start + ")";
    }

    public GCErrorContentLink(String str, String str2, Integer num) {
        this.href = str;
        this.label = str2;
        this.start = num;
    }

    public final String getHref() {
        return this.href;
    }

    public final void setHref(String str) {
        this.href = str;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final void setStart(Integer num) {
        this.start = num;
    }
}
