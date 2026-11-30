package hl0;

import android.net.Uri;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\nJ#\u0010\u001f\u001a\u00020\b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u001d2\u0006\u0010!\u001a\u00020\bH\u0001¢\u0006\u0004\b\"\u0010#R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'¨\u0006)"}, d2 = {"Lhl0/b0;", Utils.Str.EMPTY_STRING, "Lhl0/y;", "prefHelper", "<init>", "(Lhl0/y;)V", "Lhl0/c0;", "request", "Lorg/json/JSONObject;", "a", "(Lhl0/c0;)Lorg/json/JSONObject;", Utils.Str.EMPTY_STRING, "paramName", Utils.Str.EMPTY_STRING, "g", "(Ljava/lang/String;)Z", "Lhl0/o;", "e", "(Ljava/lang/String;)Lhl0/o;", Utils.Str.EMPTY_STRING, "c", "(Ljava/lang/String;)J", Utils.Str.EMPTY_STRING, "b", "()V", "urlString", "h", "(Ljava/lang/String;)V", "f", Utils.Str.EMPTY_STRING, "urlQueryParameters", "i", "(Ljava/util/Map;)Lorg/json/JSONObject;", "json", "d", "(Lorg/json/JSONObject;)Ljava/util/Map;", "Ljava/util/Map;", "Lhl0/y;", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<String, BranchUrlQueryParameter> urlQueryParameters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private y prefHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final SimpleDateFormat dateFormat;

    public b0(@NotNull y prefHelper) {
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
        this.dateFormat = new SimpleDateFormat(Utils.DateTime.DATE_TIME_FORMAT, Locale.getDefault());
        this.prefHelper = prefHelper;
        JSONObject jSONObjectR = prefHelper.R();
        Intrinsics.checkNotNullExpressionValue(jSONObjectR, "prefHelper.referringURLQueryParameters");
        this.urlQueryParameters = d(jSONObjectR);
        b();
    }

    private final JSONObject a(c0 request) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (request instanceof i0) {
            Map<String, BranchUrlQueryParameter> map = this.urlQueryParameters;
            t tVar = t.Gclid;
            BranchUrlQueryParameter branchUrlQueryParameter = map.get(tVar.getKey());
            if (branchUrlQueryParameter != null && branchUrlQueryParameter.getValue() != null && !Intrinsics.areEqual(branchUrlQueryParameter.getValue(), "bnc_no_value")) {
                long time = new Date().getTime();
                Date timestamp = branchUrlQueryParameter.getTimestamp();
                Long lValueOf = timestamp != null ? Long.valueOf(timestamp.getTime()) : null;
                long validityWindow = branchUrlQueryParameter.getValidityWindow() * 1000;
                if (lValueOf != null) {
                    if (branchUrlQueryParameter.getValidityWindow() != 0 && time >= lValueOf.longValue() + validityWindow) {
                        this.urlQueryParameters.remove(tVar.getKey());
                        this.prefHelper.N0(i(this.urlQueryParameters));
                        return jSONObject;
                    }
                    jSONObject.put(tVar.getKey(), branchUrlQueryParameter.getValue());
                    if (request instanceof i0) {
                        jSONObject.put(t.IsDeeplinkGclid.getKey(), branchUrlQueryParameter.getIsDeepLink());
                    }
                    branchUrlQueryParameter.f(false);
                    this.prefHelper.N0(i(this.urlQueryParameters));
                }
            }
        }
        return jSONObject;
    }

    private final void b() {
        String strP;
        Map<String, BranchUrlQueryParameter> map = this.urlQueryParameters;
        t tVar = t.Gclid;
        BranchUrlQueryParameter branchUrlQueryParameter = map.get(tVar.getKey());
        if ((branchUrlQueryParameter != null ? branchUrlQueryParameter.getValue() : null) != null || (strP = this.prefHelper.P()) == null || Intrinsics.areEqual(strP, "bnc_no_value")) {
            return;
        }
        BranchUrlQueryParameter branchUrlQueryParameter2 = new BranchUrlQueryParameter(tVar.getKey(), strP, new Date(), false, this.prefHelper.Q());
        Map<String, BranchUrlQueryParameter> map2 = this.urlQueryParameters;
        String key = tVar.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "Gclid.key");
        map2.put(key, branchUrlQueryParameter2);
        this.prefHelper.N0(i(this.urlQueryParameters));
        this.prefHelper.b();
        j.l("Updated old Gclid (" + strP + ") to new BranchUrlQueryParameter (" + branchUrlQueryParameter2 + ')');
    }

    private final long c(String paramName) {
        if (Intrinsics.areEqual(paramName, t.Gclid.getKey())) {
            return this.prefHelper.Q() / 1000;
        }
        return 0L;
    }

    private final BranchUrlQueryParameter e(String paramName) {
        BranchUrlQueryParameter branchUrlQueryParameter = this.urlQueryParameters.get(paramName);
        return branchUrlQueryParameter == null ? new BranchUrlQueryParameter(paramName, null, null, false, 0L, 30, null) : branchUrlQueryParameter;
    }

    private final boolean g(String paramName) {
        String lowerCase = paramName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return CollectionsKt.listOf(t.Gclid.getKey()).contains(lowerCase);
    }

    @NotNull
    public final Map<String, BranchUrlQueryParameter> d(@NotNull JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = json.keys();
            while (itKeys.hasNext()) {
                JSONObject jSONObject = json.getJSONObject(itKeys.next());
                BranchUrlQueryParameter branchUrlQueryParameter = new BranchUrlQueryParameter(null, null, null, false, 0L, 31, null);
                branchUrlQueryParameter.g(jSONObject.getString("name"));
                if (jSONObject.has("value")) {
                    branchUrlQueryParameter.j(jSONObject.getString("value"));
                }
                if (jSONObject.has("timestamp")) {
                    try {
                        try {
                            branchUrlQueryParameter.h(this.dateFormat.parse(jSONObject.getString("timestamp")));
                        } catch (ParseException e) {
                            e = e;
                            j.b("Caught JSONException when parsing referring URL query parameter timestamp " + e.getMessage());
                        }
                    } catch (ParseException e2) {
                        e = e2;
                    }
                }
                if (jSONObject.has("validityWindow")) {
                    branchUrlQueryParameter.i(jSONObject.getLong("validityWindow"));
                }
                if (jSONObject.has("isDeeplink")) {
                    branchUrlQueryParameter.f(jSONObject.getBoolean("isDeeplink"));
                } else {
                    branchUrlQueryParameter.f(false);
                }
                String name = branchUrlQueryParameter.getName();
                if (name != null) {
                    linkedHashMap.put(name, branchUrlQueryParameter);
                }
            }
        } catch (JSONException e3) {
            j.b("Caught JSONException when deserializing JSON for referring URL query parameters " + e3.getMessage());
        }
        return linkedHashMap;
    }

    @NotNull
    public final JSONObject f(@NotNull c0 request) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectA = a(request);
        if (jSONObjectA.length() > 0) {
            Iterator<String> itKeys = jSONObjectA.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Object obj = jSONObjectA.get(key);
                Intrinsics.checkNotNullExpressionValue(obj, "gclid.get(key)");
                linkedHashMap.put(key, obj);
            }
        }
        return new JSONObject(linkedHashMap);
    }

    public final void h(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (c.P().h0()) {
            j.a("Skipping referring URL query parameter parsing due to disabled tracking.");
            return;
        }
        Uri uri = Uri.parse(urlString);
        if (!uri.isHierarchical()) {
            j.a("Skipping referring URL query parameter parsing because the URI is not hierarchical. URI: " + urlString);
            return;
        }
        for (String originalParamName : uri.getQueryParameterNames()) {
            Intrinsics.checkNotNullExpressionValue(originalParamName, "originalParamName");
            String lowerCase = originalParamName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String queryParameter = uri.getQueryParameter(originalParamName);
            j.l("Found URL Query Parameter - Key: " + lowerCase + ", Value: " + queryParameter);
            if (g(lowerCase)) {
                BranchUrlQueryParameter branchUrlQueryParameterE = e(lowerCase);
                branchUrlQueryParameterE.j(queryParameter);
                branchUrlQueryParameterE.h(new Date());
                branchUrlQueryParameterE.f(true);
                if (branchUrlQueryParameterE.getValidityWindow() == 0) {
                    branchUrlQueryParameterE.i(c(lowerCase));
                }
                this.urlQueryParameters.put(lowerCase, branchUrlQueryParameterE);
            }
        }
        this.prefHelper.N0(i(this.urlQueryParameters));
        j.l("Current referringURLQueryParameters: " + this.prefHelper.R());
    }

    @NotNull
    public final JSONObject i(@NotNull Map<String, BranchUrlQueryParameter> urlQueryParameters) {
        Intrinsics.checkNotNullParameter(urlQueryParameters, "urlQueryParameters");
        JSONObject jSONObject = new JSONObject();
        try {
            for (BranchUrlQueryParameter branchUrlQueryParameter : urlQueryParameters.values()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", branchUrlQueryParameter.getName());
                Object value = branchUrlQueryParameter.getValue();
                if (value == null) {
                    value = JSONObject.NULL;
                }
                jSONObject2.put("value", value);
                Date timestamp = branchUrlQueryParameter.getTimestamp();
                jSONObject2.put("timestamp", timestamp != null ? this.dateFormat.format(timestamp) : null);
                jSONObject2.put("isDeeplink", branchUrlQueryParameter.getIsDeepLink());
                jSONObject2.put("validityWindow", branchUrlQueryParameter.getValidityWindow());
                jSONObject.put(String.valueOf(branchUrlQueryParameter.getName()), jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            j.b("Caught JSONException when serializing JSON for referring URL query parameters " + e.getMessage());
            return jSONObject;
        }
    }
}
