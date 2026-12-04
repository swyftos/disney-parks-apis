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
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy extends OnlineCheckinNotice implements io.realm.internal.o, N2 {
    private static final OsObjectSchemaInfo h = gn();
    private a f;
    private J<OnlineCheckinNotice> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinNotice");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("sort", "sort", osObjectSchemaInfoB);
            this.g = a("title", "title", osObjectSchemaInfoB);
            this.h = a("url", "url", osObjectSchemaInfoB);
            this.i = a("updatedAt", "updatedAt", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy() {
        this.g.k();
    }

    public static OnlineCheckinNotice cn(M m, a aVar, OnlineCheckinNotice onlineCheckinNotice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinNotice);
        if (oVar != null) {
            return (OnlineCheckinNotice) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinNotice.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(onlineCheckinNotice.getId()));
        osObjectBuilder.h1(aVar.f, Integer.valueOf(onlineCheckinNotice.getSort()));
        osObjectBuilder.n1(aVar.g, onlineCheckinNotice.getTitle());
        osObjectBuilder.n1(aVar.h, onlineCheckinNotice.getUrl());
        osObjectBuilder.d1(aVar.i, onlineCheckinNotice.getUpdatedAt());
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(onlineCheckinNotice, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinNotice dn(M m, a aVar, OnlineCheckinNotice onlineCheckinNotice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((onlineCheckinNotice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinNotice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinNotice;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinNotice;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(onlineCheckinNotice);
        if (oVar2 != null) {
            return (OnlineCheckinNotice) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(OnlineCheckinNotice.class);
            long jG = tableN1.g(aVar.e, onlineCheckinNotice.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy();
                    map.put(onlineCheckinNotice, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxy);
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
        return z2 ? nn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxy, onlineCheckinNotice, map, set) : cn(m, aVar, onlineCheckinNotice, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinNotice fn(OnlineCheckinNotice onlineCheckinNotice, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinNotice onlineCheckinNotice2;
        if (i > i2 || onlineCheckinNotice == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinNotice);
        if (aVar == null) {
            onlineCheckinNotice2 = new OnlineCheckinNotice();
            map.put(onlineCheckinNotice, new io.realm.internal.o.a<>(i, onlineCheckinNotice2));
        } else {
            if (i >= aVar.a) {
                return (OnlineCheckinNotice) aVar.b;
            }
            OnlineCheckinNotice onlineCheckinNotice3 = (OnlineCheckinNotice) aVar.b;
            aVar.a = i;
            onlineCheckinNotice2 = onlineCheckinNotice3;
        }
        onlineCheckinNotice2.X2(onlineCheckinNotice.getId());
        onlineCheckinNotice2.P1(onlineCheckinNotice.getSort());
        onlineCheckinNotice2.i(onlineCheckinNotice.getTitle());
        onlineCheckinNotice2.u(onlineCheckinNotice.getUrl());
        onlineCheckinNotice2.q4(onlineCheckinNotice.getUpdatedAt());
        return onlineCheckinNotice2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinNotice", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "sort", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "title", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType2, false, false, true);
        bVar.b("", "updatedAt", RealmFieldType.DATE, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, OnlineCheckinNotice onlineCheckinNotice, Map<Z, Long> map) {
        if ((onlineCheckinNotice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinNotice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinNotice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinNotice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinNotice.class);
        long j = aVar.e;
        Integer numValueOf = Integer.valueOf(onlineCheckinNotice.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinNotice.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Integer.valueOf(onlineCheckinNotice.getId()));
        } else {
            Table.Q(numValueOf);
        }
        map.put(onlineCheckinNotice, Long.valueOf(jNativeFindFirstInt));
        Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinNotice.getSort(), false);
        String title = onlineCheckinNotice.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
        }
        String url = onlineCheckinNotice.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
        }
        Date updatedAt = onlineCheckinNotice.getUpdatedAt();
        if (updatedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinNotice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinNotice.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckinNotice onlineCheckinNotice = (OnlineCheckinNotice) it.next();
            if (!map.containsKey(onlineCheckinNotice)) {
                if ((onlineCheckinNotice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinNotice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinNotice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinNotice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Integer numValueOf = Integer.valueOf(onlineCheckinNotice.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinNotice.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Integer.valueOf(onlineCheckinNotice.getId()));
                } else {
                    Table.Q(numValueOf);
                }
                map.put(onlineCheckinNotice, Long.valueOf(jNativeFindFirstInt));
                Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinNotice.getSort(), false);
                String title = onlineCheckinNotice.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
                }
                String url = onlineCheckinNotice.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
                }
                Date updatedAt = onlineCheckinNotice.getUpdatedAt();
                if (updatedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, OnlineCheckinNotice onlineCheckinNotice, Map<Z, Long> map) {
        if ((onlineCheckinNotice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinNotice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinNotice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinNotice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinNotice.class);
        long j = aVar.e;
        onlineCheckinNotice.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinNotice.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Integer.valueOf(onlineCheckinNotice.getId()));
        }
        map.put(onlineCheckinNotice, Long.valueOf(jNativeFindFirstInt));
        Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinNotice.getSort(), false);
        String title = onlineCheckinNotice.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String url = onlineCheckinNotice.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Date updatedAt = onlineCheckinNotice.getUpdatedAt();
        if (updatedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinNotice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinNotice.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckinNotice onlineCheckinNotice = (OnlineCheckinNotice) it.next();
            if (!map.containsKey(onlineCheckinNotice)) {
                if ((onlineCheckinNotice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinNotice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinNotice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinNotice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                onlineCheckinNotice.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinNotice.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Integer.valueOf(onlineCheckinNotice.getId()));
                }
                map.put(onlineCheckinNotice, Long.valueOf(jNativeFindFirstInt));
                Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinNotice.getSort(), false);
                String title = onlineCheckinNotice.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String url = onlineCheckinNotice.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Date updatedAt = onlineCheckinNotice.getUpdatedAt();
                if (updatedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinNotice.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinNoticeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinnoticerealmproxy;
    }

    static OnlineCheckinNotice nn(M m, a aVar, OnlineCheckinNotice onlineCheckinNotice, OnlineCheckinNotice onlineCheckinNotice2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinNotice.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(onlineCheckinNotice2.getId()));
        osObjectBuilder.h1(aVar.f, Integer.valueOf(onlineCheckinNotice2.getSort()));
        osObjectBuilder.n1(aVar.g, onlineCheckinNotice2.getTitle());
        osObjectBuilder.n1(aVar.h, onlineCheckinNotice2.getUrl());
        osObjectBuilder.d1(aVar.i, onlineCheckinNotice2.getUpdatedAt());
        osObjectBuilder.p1();
        return onlineCheckinNotice;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<OnlineCheckinNotice> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    public void P1(int i) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.f, i);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.f, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    public void X2(int i) {
        if (this.g.g()) {
            return;
        }
        this.g.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    /* JADX INFO: renamed from: a */
    public int getId() {
        this.g.e().i();
        return (int) this.g.f().E(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    /* JADX INFO: renamed from: a2 */
    public int getSort() {
        this.g.e().i();
        return (int) this.g.f().E(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    /* JADX INFO: renamed from: e6 */
    public Date getUpdatedAt() {
        this.g.e().i();
        if (this.g.f().k(this.f.i)) {
            return null;
        }
        return this.g.f().H(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    public void i(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    public void q4(Date date) {
        if (!this.g.g()) {
            this.g.e().i();
            if (date == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().t(this.f.i, date);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (date == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().J(this.f.i, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice, io.realm.N2
    public void u(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.g.f().a(this.f.h, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.f.h, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}
