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
import jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_TakeoverMasterRealmProxy extends TakeoverMaster implements io.realm.internal.o, InterfaceC3583s4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37242e = Ln();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f37243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<TakeoverMaster> f37244d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f37246f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("TakeoverMaster");
            this.f37245e = a("takeoverEnabled", "takeoverEnabled", osObjectSchemaInfoB);
            this.f37246f = a("showTds25", "showTds25", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f37245e = aVar.f37245e;
            aVar2.f37246f = aVar.f37246f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_TakeoverMasterRealmProxy() {
        this.f37244d.k();
    }

    public static TakeoverMaster Hn(M m10, a aVar, TakeoverMaster takeoverMaster, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(takeoverMaster);
        if (oVar != null) {
            return (TakeoverMaster) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(TakeoverMaster.class), set);
        osObjectBuilder.b1(aVar.f37245e, Boolean.valueOf(takeoverMaster.getTakeoverEnabled()));
        osObjectBuilder.b1(aVar.f37246f, Boolean.valueOf(takeoverMaster.getShowTds25()));
        jp_tokyodisneyresort_portalapp_domain_data_TakeoverMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_takeovermasterrealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(takeoverMaster, jp_tokyodisneyresort_portalapp_domain_data_takeovermasterrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_takeovermasterrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TakeoverMaster In(M m10, a aVar, TakeoverMaster takeoverMaster, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((takeoverMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(takeoverMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) takeoverMaster;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return takeoverMaster;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(takeoverMaster);
        return z11 != null ? (TakeoverMaster) z11 : Hn(m10, aVar, takeoverMaster, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TakeoverMaster Kn(TakeoverMaster takeoverMaster, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        TakeoverMaster takeoverMaster2;
        if (i10 > i11 || takeoverMaster == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(takeoverMaster);
        if (aVar == null) {
            takeoverMaster2 = new TakeoverMaster();
            map.put(takeoverMaster, new io.realm.internal.o.a<>(i10, takeoverMaster2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (TakeoverMaster) aVar.f34853b;
            }
            TakeoverMaster takeoverMaster3 = (TakeoverMaster) aVar.f34853b;
            aVar.f34852a = i10;
            takeoverMaster2 = takeoverMaster3;
        }
        takeoverMaster2.Ae(takeoverMaster.getTakeoverEnabled());
        takeoverMaster2.Xk(takeoverMaster.getShowTds25());
        return takeoverMaster2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "TakeoverMaster", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.BOOLEAN;
        bVar.b("", "takeoverEnabled", realmFieldType, false, false, true);
        bVar.b("", "showTds25", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f37242e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, TakeoverMaster takeoverMaster, Map<Z, Long> map) {
        if ((takeoverMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(takeoverMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) takeoverMaster;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(TakeoverMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(TakeoverMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(takeoverMaster, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f37245e, jCreateRow, takeoverMaster.getTakeoverEnabled(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f37246f, jCreateRow, takeoverMaster.getShowTds25(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(TakeoverMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(TakeoverMaster.class);
        while (it.hasNext()) {
            TakeoverMaster takeoverMaster = (TakeoverMaster) it.next();
            if (!map.containsKey(takeoverMaster)) {
                if ((takeoverMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(takeoverMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) takeoverMaster;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(takeoverMaster, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(takeoverMaster, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f37245e, jCreateRow, takeoverMaster.getTakeoverEnabled(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f37246f, jCreateRow, takeoverMaster.getShowTds25(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, TakeoverMaster takeoverMaster, Map<Z, Long> map) {
        if ((takeoverMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(takeoverMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) takeoverMaster;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(TakeoverMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(TakeoverMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(takeoverMaster, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f37245e, jCreateRow, takeoverMaster.getTakeoverEnabled(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f37246f, jCreateRow, takeoverMaster.getShowTds25(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(TakeoverMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(TakeoverMaster.class);
        while (it.hasNext()) {
            TakeoverMaster takeoverMaster = (TakeoverMaster) it.next();
            if (!map.containsKey(takeoverMaster)) {
                if ((takeoverMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(takeoverMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) takeoverMaster;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(takeoverMaster, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(takeoverMaster, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f37245e, jCreateRow, takeoverMaster.getTakeoverEnabled(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f37246f, jCreateRow, takeoverMaster.getShowTds25(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_TakeoverMasterRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(TakeoverMaster.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_TakeoverMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_takeovermasterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_TakeoverMasterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_takeovermasterrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster, io.realm.InterfaceC3583s4
    public void Ae(boolean z10) {
        if (!this.f37244d.g()) {
            this.f37244d.e().i();
            this.f37244d.f().x(this.f37243c.f37245e, z10);
        } else if (this.f37244d.c()) {
            io.realm.internal.q qVarF = this.f37244d.f();
            qVarF.b().I(this.f37243c.f37245e, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster, io.realm.InterfaceC3583s4
    /* JADX INFO: renamed from: Fg */
    public boolean getShowTds25() {
        this.f37244d.e().i();
        return this.f37244d.f().D(this.f37243c.f37246f);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37244d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster, io.realm.InterfaceC3583s4
    public void Xk(boolean z10) {
        if (!this.f37244d.g()) {
            this.f37244d.e().i();
            this.f37244d.f().x(this.f37243c.f37246f, z10);
        } else if (this.f37244d.c()) {
            io.realm.internal.q qVarF = this.f37244d.f();
            qVarF.b().I(this.f37243c.f37246f, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster, io.realm.InterfaceC3583s4
    /* JADX INFO: renamed from: b7 */
    public boolean getTakeoverEnabled() {
        this.f37244d.e().i();
        return this.f37244d.f().D(this.f37243c.f37245e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37244d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37243c = (a) dVar.c();
        J<TakeoverMaster> j10 = new J<>(this);
        this.f37244d = j10;
        j10.m(dVar.e());
        this.f37244d.n(dVar.f());
        this.f37244d.j(dVar.b());
        this.f37244d.l(dVar.d());
    }
}
