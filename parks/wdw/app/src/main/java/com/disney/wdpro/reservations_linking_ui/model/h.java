package com.disney.wdpro.reservations_linking_ui.model;

import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class h extends g {
    private static final long serialVersionUID = -6769878391357272092L;
    private List<e> guests = Collections.EMPTY_LIST;
    private String packageCode;
    private k partyMix;
    private String roomDescription;
    private String roomType;

    public List<e> g() {
        return this.guests;
    }

    public String h() {
        return this.roomDescription;
    }

    public boolean i() {
        List<e> list = this.guests;
        if (list == null) {
            return true;
        }
        Iterator<e> it = list.iterator();
        while (it.hasNext()) {
            if (!TextUtils.isEmpty(it.next().c())) {
                return false;
            }
        }
        return true;
    }

    public void j(List<e> list) {
        this.guests = list;
    }

    public void k(String str) {
        this.packageCode = str;
    }

    public void l(k kVar) {
        this.partyMix = kVar;
    }

    public void m(String str) {
        this.roomDescription = str;
    }

    public void n(String str) {
        this.roomType = str;
    }
}
