package m9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u000e\u001a)\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010#\"\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%¨\u0006'"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "type", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;)I", "Lq9/b;", "connection", "tableName", "Lm9/t;", "g", "(Lq9/b;Ljava/lang/String;)Lm9/t;", ResidentOffersDataFactory.EMPTY_STRING, "Lm9/t$c;", "d", "(Lq9/b;Ljava/lang/String;)Ljava/util/Set;", "Lq9/d;", "stmt", ResidentOffersDataFactory.EMPTY_STRING, "Lm9/g;", "c", "(Lq9/d;)Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "Lm9/t$a;", "b", "(Lq9/b;Ljava/lang/String;)Ljava/util/Map;", "Lm9/t$d;", "f", "name", ResidentOffersDataFactory.EMPTY_STRING, "unique", "e", "(Lq9/b;Ljava/lang/String;Z)Lm9/t$d;", "viewName", "Lm9/w;", "h", "(Lq9/b;Ljava/lang/String;)Lm9/w;", ResidentOffersDataFactory.EMPTY_STRING, "[Ljava/lang/String;", "FTS_OPTIONS", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSchemaInfoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,378:1\n774#2:379\n865#2,2:380\n1869#2,2:382\n1056#2:384\n1563#2:385\n1634#2,3:386\n1056#2:389\n1563#2:390\n1634#2,3:391\n774#2:420\n865#2:421\n866#2:424\n1188#3,2:394\n1190#3:419\n108#4:396\n80#4,22:397\n12637#5,2:422\n*S KotlinDebug\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n94#1:379\n94#1:380,2\n95#1:382,2\n256#1:384\n256#1:385\n256#1:386,3\n257#1:389\n257#1:390\n257#1:391,3\n360#1:420\n360#1:421\n360#1:424\n328#1:394,2\n328#1:419\n348#1:396\n348#1:397,22\n360#1:422,2\n*E\n"})
public final class r {

    @NotNull
    private static final String[] a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n1#1,102:1\n256#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) t).getKey(), (Integer) ((Map.Entry) t2).getKey());
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n1#1,102:1\n257#2:103\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) t).getKey(), (Integer) ((Map.Entry) t2).getKey());
        }
    }

    public static final int a(@Nullable String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (StringsKt.contains$default(upperCase, "INT", false, 2, (Object) null)) {
            return 3;
        }
        if (StringsKt.contains$default(upperCase, "CHAR", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "CLOB", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "TEXT", false, 2, (Object) null)) {
            return 2;
        }
        if (StringsKt.contains$default(upperCase, "BLOB", false, 2, (Object) null)) {
            return 5;
        }
        return (StringsKt.contains$default(upperCase, "REAL", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "FLOA", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "DOUB", false, 2, (Object) null)) ? 4 : 1;
    }

    private static final Map<String, t.a> b(q9.b bVar, String str) {
        q9.d dVarC0 = bVar.C0("PRAGMA table_info(`" + str + "`)");
        try {
            if (!dVarC0.A0()) {
                Map<String, t.a> mapEmptyMap = MapsKt.emptyMap();
                AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
                return mapEmptyMap;
            }
            int iA = o.a(dVarC0, "name");
            int iA2 = o.a(dVarC0, "type");
            int iA3 = o.a(dVarC0, "notnull");
            int iA4 = o.a(dVarC0, "pk");
            int iA5 = o.a(dVarC0, "dflt_value");
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            do {
                String strL1 = dVarC0.L1(iA);
                mapCreateMapBuilder.put(strL1, new t.a(strL1, dVarC0.L1(iA2), dVarC0.getLong(iA3) != 0, (int) dVarC0.getLong(iA4), dVarC0.isNull(iA5) ? null : dVarC0.L1(iA5), 2));
            } while (dVarC0.A0());
            Map<String, t.a> mapBuild = MapsKt.build(mapCreateMapBuilder);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return mapBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private static final List<g> c(q9.d dVar) {
        int iA = o.a(dVar, "id");
        int iA2 = o.a(dVar, "seq");
        int iA3 = o.a(dVar, "from");
        int iA4 = o.a(dVar, "to");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        while (dVar.A0()) {
            listCreateListBuilder.add(new g((int) dVar.getLong(iA), (int) dVar.getLong(iA2), dVar.L1(iA3), dVar.L1(iA4)));
        }
        return CollectionsKt.sorted(CollectionsKt.build(listCreateListBuilder));
    }

    private static final Set<t.c> d(q9.b bVar, String str) {
        q9.d dVarC0 = bVar.C0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iA = o.a(dVarC0, "id");
            int iA2 = o.a(dVarC0, "seq");
            int iA3 = o.a(dVarC0, "table");
            int iA4 = o.a(dVarC0, "on_delete");
            int iA5 = o.a(dVarC0, "on_update");
            List<g> listC = c(dVarC0);
            dVarC0.reset();
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            while (dVarC0.A0()) {
                if (dVarC0.getLong(iA2) == 0) {
                    int i = (int) dVarC0.getLong(iA);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<g> arrayList3 = new ArrayList();
                    for (Object obj : listC) {
                        if (((g) obj).getId() == i) {
                            arrayList3.add(obj);
                        }
                    }
                    for (g gVar : arrayList3) {
                        arrayList.add(gVar.getFrom());
                        arrayList2.add(gVar.getTo());
                    }
                    setCreateSetBuilder.add(new t.c(dVarC0.L1(iA3), dVarC0.L1(iA4), dVarC0.L1(iA5), arrayList, arrayList2));
                }
            }
            Set<t.c> setBuild = SetsKt.build(setCreateSetBuilder);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return setBuild;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private static final t.d e(q9.b bVar, String str, boolean z) {
        q9.d dVarC0 = bVar.C0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = o.a(dVarC0, "seqno");
            int iA2 = o.a(dVarC0, "cid");
            int iA3 = o.a(dVarC0, "name");
            int iA4 = o.a(dVarC0, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (dVarC0.A0()) {
                    if (((int) dVarC0.getLong(iA2)) >= 0) {
                        int i = (int) dVarC0.getLong(iA);
                        String strL1 = dVarC0.L1(iA3);
                        String str2 = dVarC0.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strL1);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List list = CollectionsKt.toList(arrayList);
                List listSortedWith2 = CollectionsKt.sortedWith(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
                Iterator it2 = listSortedWith2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                t.d dVar = new t.d(str, z, list, CollectionsKt.toList(arrayList2));
                AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
                return dVar;
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    private static final Set<t.d> f(q9.b bVar, String str) {
        q9.d dVarC0 = bVar.C0("PRAGMA index_list(`" + str + "`)");
        try {
            int iA = o.a(dVarC0, "name");
            int iA2 = o.a(dVarC0, "origin");
            int iA3 = o.a(dVarC0, "unique");
            if (iA != -1 && iA2 != -1 && iA3 != -1) {
                Set setCreateSetBuilder = SetsKt.createSetBuilder();
                while (dVarC0.A0()) {
                    if (Intrinsics.areEqual("c", dVarC0.L1(iA2))) {
                        t.d dVarE = e(bVar, dVarC0.L1(iA), dVarC0.getLong(iA3) == 1);
                        if (dVarE == null) {
                            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
                            return null;
                        }
                        setCreateSetBuilder.add(dVarE);
                    }
                }
                Set<t.d> setBuild = SetsKt.build(setCreateSetBuilder);
                AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
                return setBuild;
            }
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public static final t g(@NotNull q9.b bVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        Intrinsics.checkNotNullParameter(str, "tableName");
        return new t(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    @NotNull
    public static final w h(@NotNull q9.b bVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(bVar, "connection");
        Intrinsics.checkNotNullParameter(str, "viewName");
        q9.d dVarC0 = bVar.C0("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + str + '\'');
        try {
            w wVar = dVarC0.A0() ? new w(dVarC0.L1(0), dVarC0.L1(1)) : new w(str, null);
            AutoCloseableKt.closeFinally(dVarC0, (Throwable) null);
            return wVar;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(dVarC0, th2);
                throw th3;
            }
        }
    }
}
