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
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy extends PushNotificationNewsRealmObject implements io.realm.internal.o, H4 {
    private static final OsObjectSchemaInfo j = pn();
    private a h;
    private J<PushNotificationNewsRealmObject> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PushNotificationNewsRealmObject");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("notifyDate", "notifyDate", osObjectSchemaInfoB);
            this.g = a("title", "title", osObjectSchemaInfoB);
            this.h = a("detail", "detail", osObjectSchemaInfoB);
            this.i = a("processValue", "processValue", osObjectSchemaInfoB);
            this.j = a("actionType", "actionType", osObjectSchemaInfoB);
            this.k = a("swid", "swid", osObjectSchemaInfoB);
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
            aVar2.k = aVar.k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy() {
        this.i.k();
    }

    public static PushNotificationNewsRealmObject ln(M m, a aVar, PushNotificationNewsRealmObject pushNotificationNewsRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(pushNotificationNewsRealmObject);
        if (oVar != null) {
            return (PushNotificationNewsRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PushNotificationNewsRealmObject.class), set);
        osObjectBuilder.n1(aVar.e, pushNotificationNewsRealmObject.getId());
        osObjectBuilder.d1(aVar.f, pushNotificationNewsRealmObject.getNotifyDate());
        osObjectBuilder.n1(aVar.g, pushNotificationNewsRealmObject.getTitle());
        osObjectBuilder.n1(aVar.h, pushNotificationNewsRealmObject.getDetail());
        osObjectBuilder.n1(aVar.i, pushNotificationNewsRealmObject.getProcessValue());
        osObjectBuilder.n1(aVar.j, pushNotificationNewsRealmObject.getActionType());
        osObjectBuilder.n1(aVar.k, pushNotificationNewsRealmObject.getSwid());
        jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxyVn = vn(m, osObjectBuilder.o1());
        map.put(pushNotificationNewsRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxyVn);
        return jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxyVn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PushNotificationNewsRealmObject mn(M m, a aVar, PushNotificationNewsRealmObject pushNotificationNewsRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((pushNotificationNewsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(pushNotificationNewsRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) pushNotificationNewsRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return pushNotificationNewsRealmObject;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(pushNotificationNewsRealmObject);
        if (oVar2 != null) {
            return (PushNotificationNewsRealmObject) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(PushNotificationNewsRealmObject.class);
            long jI = tableN1.i(aVar.e, pushNotificationNewsRealmObject.getId());
            if (jI == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jI), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy();
                    map.put(pushNotificationNewsRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxy);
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
        return z2 ? wn(m, aVar, jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxy, pushNotificationNewsRealmObject, map, set) : ln(m, aVar, pushNotificationNewsRealmObject, z, map, set);
    }

    public static a nn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PushNotificationNewsRealmObject on(PushNotificationNewsRealmObject pushNotificationNewsRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PushNotificationNewsRealmObject pushNotificationNewsRealmObject2;
        if (i > i2 || pushNotificationNewsRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(pushNotificationNewsRealmObject);
        if (aVar == null) {
            pushNotificationNewsRealmObject2 = new PushNotificationNewsRealmObject();
            map.put(pushNotificationNewsRealmObject, new io.realm.internal.o.a<>(i, pushNotificationNewsRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (PushNotificationNewsRealmObject) aVar.b;
            }
            PushNotificationNewsRealmObject pushNotificationNewsRealmObject3 = (PushNotificationNewsRealmObject) aVar.b;
            aVar.a = i;
            pushNotificationNewsRealmObject2 = pushNotificationNewsRealmObject3;
        }
        pushNotificationNewsRealmObject2.N(pushNotificationNewsRealmObject.getId());
        pushNotificationNewsRealmObject2.Nd(pushNotificationNewsRealmObject.getNotifyDate());
        pushNotificationNewsRealmObject2.i(pushNotificationNewsRealmObject.getTitle());
        pushNotificationNewsRealmObject2.z6(pushNotificationNewsRealmObject.getDetail());
        pushNotificationNewsRealmObject2.xe(pushNotificationNewsRealmObject.getProcessValue());
        pushNotificationNewsRealmObject2.q7(pushNotificationNewsRealmObject.getActionType());
        pushNotificationNewsRealmObject2.h5(pushNotificationNewsRealmObject.getSwid());
        return pushNotificationNewsRealmObject2;
    }

    private static OsObjectSchemaInfo pn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PushNotificationNewsRealmObject", false, 7, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, true, false, true);
        bVar.b("", "notifyDate", RealmFieldType.DATE, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        bVar.b("", "detail", realmFieldType, false, false, true);
        bVar.b("", "processValue", realmFieldType, false, false, false);
        bVar.b("", "actionType", realmFieldType, false, false, false);
        bVar.b("", "swid", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo qn() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m, PushNotificationNewsRealmObject pushNotificationNewsRealmObject, Map<Z, Long> map) {
        if ((pushNotificationNewsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(pushNotificationNewsRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) pushNotificationNewsRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PushNotificationNewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PushNotificationNewsRealmObject.class);
        long j2 = aVar.e;
        String id = pushNotificationNewsRealmObject.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j2, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j2, id);
        } else {
            Table.Q(id);
        }
        long j3 = jNativeFindFirstString;
        map.put(pushNotificationNewsRealmObject, Long.valueOf(j3));
        Date notifyDate = pushNotificationNewsRealmObject.getNotifyDate();
        if (notifyDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, j3, notifyDate.getTime(), false);
        }
        String title = pushNotificationNewsRealmObject.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, j3, title, false);
        }
        String detail = pushNotificationNewsRealmObject.getDetail();
        if (detail != null) {
            Table.nativeSetString(nativePtr, aVar.h, j3, detail, false);
        }
        String processValue = pushNotificationNewsRealmObject.getProcessValue();
        if (processValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, j3, processValue, false);
        }
        String actionType = pushNotificationNewsRealmObject.getActionType();
        if (actionType != null) {
            Table.nativeSetString(nativePtr, aVar.j, j3, actionType, false);
        }
        String swid = pushNotificationNewsRealmObject.getSwid();
        if (swid != null) {
            Table.nativeSetString(nativePtr, aVar.k, j3, swid, false);
        }
        return j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PushNotificationNewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PushNotificationNewsRealmObject.class);
        long j2 = aVar.e;
        while (it.hasNext()) {
            PushNotificationNewsRealmObject pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) it.next();
            if (!map.containsKey(pushNotificationNewsRealmObject)) {
                if ((pushNotificationNewsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(pushNotificationNewsRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) pushNotificationNewsRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(pushNotificationNewsRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = pushNotificationNewsRealmObject.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j2, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j2, id);
                } else {
                    Table.Q(id);
                }
                long j3 = jNativeFindFirstString;
                map.put(pushNotificationNewsRealmObject, Long.valueOf(j3));
                Date notifyDate = pushNotificationNewsRealmObject.getNotifyDate();
                if (notifyDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, j3, notifyDate.getTime(), false);
                }
                String title = pushNotificationNewsRealmObject.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j3, title, false);
                }
                String detail = pushNotificationNewsRealmObject.getDetail();
                if (detail != null) {
                    Table.nativeSetString(nativePtr, aVar.h, j3, detail, false);
                }
                String processValue = pushNotificationNewsRealmObject.getProcessValue();
                if (processValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j3, processValue, false);
                }
                String actionType = pushNotificationNewsRealmObject.getActionType();
                if (actionType != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j3, actionType, false);
                }
                String swid = pushNotificationNewsRealmObject.getSwid();
                if (swid != null) {
                    Table.nativeSetString(nativePtr, aVar.k, j3, swid, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long tn(M m, PushNotificationNewsRealmObject pushNotificationNewsRealmObject, Map<Z, Long> map) {
        if ((pushNotificationNewsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(pushNotificationNewsRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) pushNotificationNewsRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PushNotificationNewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PushNotificationNewsRealmObject.class);
        long j2 = aVar.e;
        String id = pushNotificationNewsRealmObject.getId();
        long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j2, id) : -1L;
        if (jNativeFindFirstString == -1) {
            jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j2, id);
        }
        long j3 = jNativeFindFirstString;
        map.put(pushNotificationNewsRealmObject, Long.valueOf(j3));
        Date notifyDate = pushNotificationNewsRealmObject.getNotifyDate();
        if (notifyDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, j3, notifyDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, j3, false);
        }
        String title = pushNotificationNewsRealmObject.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, j3, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, j3, false);
        }
        String detail = pushNotificationNewsRealmObject.getDetail();
        if (detail != null) {
            Table.nativeSetString(nativePtr, aVar.h, j3, detail, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, j3, false);
        }
        String processValue = pushNotificationNewsRealmObject.getProcessValue();
        if (processValue != null) {
            Table.nativeSetString(nativePtr, aVar.i, j3, processValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, j3, false);
        }
        String actionType = pushNotificationNewsRealmObject.getActionType();
        if (actionType != null) {
            Table.nativeSetString(nativePtr, aVar.j, j3, actionType, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, j3, false);
        }
        String swid = pushNotificationNewsRealmObject.getSwid();
        if (swid != null) {
            Table.nativeSetString(nativePtr, aVar.k, j3, swid, false);
            return j3;
        }
        Table.nativeSetNull(nativePtr, aVar.k, j3, false);
        return j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void un(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PushNotificationNewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PushNotificationNewsRealmObject.class);
        long j2 = aVar.e;
        while (it.hasNext()) {
            PushNotificationNewsRealmObject pushNotificationNewsRealmObject = (PushNotificationNewsRealmObject) it.next();
            if (!map.containsKey(pushNotificationNewsRealmObject)) {
                if ((pushNotificationNewsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(pushNotificationNewsRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) pushNotificationNewsRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(pushNotificationNewsRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                String id = pushNotificationNewsRealmObject.getId();
                long jNativeFindFirstString = id != null ? Table.nativeFindFirstString(nativePtr, j2, id) : -1L;
                if (jNativeFindFirstString == -1) {
                    jNativeFindFirstString = OsObject.createRowWithPrimaryKey(tableN1, j2, id);
                }
                long j3 = jNativeFindFirstString;
                map.put(pushNotificationNewsRealmObject, Long.valueOf(j3));
                Date notifyDate = pushNotificationNewsRealmObject.getNotifyDate();
                if (notifyDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, j3, notifyDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, j3, false);
                }
                String title = pushNotificationNewsRealmObject.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, j3, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, j3, false);
                }
                String detail = pushNotificationNewsRealmObject.getDetail();
                if (detail != null) {
                    Table.nativeSetString(nativePtr, aVar.h, j3, detail, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, j3, false);
                }
                String processValue = pushNotificationNewsRealmObject.getProcessValue();
                if (processValue != null) {
                    Table.nativeSetString(nativePtr, aVar.i, j3, processValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, j3, false);
                }
                String actionType = pushNotificationNewsRealmObject.getActionType();
                if (actionType != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j3, actionType, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j3, false);
                }
                String swid = pushNotificationNewsRealmObject.getSwid();
                if (swid != null) {
                    Table.nativeSetString(nativePtr, aVar.k, j3, swid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, j3, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy vn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PushNotificationNewsRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_PushNotificationNewsRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_pushnotificationnewsrealmobjectrealmproxy;
    }

    static PushNotificationNewsRealmObject wn(M m, a aVar, PushNotificationNewsRealmObject pushNotificationNewsRealmObject, PushNotificationNewsRealmObject pushNotificationNewsRealmObject2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PushNotificationNewsRealmObject.class), set);
        osObjectBuilder.n1(aVar.e, pushNotificationNewsRealmObject2.getId());
        osObjectBuilder.d1(aVar.f, pushNotificationNewsRealmObject2.getNotifyDate());
        osObjectBuilder.n1(aVar.g, pushNotificationNewsRealmObject2.getTitle());
        osObjectBuilder.n1(aVar.h, pushNotificationNewsRealmObject2.getDetail());
        osObjectBuilder.n1(aVar.i, pushNotificationNewsRealmObject2.getProcessValue());
        osObjectBuilder.n1(aVar.j, pushNotificationNewsRealmObject2.getActionType());
        osObjectBuilder.n1(aVar.k, pushNotificationNewsRealmObject2.getSwid());
        osObjectBuilder.p1();
        return pushNotificationNewsRealmObject;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: D4 */
    public String getDetail() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<PushNotificationNewsRealmObject> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void N(String str) {
        if (this.i.g()) {
            return;
        }
        this.i.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void Nd(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'notifyDate' to null.");
            }
            this.i.f().t(this.h.f, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'notifyDate' to null.");
            }
            qVarF.b().J(this.h.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.i.e().i();
        return this.i.f().O(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: be */
    public Date getNotifyDate() {
        this.i.e().i();
        return this.i.f().H(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void h5(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'swid' to null.");
            }
            this.i.f().a(this.h.k, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'swid' to null.");
            }
            qVarF.b().O(this.h.k, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: hg */
    public String getProcessValue() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void i(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.i.f().a(this.h.g, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.h.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: n6 */
    public String getSwid() {
        this.i.e().i();
        return this.i.f().O(this.h.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    /* JADX INFO: renamed from: pa */
    public String getActionType() {
        this.i.e().i();
        return this.i.f().O(this.h.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void q7(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.j);
                return;
            } else {
                this.i.f().a(this.h.j, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void xe(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.i);
                return;
            } else {
                this.i.f().a(this.h.i, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject, io.realm.H4
    public void z6(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'detail' to null.");
            }
            this.i.f().a(this.h.h, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'detail' to null.");
            }
            qVarF.b().O(this.h.h, qVarF.T(), str, true);
        }
    }
}
