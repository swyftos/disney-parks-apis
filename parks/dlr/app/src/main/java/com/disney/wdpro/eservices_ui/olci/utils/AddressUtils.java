package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.service.model.Address;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0007J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/AddressUtils;", "", "<init>", "()V", "localeMap", "", "", "Ljava/util/Locale;", "countries", "", "[Ljava/lang/String;", "mixAddress", "Lcom/disney/wdpro/service/model/Address;", "currentAddress", "newAddress", "iso3CountryCodeToIso2CountryCode", "iso3CountryCode", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/AddressUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,59:1\n1#2:60\n13805#3,2:61\n*S KotlinDebug\n*F\n+ 1 AddressUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/AddressUtils\n*L\n16#1:61,2\n*E\n"})
public final class AddressUtils {
    public static final int $stable;

    @NotNull
    private static final String[] countries;

    @NotNull
    public static final AddressUtils INSTANCE = new AddressUtils();

    @NotNull
    private static Map<String, Locale> localeMap = new LinkedHashMap();

    static {
        String[] iSOCountries = Locale.getISOCountries();
        Intrinsics.checkNotNullExpressionValue(iSOCountries, "getISOCountries(...)");
        countries = iSOCountries;
        for (String str : iSOCountries) {
            Locale locale = new Locale("", str);
            Map<String, Locale> map = localeMap;
            String iSO3Country = locale.getISO3Country();
            Intrinsics.checkNotNullExpressionValue(iSO3Country, "getISO3Country(...)");
            String upperCase = iSO3Country.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            map.put(upperCase, locale);
        }
        $stable = 8;
    }

    private AddressUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String iso3CountryCodeToIso2CountryCode(@Nullable String iso3CountryCode) {
        Locale locale;
        if (iso3CountryCode != null && iso3CountryCode.length() == 2) {
            return iso3CountryCode;
        }
        if (iso3CountryCode == null || (locale = localeMap.get(iso3CountryCode)) == null) {
            return null;
        }
        return locale.getCountry();
    }

    @JvmStatic
    @NotNull
    public static final Address mixAddress(@Nullable Address currentAddress, @Nullable Address newAddress) {
        Address.AddressBuilder addressBuilder = new Address.AddressBuilder();
        if (currentAddress != null) {
            addressBuilder.setAddressId(currentAddress.getId() != null ? currentAddress.getId() : null);
            addressBuilder.setType(currentAddress.getType() != null ? currentAddress.getType() : null);
        }
        if (newAddress != null) {
            addressBuilder.setLine1(newAddress.getLine1() != null ? newAddress.getLine1() : null);
            addressBuilder.setLine2(newAddress.getLine2() != null ? newAddress.getLine2() : null);
            addressBuilder.setLine3(newAddress.getLine3() != null ? newAddress.getLine3() : null);
            addressBuilder.setPostalCode(newAddress.getPostalCode() != null ? newAddress.getPostalCode() : null);
            addressBuilder.setCountry(newAddress.getCountry() != null ? newAddress.getCountry() : null);
            addressBuilder.setCity(newAddress.getCity() != null ? newAddress.getCity() : null);
            addressBuilder.setStateOrProvince(newAddress.getStateOrProvince() != null ? newAddress.getStateOrProvince() : null);
        }
        return addressBuilder.build();
    }
}
