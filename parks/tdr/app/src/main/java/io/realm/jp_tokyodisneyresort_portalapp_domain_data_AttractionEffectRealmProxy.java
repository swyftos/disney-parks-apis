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
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy extends AttractionEffect implements io.realm.internal.o, InterfaceC1622w1 {
    private static final OsObjectSchemaInfo f = dn();
    private a d;
    private J<AttractionEffect> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AttractionEffect");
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

    jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy() {
        this.e.k();
    }

    public static AttractionEffect Zm(M m, a aVar, AttractionEffect attractionEffect, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(attractionEffect);
        if (oVar != null) {
            return (AttractionEffect) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionEffect.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionEffect.getId()));
        osObjectBuilder.n1(aVar.f, attractionEffect.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(attractionEffect.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(attractionEffect, jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionEffect an(M m, a aVar, AttractionEffect attractionEffect, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((attractionEffect instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionEffect)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionEffect;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return attractionEffect;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(attractionEffect);
        if (oVar2 != null) {
            return (AttractionEffect) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(AttractionEffect.class);
            long jG = tableN1.g(aVar.e, attractionEffect.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy();
                    map.put(attractionEffect, jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxy);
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
        return z2 ? kn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxy, attractionEffect, map, set) : Zm(m, aVar, attractionEffect, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionEffect cn(AttractionEffect attractionEffect, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AttractionEffect attractionEffect2;
        if (i > i2 || attractionEffect == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(attractionEffect);
        if (aVar == null) {
            attractionEffect2 = new AttractionEffect();
            map.put(attractionEffect, new io.realm.internal.o.a<>(i, attractionEffect2));
        } else {
            if (i >= aVar.a) {
                return (AttractionEffect) aVar.b;
            }
            AttractionEffect attractionEffect3 = (AttractionEffect) aVar.b;
            aVar.a = i;
            attractionEffect2 = attractionEffect3;
        }
        attractionEffect2.d(attractionEffect.getId());
        attractionEffect2.b(attractionEffect.getName());
        attractionEffect2.h(attractionEffect.getWeight());
        return attractionEffect2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AttractionEffect", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "name", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, AttractionEffect attractionEffect, Map<Z, Long> map) {
        if ((attractionEffect instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionEffect)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionEffect;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionEffect.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionEffect.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(attractionEffect.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionEffect.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionEffect.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(attractionEffect, Long.valueOf(jNativeFindFirstInt));
        String name = attractionEffect.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, attractionEffect.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionEffect.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionEffect.class);
        long j = aVar.e;
        while (it.hasNext()) {
            AttractionEffect attractionEffect = (AttractionEffect) it.next();
            if (!map.containsKey(attractionEffect)) {
                if ((attractionEffect instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionEffect)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionEffect;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionEffect, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(attractionEffect.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionEffect.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(attractionEffect.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(attractionEffect, Long.valueOf(jNativeFindFirstInt));
                String name = attractionEffect.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, attractionEffect.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, AttractionEffect attractionEffect, Map<Z, Long> map) {
        if ((attractionEffect instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionEffect)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionEffect;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionEffect.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionEffect.class);
        long j = aVar.e;
        attractionEffect.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionEffect.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionEffect.getId()));
        }
        map.put(attractionEffect, Long.valueOf(jNativeFindFirstInt));
        String name = attractionEffect.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, attractionEffect.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionEffect.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionEffect.class);
        long j = aVar.e;
        while (it.hasNext()) {
            AttractionEffect attractionEffect = (AttractionEffect) it.next();
            if (!map.containsKey(attractionEffect)) {
                if ((attractionEffect instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionEffect)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionEffect;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionEffect, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                attractionEffect.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionEffect.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(attractionEffect.getId()));
                }
                map.put(attractionEffect, Long.valueOf(jNativeFindFirstInt));
                String name = attractionEffect.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, attractionEffect.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AttractionEffect.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionEffectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_attractioneffectrealmproxy;
    }

    static AttractionEffect kn(M m, a aVar, AttractionEffect attractionEffect, AttractionEffect attractionEffect2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionEffect.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionEffect2.getId()));
        osObjectBuilder.n1(aVar.f, attractionEffect2.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(attractionEffect2.getWeight()));
        osObjectBuilder.p1();
        return attractionEffect;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<AttractionEffect> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect, io.realm.InterfaceC1622w1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect, io.realm.InterfaceC1622w1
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect, io.realm.InterfaceC1622w1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect, io.realm.InterfaceC1622w1
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect, io.realm.InterfaceC1622w1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.e.e().i();
        return this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect, io.realm.InterfaceC1622w1
    public void h(long j) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.g, j);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.g, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
