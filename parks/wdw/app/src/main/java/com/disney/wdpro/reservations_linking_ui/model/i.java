package com.disney.wdpro.reservations_linking_ui.model;

import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class i extends g {
    private static final long serialVersionUID = 1;
    private List<h> accommodations = Collections.EMPTY_LIST;
    private String arrivalDateTime;
    private String assignedGuestName;
    private String contactName;
    private String departureDateTime;
    private String externalReferenceNumber;

    @Override // com.disney.wdpro.reservations_linking_ui.model.g
    public String a() {
        return !com.disney.wdpro.commons.utils.d.a(this.accommodations) ? this.accommodations.get(0).a() : "";
    }

    @Override // com.disney.wdpro.reservations_linking_ui.model.g
    public String b() {
        return com.disney.wdpro.commons.utils.d.a(this.accommodations) ? "" : this.accommodations.get(0).b();
    }

    public List<h> g() {
        return this.accommodations;
    }

    public String h() {
        return this.arrivalDateTime;
    }

    public String i() {
        return this.assignedGuestName;
    }

    public String j() {
        return this.contactName;
    }

    public String k() {
        return this.departureDateTime;
    }

    public List<e> l() {
        ArrayList arrayListI = q1.i();
        for (h hVar : this.accommodations) {
            if (hVar.g() != null) {
                arrayListI.addAll(hVar.g());
            }
        }
        return arrayListI;
    }

    public boolean m() {
        Iterator<h> it = this.accommodations.iterator();
        boolean zI = true;
        while (it.hasNext() && (zI = it.next().i())) {
        }
        return zI;
    }

    public void n(List<h> list) {
        this.accommodations = list;
    }

    public void o(String str) {
        this.arrivalDateTime = str;
    }

    public void p(String str) {
        this.assignedGuestName = str;
    }

    public void q(String str) {
        this.contactName = str;
    }

    public void r(String str) {
        this.departureDateTime = str;
    }

    public void s(String str) {
        this.externalReferenceNumber = str;
    }
}
