package com.disney.wdpro.profile_ui.model.address_form;

import com.disney.wdpro.service.business.UserApiClientImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/address_form/DefaultAddressCountryConfigProvider;", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfigProvider;", "<init>", "()V", "configs", "", "", "Lcom/disney/wdpro/profile_ui/model/address_form/AddressCountryConfig;", "getCountryConfigByCode", UserApiClientImpl.PARAM_COUNTRY_CODE_KEY, "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        Intrinsics.checkNotNullParameter(countryCode, UserApiClientImpl.PARAM_COUNTRY_CODE_KEY);
        AddressCountryConfig addressCountryConfig = this.configs.get(countryCode);
        if (addressCountryConfig != null) {
            return addressCountryConfig;
        }
        AddressCountryConfig addressCountryConfig2 = this.configs.get(AddressCountryConfig.AddressCountry.REST_OF_WORLD.getCountryCode());
        Intrinsics.checkNotNull(addressCountryConfig2);
        return addressCountryConfig2;
    }
}
