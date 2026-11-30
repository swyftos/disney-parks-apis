package com.onetrust.otpublishers.headless.UI.DataModels;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.UI.UIProperty.q;
import com.onetrust.otpublishers.headless.UI.UIProperty.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.UI.DataModels.a, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bD\b\u0086\b\u0018\u00002\u00020\u0001:\u0001bBÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0010\u0010)\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001eJ\u0010\u0010-\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b-\u0010*J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u001eJ\u0010\u00102\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b6\u0010*J\u0010\u00107\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b7\u0010\u001eJ\u0010\u00108\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b8\u0010*J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010\u001eJ\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010\u001eJ\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010\u001eJ\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010\u001eJö\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0002¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0005¢\u0006\u0004\bB\u0010*J\r\u0010C\u001a\u00020\u0005¢\u0006\u0004\bC\u0010*J\u0015\u0010E\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u001f¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0005¢\u0006\u0004\bG\u0010*J\r\u0010H\u001a\u00020\u0005¢\u0006\u0004\bH\u0010*J\u0017\u0010I\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u001fH\u0002¢\u0006\u0004\bI\u0010FR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010J\u001a\u0004\bK\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010J\u001a\u0004\bL\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010J\u001a\u0004\bM\u0010\u001eR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bN\u0010\u001eR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010J\u001a\u0004\bO\u0010\u001eR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\bP\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010J\u001a\u0004\bQ\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bR\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010J\u001a\u0004\bS\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010J\u001a\u0004\bT\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010U\u001a\u0004\bV\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010U\u001a\u0004\bW\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010J\u001a\u0004\bX\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010J\u001a\u0004\bY\u0010\u001eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010J\u001a\u0004\bZ\u0010\u001eR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\b\u0013\u0010*R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010[\u001a\u0004\b\\\u00103R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010]\u001a\u0004\b^\u00105R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010U\u001a\u0004\b_\u0010*R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010U\u001a\u0004\b`\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\ba\u0010\u001e¨\u0006c"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "", "", "alertMoreInfoText", "alertAllowCookiesText", "", "bannerShowRejectAllButton", "bannerRejectAllButtonText", "bannerSettingButtonDisplayLink", "bannerMPButtonColor", "bannerMPButtonTextColor", OTUXParamsKeys.OT_UX_TEXT_COLOR, "buttonColor", "buttonTextColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "bannerLinksTextColor", "showBannerAcceptButton", "showBannerCookieSetting", "bannerAdditionalDescPlacement", "isIABEnabled", "iABType", "bannerDPDTitle", "bannerDPDDescription", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "otBannerUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "otGlobalUIProperty", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "component1", "component10", "component11", "component12", "component13", "()Z", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "component21", "()Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;)Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "dpdDesc", "getEscapedString", "(Ljava/lang/String;)Ljava/lang/String;", "isAcceptButtonVisible", "isBannerLinkVisible", "type", "isCookieSettingButtonVisible", "(I)Z", "isIABDpdTitleVisible", "isIABFieldsVisible", "isVisible", "Ljava/lang/String;", "getAlertAllowCookiesText", "getAlertMoreInfoText", "getBackgroundColor", "getBannerAdditionalDescPlacement", "getBannerDPDDescription", "getBannerDPDTitle", "getBannerLinksTextColor", "getBannerMPButtonColor", "getBannerMPButtonTextColor", "getBannerRejectAllButtonText", "Z", "getBannerSettingButtonDisplayLink", "getBannerShowRejectAllButton", "getButtonColor", "getButtonTextColor", "getIABType", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTBannerUIProperty;", "getOtBannerUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "getOtGlobalUIProperty", "getShowBannerAcceptButton", "getShowBannerCookieSetting", "getTextColor", "Companion", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class BannerData {

    /* JADX INFO: renamed from: a, reason: from toString */
    public final String alertMoreInfoText;

    /* JADX INFO: renamed from: b, reason: from toString */
    public final String alertAllowCookiesText;

    /* JADX INFO: renamed from: c, reason: from toString */
    public final boolean bannerShowRejectAllButton;

    /* JADX INFO: renamed from: d, reason: from toString */
    public final String bannerRejectAllButtonText;

    /* JADX INFO: renamed from: e, reason: from toString */
    public final boolean bannerSettingButtonDisplayLink;

    /* JADX INFO: renamed from: f, reason: from toString */
    public final String bannerMPButtonColor;

    /* JADX INFO: renamed from: g, reason: from toString */
    public final String bannerMPButtonTextColor;

    /* JADX INFO: renamed from: h, reason: from toString */
    public final String textColor;

    /* JADX INFO: renamed from: i, reason: from toString */
    public final String buttonColor;

    /* JADX INFO: renamed from: j, reason: from toString */
    public final String buttonTextColor;

    /* JADX INFO: renamed from: k, reason: from toString */
    public final String backgroundColor;

    /* JADX INFO: renamed from: l, reason: from toString */
    public final String bannerLinksTextColor;

    /* JADX INFO: renamed from: m, reason: from toString */
    public final boolean showBannerAcceptButton;

    /* JADX INFO: renamed from: n, reason: from toString */
    public final boolean showBannerCookieSetting;

    /* JADX INFO: renamed from: o, reason: from toString */
    public final String bannerAdditionalDescPlacement;

    /* JADX INFO: renamed from: p, reason: from toString */
    public final boolean isIABEnabled;

    /* JADX INFO: renamed from: q, reason: from toString */
    public final String iABType;

    /* JADX INFO: renamed from: r, reason: from toString */
    public final String bannerDPDTitle;

    /* JADX INFO: renamed from: s, reason: from toString */
    public final String bannerDPDDescription;

    /* JADX INFO: renamed from: t, reason: from toString */
    public final q otBannerUIProperty;

    /* JADX INFO: renamed from: u, reason: from toString */
    public final r otGlobalUIProperty;

    public BannerData(String alertMoreInfoText, String str, boolean z, String bannerRejectAllButtonText, boolean z2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z3, boolean z4, String bannerAdditionalDescPlacement, boolean z5, String str9, String bannerDPDTitle, String bannerDPDDescription, q otBannerUIProperty, r rVar) {
        Intrinsics.checkNotNullParameter(alertMoreInfoText, "alertMoreInfoText");
        Intrinsics.checkNotNullParameter(bannerRejectAllButtonText, "bannerRejectAllButtonText");
        Intrinsics.checkNotNullParameter(bannerAdditionalDescPlacement, "bannerAdditionalDescPlacement");
        Intrinsics.checkNotNullParameter(bannerDPDTitle, "bannerDPDTitle");
        Intrinsics.checkNotNullParameter(bannerDPDDescription, "bannerDPDDescription");
        Intrinsics.checkNotNullParameter(otBannerUIProperty, "otBannerUIProperty");
        this.alertMoreInfoText = alertMoreInfoText;
        this.alertAllowCookiesText = str;
        this.bannerShowRejectAllButton = z;
        this.bannerRejectAllButtonText = bannerRejectAllButtonText;
        this.bannerSettingButtonDisplayLink = z2;
        this.bannerMPButtonColor = str2;
        this.bannerMPButtonTextColor = str3;
        this.textColor = str4;
        this.buttonColor = str5;
        this.buttonTextColor = str6;
        this.backgroundColor = str7;
        this.bannerLinksTextColor = str8;
        this.showBannerAcceptButton = z3;
        this.showBannerCookieSetting = z4;
        this.bannerAdditionalDescPlacement = bannerAdditionalDescPlacement;
        this.isIABEnabled = z5;
        this.iABType = str9;
        this.bannerDPDTitle = bannerDPDTitle;
        this.bannerDPDDescription = bannerDPDDescription;
        this.otBannerUIProperty = otBannerUIProperty;
        this.otGlobalUIProperty = rVar;
    }

    public final String a(String dpdDesc) {
        Intrinsics.checkNotNullParameter(dpdDesc, "dpdDesc");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(dpdDesc, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
    }

    public final boolean a() {
        String str;
        return (!this.isIABEnabled || (str = this.iABType) == null || str.length() == 0) ? false : true;
    }

    public final boolean a(int i) {
        if (i != 0) {
            if (i != 1 || !this.showBannerCookieSetting || this.bannerSettingButtonDisplayLink) {
                return false;
            }
        } else if (!this.showBannerCookieSetting || !this.bannerSettingButtonDisplayLink) {
            return false;
        }
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerData)) {
            return false;
        }
        BannerData bannerData = (BannerData) other;
        return Intrinsics.areEqual(this.alertMoreInfoText, bannerData.alertMoreInfoText) && Intrinsics.areEqual(this.alertAllowCookiesText, bannerData.alertAllowCookiesText) && this.bannerShowRejectAllButton == bannerData.bannerShowRejectAllButton && Intrinsics.areEqual(this.bannerRejectAllButtonText, bannerData.bannerRejectAllButtonText) && this.bannerSettingButtonDisplayLink == bannerData.bannerSettingButtonDisplayLink && Intrinsics.areEqual(this.bannerMPButtonColor, bannerData.bannerMPButtonColor) && Intrinsics.areEqual(this.bannerMPButtonTextColor, bannerData.bannerMPButtonTextColor) && Intrinsics.areEqual(this.textColor, bannerData.textColor) && Intrinsics.areEqual(this.buttonColor, bannerData.buttonColor) && Intrinsics.areEqual(this.buttonTextColor, bannerData.buttonTextColor) && Intrinsics.areEqual(this.backgroundColor, bannerData.backgroundColor) && Intrinsics.areEqual(this.bannerLinksTextColor, bannerData.bannerLinksTextColor) && this.showBannerAcceptButton == bannerData.showBannerAcceptButton && this.showBannerCookieSetting == bannerData.showBannerCookieSetting && Intrinsics.areEqual(this.bannerAdditionalDescPlacement, bannerData.bannerAdditionalDescPlacement) && this.isIABEnabled == bannerData.isIABEnabled && Intrinsics.areEqual(this.iABType, bannerData.iABType) && Intrinsics.areEqual(this.bannerDPDTitle, bannerData.bannerDPDTitle) && Intrinsics.areEqual(this.bannerDPDDescription, bannerData.bannerDPDDescription) && Intrinsics.areEqual(this.otBannerUIProperty, bannerData.otBannerUIProperty) && Intrinsics.areEqual(this.otGlobalUIProperty, bannerData.otGlobalUIProperty);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v31, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = this.alertMoreInfoText.hashCode() * 31;
        String str = this.alertAllowCookiesText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.bannerShowRejectAllButton;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode3 = (((iHashCode2 + r1) * 31) + this.bannerRejectAllButtonText.hashCode()) * 31;
        boolean z2 = this.bannerSettingButtonDisplayLink;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i = (iHashCode3 + r2) * 31;
        String str2 = this.bannerMPButtonColor;
        int iHashCode4 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bannerMPButtonTextColor;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textColor;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buttonColor;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.buttonTextColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.backgroundColor;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bannerLinksTextColor;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        boolean z3 = this.showBannerAcceptButton;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i2 = (iHashCode10 + r3) * 31;
        boolean z4 = this.showBannerCookieSetting;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int iHashCode11 = (((i2 + r4) * 31) + this.bannerAdditionalDescPlacement.hashCode()) * 31;
        boolean z5 = this.isIABEnabled;
        int i3 = (iHashCode11 + (z5 ? 1 : z5)) * 31;
        String str9 = this.iABType;
        int iHashCode12 = (((((((i3 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.bannerDPDTitle.hashCode()) * 31) + this.bannerDPDDescription.hashCode()) * 31) + this.otBannerUIProperty.hashCode()) * 31;
        r rVar = this.otGlobalUIProperty;
        return iHashCode12 + (rVar != null ? rVar.hashCode() : 0);
    }

    public String toString() {
        return "BannerData(alertMoreInfoText=" + this.alertMoreInfoText + ", alertAllowCookiesText=" + this.alertAllowCookiesText + ", bannerShowRejectAllButton=" + this.bannerShowRejectAllButton + ", bannerRejectAllButtonText=" + this.bannerRejectAllButtonText + ", bannerSettingButtonDisplayLink=" + this.bannerSettingButtonDisplayLink + ", bannerMPButtonColor=" + this.bannerMPButtonColor + ", bannerMPButtonTextColor=" + this.bannerMPButtonTextColor + ", textColor=" + this.textColor + ", buttonColor=" + this.buttonColor + ", buttonTextColor=" + this.buttonTextColor + ", backgroundColor=" + this.backgroundColor + ", bannerLinksTextColor=" + this.bannerLinksTextColor + ", showBannerAcceptButton=" + this.showBannerAcceptButton + ", showBannerCookieSetting=" + this.showBannerCookieSetting + ", bannerAdditionalDescPlacement=" + this.bannerAdditionalDescPlacement + ", isIABEnabled=" + this.isIABEnabled + ", iABType=" + this.iABType + ", bannerDPDTitle=" + this.bannerDPDTitle + ", bannerDPDDescription=" + this.bannerDPDDescription + ", otBannerUIProperty=" + this.otBannerUIProperty + ", otGlobalUIProperty=" + this.otGlobalUIProperty + ')';
    }
}
