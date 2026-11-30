package com.disney.wdpro.facilityui.event;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facilityui.util.e0;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.d2;
import com.google.common.collect.h1;
import com.google.common.collect.m;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;
import ro.a0;
import ro.q;
import ro.w;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e implements Serializable {
    private com.disney.wdpro.dash.g<Character> characterList;
    private final Context context;
    private final w facilityType;
    private final q filter;
    private m<String, x> groupedCharactersFinderItem;
    private final List<a0> properties;
    private final com.disney.wdpro.commons.x time;
    private static final String CHARACTER_SORTING_ENGLISH_REGEX = "[^\\p{L}\\p{N}\\s]+|^(The|A|An)\\b";
    private static final Pattern pattern = Pattern.compile(CHARACTER_SORTING_ENGLISH_REGEX, 2);
    private static final d2<Character> ORDER_CHARACTER_BY_NAME = d2.natural().nullsLast().onResultOf(new k() { // from class: com.disney.wdpro.facilityui.event.a
        public final Object apply(Object obj) {
            return e.pattern.matcher(((Character) obj).getName()).replaceAll("").toLowerCase().trim();
        }
    });

    private static class a implements Serializable {
        private List<Appearance> appearances;
        private final Character character;
        private final a0 property;
        private final String spot;

        public a(Character character, a0 a0Var, String str) {
            this.character = character;
            this.property = a0Var;
            this.spot = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.character.equals(aVar.character) && this.property.equals(aVar.property)) {
                return this.spot.equals(aVar.spot);
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = this.character.hashCode();
            a0 a0Var = this.property;
            return (a0Var == null || this.spot == null) ? iHashCode : (((iHashCode * 31) + a0Var.hashCode()) * 31) + this.spot.hashCode();
        }
    }

    public e(com.disney.wdpro.dash.g<Character> gVar, List<a0> list, w wVar, com.disney.wdpro.commons.x xVar, Context context, q qVar) {
        this.characterList = gVar;
        this.properties = list;
        this.facilityType = wVar;
        this.time = xVar;
        this.context = context;
        this.filter = qVar;
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean g(Character character) {
        return (character == null || character.getCharacterId().isEmpty() || !this.groupedCharactersFinderItem.containsKey(character.getCharacterId())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int h(Appearance appearance, Appearance appearance2) {
        try {
            return this.time.G().parse(appearance.getEndDateTime()).compareTo(this.time.G().parse(appearance2.getEndDateTime()));
        } catch (NullPointerException | ParseException unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i(Date date, Appearance appearance) {
        if (appearance != null && !y.b(appearance.getStartDateTime()) && !y.b(appearance.getEndDateTime())) {
            try {
                if (this.time.G().parse(appearance.getEndDateTime()).compareTo(date) > 0) {
                    return true;
                }
            } catch (NullPointerException | ParseException unused) {
            }
        }
        return false;
    }

    private void j() {
        m mVarM = m.M();
        HashMap map = new HashMap();
        for (a0 a0Var : this.properties) {
            map.put(a0Var.getFacilityId(), a0Var);
        }
        for (Character character : this.characterList) {
            List<Appearance> listK = k(character.getAppearances());
            if (!listK.isEmpty()) {
                for (Appearance appearance : listK) {
                    if (!TextUtils.isEmpty(appearance.getLocationName())) {
                        mVarM.put(new a(character, (a0) map.get(appearance.getFacilityId()), appearance.getLocationName()), appearance);
                    }
                }
            }
        }
        m<String, x> mVarM2 = m.M();
        HashSet hashSetG = t2.g();
        for (a aVar : mVarM.keySet()) {
            List list = mVarM.get(aVar);
            if (!list.isEmpty()) {
                mVarM2.put(aVar.character.getCharacterId(), new ro.d(aVar.character, new e0(aVar.property, this.context.getString(aVar.property.getNameResourceId()), aVar.property.getFacilityId()), v0.r(list), this.facilityType));
                hashSetG.add(aVar.character);
            }
        }
        this.groupedCharactersFinderItem = m.M();
        q qVar = this.filter;
        if (qVar == null || qVar.b()) {
            this.groupedCharactersFinderItem = mVarM2;
        } else {
            for (String str : mVarM2.keySet()) {
                List<x> listN = com.disney.wdpro.facilityui.manager.e0.N(mVarM2.get(str), this.filter);
                if (!listN.isEmpty()) {
                    this.groupedCharactersFinderItem.c(str, listN);
                }
            }
        }
        ArrayList arrayListJ = n1.j(h1.e(n1.j(hashSetG), new t() { // from class: com.disney.wdpro.facilityui.event.b
            public final boolean apply(Object obj) {
                return this.a.g((Character) obj);
            }
        }));
        Collections.sort(arrayListJ, ORDER_CHARACTER_BY_NAME);
        com.disney.wdpro.dash.h hVar = new com.disney.wdpro.dash.h();
        this.characterList = hVar;
        hVar.addAll(arrayListJ);
    }

    private List<Appearance> k(List<Appearance> list) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new Comparator() { // from class: com.disney.wdpro.facilityui.event.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.h((Appearance) obj, (Appearance) obj2);
            }
        });
        final Date time = this.time.i().getTime();
        return n1.j(h1.e(arrayList, new t() { // from class: com.disney.wdpro.facilityui.event.d
            public final boolean apply(Object obj) {
                return this.a.i(time, (Appearance) obj);
            }
        }));
    }

    public List<Character> e() {
        return this.characterList;
    }

    public m<String, x> f() {
        return this.groupedCharactersFinderItem;
    }
}
