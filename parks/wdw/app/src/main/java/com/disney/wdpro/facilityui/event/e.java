package com.disney.wdpro.facilityui.event;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facilityui.manager.g0;
import com.disney.wdpro.facilityui.util.h0;
import com.google.common.base.k;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g2;
import com.google.common.collect.k1;
import com.google.common.collect.o;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import com.google.common.collect.y0;
import gp.b0;
import gp.q;
import gp.w;
import gp.x;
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

/* JADX INFO: loaded from: classes3.dex */
public class e implements Serializable {
    private com.disney.wdpro.dash.g<Character> characterList;
    private final Context context;
    private final w facilityType;
    private final q filter;
    private o<String, x> groupedCharactersFinderItem;
    private final List<b0> properties;
    private final com.disney.wdpro.commons.x time;
    private static final String CHARACTER_SORTING_ENGLISH_REGEX = "[^\\p{L}\\p{N}\\s]+|^(The|A|An)\\b";
    private static final Pattern pattern = Pattern.compile(CHARACTER_SORTING_ENGLISH_REGEX, 2);
    private static final g2<Character> ORDER_CHARACTER_BY_NAME = g2.natural().nullsLast().onResultOf(new k() { // from class: com.disney.wdpro.facilityui.event.a
        public final Object apply(Object obj) {
            return e.pattern.matcher(((Character) obj).getName()).replaceAll("").toLowerCase().trim();
        }
    });

    private static class a implements Serializable {
        private List<Appearance> appearances;
        private final Character character;
        private final b0 property;
        private final String spot;

        public a(Character character, b0 b0Var, String str) {
            this.character = character;
            this.property = b0Var;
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
            b0 b0Var = this.property;
            return (b0Var == null || this.spot == null) ? iHashCode : (((iHashCode * 31) + b0Var.hashCode()) * 31) + this.spot.hashCode();
        }
    }

    public e(com.disney.wdpro.dash.g<Character> gVar, List<b0> list, w wVar, com.disney.wdpro.commons.x xVar, Context context, q qVar) {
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
        o oVarK = o.K();
        HashMap map = new HashMap();
        for (b0 b0Var : this.properties) {
            map.put(b0Var.getFacilityId(), b0Var);
        }
        for (Character character : this.characterList) {
            List<Appearance> listK = k(character.getAppearances());
            if (!listK.isEmpty()) {
                for (Appearance appearance : listK) {
                    if (!TextUtils.isEmpty(appearance.getLocationName())) {
                        oVarK.put(new a(character, (b0) map.get(appearance.getFacilityId()), appearance.getLocationName()), appearance);
                    }
                }
            }
        }
        o<String, x> oVarK2 = o.K();
        HashSet hashSetG = w2.g();
        for (a aVar : oVarK.keySet()) {
            List list = oVarK.get(aVar);
            if (!list.isEmpty()) {
                oVarK2.put(aVar.character.getCharacterId(), new gp.d(aVar.character, new h0(aVar.property, this.context.getString(aVar.property.getNameResourceId()), aVar.property.getFacilityId()), y0.s(list), this.facilityType));
                hashSetG.add(aVar.character);
            }
        }
        this.groupedCharactersFinderItem = o.K();
        q qVar = this.filter;
        if (qVar == null || qVar.b()) {
            this.groupedCharactersFinderItem = oVarK2;
        } else {
            for (String str : oVarK2.keySet()) {
                List<x> listN = g0.N(oVarK2.get(str), this.filter);
                if (!listN.isEmpty()) {
                    this.groupedCharactersFinderItem.c(str, listN);
                }
            }
        }
        ArrayList arrayListJ = q1.j(k1.e(q1.j(hashSetG), new t() { // from class: com.disney.wdpro.facilityui.event.b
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
        return q1.j(k1.e(arrayList, new t() { // from class: com.disney.wdpro.facilityui.event.d
            public final boolean apply(Object obj) {
                return this.a.i(time, (Appearance) obj);
            }
        }));
    }

    public List<Character> e() {
        return this.characterList;
    }

    public o<String, x> f() {
        return this.groupedCharactersFinderItem;
    }
}
