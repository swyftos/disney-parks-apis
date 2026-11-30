package com.disney.wdpro.reservations_linking_ui.model;

import android.text.TextUtils;
import com.disney.wdpro.friendsservices.model.Profile;
import com.google.common.collect.q1;
import com.google.common.collect.y0;
import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class f extends g implements Serializable {
    private static final long serialVersionUID = 69745788658882499L;
    private y0<Profile> friendsAndFamily;
    private String land;
    private String location;
    private List<e> mGuests = q1.i();
    private k mPartyMix;
    private Date mStartDateTime;
    private String mStatus;
    private Profile profile;
    private String reservationLastName;
    private List<String> selectedMembers;
    private String thumbUrl;

    public void A(String str) {
        this.mStatus = str;
    }

    public void B(String str) {
        this.thumbUrl = str;
    }

    public y0<Profile> g() {
        return this.friendsAndFamily;
    }

    public String h() {
        return this.land;
    }

    public String i() {
        return this.location;
    }

    public k j() {
        return this.mPartyMix;
    }

    public Profile k() {
        return this.profile;
    }

    public String l() {
        return this.reservationLastName;
    }

    public List<String> m() {
        return this.selectedMembers;
    }

    public Date n() {
        return this.mStartDateTime;
    }

    public String o() {
        return this.thumbUrl;
    }

    public String p() {
        return this.mGuests.get(0).b();
    }

    public boolean q() {
        List<e> list = this.mGuests;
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

    public void r(List<Profile> list) {
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return;
        }
        this.friendsAndFamily = y0.s(list);
    }

    public void s(List<e> list) {
        this.mGuests = list;
    }

    public void t(String str) {
        this.land = str;
    }

    public void u(String str) {
        this.location = str;
    }

    public void v(k kVar) {
        this.mPartyMix = kVar;
    }

    public void w(Profile profile) {
        this.profile = profile;
    }

    public void x(String str) {
        this.reservationLastName = str;
    }

    public void y(List<String> list) {
        this.selectedMembers = list;
    }

    public void z(Date date) {
        this.mStartDateTime = date;
    }
}
