package tc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: tc.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0013\u0010!\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b \u0010\nR\u0011\u0010#\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\rR\u0011\u0010&\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010%¨\u0006'"}, d2 = {"Ltc/a;", "", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adobe/marketing/mobile/Event;", "getEvent", "()Lcom/adobe/marketing/mobile/Event;", "b", "Lcom/adobe/marketing/mobile/ExtensionApi;", "getExtensionApi", "()Lcom/adobe/marketing/mobile/ExtensionApi;", "", "c", "Ljava/util/Map;", "configSharedState", "marketingServer", "integrationKey", "e", "trackingServer", "d", "timeout", "Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "()Lcom/adobe/marketing/mobile/MobilePrivacyStatus;", "privacyStatus", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class CampaignClassicConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final Event event;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final Map<String, Object> configSharedState;

    public CampaignClassicConfiguration(@NotNull Event event, @NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.event = event;
        this.extensionApi = extensionApi;
        SharedStateResult sharedStateResultG = extensionApi.g("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        this.configSharedState = sharedStateResultG != null ? sharedStateResultG.b() : null;
    }

    @Nullable
    public final String a() {
        String strQ = ae.b.q(this.configSharedState, "campaignclassic.android.integrationKey", null);
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    @Nullable
    public final String b() {
        String strQ = ae.b.q(this.configSharedState, "campaignclassic.marketingServer", null);
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    @NotNull
    public final MobilePrivacyStatus c() {
        try {
            MobilePrivacyStatus mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(ae.b.e(this.configSharedState, "global.privacy"));
            Intrinsics.checkNotNullExpressionValue(mobilePrivacyStatusFromString, "{\n                Mobile…          )\n            }");
            return mobilePrivacyStatusFromString;
        } catch (ae.c unused) {
            return MobilePrivacyStatus.UNKNOWN;
        }
    }

    public final int d() {
        return ae.b.o(this.configSharedState, "campaignclassic.timeout", 30);
    }

    @Nullable
    public final String e() {
        String strQ = ae.b.q(this.configSharedState, "campaignclassic.trackingServer", null);
        if (strQ == null || StringsKt.isBlank(strQ)) {
            return null;
        }
        return strQ;
    }

    public boolean equals(@Nullable Object other) {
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

    @NotNull
    public String toString() {
        return "CampaignClassicConfiguration(event=" + this.event + ", extensionApi=" + this.extensionApi + ')';
    }
}
