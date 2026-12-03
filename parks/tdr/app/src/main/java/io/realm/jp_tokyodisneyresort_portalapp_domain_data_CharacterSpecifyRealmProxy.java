package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.Actor;
import jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy extends CharacterSpecify implements io.realm.internal.o, E1 {
    private static final OsObjectSchemaInfo f = fn();
    private a c;
    private J<CharacterSpecify> d;
    private W<Actor> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("CharacterSpecify");
            this.e = a("actors", "actors", osObjectSchemaInfoB);
            this.f = a("substituteMessage", "substituteMessage", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy() {
        this.d.k();
    }

    public static CharacterSpecify bn(M m, a aVar, CharacterSpecify characterSpecify, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(characterSpecify);
        if (z3 != null) {
            return (CharacterSpecify) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(CharacterSpecify.class), set);
        osObjectBuilder.n1(aVar.f, characterSpecify.getSubstituteMessage());
        jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy jp_tokyodisneyresort_portalapp_domain_data_characterspecifyrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(characterSpecify, jp_tokyodisneyresort_portalapp_domain_data_characterspecifyrealmproxyLn);
        W<Actor> actors = characterSpecify.getActors();
        if (actors != null) {
            W<Actor> actors2 = jp_tokyodisneyresort_portalapp_domain_data_characterspecifyrealmproxyLn.getActors();
            actors2.clear();
            int i = 0;
            while (i < actors.size()) {
                Actor actor = actors.get(i);
                Actor actor2 = (Actor) map.get(actor);
                if (actor2 != null) {
                    actors2.add(actor2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    actors2.add(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.a) m.Y().h(Actor.class), actor, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_characterspecifyrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharacterSpecify cn(M m, a aVar, CharacterSpecify characterSpecify, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((characterSpecify instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(characterSpecify)) {
            io.realm.internal.o oVar = (io.realm.internal.o) characterSpecify;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return characterSpecify;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(characterSpecify);
        return z2 != null ? (CharacterSpecify) z2 : bn(m, aVar, characterSpecify, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharacterSpecify en(CharacterSpecify characterSpecify, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        CharacterSpecify characterSpecify2;
        if (i > i2 || characterSpecify == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(characterSpecify);
        if (aVar == null) {
            characterSpecify2 = new CharacterSpecify();
            map.put(characterSpecify, new io.realm.internal.o.a<>(i, characterSpecify2));
        } else {
            if (i >= aVar.a) {
                return (CharacterSpecify) aVar.b;
            }
            CharacterSpecify characterSpecify3 = (CharacterSpecify) aVar.b;
            aVar.a = i;
            characterSpecify2 = characterSpecify3;
        }
        if (i == i2) {
            characterSpecify2.Lb(null);
        } else {
            W<Actor> actors = characterSpecify.getActors();
            W<Actor> w = new W<>();
            characterSpecify2.Lb(w);
            int i3 = i + 1;
            int size = actors.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.dn(actors.get(i4), i3, i2, map));
            }
        }
        characterSpecify2.pl(characterSpecify.getSubstituteMessage());
        return characterSpecify2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "CharacterSpecify", false, 2, 0);
        bVar.a("", "actors", RealmFieldType.LIST, "Actor");
        bVar.b("", "substituteMessage", RealmFieldType.STRING, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, CharacterSpecify characterSpecify, Map<Z, Long> map) {
        if ((characterSpecify instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(characterSpecify)) {
            io.realm.internal.o oVar = (io.realm.internal.o) characterSpecify;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CharacterSpecify.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CharacterSpecify.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(characterSpecify, Long.valueOf(jCreateRow));
        W<Actor> actors = characterSpecify.getActors();
        if (actors != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (Actor actor : actors) {
                Long lValueOf = map.get(actor);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.gn(m, actor, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String substituteMessage = characterSpecify.getSubstituteMessage();
        if (substituteMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, substituteMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(CharacterSpecify.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CharacterSpecify.class);
        while (it.hasNext()) {
            CharacterSpecify characterSpecify = (CharacterSpecify) it.next();
            if (!map.containsKey(characterSpecify)) {
                if ((characterSpecify instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(characterSpecify)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) characterSpecify;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(characterSpecify, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(characterSpecify, Long.valueOf(jCreateRow));
                W<Actor> actors = characterSpecify.getActors();
                if (actors != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (Actor actor : actors) {
                        Long lValueOf = map.get(actor);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.gn(m, actor, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String substituteMessage = characterSpecify.getSubstituteMessage();
                if (substituteMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, substituteMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, CharacterSpecify characterSpecify, Map<Z, Long> map) {
        if ((characterSpecify instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(characterSpecify)) {
            io.realm.internal.o oVar = (io.realm.internal.o) characterSpecify;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(CharacterSpecify.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CharacterSpecify.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(characterSpecify, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<Actor> actors = characterSpecify.getActors();
        if (actors == null || actors.size() != osList.Y()) {
            osList.K();
            if (actors != null) {
                for (Actor actor : actors) {
                    Long lValueOf = map.get(actor);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.in(m, actor, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = actors.size();
            for (int i = 0; i < size; i++) {
                Actor actor2 = actors.get(i);
                Long lValueOf2 = map.get(actor2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.in(m, actor2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String substituteMessage = characterSpecify.getSubstituteMessage();
        if (substituteMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, substituteMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [io.realm.E1] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.Map, java.util.Map<io.realm.Z, java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r6v3, types: [io.realm.E1, io.realm.Z, java.lang.Object, jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        ?? r17;
        ?? r9;
        Table tableN1 = m.n1(CharacterSpecify.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(CharacterSpecify.class);
        while (it.hasNext()) {
            ?? r10 = (CharacterSpecify) it.next();
            if (!map.containsKey(r10)) {
                if ((r10 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(r10)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) r10;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(r10, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(r10, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<Actor> actors = r10.getActors();
                if (actors == null || actors.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    r17 = r10;
                    osList.K();
                    if (actors != null) {
                        for (Actor actor : actors) {
                            Long lValueOf = (Long) map.get(actor);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.in(m, actor, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = actors.size();
                    int i = 0;
                    while (i < size) {
                        Actor actor2 = actors.get(i);
                        Long lValueOf2 = (Long) map.get(actor2);
                        if (lValueOf2 == null) {
                            r9 = r10;
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy.in(m, actor2, map));
                        } else {
                            r9 = r10;
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        r9 = r9;
                    }
                    r9 = r10;
                    table = tableN1;
                    j = nativePtr;
                    r17 = r9;
                }
                String substituteMessage = r17.getSubstituteMessage();
                if (substituteMessage != null) {
                    nativePtr = j;
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, substituteMessage, false);
                } else {
                    nativePtr = j;
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(CharacterSpecify.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy jp_tokyodisneyresort_portalapp_domain_data_characterspecifyrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_CharacterSpecifyRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_characterspecifyrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<CharacterSpecify> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify, io.realm.E1
    public void Lb(W<Actor> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("actors")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<Actor> w2 = new W<>();
                for (Actor actor : w) {
                    if (actor == null || AbstractC1490c0.Wm(actor)) {
                        w2.add(actor);
                    } else {
                        w2.add((Actor) m.b1(actor, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (Actor) w.get(i);
                this.d.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (Actor) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify, io.realm.E1
    /* JADX INFO: renamed from: P7 */
    public String getSubstituteMessage() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify, io.realm.E1
    /* JADX INFO: renamed from: jh */
    public W<Actor> getActors() {
        this.d.e().i();
        W<Actor> w = this.e;
        if (w != null) {
            return w;
        }
        W<Actor> w2 = new W<>(Actor.class, this.d.f().G(this.c.e), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify, io.realm.E1
    public void pl(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().a(this.c.f, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
