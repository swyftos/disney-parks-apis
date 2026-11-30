package com.disney.wdpro.wayfinding.model;

import com.disney.wdpro.wayfinding.googlemaps.model.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes30.dex */
public class a implements Serializable {
    private List<d> mRoutes;
    private String mStatus;

    public a(com.disney.wdpro.wayfinding.googlemaps.model.c cVar, Set<String> set) {
        this.mStatus = cVar.getStatus();
        this.mRoutes = new ArrayList();
        List<i> listA = cVar.a();
        if (listA != null) {
            for (int i = 0; i < listA.size(); i++) {
                d dVar = new d(listA.get(i));
                if (a(dVar, set)) {
                    this.mRoutes.add(dVar);
                }
            }
        }
    }

    private boolean a(d dVar, Set<String> set) {
        List<e> listO;
        if (set == null || set.isEmpty() || (listO = dVar.o()) == null || listO.isEmpty()) {
            return true;
        }
        for (e eVar : listO) {
            if (f.WALKING == eVar.n()) {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    if (eVar.f().toLowerCase().contains(it.next())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<d> b() {
        return this.mRoutes;
    }

    public boolean c() {
        return "OK".equals(this.mStatus);
    }

    public String getStatus() {
        return this.mStatus;
    }

    public a(String str, List<d> list) {
        this.mStatus = str;
        this.mRoutes = list;
    }
}
