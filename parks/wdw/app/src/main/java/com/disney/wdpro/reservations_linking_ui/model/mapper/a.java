package com.disney.wdpro.reservations_linking_ui.model.mapper;

import com.disney.wdpro.friendsservices.model.GuestIdentifier;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class a {
    private static final String ASSIGN_LINK = "assign";
    private static final String PROFILE_LINK = "profile";
    private static final String SELF_LINK = "self";

    @Inject
    public a() {
    }

    private List<GuestIdentifier> a(List<x60.a.c> list) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            for (x60.a.c cVar : list) {
                GuestIdentifier guestIdentifier = new GuestIdentifier();
                guestIdentifier.setType(cVar.type);
                guestIdentifier.setValue(cVar.value);
                arrayListI.add(guestIdentifier);
            }
        }
        return arrayListI;
    }

    public List<com.disney.wdpro.reservations_linking_ui.model.e> b(List<x60.a.d> list) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            for (x60.a.d dVar : list) {
                com.disney.wdpro.reservations_linking_ui.model.e eVar = new com.disney.wdpro.reservations_linking_ui.model.e();
                eVar.g(dVar.relationship);
                Map<String, x60.c> map = dVar.links;
                if (map != null) {
                    if (map.get(ASSIGN_LINK) != null) {
                        eVar.h(dVar.links.get(ASSIGN_LINK).a());
                    }
                    if (dVar.links.get("profile") != null) {
                        eVar.f(dVar.links.get("profile").a());
                    }
                    if (dVar.links.get(SELF_LINK) != null) {
                        eVar.h(dVar.links.get(SELF_LINK).a());
                    }
                }
                x60.a.e eVar2 = dVar.profile;
                if (eVar2 != null) {
                    eVar.setTitle(eVar2.title);
                    eVar.setFirstName(dVar.profile.firstName);
                    eVar.setLastName(dVar.profile.lastName);
                    eVar.setMiddleName(dVar.profile.middleName);
                    eVar.setAge(dVar.profile.age);
                    eVar.setGuestType(dVar.profile.guestType);
                    eVar.setGuestIdentifiers(a(dVar.profile.guestIdentifiers));
                }
                arrayListI.add(eVar);
            }
        }
        return arrayListI;
    }
}
