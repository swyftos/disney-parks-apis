package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.itinerary_cache.security.EncryptionHelper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.k;
import com.google.common.collect.e0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class SecurityUtils {
    private SecurityUtils() {
        throw new IllegalStateException("Utility class, do not instantiate.");
    }

    public static /* synthetic */ SecurityStringWrapper a(EncryptionHelper encryptionHelper, String str) {
        return new SecurityStringWrapper(encryptionHelper, str);
    }

    public static /* synthetic */ SecurityStringWrapper b(EncryptionHelper encryptionHelper, ItineraryItem itineraryItem) {
        return new SecurityStringWrapper(encryptionHelper, itineraryItem.getId());
    }

    public static List<SecurityStringWrapper> getSecureIds(List<String> list, final EncryptionHelper encryptionHelper) {
        return e0.p(list).y(new k() { // from class: com.disney.wdpro.itinerary_cache.model.util.g
            public final Object apply(Object obj) {
                return SecurityUtils.a(encryptionHelper, (String) obj);
            }
        }).t();
    }

    public static List<SecurityStringWrapper> getSecureIdsFromItineraryItems(List<ItineraryItem> list, final EncryptionHelper encryptionHelper) {
        return e0.p(list).y(new k() { // from class: com.disney.wdpro.itinerary_cache.model.util.h
            public final Object apply(Object obj) {
                return SecurityUtils.b(encryptionHelper, (ItineraryItem) obj);
            }
        }).t();
    }
}
