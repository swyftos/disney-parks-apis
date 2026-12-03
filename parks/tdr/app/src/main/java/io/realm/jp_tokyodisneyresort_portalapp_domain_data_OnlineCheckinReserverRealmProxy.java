package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy extends OnlineCheckinReserver implements io.realm.internal.o, O2 {
    private static final OsObjectSchemaInfo i = jn();
    private a g;
    private J<OnlineCheckinReserver> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinReserver");
            this.e = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f = a("firstName", "firstName", osObjectSchemaInfoB);
            this.g = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.h = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.i = a("countryCode", "countryCode", osObjectSchemaInfoB);
            this.j = a("keyDownloaded", "keyDownloaded", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy() {
        this.h.k();
    }

    public static OnlineCheckinReserver fn(M m, a aVar, OnlineCheckinReserver onlineCheckinReserver, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinReserver);
        if (oVar != null) {
            return (OnlineCheckinReserver) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinReserver.class), set);
        osObjectBuilder.n1(aVar.e, onlineCheckinReserver.getLastName());
        osObjectBuilder.n1(aVar.f, onlineCheckinReserver.getFirstName());
        osObjectBuilder.n1(aVar.g, onlineCheckinReserver.getPronunciationName());
        osObjectBuilder.n1(aVar.h, onlineCheckinReserver.getAvatarImage());
        osObjectBuilder.n1(aVar.i, onlineCheckinReserver.getCountryCode());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(onlineCheckinReserver.getKeyDownloaded()));
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(onlineCheckinReserver, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinReserver gn(M m, a aVar, OnlineCheckinReserver onlineCheckinReserver, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinReserver)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinReserver;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(onlineCheckinReserver);
        return z2 != null ? (OnlineCheckinReserver) z2 : fn(m, aVar, onlineCheckinReserver, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinReserver in(OnlineCheckinReserver onlineCheckinReserver, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinReserver onlineCheckinReserver2;
        if (i2 > i3 || onlineCheckinReserver == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinReserver);
        if (aVar == null) {
            onlineCheckinReserver2 = new OnlineCheckinReserver();
            map.put(onlineCheckinReserver, new io.realm.internal.o.a<>(i2, onlineCheckinReserver2));
        } else {
            if (i2 >= aVar.a) {
                return (OnlineCheckinReserver) aVar.b;
            }
            OnlineCheckinReserver onlineCheckinReserver3 = (OnlineCheckinReserver) aVar.b;
            aVar.a = i2;
            onlineCheckinReserver2 = onlineCheckinReserver3;
        }
        onlineCheckinReserver2.j0(onlineCheckinReserver.getLastName());
        onlineCheckinReserver2.Y(onlineCheckinReserver.getFirstName());
        onlineCheckinReserver2.u1(onlineCheckinReserver.getPronunciationName());
        onlineCheckinReserver2.t1(onlineCheckinReserver.getAvatarImage());
        onlineCheckinReserver2.D1(onlineCheckinReserver.getCountryCode());
        onlineCheckinReserver2.Oc(onlineCheckinReserver.getKeyDownloaded());
        return onlineCheckinReserver2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinReserver", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "lastName", realmFieldType, false, false, false);
        bVar.b("", "firstName", realmFieldType, false, false, false);
        bVar.b("", "pronunciationName", realmFieldType, false, false, false);
        bVar.b("", "avatarImage", realmFieldType, false, false, false);
        bVar.b("", "countryCode", realmFieldType, false, false, false);
        bVar.b("", "keyDownloaded", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, OnlineCheckinReserver onlineCheckinReserver, Map<Z, Long> map) {
        if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinReserver)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinReserver.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
        String lastName = onlineCheckinReserver.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        }
        String firstName = onlineCheckinReserver.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        }
        String pronunciationName = onlineCheckinReserver.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, pronunciationName, false);
        }
        String avatarImage = onlineCheckinReserver.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarImage, false);
        }
        String countryCode = onlineCheckinReserver.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, countryCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinReserver.class);
        while (it.hasNext()) {
            OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) it.next();
            if (!map.containsKey(onlineCheckinReserver)) {
                if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinReserver)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinReserver, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
                String lastName = onlineCheckinReserver.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                }
                String firstName = onlineCheckinReserver.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                }
                String pronunciationName = onlineCheckinReserver.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, pronunciationName, false);
                }
                String avatarImage = onlineCheckinReserver.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarImage, false);
                }
                String countryCode = onlineCheckinReserver.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, countryCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, OnlineCheckinReserver onlineCheckinReserver, Map<Z, Long> map) {
        if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinReserver)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinReserver.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
        String lastName = onlineCheckinReserver.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String firstName = onlineCheckinReserver.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String pronunciationName = onlineCheckinReserver.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String avatarImage = onlineCheckinReserver.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String countryCode = onlineCheckinReserver.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, countryCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinReserver.class);
        while (it.hasNext()) {
            OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) it.next();
            if (!map.containsKey(onlineCheckinReserver)) {
                if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinReserver)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinReserver, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
                String lastName = onlineCheckinReserver.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String firstName = onlineCheckinReserver.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String pronunciationName = onlineCheckinReserver.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String avatarImage = onlineCheckinReserver.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String countryCode = onlineCheckinReserver.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinReserver.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    public void D1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().a(this.g.i, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    /* JADX INFO: renamed from: E1 */
    public String getPronunciationName() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    /* JADX INFO: renamed from: Ee */
    public boolean getKeyDownloaded() {
        this.h.e().i();
        return this.h.f().D(this.g.j);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<OnlineCheckinReserver> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    public void Oc(boolean z) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().x(this.g.j, z);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().I(this.g.j, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    public void Y(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.f);
                return;
            } else {
                this.h.f().a(this.g.f, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    public void j0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.e);
                return;
            } else {
                this.h.f().a(this.g.e, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    public void t1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.h);
                return;
            } else {
                this.h.f().a(this.g.h, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    public void u1(String str) {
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

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.O2
    /* JADX INFO: renamed from: x1 */
    public String getCountryCode() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }
}
