package tc;

import ae.p;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import ld.a0;
import ld.k0;
import ld.o;
import ld.r;
import ld.t;
import ld.v;
import ld.w;
import ld.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001.B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001c2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00162\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R\u0016\u00105\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00104R\u0016\u00108\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00107¨\u00069"}, d2 = {"Ltc/h;", "", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "", "registrationInfoHash", "", "g", "(Ljava/lang/String;)Z", "registrationToken", "integrationKey", "userKey", "additionalParameters", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "requestUrl", "payload", "", "requestTimeout", "registrationHash", "", "j", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "registrationStatus", "d", "(Z)V", "", "b", "(Ljava/lang/String;)Ljava/util/Map;", "l", "(Ljava/lang/String;)V", "Ljava/util/Locale;", "locale", "e", "(Ljava/util/Locale;)Ljava/lang/String;", "input", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "i", "(Lcom/adobe/marketing/mobile/Event;)V", "c", "()V", "a", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Lld/j;", "Lld/j;", "deviceInfoService", "Lld/v;", "Lld/v;", "dataStore", "Lld/a0;", "Lld/a0;", "networkService", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final ld.j deviceInfoService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final v dataStore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final a0 networkService;

    public h(@NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        this.deviceInfoService = k0.f().e();
        ld.h hVarD = k0.f().d();
        this.dataStore = hVarD != null ? hVarD.a("ADOBEMOBILE_CAMPAIGNCLASSIC") : null;
        this.networkService = k0.f().h();
    }

    private final Map<String, String> b(String payload) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"), TuplesKt.to("Content-Length", String.valueOf(payload.length()))});
    }

    private final void d(boolean registrationStatus) {
        this.extensionApi.e(new Event.Builder("Device Registration Status", "com.adobe.eventType.campaign", "com.adobe.eventSource.responseContent").d(MapsKt.mapOf(TuplesKt.to("registrationstatus", Boolean.valueOf(registrationStatus)))).a());
    }

    private final String e(Locale locale) {
        String string;
        String strReplace$default;
        return (locale == null || (string = locale.toString()) == null || (strReplace$default = StringsKt.replace$default(string, '_', '-', false, 4, (Object) null)) == null) ? "" : strReplace$default;
    }

    private final String f(String input) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charsetForName = Charset.forName("iso-8859-1");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = input.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes, 0, bytes.length);
        StringBuilder sb2 = new StringBuilder();
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "md.digest()");
        for (byte b : bArrDigest) {
            sb2.append(String.format("%02x", Byte.valueOf(b)));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    private final boolean g(String registrationInfoHash) {
        v vVar = this.dataStore;
        if (vVar == null) {
            t.a("CampaignClassicExtension", "RegistrationManager", "hasRegistrationInfoChanged - Cannot get registration info, Data store is not available.", new Object[0]);
            return true;
        }
        if (!Intrinsics.areEqual(registrationInfoHash, vVar.getString("ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH", null))) {
            return true;
        }
        t.e("CampaignClassicExtension", "RegistrationManager", "hasRegistrationInfoChanged - Registration information has not changed in Data store.", new Object[0]);
        return false;
    }

    private final String h(String registrationToken, String integrationKey, String userKey, String additionalParameters) {
        String strB = p.b(registrationToken);
        String strB2 = p.b(integrationKey);
        String strB3 = p.b(userKey);
        ld.j jVar = this.deviceInfoService;
        String strT = jVar != null ? jVar.t() : null;
        if (strT == null) {
            strT = "";
        }
        String strB4 = p.b(strT);
        ld.j jVar2 = this.deviceInfoService;
        String device = jVar2 != null ? jVar2.getDevice() : null;
        if (device == null) {
            device = "";
        }
        String strB5 = p.b(device);
        ld.j jVar3 = this.deviceInfoService;
        String strB6 = jVar3 != null ? jVar3.b() : null;
        if (strB6 == null) {
            strB6 = "";
        }
        String strB7 = p.b(strB6);
        ld.j jVar4 = this.deviceInfoService;
        String strL = jVar4 != null ? jVar4.l() : null;
        if (strL == null) {
            strL = "";
        }
        String strB8 = p.b(strL);
        ld.j jVar5 = this.deviceInfoService;
        String strK = jVar5 != null ? jVar5.k() : null;
        String strB9 = p.b(strK != null ? strK : "");
        String strB10 = p.b("android");
        StringBuilder sb2 = new StringBuilder();
        ld.j jVar6 = this.deviceInfoService;
        sb2.append(jVar6 != null ? jVar6.p() : null);
        sb2.append(' ');
        ld.j jVar7 = this.deviceInfoService;
        sb2.append(jVar7 != null ? jVar7.q() : null);
        String strB11 = p.b(sb2.toString());
        ld.j jVar8 = this.deviceInfoService;
        String str = String.format("registrationToken=%s&mobileAppUuid=%s&userKey=%s&deviceImei=%s&deviceName=%s&deviceModel=%s&deviceBrand=%s&deviceManufacturer=%s&osName=%s&osVersion=%s&osLanguage=%s&additionalParams=%s", strB, strB2, strB3, strB4, strB5, strB7, strB8, strB9, strB10, strB11, p.b(e(jVar8 != null ? jVar8.n() : null)), p.b(additionalParameters));
        Intrinsics.checkNotNullExpressionValue(str, "format(\n            Camp…onalParameters)\n        )");
        return str;
    }

    private final void j(String requestUrl, String payload, int requestTimeout, final String registrationHash) {
        if (this.networkService == null) {
            t.a("CampaignClassicExtension", "RegistrationManager", "sendRegistrationRequest - Cannot send request, Network service is not available.", new Object[0]);
            d(false);
            return;
        }
        Map<String, String> mapB = b(payload);
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = payload.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        x xVar = new x(requestUrl, r.POST, bytes, mapB, requestTimeout, requestTimeout);
        t.e("CampaignClassicExtension", "RegistrationManager", "sendRegistrationRequest - Registration request was sent with url " + requestUrl, new Object[0]);
        this.networkService.a(xVar, new w() { // from class: tc.g
            @Override // ld.w
            public final void a(o oVar) {
                h.k(this.a, registrationHash, oVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(h hVar, String str, o oVar) {
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        if (oVar == null) {
            t.f("CampaignClassicExtension", "RegistrationManager", "sendRegistrationRequest - Internet connection is not available. Registration request failed.", new Object[0]);
            hVar.d(false);
            return;
        }
        if (oVar.getResponseCode() == 200) {
            t.a("CampaignClassicExtension", "RegistrationManager", "sendRegistrationRequest - Registration successful.", new Object[0]);
            hVar.d(true);
            hVar.l(str);
        } else {
            t.f("CampaignClassicExtension", "RegistrationManager", "sendRegistrationRequest - Unsuccessful Registration request with connection status " + oVar.getResponseCode(), new Object[0]);
            hVar.d(false);
        }
        oVar.close();
    }

    private final void l(String registrationHash) {
        if (this.dataStore == null) {
            t.a("CampaignClassicExtension", "RegistrationManager", "updateDataStoreWithRegistrationInfo - Cannot set registration info, data store is not available.", new Object[0]);
        } else if (registrationHash == null || StringsKt.isBlank(registrationHash)) {
            this.dataStore.remove("ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH");
        } else {
            this.dataStore.setString("ADOBEMOBILE_STOREDDEFAULTS_TOKENHASH", registrationHash);
        }
    }

    public final void c() {
        l(null);
    }

    public final void i(@NotNull Event event) {
        int i;
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        String strC = f.c(event);
        if (strC == null) {
            t.a("CampaignClassicExtension", "RegistrationManager", "registerDevice - Failed to process device registration request,device token is not available.", new Object[0]);
            d(false);
            return;
        }
        CampaignClassicConfiguration campaignClassicConfiguration = new CampaignClassicConfiguration(event, this.extensionApi);
        if (campaignClassicConfiguration.c() != MobilePrivacyStatus.OPT_IN) {
            t.a("CampaignClassicExtension", "RegistrationManager", "registerDevice - Failed to process device registration request,MobilePrivacyStatus is not optedIn.", new Object[0]);
            d(false);
            return;
        }
        String strB = campaignClassicConfiguration.b();
        if (strB == null) {
            t.a("CampaignClassicExtension", "RegistrationManager", "registerDevice - Failed to process device registration request,Marketing server is not configured.", new Object[0]);
            d(false);
            return;
        }
        String strA = campaignClassicConfiguration.a();
        if (strA == null) {
            t.a("CampaignClassicExtension", "RegistrationManager", "registerDevice - Failed to process device registration request,Integration key is not configured.", new Object[0]);
            d(false);
            return;
        }
        String strF = f.f(event);
        String string = "";
        if (strF == null) {
            strF = "";
        }
        String strC2 = d.c(f.a(event));
        ld.j jVar = this.deviceInfoService;
        String strF2 = null;
        String strT = jVar != null ? jVar.t() : null;
        if (strT != null) {
            string = new UUID(strT.hashCode(), strT.hashCode()).toString();
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (deviceUniqueId != nu…\n            \"\"\n        }");
        try {
            strF2 = f(strC + strF + strC2.hashCode() + string);
            i = 0;
        } catch (Exception e) {
            i = 0;
            t.a("CampaignClassicExtension", "RegistrationManager", "registerDevice - Failed to process device registration request,Cannot create registration info hash. Error " + e + ".message", new Object[0]);
        }
        if (!g(strF2)) {
            t.a("CampaignClassicExtension", "RegistrationManager", "registerDevice - Not sending device registration request,there is no change in registration info.", new Object[i]);
            d(true);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(strC2, "additionalParametersString");
        String strH = h(strC, strA, strF, strC2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("https://%s/nms/mobile/1/registerAndroid.jssp", Arrays.copyOf(new Object[]{strB}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        j(str, strH, campaignClassicConfiguration.d(), strF2);
    }
}
