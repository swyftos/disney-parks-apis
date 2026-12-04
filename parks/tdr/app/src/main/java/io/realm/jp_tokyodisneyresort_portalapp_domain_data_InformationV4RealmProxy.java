package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.InformationV4;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy extends InformationV4 implements io.realm.internal.o, B2 {
    private static final OsObjectSchemaInfo i = gn();
    private a g;
    private J<InformationV4> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("InformationV4");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("informationCategoryValue", "informationCategoryValue", osObjectSchemaInfoB);
            this.g = a("informationTargetValue", "informationTargetValue", osObjectSchemaInfoB);
            this.h = a("title", "title", osObjectSchemaInfoB);
            this.i = a("url", "url", osObjectSchemaInfoB);
            this.j = a("startAt", "startAt", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy() {
        this.h.k();
    }

    public static InformationV4 cn(M m, a aVar, InformationV4 informationV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(informationV4);
        if (oVar != null) {
            return (InformationV4) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(InformationV4.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(informationV4.getId()));
        osObjectBuilder.n1(aVar.f, informationV4.getInformationCategoryValue());
        osObjectBuilder.n1(aVar.g, informationV4.getInformationTargetValue());
        osObjectBuilder.n1(aVar.h, informationV4.getTitle());
        osObjectBuilder.n1(aVar.i, informationV4.getUrl());
        osObjectBuilder.d1(aVar.j, informationV4.getStartAt());
        jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(informationV4, jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InformationV4 dn(M m, a aVar, InformationV4 informationV4, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((informationV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) informationV4;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return informationV4;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(informationV4);
        if (oVar2 != null) {
            return (InformationV4) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxy = null;
        if (z) {
            Table tableN1 = m.n1(InformationV4.class);
            long jG = tableN1.g(aVar.e, informationV4.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy();
                    map.put(informationV4, jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxy);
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
        return z2 ? nn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxy, informationV4, map, set) : cn(m, aVar, informationV4, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InformationV4 fn(InformationV4 informationV4, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        InformationV4 informationV5;
        if (i2 > i3 || informationV4 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(informationV4);
        if (aVar == null) {
            informationV5 = new InformationV4();
            map.put(informationV4, new io.realm.internal.o.a<>(i2, informationV5));
        } else {
            if (i2 >= aVar.a) {
                return (InformationV4) aVar.b;
            }
            InformationV4 informationV6 = (InformationV4) aVar.b;
            aVar.a = i2;
            informationV5 = informationV6;
        }
        informationV5.d(informationV4.getId());
        informationV5.D7(informationV4.getInformationCategoryValue());
        informationV5.pj(informationV4.getInformationTargetValue());
        informationV5.i(informationV4.getTitle());
        informationV5.u(informationV4.getUrl());
        informationV5.B(informationV4.getStartAt());
        return informationV5;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "InformationV4", false, 6, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "informationCategoryValue", realmFieldType, false, false, true);
        bVar.b("", "informationTargetValue", realmFieldType, false, false, false);
        bVar.b("", "title", realmFieldType, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, true);
        bVar.b("", "startAt", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, InformationV4 informationV4, Map<Z, Long> map) {
        if ((informationV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) informationV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(InformationV4.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationV4.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(informationV4.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, informationV4.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(informationV4.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(informationV4, Long.valueOf(jNativeFindFirstInt));
        String informationCategoryValue = informationV4.getInformationCategoryValue();
        if (informationCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, informationCategoryValue, false);
        }
        String informationTargetValue = informationV4.getInformationTargetValue();
        if (informationTargetValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, informationTargetValue, false);
        }
        String title = informationV4.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
        }
        String url = informationV4.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
        }
        Date startAt = informationV4.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jNativeFindFirstInt, startAt.getTime(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(InformationV4.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationV4.class);
        long j = aVar.e;
        while (it.hasNext()) {
            InformationV4 informationV4 = (InformationV4) it.next();
            if (!map.containsKey(informationV4)) {
                if ((informationV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) informationV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(informationV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(informationV4.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, informationV4.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(informationV4.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(informationV4, Long.valueOf(jNativeFindFirstInt));
                String informationCategoryValue = informationV4.getInformationCategoryValue();
                if (informationCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, informationCategoryValue, false);
                }
                String informationTargetValue = informationV4.getInformationTargetValue();
                if (informationTargetValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, informationTargetValue, false);
                }
                String title = informationV4.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
                }
                String url = informationV4.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
                }
                Date startAt = informationV4.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jNativeFindFirstInt, startAt.getTime(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, InformationV4 informationV4, Map<Z, Long> map) {
        if ((informationV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationV4)) {
            io.realm.internal.o oVar = (io.realm.internal.o) informationV4;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(InformationV4.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationV4.class);
        long j = aVar.e;
        informationV4.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, informationV4.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(informationV4.getId()));
        }
        map.put(informationV4, Long.valueOf(jNativeFindFirstInt));
        String informationCategoryValue = informationV4.getInformationCategoryValue();
        if (informationCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, informationCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String informationTargetValue = informationV4.getInformationTargetValue();
        if (informationTargetValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, informationTargetValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String title = informationV4.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        String url = informationV4.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Date startAt = informationV4.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jNativeFindFirstInt, startAt.getTime(), false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(InformationV4.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(InformationV4.class);
        long j = aVar.e;
        while (it.hasNext()) {
            InformationV4 informationV4 = (InformationV4) it.next();
            if (!map.containsKey(informationV4)) {
                if ((informationV4 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(informationV4)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) informationV4;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(informationV4, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                informationV4.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, informationV4.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(informationV4.getId()));
                }
                map.put(informationV4, Long.valueOf(jNativeFindFirstInt));
                String informationCategoryValue = informationV4.getInformationCategoryValue();
                if (informationCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, informationCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String informationTargetValue = informationV4.getInformationTargetValue();
                if (informationTargetValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, informationTargetValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String title = informationV4.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                String url = informationV4.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Date startAt = informationV4.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jNativeFindFirstInt, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(InformationV4.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_InformationV4RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_informationv4realmproxy;
    }

    static InformationV4 nn(M m, a aVar, InformationV4 informationV4, InformationV4 informationV5, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(InformationV4.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(informationV5.getId()));
        osObjectBuilder.n1(aVar.f, informationV5.getInformationCategoryValue());
        osObjectBuilder.n1(aVar.g, informationV5.getInformationTargetValue());
        osObjectBuilder.n1(aVar.h, informationV5.getTitle());
        osObjectBuilder.n1(aVar.i, informationV5.getUrl());
        osObjectBuilder.d1(aVar.j, informationV5.getStartAt());
        osObjectBuilder.p1();
        return informationV4;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    public void B(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                this.h.f().n(this.g.j);
                return;
            } else {
                this.h.f().t(this.g.j, date);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                qVarF.b().N(this.g.j, qVarF.T(), true);
            } else {
                qVarF.b().J(this.g.j, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    public void D7(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'informationCategoryValue' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'informationCategoryValue' to null.");
            }
            qVarF.b().O(this.g.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<InformationV4> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.h.e().i();
        return this.h.f().E(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    /* JADX INFO: renamed from: bb */
    public String getInformationTargetValue() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    public void d(long j) {
        if (this.h.g()) {
            return;
        }
        this.h.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    /* JADX INFO: renamed from: da */
    public String getInformationCategoryValue() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    public void i(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.h.f().a(this.g.h, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.g.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    public void pj(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.g);
                return;
            } else {
                this.h.f().a(this.g.g, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    public void u(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.h.f().a(this.g.i, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.g.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.InformationV4, io.realm.B2
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.h.e().i();
        if (this.h.f().k(this.g.j)) {
            return null;
        }
        return this.h.f().H(this.g.j);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
