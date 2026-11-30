package ws;

import android.content.Context;
import android.text.TextUtils;
import au.a0;
import au.q;
import au.w;
import au.x;
import com.disney.wdpro.facility.model.Appearance;
import com.disney.wdpro.facility.model.Character;
import com.google.common.base.v;
import com.google.common.collect.i1;
import com.google.common.collect.j0;
import com.google.common.collect.k;
import com.google.common.collect.r0;
import com.google.common.collect.u0;
import com.google.common.collect.u1;
import gu.g0;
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
import qt.d0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e implements Serializable {
    private dp.g<Character> characterList;
    private final Context context;
    private final w facilityType;
    private final q filter;
    private k<String, x> groupedCharactersFinderItem;
    private final List<a0> properties;
    private final com.disney.wdpro.commons.x time;
    private static final Pattern pattern = Pattern.compile("[^\\p{L}\\p{N}\\s]+|^(The|A|An)\\b", 2);
    private static final i1<Character> ORDER_CHARACTER_BY_NAME = i1.d().f().h(new com.google.common.base.h() { // from class: ws.a
        public final Object apply(Object obj) {
            return e.pattern.matcher(((Character) obj).getName()).replaceAll("").toLowerCase().trim();
        }
    });

    private static class a implements Serializable {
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

    public e(dp.g<Character> gVar, List<a0> list, w wVar, com.disney.wdpro.commons.x xVar, Context context, q qVar) {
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
            return this.time.u().parse(appearance.getEndDateTime()).compareTo(this.time.u().parse(appearance2.getEndDateTime()));
        } catch (NullPointerException | ParseException unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i(Date date, Appearance appearance) {
        if (appearance != null && !v.b(appearance.getStartDateTime()) && !v.b(appearance.getEndDateTime())) {
            try {
                if (this.time.u().parse(appearance.getEndDateTime()).compareTo(date) > 0) {
                    return true;
                }
            } catch (NullPointerException | ParseException unused) {
            }
        }
        return false;
    }

    private void j() {
        k kVarL = k.L();
        HashMap map = new HashMap();
        for (a0 a0Var : this.properties) {
            map.put(a0Var.getFacilityId(), a0Var);
        }
        for (Character character : this.characterList) {
            List<Appearance> listK = k(character.getAppearances());
            if (!listK.isEmpty()) {
                for (Appearance appearance : listK) {
                    if (!TextUtils.isEmpty(appearance.getLocationName())) {
                        kVarL.put(new a(character, (a0) map.get(appearance.getFacilityId()), appearance.getLocationName()), appearance);
                    }
                }
            }
        }
        k<String, x> kVarL2 = k.L();
        HashSet hashSetF = u1.f();
        for (a aVar : kVarL.keySet()) {
            List listJ = kVarL.J(aVar);
            if (!listJ.isEmpty()) {
                kVarL2.put(aVar.character.getCharacterId(), new au.d(aVar.character, new g0(aVar.property, this.context.getString(aVar.property.getNameResourceId()), aVar.property.getFacilityId()), j0.q(listJ), this.facilityType));
                hashSetF.add(aVar.character);
            }
        }
        this.groupedCharactersFinderItem = k.L();
        q qVar = this.filter;
        if (qVar == null || qVar.a()) {
            this.groupedCharactersFinderItem = kVarL2;
        } else {
            for (String str : kVarL2.keySet()) {
                List<x> listL = d0.L(kVarL2.J(str), this.filter);
                if (!listL.isEmpty()) {
                    this.groupedCharactersFinderItem.c(str, listL);
                }
            }
        }
        ArrayList arrayListI = u0.i(r0.e(u0.i(hashSetF), new com.google.common.base.q() { // from class: ws.b
            public final boolean apply(Object obj) {
                return this.a.g((Character) obj);
            }
        }));
        Collections.sort(arrayListI, ORDER_CHARACTER_BY_NAME);
        dp.h hVar = new dp.h();
        this.characterList = hVar;
        hVar.addAll(arrayListI);
    }

    private List<Appearance> k(List<Appearance> list) {
        if (list == null || list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new Comparator() { // from class: ws.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.h((Appearance) obj, (Appearance) obj2);
            }
        });
        final Date time = this.time.h().getTime();
        return u0.i(r0.e(arrayList, new com.google.common.base.q() { // from class: ws.d
            public final boolean apply(Object obj) {
                return this.a.i(time, (Appearance) obj);
            }
        }));
    }

    public List<Character> e() {
        return this.characterList;
    }

    public k<String, x> f() {
        return this.groupedCharactersFinderItem;
    }
}
