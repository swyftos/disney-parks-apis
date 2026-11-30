package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0092\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\nHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00068"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyFavourite;", "Ljava/io/Serializable;", "toggleOn", "", "collectSuccess", "Lcom/disney/wdpro/support/acp/model/CollectBean;", "collectFail", "unCollectSuccess", "unCollectFail", "collectContentonMap", "", "unCollectContentonMap", "myFavouriteListEmpty", "Lcom/disney/wdpro/support/acp/model/MyFavoriteListEmptySetting;", "myFavourite", "delete", "unavailableSavedItem", "Lcom/disney/wdpro/support/acp/model/MyFavoriteUnavailableSavedItem;", "<init>", "(Ljava/lang/Boolean;Lcom/disney/wdpro/support/acp/model/CollectBean;Lcom/disney/wdpro/support/acp/model/CollectBean;Lcom/disney/wdpro/support/acp/model/CollectBean;Lcom/disney/wdpro/support/acp/model/CollectBean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/MyFavoriteListEmptySetting;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/MyFavoriteUnavailableSavedItem;)V", "getToggleOn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCollectSuccess", "()Lcom/disney/wdpro/support/acp/model/CollectBean;", "getCollectFail", "getUnCollectSuccess", "getUnCollectFail", "getCollectContentonMap", "()Ljava/lang/String;", "getUnCollectContentonMap", "getMyFavouriteListEmpty", "()Lcom/disney/wdpro/support/acp/model/MyFavoriteListEmptySetting;", "getMyFavourite", "getDelete", "getUnavailableSavedItem", "()Lcom/disney/wdpro/support/acp/model/MyFavoriteUnavailableSavedItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", UIProperty.action_type_copy, "(Ljava/lang/Boolean;Lcom/disney/wdpro/support/acp/model/CollectBean;Lcom/disney/wdpro/support/acp/model/CollectBean;Lcom/disney/wdpro/support/acp/model/CollectBean;Lcom/disney/wdpro/support/acp/model/CollectBean;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/MyFavoriteListEmptySetting;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/MyFavoriteUnavailableSavedItem;)Lcom/disney/wdpro/support/acp/model/MyFavourite;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyFavourite implements Serializable {
    private final String collectContentonMap;
    private final CollectBean collectFail;
    private final CollectBean collectSuccess;
    private final String delete;
    private final String myFavourite;
    private final MyFavoriteListEmptySetting myFavouriteListEmpty;
    private final Boolean toggleOn;
    private final String unCollectContentonMap;
    private final CollectBean unCollectFail;
    private final CollectBean unCollectSuccess;
    private final MyFavoriteUnavailableSavedItem unavailableSavedItem;

    public MyFavourite() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public MyFavourite(Boolean bool, CollectBean collectBean, CollectBean collectBean2, CollectBean collectBean3, CollectBean collectBean4, String str, String str2, MyFavoriteListEmptySetting myFavoriteListEmptySetting, String str3, String str4, MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem) {
        this.toggleOn = bool;
        this.collectSuccess = collectBean;
        this.collectFail = collectBean2;
        this.unCollectSuccess = collectBean3;
        this.unCollectFail = collectBean4;
        this.collectContentonMap = str;
        this.unCollectContentonMap = str2;
        this.myFavouriteListEmpty = myFavoriteListEmptySetting;
        this.myFavourite = str3;
        this.delete = str4;
        this.unavailableSavedItem = myFavoriteUnavailableSavedItem;
    }

    public /* synthetic */ MyFavourite(Boolean bool, CollectBean collectBean, CollectBean collectBean2, CollectBean collectBean3, CollectBean collectBean4, String str, String str2, MyFavoriteListEmptySetting myFavoriteListEmptySetting, String str3, String str4, MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : collectBean, (i & 4) != 0 ? null : collectBean2, (i & 8) != 0 ? null : collectBean3, (i & 16) != 0 ? null : collectBean4, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : myFavoriteListEmptySetting, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : myFavoriteUnavailableSavedItem);
    }

    public static /* synthetic */ MyFavourite copy$default(MyFavourite myFavourite, Boolean bool, CollectBean collectBean, CollectBean collectBean2, CollectBean collectBean3, CollectBean collectBean4, String str, String str2, MyFavoriteListEmptySetting myFavoriteListEmptySetting, String str3, String str4, MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = myFavourite.toggleOn;
        }
        if ((i & 2) != 0) {
            collectBean = myFavourite.collectSuccess;
        }
        if ((i & 4) != 0) {
            collectBean2 = myFavourite.collectFail;
        }
        if ((i & 8) != 0) {
            collectBean3 = myFavourite.unCollectSuccess;
        }
        if ((i & 16) != 0) {
            collectBean4 = myFavourite.unCollectFail;
        }
        if ((i & 32) != 0) {
            str = myFavourite.collectContentonMap;
        }
        if ((i & 64) != 0) {
            str2 = myFavourite.unCollectContentonMap;
        }
        if ((i & 128) != 0) {
            myFavoriteListEmptySetting = myFavourite.myFavouriteListEmpty;
        }
        if ((i & 256) != 0) {
            str3 = myFavourite.myFavourite;
        }
        if ((i & 512) != 0) {
            str4 = myFavourite.delete;
        }
        if ((i & 1024) != 0) {
            myFavoriteUnavailableSavedItem = myFavourite.unavailableSavedItem;
        }
        String str5 = str4;
        MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem2 = myFavoriteUnavailableSavedItem;
        MyFavoriteListEmptySetting myFavoriteListEmptySetting2 = myFavoriteListEmptySetting;
        String str6 = str3;
        String str7 = str;
        String str8 = str2;
        CollectBean collectBean5 = collectBean4;
        CollectBean collectBean6 = collectBean2;
        return myFavourite.copy(bool, collectBean, collectBean6, collectBean3, collectBean5, str7, str8, myFavoriteListEmptySetting2, str6, str5, myFavoriteUnavailableSavedItem2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getToggleOn() {
        return this.toggleOn;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDelete() {
        return this.delete;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MyFavoriteUnavailableSavedItem getUnavailableSavedItem() {
        return this.unavailableSavedItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CollectBean getCollectSuccess() {
        return this.collectSuccess;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CollectBean getCollectFail() {
        return this.collectFail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CollectBean getUnCollectSuccess() {
        return this.unCollectSuccess;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CollectBean getUnCollectFail() {
        return this.unCollectFail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCollectContentonMap() {
        return this.collectContentonMap;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUnCollectContentonMap() {
        return this.unCollectContentonMap;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MyFavoriteListEmptySetting getMyFavouriteListEmpty() {
        return this.myFavouriteListEmpty;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMyFavourite() {
        return this.myFavourite;
    }

    public final MyFavourite copy(Boolean toggleOn, CollectBean collectSuccess, CollectBean collectFail, CollectBean unCollectSuccess, CollectBean unCollectFail, String collectContentonMap, String unCollectContentonMap, MyFavoriteListEmptySetting myFavouriteListEmpty, String myFavourite, String delete, MyFavoriteUnavailableSavedItem unavailableSavedItem) {
        return new MyFavourite(toggleOn, collectSuccess, collectFail, unCollectSuccess, unCollectFail, collectContentonMap, unCollectContentonMap, myFavouriteListEmpty, myFavourite, delete, unavailableSavedItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyFavourite)) {
            return false;
        }
        MyFavourite myFavourite = (MyFavourite) other;
        return Intrinsics.areEqual(this.toggleOn, myFavourite.toggleOn) && Intrinsics.areEqual(this.collectSuccess, myFavourite.collectSuccess) && Intrinsics.areEqual(this.collectFail, myFavourite.collectFail) && Intrinsics.areEqual(this.unCollectSuccess, myFavourite.unCollectSuccess) && Intrinsics.areEqual(this.unCollectFail, myFavourite.unCollectFail) && Intrinsics.areEqual(this.collectContentonMap, myFavourite.collectContentonMap) && Intrinsics.areEqual(this.unCollectContentonMap, myFavourite.unCollectContentonMap) && Intrinsics.areEqual(this.myFavouriteListEmpty, myFavourite.myFavouriteListEmpty) && Intrinsics.areEqual(this.myFavourite, myFavourite.myFavourite) && Intrinsics.areEqual(this.delete, myFavourite.delete) && Intrinsics.areEqual(this.unavailableSavedItem, myFavourite.unavailableSavedItem);
    }

    public final String getCollectContentonMap() {
        return this.collectContentonMap;
    }

    public final CollectBean getCollectFail() {
        return this.collectFail;
    }

    public final CollectBean getCollectSuccess() {
        return this.collectSuccess;
    }

    public final String getDelete() {
        return this.delete;
    }

    public final String getMyFavourite() {
        return this.myFavourite;
    }

    public final MyFavoriteListEmptySetting getMyFavouriteListEmpty() {
        return this.myFavouriteListEmpty;
    }

    public final Boolean getToggleOn() {
        return this.toggleOn;
    }

    public final String getUnCollectContentonMap() {
        return this.unCollectContentonMap;
    }

    public final CollectBean getUnCollectFail() {
        return this.unCollectFail;
    }

    public final CollectBean getUnCollectSuccess() {
        return this.unCollectSuccess;
    }

    public final MyFavoriteUnavailableSavedItem getUnavailableSavedItem() {
        return this.unavailableSavedItem;
    }

    public int hashCode() {
        Boolean bool = this.toggleOn;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        CollectBean collectBean = this.collectSuccess;
        int iHashCode2 = (iHashCode + (collectBean == null ? 0 : collectBean.hashCode())) * 31;
        CollectBean collectBean2 = this.collectFail;
        int iHashCode3 = (iHashCode2 + (collectBean2 == null ? 0 : collectBean2.hashCode())) * 31;
        CollectBean collectBean3 = this.unCollectSuccess;
        int iHashCode4 = (iHashCode3 + (collectBean3 == null ? 0 : collectBean3.hashCode())) * 31;
        CollectBean collectBean4 = this.unCollectFail;
        int iHashCode5 = (iHashCode4 + (collectBean4 == null ? 0 : collectBean4.hashCode())) * 31;
        String str = this.collectContentonMap;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.unCollectContentonMap;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MyFavoriteListEmptySetting myFavoriteListEmptySetting = this.myFavouriteListEmpty;
        int iHashCode8 = (iHashCode7 + (myFavoriteListEmptySetting == null ? 0 : myFavoriteListEmptySetting.hashCode())) * 31;
        String str3 = this.myFavourite;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.delete;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MyFavoriteUnavailableSavedItem myFavoriteUnavailableSavedItem = this.unavailableSavedItem;
        return iHashCode10 + (myFavoriteUnavailableSavedItem != null ? myFavoriteUnavailableSavedItem.hashCode() : 0);
    }

    public String toString() {
        return "MyFavourite(toggleOn=" + this.toggleOn + ", collectSuccess=" + this.collectSuccess + ", collectFail=" + this.collectFail + ", unCollectSuccess=" + this.unCollectSuccess + ", unCollectFail=" + this.unCollectFail + ", collectContentonMap=" + this.collectContentonMap + ", unCollectContentonMap=" + this.unCollectContentonMap + ", myFavouriteListEmpty=" + this.myFavouriteListEmpty + ", myFavourite=" + this.myFavourite + ", delete=" + this.delete + ", unavailableSavedItem=" + this.unavailableSavedItem + ")";
    }
}
