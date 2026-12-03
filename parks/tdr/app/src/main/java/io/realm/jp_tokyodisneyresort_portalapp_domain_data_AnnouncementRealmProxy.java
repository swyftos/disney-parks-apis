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
import jp.tokyodisneyresort.portalapp.domain.data.Announcement;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy extends Announcement implements io.realm.internal.o, InterfaceC1602s1 {
    private static final OsObjectSchemaInfo f = en();
    private a d;
    private J<Announcement> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Announcement");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("message", "message", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy() {
        this.e.k();
    }

    public static Announcement an(M m, a aVar, Announcement announcement, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(announcement);
        if (oVar != null) {
            return (Announcement) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Announcement.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(announcement.getId()));
        osObjectBuilder.n1(aVar.f, announcement.getMessage());
        osObjectBuilder.i1(aVar.g, Long.valueOf(announcement.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(announcement, jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Announcement bn(M m, a aVar, Announcement announcement, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((announcement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(announcement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) announcement;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return announcement;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(announcement);
        if (oVar2 != null) {
            return (Announcement) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(Announcement.class);
            long jG = tableN1.g(aVar.e, announcement.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy();
                    map.put(announcement, jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxy);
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
        return z2 ? ln(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxy, announcement, map, set) : an(m, aVar, announcement, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Announcement dn(Announcement announcement, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Announcement announcement2;
        if (i > i2 || announcement == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(announcement);
        if (aVar == null) {
            announcement2 = new Announcement();
            map.put(announcement, new io.realm.internal.o.a<>(i, announcement2));
        } else {
            if (i >= aVar.a) {
                return (Announcement) aVar.b;
            }
            Announcement announcement3 = (Announcement) aVar.b;
            aVar.a = i;
            announcement2 = announcement3;
        }
        announcement2.d(announcement.getId());
        announcement2.j2(announcement.getMessage());
        announcement2.h(announcement.getWeight());
        return announcement2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Announcement", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "message", RealmFieldType.STRING, false, false, false);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, Announcement announcement, Map<Z, Long> map) {
        if ((announcement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(announcement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) announcement;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Announcement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Announcement.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(announcement.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, announcement.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(announcement.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(announcement, Long.valueOf(jNativeFindFirstInt));
        String message = announcement.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, message, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, announcement.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Announcement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Announcement.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Announcement announcement = (Announcement) it.next();
            if (!map.containsKey(announcement)) {
                if ((announcement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(announcement)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) announcement;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(announcement, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(announcement.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, announcement.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(announcement.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(announcement, Long.valueOf(jNativeFindFirstInt));
                String message = announcement.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, message, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, announcement.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, Announcement announcement, Map<Z, Long> map) {
        if ((announcement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(announcement)) {
            io.realm.internal.o oVar = (io.realm.internal.o) announcement;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Announcement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Announcement.class);
        long j = aVar.e;
        announcement.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, announcement.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(announcement.getId()));
        }
        map.put(announcement, Long.valueOf(jNativeFindFirstInt));
        String message = announcement.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, message, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, announcement.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Announcement.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Announcement.class);
        long j = aVar.e;
        while (it.hasNext()) {
            Announcement announcement = (Announcement) it.next();
            if (!map.containsKey(announcement)) {
                if ((announcement instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(announcement)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) announcement;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(announcement, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                announcement.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, announcement.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(announcement.getId()));
                }
                map.put(announcement, Long.valueOf(jNativeFindFirstInt));
                String message = announcement.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, message, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, announcement.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Announcement.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AnnouncementRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_announcementrealmproxy;
    }

    static Announcement ln(M m, a aVar, Announcement announcement, Announcement announcement2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Announcement.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(announcement2.getId()));
        osObjectBuilder.n1(aVar.f, announcement2.getMessage());
        osObjectBuilder.i1(aVar.g, Long.valueOf(announcement2.getWeight()));
        osObjectBuilder.p1();
        return announcement;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<Announcement> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Announcement, io.realm.InterfaceC1602s1
    /* JADX INFO: renamed from: X1 */
    public String getMessage() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Announcement, io.realm.InterfaceC1602s1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Announcement, io.realm.InterfaceC1602s1
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Announcement, io.realm.InterfaceC1602s1
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.e.e().i();
        return this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Announcement, io.realm.InterfaceC1602s1
    public void h(long j) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.g, j);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.g, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Announcement, io.realm.InterfaceC1602s1
    public void j2(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
