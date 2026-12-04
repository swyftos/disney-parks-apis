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
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy extends SpotlightButton implements io.realm.internal.o, InterfaceC1488b4 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<SpotlightButton> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SpotlightButton");
            this.e = a("spotlightButtonActionValue", "spotlightButtonActionValue", osObjectSchemaInfoB);
            this.f = a("label", "label", osObjectSchemaInfoB);
            this.g = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.h = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy() {
        this.f.k();
    }

    public static SpotlightButton dn(M m, a aVar, SpotlightButton spotlightButton, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(spotlightButton);
        if (oVar != null) {
            return (SpotlightButton) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SpotlightButton.class), set);
        osObjectBuilder.n1(aVar.e, spotlightButton.getSpotlightButtonActionValue());
        osObjectBuilder.n1(aVar.f, spotlightButton.getLabel());
        osObjectBuilder.n1(aVar.g, spotlightButton.getFacilityCode());
        osObjectBuilder.n1(aVar.h, spotlightButton.getFacilityCategoryValue());
        jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy jp_tokyodisneyresort_portalapp_domain_data_spotlightbuttonrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(spotlightButton, jp_tokyodisneyresort_portalapp_domain_data_spotlightbuttonrealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_spotlightbuttonrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpotlightButton en(M m, a aVar, SpotlightButton spotlightButton, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((spotlightButton instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightButton)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightButton;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return spotlightButton;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(spotlightButton);
        return z2 != null ? (SpotlightButton) z2 : dn(m, aVar, spotlightButton, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpotlightButton gn(SpotlightButton spotlightButton, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SpotlightButton spotlightButton2;
        if (i > i2 || spotlightButton == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(spotlightButton);
        if (aVar == null) {
            spotlightButton2 = new SpotlightButton();
            map.put(spotlightButton, new io.realm.internal.o.a<>(i, spotlightButton2));
        } else {
            if (i >= aVar.a) {
                return (SpotlightButton) aVar.b;
            }
            SpotlightButton spotlightButton3 = (SpotlightButton) aVar.b;
            aVar.a = i;
            spotlightButton2 = spotlightButton3;
        }
        spotlightButton2.Uc(spotlightButton.getSpotlightButtonActionValue());
        spotlightButton2.nm(spotlightButton.getLabel());
        spotlightButton2.g(spotlightButton.getFacilityCode());
        spotlightButton2.V0(spotlightButton.getFacilityCategoryValue());
        return spotlightButton2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SpotlightButton", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "spotlightButtonActionValue", realmFieldType, false, false, true);
        bVar.b("", "label", realmFieldType, false, false, true);
        bVar.b("", "facilityCode", realmFieldType, false, false, false);
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, SpotlightButton spotlightButton, Map<Z, Long> map) {
        if ((spotlightButton instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightButton)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightButton;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpotlightButton.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightButton.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlightButton, Long.valueOf(jCreateRow));
        String spotlightButtonActionValue = spotlightButton.getSpotlightButtonActionValue();
        if (spotlightButtonActionValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, spotlightButtonActionValue, false);
        }
        String label = spotlightButton.getLabel();
        if (label != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, label, false);
        }
        String facilityCode = spotlightButton.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        }
        String facilityCategoryValue = spotlightButton.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCategoryValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpotlightButton.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightButton.class);
        while (it.hasNext()) {
            SpotlightButton spotlightButton = (SpotlightButton) it.next();
            if (!map.containsKey(spotlightButton)) {
                if ((spotlightButton instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightButton)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlightButton;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlightButton, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlightButton, Long.valueOf(jCreateRow));
                String spotlightButtonActionValue = spotlightButton.getSpotlightButtonActionValue();
                if (spotlightButtonActionValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, spotlightButtonActionValue, false);
                }
                String label = spotlightButton.getLabel();
                if (label != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, label, false);
                }
                String facilityCode = spotlightButton.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                }
                String facilityCategoryValue = spotlightButton.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCategoryValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, SpotlightButton spotlightButton, Map<Z, Long> map) {
        if ((spotlightButton instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightButton)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightButton;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpotlightButton.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightButton.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlightButton, Long.valueOf(jCreateRow));
        String spotlightButtonActionValue = spotlightButton.getSpotlightButtonActionValue();
        if (spotlightButtonActionValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, spotlightButtonActionValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String label = spotlightButton.getLabel();
        if (label != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, label, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String facilityCode = spotlightButton.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String facilityCategoryValue = spotlightButton.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCategoryValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpotlightButton.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightButton.class);
        while (it.hasNext()) {
            SpotlightButton spotlightButton = (SpotlightButton) it.next();
            if (!map.containsKey(spotlightButton)) {
                if ((spotlightButton instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightButton)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlightButton;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlightButton, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlightButton, Long.valueOf(jCreateRow));
                String spotlightButtonActionValue = spotlightButton.getSpotlightButtonActionValue();
                if (spotlightButtonActionValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, spotlightButtonActionValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String label = spotlightButton.getLabel();
                if (label != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, label, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String facilityCode = spotlightButton.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String facilityCategoryValue = spotlightButton.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SpotlightButton.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy jp_tokyodisneyresort_portalapp_domain_data_spotlightbuttonrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_spotlightbuttonrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    /* JADX INFO: renamed from: Hk */
    public String getLabel() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<SpotlightButton> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    /* JADX INFO: renamed from: Ni */
    public String getSpotlightButtonActionValue() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    public void Uc(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'spotlightButtonActionValue' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'spotlightButtonActionValue' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    public void V0(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().a(this.e.h, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    public void g(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.g);
                return;
            } else {
                this.f.f().a(this.e.g, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton, io.realm.InterfaceC1488b4
    public void nm(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'label' to null.");
            }
            this.f.f().a(this.e.f, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'label' to null.");
            }
            qVarF.b().O(this.e.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}
