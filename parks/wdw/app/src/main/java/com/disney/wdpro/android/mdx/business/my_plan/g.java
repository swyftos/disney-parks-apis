package com.disney.wdpro.android.mdx.business.my_plan;

import android.text.TextUtils;
import com.disney.wdpro.android.mdx.models.my_plan.GuestEnteredItem;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.FriendUtils;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import gp.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import oo.m;

/* JADX INFO: loaded from: classes32.dex */
public class g implements e {
    private final m facilityRepository;
    private final com.disney.wdpro.facilityui.manager.m facilityTypeContainer;
    private final FriendApiClient friendApiClient;
    private final com.disney.wdpro.android.mdx.business.my_plan.a myPlanApiClient;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$android$mdx$Constants$ItineraryType;

        static {
            int[] iArr = new int[jl.a.EnumC0037a.values().length];
            $SwitchMap$com$disney$wdpro$android$mdx$Constants$ItineraryType = iArr;
            try {
                iArr[jl.a.EnumC0037a.NON_BOOKABLE_ITINERARY_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$android$mdx$Constants$ItineraryType[jl.a.EnumC0037a.PERSONAL_SCHEDULE_ITINERARY_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$android$mdx$Constants$ItineraryType[jl.a.EnumC0037a.DINING_ITINERARY_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Inject
    public g(com.disney.wdpro.android.mdx.business.my_plan.a aVar, FriendApiClient friendApiClient, m mVar, com.disney.wdpro.facilityui.manager.m mVar2) {
        this.myPlanApiClient = aVar;
        this.friendApiClient = friendApiClient;
        this.facilityRepository = mVar;
        this.facilityTypeContainer = mVar2;
    }

    private List<Profile> q(List<Friend> list, Profile profile, List<Profile> list2) {
        ArrayList arrayListI = q1.i();
        for (Friend friend : list) {
            if (friend != null && friend.getXid() != null && !r(friend, list2)) {
                arrayListI.add(friend);
            }
        }
        if (profile.getXid() != null && !r(profile, list2)) {
            arrayListI.add(profile);
        }
        return arrayListI;
    }

    private boolean r(final Profile profile, List<Profile> list) {
        return g0.q(list).p(new t() { // from class: com.disney.wdpro.android.mdx.business.my_plan.f
            public final boolean apply(Object obj) {
                return ((Profile) obj).getXid().equals(profile.getXid());
            }
        }).d();
    }

    private List<Profile> t(List<Friend> list, Profile profile, List<Friend> list2) {
        ArrayList arrayListI = q1.i();
        if (!com.disney.wdpro.commons.utils.d.a(list2)) {
            Iterator<Friend> it = list2.iterator();
            while (it.hasNext()) {
                String xid = it.next().getXid();
                if (!TextUtils.isEmpty(xid)) {
                    if (TextUtils.equals(profile.getXid(), xid)) {
                        arrayListI.add(profile);
                    } else {
                        Friend friendByXid = FriendUtils.getFriendByXid(xid, list);
                        if (friendByXid != null) {
                            Profile profile2 = new Profile();
                            if (friendByXid.getAvatar() != null) {
                                profile2.setAvatar(friendByXid.getAvatar());
                            }
                            profile2.setDateOfBirth(friendByXid.getDateOfBirth());
                            profile2.setLastName(friendByXid.getLastName());
                            profile2.setFirstName(friendByXid.getFirstName());
                            profile2.setTitle(friendByXid.getTitle());
                            profile2.setSuffix(friendByXid.getSuffix());
                            profile2.setXid(friendByXid.getXid());
                            arrayListI.add(profile2);
                        }
                    }
                }
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.e
    public e.b k(ItineraryItem itineraryItem, boolean z) {
        s.s(itineraryItem);
        e.a aVar = new e.a();
        Facility facilityFindWithId = this.facilityRepository.findWithId(itineraryItem.getFacilityId());
        if (facilityFindWithId != null) {
            aVar.f(new v(facilityFindWithId, this.facilityRepository.k(facilityFindWithId.getId()), this.facilityTypeContainer.d(facilityFindWithId)));
        }
        aVar.e(this.facilityRepository.k(itineraryItem.getFacilityId()));
        try {
            FriendEntries friendEntriesRetrieveFriends = (z ? (FriendApiClient) this.friendApiClient.noCache() : this.friendApiClient).retrieveFriends();
            Profile profile = this.friendApiClient.getProfile();
            if (friendEntriesRetrieveFriends != null && profile != null) {
                List<Profile> listT = t(friendEntriesRetrieveFriends.getEntries(), profile, itineraryItem.getGuests());
                aVar.h(listT);
                aVar.g(q(friendEntriesRetrieveFriends.getEntries(), profile, listT));
            }
        } catch (IOException e) {
            e.getMessage();
        }
        e.b bVar = new e.b();
        bVar.setResult(aVar);
        return bVar;
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.e
    public e.d l(ItineraryItem itineraryItem, List<String> list) {
        boolean zI;
        s.s(itineraryItem);
        s.s(itineraryItem.getItineraryType());
        if (list == null) {
            list = itineraryItem.getGuestIds();
        }
        List<String> list2 = list;
        e.d dVar = new e.d();
        if (TextUtils.isEmpty(itineraryItem.getFacilityId()) || this.facilityRepository.findWithId(itineraryItem.getFacilityId()) == null || itineraryItem.getStartDateTime() == null || itineraryItem.getEndDateTime() == null || itineraryItem.getOwnerId() == null || list2.isEmpty()) {
            dVar.setException(new IllegalStateException("Invalid ItineraryItem or missing Facility!"));
            return dVar;
        }
        try {
            int i = a.$SwitchMap$com$disney$wdpro$android$mdx$Constants$ItineraryType[itineraryItem.getItineraryType().ordinal()];
            if (i == 1) {
                zI = this.myPlanApiClient.i(itineraryItem.getOwnerId(), itineraryItem.getStartDateTime(), itineraryItem.getEndDateTime(), list2, itineraryItem.getFacilityId(), itineraryItem.getSelfLink());
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("Trying to save ItineraryItem of type " + itineraryItem.getItineraryType() + " is not supported. ");
                }
                GuestEnteredItem guestEnteredItem = (GuestEnteredItem) itineraryItem;
                zI = this.myPlanApiClient.f(guestEnteredItem.getOwnerId(), guestEnteredItem.getStartDateTime(), guestEnteredItem.getEndDateTime(), list2, guestEnteredItem.getSelfLink(), guestEnteredItem.getLocation(), guestEnteredItem.getDescription(), guestEnteredItem.getName());
            }
            dVar.setResult(zI);
            return dVar;
        } catch (IOException e) {
            Objects.toString(itineraryItem.getItineraryType());
            dVar.setException(e);
            return dVar;
        }
    }

    @Override // com.disney.wdpro.android.mdx.business.my_plan.e
    public e.c o(ItineraryItem itineraryItem) {
        boolean zRemoveItineraryItem;
        s.s(itineraryItem);
        s.s(itineraryItem.getItineraryType());
        e.c cVar = new e.c();
        try {
            int i = a.$SwitchMap$com$disney$wdpro$android$mdx$Constants$ItineraryType[itineraryItem.getItineraryType().ordinal()];
            if (i == 1 || i == 2) {
                zRemoveItineraryItem = this.myPlanApiClient.removeItineraryItem(itineraryItem.getSelfLink());
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException("Trying to remove ItineraryItem of type " + itineraryItem.getItineraryType() + " is not supported.");
                }
                zRemoveItineraryItem = this.myPlanApiClient.m(itineraryItem.getId());
            }
            cVar.setResult(zRemoveItineraryItem);
            return cVar;
        } catch (Exception e) {
            cVar.setException(e);
            return cVar;
        }
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e noCache() {
        return null;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public e preload() {
        return null;
    }
}
