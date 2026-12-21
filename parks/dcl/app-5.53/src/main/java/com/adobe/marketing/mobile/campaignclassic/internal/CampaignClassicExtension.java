package com.adobe.marketing.mobile.campaignclassic.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CampaignClassicExtension.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\b\u0010\r\u001a\u00020\u000bH\u0014J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0014J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicExtension;", "Lcom/adobe/marketing/mobile/Extension;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "registrationManager", "Lcom/adobe/marketing/mobile/campaignclassic/internal/RegistrationManager;", "trackRequestManager", "Lcom/adobe/marketing/mobile/campaignclassic/internal/TrackRequestManager;", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/campaignclassic/internal/RegistrationManager;Lcom/adobe/marketing/mobile/campaignclassic/internal/TrackRequestManager;)V", "getFriendlyName", "", "getName", "getVersion", "handleCampaignRequestEvent", "", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/Event;", "handleCampaignRequestEvent$campaignclassic_phoneRelease", "handleConfigurationResponseEvent", "handleConfigurationResponseEvent$campaignclassic_phoneRelease", "handleRegistrationRequest", "handleTrackRequest", "tagId", "onRegistered", "readyForEvent", "", "Companion", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CampaignClassicExtension extends Extension {
    private static final String SELF_TAG = "CampaignClassicExtension";
    private final ExtensionApi extensionApi;
    private final RegistrationManager registrationManager;
    private final TrackRequestManager trackRequestManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampaignClassicExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        ExtensionApi api = getApi();
        Intrinsics.checkNotNullExpressionValue(api, AssuranceConstants.BlobKeys.UPLOAD_PATH_API);
        this.registrationManager = new RegistrationManager(api);
        ExtensionApi api2 = getApi();
        Intrinsics.checkNotNullExpressionValue(api2, AssuranceConstants.BlobKeys.UPLOAD_PATH_API);
        this.trackRequestManager = new TrackRequestManager(api2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampaignClassicExtension(ExtensionApi extensionApi, RegistrationManager registrationManager, TrackRequestManager trackRequestManager) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        Intrinsics.checkNotNullParameter(registrationManager, "registrationManager");
        Intrinsics.checkNotNullParameter(trackRequestManager, "trackRequestManager");
        this.extensionApi = extensionApi;
        this.registrationManager = registrationManager;
        this.trackRequestManager = trackRequestManager;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getName() {
        return "com.adobe.module.campaignclassic";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getVersion() {
        String strExtensionVersion = CampaignClassic.extensionVersion();
        Intrinsics.checkNotNullExpressionValue(strExtensionVersion, "extensionVersion()");
        return strExtensionVersion;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String getFriendlyName() {
        return "CampaignClassic";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void onRegistered() {
        getApi().registerEventListener(EventType.CAMPAIGN, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                CampaignClassicExtension.onRegistered$lambda$0(this.f$0, event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                CampaignClassicExtension.onRegistered$lambda$1(this.f$0, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRegistered$lambda$0(CampaignClassicExtension campaignClassicExtension, Event event) {
        Intrinsics.checkNotNullParameter(campaignClassicExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        campaignClassicExtension.handleCampaignRequestEvent$campaignclassic_phoneRelease(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRegistered$lambda$1(CampaignClassicExtension campaignClassicExtension, Event event) {
        Intrinsics.checkNotNullParameter(campaignClassicExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        campaignClassicExtension.handleConfigurationResponseEvent$campaignclassic_phoneRelease(event);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean readyForEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        return (sharedState != null ? sharedState.getStatus() : null) == SharedStateStatus.SET;
    }

    public final void handleConfigurationResponseEvent$campaignclassic_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (new CampaignClassicConfiguration(event, this.extensionApi).getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            Log.debug(SELF_TAG, SELF_TAG, "handleConfigurationResponseEvent - Privacy status is opt out, clearing persisted registration info.", new Object[0]);
            this.registrationManager.clearRegistrationData();
        }
    }

    public final void handleCampaignRequestEvent$campaignclassic_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (event.getEventData() == null || event.getEventData().isEmpty()) {
            Log.debug(SELF_TAG, SELF_TAG, "handleCampaignRequestEvent - Failed to process CAMPAIGN_CLASSIC REQUEST_CONTENT event(event.eventData was null or empty)", new Object[0]);
            return;
        }
        if (EventExtensionsKt.isRegisterEvent(event)) {
            handleRegistrationRequest(event);
        } else if (EventExtensionsKt.isTrackReceiveEvent(event)) {
            handleTrackRequest(event, "1");
        } else if (EventExtensionsKt.isTrackClickEvent(event)) {
            handleTrackRequest(event, "2");
        }
    }

    private final void handleRegistrationRequest(Event event) {
        this.registrationManager.registerDevice(event);
    }

    private final void handleTrackRequest(Event event, String tagId) {
        this.trackRequestManager.handleTrackRequest(event, tagId);
    }
}
