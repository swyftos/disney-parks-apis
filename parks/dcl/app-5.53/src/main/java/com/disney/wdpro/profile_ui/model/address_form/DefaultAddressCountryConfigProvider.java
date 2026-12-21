package com.disney.wdpro.profile_ui.model.address_form;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultAddressCountryConfigProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/DefaultAddressCountryConfigProvider;", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;", "()V", "configs", "", "", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "getCountryConfigByCode", "countryCode", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DefaultAddressCountryConfigProvider implements AddressCountryConfigProvider {
    private final Map<String, AddressCountryConfig> configs;

    public DefaultAddressCountryConfigProvider() {
        String countryCode = AddressCountryConfig.AddressCountry.US.getCountryCode();
        AddressCountryConfig.Companion companion = AddressCountryConfig.INSTANCE;
        Pair pair = TuplesKt.to(countryCode, companion.getUSConfigBuilder().build());
        Pair pair2 = TuplesKt.to(AddressCountryConfig.AddressCountry.CA.getCountryCode(), companion.getCAConfigBuilder().build());
        AddressCountryConfig.AddressCountry addressCountry = AddressCountryConfig.AddressCountry.UK;
        this.configs = MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(addressCountry.getCountryCode(), companion.getUKConfigBuilder().setCountryCode(addressCountry).build()), TuplesKt.to(AddressCountryConfig.AddressCountry.GB.getCountryCode(), companion.getUKConfigBuilder().build()), TuplesKt.to(AddressCountryConfig.AddressCountry.REST_OF_WORLD.getCountryCode(), companion.getRestOfTheWorldConfigBuilder().build())});
    }

    @Override // com.disney.wdpro.profile_ui.model.address_form.AddressCountryConfigProvider
    public AddressCountryConfig getCountryConfigByCode(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        AddressCountryConfig addressCountryConfig = this.configs.get(countryCode);
        if (addressCountryConfig != null) {
            return addressCountryConfig;
        }
        AddressCountryConfig addressCountryConfig2 = this.configs.get(AddressCountryConfig.AddressCountry.REST_OF_WORLD.getCountryCode());
        Intrinsics.checkNotNull(addressCountryConfig2);
        return addressCountryConfig2;
    }
}
