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
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignPromotionNotificationRealmProxy extends FutureMultiAssignPromotionNotification implements io.realm.internal.o, InterfaceC3546m2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35895f = Ln();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f35896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<FutureMultiAssignPromotionNotification> f35897e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35900g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignPromotionNotification");
            this.f35898e = a("time", "time", osObjectSchemaInfoB);
            this.f35899f = a("title", "title", osObjectSchemaInfoB);
            this.f35900g = a("message", "message", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35898e = aVar.f35898e;
            aVar2.f35899f = aVar.f35899f;
            aVar2.f35900g = aVar.f35900g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignPromotionNotificationRealmProxy() {
        this.f35897e.k();
    }

    public static FutureMultiAssignPromotionNotification Hn(M m10, a aVar, FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignPromotionNotification);
        if (oVar != null) {
            return (FutureMultiAssignPromotionNotification) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(FutureMultiAssignPromotionNotification.class), set);
        osObjectBuilder.n1(aVar.f35898e, futureMultiAssignPromotionNotification.getTime());
        osObjectBuilder.n1(aVar.f35899f, futureMultiAssignPromotionNotification.getTitle());
        osObjectBuilder.n1(aVar.f35900g, futureMultiAssignPromotionNotification.getMessage());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignPromotionNotificationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignpromotionnotificationrealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(futureMultiAssignPromotionNotification, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignpromotionnotificationrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignpromotionnotificationrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignPromotionNotification In(M m10, a aVar, FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((futureMultiAssignPromotionNotification instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignPromotionNotification)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignPromotionNotification;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return futureMultiAssignPromotionNotification;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(futureMultiAssignPromotionNotification);
        return z11 != null ? (FutureMultiAssignPromotionNotification) z11 : Hn(m10, aVar, futureMultiAssignPromotionNotification, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignPromotionNotification Kn(FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification2;
        if (i10 > i11 || futureMultiAssignPromotionNotification == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignPromotionNotification);
        if (aVar == null) {
            futureMultiAssignPromotionNotification2 = new FutureMultiAssignPromotionNotification();
            map.put(futureMultiAssignPromotionNotification, new io.realm.internal.o.a<>(i10, futureMultiAssignPromotionNotification2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (FutureMultiAssignPromotionNotification) aVar.f34853b;
            }
            FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification3 = (FutureMultiAssignPromotionNotification) aVar.f34853b;
            aVar.f34852a = i10;
            futureMultiAssignPromotionNotification2 = futureMultiAssignPromotionNotification3;
        }
        futureMultiAssignPromotionNotification2.P7(futureMultiAssignPromotionNotification.getTime());
        futureMultiAssignPromotionNotification2.h(futureMultiAssignPromotionNotification.getTitle());
        futureMultiAssignPromotionNotification2.F1(futureMultiAssignPromotionNotification.getMessage());
        return futureMultiAssignPromotionNotification2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FutureMultiAssignPromotionNotification", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "time", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        bVar.b("", "message", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35895f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification, Map<Z, Long> map) {
        if ((futureMultiAssignPromotionNotification instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignPromotionNotification)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignPromotionNotification;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignPromotionNotification.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignPromotionNotification.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignPromotionNotification, Long.valueOf(jCreateRow));
        String time = futureMultiAssignPromotionNotification.getTime();
        if (time != null) {
            Table.nativeSetString(nativePtr, aVar.f35898e, jCreateRow, time, false);
        }
        String title = futureMultiAssignPromotionNotification.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f35899f, jCreateRow, title, false);
        }
        String message = futureMultiAssignPromotionNotification.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f35900g, jCreateRow, message, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignPromotionNotification.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignPromotionNotification.class);
        while (it.hasNext()) {
            FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification = (FutureMultiAssignPromotionNotification) it.next();
            if (!map.containsKey(futureMultiAssignPromotionNotification)) {
                if ((futureMultiAssignPromotionNotification instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignPromotionNotification)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignPromotionNotification;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignPromotionNotification, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignPromotionNotification, Long.valueOf(jCreateRow));
                String time = futureMultiAssignPromotionNotification.getTime();
                if (time != null) {
                    Table.nativeSetString(nativePtr, aVar.f35898e, jCreateRow, time, false);
                }
                String title = futureMultiAssignPromotionNotification.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f35899f, jCreateRow, title, false);
                }
                String message = futureMultiAssignPromotionNotification.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f35900g, jCreateRow, message, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification, Map<Z, Long> map) {
        if ((futureMultiAssignPromotionNotification instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignPromotionNotification)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignPromotionNotification;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignPromotionNotification.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignPromotionNotification.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignPromotionNotification, Long.valueOf(jCreateRow));
        String time = futureMultiAssignPromotionNotification.getTime();
        if (time != null) {
            Table.nativeSetString(nativePtr, aVar.f35898e, jCreateRow, time, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35898e, jCreateRow, false);
        }
        String title = futureMultiAssignPromotionNotification.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.f35899f, jCreateRow, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35899f, jCreateRow, false);
        }
        String message = futureMultiAssignPromotionNotification.getMessage();
        if (message != null) {
            Table.nativeSetString(nativePtr, aVar.f35900g, jCreateRow, message, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35900g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignPromotionNotification.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignPromotionNotification.class);
        while (it.hasNext()) {
            FutureMultiAssignPromotionNotification futureMultiAssignPromotionNotification = (FutureMultiAssignPromotionNotification) it.next();
            if (!map.containsKey(futureMultiAssignPromotionNotification)) {
                if ((futureMultiAssignPromotionNotification instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignPromotionNotification)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignPromotionNotification;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignPromotionNotification, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignPromotionNotification, Long.valueOf(jCreateRow));
                String time = futureMultiAssignPromotionNotification.getTime();
                if (time != null) {
                    Table.nativeSetString(nativePtr, aVar.f35898e, jCreateRow, time, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35898e, jCreateRow, false);
                }
                String title = futureMultiAssignPromotionNotification.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.f35899f, jCreateRow, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35899f, jCreateRow, false);
                }
                String message = futureMultiAssignPromotionNotification.getMessage();
                if (message != null) {
                    Table.nativeSetString(nativePtr, aVar.f35900g, jCreateRow, message, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35900g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignPromotionNotificationRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(FutureMultiAssignPromotionNotification.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignPromotionNotificationRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignpromotionnotificationrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignPromotionNotificationRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignpromotionnotificationrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification, io.realm.InterfaceC3546m2
    public void F1(String str) {
        if (!this.f35897e.g()) {
            this.f35897e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'message' to null.");
            }
            this.f35897e.f().a(this.f35896d.f35900g, str);
            return;
        }
        if (this.f35897e.c()) {
            io.realm.internal.q qVarF = this.f35897e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'message' to null.");
            }
            qVarF.b().O(this.f35896d.f35900g, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification, io.realm.InterfaceC3546m2
    /* JADX INFO: renamed from: Gc */
    public String getTime() {
        this.f35897e.e().i();
        return this.f35897e.f().O(this.f35896d.f35898e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35897e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification, io.realm.InterfaceC3546m2
    public void P7(String str) {
        if (!this.f35897e.g()) {
            this.f35897e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'time' to null.");
            }
            this.f35897e.f().a(this.f35896d.f35898e, str);
            return;
        }
        if (this.f35897e.c()) {
            io.realm.internal.q qVarF = this.f35897e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'time' to null.");
            }
            qVarF.b().O(this.f35896d.f35898e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification, io.realm.InterfaceC3546m2
    public void h(String str) {
        if (!this.f35897e.g()) {
            this.f35897e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.f35897e.f().a(this.f35896d.f35899f, str);
            return;
        }
        if (this.f35897e.c()) {
            io.realm.internal.q qVarF = this.f35897e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.f35896d.f35899f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification, io.realm.InterfaceC3546m2
    /* JADX INFO: renamed from: i */
    public String getTitle() {
        this.f35897e.e().i();
        return this.f35897e.f().O(this.f35896d.f35899f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35897e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35896d = (a) dVar.c();
        J<FutureMultiAssignPromotionNotification> j10 = new J<>(this);
        this.f35897e = j10;
        j10.m(dVar.e());
        this.f35897e.n(dVar.f());
        this.f35897e.j(dVar.b());
        this.f35897e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignPromotionNotification, io.realm.InterfaceC3546m2
    /* JADX INFO: renamed from: x1 */
    public String getMessage() {
        this.f35897e.e().i();
        return this.f35897e.f().O(this.f35896d.f35900g);
    }
}
