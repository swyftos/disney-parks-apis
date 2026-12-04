package io.realm;

import io.realm.exceptions.RealmException;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy extends Actor implements io.realm.internal.o, InterfaceC1597r1 {
    private static final OsObjectSchemaInfo f = en();
    private a d;
    private J<Actor> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Actor");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy() {
        this.e.k();
    }

    public static Actor an(M m, a aVar, Actor actor, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(actor);
        if (oVar != null) {
            return (Actor) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Actor.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(actor.getId()));
        osObjectBuilder.n1(aVar.f, actor.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(actor.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(actor, jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Actor bn(M m, a aVar, Actor actor, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((actor instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(actor)) {
            io.realm.internal.o oVar = (io.realm.internal.o) actor;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return actor;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(actor);
        if (oVar2 != null) {
            return (Actor) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Actor.class);
            long jG = tableN1.g(aVar.e, actor.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy();
                    map.put(actor, jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? ln(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxy, actor, map, set) : an(m, aVar, actor, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Actor dn(Actor actor, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Actor actor2;
        if (i > i2 || actor == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(actor);
        if (aVar == null) {
            actor2 = new Actor();
            map.put(actor, new io.realm.internal.o.a<>(i, actor2));
        } else {
            if (i >= aVar.a) {
                return (Actor) aVar.b;
            }
            Actor actor3 = (Actor) aVar.b;
            aVar.a = i;
            actor2 = actor3;
        }
        actor2.d(actor.getId());
        actor2.b(actor.getName());
        actor2.s1(actor.getWeight());
        return actor2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Actor", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, Actor actor, Map<Z, Long> map) {
        if ((actor instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(actor)) {
            io.realm.internal.o oVar = (io.realm.internal.o) actor;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Actor.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Actor.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(actor.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, actor.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(actor.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(actor, Long.valueOf(jNativeFindFirstInt));
        String name = actor.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, actor.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Actor.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Actor.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Actor actor = (Actor) it.next();
            if (!map.containsKey(actor)) {
                if ((actor instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(actor)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) actor;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(actor, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(actor.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, actor.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(actor.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(actor, Long.valueOf(jNativeFindFirstInt));
                String name = actor.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, actor.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, Actor actor, Map<Z, Long> map) {
        if ((actor instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(actor)) {
            io.realm.internal.o oVar = (io.realm.internal.o) actor;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Actor.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Actor.class);
        long j = aVar.e;
        actor.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, actor.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(actor.getId()));
        }
        map.put(actor, Long.valueOf(jNativeFindFirstInt));
        String name = actor.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, actor.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Actor.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Actor.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Actor actor = (Actor) it.next();
            if (!map.containsKey(actor)) {
                if ((actor instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(actor)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) actor;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(actor, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                actor.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, actor.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(actor.getId()));
                }
                map.put(actor, Long.valueOf(jNativeFindFirstInt));
                String name = actor.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, actor.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Actor.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ActorRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_actorrealmproxy;
    }

    static Actor ln(M m, a aVar, Actor actor, Actor actor2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Actor.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(actor2.getId()));
        osObjectBuilder.n1(aVar.f, actor2.getName());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(actor2.getWeight()));
        osObjectBuilder.p1();
        return actor;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<Actor> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Actor, io.realm.InterfaceC1597r1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Actor, io.realm.InterfaceC1597r1
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Actor, io.realm.InterfaceC1597r1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Actor, io.realm.InterfaceC1597r1
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Actor, io.realm.InterfaceC1597r1
    /* JADX INFO: renamed from: e */
    public int getWeight() {
        this.e.e().i();
        return (int) this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Actor, io.realm.InterfaceC1597r1
    public void s1(int i) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.g, i);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.g, qVarF.T(), i, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
