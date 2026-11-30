package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacialActivatedFailedContent;", "Ljava/io/Serializable;", "firstTitle", "", "firstDescription", "secondTitle", "secondDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFirstTitle", "()Ljava/lang/String;", "getFirstDescription", "getSecondTitle", "getSecondDescription", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialActivatedFailedContent implements Serializable {
    private final String firstDescription;
    private final String firstTitle;
    private final String secondDescription;
    private final String secondTitle;

    public FacialActivatedFailedContent(String firstTitle, String firstDescription, String secondTitle, String secondDescription) {
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(firstDescription, "firstDescription");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(secondDescription, "secondDescription");
        this.firstTitle = firstTitle;
        this.firstDescription = firstDescription;
        this.secondTitle = secondTitle;
        this.secondDescription = secondDescription;
    }

    public static /* synthetic */ FacialActivatedFailedContent copy$default(FacialActivatedFailedContent facialActivatedFailedContent, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facialActivatedFailedContent.firstTitle;
        }
        if ((i & 2) != 0) {
            str2 = facialActivatedFailedContent.firstDescription;
        }
        if ((i & 4) != 0) {
            str3 = facialActivatedFailedContent.secondTitle;
        }
        if ((i & 8) != 0) {
            str4 = facialActivatedFailedContent.secondDescription;
        }
        return facialActivatedFailedContent.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstTitle() {
        return this.firstTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstDescription() {
        return this.firstDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecondTitle() {
        return this.secondTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecondDescription() {
        return this.secondDescription;
    }

    public final FacialActivatedFailedContent copy(String firstTitle, String firstDescription, String secondTitle, String secondDescription) {
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(firstDescription, "firstDescription");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(secondDescription, "secondDescription");
        return new FacialActivatedFailedContent(firstTitle, firstDescription, secondTitle, secondDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialActivatedFailedContent)) {
            return false;
        }
        FacialActivatedFailedContent facialActivatedFailedContent = (FacialActivatedFailedContent) other;
        return Intrinsics.areEqual(this.firstTitle, facialActivatedFailedContent.firstTitle) && Intrinsics.areEqual(this.firstDescription, facialActivatedFailedContent.firstDescription) && Intrinsics.areEqual(this.secondTitle, facialActivatedFailedContent.secondTitle) && Intrinsics.areEqual(this.secondDescription, facialActivatedFailedContent.secondDescription);
    }

    public final String getFirstDescription() {
        return this.firstDescription;
    }

    public final String getFirstTitle() {
        return this.firstTitle;
    }

    public final String getSecondDescription() {
        return this.secondDescription;
    }

    public final String getSecondTitle() {
        return this.secondTitle;
    }

    public int hashCode() {
        return (((((this.firstTitle.hashCode() * 31) + this.firstDescription.hashCode()) * 31) + this.secondTitle.hashCode()) * 31) + this.secondDescription.hashCode();
    }

    public String toString() {
        return "FacialActivatedFailedContent(firstTitle=" + this.firstTitle + ", firstDescription=" + this.firstDescription + ", secondTitle=" + this.secondTitle + ", secondDescription=" + this.secondDescription + ")";
    }
}
