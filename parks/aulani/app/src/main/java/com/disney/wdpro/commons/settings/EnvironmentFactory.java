package com.disney.wdpro.commons.settings;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.R;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EnvironmentFactory.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/commons/settings/EnvironmentFactory;", "", "()V", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EnvironmentFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final <T> Map<String, T> create(Context context, Class<T> cls) {
        return INSTANCE.create(context, cls);
    }

    @JvmStatic
    public static final <T> Map<String, T> create(Context context, Class<T> cls, int i) {
        return INSTANCE.create(context, cls, i);
    }

    @JvmStatic
    public static final <T> Map<String, T> create(Context context, Class<T> cls, int i, SecretConfig secretConfig) {
        return INSTANCE.create(context, cls, i, secretConfig);
    }

    @JvmStatic
    public static final <T> Map<String, T> create(Class<T> cls, String str, SecretConfig secretConfig) {
        return INSTANCE.create(cls, str, secretConfig);
    }

    /* JADX INFO: compiled from: EnvironmentFactory.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\n2\b\b\u0003\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J<\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0000\u0010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\n2\u0006\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\fH\u0002¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/settings/EnvironmentFactory$Companion;", "", "()V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "", "", "T", "context", "Landroid/content/Context;", "modelClass", "Ljava/lang/Class;", "jsonFile", "", "secretConfig", "Lcom/disney/wdpro/commons/settings/SecretConfig;", "jsonContent", "getRawAsString", "resId", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final <T> Map<String, T> create(Context context, Class<T> cls) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return create$default(this, context, cls, 0, null, 12, null);
        }

        @JvmStatic
        public final <T> Map<String, T> create(Context context, Class<T> cls, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            return create$default(this, context, cls, i, null, 8, null);
        }

        private Companion() {
        }

        public static /* synthetic */ Map create$default(Companion companion, Context context, Class cls, int i, SecretConfig secretConfig, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = R.raw.environments;
            }
            if ((i2 & 8) != 0) {
                secretConfig = null;
            }
            return companion.create(context, cls, i, secretConfig);
        }

        @JvmStatic
        public final <T> Map<String, T> create(Context context, Class<T> modelClass, int jsonFile, SecretConfig secretConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return create(modelClass, getRawAsString(context, jsonFile), secretConfig);
        }

        public static /* synthetic */ Map create$default(Companion companion, Class cls, String str, SecretConfig secretConfig, int i, Object obj) {
            if ((i & 4) != 0) {
                secretConfig = null;
            }
            return companion.create(cls, str, secretConfig);
        }

        @JvmStatic
        public final <T> Map<String, T> create(Class<T> modelClass, String jsonContent, SecretConfig secretConfig) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(jsonContent, "jsonContent");
            Gson gson = new Gson();
            Type type = new TypeToken<HashMap<String, T>>() { // from class: com.disney.wdpro.commons.settings.EnvironmentFactory$Companion$create$typeToken$1
            }.getType();
            boolean z = gson instanceof Gson;
            Object objFromJson = !z ? gson.fromJson(jsonContent, type) : GsonInstrumentation.fromJson(gson, jsonContent, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(jsonContent, typeToken.type)");
            HashMap map = (HashMap) objFromJson;
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) entry.getValue();
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, '.', (String) null, 2, (Object) null);
                String str2 = strSubstringBefore$default;
                if (str2 != null && !StringsKt.isBlank(str2) && strSubstringBefore$default.length() < str.length()) {
                    Object obj = map.get(strSubstringBefore$default);
                    Intrinsics.checkNotNull(obj);
                    LinkedTreeMap linkedTreeMap2 = new LinkedTreeMap();
                    linkedTreeMap2.putAll((LinkedTreeMap) obj);
                    linkedTreeMap2.putAll((Map) linkedTreeMap);
                    linkedTreeMap = linkedTreeMap2;
                }
                if (secretConfig != null && secretConfig.getLocalCouchbaseEnabled()) {
                    Map map3 = (Map) linkedTreeMap;
                    map3.put("syncGatewayUrl", secretConfig.getLocalCouchbaseUrl());
                    map3.put("syncGatewayDBSuffix", "-local");
                }
                String json = !z ? gson.toJson(linkedTreeMap) : GsonInstrumentation.toJson(gson, linkedTreeMap);
                map2.put(str, !z ? gson.fromJson(json, modelClass) : GsonInstrumentation.fromJson(gson, json, modelClass));
            }
            return map2;
        }

        private final String getRawAsString(Context context, int resId) {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "context.resources.openRawResource(resId)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        }
    }
}
