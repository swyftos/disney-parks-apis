package com.disney.wdpro.commons.settings;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commons/settings/EnvironmentFactory;", "", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnvironmentFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commons/settings/EnvironmentFactory$Companion;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "modelClass", "Lcom/google/gson/InstanceCreator;", "instanceCreator", "", "jsonContent", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "", "b", "(Ljava/lang/Class;Lcom/google/gson/InstanceCreator;Ljava/lang/String;Lcom/disney/wdpro/commons/settings/f;)Ljava/util/Map;", "Lcom/google/gson/Gson;", "gson", "a", "(Lcom/google/gson/Gson;Ljava/lang/Class;Ljava/lang/String;Lcom/disney/wdpro/commons/settings/f;)Ljava/util/Map;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <T> Map<String, T> a(@NotNull Gson gson, @NotNull Class<T> modelClass, @NotNull String jsonContent, @Nullable f secretConfig) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(jsonContent, "jsonContent");
            Type type = new TypeToken<HashMap<String, LinkedTreeMap<String, Object>>>() { // from class: com.disney.wdpro.commons.settings.EnvironmentFactory$Companion$create$mapType$1
            }.getType();
            Object objFromJson = gson == null ? gson.fromJson(jsonContent, type) : GsonInstrumentation.fromJson(gson, jsonContent, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            HashMap map = (HashMap) objFromJson;
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) entry.getValue();
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, '.', (String) null, 2, (Object) null);
                if (strSubstringBefore$default != null && !StringsKt.isBlank(strSubstringBefore$default) && strSubstringBefore$default.length() < str.length()) {
                    Object obj = map.get(strSubstringBefore$default);
                    Intrinsics.checkNotNull(obj);
                    LinkedTreeMap linkedTreeMap2 = new LinkedTreeMap();
                    linkedTreeMap2.putAll((LinkedTreeMap) obj);
                    linkedTreeMap2.putAll(linkedTreeMap);
                    linkedTreeMap = linkedTreeMap2;
                }
                if (secretConfig != null && secretConfig.getLocalCouchbaseEnabled()) {
                    linkedTreeMap.put("syncGatewayUrl", secretConfig.getLocalCouchbaseUrl());
                    linkedTreeMap.put("syncGatewayDBSuffix", "-local");
                }
                String json = gson == null ? gson.toJson(linkedTreeMap) : GsonInstrumentation.toJson(gson, linkedTreeMap);
                map2.put(str, gson == null ? gson.fromJson(json, modelClass) : GsonInstrumentation.fromJson(gson, json, modelClass));
            }
            return map2;
        }

        @JvmStatic
        @NotNull
        public final <T> Map<String, T> b(@NotNull Class<T> modelClass, @Nullable InstanceCreator<T> instanceCreator, @NotNull String jsonContent, @Nullable f secretConfig) {
            Gson gson;
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(jsonContent, "jsonContent");
            if (instanceCreator == null || (gson = new GsonBuilder().registerTypeAdapter(modelClass, instanceCreator).create()) == null) {
                gson = new Gson();
            }
            return a(gson, modelClass, jsonContent, secretConfig);
        }

        private Companion() {
        }
    }
}
