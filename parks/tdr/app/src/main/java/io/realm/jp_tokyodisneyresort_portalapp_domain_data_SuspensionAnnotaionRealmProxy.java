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
import jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy extends SuspensionAnnotaion implements io.realm.internal.o, InterfaceC1567l4 {
    private static final OsObjectSchemaInfo e = en();
    private a c;
    private J<SuspensionAnnotaion> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SuspensionAnnotaion");
            this.e = a("annotation", "annotation", osObjectSchemaInfoB);
            this.f = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy() {
        this.d.k();
    }

    public static SuspensionAnnotaion an(M m, a aVar, SuspensionAnnotaion suspensionAnnotaion, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(suspensionAnnotaion);
        if (oVar != null) {
            return (SuspensionAnnotaion) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SuspensionAnnotaion.class), set);
        osObjectBuilder.n1(aVar.e, suspensionAnnotaion.getAnnotation());
        osObjectBuilder.i1(aVar.f, Long.valueOf(suspensionAnnotaion.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_suspensionannotaionrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(suspensionAnnotaion, jp_tokyodisneyresort_portalapp_domain_data_suspensionannotaionrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_suspensionannotaionrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SuspensionAnnotaion bn(M m, a aVar, SuspensionAnnotaion suspensionAnnotaion, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((suspensionAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspensionAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) suspensionAnnotaion;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return suspensionAnnotaion;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(suspensionAnnotaion);
        return z2 != null ? (SuspensionAnnotaion) z2 : an(m, aVar, suspensionAnnotaion, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SuspensionAnnotaion dn(SuspensionAnnotaion suspensionAnnotaion, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SuspensionAnnotaion suspensionAnnotaion2;
        if (i > i2 || suspensionAnnotaion == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(suspensionAnnotaion);
        if (aVar == null) {
            suspensionAnnotaion2 = new SuspensionAnnotaion();
            map.put(suspensionAnnotaion, new io.realm.internal.o.a<>(i, suspensionAnnotaion2));
        } else {
            if (i >= aVar.a) {
                return (SuspensionAnnotaion) aVar.b;
            }
            SuspensionAnnotaion suspensionAnnotaion3 = (SuspensionAnnotaion) aVar.b;
            aVar.a = i;
            suspensionAnnotaion2 = suspensionAnnotaion3;
        }
        suspensionAnnotaion2.U5(suspensionAnnotaion.getAnnotation());
        suspensionAnnotaion2.h(suspensionAnnotaion.getWeight());
        return suspensionAnnotaion2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SuspensionAnnotaion", false, 2, 0);
        bVar.b("", "annotation", RealmFieldType.STRING, false, false, true);
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, SuspensionAnnotaion suspensionAnnotaion, Map<Z, Long> map) {
        if ((suspensionAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspensionAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) suspensionAnnotaion;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SuspensionAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SuspensionAnnotaion.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(suspensionAnnotaion, Long.valueOf(jCreateRow));
        String annotation = suspensionAnnotaion.getAnnotation();
        if (annotation != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, suspensionAnnotaion.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SuspensionAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SuspensionAnnotaion.class);
        while (it.hasNext()) {
            SuspensionAnnotaion suspensionAnnotaion = (SuspensionAnnotaion) it.next();
            if (!map.containsKey(suspensionAnnotaion)) {
                if ((suspensionAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspensionAnnotaion)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) suspensionAnnotaion;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(suspensionAnnotaion, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(suspensionAnnotaion, Long.valueOf(jCreateRow));
                String annotation = suspensionAnnotaion.getAnnotation();
                if (annotation != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, suspensionAnnotaion.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, SuspensionAnnotaion suspensionAnnotaion, Map<Z, Long> map) {
        if ((suspensionAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspensionAnnotaion)) {
            io.realm.internal.o oVar = (io.realm.internal.o) suspensionAnnotaion;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SuspensionAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SuspensionAnnotaion.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(suspensionAnnotaion, Long.valueOf(jCreateRow));
        String annotation = suspensionAnnotaion.getAnnotation();
        if (annotation != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, suspensionAnnotaion.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SuspensionAnnotaion.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SuspensionAnnotaion.class);
        while (it.hasNext()) {
            SuspensionAnnotaion suspensionAnnotaion = (SuspensionAnnotaion) it.next();
            if (!map.containsKey(suspensionAnnotaion)) {
                if ((suspensionAnnotaion instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspensionAnnotaion)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) suspensionAnnotaion;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(suspensionAnnotaion, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(suspensionAnnotaion, Long.valueOf(jCreateRow));
                String annotation = suspensionAnnotaion.getAnnotation();
                if (annotation != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, annotation, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, suspensionAnnotaion.getWeight(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SuspensionAnnotaion.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_suspensionannotaionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_suspensionannotaionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<SuspensionAnnotaion> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion, io.realm.InterfaceC1567l4
    /* JADX INFO: renamed from: M4 */
    public String getAnnotation() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion, io.realm.InterfaceC1567l4
    public void U5(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'annotation' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'annotation' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion, io.realm.InterfaceC1567l4
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.d.e().i();
        return this.d.f().E(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion, io.realm.InterfaceC1567l4
    public void h(long j) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().j(this.c.f, j);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().M(this.c.f, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}
