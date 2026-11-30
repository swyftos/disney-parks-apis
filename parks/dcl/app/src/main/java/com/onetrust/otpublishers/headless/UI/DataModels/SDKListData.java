package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.UI.UIProperty.a0;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import com.onetrust.otpublishers.headless.UI.UIProperty.t;
import com.onetrust.otpublishers.headless.UI.UIProperty.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.DataModels.h, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u000fHÆ\u0003J\t\u00103\u001a\u00020\u0012HÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0015HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J»\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010@\u001a\u00020\u00032\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001c¨\u0006E"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "", "showSdkDescription", "", OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR, "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, OTUXParamsKeys.OT_UX_FILTER_COLOR_ON, OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF, "dividerColor", OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON, OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF, OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR, "consentLabel", "summaryTitle", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "summaryDescription", "searchBarProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "allowAllToggleTextProperty", "otSdkListUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "otPCUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;)V", "getAllowAllToggleTextProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "getBackButtonColor", "()Ljava/lang/String;", "getBackgroundColor", "getConsentLabel", "getDividerColor", "getFilterOffColor", "getFilterOnColor", "getOtPCUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTPCUIProperty;", "getOtSdkListUIProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTSDKListUIProperty;", "getSearchBarProperty", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/SearchBarProperty;", "getShowSdkDescription", "()Z", "getSummaryDescription", "getSummaryTitle", "getToggleThumbColorOff", "getToggleThumbColorOn", "getToggleTrackColor", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class SDKListData {

    /* JADX INFO: renamed from: a, reason: from toString */
    public final boolean showSdkDescription;

    /* JADX INFO: renamed from: b, reason: from toString */
    public final String backButtonColor;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final String backgroundColor;

    /* JADX INFO: renamed from: d, reason: from toString */
    public final String filterOnColor;

    /* JADX INFO: renamed from: e, reason: from toString */
    public final String filterOffColor;

    /* JADX INFO: renamed from: f, reason: from toString */
    public final String dividerColor;

    /* JADX INFO: renamed from: g, reason: from toString */
    public final String toggleThumbColorOn;

    /* JADX INFO: renamed from: h, reason: from toString */
    public final String toggleThumbColorOff;

    /* JADX INFO: renamed from: i, reason: from toString */
    public final String toggleTrackColor;

    /* JADX INFO: renamed from: j, reason: from toString */
    public final String consentLabel;

    /* JADX INFO: renamed from: k, reason: from toString */
    public final b0 summaryTitle;

    /* JADX INFO: renamed from: l, reason: from toString */
    public final b0 summaryDescription;

    /* JADX INFO: renamed from: m, reason: from toString */
    public final a0 searchBarProperty;

    /* JADX INFO: renamed from: n, reason: from toString */
    public final b0 allowAllToggleTextProperty;

    /* JADX INFO: renamed from: o, reason: from toString */
    public final v otSdkListUIProperty;

    /* JADX INFO: renamed from: p, reason: from toString */
    public final t otPCUIProperty;

    public SDKListData(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String consentLabel, b0 summaryTitle, b0 summaryDescription, a0 searchBarProperty, b0 allowAllToggleTextProperty, v otSdkListUIProperty, t tVar) {
        Intrinsics.checkNotNullParameter(consentLabel, "consentLabel");
        Intrinsics.checkNotNullParameter(summaryTitle, "summaryTitle");
        Intrinsics.checkNotNullParameter(summaryDescription, "summaryDescription");
        Intrinsics.checkNotNullParameter(searchBarProperty, "searchBarProperty");
        Intrinsics.checkNotNullParameter(allowAllToggleTextProperty, "allowAllToggleTextProperty");
        Intrinsics.checkNotNullParameter(otSdkListUIProperty, "otSdkListUIProperty");
        this.showSdkDescription = z;
        this.backButtonColor = str;
        this.backgroundColor = str2;
        this.filterOnColor = str3;
        this.filterOffColor = str4;
        this.dividerColor = str5;
        this.toggleThumbColorOn = str6;
        this.toggleThumbColorOff = str7;
        this.toggleTrackColor = str8;
        this.consentLabel = consentLabel;
        this.summaryTitle = summaryTitle;
        this.summaryDescription = summaryDescription;
        this.searchBarProperty = searchBarProperty;
        this.allowAllToggleTextProperty = allowAllToggleTextProperty;
        this.otSdkListUIProperty = otSdkListUIProperty;
        this.otPCUIProperty = tVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDKListData)) {
            return false;
        }
        SDKListData sDKListData = (SDKListData) other;
        return this.showSdkDescription == sDKListData.showSdkDescription && Intrinsics.areEqual(this.backButtonColor, sDKListData.backButtonColor) && Intrinsics.areEqual(this.backgroundColor, sDKListData.backgroundColor) && Intrinsics.areEqual(this.filterOnColor, sDKListData.filterOnColor) && Intrinsics.areEqual(this.filterOffColor, sDKListData.filterOffColor) && Intrinsics.areEqual(this.dividerColor, sDKListData.dividerColor) && Intrinsics.areEqual(this.toggleThumbColorOn, sDKListData.toggleThumbColorOn) && Intrinsics.areEqual(this.toggleThumbColorOff, sDKListData.toggleThumbColorOff) && Intrinsics.areEqual(this.toggleTrackColor, sDKListData.toggleTrackColor) && Intrinsics.areEqual(this.consentLabel, sDKListData.consentLabel) && Intrinsics.areEqual(this.summaryTitle, sDKListData.summaryTitle) && Intrinsics.areEqual(this.summaryDescription, sDKListData.summaryDescription) && Intrinsics.areEqual(this.searchBarProperty, sDKListData.searchBarProperty) && Intrinsics.areEqual(this.allowAllToggleTextProperty, sDKListData.allowAllToggleTextProperty) && Intrinsics.areEqual(this.otSdkListUIProperty, sDKListData.otSdkListUIProperty) && Intrinsics.areEqual(this.otPCUIProperty, sDKListData.otPCUIProperty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    public int hashCode() {
        boolean z = this.showSdkDescription;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.backButtonColor;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filterOnColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.filterOffColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dividerColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.toggleThumbColorOn;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.toggleThumbColorOff;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.toggleTrackColor;
        int iHashCode8 = (((((((((((((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.consentLabel.hashCode()) * 31) + this.summaryTitle.hashCode()) * 31) + this.summaryDescription.hashCode()) * 31) + this.searchBarProperty.hashCode()) * 31) + this.allowAllToggleTextProperty.hashCode()) * 31) + this.otSdkListUIProperty.hashCode()) * 31;
        t tVar = this.otPCUIProperty;
        return iHashCode8 + (tVar != null ? tVar.hashCode() : 0);
    }

    public String toString() {
        return "SDKListData(showSdkDescription=" + this.showSdkDescription + ", backButtonColor=" + this.backButtonColor + ", backgroundColor=" + this.backgroundColor + ", filterOnColor=" + this.filterOnColor + ", filterOffColor=" + this.filterOffColor + ", dividerColor=" + this.dividerColor + ", toggleThumbColorOn=" + this.toggleThumbColorOn + ", toggleThumbColorOff=" + this.toggleThumbColorOff + ", toggleTrackColor=" + this.toggleTrackColor + ", consentLabel=" + this.consentLabel + ", summaryTitle=" + this.summaryTitle + ", summaryDescription=" + this.summaryDescription + ", searchBarProperty=" + this.searchBarProperty + ", allowAllToggleTextProperty=" + this.allowAllToggleTextProperty + ", otSdkListUIProperty=" + this.otSdkListUIProperty + ", otPCUIProperty=" + this.otPCUIProperty + ')';
    }
}
