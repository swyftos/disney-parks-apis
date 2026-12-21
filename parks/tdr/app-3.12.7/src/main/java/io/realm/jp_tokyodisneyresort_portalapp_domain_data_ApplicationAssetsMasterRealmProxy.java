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
import jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ApplicationAssetsMasterRealmProxy extends ApplicationAssetsMaster implements io.realm.internal.o, InterfaceC3586t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35334e = Ln();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f35335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private J<ApplicationAssetsMaster> f35336d;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35337e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35338f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ApplicationAssetsMaster");
            this.f35337e = a("splashAnimationVersion", "splashAnimationVersion", osObjectSchemaInfoB);
            this.f35338f = a("animationVersion", "animationVersion", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35337e = aVar.f35337e;
            aVar2.f35338f = aVar.f35338f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_ApplicationAssetsMasterRealmProxy() {
        this.f35336d.k();
    }

    public static ApplicationAssetsMaster Hn(M m10, a aVar, ApplicationAssetsMaster applicationAssetsMaster, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(applicationAssetsMaster);
        if (oVar != null) {
            return (ApplicationAssetsMaster) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(ApplicationAssetsMaster.class), set);
        osObjectBuilder.n1(aVar.f35337e, applicationAssetsMaster.getSplashAnimationVersion());
        osObjectBuilder.n1(aVar.f35338f, applicationAssetsMaster.getAnimationVersion());
        jp_tokyodisneyresort_portalapp_domain_data_ApplicationAssetsMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_applicationassetsmasterrealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(applicationAssetsMaster, jp_tokyodisneyresort_portalapp_domain_data_applicationassetsmasterrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_applicationassetsmasterrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationAssetsMaster In(M m10, a aVar, ApplicationAssetsMaster applicationAssetsMaster, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((applicationAssetsMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationAssetsMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationAssetsMaster;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return applicationAssetsMaster;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(applicationAssetsMaster);
        return z11 != null ? (ApplicationAssetsMaster) z11 : Hn(m10, aVar, applicationAssetsMaster, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationAssetsMaster Kn(ApplicationAssetsMaster applicationAssetsMaster, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        ApplicationAssetsMaster applicationAssetsMaster2;
        if (i10 > i11 || applicationAssetsMaster == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(applicationAssetsMaster);
        if (aVar == null) {
            applicationAssetsMaster2 = new ApplicationAssetsMaster();
            map.put(applicationAssetsMaster, new io.realm.internal.o.a<>(i10, applicationAssetsMaster2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (ApplicationAssetsMaster) aVar.f34853b;
            }
            ApplicationAssetsMaster applicationAssetsMaster3 = (ApplicationAssetsMaster) aVar.f34853b;
            aVar.f34852a = i10;
            applicationAssetsMaster2 = applicationAssetsMaster3;
        }
        applicationAssetsMaster2.y9(applicationAssetsMaster.getSplashAnimationVersion());
        applicationAssetsMaster2.ql(applicationAssetsMaster.getAnimationVersion());
        return applicationAssetsMaster2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ApplicationAssetsMaster", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "splashAnimationVersion", realmFieldType, false, false, true);
        bVar.b("", "animationVersion", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35334e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, ApplicationAssetsMaster applicationAssetsMaster, Map<Z, Long> map) {
        if ((applicationAssetsMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationAssetsMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationAssetsMaster;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ApplicationAssetsMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationAssetsMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationAssetsMaster, Long.valueOf(jCreateRow));
        String splashAnimationVersion = applicationAssetsMaster.getSplashAnimationVersion();
        if (splashAnimationVersion != null) {
            Table.nativeSetString(nativePtr, aVar.f35337e, jCreateRow, splashAnimationVersion, false);
        }
        String animationVersion = applicationAssetsMaster.getAnimationVersion();
        if (animationVersion != null) {
            Table.nativeSetString(nativePtr, aVar.f35338f, jCreateRow, animationVersion, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ApplicationAssetsMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationAssetsMaster.class);
        while (it.hasNext()) {
            ApplicationAssetsMaster applicationAssetsMaster = (ApplicationAssetsMaster) it.next();
            if (!map.containsKey(applicationAssetsMaster)) {
                if ((applicationAssetsMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationAssetsMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationAssetsMaster;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(applicationAssetsMaster, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationAssetsMaster, Long.valueOf(jCreateRow));
                String splashAnimationVersion = applicationAssetsMaster.getSplashAnimationVersion();
                if (splashAnimationVersion != null) {
                    Table.nativeSetString(nativePtr, aVar.f35337e, jCreateRow, splashAnimationVersion, false);
                }
                String animationVersion = applicationAssetsMaster.getAnimationVersion();
                if (animationVersion != null) {
                    Table.nativeSetString(nativePtr, aVar.f35338f, jCreateRow, animationVersion, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, ApplicationAssetsMaster applicationAssetsMaster, Map<Z, Long> map) {
        if ((applicationAssetsMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationAssetsMaster)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationAssetsMaster;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ApplicationAssetsMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationAssetsMaster.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationAssetsMaster, Long.valueOf(jCreateRow));
        String splashAnimationVersion = applicationAssetsMaster.getSplashAnimationVersion();
        if (splashAnimationVersion != null) {
            Table.nativeSetString(nativePtr, aVar.f35337e, jCreateRow, splashAnimationVersion, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35337e, jCreateRow, false);
        }
        String animationVersion = applicationAssetsMaster.getAnimationVersion();
        if (animationVersion != null) {
            Table.nativeSetString(nativePtr, aVar.f35338f, jCreateRow, animationVersion, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35338f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ApplicationAssetsMaster.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationAssetsMaster.class);
        while (it.hasNext()) {
            ApplicationAssetsMaster applicationAssetsMaster = (ApplicationAssetsMaster) it.next();
            if (!map.containsKey(applicationAssetsMaster)) {
                if ((applicationAssetsMaster instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationAssetsMaster)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationAssetsMaster;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(applicationAssetsMaster, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationAssetsMaster, Long.valueOf(jCreateRow));
                String splashAnimationVersion = applicationAssetsMaster.getSplashAnimationVersion();
                if (splashAnimationVersion != null) {
                    Table.nativeSetString(nativePtr, aVar.f35337e, jCreateRow, splashAnimationVersion, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35337e, jCreateRow, false);
                }
                String animationVersion = applicationAssetsMaster.getAnimationVersion();
                if (animationVersion != null) {
                    Table.nativeSetString(nativePtr, aVar.f35338f, jCreateRow, animationVersion, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35338f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ApplicationAssetsMasterRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(ApplicationAssetsMaster.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ApplicationAssetsMasterRealmProxy jp_tokyodisneyresort_portalapp_domain_data_applicationassetsmasterrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ApplicationAssetsMasterRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_applicationassetsmasterrealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35336d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster, io.realm.InterfaceC3586t1
    /* JADX INFO: renamed from: ij */
    public String getAnimationVersion() {
        this.f35336d.e().i();
        return this.f35336d.f().O(this.f35335c.f35338f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35336d != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35335c = (a) dVar.c();
        J<ApplicationAssetsMaster> j10 = new J<>(this);
        this.f35336d = j10;
        j10.m(dVar.e());
        this.f35336d.n(dVar.f());
        this.f35336d.j(dVar.b());
        this.f35336d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster, io.realm.InterfaceC3586t1
    /* JADX INFO: renamed from: kn */
    public String getSplashAnimationVersion() {
        this.f35336d.e().i();
        return this.f35336d.f().O(this.f35335c.f35337e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster, io.realm.InterfaceC3586t1
    public void ql(String str) {
        if (!this.f35336d.g()) {
            this.f35336d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'animationVersion' to null.");
            }
            this.f35336d.f().a(this.f35335c.f35338f, str);
            return;
        }
        if (this.f35336d.c()) {
            io.realm.internal.q qVarF = this.f35336d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'animationVersion' to null.");
            }
            qVarF.b().O(this.f35335c.f35338f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster, io.realm.InterfaceC3586t1
    public void y9(String str) {
        if (!this.f35336d.g()) {
            this.f35336d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'splashAnimationVersion' to null.");
            }
            this.f35336d.f().a(this.f35335c.f35337e, str);
            return;
        }
        if (this.f35336d.c()) {
            io.realm.internal.q qVarF = this.f35336d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'splashAnimationVersion' to null.");
            }
            qVarF.b().O(this.f35335c.f35337e, qVarF.S(), str, true);
        }
    }
}
