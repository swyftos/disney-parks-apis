package com.disney.id.android.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Profile;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.guest.Address;
import com.disney.id.android.core.guest.DisplayName;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.Phone;
import com.disney.id.android.model.AddressConfig;
import com.disney.id.android.model.AddressesFieldConfig;
import com.disney.id.android.model.AgeBand;
import com.disney.id.android.model.AgeBandDetail;
import com.disney.id.android.model.Compliance;
import com.disney.id.android.model.DisplayNameConfig;
import com.disney.id.android.model.FieldConfig;
import com.disney.id.android.model.PhoneConfig;
import com.disney.id.android.model.PhonesFieldConfig;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.model.UpdateFieldsConfig;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a$\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001aR\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0002\u001a\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0015H\u0002\u001a\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002\u001aN\u0010!\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0002\u001aR\u0010#\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010$\u001a\u0004\u0018\u00010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\t2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0002\u001aR\u0010(\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010)\u001a\u0004\u0018\u00010*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\t2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0002\u001aN\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010/\u001a\u0004\u0018\u00010\f2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0002\u001aB\u00100\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"KEY_DATA", C4Constants.LogDomain.DEFAULT, "KEY_REQUIRED", "ADDRESS_PREFIX", "PHONE_PREFIX", "FIELD_PROPOSED_DISPLAY_NAME", "TYPE_DEFAULT", "EDITABLE_VALUE", "ALLOWED_FIELDS", C4Constants.LogDomain.DEFAULT, "buildEditableProfileFieldsCanonicalJson", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;", "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "appendField", C4Constants.LogDomain.DEFAULT, "fieldName", "updateFields", "Lcom/disney/id/android/model/UpdateFieldsConfig;", "displayNameEnabled", C4Constants.LogDomain.DEFAULT, "data", C4Constants.LogDomain.DEFAULT, EditableProfileFieldExtensionsKt.KEY_REQUIRED, "simpleFieldConfig", "Lcom/disney/id/android/model/FieldConfig;", "config", "readSimpleProfileValue", "profile", "Lcom/disney/id/android/core/guest/Profile;", "appendSimpleField", "fieldConfig", "appendAddressField", "addressesConfig", "Lcom/disney/id/android/model/AddressesFieldConfig;", Profile.ADDRESSES, "Lcom/disney/id/android/core/guest/Address;", "appendPhoneField", "phonesConfig", "Lcom/disney/id/android/model/PhonesFieldConfig;", Profile.PHONES, "Lcom/disney/id/android/core/guest/Phone;", "appendIfEditable", "key", "value", "appendProposedDisplayName", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nEditableProfileFieldExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditableProfileFieldExtensions.kt\ncom/disney/id/android/extensions/EditableProfileFieldExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,206:1\n1869#2,2:207\n295#2,2:209\n295#2,2:211\n*S KotlinDebug\n*F\n+ 1 EditableProfileFieldExtensions.kt\ncom/disney/id/android/extensions/EditableProfileFieldExtensionsKt\n*L\n66#1:207,2\n147#1:209,2\n171#1:211,2\n*E\n"})
public final class EditableProfileFieldExtensionsKt {

    @NotNull
    private static final String ADDRESS_PREFIX = "address.";

    @NotNull
    private static final String EDITABLE_VALUE = "EDITABLE";

    @NotNull
    private static final String KEY_DATA = "data";

    @NotNull
    private static final String KEY_REQUIRED = "required";

    @NotNull
    private static final String PHONE_PREFIX = "phone.";

    @NotNull
    private static final String TYPE_DEFAULT = "DEFAULT";

    @NotNull
    private static final String FIELD_PROPOSED_DISPLAY_NAME = "proposedDisplayName";

    @NotNull
    private static final List<String> ALLOWED_FIELDS = CollectionsKt.listOf(new String[]{"firstName", "gender", "lastName", "middleName", "prefix", "suffix", "languagePreference", "pronunciationName", "address.billing", "address.home", "address.school", "address.shipping", "address.work", "phone.day", "phone.mobile", "phone.night", FIELD_PROPOSED_DISPLAY_NAME});

    private static final void appendAddressField(String str, AddressesFieldConfig addressesFieldConfig, List<Address> list, Map<String, Object> map, Map<String, Boolean> map2) {
        Map<String, AddressConfig> type;
        Object next;
        String upperCase;
        String upperCase2 = StringsKt.removePrefix(str, ADDRESS_PREFIX).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (addressesFieldConfig == null || (type = addressesFieldConfig.getType()) == null) {
            return;
        }
        AddressConfig addressConfig = type.get(upperCase2);
        if (addressConfig == null && (addressConfig = type.get(TYPE_DEFAULT)) == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String type2 = ((Address) next).getType();
            if (type2 != null) {
                upperCase = type2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
        } while (!Intrinsics.areEqual(upperCase, upperCase2));
        Address address = (Address) next;
        appendIfEditable(str + ".line1", addressConfig.getLine1(), address != null ? address.getLine1() : null, map, map2);
        appendIfEditable(str + ".line2", addressConfig.getLine2(), address != null ? address.getLine2() : null, map, map2);
        appendIfEditable(str + ".line3", addressConfig.getLine3(), address != null ? address.getLine3() : null, map, map2);
        appendIfEditable(str + ".city", addressConfig.getCity(), address != null ? address.getCity() : null, map, map2);
        appendIfEditable(str + ".stateProvince", addressConfig.getStateProvince(), address != null ? address.getStateProvince() : null, map, map2);
        appendIfEditable(str + ".postalCode", addressConfig.getPostalCode(), address != null ? address.getPostalCode() : null, map, map2);
        appendIfEditable(str + ".country", addressConfig.getCountry(), address != null ? address.getCountry() : null, map, map2);
        appendIfEditable(str + ".preferred", addressConfig.getPreferred(), address != null ? address.getPreferred() : null, map, map2);
    }

    private static final void appendField(String str, UpdateFieldsConfig updateFieldsConfig, Guest guest, boolean z, Map<String, Object> map, Map<String, Boolean> map2) {
        List phones;
        if (StringsKt.startsWith$default(str, ADDRESS_PREFIX, false, 2, (Object) null)) {
            AddressesFieldConfig addresses = updateFieldsConfig.getAddresses();
            com.disney.id.android.core.guest.Profile profile = guest.getProfile();
            phones = profile != null ? profile.getAddresses() : null;
            if (phones == null) {
                phones = CollectionsKt.emptyList();
            }
            appendAddressField(str, addresses, phones, map, map2);
            return;
        }
        if (!StringsKt.startsWith$default(str, PHONE_PREFIX, false, 2, (Object) null)) {
            if (Intrinsics.areEqual(str, FIELD_PROPOSED_DISPLAY_NAME)) {
                appendProposedDisplayName(guest, z, map, map2);
                return;
            } else {
                appendSimpleField(str, simpleFieldConfig(str, updateFieldsConfig), guest.getProfile(), map, map2);
                return;
            }
        }
        PhonesFieldConfig phones2 = updateFieldsConfig.getPhones();
        com.disney.id.android.core.guest.Profile profile2 = guest.getProfile();
        phones = profile2 != null ? profile2.getPhones() : null;
        if (phones == null) {
            phones = CollectionsKt.emptyList();
        }
        appendPhoneField(str, phones2, phones, map, map2);
    }

    private static final void appendIfEditable(String str, FieldConfig fieldConfig, Object obj, Map<String, Object> map, Map<String, Boolean> map2) {
        if (Intrinsics.areEqual(fieldConfig != null ? fieldConfig.getEditable() : null, EDITABLE_VALUE)) {
            map.put(str, obj);
            Boolean required = fieldConfig.getRequired();
            map2.put(str, Boolean.valueOf(required != null ? required.booleanValue() : false));
        }
    }

    private static final void appendPhoneField(String str, PhonesFieldConfig phonesFieldConfig, List<Phone> list, Map<String, Object> map, Map<String, Boolean> map2) {
        Map<String, PhoneConfig> type;
        Object next;
        String upperCase;
        String upperCase2 = StringsKt.removePrefix(str, PHONE_PREFIX).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        if (phonesFieldConfig == null || (type = phonesFieldConfig.getType()) == null) {
            return;
        }
        PhoneConfig phoneConfig = type.get(upperCase2);
        if (phoneConfig == null && (phoneConfig = type.get(TYPE_DEFAULT)) == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String type2 = ((Phone) next).getType();
            if (type2 != null) {
                upperCase = type2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
        } while (!Intrinsics.areEqual(upperCase, upperCase2));
        Phone phone = (Phone) next;
        appendIfEditable(str + ".number", phoneConfig.getNumber(), phone != null ? phone.getNumber() : null, map, map2);
        appendIfEditable(str + ".extension", phoneConfig.getExtension(), phone != null ? phone.getExtension() : null, map, map2);
        appendIfEditable(str + ".internationalPrefix", phoneConfig.getInternationalPrefix(), phone != null ? phone.getInternationalPrefix() : null, map, map2);
        appendIfEditable(str + ".countryCode", phoneConfig.getCountryCode(), phone != null ? phone.getCountryCode() : null, map, map2);
        appendIfEditable(str + ".preferred", phoneConfig.getPreferred(), phone != null ? phone.getPreferred() : null, map, map2);
    }

    private static final void appendProposedDisplayName(Guest guest, boolean z, Map<String, Object> map, Map<String, Boolean> map2) {
        if (z) {
            DisplayName displayName = guest.getDisplayName();
            map.put(FIELD_PROPOSED_DISPLAY_NAME, displayName != null ? displayName.getProposedDisplayName() : null);
            map2.put(FIELD_PROPOSED_DISPLAY_NAME, Boolean.TRUE);
        }
    }

    private static final void appendSimpleField(String str, FieldConfig fieldConfig, com.disney.id.android.core.guest.Profile profile, Map<String, Object> map, Map<String, Boolean> map2) {
        if (Intrinsics.areEqual(fieldConfig != null ? fieldConfig.getEditable() : null, EDITABLE_VALUE)) {
            map.put(str, readSimpleProfileValue(str, profile));
            Boolean required = fieldConfig.getRequired();
            map2.put(str, Boolean.valueOf(required != null ? required.booleanValue() : false));
        }
    }

    @NotNull
    public static final Map<String, Object> buildEditableProfileFieldsCanonicalJson(@NotNull Guest guest, @NotNull SiteConfig siteConfig) {
        AgeBand ageBand;
        Boolean enabled;
        Map<AgeBand, AgeBandDetail> ageBands;
        AgeBandDetail ageBandDetail;
        Intrinsics.checkNotNullParameter(guest, IdentityBridge.GUEST);
        Intrinsics.checkNotNullParameter(siteConfig, "siteConfig");
        com.disney.id.android.core.guest.Profile profile = guest.getProfile();
        if (profile == null || (ageBand = profile.getAgeBand()) == null) {
            ageBand = AgeBand.ADULT;
        }
        Compliance compliance = siteConfig.getCompliance();
        UpdateFieldsConfig update = (compliance == null || (ageBands = compliance.getAgeBands()) == null || (ageBandDetail = ageBands.get(ageBand)) == null) ? null : ageBandDetail.getUpdate();
        DisplayNameConfig displayName = siteConfig.getDisplayName();
        boolean zBooleanValue = (displayName == null || (enabled = displayName.getEnabled()) == null) ? false : enabled.booleanValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (update != null) {
            Iterator<T> it = ALLOWED_FIELDS.iterator();
            while (it.hasNext()) {
                appendField((String) it.next(), update, guest, zBooleanValue, linkedHashMap, linkedHashMap2);
            }
        }
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("data", linkedHashMap), TuplesKt.to(KEY_REQUIRED, linkedHashMap2)});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final String readSimpleProfileValue(String str, com.disney.id.android.core.guest.Profile profile) {
        switch (str) {
            case "pronunciationName":
                if (str.equals("pronunciationName") && profile != null) {
                    return profile.getPronunciationName();
                }
            case "lastName":
                if (str.equals("lastName") && profile != null) {
                    return profile.getLastName();
                }
            case "gender":
                if (str.equals("gender") && profile != null) {
                    return profile.getGender();
                }
            case "prefix":
                if (str.equals("prefix") && profile != null) {
                    return profile.getPrefix();
                }
            case "suffix":
                if (str.equals("suffix") && profile != null) {
                    return profile.getSuffix();
                }
            case "middleName":
                if (str.equals("middleName") && profile != null) {
                    return profile.getMiddleName();
                }
            case "firstName":
                if (str.equals("firstName") && profile != null) {
                    return profile.getFirstName();
                }
            case "languagePreference":
                if (str.equals("languagePreference") && profile != null) {
                    return profile.getLanguagePreference();
                }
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
}
