package com.disney.wdpro.reservations_linking_ui.model.mapper;

import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class g {
    private static final String PROFILE_LINK = "profile";
    private static final String SELF_LINK = "self";

    @Inject
    public g() {
    }

    public List<com.disney.wdpro.reservations_linking_ui.model.e> a(List<x60.b> list) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            for (x60.b bVar : list) {
                com.disney.wdpro.reservations_linking_ui.model.e eVar = new com.disney.wdpro.reservations_linking_ui.model.e();
                x60.b.a aVar = bVar.name;
                if (aVar != null) {
                    String str = aVar.firstName;
                    if (str == null) {
                        str = "";
                    }
                    eVar.setFirstName(str);
                    String str2 = aVar.lastName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    eVar.setLastName(str2);
                    String str3 = aVar.title;
                    eVar.setTitle(str3 != null ? str3 : "");
                }
                Map<String, x60.c> map = bVar.links;
                if (map != null && map.get("profile") != null) {
                    eVar.f(bVar.links.get("profile").a());
                }
                Map<String, x60.c> map2 = bVar.links;
                if (map2 != null && map2.get(SELF_LINK) != null) {
                    eVar.h(bVar.links.get(SELF_LINK).a());
                }
                eVar.setRoles(bVar.role);
                eVar.e(bVar.ageGroup);
                arrayListI.add(eVar);
            }
        }
        return arrayListI;
    }
}
