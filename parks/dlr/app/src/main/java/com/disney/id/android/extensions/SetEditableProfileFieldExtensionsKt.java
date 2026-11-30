package com.disney.id.android.extensions;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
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
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\u001a>\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000b2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000\u001a\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002\u001a&\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0001H\u0002\u001a\u001a\u0010 \u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\rH\u0002\u001a\u001a\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u0010H\u0002\u001a\u001a\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u0012H\u0002\u001a\u0010\u0010&\u001a\u00020'2\u0006\u0010$\u001a\u00020\u000eH\u0002\u001a4\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0000\u001a\u0014\u0010)\u001a\u0004\u0018\u00010\u00142\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0002\u001a@\u0010+\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00142\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140.0.H\u0002\u001a:\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u000b2\u0006\u00100\u001a\u00020\u00012\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u000b2\b\u00102\u001a\u0004\u0018\u000103H\u0002\u001a:\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u000b2\u0006\u00100\u001a\u00020\u00012\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u000b2\b\u00102\u001a\u0004\u0018\u000105H\u0002\u001a\u001c\u00106\u001a\u0004\u0018\u00010\u00012\u0006\u00107\u001a\u00020\u00012\b\u00108\u001a\u0004\u0018\u00010\u0014H\u0000\u001a\u001e\u00109\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010:0\u001e2\u0006\u0010;\u001a\u00020\u0001H\u0002\u001aK\u0010<\u001a\u0004\u0018\u00010\u00012\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010>2\b\u0010?\u001a\u0004\u0018\u00010:2\u0006\u0010\u001f\u001a\u00020\u00012\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010>2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010BH\u0002¢\u0006\u0002\u0010C\u001a \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00010>2\b\u00108\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"(\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"(\u0010\u000f\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"(\u0010\u0011\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"ADDRESS_PREFIX", "", "EDITABLE_VALUE", "KEY_ADDRESSES", "KEY_NUMBER", "KEY_PHONES", "KEY_PREFERRED", "KEY_TYPE", "PHONE_PREFIX", "PROFILE_INPUT_PREFIX", "SIMPLE_FIELD_ACCESSORS", "", "Lkotlin/Function1;", "Lcom/disney/id/android/model/UpdateFieldsConfig;", "Lcom/disney/id/android/model/FieldConfig;", "ADDRESS_SUBFIELD_ACCESSORS", "Lcom/disney/id/android/model/AddressConfig;", "PHONE_SUBFIELD_ACCESSORS", "Lcom/disney/id/android/model/PhoneConfig;", "auditEditableProfileFields", "", "fields", IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;", "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "editableFieldConfig", "key", "update", "typeAndSubfield", "Lkotlin/Pair;", "prefix", "simpleFieldConfig", PassesResourceConstants.AffiliationConstants.NAME, "addressSubfieldConfig", "subfield", "config", "phoneSubfieldConfig", "isEditable", "", "buildUpdateProfileMap", "normalizeValue", "value", "addToTypeGroup", "", "groups", "", "buildAddressEntry", "type", "subfields", "existing", "Lcom/disney/id/android/core/guest/Address;", "buildPhoneEntry", "Lcom/disney/id/android/core/guest/Phone;", "profileFieldKeyFromInputName", "inputName", "sentProfile", "inputPathComponent", "", "component", "groupedFieldKey", "components", "", "index", "sentTypes", "allowedSubfields", "", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Collection;)Ljava/lang/String;", "sentEntryTypes", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSetEditableProfileFieldExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetEditableProfileFieldExtensions.kt\ncom/disney/id/android/extensions/SetEditableProfileFieldExtensionsKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n488#2,3:258\n491#2,4:262\n382#2,7:280\n1#3:261\n1#3:301\n216#4,2:266\n126#4:268\n153#4,2:269\n155#4:273\n126#4:274\n153#4,2:275\n155#4:279\n295#5,2:271\n295#5,2:277\n295#5,2:287\n295#5,2:289\n1617#5,9:291\n1869#5:300\n1870#5:302\n1626#5:303\n*S KotlinDebug\n*F\n+ 1 SetEditableProfileFieldExtensions.kt\ncom/disney/id/android/extensions/SetEditableProfileFieldExtensionsKt\n*L\n67#1:258,3\n67#1:262,4\n159#1:280,7\n254#1:301\n120#1:266,2\n131#1:268\n131#1:269,2\n131#1:273\n137#1:274\n137#1:275,2\n137#1:279\n132#1:271,2\n138#1:277,2\n217#1:287,2\n239#1:289,2\n254#1:291,9\n254#1:300\n254#1:302\n254#1:303\n*E\n"})
public final class SetEditableProfileFieldExtensionsKt {

    @NotNull
    private static final String ADDRESS_PREFIX = "address.";

    @NotNull
    private static final String EDITABLE_VALUE = "EDITABLE";

    @NotNull
    private static final String KEY_ADDRESSES = "addresses";

    @NotNull
    private static final String KEY_PHONES = "phones";

    @NotNull
    private static final String KEY_TYPE = "type";

    @NotNull
    private static final String PHONE_PREFIX = "phone.";

    @NotNull
    private static final String PROFILE_INPUT_PREFIX = "profile.";

    @NotNull
    private static final Map<String, Function1<UpdateFieldsConfig, FieldConfig>> SIMPLE_FIELD_ACCESSORS = MapsKt.mapOf(new Pair[]{TuplesKt.to("firstName", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$1
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getFirstName();
        }
    }), TuplesKt.to("gender", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$2
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getGender();
        }
    }), TuplesKt.to("languagePreference", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$3
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getLanguagePreference();
        }
    }), TuplesKt.to("lastName", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$4
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getLastName();
        }
    }), TuplesKt.to("middleName", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$5
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getMiddleName();
        }
    }), TuplesKt.to("prefix", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$6
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getPrefix();
        }
    }), TuplesKt.to("pronunciationName", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$7
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getPronunciationName();
        }
    }), TuplesKt.to("suffix", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$SIMPLE_FIELD_ACCESSORS$8
        public Object get(Object obj) {
            return ((UpdateFieldsConfig) obj).getSuffix();
        }
    })});

    @NotNull
    private static final String KEY_PREFERRED = "preferred";

    @NotNull
    private static final Map<String, Function1<AddressConfig, FieldConfig>> ADDRESS_SUBFIELD_ACCESSORS = MapsKt.mapOf(new Pair[]{TuplesKt.to("city", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$1
        public Object get(Object obj) {
            return ((AddressConfig) obj).getCity();
        }
    }), TuplesKt.to("country", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$2
        public Object get(Object obj) {
            return ((AddressConfig) obj).getCountry();
        }
    }), TuplesKt.to("line1", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$3
        public Object get(Object obj) {
            return ((AddressConfig) obj).getLine1();
        }
    }), TuplesKt.to("line2", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$4
        public Object get(Object obj) {
            return ((AddressConfig) obj).getLine2();
        }
    }), TuplesKt.to("line3", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$5
        public Object get(Object obj) {
            return ((AddressConfig) obj).getLine3();
        }
    }), TuplesKt.to(BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$6
        public Object get(Object obj) {
            return ((AddressConfig) obj).getPostalCode();
        }
    }), TuplesKt.to(KEY_PREFERRED, new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$7
        public Object get(Object obj) {
            return ((AddressConfig) obj).getPreferred();
        }
    }), TuplesKt.to("stateProvince", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$ADDRESS_SUBFIELD_ACCESSORS$8
        public Object get(Object obj) {
            return ((AddressConfig) obj).getStateProvince();
        }
    })});

    @NotNull
    private static final String KEY_NUMBER = "number";

    @NotNull
    private static final Map<String, Function1<PhoneConfig, FieldConfig>> PHONE_SUBFIELD_ACCESSORS = MapsKt.mapOf(new Pair[]{TuplesKt.to("countryCode", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$PHONE_SUBFIELD_ACCESSORS$1
        public Object get(Object obj) {
            return ((PhoneConfig) obj).getCountryCode();
        }
    }), TuplesKt.to("extension", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$PHONE_SUBFIELD_ACCESSORS$2
        public Object get(Object obj) {
            return ((PhoneConfig) obj).getExtension();
        }
    }), TuplesKt.to("internationalPrefix", new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$PHONE_SUBFIELD_ACCESSORS$3
        public Object get(Object obj) {
            return ((PhoneConfig) obj).getInternationalPrefix();
        }
    }), TuplesKt.to(KEY_NUMBER, new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$PHONE_SUBFIELD_ACCESSORS$4
        public Object get(Object obj) {
            return ((PhoneConfig) obj).getNumber();
        }
    }), TuplesKt.to(KEY_PREFERRED, new PropertyReference1Impl() { // from class: com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt$PHONE_SUBFIELD_ACCESSORS$5
        public Object get(Object obj) {
            return ((PhoneConfig) obj).getPreferred();
        }
    })});

    private static final void addToTypeGroup(String str, String str2, Object obj, Map<String, Map<String, Object>> map) {
        String strRemovePrefix = StringsKt.removePrefix(str, str2);
        String upperCase = StringsKt.substringBefore$default(strRemovePrefix, APCommerceConstants.POINT, (String) null, 2, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstringAfter = StringsKt.substringAfter(strRemovePrefix, APCommerceConstants.POINT, "");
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

    private static final FieldConfig addressSubfieldConfig(String str, AddressConfig addressConfig) {
        Function1<AddressConfig, FieldConfig> function1 = ADDRESS_SUBFIELD_ACCESSORS.get(str);
        if (function1 != null) {
            return (FieldConfig) function1.invoke(addressConfig);
        }
        return null;
    }

    @NotNull
    public static final Map<String, Object> auditEditableProfileFields(@NotNull Map<String, ? extends Object> map, @NotNull Guest guest, @Nullable SiteConfig siteConfig) {
        AgeBand ageBand;
        Compliance compliance;
        Map<AgeBand, AgeBandDetail> ageBands;
        AgeBandDetail ageBandDetail;
        Intrinsics.checkNotNullParameter(map, "fields");
        Intrinsics.checkNotNullParameter(guest, IdentityBridge.GUEST);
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

    @Nullable
    public static final Map<String, Object> buildUpdateProfileMap(@NotNull Map<String, ? extends Object> map, @NotNull Guest guest) {
        Object next;
        String upperCase;
        Object next2;
        String upperCase2;
        Intrinsics.checkNotNullParameter(map, "fields");
        Intrinsics.checkNotNullParameter(guest, IdentityBridge.GUEST);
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

    private static final String groupedFieldKey(List<String> list, Integer num, String str, List<String> list2, Collection<String> collection) {
        Object next;
        String str2;
        if (list.size() < 2) {
            return null;
        }
        String str3 = (String) inputPathComponent((String) CollectionsKt.last(list)).getFirst();
        Iterator<T> it = collection.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals((String) next, str3, true));
        String str4 = (String) next;
        if (str4 == null) {
            return null;
        }
        if (num != null) {
            str2 = (String) CollectionsKt.getOrNull(list2, num.intValue());
        } else {
            str2 = list2.size() == 1 ? list2.get(0) : null;
        }
        if (str2 == null) {
            return null;
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return str + lowerCase + APCommerceConstants.POINT + str4;
    }

    private static final Pair<String, Integer> inputPathComponent(String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, '[', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0 || !StringsKt.endsWith$default(str, "]", false, 2, (Object) null)) {
            return TuplesKt.to(str, (Object) null);
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iIndexOf$default + 1, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, StringsKt.toIntOrNull(strSubstring2));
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

    private static final FieldConfig phoneSubfieldConfig(String str, PhoneConfig phoneConfig) {
        Function1<PhoneConfig, FieldConfig> function1 = PHONE_SUBFIELD_ACCESSORS.get(str);
        if (function1 != null) {
            return (FieldConfig) function1.invoke(phoneConfig);
        }
        return null;
    }

    @Nullable
    public static final String profileFieldKeyFromInputName(@NotNull String str, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(str, "inputName");
        String string = StringsKt.trim(str).toString();
        if (StringsKt.startsWith(string, PROFILE_INPUT_PREFIX, true)) {
            string = string.substring(8);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        }
        String str2 = string;
        Object obj2 = null;
        if (str2.length() == 0) {
            return null;
        }
        List listSplit$default = StringsKt.split$default(str2, new String[]{APCommerceConstants.POINT}, false, 0, 6, (Object) null);
        Pair<String, Integer> pairInputPathComponent = inputPathComponent((String) listSplit$default.get(0));
        String str3 = (String) pairInputPathComponent.component1();
        Integer num = (Integer) pairInputPathComponent.component2();
        if (Intrinsics.areEqual(str3, "addresses")) {
            return groupedFieldKey(listSplit$default, num, ADDRESS_PREFIX, sentEntryTypes(obj, "addresses"), ADDRESS_SUBFIELD_ACCESSORS.keySet());
        }
        if (Intrinsics.areEqual(str3, "phones")) {
            return groupedFieldKey(listSplit$default, num, PHONE_PREFIX, sentEntryTypes(obj, "phones"), PHONE_SUBFIELD_ACCESSORS.keySet());
        }
        if (listSplit$default.size() != 1) {
            return null;
        }
        for (Object obj3 : SIMPLE_FIELD_ACCESSORS.keySet()) {
            if (StringsKt.equals((String) obj3, str3, true)) {
                obj2 = obj3;
                break;
            }
        }
        return (String) obj2;
    }

    private static final List<String> sentEntryTypes(Object obj, String str) {
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get(str) : null;
        List listEmptyList = obj2 instanceof List ? (List) obj2 : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : listEmptyList) {
            Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
            Object obj4 = map2 != null ? map2.get("type") : null;
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    private static final FieldConfig simpleFieldConfig(String str, UpdateFieldsConfig updateFieldsConfig) {
        Function1<UpdateFieldsConfig, FieldConfig> function1 = SIMPLE_FIELD_ACCESSORS.get(str);
        if (function1 != null) {
            return (FieldConfig) function1.invoke(updateFieldsConfig);
        }
        return null;
    }

    private static final Pair<String, String> typeAndSubfield(String str, String str2) {
        String strRemovePrefix = StringsKt.removePrefix(str, str2);
        String upperCase = StringsKt.substringBefore$default(strRemovePrefix, APCommerceConstants.POINT, (String) null, 2, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstringAfter = StringsKt.substringAfter(strRemovePrefix, APCommerceConstants.POINT, "");
        if (strSubstringAfter.length() == 0) {
            return null;
        }
        return TuplesKt.to(upperCase, strSubstringAfter);
    }
}
