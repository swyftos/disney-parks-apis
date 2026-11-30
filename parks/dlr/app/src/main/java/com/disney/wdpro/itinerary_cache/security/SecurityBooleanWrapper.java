package com.disney.wdpro.itinerary_cache.security;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class SecurityBooleanWrapper extends SecurityWrapper<Boolean> {
    public SecurityBooleanWrapper(EncryptionHelper encryptionHelper, boolean z) {
        super(encryptionHelper, Boolean.valueOf(z));
    }

    public SecurityBooleanWrapper(EncryptionHelper encryptionHelper) {
        super(encryptionHelper);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.itinerary_cache.security.SecurityWrapper
    public Boolean getValue() {
        Boolean bool = (Boolean) super.getValue();
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
