package p000;

import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.assaabloy.mobilekeys.endpointApi.dto.UpdateProperties;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.Adler32;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήήήςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0085 implements InterfaceC0195 {

    /* JADX INFO: renamed from: ВВ041204120412В0412, reason: contains not printable characters */
    private static final Logger f4120412041204120412 = LoggerFactory.getLogger((Class<?>) C0586.class);

    /* JADX INFO: renamed from: В0412041204120412В0412, reason: contains not printable characters */
    private final InterfaceC0605 f41304120412041204120412;

    /* JADX INFO: renamed from: В0412ВВВ04120412, reason: contains not printable characters */
    private final C0074 f414041204120412;

    /* JADX INFO: renamed from: ВВ0412ВВ04120412, reason: contains not printable characters */
    private final ApplicationProperty[] f415041204120412;

    /* JADX INFO: renamed from: ВВВВВ04120412, reason: contains not printable characters */
    private final MobileKeysCallback f41604120412;

    public C0085(InterfaceC0605 interfaceC0605, MobileKeysCallback mobileKeysCallback, C0074 c0074, ApplicationProperty... applicationPropertyArr) {
        this.f41304120412041204120412 = interfaceC0605;
        this.f41604120412 = mobileKeysCallback;
        this.f414041204120412 = c0074;
        this.f415041204120412 = applicationPropertyArr;
    }

    /* JADX INFO: renamed from: Ё04010401Ё0401Ё0401, reason: contains not printable characters */
    public static long m6330401040104010401(Map<EndpointApiProperty, String> map) {
        Adler32 adler32 = new Adler32();
        for (String str : map.values()) {
            if (str != null && !str.isEmpty()) {
                adler32.update(str.getBytes(Charset.forName(C0441.m1559040F040F040F("\u0004\u0004v^j", (char) (C0418.m1516046D046D046D() ^ 1672317593), (char) (C0420.m1522046D046D() ^ 831682818)))));
            }
        }
        return adler32.getValue();
    }

    /* JADX INFO: renamed from: ЁЁЁ04010401Ё0401, reason: contains not printable characters */
    private String m634040104010401() {
        return C0075.m5860401040104010401(this.f414041204120412.m5810401().getDirectDownloadURL(), this.f414041204120412.m5810401().getSeosId());
    }

    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457 */
    public InterfaceC0208 mo562045704570457() {
        String json;
        Map<EndpointApiProperty, String> mapM1209045504550455 = C0308.m1209045504550455(this.f414041204120412.m5810401(), this.f414041204120412.m58304550455045504550455(), this.f414041204120412.m5840455045504550455(), this.f415041204120412);
        String strM715042A042A042A042A = C0107.m715042A042A042A042A(mapM1209045504550455);
        if (!strM715042A042A042A042A.equals(this.f414041204120412.m58304550455045504550455().mo220804450445044504450445())) {
            try {
                Gson gson = new Gson();
                UpdateProperties updatePropertiesWithProperties = new UpdateProperties().withProperties(mapM1209045504550455);
                if (gson instanceof Gson) {
                    json = GsonInstrumentation.toJson(gson, updatePropertiesWithProperties);
                } else {
                    json = gson.toJson(updatePropertiesWithProperties);
                }
                C0578 c0578Mo2264040A040A040A040A040A = this.f41304120412041204120412.mo2264040A040A040A040A040A(m634040104010401(), json, InterfaceC0605.EnumC0606.f2728043F043F043F, this.f414041204120412.m58304550455045504550455().mo2224044504450445());
                if (!c0578Mo2264040A040A040A040A040A.m2253046C()) {
                    return new C0573(this.f41604120412, new ApiException(InternalErrorCode.INTERNAL_ERROR, C0441.m1557040F040F040F040F("Ocpufuw$kgptnn+\u0004v\u0003w0\u0005\u0007t\t\u000b\n7{\t~\u0001<", (char) (C0420.m1522046D046D() ^ 831683032), (char) (C0420.m1522046D046D() ^ 831682851), (char) (C0420.m1522046D046D() ^ 831682816)) + c0578Mo2264040A040A040A040A040A.m2251046C046C() + C0441.m1557040F040F040F040F("NC\u001e\u0019\u0014\u000bE=", (char) (C0418.m1516046D046D046D() ^ 1672317530), (char) (C0421.m1523046D046D046D046D() ^ (-2116079743)), (char) (C0419.m1520046D046D046D() ^ 402053598)) + c0578Mo2264040A040A040A040A040A.m2252046C()));
                }
                this.f414041204120412.m58304550455045504550455().mo2206040A(strM715042A042A042A042A);
                if (this.f414041204120412.m5810401().isPersonalized()) {
                    this.f414041204120412.m58304550455045504550455().mo221304450445044504450445(this.f414041204120412.m5810401().getSeosId(), System.currentTimeMillis());
                }
            } catch (C0554 e) {
                e.getMessage();
                return new C0573(this.f41604120412, new ApiException(InternalErrorCode.SERVER_COMMUNICATION_FAILED, e));
            }
        }
        return new C0573(this.f41604120412);
    }
}
