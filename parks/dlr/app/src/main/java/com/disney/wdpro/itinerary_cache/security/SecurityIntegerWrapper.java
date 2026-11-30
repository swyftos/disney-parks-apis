package com.disney.wdpro.itinerary_cache.security;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class SecurityIntegerWrapper extends SecurityWrapper<Integer> {
    public SecurityIntegerWrapper(EncryptionHelper encryptionHelper, int i) {
        super(encryptionHelper, Integer.valueOf(i));
    }

    public SecurityIntegerWrapper(EncryptionHelper encryptionHelper) {
        super(encryptionHelper);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.itinerary_cache.security.SecurityWrapper
    public Integer getValue() {
        Integer num = (Integer) super.getValue();
        return Integer.valueOf(num != null ? num.intValue() : 0);
    }
}
