package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyFavoriteUnavailableSavedItem;", "Ljava/io/Serializable;", "unavailableItemIcon", "", "unavailableItemTitle", "unavailableItemDescription", "popUpCancel", "popUpDelete", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUnavailableItemIcon", "()Ljava/lang/String;", "getUnavailableItemTitle", "getUnavailableItemDescription", "getPopUpCancel", "getPopUpDelete", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyFavoriteUnavailableSavedItem implements Serializable {
    private final String popUpCancel;
    private final String popUpDelete;
    private final String unavailableItemDescription;
    private final String unavailableItemIcon;
    private final String unavailableItemTitle;

    public MyFavoriteUnavailableSavedItem() {
        this(null, null, null, null, null, 31, null);
    }

    public MyFavoriteUnavailableSavedItem(String str, String str2, String str3, String str4, String str5) {
        this.unavailableItemIcon = str;
        this.unavailableItemTitle = str2;
        this.unavailableItemDescription = str3;
        this.popUpCancel = str4;
        this.popUpDelete = str5;
    }

    public /* synthetic */ MyFavoriteUnavailableSavedItem(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ MyFavoriteUnavailableSavedItem copy$default(MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myFavoriteUnavailableSavedItem.unavailableItemIcon;
        }
        if ((i & 2) != 0) {
            str2 = myFavoriteUnavailableSavedItem.unavailableItemTitle;
        }
        if ((i & 4) != 0) {
            str3 = myFavoriteUnavailableSavedItem.unavailableItemDescription;
        }
        if ((i & 8) != 0) {
            str4 = myFavoriteUnavailableSavedItem.popUpCancel;
        }
        if ((i & 16) != 0) {
            str5 = myFavoriteUnavailableSavedItem.popUpDelete;
        }
        String str6 = str5;
        String str7 = str3;
        return myFavoriteUnavailableSavedItem.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnavailableItemIcon() {
        return this.unavailableItemIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnavailableItemTitle() {
        return this.unavailableItemTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUnavailableItemDescription() {
        return this.unavailableItemDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPopUpCancel() {
        return this.popUpCancel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPopUpDelete() {
        return this.popUpDelete;
    }

    public final MyFavoriteUnavailableSavedItem copy(String unavailableItemIcon, String unavailableItemTitle, String unavailableItemDescription, String popUpCancel, String popUpDelete) {
        return new MyFavoriteUnavailableSavedItem(unavailableItemIcon, unavailableItemTitle, unavailableItemDescription, popUpCancel, popUpDelete);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyFavoriteUnavailableSavedItem)) {
            return false;
        }
        MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem = (MyFavoriteUnavailableSavedItem) other;
        return Intrinsics.areEqual(this.unavailableItemIcon, myFavoriteUnavailableSavedItem.unavailableItemIcon) && Intrinsics.areEqual(this.unavailableItemTitle, myFavoriteUnavailableSavedItem.unavailableItemTitle) && Intrinsics.areEqual(this.unavailableItemDescription, myFavoriteUnavailableSavedItem.unavailableItemDescription) && Intrinsics.areEqual(this.popUpCancel, myFavoriteUnavailableSavedItem.popUpCancel) && Intrinsics.areEqual(this.popUpDelete, myFavoriteUnavailableSavedItem.popUpDelete);
    }

    public final String getPopUpCancel() {
        return this.popUpCancel;
    }

    public final String getPopUpDelete() {
        return this.popUpDelete;
    }

    public final String getUnavailableItemDescription() {
        return this.unavailableItemDescription;
    }

    public final String getUnavailableItemIcon() {
        return this.unavailableItemIcon;
    }

    public final String getUnavailableItemTitle() {
        return this.unavailableItemTitle;
    }

    public int hashCode() {
        String str = this.unavailableItemIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.unavailableItemTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unavailableItemDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.popUpCancel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.popUpDelete;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "MyFavoriteUnavailableSavedItem(unavailableItemIcon=" + this.unavailableItemIcon + ", unavailableItemTitle=" + this.unavailableItemTitle + ", unavailableItemDescription=" + this.unavailableItemDescription + ", popUpCancel=" + this.popUpCancel + ", popUpDelete=" + this.popUpDelete + ")";
    }
}
