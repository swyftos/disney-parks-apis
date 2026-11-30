package com.disney.wdpro.my_plans_ui.model.transformer;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g0;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
public class ItineraryItemTransformerUtils {
    private final AuthenticationManager authenticationManager;

    @Inject
    public ItineraryItemTransformerUtils(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    private static t<Guest> cancelledGuestItem(final String str) {
        return new t() { // from class: com.disney.wdpro.my_plans_ui.model.transformer.a
            public final boolean apply(Object obj) {
                return str.equals(((Guest) obj).getXid());
            }
        };
    }

    private static k<Accommodation, Iterable<Guest>> transformAccommodationToIterableOfGuests() {
        return new k() { // from class: com.disney.wdpro.my_plans_ui.model.transformer.b
            public final Object apply(Object obj) {
                return ((Accommodation) obj).getGuests();
            }
        };
    }

    public boolean isGuestPartOfReservation(List<Accommodation> list) {
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        return (y.b(userMinimumProfile.getXid()) || list == null || list.isEmpty() || !g0.q(list).z(transformAccommodationToIterableOfGuests()).d(cancelledGuestItem(userMinimumProfile.getXid()))) ? false : true;
    }
}
