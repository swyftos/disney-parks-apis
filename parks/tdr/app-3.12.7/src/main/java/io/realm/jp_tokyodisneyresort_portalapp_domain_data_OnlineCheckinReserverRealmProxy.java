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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy extends OnlineCheckinReserver implements io.realm.internal.o, S2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36307i = Pn();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f36308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private J<OnlineCheckinReserver> f36309h;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36310e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36311f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36312g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36313h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f36314i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f36315j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinReserver");
            this.f36310e = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f36311f = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f36312g = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.f36313h = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.f36314i = a("countryCode", "countryCode", osObjectSchemaInfoB);
            this.f36315j = a("keyDownloaded", "keyDownloaded", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36310e = aVar.f36310e;
            aVar2.f36311f = aVar.f36311f;
            aVar2.f36312g = aVar.f36312g;
            aVar2.f36313h = aVar.f36313h;
            aVar2.f36314i = aVar.f36314i;
            aVar2.f36315j = aVar.f36315j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy() {
        this.f36309h.k();
    }

    public static OnlineCheckinReserver Ln(M m10, a aVar, OnlineCheckinReserver onlineCheckinReserver, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinReserver);
        if (oVar != null) {
            return (OnlineCheckinReserver) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(OnlineCheckinReserver.class), set);
        osObjectBuilder.n1(aVar.f36310e, onlineCheckinReserver.getLastName());
        osObjectBuilder.n1(aVar.f36311f, onlineCheckinReserver.getFirstName());
        osObjectBuilder.n1(aVar.f36312g, onlineCheckinReserver.getPronunciationName());
        osObjectBuilder.n1(aVar.f36313h, onlineCheckinReserver.getAvatarImage());
        osObjectBuilder.n1(aVar.f36314i, onlineCheckinReserver.getCountryCode());
        osObjectBuilder.b1(aVar.f36315j, Boolean.valueOf(onlineCheckinReserver.getKeyDownloaded()));
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxyVn = Vn(m10, osObjectBuilder.o1());
        map.put(onlineCheckinReserver, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxyVn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxyVn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinReserver Mn(M m10, a aVar, OnlineCheckinReserver onlineCheckinReserver, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinReserver)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return onlineCheckinReserver;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(onlineCheckinReserver);
        return z11 != null ? (OnlineCheckinReserver) z11 : Ln(m10, aVar, onlineCheckinReserver, z10, map, set);
    }

    public static a Nn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinReserver On(OnlineCheckinReserver onlineCheckinReserver, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinReserver onlineCheckinReserver2;
        if (i10 > i11 || onlineCheckinReserver == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinReserver);
        if (aVar == null) {
            onlineCheckinReserver2 = new OnlineCheckinReserver();
            map.put(onlineCheckinReserver, new io.realm.internal.o.a<>(i10, onlineCheckinReserver2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (OnlineCheckinReserver) aVar.f34853b;
            }
            OnlineCheckinReserver onlineCheckinReserver3 = (OnlineCheckinReserver) aVar.f34853b;
            aVar.f34852a = i10;
            onlineCheckinReserver2 = onlineCheckinReserver3;
        }
        onlineCheckinReserver2.j0(onlineCheckinReserver.getLastName());
        onlineCheckinReserver2.Y(onlineCheckinReserver.getFirstName());
        onlineCheckinReserver2.u1(onlineCheckinReserver.getPronunciationName());
        onlineCheckinReserver2.t1(onlineCheckinReserver.getAvatarImage());
        onlineCheckinReserver2.E1(onlineCheckinReserver.getCountryCode());
        onlineCheckinReserver2.bd(onlineCheckinReserver.getKeyDownloaded());
        return onlineCheckinReserver2;
    }

    private static OsObjectSchemaInfo Pn() {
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

    public static OsObjectSchemaInfo Qn() {
        return f36307i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, OnlineCheckinReserver onlineCheckinReserver, Map<Z, Long> map) {
        if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinReserver)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinReserver.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
        String lastName = onlineCheckinReserver.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36310e, jCreateRow, lastName, false);
        }
        String firstName = onlineCheckinReserver.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36311f, jCreateRow, firstName, false);
        }
        String pronunciationName = onlineCheckinReserver.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f36312g, jCreateRow, pronunciationName, false);
        }
        String avatarImage = onlineCheckinReserver.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f36313h, jCreateRow, avatarImage, false);
        }
        String countryCode = onlineCheckinReserver.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36314i, jCreateRow, countryCode, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36315j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinReserver.class);
        while (it.hasNext()) {
            OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) it.next();
            if (!map.containsKey(onlineCheckinReserver)) {
                if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinReserver)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(onlineCheckinReserver, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
                String lastName = onlineCheckinReserver.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36310e, jCreateRow, lastName, false);
                }
                String firstName = onlineCheckinReserver.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36311f, jCreateRow, firstName, false);
                }
                String pronunciationName = onlineCheckinReserver.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36312g, jCreateRow, pronunciationName, false);
                }
                String avatarImage = onlineCheckinReserver.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f36313h, jCreateRow, avatarImage, false);
                }
                String countryCode = onlineCheckinReserver.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36314i, jCreateRow, countryCode, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36315j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Tn(M m10, OnlineCheckinReserver onlineCheckinReserver, Map<Z, Long> map) {
        if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinReserver)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinReserver.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
        String lastName = onlineCheckinReserver.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36310e, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36310e, jCreateRow, false);
        }
        String firstName = onlineCheckinReserver.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36311f, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36311f, jCreateRow, false);
        }
        String pronunciationName = onlineCheckinReserver.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f36312g, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36312g, jCreateRow, false);
        }
        String avatarImage = onlineCheckinReserver.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f36313h, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36313h, jCreateRow, false);
        }
        String countryCode = onlineCheckinReserver.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36314i, jCreateRow, countryCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36314i, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36315j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Un(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(OnlineCheckinReserver.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinReserver.class);
        while (it.hasNext()) {
            OnlineCheckinReserver onlineCheckinReserver = (OnlineCheckinReserver) it.next();
            if (!map.containsKey(onlineCheckinReserver)) {
                if ((onlineCheckinReserver instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinReserver)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinReserver;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(onlineCheckinReserver, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinReserver, Long.valueOf(jCreateRow));
                String lastName = onlineCheckinReserver.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36310e, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36310e, jCreateRow, false);
                }
                String firstName = onlineCheckinReserver.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36311f, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36311f, jCreateRow, false);
                }
                String pronunciationName = onlineCheckinReserver.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36312g, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36312g, jCreateRow, false);
                }
                String avatarImage = onlineCheckinReserver.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f36313h, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36313h, jCreateRow, false);
                }
                String countryCode = onlineCheckinReserver.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36314i, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36314i, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36315j, jCreateRow, onlineCheckinReserver.getKeyDownloaded(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy Vn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(OnlineCheckinReserver.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinReserverRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinreserverrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    public void E1(String str) {
        if (!this.f36309h.g()) {
            this.f36309h.e().i();
            if (str == null) {
                this.f36309h.f().n(this.f36308g.f36314i);
                return;
            } else {
                this.f36309h.f().a(this.f36308g.f36314i, str);
                return;
            }
        }
        if (this.f36309h.c()) {
            io.realm.internal.q qVarF = this.f36309h.f();
            if (str == null) {
                qVarF.b().N(this.f36308g.f36314i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36308g.f36314i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    /* JADX INFO: renamed from: G1 */
    public String getPronunciationName() {
        this.f36309h.e().i();
        return this.f36309h.f().O(this.f36308g.f36312g);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36309h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    /* JADX INFO: renamed from: Ue */
    public boolean getKeyDownloaded() {
        this.f36309h.e().i();
        return this.f36309h.f().D(this.f36308g.f36315j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f36309h.e().i();
        return this.f36309h.f().O(this.f36308g.f36311f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    public void Y(String str) {
        if (!this.f36309h.g()) {
            this.f36309h.e().i();
            if (str == null) {
                this.f36309h.f().n(this.f36308g.f36311f);
                return;
            } else {
                this.f36309h.f().a(this.f36308g.f36311f, str);
                return;
            }
        }
        if (this.f36309h.c()) {
            io.realm.internal.q qVarF = this.f36309h.f();
            if (str == null) {
                qVarF.b().N(this.f36308g.f36311f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36308g.f36311f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    public void bd(boolean z10) {
        if (!this.f36309h.g()) {
            this.f36309h.e().i();
            this.f36309h.f().x(this.f36308g.f36315j, z10);
        } else if (this.f36309h.c()) {
            io.realm.internal.q qVarF = this.f36309h.f();
            qVarF.b().I(this.f36308g.f36315j, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    public void j0(String str) {
        if (!this.f36309h.g()) {
            this.f36309h.e().i();
            if (str == null) {
                this.f36309h.f().n(this.f36308g.f36310e);
                return;
            } else {
                this.f36309h.f().a(this.f36308g.f36310e, str);
                return;
            }
        }
        if (this.f36309h.c()) {
            io.realm.internal.q qVarF = this.f36309h.f();
            if (str == null) {
                qVarF.b().N(this.f36308g.f36310e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36308g.f36310e, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36309h != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36308g = (a) dVar.c();
        J<OnlineCheckinReserver> j10 = new J<>(this);
        this.f36309h = j10;
        j10.m(dVar.e());
        this.f36309h.n(dVar.f());
        this.f36309h.j(dVar.b());
        this.f36309h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f36309h.e().i();
        return this.f36309h.f().O(this.f36308g.f36310e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.f36309h.e().i();
        return this.f36309h.f().O(this.f36308g.f36313h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    public void t1(String str) {
        if (!this.f36309h.g()) {
            this.f36309h.e().i();
            if (str == null) {
                this.f36309h.f().n(this.f36308g.f36313h);
                return;
            } else {
                this.f36309h.f().a(this.f36308g.f36313h, str);
                return;
            }
        }
        if (this.f36309h.c()) {
            io.realm.internal.q qVarF = this.f36309h.f();
            if (str == null) {
                qVarF.b().N(this.f36308g.f36313h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36308g.f36313h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    public void u1(String str) {
        if (!this.f36309h.g()) {
            this.f36309h.e().i();
            if (str == null) {
                this.f36309h.f().n(this.f36308g.f36312g);
                return;
            } else {
                this.f36309h.f().a(this.f36308g.f36312g, str);
                return;
            }
        }
        if (this.f36309h.c()) {
            io.realm.internal.q qVarF = this.f36309h.f();
            if (str == null) {
                qVarF.b().N(this.f36308g.f36312g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36308g.f36312g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinReserver, io.realm.S2
    /* JADX INFO: renamed from: y1 */
    public String getCountryCode() {
        this.f36309h.e().i();
        return this.f36309h.f().O(this.f36308g.f36314i);
    }
}
