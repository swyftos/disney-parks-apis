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
import jp.tokyodisneyresort.portalapp.domain.data.Tag;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy extends Tag implements io.realm.internal.o, InterfaceC1579n4 {
    private static final OsObjectSchemaInfo f = dn();
    private a d;
    private J<Tag> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Tag");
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

    jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy() {
        this.e.k();
    }

    public static Tag Zm(M m, a aVar, Tag tag, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(tag);
        if (oVar != null) {
            return (Tag) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Tag.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(tag.getId()));
        osObjectBuilder.n1(aVar.f, tag.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(tag.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(tag, jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Tag an(M m, a aVar, Tag tag, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((tag instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(tag)) {
            io.realm.internal.o oVar = (io.realm.internal.o) tag;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return tag;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(tag);
        if (oVar2 != null) {
            return (Tag) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Tag.class);
            long jG = tableN1.g(aVar.e, tag.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy();
                    map.put(tag, jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxy);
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
        return z2 ? kn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxy, tag, map, set) : Zm(m, aVar, tag, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Tag cn(Tag tag, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Tag tag2;
        if (i > i2 || tag == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(tag);
        if (aVar == null) {
            tag2 = new Tag();
            map.put(tag, new io.realm.internal.o.a<>(i, tag2));
        } else {
            if (i >= aVar.a) {
                return (Tag) aVar.b;
            }
            Tag tag3 = (Tag) aVar.b;
            aVar.a = i;
            tag2 = tag3;
        }
        tag2.d(tag.getId());
        tag2.b(tag.getName());
        tag2.h(tag.getWeight());
        return tag2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Tag", false, 3, 0);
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
    public static long fn(M m, Tag tag, Map<Z, Long> map) {
        if ((tag instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(tag)) {
            io.realm.internal.o oVar = (io.realm.internal.o) tag;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Tag.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Tag.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(tag.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, tag.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(tag.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(tag, Long.valueOf(jNativeFindFirstInt));
        String name = tag.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, tag.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Tag.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Tag.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Tag tag = (Tag) it.next();
            if (!map.containsKey(tag)) {
                if ((tag instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(tag)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) tag;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(tag, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(tag.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, tag.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(tag.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(tag, Long.valueOf(jNativeFindFirstInt));
                String name = tag.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, tag.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, Tag tag, Map<Z, Long> map) {
        if ((tag instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(tag)) {
            io.realm.internal.o oVar = (io.realm.internal.o) tag;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Tag.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Tag.class);
        long j = aVar.e;
        tag.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, tag.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(tag.getId()));
        }
        map.put(tag, Long.valueOf(jNativeFindFirstInt));
        String name = tag.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, tag.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Tag.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Tag.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Tag tag = (Tag) it.next();
            if (!map.containsKey(tag)) {
                if ((tag instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(tag)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) tag;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(tag, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                tag.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, tag.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(tag.getId()));
                }
                map.put(tag, Long.valueOf(jNativeFindFirstInt));
                String name = tag.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, tag.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Tag.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TagRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_tagrealmproxy;
    }

    static Tag kn(M m, a aVar, Tag tag, Tag tag2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Tag.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(tag2.getId()));
        osObjectBuilder.n1(aVar.f, tag2.getName());
        osObjectBuilder.i1(aVar.g, Long.valueOf(tag2.getWeight()));
        osObjectBuilder.p1();
        return tag;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<Tag> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Tag, io.realm.InterfaceC1579n4
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Tag, io.realm.InterfaceC1579n4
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Tag, io.realm.InterfaceC1579n4
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Tag, io.realm.InterfaceC1579n4
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Tag, io.realm.InterfaceC1579n4
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.e.e().i();
        return this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Tag, io.realm.InterfaceC1579n4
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
