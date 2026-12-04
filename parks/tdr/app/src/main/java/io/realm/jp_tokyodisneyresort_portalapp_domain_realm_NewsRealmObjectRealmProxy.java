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
import jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy extends NewsRealmObject implements io.realm.internal.o, F4 {
    private static final OsObjectSchemaInfo l = vn();
    private a j;
    private J<NewsRealmObject> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("NewsRealmObject");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("category", "category", osObjectSchemaInfoB);
            this.g = a("title", "title", osObjectSchemaInfoB);
            this.h = a("detail", "detail", osObjectSchemaInfoB);
            this.i = a("startAt", "startAt", osObjectSchemaInfoB);
            this.j = a("isNew", "isNew", osObjectSchemaInfoB);
            this.k = a("shouldMarkAsRead", "shouldMarkAsRead", osObjectSchemaInfoB);
            this.l = a("isIgnoredNotice", "isIgnoredNotice", osObjectSchemaInfoB);
            this.m = a("target", "target", osObjectSchemaInfoB);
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
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy() {
        this.k.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void An(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(NewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NewsRealmObject.class);
        long j = aVar.e;
        while (it.hasNext()) {
            NewsRealmObject newsRealmObject = (NewsRealmObject) it.next();
            if (!map.containsKey(newsRealmObject)) {
                if ((newsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(newsRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) newsRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(newsRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                newsRealmObject.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, newsRealmObject.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(newsRealmObject.getId()));
                }
                map.put(newsRealmObject, Long.valueOf(jNativeFindFirstInt));
                String category = newsRealmObject.getCategory();
                if (category != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, category, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String title = newsRealmObject.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                String detail = newsRealmObject.getDetail();
                if (detail != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, detail, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
                }
                Date startAt = newsRealmObject.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, newsRealmObject.getIsNew(), false);
                Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, newsRealmObject.getShouldMarkAsRead(), false);
                Table.nativeSetBoolean(nativePtr, aVar.l, jNativeFindFirstInt, newsRealmObject.getIsIgnoredNotice(), false);
                String target = newsRealmObject.getTarget();
                if (target != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, target, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy Bn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(NewsRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxy;
    }

    static NewsRealmObject Cn(M m, a aVar, NewsRealmObject newsRealmObject, NewsRealmObject newsRealmObject2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(NewsRealmObject.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(newsRealmObject2.getId()));
        osObjectBuilder.n1(aVar.f, newsRealmObject2.getCategory());
        osObjectBuilder.n1(aVar.g, newsRealmObject2.getTitle());
        osObjectBuilder.n1(aVar.h, newsRealmObject2.getDetail());
        osObjectBuilder.d1(aVar.i, newsRealmObject2.getStartAt());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(newsRealmObject2.getIsNew()));
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(newsRealmObject2.getShouldMarkAsRead()));
        osObjectBuilder.b1(aVar.l, Boolean.valueOf(newsRealmObject2.getIsIgnoredNotice()));
        osObjectBuilder.n1(aVar.m, newsRealmObject2.getTarget());
        osObjectBuilder.p1();
        return newsRealmObject;
    }

    public static NewsRealmObject rn(M m, a aVar, NewsRealmObject newsRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(newsRealmObject);
        if (oVar != null) {
            return (NewsRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(NewsRealmObject.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(newsRealmObject.getId()));
        osObjectBuilder.n1(aVar.f, newsRealmObject.getCategory());
        osObjectBuilder.n1(aVar.g, newsRealmObject.getTitle());
        osObjectBuilder.n1(aVar.h, newsRealmObject.getDetail());
        osObjectBuilder.d1(aVar.i, newsRealmObject.getStartAt());
        osObjectBuilder.b1(aVar.j, Boolean.valueOf(newsRealmObject.getIsNew()));
        osObjectBuilder.b1(aVar.k, Boolean.valueOf(newsRealmObject.getShouldMarkAsRead()));
        osObjectBuilder.b1(aVar.l, Boolean.valueOf(newsRealmObject.getIsIgnoredNotice()));
        osObjectBuilder.n1(aVar.m, newsRealmObject.getTarget());
        jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxyBn = Bn(m, osObjectBuilder.o1());
        map.put(newsRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxyBn);
        return jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxyBn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NewsRealmObject sn(M m, a aVar, NewsRealmObject newsRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((newsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(newsRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) newsRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return newsRealmObject;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(newsRealmObject);
        if (oVar2 != null) {
            return (NewsRealmObject) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(NewsRealmObject.class);
            long jG = tableN1.g(aVar.e, newsRealmObject.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_NewsRealmObjectRealmProxy();
                    map.put(newsRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxy);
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
        return z2 ? Cn(m, aVar, jp_tokyodisneyresort_portalapp_domain_realm_newsrealmobjectrealmproxy, newsRealmObject, map, set) : rn(m, aVar, newsRealmObject, z, map, set);
    }

    public static a tn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static NewsRealmObject un(NewsRealmObject newsRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        NewsRealmObject newsRealmObject2;
        if (i > i2 || newsRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(newsRealmObject);
        if (aVar == null) {
            newsRealmObject2 = new NewsRealmObject();
            map.put(newsRealmObject, new io.realm.internal.o.a<>(i, newsRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (NewsRealmObject) aVar.b;
            }
            NewsRealmObject newsRealmObject3 = (NewsRealmObject) aVar.b;
            aVar.a = i;
            newsRealmObject2 = newsRealmObject3;
        }
        newsRealmObject2.d(newsRealmObject.getId());
        newsRealmObject2.Pi(newsRealmObject.getCategory());
        newsRealmObject2.i(newsRealmObject.getTitle());
        newsRealmObject2.z6(newsRealmObject.getDetail());
        newsRealmObject2.B(newsRealmObject.getStartAt());
        newsRealmObject2.j7(newsRealmObject.getIsNew());
        newsRealmObject2.f8(newsRealmObject.getShouldMarkAsRead());
        newsRealmObject2.Qk(newsRealmObject.getIsIgnoredNotice());
        newsRealmObject2.Hc(newsRealmObject.getTarget());
        return newsRealmObject2;
    }

    private static OsObjectSchemaInfo vn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "NewsRealmObject", false, 9, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "category", realmFieldType, false, false, true);
        bVar.b("", "title", realmFieldType, false, false, true);
        bVar.b("", "detail", realmFieldType, false, false, true);
        bVar.b("", "startAt", RealmFieldType.DATE, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "isNew", realmFieldType2, false, false, true);
        bVar.b("", "shouldMarkAsRead", realmFieldType2, false, false, true);
        bVar.b("", "isIgnoredNotice", realmFieldType2, false, false, true);
        bVar.b("", "target", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo wn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long xn(M m, NewsRealmObject newsRealmObject, Map<Z, Long> map) {
        if ((newsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(newsRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) newsRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(NewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NewsRealmObject.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(newsRealmObject.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, newsRealmObject.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(newsRealmObject.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(newsRealmObject, Long.valueOf(jNativeFindFirstInt));
        String category = newsRealmObject.getCategory();
        if (category != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, category, false);
        }
        String title = newsRealmObject.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
        }
        String detail = newsRealmObject.getDetail();
        if (detail != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, detail, false);
        }
        Date startAt = newsRealmObject.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, startAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, newsRealmObject.getIsNew(), false);
        Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, newsRealmObject.getShouldMarkAsRead(), false);
        Table.nativeSetBoolean(nativePtr, aVar.l, jNativeFindFirstInt, newsRealmObject.getIsIgnoredNotice(), false);
        String target = newsRealmObject.getTarget();
        if (target != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, target, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(NewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NewsRealmObject.class);
        long j = aVar.e;
        while (it.hasNext()) {
            NewsRealmObject newsRealmObject = (NewsRealmObject) it.next();
            if (!map.containsKey(newsRealmObject)) {
                if ((newsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(newsRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) newsRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(newsRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(newsRealmObject.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, newsRealmObject.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(newsRealmObject.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(newsRealmObject, Long.valueOf(jNativeFindFirstInt));
                String category = newsRealmObject.getCategory();
                if (category != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, category, false);
                }
                String title = newsRealmObject.getTitle();
                if (title != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
                }
                String detail = newsRealmObject.getDetail();
                if (detail != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, detail, false);
                }
                Date startAt = newsRealmObject.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, startAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, newsRealmObject.getIsNew(), false);
                Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, newsRealmObject.getShouldMarkAsRead(), false);
                Table.nativeSetBoolean(nativePtr, aVar.l, jNativeFindFirstInt, newsRealmObject.getIsIgnoredNotice(), false);
                String target = newsRealmObject.getTarget();
                if (target != null) {
                    Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, target, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long zn(M m, NewsRealmObject newsRealmObject, Map<Z, Long> map) {
        if ((newsRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(newsRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) newsRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(NewsRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(NewsRealmObject.class);
        long j = aVar.e;
        newsRealmObject.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, newsRealmObject.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(newsRealmObject.getId()));
        }
        map.put(newsRealmObject, Long.valueOf(jNativeFindFirstInt));
        String category = newsRealmObject.getCategory();
        if (category != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, category, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String title = newsRealmObject.getTitle();
        if (title != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, title, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        String detail = newsRealmObject.getDetail();
        if (detail != null) {
            Table.nativeSetString(nativePtr, aVar.h, jNativeFindFirstInt, detail, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jNativeFindFirstInt, false);
        }
        Date startAt = newsRealmObject.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jNativeFindFirstInt, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jNativeFindFirstInt, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.j, jNativeFindFirstInt, newsRealmObject.getIsNew(), false);
        Table.nativeSetBoolean(nativePtr, aVar.k, jNativeFindFirstInt, newsRealmObject.getShouldMarkAsRead(), false);
        Table.nativeSetBoolean(nativePtr, aVar.l, jNativeFindFirstInt, newsRealmObject.getIsIgnoredNotice(), false);
        String target = newsRealmObject.getTarget();
        if (target != null) {
            Table.nativeSetString(nativePtr, aVar.m, jNativeFindFirstInt, target, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.m, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void B(Date date) {
        if (!this.k.g()) {
            this.k.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.k.f().t(this.j.i, date);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.j.i, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: D4 */
    public String getDetail() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void Hc(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.m);
                return;
            } else {
                this.k.f().a(this.j.m, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.m, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.m, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: Hf */
    public String getCategory() {
        this.k.e().i();
        return this.k.f().O(this.j.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<NewsRealmObject> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void Pi(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'category' to null.");
            }
            this.k.f().a(this.j.f, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'category' to null.");
            }
            qVarF.b().O(this.j.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void Qk(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.l, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.l, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: Re */
    public boolean getIsIgnoredNotice() {
        this.k.e().i();
        return this.k.f().D(this.j.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: Wd */
    public boolean getShouldMarkAsRead() {
        this.k.e().i();
        return this.k.f().D(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.k.e().i();
        return this.k.f().E(this.j.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void d(long j) {
        if (this.k.g()) {
            return;
        }
        this.k.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void f8(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.k, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.k, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void i(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            this.k.f().a(this.j.g, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'title' to null.");
            }
            qVarF.b().O(this.j.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: j */
    public String getTitle() {
        this.k.e().i();
        return this.k.f().O(this.j.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void j7(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.j, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.j, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.k.e().i();
        return this.k.f().H(this.j.i);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: x9 */
    public boolean getIsNew() {
        this.k.e().i();
        return this.k.f().D(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    public void z6(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'detail' to null.");
            }
            this.k.f().a(this.j.h, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'detail' to null.");
            }
            qVarF.b().O(this.j.h, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.NewsRealmObject, io.realm.F4
    /* JADX INFO: renamed from: ze */
    public String getTarget() {
        this.k.e().i();
        return this.k.f().O(this.j.m);
    }
}
