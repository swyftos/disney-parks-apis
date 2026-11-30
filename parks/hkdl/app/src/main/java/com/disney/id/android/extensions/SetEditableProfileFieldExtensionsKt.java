package com.disney.id.android.extensions;

import com.disney.id.android.core.guest.Address;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.Phone;
import com.disney.id.android.core.guest.Profile;
import com.disney.id.android.model.AddressConfig;
import com.disney.id.android.model.AddressesFieldConfig;
import com.disney.id.android.model.AgeBand;
import com.disney.id.android.model.AgeBandDetail;
import com.disney.id.android.model.Compliance;
import com.disney.id.android.model.FieldConfig;
import com.disney.id.android.model.PhoneConfig;
import com.disney.id.android.model.PhonesFieldConfig;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.model.UpdateFieldsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a>\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0000\u001a\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002\u001a&\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001a\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020 H\u0002\u001a\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u0012H\u0002\u001a4\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u0014\u0010$\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0002\u001a@\u0010&\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u000b2\u001e\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0)0)H\u0002\u001a:\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010+\u001a\u00020\u00012\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002\u001a:\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010+\u001a\u00020\u00012\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010-\u001a\u0004\u0018\u000100H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"ADDRESS_PREFIX", "", "EDITABLE_VALUE", "KEY_ADDRESSES", "KEY_NUMBER", "KEY_PHONES", "KEY_PREFERRED", "KEY_TYPE", "PHONE_PREFIX", "auditEditableProfileFields", "", "", "fields", "guest", "Lcom/disney/id/android/core/guest/Guest;", "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "editableFieldConfig", "Lcom/disney/id/android/model/FieldConfig;", "key", "update", "Lcom/disney/id/android/model/UpdateFieldsConfig;", "typeAndSubfield", "Lkotlin/Pair;", "prefix", "simpleFieldConfig", "name", "addressSubfieldConfig", "subfield", "config", "Lcom/disney/id/android/model/AddressConfig;", "phoneSubfieldConfig", "Lcom/disney/id/android/model/PhoneConfig;", "isEditable", "", "buildUpdateProfileMap", "normalizeValue", "value", "addToTypeGroup", "", "groups", "", "buildAddressEntry", "type", "subfields", "existing", "Lcom/disney/id/android/core/guest/Address;", "buildPhoneEntry", "Lcom/disney/id/android/core/guest/Phone;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetEditableProfileFieldExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetEditableProfileFieldExtensions.kt\ncom/disney/id/android/extensions/SetEditableProfileFieldExtensionsKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,178:1\n488#2,3:179\n491#2,4:183\n382#2,7:201\n1#3:182\n216#4,2:187\n126#4:189\n153#4,2:190\n155#4:194\n126#4:195\n153#4,2:196\n155#4:200\n295#5,2:192\n295#5,2:198\n*S KotlinDebug\n*F\n+ 1 SetEditableProfileFieldExtensions.kt\ncom/disney/id/android/extensions/SetEditableProfileFieldExtensionsKt\n*L\n33#1:179,3\n33#1:183,4\n152#1:201,7\n113#1:187,2\n124#1:189\n124#1:190,2\n124#1:194\n130#1:195\n130#1:196,2\n130#1:200\n125#1:192,2\n131#1:198,2\n*E\n"})
public final class SetEditableProfileFieldExtensionsKt {
    private static final String ADDRESS_PREFIX = "address.";
    private static final String EDITABLE_VALUE = "EDITABLE";
    private static final String KEY_ADDRESSES = "addresses";
    private static final String KEY_NUMBER = "number";
    private static final String KEY_PHONES = "phones";
    private static final String KEY_PREFERRED = "preferred";
    private static final String KEY_TYPE = "type";
    private static final String PHONE_PREFIX = "phone.";

    private static final void addToTypeGroup(String str, String str2, Object obj, Map<String, Map<String, Object>> map) {
        String strRemovePrefix = StringsKt.removePrefix(str, str2);
        String upperCase = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstringAfter = StringsKt.substringAfter(strRemovePrefix, ".", "");
        if (strSubstringAfter.length() == 0) {
            return;
        }
        Map<String, Object> linkedHashMap = map.get(upperCase);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(upperCase, linkedHashMap);
        }
        linkedHashMap.put(strSubstringAfter, obj);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final FieldConfig addressSubfieldConfig(String str, AddressConfig addressConfig) {
        switch (str.hashCode()) {
            case -1294005119:
                if (str.equals(KEY_PREFERRED)) {
                    return addressConfig.getPreferred();
                }
                return null;
            case 3053931:
                if (str.equals("city")) {
                    return addressConfig.getCity();
                }
                return null;
            case 88617697:
                if (str.equals("stateProvince")) {
                    return addressConfig.getStateProvince();
                }
                return null;
            case 102977213:
                if (str.equals("line1")) {
                    return addressConfig.getLine1();
                }
                return null;
            case 102977214:
                if (str.equals("line2")) {
                    return addressConfig.getLine2();
                }
                return null;
            case 102977215:
                if (str.equals("line3")) {
                    return addressConfig.getLine3();
                }
                return null;
            case 957831062:
                if (str.equals("country")) {
                    return addressConfig.getCountry();
                }
                return null;
            case 2011152728:
                if (str.equals("postalCode")) {
                    return addressConfig.getPostalCode();
                }
                return null;
            default:
                return null;
        }
    }

    public static final Map<String, Object> auditEditableProfileFields(Map<String, ? extends Object> map, Guest guest, SiteConfig siteConfig) {
        AgeBand ageBand;
        Compliance compliance;
        Map<AgeBand, AgeBandDetail> ageBands;
        AgeBandDetail ageBandDetail;
        Intrinsics.checkNotNullParameter(map, "fields");
        Intrinsics.checkNotNullParameter(guest, "guest");
        Profile profile = guest.getProfile();
        if (profile == null || (ageBand = profile.getAgeBand()) == null) {
            ageBand = AgeBand.ADULT;
        }
        UpdateFieldsConfig update = (siteConfig == null || (compliance = siteConfig.getCompliance()) == null || (ageBands = compliance.getAgeBands()) == null || (ageBandDetail = ageBands.get(ageBand)) == null) ? null : ageBandDetail.getUpdate();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            FieldConfig fieldConfigEditableFieldConfig = editableFieldConfig(entry.getKey(), update);
            if (fieldConfigEditableFieldConfig != null ? isEditable(fieldConfigEditableFieldConfig) : false) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    private static final Map<String, Object> buildAddressEntry(String str, Map<String, ? extends Object> map, Address address) {
        Boolean preferred;
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("type", str)});
        linkedHashMapLinkedMapOf.putAll(map);
        if (!linkedHashMapLinkedMapOf.containsKey(KEY_PREFERRED)) {
            linkedHashMapLinkedMapOf.put(KEY_PREFERRED, Boolean.valueOf((address == null || (preferred = address.getPreferred()) == null) ? false : preferred.booleanValue()));
        }
        return linkedHashMapLinkedMapOf;
    }

    private static final Map<String, Object> buildPhoneEntry(String str, Map<String, ? extends Object> map, Phone phone) {
        Boolean preferred;
        String number;
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("type", str)});
        linkedHashMapLinkedMapOf.putAll(map);
        if (!linkedHashMapLinkedMapOf.containsKey(KEY_NUMBER) && phone != null && (number = phone.getNumber()) != null) {
            linkedHashMapLinkedMapOf.put(KEY_NUMBER, number);
        }
        if (!linkedHashMapLinkedMapOf.containsKey(KEY_PREFERRED)) {
            linkedHashMapLinkedMapOf.put(KEY_PREFERRED, Boolean.valueOf((phone == null || (preferred = phone.getPreferred()) == null) ? false : preferred.booleanValue()));
        }
        return linkedHashMapLinkedMapOf;
    }

    public static final Map<String, Object> buildUpdateProfileMap(Map<String, ? extends Object> map, Guest guest) {
        Object next;
        String upperCase;
        Object next2;
        String upperCase2;
        Intrinsics.checkNotNullParameter(map, "fields");
        Intrinsics.checkNotNullParameter(guest, "guest");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object objNormalizeValue = normalizeValue(entry.getValue());
            if (objNormalizeValue != null) {
                if (StringsKt.startsWith$default(key, ADDRESS_PREFIX, false, 2, (Object) null)) {
                    addToTypeGroup(key, ADDRESS_PREFIX, objNormalizeValue, linkedHashMap2);
                } else if (StringsKt.startsWith$default(key, PHONE_PREFIX, false, 2, (Object) null)) {
                    addToTypeGroup(key, PHONE_PREFIX, objNormalizeValue, linkedHashMap3);
                } else {
                    linkedHashMap.put(key, objNormalizeValue);
                }
            }
        }
        if (!linkedHashMap2.isEmpty()) {
            Profile profile = guest.getProfile();
            List<Address> addresses = profile != null ? profile.getAddresses() : null;
            if (addresses == null) {
                addresses = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                String str = (String) entry2.getKey();
                Map map2 = (Map) entry2.getValue();
                Iterator<T> it = addresses.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    String type = ((Address) next2).getType();
                    if (type != null) {
                        upperCase2 = type.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    } else {
                        upperCase2 = null;
                    }
                } while (!Intrinsics.areEqual(upperCase2, str));
                arrayList.add(buildAddressEntry(str, map2, (Address) next2));
            }
            linkedHashMap.put("addresses", arrayList);
        }
        if (!linkedHashMap3.isEmpty()) {
            Profile profile2 = guest.getProfile();
            List<Phone> phones = profile2 != null ? profile2.getPhones() : null;
            if (phones == null) {
                phones = CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap3.size());
            for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                String str2 = (String) entry3.getKey();
                Map map3 = (Map) entry3.getValue();
                Iterator<T> it2 = phones.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    String type2 = ((Phone) next).getType();
                    if (type2 != null) {
                        upperCase = type2.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    } else {
                        upperCase = null;
                    }
                } while (!Intrinsics.areEqual(upperCase, str2));
                arrayList2.add(buildPhoneEntry(str2, map3, (Phone) next));
            }
            linkedHashMap.put("phones", arrayList2);
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    private static final FieldConfig editableFieldConfig(String str, UpdateFieldsConfig updateFieldsConfig) {
        Map<String, PhoneConfig> type;
        PhoneConfig phoneConfig;
        Map<String, AddressConfig> type2;
        AddressConfig addressConfig;
        if (updateFieldsConfig == null) {
            return null;
        }
        if (StringsKt.startsWith$default(str, ADDRESS_PREFIX, false, 2, (Object) null)) {
            Pair<String, String> pairTypeAndSubfield = typeAndSubfield(str, ADDRESS_PREFIX);
            if (pairTypeAndSubfield == null) {
                return null;
            }
            String str2 = (String) pairTypeAndSubfield.component1();
            String str3 = (String) pairTypeAndSubfield.component2();
            AddressesFieldConfig addresses = updateFieldsConfig.getAddresses();
            if (addresses == null || (type2 = addresses.getType()) == null || (addressConfig = type2.get(str2)) == null) {
                return null;
            }
            return addressSubfieldConfig(str3, addressConfig);
        }
        if (!StringsKt.startsWith$default(str, PHONE_PREFIX, false, 2, (Object) null)) {
            return simpleFieldConfig(str, updateFieldsConfig);
        }
        Pair<String, String> pairTypeAndSubfield2 = typeAndSubfield(str, PHONE_PREFIX);
        if (pairTypeAndSubfield2 == null) {
            return null;
        }
        String str4 = (String) pairTypeAndSubfield2.component1();
        String str5 = (String) pairTypeAndSubfield2.component2();
        PhonesFieldConfig phones = updateFieldsConfig.getPhones();
        if (phones == null || (type = phones.getType()) == null || (phoneConfig = type.get(str4)) == null) {
            return null;
        }
        return phoneSubfieldConfig(str5, phoneConfig);
    }

    private static final boolean isEditable(FieldConfig fieldConfig) {
        String upperCase;
        String editable = fieldConfig.getEditable();
        if (editable != null) {
            upperCase = editable.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return Intrinsics.areEqual(upperCase, EDITABLE_VALUE);
    }

    private static final Object normalizeValue(Object obj) {
        Object obj2;
        String string;
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            string = StringsKt.trim((String) obj).toString();
            if (string.length() == 0) {
                obj2 = obj;
                obj2 = string;
                return null;
            }
        }
        obj2 = obj;
        obj2 = string;
        obj2 = obj;
        return obj2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final FieldConfig phoneSubfieldConfig(String str, PhoneConfig phoneConfig) {
        switch (str.hashCode()) {
            case -1477067101:
                if (str.equals("countryCode")) {
                    return phoneConfig.getCountryCode();
                }
                return null;
            case -1294005119:
                if (str.equals(KEY_PREFERRED)) {
                    return phoneConfig.getPreferred();
                }
                return null;
            case -1034364087:
                if (str.equals(KEY_NUMBER)) {
                    return phoneConfig.getNumber();
                }
                return null;
            case -612557761:
                if (str.equals("extension")) {
                    return phoneConfig.getExtension();
                }
                return null;
            case 968256192:
                if (str.equals("internationalPrefix")) {
                    return phoneConfig.getInternationalPrefix();
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final FieldConfig simpleFieldConfig(String str, UpdateFieldsConfig updateFieldsConfig) {
        switch (str.hashCode()) {
            case -1921067136:
                if (str.equals("pronunciationName")) {
                    return updateFieldsConfig.getPronunciationName();
                }
                return null;
            case -1459599807:
                if (str.equals("lastName")) {
                    return updateFieldsConfig.getLastName();
                }
                return null;
            case -1249512767:
                if (str.equals("gender")) {
                    return updateFieldsConfig.getGender();
                }
                return null;
            case -980110702:
                if (str.equals("prefix")) {
                    return updateFieldsConfig.getPrefix();
                }
                return null;
            case -891422895:
                if (str.equals("suffix")) {
                    return updateFieldsConfig.getSuffix();
                }
                return null;
            case -818219584:
                if (str.equals("middleName")) {
                    return updateFieldsConfig.getMiddleName();
                }
                return null;
            case 132835675:
                if (str.equals("firstName")) {
                    return updateFieldsConfig.getFirstName();
                }
                return null;
            case 576904787:
                if (str.equals("languagePreference")) {
                    return updateFieldsConfig.getLanguagePreference();
                }
                return null;
            default:
                return null;
        }
    }

    private static final Pair<String, String> typeAndSubfield(String str, String str2) {
        String strRemovePrefix = StringsKt.removePrefix(str, str2);
        String upperCase = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstringAfter = StringsKt.substringAfter(strRemovePrefix, ".", "");
        if (strSubstringAfter.length() == 0) {
            return null;
        }
        return TuplesKt.to(upperCase, strSubstringAfter);
    }
}
