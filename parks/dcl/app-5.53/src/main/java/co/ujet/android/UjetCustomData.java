package co.ujet.android;

import android.os.Parcel;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.commons.libs.uson.TypeToken;
import co.ujet.android.commons.libs.uson.Uson;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nJ\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\r0\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\nJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\nJ*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00112\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00192\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J2\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00012\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J*\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J\u0016\u0010#\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010!\u001a\u00020$J2\u0010%\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\"\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001`\u000bJ*\u0010&\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u0011H\u0007J!\u0010'\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0015H\u0087\u0002J!\u0010'\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0011H\u0087\u0002J!\u0010'\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0017H\u0087\u0002J!\u0010'\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0019H\u0087\u0002J!\u0010'\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0087\u0002J \u0010(\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0007RT\u0010\b\u001aF\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\tj*\u0012\u0004\u0012\u00020\n\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001`\u000b`\u000b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006*"}, d2 = {"Lco/ujet/android/UjetCustomData;", "", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "ujetCustomData", "(Lco/ujet/android/UjetCustomData;)V", "data", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "map", "", "getMap", "()Ljava/util/Map;", "getBoolean", "", "key", "getData", "getDate", "Ljava/util/Date;", "getFloat", "", "getInt", "", "getString", "getURL", "put", "", PushTemplateConstants.ActionButtons.LABEL, "date", "invisibleToAgent", "value", "type", "putJsonObject", "Lorg/json/JSONObject;", "putObject", "putURL", "set", "setURL", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nUjetCustomData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetCustomData.kt\nco/ujet/android/UjetCustomData\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n216#2,2:225\n1#3:227\n*S KotlinDebug\n*F\n+ 1 UjetCustomData.kt\nco/ujet/android/UjetCustomData\n*L\n34#1:225,2\n*E\n"})
public final class UjetCustomData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();

    @SerializedName("data")
    private final HashMap<String, HashMap<String, Object>> data;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/UjetCustomData$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public UjetCustomData() {
        this.data = new HashMap<>();
    }

    public static /* synthetic */ void put$default(UjetCustomData ujetCustomData, String str, String str2, float f, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        ujetCustomData.put(str, str2, f, z);
    }

    public static /* synthetic */ void putURL$default(UjetCustomData ujetCustomData, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        ujetCustomData.putURL(str, str2, str3, z);
    }

    public final boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.data.containsKey(key)) {
            return false;
        }
        HashMap<String, Object> map = this.data.get(key);
        if (!Intrinsics.areEqual(map != null ? map.get("type") : null, "boolean")) {
            return false;
        }
        HashMap<String, Object> map2 = this.data.get(key);
        Object obj = map2 != null ? map2.get("value") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Map<String, Map<String, Object>> getData() {
        HashMap map = new HashMap();
        for (Map.Entry<String, HashMap<String, Object>> entry : this.data.entrySet()) {
            String key = entry.getKey();
            Map mapUnmodifiableMap = Collections.unmodifiableMap(entry.getValue());
            Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(value)");
            map.put(key, mapUnmodifiableMap);
        }
        Map<String, Map<String, Object>> mapUnmodifiableMap2 = Collections.unmodifiableMap(map);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap2, "unmodifiableMap(copy)");
        return mapUnmodifiableMap2;
    }

    public final Date getDate(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.data.containsKey(key)) {
            HashMap<String, Object> map = this.data.get(key);
            if (Intrinsics.areEqual(map != null ? map.get("type") : null, "date")) {
                HashMap<String, Object> map2 = this.data.get(key);
                if ((map2 != null ? map2.get("value") : null) instanceof Long) {
                    HashMap<String, Object> map3 = this.data.get(key);
                    Object obj = map3 != null ? map3.get("value") : null;
                    Long l = obj instanceof Long ? (Long) obj : null;
                    if (l != null) {
                        return new Date(l.longValue());
                    }
                    return null;
                }
                HashMap<String, Object> map4 = this.data.get(key);
                if ((map4 != null ? map4.get("value") : null) instanceof Date) {
                    HashMap<String, Object> map5 = this.data.get(key);
                    Object obj2 = map5 != null ? map5.get("value") : null;
                    if (obj2 instanceof Date) {
                        return (Date) obj2;
                    }
                    return null;
                }
                HashMap<String, Object> map6 = this.data.get(key);
                if ((map6 != null ? map6.get("value") : null) instanceof Double) {
                    HashMap<String, Object> map7 = this.data.get(key);
                    Object obj3 = map7 != null ? map7.get("value") : null;
                    Double d = obj3 instanceof Double ? (Double) obj3 : null;
                    if (d != null) {
                        return new Date((long) d.doubleValue());
                    }
                }
            }
        }
        return null;
    }

    public final float getFloat(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.data.containsKey(key)) {
            return 0.0f;
        }
        HashMap<String, Object> map = this.data.get(key);
        if (!Intrinsics.areEqual(map != null ? map.get("type") : null, "number")) {
            return 0.0f;
        }
        HashMap<String, Object> map2 = this.data.get(key);
        if ((map2 != null ? map2.get("value") : null) instanceof Double) {
            HashMap<String, Object> map3 = this.data.get(key);
            Object obj = map3 != null ? map3.get("value") : null;
            Double d = obj instanceof Double ? (Double) obj : null;
            if (d != null) {
                return (float) d.doubleValue();
            }
            return 0.0f;
        }
        HashMap<String, Object> map4 = this.data.get(key);
        if (!((map4 != null ? map4.get("value") : null) instanceof Float)) {
            return 0.0f;
        }
        HashMap<String, Object> map5 = this.data.get(key);
        Object obj2 = map5 != null ? map5.get("value") : null;
        Float f = obj2 instanceof Float ? (Float) obj2 : null;
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final int getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.data.containsKey(key)) {
            return 0;
        }
        HashMap<String, Object> map = this.data.get(key);
        if (!Intrinsics.areEqual(map != null ? map.get("type") : null, "number")) {
            return 0;
        }
        HashMap<String, Object> map2 = this.data.get(key);
        if ((map2 != null ? map2.get("value") : null) instanceof Double) {
            HashMap<String, Object> map3 = this.data.get(key);
            Object obj = map3 != null ? map3.get("value") : null;
            Double d = obj instanceof Double ? (Double) obj : null;
            if (d != null) {
                return (int) d.doubleValue();
            }
            return 0;
        }
        HashMap<String, Object> map4 = this.data.get(key);
        if (!((map4 != null ? map4.get("value") : null) instanceof Integer)) {
            return 0;
        }
        HashMap<String, Object> map5 = this.data.get(key);
        Object obj2 = map5 != null ? map5.get("value") : null;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "Collections.unmodifiableMap(HashMap<String, Any?>(getData()))", imports = {"java.util.Collections"}))
    public final Map<String, Object> getMap() {
        Map<String, Object> mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(getData()));
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(HashMap<String, Any?>(getData()))");
        return mapUnmodifiableMap;
    }

    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.data.containsKey(key)) {
            HashMap<String, Object> map = this.data.get(key);
            if (Intrinsics.areEqual(map != null ? map.get("type") : null, LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING)) {
                HashMap<String, Object> map2 = this.data.get(key);
                Object obj = map2 != null ? map2.get("value") : null;
                if (obj instanceof String) {
                    return (String) obj;
                }
            }
        }
        return null;
    }

    public final String getURL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.data.containsKey(key)) {
            HashMap<String, Object> map = this.data.get(key);
            if (Intrinsics.areEqual(map != null ? map.get("type") : null, "url")) {
                HashMap<String, Object> map2 = this.data.get(key);
                Object obj = map2 != null ? map2.get("value") : null;
                if (obj instanceof String) {
                    return (String) obj;
                }
            }
        }
        return null;
    }

    @JvmOverloads
    public final void put(String str, String str2, float f) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        put$default(this, str, str2, f, false, 8, (Object) null);
    }

    public final void putJsonObject(String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        String string = value == null ? value.toString() : JSONObjectInstrumentation.toString(value);
        INSTANCE.getClass();
        HashMap<String, Object> map = (HashMap) uson.deserialize(string, new TypeToken<HashMap<String, Object>>() { // from class: co.ujet.android.UjetCustomData$Companion$hashMapTypeToken$1
        });
        if (map != null) {
            this.data.put(key, map);
        }
    }

    public final void putObject(String key, HashMap<String, Object> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.data.put(key, value);
    }

    @JvmOverloads
    public final void putURL(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(str3, "value");
        putURL$default(this, str, str2, str3, false, 8, null);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "put(key, label, value)", imports = {}))
    public final void set(String key, String label, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        put$default(this, key, label, value, false, 8, (Object) null);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "putURL(key, label, value)", imports = {}))
    public final void setURL(String key, String label, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(value, "value");
        putURL$default(this, key, label, value, false, 8, null);
    }

    public UjetCustomData(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Uson uson = Uson.getInstance();
        Intrinsics.checkNotNullExpressionValue(uson, "getInstance()");
        INSTANCE.getClass();
        HashMap<String, HashMap<String, Object>> map = (HashMap) uson.deserialize(string, new TypeToken<HashMap<String, HashMap<String, Object>>>() { // from class: co.ujet.android.UjetCustomData$Companion$typeToken$1
        });
        if (map == null) {
            this.data = new HashMap<>();
        } else {
            this.data = map;
        }
    }

    public static /* synthetic */ void put$default(UjetCustomData ujetCustomData, String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        ujetCustomData.put(str, str2, i, z);
    }

    @JvmOverloads
    public final void put(String key, String label, float value, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        put(key, label, "number", Float.valueOf(value), invisibleToAgent);
    }

    @JvmOverloads
    public final void putURL(String key, String label, String value, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(value, "value");
        put(key, label, "url", value, invisibleToAgent);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "put(key, label, value)", imports = {}))
    public final void set(String key, String label, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        put$default(this, key, label, value, false, 8, (Object) null);
    }

    public static /* synthetic */ void put$default(UjetCustomData ujetCustomData, String str, String str2, String str3, Object obj, boolean z, int i, Object obj2) {
        if ((i & 16) != 0) {
            z = false;
        }
        ujetCustomData.put(str, str2, str3, obj, z);
    }

    @JvmOverloads
    public final void put(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        put$default(this, str, str2, i, false, 8, (Object) null);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "put(key, label, value)", imports = {}))
    public final void set(String key, String label, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(value, "value");
        put$default(this, key, label, value, false, 8, (Object) null);
    }

    public static /* synthetic */ void put$default(UjetCustomData ujetCustomData, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        ujetCustomData.put(str, str2, str3, z);
    }

    @JvmOverloads
    public final void put(String key, String label, int value, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        put(key, label, "number", Integer.valueOf(value), invisibleToAgent);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "put(key, label, date)", imports = {}))
    public final void set(String key, String label, Date date) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(date, "date");
        put$default(this, key, label, date, false, 8, (Object) null);
    }

    public static /* synthetic */ void put$default(UjetCustomData ujetCustomData, String str, String str2, Date date, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        ujetCustomData.put(str, str2, date, z);
    }

    @JvmOverloads
    public final void put(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(str3, "value");
        put$default(this, str, str2, str3, false, 8, (Object) null);
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "put(key, label, value)", imports = {}))
    public final void set(String key, String label, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        put$default(this, key, label, value, false, 8, (Object) null);
    }

    public static /* synthetic */ void put$default(UjetCustomData ujetCustomData, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        ujetCustomData.put(str, str2, z, z2);
    }

    @JvmOverloads
    public final void put(String str, String str2, String str3, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(obj, "value");
        put$default(this, str, str2, str3, obj, false, 16, null);
    }

    public UjetCustomData(UjetCustomData ujetCustomData) {
        Intrinsics.checkNotNullParameter(ujetCustomData, "ujetCustomData");
        this.data = new HashMap<>();
        for (Map.Entry<String, Map<String, Object>> entry : ujetCustomData.getData().entrySet()) {
            this.data.put(entry.getKey(), new HashMap<>(entry.getValue()));
        }
    }

    @JvmOverloads
    public final void put(String key, String label, String type, Object value, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        HashMap<String, Object> map = new HashMap<>();
        map.put(PushTemplateConstants.ActionButtons.LABEL, label);
        map.put("type", type);
        map.put("value", value);
        map.put("invisible_to_agent", Boolean.valueOf(invisibleToAgent));
        this.data.put(key, map);
    }

    @JvmOverloads
    public final void put(String key, String label, String value, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(value, "value");
        put(key, label, LaunchRulesEngineConstants.Transform.TRANSFORM_TO_STRING, value, invisibleToAgent);
    }

    @JvmOverloads
    public final void put(String str, String str2, Date date) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(date, "date");
        put$default(this, str, str2, date, false, 8, (Object) null);
    }

    @JvmOverloads
    public final void put(String key, String label, Date date, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        Intrinsics.checkNotNullParameter(date, "date");
        put(key, label, "date", Long.valueOf(date.getTime()), invisibleToAgent);
    }

    @JvmOverloads
    public final void put(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, PushTemplateConstants.ActionButtons.LABEL);
        put$default(this, str, str2, z, false, 8, (Object) null);
    }

    @JvmOverloads
    public final void put(String key, String label, boolean value, boolean invisibleToAgent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(label, PushTemplateConstants.ActionButtons.LABEL);
        put(key, label, "boolean", Boolean.valueOf(value), invisibleToAgent);
    }
}
