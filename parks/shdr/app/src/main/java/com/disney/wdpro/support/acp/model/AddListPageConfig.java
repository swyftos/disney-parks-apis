package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/support/acp/model/AddListPageConfig;", "Ljava/io/Serializable;", "itemCountLimit", "", "myPlanAddListPageName", "", "addBtnCopy", "addBtnEditCopy", "addedSuccessfullyToast", "itemAlreadyExistsToast", "addLimitToast", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItemCountLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMyPlanAddListPageName", "()Ljava/lang/String;", "getAddBtnCopy", "getAddBtnEditCopy", "getAddedSuccessfullyToast", "getItemAlreadyExistsToast", "getAddLimitToast", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/acp/model/AddListPageConfig;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AddListPageConfig implements Serializable {
    private final String addBtnCopy;
    private final String addBtnEditCopy;
    private final String addLimitToast;
    private final String addedSuccessfullyToast;
    private final String itemAlreadyExistsToast;
    private final Integer itemCountLimit;
    private final String myPlanAddListPageName;

    public AddListPageConfig(Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        this.itemCountLimit = num;
        this.myPlanAddListPageName = str;
        this.addBtnCopy = str2;
        this.addBtnEditCopy = str3;
        this.addedSuccessfullyToast = str4;
        this.itemAlreadyExistsToast = str5;
        this.addLimitToast = str6;
    }

    public /* synthetic */ AddListPageConfig(Integer num, String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6);
    }

    public static /* synthetic */ AddListPageConfig copy$default(AddListPageConfig addListPageConfig, Integer num, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            num = addListPageConfig.itemCountLimit;
        }
        if ((i & 2) != 0) {
            str = addListPageConfig.myPlanAddListPageName;
        }
        if ((i & 4) != 0) {
            str2 = addListPageConfig.addBtnCopy;
        }
        if ((i & 8) != 0) {
            str3 = addListPageConfig.addBtnEditCopy;
        }
        if ((i & 16) != 0) {
            str4 = addListPageConfig.addedSuccessfullyToast;
        }
        if ((i & 32) != 0) {
            str5 = addListPageConfig.itemAlreadyExistsToast;
        }
        if ((i & 64) != 0) {
            str6 = addListPageConfig.addLimitToast;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return addListPageConfig.copy(num, str, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getItemCountLimit() {
        return this.itemCountLimit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMyPlanAddListPageName() {
        return this.myPlanAddListPageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddBtnCopy() {
        return this.addBtnCopy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddBtnEditCopy() {
        return this.addBtnEditCopy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddedSuccessfullyToast() {
        return this.addedSuccessfullyToast;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemAlreadyExistsToast() {
        return this.itemAlreadyExistsToast;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAddLimitToast() {
        return this.addLimitToast;
    }

    public final AddListPageConfig copy(Integer itemCountLimit, String myPlanAddListPageName, String addBtnCopy, String addBtnEditCopy, String addedSuccessfullyToast, String itemAlreadyExistsToast, String addLimitToast) {
        return new AddListPageConfig(itemCountLimit, myPlanAddListPageName, addBtnCopy, addBtnEditCopy, addedSuccessfullyToast, itemAlreadyExistsToast, addLimitToast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddListPageConfig)) {
            return false;
        }
        AddListPageConfig addListPageConfig = (AddListPageConfig) other;
        return Intrinsics.areEqual(this.itemCountLimit, addListPageConfig.itemCountLimit) && Intrinsics.areEqual(this.myPlanAddListPageName, addListPageConfig.myPlanAddListPageName) && Intrinsics.areEqual(this.addBtnCopy, addListPageConfig.addBtnCopy) && Intrinsics.areEqual(this.addBtnEditCopy, addListPageConfig.addBtnEditCopy) && Intrinsics.areEqual(this.addedSuccessfullyToast, addListPageConfig.addedSuccessfullyToast) && Intrinsics.areEqual(this.itemAlreadyExistsToast, addListPageConfig.itemAlreadyExistsToast) && Intrinsics.areEqual(this.addLimitToast, addListPageConfig.addLimitToast);
    }

    public final String getAddBtnCopy() {
        return this.addBtnCopy;
    }

    public final String getAddBtnEditCopy() {
        return this.addBtnEditCopy;
    }

    public final String getAddLimitToast() {
        return this.addLimitToast;
    }

    public final String getAddedSuccessfullyToast() {
        return this.addedSuccessfullyToast;
    }

    public final String getItemAlreadyExistsToast() {
        return this.itemAlreadyExistsToast;
    }

    public final Integer getItemCountLimit() {
        return this.itemCountLimit;
    }

    public final String getMyPlanAddListPageName() {
        return this.myPlanAddListPageName;
    }

    public int hashCode() {
        Integer num = this.itemCountLimit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.myPlanAddListPageName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.addBtnCopy;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addBtnEditCopy;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addedSuccessfullyToast;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemAlreadyExistsToast;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.addLimitToast;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "AddListPageConfig(itemCountLimit=" + this.itemCountLimit + ", myPlanAddListPageName=" + this.myPlanAddListPageName + ", addBtnCopy=" + this.addBtnCopy + ", addBtnEditCopy=" + this.addBtnEditCopy + ", addedSuccessfullyToast=" + this.addedSuccessfullyToast + ", itemAlreadyExistsToast=" + this.itemAlreadyExistsToast + ", addLimitToast=" + this.addLimitToast + ")";
    }
}
