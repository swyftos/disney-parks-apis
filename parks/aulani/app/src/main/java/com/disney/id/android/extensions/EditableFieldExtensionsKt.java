package com.disney.id.android.extensions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.AgeBand;
import com.disney.id.android.EditableField;
import com.disney.id.android.OneID;
import com.disney.id.android.OneIDSCALPController;
import com.disney.wdpro.commons.deeplink.DeepLinkResortHybrid;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EditableFieldExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aB\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b*\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\f\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0002\u001a\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\tH\u0002\u001a\"\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\tH\u0002\u001a \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0000\u001a \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0000\u001a.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000e*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0000\u001a\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\tH\u0000\u001a\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d*\b\u0012\u0004\u0012\u00020\u00190\u000e\u001a\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00190\u000e\u001a\u001e\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b*\b\u0012\u0004\u0012\u00020\u00190\u000e\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006 "}, d2 = {"ageBands", "Lorg/json/JSONObject;", "Lcom/disney/id/android/OneIDSCALPController;", "getAgeBands", "(Lcom/disney/id/android/OneIDSCALPController;)Lorg/json/JSONObject;", "compliance", "getCompliance", "flattenAgeBandTypeFields", "", "", "", "fieldMap", "root", "defaultTypeKeys", "", "getAgeBand", "band", "getAgeBandFields", DeepLinkResortHybrid.MODE, "getEditableConfigFields", "ageBand", "getProfileContent", "Lcom/disney/id/android/OneID;", "jsonProfile", "getProfileFields", "Lcom/disney/id/android/EditableField;", "editableFieldMap", "getUpdateFields", "toJson", "Lcom/google/gson/JsonElement;", "toProfileJSON", "toProfileMap", "OneID_release"}, k = 2, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EditableFieldExtensionsKt {
    private static final JSONObject getCompliance(OneIDSCALPController oneIDSCALPController) {
        JSONObject siteConfig$OneID_release = oneIDSCALPController.getSiteConfig$OneID_release();
        if (siteConfig$OneID_release != null) {
            return siteConfig$OneID_release.getJSONObject(Keys.COMPLIANCE.getValue());
        }
        return null;
    }

    private static final JSONObject getAgeBands(OneIDSCALPController oneIDSCALPController) {
        JSONObject compliance = getCompliance(oneIDSCALPController);
        if (compliance != null) {
            return compliance.getJSONObject(Keys.AGE_BANDS.getValue());
        }
        return null;
    }

    static /* synthetic */ JSONObject getAgeBand$default(OneIDSCALPController oneIDSCALPController, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = AgeBand.ADULT.getValue();
        }
        return getAgeBand(oneIDSCALPController, str);
    }

    private static final JSONObject getAgeBand(OneIDSCALPController oneIDSCALPController, String str) {
        JSONObject ageBands = getAgeBands(oneIDSCALPController);
        if (ageBands != null) {
            return ageBands.getJSONObject(str);
        }
        return null;
    }

    static /* synthetic */ JSONObject getAgeBandFields$default(OneIDSCALPController oneIDSCALPController, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = AgeBand.ADULT.getValue();
        }
        if ((i & 2) != 0) {
            str2 = ConfigEditMode.UPDATE.getValue();
        }
        return getAgeBandFields(oneIDSCALPController, str, str2);
    }

    private static final JSONObject getAgeBandFields(OneIDSCALPController oneIDSCALPController, String str, String str2) {
        JSONObject ageBand = getAgeBand(oneIDSCALPController, str);
        if (ageBand != null) {
            return ageBand.getJSONObject(str2);
        }
        return null;
    }

    public static /* synthetic */ JSONObject getUpdateFields$default(OneIDSCALPController oneIDSCALPController, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = AgeBand.ADULT.getValue();
        }
        return getUpdateFields(oneIDSCALPController, str);
    }

    public static final JSONObject getUpdateFields(OneIDSCALPController oneIDSCALPController, String str) {
        Intrinsics.checkNotNullParameter(oneIDSCALPController, "<this>");
        Intrinsics.checkNotNullParameter(str, "ageBand");
        return getAgeBandFields(oneIDSCALPController, str, ConfigEditMode.UPDATE.getValue());
    }

    private static final Map<String, Object> flattenAgeBandTypeFields(OneIDSCALPController oneIDSCALPController, Map<String, ? extends Object> map, String str, List<String> list) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Function2<String, Map<String, ? extends Object>, Unit> function2 = new Function2<String, Map<String, ? extends Object>, Unit>() { // from class: com.disney.id.android.extensions.EditableFieldExtensionsKt$flattenAgeBandTypeFields$mapNestedFields$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Map<String, ? extends Object>) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(String str2, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(str2, "prefix");
                Intrinsics.checkNotNullParameter(map2, "fields");
                Map<String, Boolean> map3 = linkedHashMap;
                for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    Map map4 = value instanceof Map ? (Map) value : null;
                    if (map4 != null) {
                        Object obj = map4.get(Keys.EDITABLE.getValue());
                        String upperCase = Keys.EDITABLE.getValue().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        boolean zAreEqual = Intrinsics.areEqual(obj, upperCase);
                        boolean zAreEqual2 = Intrinsics.areEqual(key, Keys.TYPE.getValue());
                        if (zAreEqual && !zAreEqual2) {
                            Object obj2 = map4.get(Keys.REQUIRED.getValue());
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                            map3.put(str2 + "." + key, (Boolean) obj2);
                        }
                    }
                }
            }
        };
        boolean z = false;
        Map map2 = null;
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (Intrinsics.areEqual(key, Keys.DEFAULT.getValue())) {
                Map map3 = value instanceof Map ? (Map) value : null;
                if (map3 != null) {
                    Intrinsics.checkNotNull(map3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    map2 = map3;
                }
                z = true;
            } else {
                String str2 = str + "." + key;
                Map map4 = value instanceof Map ? (Map) value : null;
                if (map4 != null) {
                    Intrinsics.checkNotNull(map4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    function2.invoke(str2, map4);
                }
            }
        }
        if (linkedHashMap.isEmpty() && z) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str3 = str + "." + ((String) it.next());
                if (map2 != null) {
                    function2.invoke(str3, map2);
                }
            }
        }
        return linkedHashMap;
    }

    public static final Map<String, Object> getEditableConfigFields(OneIDSCALPController oneIDSCALPController, String str) {
        Intrinsics.checkNotNullParameter(oneIDSCALPController, "<this>");
        Intrinsics.checkNotNullParameter(str, "ageBand");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IgnoreKeys[] ignoreKeysArrValues = IgnoreKeys.values();
        ArrayList arrayList = new ArrayList(ignoreKeysArrValues.length);
        for (IgnoreKeys ignoreKeys : ignoreKeysArrValues) {
            arrayList.add(ignoreKeys.getValue());
        }
        ArrayList arrayList2 = arrayList;
        JSONObject updateFields = getUpdateFields(oneIDSCALPController, str);
        Map<String, Object> map = updateFields != null ? JSONExtensionsKt.toMap(updateFields) : null;
        if (map == null || map.isEmpty()) {
            return linkedHashMap;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!arrayList2.contains(entry.getKey()) && !Intrinsics.areEqual(entry.getKey(), Keys.ADDRESSES.getValue()) && !Intrinsics.areEqual(entry.getKey(), Keys.PHONES.getValue())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object value = entry2.getValue();
            Map map2 = value instanceof Map ? (Map) value : null;
            Object obj = map2 != null ? map2.get(Keys.EDITABLE.getValue()) : null;
            String upperCase = Keys.EDITABLE.getValue().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(obj, upperCase)) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap3.size()));
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            Object key = entry3.getKey();
            Object value2 = entry3.getValue();
            Map map3 = value2 instanceof Map ? (Map) value2 : null;
            Object obj2 = map3 != null ? map3.get(Keys.REQUIRED.getValue()) : null;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            linkedHashMap4.put(key, Boolean.valueOf(((Boolean) obj2).booleanValue()));
        }
        AddressType[] addressTypeArrValues = AddressType.values();
        ArrayList arrayList3 = new ArrayList(addressTypeArrValues.length);
        for (AddressType addressType : addressTypeArrValues) {
            arrayList3.add(addressType.getType());
        }
        ArrayList arrayList4 = arrayList3;
        Object obj3 = map.get(Keys.ADDRESSES.getValue());
        Map map4 = obj3 instanceof Map ? (Map) obj3 : null;
        Object obj4 = map4 != null ? map4.get(Keys.TYPE.getValue()) : null;
        Map map5 = obj4 instanceof Map ? (Map) obj4 : null;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        if (map5 != null) {
            String lowerCase = Keys.ADDRESSES.getValue().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap5 = flattenAgeBandTypeFields(oneIDSCALPController, map5, lowerCase, arrayList4);
        }
        PhoneType[] phoneTypeArrValues = PhoneType.values();
        ArrayList arrayList5 = new ArrayList(phoneTypeArrValues.length);
        for (PhoneType phoneType : phoneTypeArrValues) {
            arrayList5.add(phoneType.getType());
        }
        ArrayList arrayList6 = arrayList5;
        Object obj5 = map.get(Keys.PHONES.getValue());
        Map map6 = obj5 instanceof Map ? (Map) obj5 : null;
        Object obj6 = map6 != null ? map6.get(Keys.TYPE.getValue()) : null;
        Map map7 = obj6 instanceof Map ? (Map) obj6 : null;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        if (map7 != null) {
            String lowerCase2 = Keys.PHONES.getValue().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            linkedHashMap6 = flattenAgeBandTypeFields(oneIDSCALPController, map7, lowerCase2, arrayList6);
        }
        linkedHashMap.putAll(MapsKt.plus(MapsKt.plus(linkedHashMap4, linkedHashMap5), linkedHashMap6));
        return MapsKt.toMap(linkedHashMap);
    }

    public static final Map<String, Object> getProfileContent(OneID oneID, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(oneID, "<this>");
        Intrinsics.checkNotNullParameter(jSONObject, "jsonProfile");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Map<String, Object> map = JSONExtensionsKt.toMap(jSONObject);
            IgnoreKeys[] ignoreKeysArrValues = IgnoreKeys.values();
            ArrayList arrayList = new ArrayList(ignoreKeysArrValues.length);
            for (IgnoreKeys ignoreKeys : ignoreKeysArrValues) {
                arrayList.add(ignoreKeys.getValue());
            }
            ArrayList arrayList2 = arrayList;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!arrayList2.contains(entry.getKey())) {
                    String key = entry.getKey();
                    String lowerCase = Keys.ADDRESSES.getValue().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(key, lowerCase)) {
                        String key2 = entry.getKey();
                        String lowerCase2 = Keys.PHONES.getValue().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (!Intrinsics.areEqual(key2, lowerCase2)) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key3 = entry2.getKey();
                String lowerCase3 = Keys.ADDRESSES.getValue().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (Intrinsics.areEqual(key3, lowerCase3)) {
                    linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                }
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                String key4 = entry3.getKey();
                String lowerCase4 = Keys.PHONES.getValue().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (Intrinsics.areEqual(key4, lowerCase4)) {
                    linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                }
            }
            Function2<String, Map<String, ? extends Object>, Unit> function2 = new Function2<String, Map<String, ? extends Object>, Unit>() { // from class: com.disney.id.android.extensions.EditableFieldExtensionsKt$getProfileContent$flatten$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (Map<String, ? extends Object>) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Map<String, ? extends Object> map2) {
                    Intrinsics.checkNotNullParameter(str, "rootKey");
                    Intrinsics.checkNotNullParameter(map2, "fields");
                    String lowerCase5 = Keys.TYPE.getValue().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    Object obj = map2.get(str);
                    List list = obj instanceof List ? (List) obj : null;
                    if (list != null) {
                        ArrayList<Map> arrayList3 = new ArrayList();
                        for (Object obj2 : list) {
                            if (obj2 instanceof Map) {
                                arrayList3.add(obj2);
                            }
                        }
                        Map<String, Object> map3 = linkedHashMap;
                        for (Map map4 : arrayList3) {
                            Object obj3 = map4.get(lowerCase5);
                            String str2 = obj3 instanceof String ? (String) obj3 : null;
                            if (str2 != null) {
                                for (Map.Entry entry4 : map4.entrySet()) {
                                    String str3 = (String) entry4.getKey();
                                    Object value = entry4.getValue();
                                    if (!Intrinsics.areEqual(str3, lowerCase5)) {
                                        String upperCase = str2.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                        map3.put(str + "." + upperCase + "." + str3, value);
                                    }
                                }
                            }
                        }
                    }
                }
            };
            function2.invoke(Keys.ADDRESSES.getValue(), linkedHashMap3);
            function2.invoke(Keys.PHONES.getValue(), linkedHashMap4);
            return MapsKt.toMap(linkedHashMap);
        } catch (JSONException unused) {
            return MapsKt.toMap(linkedHashMap);
        }
    }

    public static final List<EditableField> getProfileFields(OneID oneID, JSONObject jSONObject, final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(oneID, "<this>");
        Intrinsics.checkNotNullParameter(jSONObject, "jsonProfile");
        Intrinsics.checkNotNullParameter(map, "editableFieldMap");
        final ArrayList arrayList = new ArrayList();
        Map<String, Object> profileContent = getProfileContent(oneID, jSONObject);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : profileContent.entrySet()) {
            if (map.keySet().contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
        for (String str : map.keySet()) {
            if (!mutableMap.containsKey(str)) {
                Object obj = JSONObject.NULL;
                Intrinsics.checkNotNullExpressionValue(obj, "NULL");
                mutableMap.put(str, obj);
            }
        }
        String value = Keys.ADDRESSES.getValue();
        String value2 = Keys.PHONES.getValue();
        IgnoreKeys[] ignoreKeysArrValues = IgnoreKeys.values();
        ArrayList arrayList2 = new ArrayList(ignoreKeysArrValues.length);
        for (IgnoreKeys ignoreKeys : ignoreKeysArrValues) {
            arrayList2.add(ignoreKeys.getValue());
        }
        ArrayList arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : mutableMap.entrySet()) {
            if (!arrayList3.contains(entry2.getKey()) && !StringsKt.contains$default((CharSequence) entry2.getKey(), value + ".", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) entry2.getKey(), value2 + ".", false, 2, (Object) null)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry3 : mutableMap.entrySet()) {
            if (StringsKt.contains$default((CharSequence) entry3.getKey(), value + ".", false, 2, (Object) null)) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry4 : mutableMap.entrySet()) {
            if (StringsKt.contains$default((CharSequence) entry4.getKey(), value2 + ".", false, 2, (Object) null)) {
                linkedHashMap4.put(entry4.getKey(), entry4.getValue());
            }
        }
        for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
            String str2 = (String) entry5.getKey();
            Object value3 = entry5.getValue();
            Object obj2 = map.get(str2);
            Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
            arrayList.add(new EditableField(str2, value3, bool != null ? bool.booleanValue() : false));
        }
        Function2<String, Map<String, ? extends Object>, Unit> function2 = new Function2<String, Map<String, ? extends Object>, Unit>() { // from class: com.disney.id.android.extensions.EditableFieldExtensionsKt$getProfileFields$addSubFields$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                invoke((String) obj3, (Map<String, ? extends Object>) obj4);
                return Unit.INSTANCE;
            }

            public final void invoke(String str3, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(str3, "root");
                Intrinsics.checkNotNullParameter(map2, "fieldMap");
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (String str4 : map2.keySet()) {
                    List listSplit$default = StringsKt.split$default(str4, new String[]{"."}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 3) {
                        String lowerCase = ((String) listSplit$default.get(0)).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                            String lowerCase3 = ((String) listSplit$default.get(1)).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            Object obj3 = map.get(str4);
                            Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                            boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                            Object obj4 = map2.get(str4);
                            if (obj4 == null) {
                                obj4 = JSONObject.NULL;
                            }
                            EditableField editableField = new EditableField(str4, obj4, zBooleanValue);
                            if (!linkedHashMap5.containsKey(lowerCase3)) {
                                linkedHashMap5.put(lowerCase3, new ArrayList());
                            }
                            List list = (List) linkedHashMap5.get(lowerCase3);
                            if (list != null) {
                                list.add(editableField);
                            }
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Map.Entry entry6 : linkedHashMap5.entrySet()) {
                    arrayList4.add(new EditableField((String) entry6.getKey(), (List) entry6.getValue(), false, 4, null));
                }
                arrayList.add(new EditableField(str3, arrayList4, false, 4, null));
            }
        };
        if (!linkedHashMap3.isEmpty()) {
            function2.invoke(value, linkedHashMap3);
        }
        if (!linkedHashMap4.isEmpty()) {
            function2.invoke(value2, linkedHashMap4);
        }
        return CollectionsKt.toList(arrayList);
    }

    public static final Map<String, Object> toProfileMap(List<EditableField> list) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(list, "<this>");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<EditableField> list2 = list;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            EditableField editableField = (EditableField) obj;
            if (!Intrinsics.areEqual(editableField.getId(), Keys.ADDRESSES.getValue()) && !Intrinsics.areEqual(editableField.getId(), Keys.PHONES.getValue())) {
                arrayList2.add(obj);
            }
        }
        ArrayList<EditableField> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            if (Intrinsics.areEqual(((EditableField) obj2).getId(), Keys.ADDRESSES.getValue())) {
                arrayList4.add(obj2);
            }
        }
        EditableField editableField2 = (EditableField) CollectionsKt.firstOrNull(arrayList4);
        ArrayList arrayList5 = null;
        Object value = editableField2 != null ? editableField2.getValue() : null;
        List list3 = value instanceof List ? (List) value : null;
        if (list3 != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : list3) {
                if (obj3 instanceof EditableField) {
                    arrayList6.add(obj3);
                }
            }
            arrayList = arrayList6;
        } else {
            arrayList = null;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : list2) {
            if (Intrinsics.areEqual(((EditableField) obj4).getId(), Keys.PHONES.getValue())) {
                arrayList7.add(obj4);
            }
        }
        EditableField editableField3 = (EditableField) CollectionsKt.firstOrNull(arrayList7);
        Object value2 = editableField3 != null ? editableField3.getValue() : null;
        List list4 = value2 instanceof List ? (List) value2 : null;
        if (list4 != null) {
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : list4) {
                if (obj5 instanceof EditableField) {
                    arrayList8.add(obj5);
                }
            }
            arrayList5 = arrayList8;
        }
        for (EditableField editableField4 : arrayList3) {
            linkedHashMap.put(editableField4.getName(), editableField4.getValue());
        }
        Function2<String, List<? extends EditableField>, Unit> function2 = new Function2<String, List<? extends EditableField>, Unit>() { // from class: com.disney.id.android.extensions.EditableFieldExtensionsKt$toProfileMap$mapComplexField$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj6, Object obj7) {
                invoke((String) obj6, (List<EditableField>) obj7);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, List<EditableField> list5) {
                Intrinsics.checkNotNullParameter(str, "rootKey");
                Intrinsics.checkNotNullParameter(list5, "fields");
                ArrayList arrayList9 = new ArrayList();
                for (EditableField editableField5 : list5) {
                    Object value3 = editableField5.getValue();
                    List list6 = value3 instanceof List ? (List) value3 : null;
                    if (list6 != null) {
                        ArrayList<EditableField> arrayList10 = new ArrayList();
                        for (Object obj6 : list6) {
                            if (obj6 instanceof EditableField) {
                                arrayList10.add(obj6);
                            }
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (EditableField editableField6 : arrayList10) {
                            linkedHashMap2.put(editableField6.getName(), editableField6.getValue());
                        }
                        linkedHashMap2.put(Keys.TYPE.getValue(), editableField5.getName());
                        arrayList9.add(MapsKt.toMap(linkedHashMap2));
                    }
                }
                linkedHashMap.put(str, CollectionsKt.toList(arrayList9));
            }
        };
        if (arrayList != null) {
            function2.invoke(Keys.ADDRESSES.getValue(), arrayList);
        }
        if (arrayList5 != null) {
            function2.invoke(Keys.PHONES.getValue(), arrayList5);
        }
        return linkedHashMap;
    }

    public static final JSONObject toProfileJSON(List<EditableField> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Map<String, Object> profileMap = toProfileMap(list);
        if (profileMap.isEmpty()) {
            return null;
        }
        return new JSONObject(profileMap);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.disney.id.android.extensions.EditableFieldExtensionsKt$toJson$jsonType$1] */
    public static final JsonElement toJson(List<EditableField> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        List<EditableField> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((EditableField) it.next()).toJSONObject$OneID_release());
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(JSONExtensionsKt.toMap((JSONObject) it2.next()));
        }
        return new GsonBuilder().serializeNulls().create().toJsonTree(arrayList3, new TypeToken<List<? extends Map<String, ? extends Object>>>() { // from class: com.disney.id.android.extensions.EditableFieldExtensionsKt$toJson$jsonType$1
        }.getType());
    }
}
