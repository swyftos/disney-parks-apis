package com.disney.wdpro.reservations_linking_ui.model;

import android.text.TextUtils;
import com.disney.wdpro.friendsservices.model.Friend;
import com.google.common.base.o;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes26.dex */
public class e extends Friend {
    private static final long serialVersionUID = -87735622297322354L;
    private String guestId;
    private String profileHref;
    private List<String> relationships;
    private String ageGroup = "";
    private String selfHref = "";

    public String a() {
        return this.ageGroup;
    }

    public String b() {
        return this.selfHref.replace("/assembly/", "");
    }

    public String c() {
        return this.profileHref;
    }

    public String d() {
        return this.selfHref;
    }

    public void e(String str) {
        this.ageGroup = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return o.a(getFirstName(), eVar.getFirstName()) && o.a(getLastName(), eVar.getLastName()) && o.a(d(), eVar.d());
    }

    public void f(String str) {
        this.profileHref = str;
    }

    public void g(List<String> list) {
        this.relationships = list;
    }

    public String getXid() {
        if (TextUtils.isEmpty(this.profileHref)) {
            return super/*com.disney.wdpro.friendsservices.model.Profile*/.getXid();
        }
        Matcher matcher = Pattern.compile("([0-9A-Z]+[-]*)+").matcher(this.profileHref);
        return matcher.find() ? matcher.group() : "";
    }

    public void h(String str) {
        this.selfHref = str;
    }

    public int hashCode() {
        return o.b(new Object[]{getFirstName(), getLastName(), d()});
    }
}
