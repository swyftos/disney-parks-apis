package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.eac.CertificateBody;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MenuMore;", "Ljava/io/Serializable;", "historyPlan", "", "onlyShowPurchaseItems", "onlyShowPurchaseItemsToast", "editPlan", "showAllItemsToast", "showAllItems", "showAllBtnText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHistoryPlan", "()Ljava/lang/String;", "getOnlyShowPurchaseItems", "getOnlyShowPurchaseItemsToast", "getEditPlan", "getShowAllItemsToast", "getShowAllItems", "getShowAllBtnText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MenuMore implements Serializable {
    private final String editPlan;
    private final String historyPlan;
    private final String onlyShowPurchaseItems;
    private final String onlyShowPurchaseItemsToast;
    private final String showAllBtnText;
    private final String showAllItems;
    private final String showAllItemsToast;

    public MenuMore() {
        this(null, null, null, null, null, null, null, CertificateBody.profileType, null);
    }

    public MenuMore(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.historyPlan = str;
        this.onlyShowPurchaseItems = str2;
        this.onlyShowPurchaseItemsToast = str3;
        this.editPlan = str4;
        this.showAllItemsToast = str5;
        this.showAllItems = str6;
        this.showAllBtnText = str7;
    }

    public /* synthetic */ MenuMore(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7);
    }

    public static /* synthetic */ MenuMore copy$default(MenuMore menuMore, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = menuMore.historyPlan;
        }
        if ((i & 2) != 0) {
            str2 = menuMore.onlyShowPurchaseItems;
        }
        if ((i & 4) != 0) {
            str3 = menuMore.onlyShowPurchaseItemsToast;
        }
        if ((i & 8) != 0) {
            str4 = menuMore.editPlan;
        }
        if ((i & 16) != 0) {
            str5 = menuMore.showAllItemsToast;
        }
        if ((i & 32) != 0) {
            str6 = menuMore.showAllItems;
        }
        if ((i & 64) != 0) {
            str7 = menuMore.showAllBtnText;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return menuMore.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHistoryPlan() {
        return this.historyPlan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOnlyShowPurchaseItems() {
        return this.onlyShowPurchaseItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOnlyShowPurchaseItemsToast() {
        return this.onlyShowPurchaseItemsToast;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEditPlan() {
        return this.editPlan;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowAllItemsToast() {
        return this.showAllItemsToast;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getShowAllItems() {
        return this.showAllItems;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getShowAllBtnText() {
        return this.showAllBtnText;
    }

    public final MenuMore copy(String historyPlan, String onlyShowPurchaseItems, String onlyShowPurchaseItemsToast, String editPlan, String showAllItemsToast, String showAllItems, String showAllBtnText) {
        return new MenuMore(historyPlan, onlyShowPurchaseItems, onlyShowPurchaseItemsToast, editPlan, showAllItemsToast, showAllItems, showAllBtnText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuMore)) {
            return false;
        }
        MenuMore menuMore = (MenuMore) other;
        return Intrinsics.areEqual(this.historyPlan, menuMore.historyPlan) && Intrinsics.areEqual(this.onlyShowPurchaseItems, menuMore.onlyShowPurchaseItems) && Intrinsics.areEqual(this.onlyShowPurchaseItemsToast, menuMore.onlyShowPurchaseItemsToast) && Intrinsics.areEqual(this.editPlan, menuMore.editPlan) && Intrinsics.areEqual(this.showAllItemsToast, menuMore.showAllItemsToast) && Intrinsics.areEqual(this.showAllItems, menuMore.showAllItems) && Intrinsics.areEqual(this.showAllBtnText, menuMore.showAllBtnText);
    }

    public final String getEditPlan() {
        return this.editPlan;
    }

    public final String getHistoryPlan() {
        return this.historyPlan;
    }

    public final String getOnlyShowPurchaseItems() {
        return this.onlyShowPurchaseItems;
    }

    public final String getOnlyShowPurchaseItemsToast() {
        return this.onlyShowPurchaseItemsToast;
    }

    public final String getShowAllBtnText() {
        return this.showAllBtnText;
    }

    public final String getShowAllItems() {
        return this.showAllItems;
    }

    public final String getShowAllItemsToast() {
        return this.showAllItemsToast;
    }

    public int hashCode() {
        String str = this.historyPlan;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.onlyShowPurchaseItems;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.onlyShowPurchaseItemsToast;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.editPlan;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.showAllItemsToast;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.showAllItems;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.showAllBtnText;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "MenuMore(historyPlan=" + this.historyPlan + ", onlyShowPurchaseItems=" + this.onlyShowPurchaseItems + ", onlyShowPurchaseItemsToast=" + this.onlyShowPurchaseItemsToast + ", editPlan=" + this.editPlan + ", showAllItemsToast=" + this.showAllItemsToast + ", showAllItems=" + this.showAllItems + ", showAllBtnText=" + this.showAllBtnText + ")";
    }
}
