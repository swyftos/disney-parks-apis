package com.disney.wdpro.smed_ui.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/smed_ui/model/LandingToSmedModel;", "Ljava/io/Serializable;", "pageName", "", "<init>", "(Ljava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LandingToSmedModel implements Serializable {
    private final String pageName;

    /* JADX WARN: Multi-variable type inference failed */
    public LandingToSmedModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LandingToSmedModel(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
    }

    public /* synthetic */ LandingToSmedModel(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ LandingToSmedModel copy$default(LandingToSmedModel landingToSmedModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = landingToSmedModel.pageName;
        }
        return landingToSmedModel.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    public final LandingToSmedModel copy(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new LandingToSmedModel(pageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LandingToSmedModel) && Intrinsics.areEqual(this.pageName, ((LandingToSmedModel) other).pageName);
    }

    public final String getPageName() {
        return this.pageName;
    }

    public int hashCode() {
        return this.pageName.hashCode();
    }

    public String toString() {
        return "LandingToSmedModel(pageName=" + this.pageName + ")";
    }
}
