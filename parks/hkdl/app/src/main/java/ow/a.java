package ow;

import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestLocatorGroupsType;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.q;
import com.google.common.collect.u0;
import com.google.common.collect.u1;
import dl0.i;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class a {
    private final String cancelActivityReservationId;
    private final String confirmationNumber;
    private final q<ItineraryItem> customPredicate;
    private final DestinationCode destinationCode;
    private final Set<GuestLocatorGroupsType> guestLocatorGroups;
    private final List<GuestRole> guestRoles;
    private boolean includePastPlans;
    private final boolean invalidateCache;
    private final List<ItineraryItem> itineraryItems;
    private final ItineraryServiceCallSource itineraryServiceCallSource;
    private final List<ItineraryType> itineraryTypes;
    private boolean loggedGuestAndFamilyPlansOnly;
    private final boolean mockEnabled;
    private final int mockItemIndex;
    private final tw.a plansRequestType;
    private boolean withParticipantValidation;

    /* JADX INFO: renamed from: ow.a$a, reason: collision with other inner class name */
    public static class C0143a {
        private String cancelActivityReservationId;
        private String confirmationNumber;
        private q<ItineraryItem> customPredicate;
        private DestinationCode destinationCode;
        private boolean invalidateCache;
        private List<ItineraryItem> itineraryItems;
        private ItineraryServiceCallSource itineraryServiceCallSource;
        private List<ItineraryType> itineraryTypes;
        private boolean mockEnabled;
        private tw.a plansRequestType;
        private boolean withParticipantValidation;
        private Set<GuestLocatorGroupsType> guestLocatorGroups = u1.g(new GuestLocatorGroupsType[]{GuestLocatorGroupsType.MY_FAMILY, GuestLocatorGroupsType.GUEST_PASSES});
        private List<GuestRole> guestRoles = u0.k(new GuestRole[]{GuestRole.PARTICIPANT_GUEST_ROLE, GuestRole.OWNER_GUEST_ROLE});
        private boolean loggedGuestAndFamilyPlansOnly = true;
        private int mockItemIndex = -1;
        private boolean includePastPlans = true;

        public a q() {
            i.c(this.itineraryServiceCallSource, "itineraryServiceCallSource id cannot be null. If your team's name is not present on ItineraryServiceCallSource please contact Itinerary Team to add it.");
            return new a(this);
        }

        public C0143a r(DestinationCode destinationCode) {
            this.destinationCode = destinationCode;
            return this;
        }

        public C0143a s(Set<GuestLocatorGroupsType> set) {
            this.guestLocatorGroups = set;
            return this;
        }

        public C0143a t(GuestRole... guestRoleArr) {
            this.guestRoles = Arrays.asList(guestRoleArr);
            return this;
        }

        public C0143a u(boolean z) {
            this.invalidateCache = z;
            return this;
        }

        public C0143a v(List<ItineraryType> list) {
            this.itineraryTypes = list;
            return this;
        }

        public C0143a w(q<ItineraryItem> qVar) {
            this.customPredicate = qVar;
            return this;
        }

        public C0143a x(boolean z) {
            this.withParticipantValidation = z;
            return this;
        }

        public C0143a y(tw.a aVar) {
            this.plansRequestType = aVar;
            return this;
        }

        public C0143a z(ItineraryServiceCallSource itineraryServiceCallSource) {
            this.itineraryServiceCallSource = itineraryServiceCallSource;
            return this;
        }
    }

    private a(C0143a c0143a) {
        this.itineraryItems = c0143a.itineraryItems;
        this.invalidateCache = c0143a.invalidateCache;
        this.destinationCode = c0143a.destinationCode;
        this.guestLocatorGroups = c0143a.guestLocatorGroups;
        this.guestRoles = c0143a.guestRoles;
        this.itineraryTypes = c0143a.itineraryTypes;
        this.itineraryServiceCallSource = c0143a.itineraryServiceCallSource;
        this.confirmationNumber = c0143a.confirmationNumber;
        this.loggedGuestAndFamilyPlansOnly = c0143a.loggedGuestAndFamilyPlansOnly;
        this.withParticipantValidation = c0143a.withParticipantValidation;
        this.cancelActivityReservationId = c0143a.cancelActivityReservationId;
        this.mockEnabled = c0143a.mockEnabled;
        this.mockItemIndex = c0143a.mockItemIndex;
        this.plansRequestType = c0143a.plansRequestType;
        this.customPredicate = c0143a.customPredicate;
        this.includePastPlans = c0143a.includePastPlans;
    }
}
