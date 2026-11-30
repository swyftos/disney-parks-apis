package com.disney.wdpro.reservations_linking_ui.manager;

import android.text.TextUtils;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.FriendEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.reservations_linking_ui.model.l;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import com.google.common.base.u;
import com.google.common.collect.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import oo.m;
import s60.k;

/* JADX INFO: loaded from: classes26.dex */
public class e implements d {
    private final k configuration;
    private final DiningApiClient diningApiClient;
    private final m facilityRepository;
    private final FriendApiClient friendApiClient;
    private final y60.a reservationApiClient;
    private final x time;
    private final y60.d userApiClient;
    private final Vendomatic vendomatic;

    class a implements com.google.common.base.k<Friend, Profile> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Profile apply(Friend friend) {
            return friend;
        }
    }

    @Inject
    public e(y60.a aVar, FriendApiClient friendApiClient, y60.d dVar, x xVar, m mVar, DiningApiClient diningApiClient, k kVar, Vendomatic vendomatic) {
        this.reservationApiClient = aVar;
        this.friendApiClient = friendApiClient;
        this.userApiClient = dVar;
        this.time = xVar;
        this.facilityRepository = mVar;
        this.diningApiClient = diningApiClient;
        this.configuration = kVar;
        this.vendomatic = vendomatic;
    }

    private Friend p(com.disney.wdpro.reservations_linking_ui.model.e eVar, List<Friend> list) {
        char c;
        Friend friend = null;
        char c2 = 0;
        for (Friend friend2 : list) {
            if (friend2.getFirstName() != null && eVar.getFirstName() != null && friend2.getFirstName().equalsIgnoreCase(eVar.getFirstName()) && friend2.getLastName() != null && eVar.getLastName() != null && friend2.getLastName().equalsIgnoreCase(eVar.getLastName())) {
                if (!("ADULT".equals(eVar.a()) && friend2.isAdult()) && (!"CHILD".equals(eVar.a()) || friend2.isAdult())) {
                    c = 0;
                } else if (!TextUtils.equals(friend2.getTitle(), eVar.getTitle())) {
                    c = 1;
                } else if (TextUtils.equals(friend2.getMiddleName(), eVar.getMiddleName())) {
                    c = (friend2.getSuffix() == null || eVar.getSuffix() == null || !friend2.getSuffix().equals(eVar.getSuffix())) ? (char) 7 : (char) 15;
                } else {
                    c = 3;
                }
                if (c > c2) {
                    friend = friend2;
                    c2 = c;
                }
            }
        }
        return friend;
    }

    private List<Profile> s(List<Friend> list) {
        return g0.q(list).y(new a()).k(u.j()).u();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.d
    public d.c a(String str, String str2) {
        d.c cVar = new d.c();
        try {
            l lVar = new l(this.reservationApiClient.a(str, str2), null);
            if (this.facilityRepository.findWithId(lVar.b().a()) == null) {
                cVar.type = d.EnumC0013d.CLAIM_ERROR_INVALID_RESPONSE;
                return cVar;
            }
            if (lVar.b().m()) {
                cVar.setResult(lVar);
            } else {
                cVar.type = d.EnumC0013d.CLAIM_ERROR_NO_LONGER_CLAIMABLE;
                cVar.assignedTo = lVar.b().i();
                cVar.setException(new Exception("Not claimable"));
            }
            cVar.profile = this.userApiClient.getProfile();
            return cVar;
        } catch (i0 e) {
            int statusCode = e.getStatusCode();
            if (statusCode == 400 || statusCode == 404) {
                cVar.type = d.EnumC0013d.CLAIM_ERROR_NOT_FOUND;
            } else {
                cVar.type = d.EnumC0013d.CLAIM_ERROR_INVALID_RESPONSE;
            }
            cVar.setException(e);
            return cVar;
        } catch (IOException e2) {
            cVar.type = d.EnumC0013d.CLAIM_ERROR_INVALID_RESPONSE;
            cVar.setException(e2);
            return cVar;
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.d
    public d.g b(String str) {
        d.g gVar = new d.g();
        Facility facilityFindWithId = this.facilityRepository.findWithId(str);
        if (facilityFindWithId != null) {
            gVar.setResult(facilityFindWithId);
        }
        return gVar;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.d
    public d.f c(String str, String str2, String str3, String str4, Map<String, String> map) {
        d.f fVar = new d.f();
        try {
            fVar.setResult(this.reservationApiClient.c(str, str2, str3, str4, map));
            return fVar;
        } catch (IOException e) {
            fVar.setException(e);
            return fVar;
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.d
    public Map<com.disney.wdpro.reservations_linking_ui.model.e, Friend> d(List<com.disney.wdpro.reservations_linking_ui.model.e> list, List<Friend> list2, Friend friend) {
        if (friend != null && list2 != null && !list2.contains(friend)) {
            list2.add(friend);
        }
        ArrayList arrayList = list2 != null ? new ArrayList(list2) : new ArrayList();
        HashMap map = new HashMap();
        for (com.disney.wdpro.reservations_linking_ui.model.e eVar : list) {
            Friend friendP = p(eVar, arrayList);
            if (friendP != null) {
                arrayList.remove(friendP);
            }
            map.put(eVar, friendP);
        }
        return map;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.d
    public d.e h(String str, String str2, String str3, String str4, List<Friend> list) {
        d.e eVar = new d.e();
        try {
            boolean zE = this.reservationApiClient.e(str, str2, str3, str4);
            this.diningApiClient.updatePartyGuests(str, com.disney.wdpro.reservations_linking_ui.util.f.l(list), this.configuration.getDestinationCode(), this.vendomatic.getReservationServiceUrl());
            eVar.setResult(zE);
            return eVar;
        } catch (IOException e) {
            eVar.setException(e);
            return eVar;
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.manager.d
    public d.a n(String str, String str2, boolean z) {
        d.a aVar = new d.a();
        d.EnumC0013d enumC0013d = d.EnumC0013d.CLAIM_ERROR_DINE_NOT_FOUND;
        aVar.type = enumC0013d;
        try {
            com.disney.wdpro.reservations_linking_ui.model.f fVarG = this.reservationApiClient.g(str, str2);
            if (fVarG == null) {
                aVar.setException(new Exception("Reservation Not Found"));
                aVar.type = enumC0013d;
                return aVar;
            }
            if (fVarG.n() != null && !this.time.w().before(fVarG.n())) {
                aVar.setException(new Exception("Not claimable"));
                aVar.type = d.EnumC0013d.CLAIM_ERROR_NO_LONGER_CLAIMABLE;
                return aVar;
            }
            if (!fVarG.q()) {
                aVar.setException(new Exception("Reservation Already claimed"));
                aVar.type = d.EnumC0013d.CLAIM_ALREADY_LINKED;
                return aVar;
            }
            if (fVarG.n() != null && fVarG.a() != null) {
                FriendEntries friendEntriesRetrieveFriends = (z ? (FriendApiClient) this.friendApiClient.noCache() : this.friendApiClient).retrieveFriends();
                Facility facilityFindWithId = this.facilityRepository.findWithId(fVarG.a());
                fVarG.r(s(friendEntriesRetrieveFriends.getEntries()));
                fVarG.u((String) com.disney.wdpro.reservations_linking_ui.util.f.d(facilityFindWithId.getAncestorThemePark(), facilityFindWithId.getAncestorResort(), facilityFindWithId.getAncestorEntertainmentVenue(), facilityFindWithId.getAncestorWaterPark(), facilityFindWithId.getAncestorResortArea()));
                fVarG.t(facilityFindWithId.getAncestorLand());
                fVarG.B(facilityFindWithId.getDetailImageUrl());
                fVarG.w(this.userApiClient.getProfile());
                fVarG.x(str);
                aVar.setResult(new l(null, fVarG));
                return aVar;
            }
            aVar.type = enumC0013d;
            return aVar;
        } catch (IOException e) {
            aVar.type = d.EnumC0013d.CLAIM_ERROR_DINE_NOT_FOUND;
            aVar.setException(e);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public d noCache() {
        return null;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public d preload() {
        return null;
    }
}
