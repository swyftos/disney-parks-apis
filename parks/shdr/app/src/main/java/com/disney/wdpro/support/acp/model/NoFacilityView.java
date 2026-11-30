package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/NoFacilityView;", "Ljava/io/Serializable;", "noFacilityTitle", "", "noFacilityImage", "chooseTemplate", "createCustomTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNoFacilityTitle", "()Ljava/lang/String;", "getNoFacilityImage", "getChooseTemplate", "getCreateCustomTemplate", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NoFacilityView implements Serializable {
    private final String chooseTemplate;
    private final String createCustomTemplate;
    private final String noFacilityImage;
    private final String noFacilityTitle;

    public NoFacilityView(String str, String str2, String str3, String str4) {
        this.noFacilityTitle = str;
        this.noFacilityImage = str2;
        this.chooseTemplate = str3;
        this.createCustomTemplate = str4;
    }

    public static /* synthetic */ NoFacilityView copy$default(NoFacilityView noFacilityView, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noFacilityView.noFacilityTitle;
        }
        if ((i & 2) != 0) {
            str2 = noFacilityView.noFacilityImage;
        }
        if ((i & 4) != 0) {
            str3 = noFacilityView.chooseTemplate;
        }
        if ((i & 8) != 0) {
            str4 = noFacilityView.createCustomTemplate;
        }
        return noFacilityView.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNoFacilityTitle() {
        return this.noFacilityTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNoFacilityImage() {
        return this.noFacilityImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChooseTemplate() {
        return this.chooseTemplate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreateCustomTemplate() {
        return this.createCustomTemplate;
    }

    public final NoFacilityView copy(String noFacilityTitle, String noFacilityImage, String chooseTemplate, String createCustomTemplate) {
        return new NoFacilityView(noFacilityTitle, noFacilityImage, chooseTemplate, createCustomTemplate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoFacilityView)) {
            return false;
        }
        NoFacilityView noFacilityView = (NoFacilityView) other;
        return Intrinsics.areEqual(this.noFacilityTitle, noFacilityView.noFacilityTitle) && Intrinsics.areEqual(this.noFacilityImage, noFacilityView.noFacilityImage) && Intrinsics.areEqual(this.chooseTemplate, noFacilityView.chooseTemplate) && Intrinsics.areEqual(this.createCustomTemplate, noFacilityView.createCustomTemplate);
    }

    public final String getChooseTemplate() {
        return this.chooseTemplate;
    }

    public final String getCreateCustomTemplate() {
        return this.createCustomTemplate;
    }

    public final String getNoFacilityImage() {
        return this.noFacilityImage;
    }

    public final String getNoFacilityTitle() {
        return this.noFacilityTitle;
    }

    public int hashCode() {
        String str = this.noFacilityTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.noFacilityImage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chooseTemplate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.createCustomTemplate;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "NoFacilityView(noFacilityTitle=" + this.noFacilityTitle + ", noFacilityImage=" + this.noFacilityImage + ", chooseTemplate=" + this.chooseTemplate + ", createCustomTemplate=" + this.createCustomTemplate + ")";
    }
}
