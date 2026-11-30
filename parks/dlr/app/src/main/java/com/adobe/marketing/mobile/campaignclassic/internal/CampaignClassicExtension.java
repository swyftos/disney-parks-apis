package com.adobe.marketing.mobile.campaignclassic.internal;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.campaignclassic.internal.CampaignClassicExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import tc.CampaignClassicConfiguration;
import tc.f;
import tc.h;
import tc.j;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u00142\u00020\u0001:\u0001$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001d\u0010\u000fJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicExtension;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Ltc/h;", "registrationManager", "Ltc/j;", "trackRequestManager", "(Lcom/adobe/marketing/mobile/ExtensionApi;Ltc/h;Ltc/j;)V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "n", "(Lcom/adobe/marketing/mobile/Event;)V", "", "tagId", "o", "(Lcom/adobe/marketing/mobile/Event;Ljava/lang/String;)V", "e", "()Ljava/lang/String;", "f", "b", "g", "()V", "", "i", "(Lcom/adobe/marketing/mobile/Event;)Z", "m", "l", "Lcom/adobe/marketing/mobile/ExtensionApi;", "c", "Ltc/h;", "d", "Ltc/j;", "a", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CampaignClassicExtension extends Extension {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final h registrationManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final j trackRequestManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampaignClassicExtension(@NotNull ExtensionApi extensionApi) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        ExtensionApi extensionApiA = a();
        Intrinsics.checkNotNullExpressionValue(extensionApiA, "api");
        this.registrationManager = new h(extensionApiA);
        ExtensionApi extensionApiA2 = a();
        Intrinsics.checkNotNullExpressionValue(extensionApiA2, "api");
        this.trackRequestManager = new j(extensionApiA2);
    }

    private final void n(Event event) {
        this.registrationManager.i(event);
    }

    private final void o(Event event, String tagId) {
        this.trackRequestManager.b(event, tagId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(CampaignClassicExtension campaignClassicExtension, Event event) {
        Intrinsics.checkNotNullParameter(campaignClassicExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        campaignClassicExtension.l(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(CampaignClassicExtension campaignClassicExtension, Event event) {
        Intrinsics.checkNotNullParameter(campaignClassicExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        campaignClassicExtension.m(event);
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String b() {
        return "CampaignClassic";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String e() {
        return "com.adobe.module.campaignclassic";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String f() {
        String strA = CampaignClassic.a();
        Intrinsics.checkNotNullExpressionValue(strA, "extensionVersion()");
        return strA;
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.campaign", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: tc.b
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                CampaignClassicExtension.p(this.a, event);
            }
        });
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", new ExtensionEventListener() { // from class: tc.c
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                CampaignClassicExtension.q(this.a, event);
            }
        });
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        SharedStateResult sharedStateResultG = a().g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        return (sharedStateResultG != null ? sharedStateResultG.a() : null) == SharedStateStatus.SET;
    }

    public final void l(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (event.o() == null || event.o().isEmpty()) {
            t.a("CampaignClassicExtension", "CampaignClassicExtension", "handleCampaignRequestEvent - Failed to process CAMPAIGN_CLASSIC REQUEST_CONTENT event(event.eventData was null or empty)", new Object[0]);
            return;
        }
        if (f.g(event)) {
            n(event);
        } else if (f.i(event)) {
            o(event, "1");
        } else if (f.h(event)) {
            o(event, "2");
        }
    }

    public final void m(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (new CampaignClassicConfiguration(event, this.extensionApi).c() == MobilePrivacyStatus.OPT_OUT) {
            t.a("CampaignClassicExtension", "CampaignClassicExtension", "handleConfigurationResponseEvent - Privacy status is opt out, clearing persisted registration info.", new Object[0]);
            this.registrationManager.c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampaignClassicExtension(@NotNull ExtensionApi extensionApi, @NotNull h hVar, @NotNull j jVar) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        Intrinsics.checkNotNullParameter(hVar, "registrationManager");
        Intrinsics.checkNotNullParameter(jVar, "trackRequestManager");
        this.extensionApi = extensionApi;
        this.registrationManager = hVar;
        this.trackRequestManager = jVar;
    }
}
