package com.adobe.marketing.mobile.campaignclassic.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CampaignClassicConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0018HÖ\u0001J\t\u0010$\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010¨\u0006%"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicConfiguration;", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "configSharedState", "", "", "getEvent", "()Lcom/adobe/marketing/mobile/Event;", "getExtensionApi", "()Lcom/adobe/marketing/mobile/ExtensionApi;", "integrationKey", "getIntegrationKey", "()Ljava/lang/String;", "marketingServer", "getMarketingServer", "privacyStatus", "Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "getPrivacyStatus", "()Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "", "getTimeout", "()I", "trackingServer", "getTrackingServer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class CampaignClassicConfiguration {
    private final Map<String, Object> configSharedState;
    private final Event event;
    private final ExtensionApi extensionApi;

    public static /* synthetic */ CampaignClassicConfiguration copy$default(CampaignClassicConfiguration campaignClassicConfiguration, Event event, ExtensionApi extensionApi, int i, Object obj) {
        if ((i & 1) != 0) {
            event = campaignClassicConfiguration.event;
        }
        if ((i & 2) != 0) {
            extensionApi = campaignClassicConfiguration.extensionApi;
        }
        return campaignClassicConfiguration.copy(event, extensionApi);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExtensionApi getExtensionApi() {
        return this.extensionApi;
    }

    public final CampaignClassicConfiguration copy(Event event, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        return new CampaignClassicConfiguration(event, extensionApi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampaignClassicConfiguration)) {
            return false;
        }
        CampaignClassicConfiguration campaignClassicConfiguration = (CampaignClassicConfiguration) other;
        return Intrinsics.areEqual(this.event, campaignClassicConfiguration.event) && Intrinsics.areEqual(this.extensionApi, campaignClassicConfiguration.extensionApi);
    }

    public int hashCode() {
        return (this.event.hashCode() * 31) + this.extensionApi.hashCode();
    }

    public String toString() {
        return "CampaignClassicConfiguration(event=" + this.event + ", extensionApi=" + this.extensionApi + ')';
    }

    public CampaignClassicConfiguration(Event event, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.event = event;
        this.extensionApi = extensionApi;
        SharedStateResult sharedState = extensionApi.getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        this.configSharedState = sharedState != null ? sharedState.getValue() : null;
    }

    public final Event getEvent() {
        return this.event;
    }

    public final ExtensionApi getExtensionApi() {
        return this.extensionApi;
    }

    public final String getMarketingServer() {
        String strOptString = DataReader.optString(this.configSharedState, "campaignclassic.marketingServer", (String) null);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final String getIntegrationKey() {
        String strOptString = DataReader.optString(this.configSharedState, "campaignclassic.android.integrationKey", (String) null);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final String getTrackingServer() {
        String strOptString = DataReader.optString(this.configSharedState, "campaignclassic.trackingServer", (String) null);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final int getTimeout() {
        return DataReader.optInt(this.configSharedState, "campaignclassic.timeout", 30);
    }

    public final MobilePrivacyStatus getPrivacyStatus() {
        try {
            MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(DataReader.getString(this.configSharedState, "global.privacy"));
            Intrinsics.checkNotNullExpressionValue(mobilePrivacyStatusFromString, "{\n                Mobile…          )\n            }");
            return mobilePrivacyStatusFromString;
        } catch (DataReaderException unused) {
            return MobilePrivacyStatus.UNKNOWN;
        }
    }
}
