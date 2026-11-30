package com.disney.wdpro.itinerary_cache.model.util;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryGuestRoleEntity;
import com.disney.wdpro.itinerary_cache.model.wrapper.GuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryGuestWrapper;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryItemWrapper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.model.fnf.GroupClassificationType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ItineraryCacheUtils {
    public static /* synthetic */ boolean a(String str, ItineraryItemWrapper itineraryItemWrapper) {
        return isNDREValidForDashboard(itineraryItemWrapper.getItineraryItem().getType(), itineraryItemWrapper.getItineraryItem().getOwnerId().getValue(), str) || g0.q(itineraryItemWrapper.getGuests()).d(new t() { // from class: com.disney.wdpro.itinerary_cache.model.util.a
            public final boolean apply(Object obj) {
                return ItineraryCacheUtils.d((ItineraryGuestWrapper) obj);
            }
        });
    }

    public static void addVqParameter(List<ItineraryType> list) {
        ItineraryType itineraryType = ItineraryType.VIRTUAL_QUEUE_POSITION;
        if (list.contains(itineraryType)) {
            return;
        }
        list.add(itineraryType);
    }

    public static /* synthetic */ boolean b(Guest guest) {
        return guest.getGroupClassification() == null || guest.getGroupClassification().equals(GroupClassificationType.Companion.getGroupClassificationType(GroupClassificationType.TRAVELLING_PARTY.name()));
    }

    public static int compareStrings(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String)) {
            return obj.toString().compareTo(obj2.toString());
        }
        if (obj != null) {
            return 1;
        }
        return obj2 != null ? -1 : 0;
    }

    public static /* synthetic */ boolean d(ItineraryGuestWrapper itineraryGuestWrapper) {
        return isGuestParticipant(itineraryGuestWrapper.getRoles()) && g0.q(itineraryGuestWrapper.getGuests()).d(familyMemberWrapper());
    }

    public static /* synthetic */ boolean e(String str, ItineraryItem itineraryItem) {
        return isNDREValidForDashboard(itineraryItem.getType(), itineraryItem.getOwnerId(), str) || g0.q(itineraryItem.getParticipantGuests()).d(familyMember());
    }

    public static /* synthetic */ boolean f(GuestWrapper guestWrapper) {
        return guestWrapper.getGuestEntity().getGroupClassification() == null || guestWrapper.getGuestEntity().getGroupClassification().equals(GroupClassificationType.Companion.getGroupClassificationType(GroupClassificationType.TRAVELLING_PARTY.name()));
    }

    private static t<Guest> familyMember() {
        return new t() { // from class: com.disney.wdpro.itinerary_cache.model.util.d
            public final boolean apply(Object obj) {
                return ItineraryCacheUtils.b((Guest) obj);
            }
        };
    }

    private static t<GuestWrapper> familyMemberWrapper() {
        return new t() { // from class: com.disney.wdpro.itinerary_cache.model.util.c
            public final boolean apply(Object obj) {
                return ItineraryCacheUtils.f((GuestWrapper) obj);
            }
        };
    }

    public static List<ItineraryItem> filterPlansWithoutFamilyMembers(List<ItineraryItem> list, final String str) {
        return g0.q(list).k(new t() { // from class: com.disney.wdpro.itinerary_cache.model.util.f
            public final boolean apply(Object obj) {
                return ItineraryCacheUtils.e(str, (ItineraryItem) obj);
            }
        }).u();
    }

    public static List<ItineraryItemWrapper> getItemsForDashboard(List<ItineraryItemWrapper> list, final String str) {
        return q1.j(g0.q(list).k(new t() { // from class: com.disney.wdpro.itinerary_cache.model.util.e
            public final boolean apply(Object obj) {
                return ItineraryCacheUtils.a(str, (ItineraryItemWrapper) obj);
            }
        }).u());
    }

    public static String getSecuredStringValue(SecurityStringWrapper securityStringWrapper) {
        return securityStringWrapper == null ? "" : securityStringWrapper.getValue();
    }

    public static String getUserXid(AuthenticationManager authenticationManager) {
        if (authenticationManager == null || authenticationManager.getUserData() == null) {
            return null;
        }
        return ((UserMinimumProfile) authenticationManager.getUserData()).getXid();
    }

    private static boolean isGuestParticipant(Set<ItineraryGuestRoleEntity> set) {
        return g0.q(set).d(new t() { // from class: com.disney.wdpro.itinerary_cache.model.util.b
            public final boolean apply(Object obj) {
                return ((ItineraryGuestRoleEntity) obj).getRole().getValue().contains(Guest.Role.PARTICIPANT.name());
            }
        });
    }

    private static boolean isNDREValidForDashboard(String str, String str2, String str3) {
        return str3 != null && str3.equals(str2) && ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE.equals(ItineraryType.findType(str));
    }
}
