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
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy extends OnlineCheckInNoticeInfo implements io.realm.internal.o, G4 {
    private static final OsObjectSchemaInfo i = mn();
    private a g;
    private J<OnlineCheckInNoticeInfo> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckInNoticeInfo");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("sort", "sort", osObjectSchemaInfoB);
            this.g = a("title", "title", osObjectSchemaInfoB);
            this.h = a("url", "url", osObjectSchemaInfoB);
            this.i = a("updatedAt", "updatedAt", osObjectSchemaInfoB);
            this.j = a("isRead", "isRead", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy() {
        this.h.k();
    }

    public static OnlineCheckInNoticeInfo in(M m, a aVar, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckInNoticeInfo);
        if (oVar != null) {
            return (OnlineCheckInNoticeInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckInNoticeInfo.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(onlineCheckInNoticeInfo.getId()));
        osObjectBuilder.h1(aVar.f, Integer.valueOf(onlineCheckInNoticeInfo.getSort()));
        osObjectBuilder.n1(aVar.g, onlineCheckInNoticeInfo.getTitle());
        osObjectBuilder.n1(aVar.h, onlineCheckInNoticeInfo.getUrl());
        osObjectBuilder.d1(aVar.i, onlineCheckInNoticeInfo.getUpdatedAt());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(onlineCheckInNoticeInfo.getIsRead()));
        jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxySn = sn(m, osObjectBuilder.o1());
        map.put(onlineCheckInNoticeInfo, jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckInNoticeInfo jn(M m, a aVar, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((onlineCheckInNoticeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckInNoticeInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckInNoticeInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckInNoticeInfo;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(onlineCheckInNoticeInfo);
        if (oVar2 != null) {
            return (OnlineCheckInNoticeInfo) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(OnlineCheckInNoticeInfo.class);
            long jG = tableN1.g(aVar.e, onlineCheckInNoticeInfo.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy();
                    map.put(onlineCheckInNoticeInfo, jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxy);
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
        return z2 ? tn(m, aVar, jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxy, onlineCheckInNoticeInfo, map, set) : in(m, aVar, onlineCheckInNoticeInfo, z, map, set);
    }

    public static a kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckInNoticeInfo ln(OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2;
        if (i2 > i3 || onlineCheckInNoticeInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckInNoticeInfo);
        if (aVar == null) {
            onlineCheckInNoticeInfo2 = new OnlineCheckInNoticeInfo();
            map.put(onlineCheckInNoticeInfo, new io.realm.internal.o.a<>(i2, onlineCheckInNoticeInfo2));
        } else {
            if (i2 >= aVar.a) {
                return (OnlineCheckInNoticeInfo) aVar.b;
            }
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo3 = (OnlineCheckInNoticeInfo) aVar.b;
            aVar.a = i2;
            onlineCheckInNoticeInfo2 = onlineCheckInNoticeInfo3;
        }
        onlineCheckInNoticeInfo2.X2(onlineCheckInNoticeInfo.getId());
        onlineCheckInNoticeInfo2.P1(onlineCheckInNoticeInfo.getSort());
        onlineCheckInNoticeInfo2.i(onlineCheckInNoticeInfo.getTitle());
        onlineCheckInNoticeInfo2.u(onlineCheckInNoticeInfo.getUrl());
        onlineCheckInNoticeInfo2.q4(onlineCheckInNoticeInfo.getUpdatedAt());
        onlineCheckInNoticeInfo2.Mj(onlineCheckInNoticeInfo.getIsRead());
        return onlineCheckInNoticeInfo2;
    }

    private static OsObjectSchemaInfo mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckInNoticeInfo", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "sort", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "title", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType2, false, false, true);
        bVar.b("", "updatedAt", RealmFieldType.DATE, false, false, false);
        bVar.b("", "isRead", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo nn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, Map<Z, Long> map) {
        if ((onlineCheckInNoticeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckInNoticeInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckInNoticeInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckInNoticeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckInNoticeInfo.class);
        long j = aVar.e;
        Integer numValueOf = Integer.valueOf(onlineCheckInNoticeInfo.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckInNoticeInfo.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Integer.valueOf(onlineCheckInNoticeInfo.getId()));
        } else {
            Table.Q(numValueOf);
        }
        map.put(onlineCheckInNoticeInfo, Long.valueOf(jNativeFindFirstInt));
        Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckInNoticeInfo.getSort(), false);
        String title = onlineCheckInNoticeInfo.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
        }
        String url = onlineCheckInNoticeInfo.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
        }
        Date updatedAt = onlineCheckInNoticeInfo.getUpdatedAt();
        if (updatedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, onlineCheckInNoticeInfo.getIsRead(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckInNoticeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckInNoticeInfo.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = (OnlineCheckInNoticeInfo) it.next();
            if (!map.containsKey(onlineCheckInNoticeInfo)) {
                if ((onlineCheckInNoticeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckInNoticeInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckInNoticeInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckInNoticeInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Integer numValueOf = Integer.valueOf(onlineCheckInNoticeInfo.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckInNoticeInfo.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Integer.valueOf(onlineCheckInNoticeInfo.getId()));
                } else {
                    Table.Q(numValueOf);
                }
                map.put(onlineCheckInNoticeInfo, Long.valueOf(jNativeFindFirstInt));
                Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckInNoticeInfo.getSort(), false);
                String title = onlineCheckInNoticeInfo.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
                }
                String url = onlineCheckInNoticeInfo.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
                }
                Date updatedAt = onlineCheckInNoticeInfo.getUpdatedAt();
                if (updatedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, onlineCheckInNoticeInfo.getIsRead(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, Map<Z, Long> map) {
        if ((onlineCheckInNoticeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckInNoticeInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckInNoticeInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckInNoticeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckInNoticeInfo.class);
        long j = aVar.e;
        onlineCheckInNoticeInfo.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckInNoticeInfo.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Integer.valueOf(onlineCheckInNoticeInfo.getId()));
        }
        map.put(onlineCheckInNoticeInfo, Long.valueOf(jNativeFindFirstInt));
        Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckInNoticeInfo.getSort(), false);
        String title = onlineCheckInNoticeInfo.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String url = onlineCheckInNoticeInfo.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Date updatedAt = onlineCheckInNoticeInfo.getUpdatedAt();
        if (updatedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, onlineCheckInNoticeInfo.getIsRead(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckInNoticeInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckInNoticeInfo.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = (OnlineCheckInNoticeInfo) it.next();
            if (!map.containsKey(onlineCheckInNoticeInfo)) {
                if ((onlineCheckInNoticeInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckInNoticeInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckInNoticeInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckInNoticeInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                onlineCheckInNoticeInfo.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckInNoticeInfo.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Integer.valueOf(onlineCheckInNoticeInfo.getId()));
                }
                map.put(onlineCheckInNoticeInfo, Long.valueOf(jNativeFindFirstInt));
                Table.nativeSetLong(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckInNoticeInfo.getSort(), false);
                String title = onlineCheckInNoticeInfo.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String url = onlineCheckInNoticeInfo.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Date updatedAt = onlineCheckInNoticeInfo.getUpdatedAt();
                if (updatedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, updatedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, onlineCheckInNoticeInfo.getIsRead(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy sn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckInNoticeInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_OnlineCheckInNoticeInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_onlinecheckinnoticeinforealmproxy;
    }

    static OnlineCheckInNoticeInfo tn(M m, a aVar, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo, OnlineCheckInNoticeInfo onlineCheckInNoticeInfo2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckInNoticeInfo.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(onlineCheckInNoticeInfo2.getId()));
        osObjectBuilder.h1(aVar.f, Integer.valueOf(onlineCheckInNoticeInfo2.getSort()));
        osObjectBuilder.n1(aVar.g, onlineCheckInNoticeInfo2.getTitle());
        osObjectBuilder.n1(aVar.h, onlineCheckInNoticeInfo2.getUrl());
        osObjectBuilder.d1(aVar.i, onlineCheckInNoticeInfo2.getUpdatedAt());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(onlineCheckInNoticeInfo2.getIsRead()));
        osObjectBuilder.p1();
        return onlineCheckInNoticeInfo;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<OnlineCheckInNoticeInfo> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    public void Mj(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.j, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.j, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    public void P1(int i2) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().j(this.g.f, i2);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().M(this.g.f, qVarF.T(), i2, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    /* JADX INFO: renamed from: T7 */
    public boolean getIsRead() {
        this.h.e().i();
        return this.h.f().D(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    public void X2(int i2) {
        if (this.h.g()) {
            return;
        }
        this.h.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    /* JADX INFO: renamed from: a */
    public int getId() {
        this.h.e().i();
        return (int) this.h.f().E(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    /* JADX INFO: renamed from: a2 */
    public int getSort() {
        this.h.e().i();
        return (int) this.h.f().E(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    /* JADX INFO: renamed from: e6 */
    public Date getUpdatedAt() {
        this.h.e().i();
        if (this.h.f().k(this.g.i)) {
            return null;
        }
        return this.h.f().H(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    public void i(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.h.f().a(this.g.g, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.g.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    public void q4(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().t(this.g.i, date);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().J(this.g.i, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo, io.realm.G4
    public void u(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.h.f().a(this.g.h, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.g.h, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}
