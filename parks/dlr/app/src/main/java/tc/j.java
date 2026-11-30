package tc;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ld.a0;
import ld.k0;
import ld.o;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\r*\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001e¨\u0006 "}, d2 = {"Ltc/j;", "", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "", "trackUrl", "", "requestTimeout", "", "f", "(Ljava/lang/String;I)V", "", "e", "(Ljava/lang/String;)Z", "d", "c", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "tagId", "b", "(Lcom/adobe/marketing/mobile/Event;Ljava/lang/String;)V", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "a", "Ljava/util/regex/Pattern;", "UUID_PATTERN", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Lld/a0;", "Lld/a0;", "networkService", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackRequestManager.kt\ncom/adobe/marketing/mobile/campaignclassic/internal/TrackRequestManager\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,227:1\n1064#2,2:228\n*S KotlinDebug\n*F\n+ 1 TrackRequestManager.kt\ncom/adobe/marketing/mobile/campaignclassic/internal/TrackRequestManager\n*L\n224#1:228,2\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Pattern UUID_PATTERN;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final a0 networkService;

    public j(@NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.UUID_PATTERN = Pattern.compile("^(?i)[0-9a-f]{8}-([0-9a-f]{4}-){3}[0-9a-f]{12}$");
        this.extensionApi = extensionApi;
        this.networkService = k0.f().h();
    }

    private final boolean c(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private final boolean d(String str) {
        if (StringsKt.startsWith$default(str, "-", false, 2, (Object) null)) {
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (c(strSubstring) && StringsKt.toIntOrNull(str) != null) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(String str) {
        return this.UUID_PATTERN.matcher(str).matches();
    }

    private final void f(String trackUrl, int requestTimeout) {
        if (this.networkService == null) {
            t.a("CampaignClassicExtension", "TrackRequestManager", "sendTrackingRequest - Cannot send request, Network service is not available", new Object[0]);
            return;
        }
        x xVar = new x(trackUrl, r.GET, null, null, requestTimeout, requestTimeout);
        t.e("CampaignClassicExtension", "TrackRequestManager", "sendTrackingRequest - TrackingNotification network call initiated with URL :  " + trackUrl + '.', new Object[0]);
        this.networkService.a(xVar, new w() { // from class: tc.i
            @Override // ld.w
            public final void a(o oVar) {
                j.g(oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(o oVar) {
        if (oVar != null) {
            if (oVar.getResponseCode() == 200) {
                t.e("CampaignClassicExtension", "TrackRequestManager", "sendTrackingRequest - Connection successful " + oVar.c() + '.', new Object[0]);
            } else {
                t.f("CampaignClassicExtension", "TrackRequestManager", "sendTrackingRequest - Connection failed " + oVar.c() + '.', new Object[0]);
            }
            oVar.close();
        }
    }

    public final void b(@NotNull Event event, @NotNull String tagId) {
        String str;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        CampaignClassicConfiguration campaignClassicConfiguration = new CampaignClassicConfiguration(event, this.extensionApi);
        if (campaignClassicConfiguration.c() != MobilePrivacyStatus.OPT_IN) {
            t.a("CampaignClassicExtension", "TrackRequestManager", "handleTrackRequest - Failed to process TrackNotification request,MobilePrivacyStatus is not optedIn.", new Object[0]);
            return;
        }
        String strE = campaignClassicConfiguration.e();
        if (strE == null) {
            t.a("CampaignClassicExtension", "TrackRequestManager", "handleTrackRequest - Failed to process TrackNotification request, Configuration not available.", new Object[0]);
            return;
        }
        String strB = f.b(event);
        if (strB == null) {
            t.a("CampaignClassicExtension", "TrackRequestManager", "handleTrackRequest - Failed to process TrackNotification request,trackingInfo deliveryId is null (missing key `_dId` from tracking Info) or empty.", new Object[0]);
            return;
        }
        String strD = f.d(event);
        if (strD == null) {
            t.a("CampaignClassicExtension", "TrackRequestManager", "handleTrackRequest - Failed to process TrackNotification request,trackingInfo messageId is null (missing key `_mId` from tracking Info) or empty.", new Object[0]);
            return;
        }
        if (!e(strD)) {
            try {
                if (d(strD)) {
                    str = String.format("%x", Integer.valueOf(Integer.parseInt(strD)));
                    Intrinsics.checkNotNullExpressionValue(str, "format(\"%x\", messageId.toInt())");
                } else {
                    str = String.format("%x", Long.valueOf(Long.parseLong(strD)));
                    Intrinsics.checkNotNullExpressionValue(str, "format(\"%x\", messageId.toLong())");
                }
                strD = str;
            } catch (NumberFormatException e) {
                t.a("CampaignClassicExtension", "TrackRequestManager", "handleTrackRequest - Failed to process TrackNotification request,messageId " + strD + " could not be parsed as a UUID or a decimal (integer).Error " + e.getMessage(), new Object[0]);
                return;
            }
        }
        String str2 = String.format("https://%s/r/?id=h%s,%s,%s", strE, strD, strB, tagId);
        Intrinsics.checkNotNullExpressionValue(str2, "trackUrl");
        f(str2, campaignClassicConfiguration.d());
    }
}
