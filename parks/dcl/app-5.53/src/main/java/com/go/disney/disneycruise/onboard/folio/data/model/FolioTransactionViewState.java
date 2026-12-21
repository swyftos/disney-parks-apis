package com.go.disney.disneycruise.onboard.folio.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolioTransactionViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010C\u001a\u00020\u000fHÆ\u0003J\t\u0010D\u001a\u00020\u000fHÆ\u0003J\t\u0010E\u001a\u00020\u000fHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J·\u0001\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010I\u001a\u00020\u000f2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u00100\"\u0004\b1\u00102R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u00100\"\u0004\b3\u00102R\u001a\u0010\u0011\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u00100\"\u0004\b4\u00102R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0019R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0017\"\u0004\b8\u0010\u0019¨\u0006N"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "", "titleText", "", "transactionDate", "Ljava/util/Date;", "transactionTime", "amountText", "amountTextContentDescription", "transactionType", "addTipCtaText", "viewDetailsCtaText", "addTipCtaActionData", "viewDetailsCtaActionData", "isAddTipCtaVisible", "", "isViewDetailsCtaVisible", "isTransactionDividerVisible", "addTipCtaContentDescription", "viewDetailsCtaContentDescription", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;ZZZLjava/lang/String;Ljava/lang/String;)V", "getTitleText", "()Ljava/lang/String;", "setTitleText", "(Ljava/lang/String;)V", "getTransactionDate", "()Ljava/util/Date;", "setTransactionDate", "(Ljava/util/Date;)V", "getTransactionTime", "setTransactionTime", "getAmountText", "setAmountText", "getAmountTextContentDescription", "setAmountTextContentDescription", "getTransactionType", "setTransactionType", "getAddTipCtaText", "setAddTipCtaText", "getViewDetailsCtaText", "setViewDetailsCtaText", "getAddTipCtaActionData", "()Ljava/lang/Object;", "setAddTipCtaActionData", "(Ljava/lang/Object;)V", "getViewDetailsCtaActionData", "setViewDetailsCtaActionData", "()Z", "setAddTipCtaVisible", "(Z)V", "setViewDetailsCtaVisible", "setTransactionDividerVisible", "getAddTipCtaContentDescription", "setAddTipCtaContentDescription", "getViewDetailsCtaContentDescription", "setViewDetailsCtaContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FolioTransactionViewState {
    private Object addTipCtaActionData;
    private String addTipCtaContentDescription;
    private String addTipCtaText;
    private String amountText;
    private String amountTextContentDescription;
    private boolean isAddTipCtaVisible;
    private boolean isTransactionDividerVisible;
    private boolean isViewDetailsCtaVisible;
    private String titleText;
    private Date transactionDate;
    private Date transactionTime;
    private String transactionType;
    private Object viewDetailsCtaActionData;
    private String viewDetailsCtaContentDescription;
    private String viewDetailsCtaText;

    public FolioTransactionViewState() {
        this(null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Object getViewDetailsCtaActionData() {
        return this.viewDetailsCtaActionData;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsAddTipCtaVisible() {
        return this.isAddTipCtaVisible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsViewDetailsCtaVisible() {
        return this.isViewDetailsCtaVisible;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsTransactionDividerVisible() {
        return this.isTransactionDividerVisible;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAddTipCtaContentDescription() {
        return this.addTipCtaContentDescription;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getViewDetailsCtaContentDescription() {
        return this.viewDetailsCtaContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getTransactionDate() {
        return this.transactionDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getTransactionTime() {
        return this.transactionTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmountText() {
        return this.amountText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmountTextContentDescription() {
        return this.amountTextContentDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTransactionType() {
        return this.transactionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAddTipCtaText() {
        return this.addTipCtaText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getViewDetailsCtaText() {
        return this.viewDetailsCtaText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Object getAddTipCtaActionData() {
        return this.addTipCtaActionData;
    }

    public final FolioTransactionViewState copy(String titleText, Date transactionDate, Date transactionTime, String amountText, String amountTextContentDescription, String transactionType, String addTipCtaText, String viewDetailsCtaText, Object addTipCtaActionData, Object viewDetailsCtaActionData, boolean isAddTipCtaVisible, boolean isViewDetailsCtaVisible, boolean isTransactionDividerVisible, String addTipCtaContentDescription, String viewDetailsCtaContentDescription) {
        return new FolioTransactionViewState(titleText, transactionDate, transactionTime, amountText, amountTextContentDescription, transactionType, addTipCtaText, viewDetailsCtaText, addTipCtaActionData, viewDetailsCtaActionData, isAddTipCtaVisible, isViewDetailsCtaVisible, isTransactionDividerVisible, addTipCtaContentDescription, viewDetailsCtaContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolioTransactionViewState)) {
            return false;
        }
        FolioTransactionViewState folioTransactionViewState = (FolioTransactionViewState) other;
        return Intrinsics.areEqual(this.titleText, folioTransactionViewState.titleText) && Intrinsics.areEqual(this.transactionDate, folioTransactionViewState.transactionDate) && Intrinsics.areEqual(this.transactionTime, folioTransactionViewState.transactionTime) && Intrinsics.areEqual(this.amountText, folioTransactionViewState.amountText) && Intrinsics.areEqual(this.amountTextContentDescription, folioTransactionViewState.amountTextContentDescription) && Intrinsics.areEqual(this.transactionType, folioTransactionViewState.transactionType) && Intrinsics.areEqual(this.addTipCtaText, folioTransactionViewState.addTipCtaText) && Intrinsics.areEqual(this.viewDetailsCtaText, folioTransactionViewState.viewDetailsCtaText) && Intrinsics.areEqual(this.addTipCtaActionData, folioTransactionViewState.addTipCtaActionData) && Intrinsics.areEqual(this.viewDetailsCtaActionData, folioTransactionViewState.viewDetailsCtaActionData) && this.isAddTipCtaVisible == folioTransactionViewState.isAddTipCtaVisible && this.isViewDetailsCtaVisible == folioTransactionViewState.isViewDetailsCtaVisible && this.isTransactionDividerVisible == folioTransactionViewState.isTransactionDividerVisible && Intrinsics.areEqual(this.addTipCtaContentDescription, folioTransactionViewState.addTipCtaContentDescription) && Intrinsics.areEqual(this.viewDetailsCtaContentDescription, folioTransactionViewState.viewDetailsCtaContentDescription);
    }

    public int hashCode() {
        String str = this.titleText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Date date = this.transactionDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.transactionTime;
        int iHashCode3 = (iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31;
        String str2 = this.amountText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.amountTextContentDescription;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.transactionType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.addTipCtaText;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.viewDetailsCtaText;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.addTipCtaActionData;
        int iHashCode9 = (iHashCode8 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.viewDetailsCtaActionData;
        int iHashCode10 = (((((((iHashCode9 + (obj2 == null ? 0 : obj2.hashCode())) * 31) + Boolean.hashCode(this.isAddTipCtaVisible)) * 31) + Boolean.hashCode(this.isViewDetailsCtaVisible)) * 31) + Boolean.hashCode(this.isTransactionDividerVisible)) * 31;
        String str7 = this.addTipCtaContentDescription;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.viewDetailsCtaContentDescription;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "FolioTransactionViewState(titleText=" + this.titleText + ", transactionDate=" + this.transactionDate + ", transactionTime=" + this.transactionTime + ", amountText=" + this.amountText + ", amountTextContentDescription=" + this.amountTextContentDescription + ", transactionType=" + this.transactionType + ", addTipCtaText=" + this.addTipCtaText + ", viewDetailsCtaText=" + this.viewDetailsCtaText + ", addTipCtaActionData=" + this.addTipCtaActionData + ", viewDetailsCtaActionData=" + this.viewDetailsCtaActionData + ", isAddTipCtaVisible=" + this.isAddTipCtaVisible + ", isViewDetailsCtaVisible=" + this.isViewDetailsCtaVisible + ", isTransactionDividerVisible=" + this.isTransactionDividerVisible + ", addTipCtaContentDescription=" + this.addTipCtaContentDescription + ", viewDetailsCtaContentDescription=" + this.viewDetailsCtaContentDescription + ")";
    }

    public FolioTransactionViewState(String str, Date date, Date date2, String str2, String str3, String str4, String str5, String str6, Object obj, Object obj2, boolean z, boolean z2, boolean z3, String str7, String str8) {
        this.titleText = str;
        this.transactionDate = date;
        this.transactionTime = date2;
        this.amountText = str2;
        this.amountTextContentDescription = str3;
        this.transactionType = str4;
        this.addTipCtaText = str5;
        this.viewDetailsCtaText = str6;
        this.addTipCtaActionData = obj;
        this.viewDetailsCtaActionData = obj2;
        this.isAddTipCtaVisible = z;
        this.isViewDetailsCtaVisible = z2;
        this.isTransactionDividerVisible = z3;
        this.addTipCtaContentDescription = str7;
        this.viewDetailsCtaContentDescription = str8;
    }

    public /* synthetic */ FolioTransactionViewState(String str, Date date, Date date2, String str2, String str3, String str4, String str5, String str6, Object obj, Object obj2, boolean z, boolean z2, boolean z3, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : date, (i & 4) != 0 ? null : date2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : obj, (i & 512) != 0 ? null : obj2, (i & 1024) != 0 ? false : z, (i & 2048) == 0 ? z2 : false, (i & 4096) != 0 ? true : z3, (i & 8192) != 0 ? null : str7, (i & 16384) != 0 ? null : str8);
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void setTitleText(String str) {
        this.titleText = str;
    }

    public final Date getTransactionDate() {
        return this.transactionDate;
    }

    public final void setTransactionDate(Date date) {
        this.transactionDate = date;
    }

    public final Date getTransactionTime() {
        return this.transactionTime;
    }

    public final void setTransactionTime(Date date) {
        this.transactionTime = date;
    }

    public final String getAmountText() {
        return this.amountText;
    }

    public final void setAmountText(String str) {
        this.amountText = str;
    }

    public final String getAmountTextContentDescription() {
        return this.amountTextContentDescription;
    }

    public final void setAmountTextContentDescription(String str) {
        this.amountTextContentDescription = str;
    }

    public final String getTransactionType() {
        return this.transactionType;
    }

    public final void setTransactionType(String str) {
        this.transactionType = str;
    }

    public final String getAddTipCtaText() {
        return this.addTipCtaText;
    }

    public final void setAddTipCtaText(String str) {
        this.addTipCtaText = str;
    }

    public final String getViewDetailsCtaText() {
        return this.viewDetailsCtaText;
    }

    public final void setViewDetailsCtaText(String str) {
        this.viewDetailsCtaText = str;
    }

    public final Object getAddTipCtaActionData() {
        return this.addTipCtaActionData;
    }

    public final void setAddTipCtaActionData(Object obj) {
        this.addTipCtaActionData = obj;
    }

    public final Object getViewDetailsCtaActionData() {
        return this.viewDetailsCtaActionData;
    }

    public final void setViewDetailsCtaActionData(Object obj) {
        this.viewDetailsCtaActionData = obj;
    }

    public final boolean isAddTipCtaVisible() {
        return this.isAddTipCtaVisible;
    }

    public final void setAddTipCtaVisible(boolean z) {
        this.isAddTipCtaVisible = z;
    }

    public final boolean isViewDetailsCtaVisible() {
        return this.isViewDetailsCtaVisible;
    }

    public final void setViewDetailsCtaVisible(boolean z) {
        this.isViewDetailsCtaVisible = z;
    }

    public final boolean isTransactionDividerVisible() {
        return this.isTransactionDividerVisible;
    }

    public final void setTransactionDividerVisible(boolean z) {
        this.isTransactionDividerVisible = z;
    }

    public final String getAddTipCtaContentDescription() {
        return this.addTipCtaContentDescription;
    }

    public final void setAddTipCtaContentDescription(String str) {
        this.addTipCtaContentDescription = str;
    }

    public final String getViewDetailsCtaContentDescription() {
        return this.viewDetailsCtaContentDescription;
    }

    public final void setViewDetailsCtaContentDescription(String str) {
        this.viewDetailsCtaContentDescription = str;
    }
}
