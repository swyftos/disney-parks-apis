package com.disney.wdpro.support.interceptors;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.InterceptException;
import com.disney.wdpro.httpclient.Request;
import com.disney.wdpro.httpclient.RequestInterceptor;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.httpclient.ResponseInterceptor;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\f\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000b\u001a\u0004\u0018\u00010\u0004*\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00152\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0016\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010#\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/support/interceptors/SHDRDataAbusePreventionInterceptor;", "", "Landroid/content/Context;", "context", "", "serviceBaseUrl", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "", "headerName", "getHeaderIgnoreCase", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "httpPath", "rawJson", "parseToSortedJson", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "extractAndSortTicketOwnerNames", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/Request;", "request", "", "intercept", "(Lcom/disney/wdpro/httpclient/Request;)V", "Lcom/disney/wdpro/httpclient/Response;", "response", "(Lcom/disney/wdpro/httpclient/Response;)V", "", "statusCode", "", "interceptResponse", "(I)Z", "shouldRetryRequest", "()Z", "Landroid/content/Context;", "Ljava/lang/String;", "", "randomKey", "[B", "getRandomKey", "()[B", "setRandomKey", "([B)V", "getHttpPath", "()Ljava/lang/String;", "setHttpPath", "(Ljava/lang/String;)V", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRDataAbusePreventionInterceptor implements RequestInterceptor, ResponseInterceptor {
    private static final String DEFAULT_SIGNATURE_DDP = "1nr09ciob6x3kp9tzjijdftk5krwttjuhvgqts3ztjajzz6icqod0xcx4yrgtddp";
    private static final String DEFAULT_SIGNATURE_LATEST = "e625tvy28g52oirx3g1z4fxgtt473y8tflzdimttjv12k8ip16mgd8cduolatest";
    private static final String DEFAULT_SIGNATURE_LT = "nq8i4l7ucjj6zeh6v9cxz0e12cprxzxjushtrsdf665q5rstr3vzlmcswwcr5glt";
    private static final String DEFAULT_SIGNATURE_PROD_SL = "votfpef22aqs44xs5of4uy4ie78q0z41ff7de7svmvm742rg69y30d9p7hcaprod";
    private static final String DEFAULT_SIGNATURE_STAGE = "u4i11mjw77b0hktggt2mezgrktsvbtyrlr5tmd4pmk9adixo383vu0z9n14stage";
    private static final String PUBLIC_KEY_DDP_LATEST_STAGE_LT = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxcARKBr+l5ZqhoCkJMV7BsLKbdCqOWQxK6WWM2f3F0b7Ge6BDUr6WIN9S53ofuK3fHWJp4IDAEGlHqstYVnd9h1jBGLXfOhw+bZCPNxXdgaFxI+gGtzFZwhLPh5RUOX5T7SWSFDNvAmCJymo3kIppqSuhhmVBr4Ue4y3LAH9cajO3k+92dG762FoGtuFu27yWGH5QGd3JWkv6SUqm0AiQ5qDI0KDk+zcZTfUGgzFfurBl7zfmB/xiQxOnN8/wB4za7JSFtVjX7ocTMnwNxRBy3l84cxxJFt/SyWy1NtEElVKnyfu+ikXNk7vyaB+DgyoQmQnkzRNzxjoyP1nlCGl/QIDAQAB";
    private static final String PUBLIC_KEY_PROD_SL = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx1lWQ03NeaBluTrvt2pyXNV8OToz5AiS9Ozbn0Mu2bJLG7WQpxXW+onSQd7yy13bodFl1v/grDtR73KNVGg8WqHFUU2HhYktUhThtzWybDxN3JjnAyNYp9uroyA7zBWnmxydQOIOe4AeJNqD9BA6GBmxgbnazaW9d2mu1lxIHEWcmP7SthsIDWfNfVVppHlWKh5neVA/7LMMxYBOoKYJqVa7QwGyD/Y8vMFQCBy7dZYifmwnhpcucIS3zxBzRkWUEUQDrqf8MNiglZ8eXyqpaXeEC1rRZl2vRAkaBm0hdG3TL+nWcS4b1Wc263lNJPuKLvRW+/l2ukmbEhLs26WvJwIDAQAB";
    public static final String VERIFY_SIGNATURE_TICKET_LIST_PATH = "/myplan-vas/ticket-list";
    private static final String X_ENCRYPTED_KEY = "x-encrypted-key";
    private static final String X_SIGNATURE = "x-signature";
    private final Context context;
    public String httpPath;
    public byte[] randomKey;
    private final String serviceBaseUrl;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnvironmentValue.values().length];
            try {
                iArr[EnvironmentValue.DEV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnvironmentValue.ALI_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnvironmentValue.ALI_STAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnvironmentValue.ALI_SL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnvironmentValue.PRODUCTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnvironmentValue.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public SHDRDataAbusePreventionInterceptor(Context context, String serviceBaseUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceBaseUrl, "serviceBaseUrl");
        this.context = context;
        this.serviceBaseUrl = serviceBaseUrl;
    }

    private final String extractAndSortTicketOwnerNames(String rawJson) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(rawJson).optJSONObject("data");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ticketInfos")) != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString("ticketOwnerName", "");
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            arrayList.add(strOptString);
                        }
                    }
                }
            }
            CollectionsKt.sort(arrayList);
            return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private final String getHeaderIgnoreCase(Map<String, ? extends List<String>> map, String str) {
        Object next;
        List<String> list;
        Iterator<T> it = map.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals((String) next, str, true));
        String str2 = (String) next;
        if (str2 == null || (list = map.get(str2)) == null) {
            return null;
        }
        return (String) CollectionsKt.firstOrNull((List) list);
    }

    private final String parseToSortedJson(String httpPath, String rawJson) {
        return StringsKt.contains((CharSequence) httpPath, (CharSequence) VERIFY_SIGNATURE_TICKET_LIST_PATH, true) ? extractAndSortTicketOwnerNames(rawJson) : "";
    }

    public final String getHttpPath() {
        String str = this.httpPath;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("httpPath");
        return null;
    }

    public final byte[] getRandomKey() {
        byte[] bArr = this.randomKey;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("randomKey");
        return null;
    }

    @Override // com.disney.wdpro.httpclient.RequestInterceptor
    public void intercept(Request request) throws InterceptException {
        String str;
        Intrinsics.checkNotNullParameter(request, "request");
        String path = request.getUrl().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        if (StringsKt.contains((CharSequence) path, (CharSequence) VERIFY_SIGNATURE_TICKET_LIST_PATH, true)) {
            setHttpPath(VERIFY_SIGNATURE_TICKET_LIST_PATH);
            SharedPreferenceUtility.remove(this.context, VERIFY_SIGNATURE_TICKET_LIST_PATH);
            SignatureUtils signatureUtils = SignatureUtils.INSTANCE;
            setRandomKey(signatureUtils.generateRandomKey());
            switch (WhenMappings.$EnumSwitchMapping$0[EnvironmentUtilKt.getCurrentEnvironment(this.serviceBaseUrl).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    str = PUBLIC_KEY_DDP_LATEST_STAGE_LT;
                    break;
                case 4:
                case 5:
                    str = PUBLIC_KEY_PROD_SL;
                    break;
                case 6:
                    str = "";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (str.length() == 0) {
                return;
            }
            request.putHeader(X_ENCRYPTED_KEY, signatureUtils.encryptRandomKey(getRandomKey(), signatureUtils.getPublicKeyFromString(str)));
        }
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public void intercept(Response response) throws InterceptException {
        boolean zAreEqual;
        String toSortedJson;
        Map headers;
        String headerIgnoreCase = null;
        if (TextUtils.isEmpty(String.valueOf(response != null ? response.getPayload() : null)) || this.randomKey == null) {
            return;
        }
        if (response != null && (headers = response.getHeaders()) != null) {
            headerIgnoreCase = getHeaderIgnoreCase(headers, X_SIGNATURE);
        }
        if (headerIgnoreCase == null || headerIgnoreCase.length() == 0) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[EnvironmentUtilKt.getCurrentEnvironment(this.serviceBaseUrl).ordinal()];
        if (i == 1) {
            zAreEqual = Intrinsics.areEqual(headerIgnoreCase, DEFAULT_SIGNATURE_DDP);
        } else if (i == 2) {
            zAreEqual = Intrinsics.areEqual(headerIgnoreCase, DEFAULT_SIGNATURE_LATEST);
        } else if (i != 3) {
            zAreEqual = (i == 4 || i == 5) ? Intrinsics.areEqual(headerIgnoreCase, DEFAULT_SIGNATURE_PROD_SL) : false;
        } else {
            zAreEqual = Intrinsics.areEqual(headerIgnoreCase, DEFAULT_SIGNATURE_STAGE);
        }
        if (zAreEqual) {
            SharedPreferenceUtility.putBoolean(this.context, VERIFY_SIGNATURE_TICKET_LIST_PATH, true);
            return;
        }
        String json = new Gson().toJson(response.getPayload());
        if (StringsKt.contains((CharSequence) getHttpPath(), (CharSequence) VERIFY_SIGNATURE_TICKET_LIST_PATH, true)) {
            Intrinsics.checkNotNull(json);
            toSortedJson = parseToSortedJson(VERIFY_SIGNATURE_TICKET_LIST_PATH, json);
        } else {
            toSortedJson = "";
        }
        SharedPreferenceUtility.putBoolean(this.context, VERIFY_SIGNATURE_TICKET_LIST_PATH, SignatureUtils.INSTANCE.verifySignature(toSortedJson, headerIgnoreCase, getRandomKey()));
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean interceptResponse(int statusCode) {
        return true;
    }

    public final void setHttpPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.httpPath = str;
    }

    public final void setRandomKey(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.randomKey = bArr;
    }

    @Override // com.disney.wdpro.httpclient.ResponseInterceptor
    public boolean shouldRetryRequest() {
        return false;
    }
}
