package com.disney.wdpro.reservations_linking_ui.model;

import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.u;
import com.google.common.collect.y0;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class c implements Serializable {
    private static final long serialVersionUID = 1;
    private final y0<d> cardExtraDetailItems;
    private final y0<Profile> friendsAndFamilyList;
    private final String landName;
    private final String location;
    private final String name;
    private final y0<Profile> partyMembers;
    private final String smallThumbUrl;
    private final Date startDateTime;

    class a implements t<Profile> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Profile profile) {
            if (profile instanceof Friend) {
                return !((Friend) profile).isTertiary();
            }
            return false;
        }
    }

    class b implements com.google.common.base.k<Profile, j> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j apply(Profile profile) {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(profile.getFirstName())) {
                sb.append(profile.getFirstName());
            }
            if (!TextUtils.isEmpty(profile.getMiddleName())) {
                sb.append(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF);
                sb.append(profile.getMiddleName());
            }
            if (!TextUtils.isEmpty(profile.getLastName())) {
                sb.append(m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF);
                sb.append(profile.getLastName());
            }
            return new j(sb.toString(), profile.getAvatar() != null ? profile.getAvatar().getImageAvatar() : null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.model.c$c, reason: collision with other inner class name */
    public static class C0014c {
        private List<d> cardExtraDetailItems;
        private String landName;
        private String location;
        private String name;
        private String smallThumbUrl;
        private Date startDateTime;
        private y0<Profile> partyMembers = y0.x();
        private y0<Profile> friendsAndFamilyList = y0.x();

        public C0014c i(d dVar) {
            if (this.cardExtraDetailItems == null) {
                this.cardExtraDetailItems = q1.i();
            }
            this.cardExtraDetailItems.add(dVar);
            return this;
        }

        public C0014c j() {
            return i(new d());
        }

        public c k() {
            return new c(this);
        }

        public C0014c l(List<Profile> list) {
            if (!com.disney.wdpro.commons.utils.d.a(list)) {
                this.friendsAndFamilyList = y0.s(list);
            }
            return this;
        }

        public C0014c m(String str) {
            this.landName = str;
            return this;
        }

        public C0014c n(String str) {
            this.location = str;
            return this;
        }

        public C0014c o(String str) {
            this.name = str;
            return this;
        }

        public C0014c p(List<Profile> list) {
            if (!com.disney.wdpro.commons.utils.d.a(list)) {
                this.partyMembers = y0.s(list);
            }
            return this;
        }

        public C0014c q(String str) {
            this.smallThumbUrl = str;
            return this;
        }

        public C0014c r(Date date) {
            this.startDateTime = date;
            return this;
        }
    }

    public c(C0014c c0014c) {
        this.partyMembers = c0014c.partyMembers;
        this.friendsAndFamilyList = c0014c.friendsAndFamilyList;
        this.smallThumbUrl = c0014c.smallThumbUrl;
        this.location = c0014c.location;
        this.name = c0014c.name;
        this.landName = c0014c.landName;
        this.startDateTime = c0014c.startDateTime;
        this.cardExtraDetailItems = c0014c.cardExtraDetailItems != null ? y0.s(c0014c.cardExtraDetailItems) : null;
    }

    private List<Profile> a(t<Profile> tVar) {
        y0<Profile> y0Var = this.friendsAndFamilyList;
        return y0Var == null ? q1.i() : q1.j(u.b(y0Var, tVar));
    }

    public List<Profile> b() {
        return a(new a());
    }

    public y0<d> c() {
        return this.cardExtraDetailItems;
    }

    public String d() {
        return this.landName;
    }

    public String e() {
        return this.location;
    }

    public List<j> f() {
        return g0.q(this.partyMembers).y(new b()).u();
    }

    public List<Profile> g() {
        return this.partyMembers;
    }

    public String getName() {
        return this.name;
    }

    public String h() {
        return this.smallThumbUrl;
    }

    public Date i() {
        return this.startDateTime;
    }

    public static class d implements Serializable {
        private final String contentDescription;
        private final boolean isSeparator;
        private final int title;
        private final String value;

        public d() {
            this.title = 0;
            this.value = "";
            this.contentDescription = null;
            this.isSeparator = true;
        }

        public String a() {
            return this.contentDescription;
        }

        public boolean b() {
            return this.isSeparator;
        }

        public int getTitle() {
            return this.title;
        }

        public String getValue() {
            return this.value;
        }

        public d(int i, String str) {
            this.title = i;
            this.value = str;
            this.isSeparator = false;
            this.contentDescription = null;
        }

        public d(int i, String str, String str2) {
            this.title = i;
            this.value = str;
            this.contentDescription = str2;
            this.isSeparator = false;
        }
    }
}
