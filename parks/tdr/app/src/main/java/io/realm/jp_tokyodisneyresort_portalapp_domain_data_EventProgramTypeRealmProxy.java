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
import jp.tokyodisneyresort.portalapp.domain.data.EventProgramType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy extends EventProgramType implements io.realm.internal.o, Z1 {
    private static final OsObjectSchemaInfo f = en();
    private a d;
    private J<EventProgramType> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EventProgramType");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("eventProgramTypeValueValue", "eventProgramTypeValueValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy() {
        this.e.k();
    }

    public static EventProgramType an(M m, a aVar, EventProgramType eventProgramType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(eventProgramType);
        if (oVar != null) {
            return (EventProgramType) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EventProgramType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(eventProgramType.getId()));
        osObjectBuilder.n1(aVar.f, eventProgramType.getName());
        osObjectBuilder.n1(aVar.g, eventProgramType.getEventProgramTypeValueValue());
        jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(eventProgramType, jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EventProgramType bn(M m, a aVar, EventProgramType eventProgramType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((eventProgramType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgramType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eventProgramType;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return eventProgramType;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(eventProgramType);
        if (oVar2 != null) {
            return (EventProgramType) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(EventProgramType.class);
            long jG = tableN1.g(aVar.e, eventProgramType.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy();
                    map.put(eventProgramType, jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxy);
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
        return z2 ? ln(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxy, eventProgramType, map, set) : an(m, aVar, eventProgramType, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EventProgramType dn(EventProgramType eventProgramType, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EventProgramType eventProgramType2;
        if (i > i2 || eventProgramType == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(eventProgramType);
        if (aVar == null) {
            eventProgramType2 = new EventProgramType();
            map.put(eventProgramType, new io.realm.internal.o.a<>(i, eventProgramType2));
        } else {
            if (i >= aVar.a) {
                return (EventProgramType) aVar.b;
            }
            EventProgramType eventProgramType3 = (EventProgramType) aVar.b;
            aVar.a = i;
            eventProgramType2 = eventProgramType3;
        }
        eventProgramType2.d(eventProgramType.getId());
        eventProgramType2.b(eventProgramType.getName());
        eventProgramType2.Yh(eventProgramType.getEventProgramTypeValueValue());
        return eventProgramType2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EventProgramType", false, 3, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "eventProgramTypeValueValue", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, EventProgramType eventProgramType, Map<Z, Long> map) {
        if ((eventProgramType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgramType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eventProgramType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EventProgramType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgramType.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(eventProgramType.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgramType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(eventProgramType.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(eventProgramType, Long.valueOf(jNativeFindFirstInt));
        String name = eventProgramType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String eventProgramTypeValueValue = eventProgramType.getEventProgramTypeValueValue();
        if (eventProgramTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, eventProgramTypeValueValue, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EventProgramType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgramType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            EventProgramType eventProgramType = (EventProgramType) it.next();
            if (!map.containsKey(eventProgramType)) {
                if ((eventProgramType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgramType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eventProgramType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(eventProgramType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(eventProgramType.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgramType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(eventProgramType.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(eventProgramType, Long.valueOf(jNativeFindFirstInt));
                String name = eventProgramType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String eventProgramTypeValueValue = eventProgramType.getEventProgramTypeValueValue();
                if (eventProgramTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, eventProgramTypeValueValue, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, EventProgramType eventProgramType, Map<Z, Long> map) {
        if ((eventProgramType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgramType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eventProgramType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EventProgramType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgramType.class);
        long j = aVar.e;
        eventProgramType.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgramType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(eventProgramType.getId()));
        }
        map.put(eventProgramType, Long.valueOf(jNativeFindFirstInt));
        String name = eventProgramType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String eventProgramTypeValueValue = eventProgramType.getEventProgramTypeValueValue();
        if (eventProgramTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, eventProgramTypeValueValue, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EventProgramType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EventProgramType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            EventProgramType eventProgramType = (EventProgramType) it.next();
            if (!map.containsKey(eventProgramType)) {
                if ((eventProgramType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eventProgramType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eventProgramType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(eventProgramType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                eventProgramType.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, eventProgramType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(eventProgramType.getId()));
                }
                map.put(eventProgramType, Long.valueOf(jNativeFindFirstInt));
                String name = eventProgramType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String eventProgramTypeValueValue = eventProgramType.getEventProgramTypeValueValue();
                if (eventProgramTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, eventProgramTypeValueValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EventProgramType.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EventProgramTypeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_eventprogramtyperealmproxy;
    }

    static EventProgramType ln(M m, a aVar, EventProgramType eventProgramType, EventProgramType eventProgramType2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EventProgramType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(eventProgramType2.getId()));
        osObjectBuilder.n1(aVar.f, eventProgramType2.getName());
        osObjectBuilder.n1(aVar.g, eventProgramType2.getEventProgramTypeValueValue());
        osObjectBuilder.p1();
        return eventProgramType;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<EventProgramType> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgramType, io.realm.Z1
    public void Yh(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgramType, io.realm.Z1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgramType, io.realm.Z1
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgramType, io.realm.Z1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgramType, io.realm.Z1
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EventProgramType, io.realm.Z1
    /* JADX INFO: renamed from: fd */
    public String getEventProgramTypeValueValue() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}
