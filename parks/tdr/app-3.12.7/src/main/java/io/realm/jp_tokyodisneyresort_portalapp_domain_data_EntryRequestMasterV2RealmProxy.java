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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy extends EntryRequestMasterV2 implements io.realm.internal.o, S1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35688g = Ln();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f35689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<EntryRequestMasterV2> f35690f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35693g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35694h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestMasterV2");
            this.f35691e = a("title", "title", osObjectSchemaInfoB);
            this.f35692f = a("caution", "caution", osObjectSchemaInfoB);
            this.f35693g = a("buttonLabel", "buttonLabel", osObjectSchemaInfoB);
            this.f35694h = a("characterGreetingDisplayFlg", "characterGreetingDisplayFlg", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35691e = aVar.f35691e;
            aVar2.f35692f = aVar.f35692f;
            aVar2.f35693g = aVar.f35693g;
            aVar2.f35694h = aVar.f35694h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy() {
        this.f35690f.k();
    }

    public static EntryRequestMasterV2 Hn(M m10, a aVar, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(entryRequestMasterV2);
        if (oVar != null) {
            return (EntryRequestMasterV2) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(EntryRequestMasterV2.class), set);
        osObjectBuilder.n1(aVar.f35691e, entryRequestMasterV2.getTitle());
        osObjectBuilder.n1(aVar.f35692f, entryRequestMasterV2.getCaution());
        osObjectBuilder.n1(aVar.f35693g, entryRequestMasterV2.getButtonLabel());
        osObjectBuilder.b1(aVar.f35694h, Boolean.valueOf(entryRequestMasterV2.getCharacterGreetingDisplayFlg()));
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(entryRequestMasterV2, jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestMasterV2 In(M m10, a aVar, EntryRequestMasterV2 entryRequestMasterV2, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestMasterV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return entryRequestMasterV2;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(entryRequestMasterV2);
        return z11 != null ? (EntryRequestMasterV2) z11 : Hn(m10, aVar, entryRequestMasterV2, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestMasterV2 Kn(EntryRequestMasterV2 entryRequestMasterV2, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestMasterV2 entryRequestMasterV3;
        if (i10 > i11 || entryRequestMasterV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestMasterV2);
        if (aVar == null) {
            entryRequestMasterV3 = new EntryRequestMasterV2();
            map.put(entryRequestMasterV2, new io.realm.internal.o.a<>(i10, entryRequestMasterV3));
        } else {
            if (i10 >= aVar.f34852a) {
                return (EntryRequestMasterV2) aVar.f34853b;
            }
            EntryRequestMasterV2 entryRequestMasterV4 = (EntryRequestMasterV2) aVar.f34853b;
            aVar.f34852a = i10;
            entryRequestMasterV3 = entryRequestMasterV4;
        }
        entryRequestMasterV3.h(entryRequestMasterV2.getTitle());
        entryRequestMasterV3.G(entryRequestMasterV2.getCaution());
        entryRequestMasterV3.V2(entryRequestMasterV2.getButtonLabel());
        entryRequestMasterV3.bi(entryRequestMasterV2.getCharacterGreetingDisplayFlg());
        return entryRequestMasterV3;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestMasterV2", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "title", realmFieldType, false, false, false);
        bVar.b("", "caution", realmFieldType, false, false, false);
        bVar.b("", "buttonLabel", realmFieldType, false, false, false);
        bVar.b("", "characterGreetingDisplayFlg", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35688g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, EntryRequestMasterV2 entryRequestMasterV2, Map<Z, Long> map) {
        if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestMasterV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestMasterV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
        String title = entryRequestMasterV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f35691e, jCreateRow, title, false);
        }
        String caution = entryRequestMasterV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f35692f, jCreateRow, caution, false);
        }
        String buttonLabel = entryRequestMasterV2.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.f35693g, jCreateRow, buttonLabel, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35694h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestMasterV2.class);
        while (it.hasNext()) {
            EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) it.next();
            if (!map.containsKey(entryRequestMasterV2)) {
                if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestMasterV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entryRequestMasterV2, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
                String title = entryRequestMasterV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f35691e, jCreateRow, title, false);
                }
                String caution = entryRequestMasterV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f35692f, jCreateRow, caution, false);
                }
                String buttonLabel = entryRequestMasterV2.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.f35693g, jCreateRow, buttonLabel, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35694h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, EntryRequestMasterV2 entryRequestMasterV2, Map<Z, Long> map) {
        if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestMasterV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestMasterV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
        String title = entryRequestMasterV2.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f35691e, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35691e, jCreateRow, false);
        }
        String caution = entryRequestMasterV2.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.f35692f, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35692f, jCreateRow, false);
        }
        String buttonLabel = entryRequestMasterV2.getButtonLabel();
        if (buttonLabel != null) {
            Table.nativeSetString(nativePtr, aVar.f35693g, jCreateRow, buttonLabel, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35693g, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f35694h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntryRequestMasterV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestMasterV2.class);
        while (it.hasNext()) {
            EntryRequestMasterV2 entryRequestMasterV2 = (EntryRequestMasterV2) it.next();
            if (!map.containsKey(entryRequestMasterV2)) {
                if ((entryRequestMasterV2 instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestMasterV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestMasterV2;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entryRequestMasterV2, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestMasterV2, Long.valueOf(jCreateRow));
                String title = entryRequestMasterV2.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f35691e, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35691e, jCreateRow, false);
                }
                String caution = entryRequestMasterV2.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.f35692f, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35692f, jCreateRow, false);
                }
                String buttonLabel = entryRequestMasterV2.getButtonLabel();
                if (buttonLabel != null) {
                    Table.nativeSetString(nativePtr, aVar.f35693g, jCreateRow, buttonLabel, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35693g, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f35694h, jCreateRow, entryRequestMasterV2.getCharacterGreetingDisplayFlg(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(EntryRequestMasterV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestMasterV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestmasterv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    /* JADX INFO: renamed from: D2 */
    public String getButtonLabel() {
        this.f35690f.e().i();
        return this.f35690f.f().O(this.f35689e.f35693g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    public void G(String str) {
        if (!this.f35690f.g()) {
            this.f35690f.e().i();
            if (str == null) {
                this.f35690f.f().n(this.f35689e.f35692f);
                return;
            } else {
                this.f35690f.f().a(this.f35689e.f35692f, str);
                return;
            }
        }
        if (this.f35690f.c()) {
            io.realm.internal.q qVarF = this.f35690f.f();
            if (str == null) {
                qVarF.b().N(this.f35689e.f35692f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35689e.f35692f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    /* JADX INFO: renamed from: Ga */
    public boolean getCharacterGreetingDisplayFlg() {
        this.f35690f.e().i();
        return this.f35690f.f().D(this.f35689e.f35694h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.f35690f.e().i();
        return this.f35690f.f().O(this.f35689e.f35692f);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35690f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    public void V2(String str) {
        if (!this.f35690f.g()) {
            this.f35690f.e().i();
            if (str == null) {
                this.f35690f.f().n(this.f35689e.f35693g);
                return;
            } else {
                this.f35690f.f().a(this.f35689e.f35693g, str);
                return;
            }
        }
        if (this.f35690f.c()) {
            io.realm.internal.q qVarF = this.f35690f.f();
            if (str == null) {
                qVarF.b().N(this.f35689e.f35693g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35689e.f35693g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    public void bi(boolean z10) {
        if (!this.f35690f.g()) {
            this.f35690f.e().i();
            this.f35690f.f().x(this.f35689e.f35694h, z10);
        } else if (this.f35690f.c()) {
            io.realm.internal.q qVarF = this.f35690f.f();
            qVarF.b().I(this.f35689e.f35694h, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    public void h(String str) {
        if (!this.f35690f.g()) {
            this.f35690f.e().i();
            if (str == null) {
                this.f35690f.f().n(this.f35689e.f35691e);
                return;
            } else {
                this.f35690f.f().a(this.f35689e.f35691e, str);
                return;
            }
        }
        if (this.f35690f.c()) {
            io.realm.internal.q qVarF = this.f35690f.f();
            if (str == null) {
                qVarF.b().N(this.f35689e.f35691e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35689e.f35691e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2, io.realm.S1
    /* JADX INFO: renamed from: i */
    public String getTitle() {
        this.f35690f.e().i();
        return this.f35690f.f().O(this.f35689e.f35691e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35690f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35689e = (a) dVar.c();
        J<EntryRequestMasterV2> j10 = new J<>(this);
        this.f35690f = j10;
        j10.m(dVar.e());
        this.f35690f.n(dVar.f());
        this.f35690f.j(dVar.b());
        this.f35690f.l(dVar.d());
    }
}
