package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyFavoriteListEmptySetting;", "Ljava/io/Serializable;", "emptyListIcon", "", "emptyListContent", "viewMoreButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmptyListIcon", "()Ljava/lang/String;", "getEmptyListContent", "getViewMoreButton", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyFavoriteListEmptySetting implements Serializable {
    private final String emptyListContent;
    private final String emptyListIcon;
    private final String viewMoreButton;

    public MyFavoriteListEmptySetting() {
        this(null, null, null, 7, null);
    }

    public MyFavoriteListEmptySetting(String str, String str2, String str3) {
        this.emptyListIcon = str;
        this.emptyListContent = str2;
        this.viewMoreButton = str3;
    }

    public /* synthetic */ MyFavoriteListEmptySetting(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ MyFavoriteListEmptySetting copy$default(MyFavoriteListEmptySetting myFavoriteListEmptySetting, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myFavoriteListEmptySetting.emptyListIcon;
        }
        if ((i & 2) != 0) {
            str2 = myFavoriteListEmptySetting.emptyListContent;
        }
        if ((i & 4) != 0) {
            str3 = myFavoriteListEmptySetting.viewMoreButton;
        }
        return myFavoriteListEmptySetting.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmptyListIcon() {
        return this.emptyListIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmptyListContent() {
        return this.emptyListContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getViewMoreButton() {
        return this.viewMoreButton;
    }

    public final MyFavoriteListEmptySetting copy(String emptyListIcon, String emptyListContent, String viewMoreButton) {
        return new MyFavoriteListEmptySetting(emptyListIcon, emptyListContent, viewMoreButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyFavoriteListEmptySetting)) {
            return false;
        }
        MyFavoriteListEmptySetting myFavoriteListEmptySetting = (MyFavoriteListEmptySetting) other;
        return Intrinsics.areEqual(this.emptyListIcon, myFavoriteListEmptySetting.emptyListIcon) && Intrinsics.areEqual(this.emptyListContent, myFavoriteListEmptySetting.emptyListContent) && Intrinsics.areEqual(this.viewMoreButton, myFavoriteListEmptySetting.viewMoreButton);
    }

    public final String getEmptyListContent() {
        return this.emptyListContent;
    }

    public final String getEmptyListIcon() {
        return this.emptyListIcon;
    }

    public final String getViewMoreButton() {
        return this.viewMoreButton;
    }

    public int hashCode() {
        String str = this.emptyListIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emptyListContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.viewMoreButton;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MyFavoriteListEmptySetting(emptyListIcon=" + this.emptyListIcon + ", emptyListContent=" + this.emptyListContent + ", viewMoreButton=" + this.viewMoreButton + ")";
    }
}
