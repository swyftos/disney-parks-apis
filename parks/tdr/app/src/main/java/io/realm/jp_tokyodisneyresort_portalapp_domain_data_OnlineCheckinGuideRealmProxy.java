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
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy extends OnlineCheckinGuide implements io.realm.internal.o, M2 {
    private static final OsObjectSchemaInfo i = jn();
    private a g;
    private J<OnlineCheckinGuide> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinGuide");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("onlineCheckinGuideCodeValue", "onlineCheckinGuideCodeValue", osObjectSchemaInfoB);
            this.g = a("sort", "sort", osObjectSchemaInfoB);
            this.h = a("title", "title", osObjectSchemaInfoB);
            this.i = a("url", "url", osObjectSchemaInfoB);
            this.j = a("locationTypeValue", "locationTypeValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy() {
        this.h.k();
    }

    public static OnlineCheckinGuide fn(M m, a aVar, OnlineCheckinGuide onlineCheckinGuide, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinGuide);
        if (oVar != null) {
            return (OnlineCheckinGuide) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinGuide.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(onlineCheckinGuide.getId()));
        osObjectBuilder.n1(aVar.f, onlineCheckinGuide.getOnlineCheckinGuideCodeValue());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(onlineCheckinGuide.getSort()));
        osObjectBuilder.n1(aVar.h, onlineCheckinGuide.getTitle());
        osObjectBuilder.n1(aVar.i, onlineCheckinGuide.getUrl());
        osObjectBuilder.n1(aVar.j, onlineCheckinGuide.getLocationTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(onlineCheckinGuide, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinGuide gn(M m, a aVar, OnlineCheckinGuide onlineCheckinGuide, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((onlineCheckinGuide instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGuide)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGuide;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinGuide;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(onlineCheckinGuide);
        if (oVar2 != null) {
            return (OnlineCheckinGuide) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(OnlineCheckinGuide.class);
            long jG = tableN1.g(aVar.e, onlineCheckinGuide.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy();
                    map.put(onlineCheckinGuide, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxy);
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
        return z2 ? qn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxy, onlineCheckinGuide, map, set) : fn(m, aVar, onlineCheckinGuide, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinGuide in(OnlineCheckinGuide onlineCheckinGuide, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinGuide onlineCheckinGuide2;
        if (i2 > i3 || onlineCheckinGuide == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinGuide);
        if (aVar == null) {
            onlineCheckinGuide2 = new OnlineCheckinGuide();
            map.put(onlineCheckinGuide, new io.realm.internal.o.a<>(i2, onlineCheckinGuide2));
        } else {
            if (i2 >= aVar.a) {
                return (OnlineCheckinGuide) aVar.b;
            }
            OnlineCheckinGuide onlineCheckinGuide3 = (OnlineCheckinGuide) aVar.b;
            aVar.a = i2;
            onlineCheckinGuide2 = onlineCheckinGuide3;
        }
        onlineCheckinGuide2.X2(onlineCheckinGuide.getId());
        onlineCheckinGuide2.Cd(onlineCheckinGuide.getOnlineCheckinGuideCodeValue());
        onlineCheckinGuide2.P1(onlineCheckinGuide.getSort());
        onlineCheckinGuide2.i(onlineCheckinGuide.getTitle());
        onlineCheckinGuide2.u(onlineCheckinGuide.getUrl());
        onlineCheckinGuide2.jk(onlineCheckinGuide.getLocationTypeValue());
        return onlineCheckinGuide2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinGuide", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "onlineCheckinGuideCodeValue", realmFieldType2, false, false, true);
        bVar.b("", "sort", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType2, false, false, true);
        bVar.b("", "url", realmFieldType2, false, false, true);
        bVar.b("", "locationTypeValue", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, OnlineCheckinGuide onlineCheckinGuide, Map<Z, Long> map) {
        if ((onlineCheckinGuide instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGuide)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGuide;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinGuide.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGuide.class);
        long j = aVar.e;
        Integer numValueOf = Integer.valueOf(onlineCheckinGuide.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinGuide.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Integer.valueOf(onlineCheckinGuide.getId()));
        } else {
            Table.Q(numValueOf);
        }
        map.put(onlineCheckinGuide, Long.valueOf(jNativeFindFirstInt));
        String onlineCheckinGuideCodeValue = onlineCheckinGuide.getOnlineCheckinGuideCodeValue();
        if (onlineCheckinGuideCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinGuideCodeValue, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, onlineCheckinGuide.getSort(), false);
        String title = onlineCheckinGuide.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
        }
        String url = onlineCheckinGuide.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
        }
        String locationTypeValue = onlineCheckinGuide.getLocationTypeValue();
        if (locationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, locationTypeValue, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinGuide.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGuide.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckinGuide onlineCheckinGuide = (OnlineCheckinGuide) it.next();
            if (!map.containsKey(onlineCheckinGuide)) {
                if ((onlineCheckinGuide instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGuide)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGuide;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinGuide, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Integer numValueOf = Integer.valueOf(onlineCheckinGuide.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinGuide.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Integer.valueOf(onlineCheckinGuide.getId()));
                } else {
                    Table.Q(numValueOf);
                }
                map.put(onlineCheckinGuide, Long.valueOf(jNativeFindFirstInt));
                String onlineCheckinGuideCodeValue = onlineCheckinGuide.getOnlineCheckinGuideCodeValue();
                if (onlineCheckinGuideCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinGuideCodeValue, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, onlineCheckinGuide.getSort(), false);
                String title = onlineCheckinGuide.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
                }
                String url = onlineCheckinGuide.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
                }
                String locationTypeValue = onlineCheckinGuide.getLocationTypeValue();
                if (locationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, locationTypeValue, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, OnlineCheckinGuide onlineCheckinGuide, Map<Z, Long> map) {
        if ((onlineCheckinGuide instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGuide)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGuide;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinGuide.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGuide.class);
        long j = aVar.e;
        onlineCheckinGuide.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinGuide.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Integer.valueOf(onlineCheckinGuide.getId()));
        }
        map.put(onlineCheckinGuide, Long.valueOf(jNativeFindFirstInt));
        String onlineCheckinGuideCodeValue = onlineCheckinGuide.getOnlineCheckinGuideCodeValue();
        if (onlineCheckinGuideCodeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinGuideCodeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, onlineCheckinGuide.getSort(), false);
        String title = onlineCheckinGuide.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        String url = onlineCheckinGuide.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        String locationTypeValue = onlineCheckinGuide.getLocationTypeValue();
        if (locationTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, locationTypeValue, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinGuide.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGuide.class);
        long j = aVar.e;
        while (it.hasNext()) {
            OnlineCheckinGuide onlineCheckinGuide = (OnlineCheckinGuide) it.next();
            if (!map.containsKey(onlineCheckinGuide)) {
                if ((onlineCheckinGuide instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGuide)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGuide;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinGuide, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                onlineCheckinGuide.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, onlineCheckinGuide.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Integer.valueOf(onlineCheckinGuide.getId()));
                }
                map.put(onlineCheckinGuide, Long.valueOf(jNativeFindFirstInt));
                String onlineCheckinGuideCodeValue = onlineCheckinGuide.getOnlineCheckinGuideCodeValue();
                if (onlineCheckinGuideCodeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, onlineCheckinGuideCodeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.g, jNativeFindFirstInt, onlineCheckinGuide.getSort(), false);
                String title = onlineCheckinGuide.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                String url = onlineCheckinGuide.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jNativeFindFirstInt, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                String locationTypeValue = onlineCheckinGuide.getLocationTypeValue();
                if (locationTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jNativeFindFirstInt, locationTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinGuide.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGuideRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinguiderealmproxy;
    }

    static OnlineCheckinGuide qn(M m, a aVar, OnlineCheckinGuide onlineCheckinGuide, OnlineCheckinGuide onlineCheckinGuide2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinGuide.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(onlineCheckinGuide2.getId()));
        osObjectBuilder.n1(aVar.f, onlineCheckinGuide2.getOnlineCheckinGuideCodeValue());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(onlineCheckinGuide2.getSort()));
        osObjectBuilder.n1(aVar.h, onlineCheckinGuide2.getTitle());
        osObjectBuilder.n1(aVar.i, onlineCheckinGuide2.getUrl());
        osObjectBuilder.n1(aVar.j, onlineCheckinGuide2.getLocationTypeValue());
        osObjectBuilder.p1();
        return onlineCheckinGuide;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    public void Cd(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'onlineCheckinGuideCodeValue' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'onlineCheckinGuideCodeValue' to null.");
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
        J<OnlineCheckinGuide> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    public void P1(int i2) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().j(this.g.g, i2);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().M(this.g.g, qVarF.T(), i2, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    public void X2(int i2) {
        if (this.h.g()) {
            return;
        }
        this.h.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    /* JADX INFO: renamed from: a */
    public int getId() {
        this.h.e().i();
        return (int) this.h.f().E(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    /* JADX INFO: renamed from: a2 */
    public int getSort() {
        this.h.e().i();
        return (int) this.h.f().E(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    /* JADX INFO: renamed from: am */
    public String getOnlineCheckinGuideCodeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    public void jk(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.j);
                return;
            } else {
                this.h.f().a(this.g.j, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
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

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide, io.realm.M2
    /* JADX INFO: renamed from: z8 */
    public String getLocationTypeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }
}
