package com.disney.wdpro.park.dashboard;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Document;
import com.couchbase.lite.Expression;
import com.couchbase.lite.MutableDocument;
import com.couchbase.lite.PropertyExpression;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.support.dashboard.CardItem;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001>\b\u0007\u0018\u0000 C2\u00020\u0001:\u0003\u001a3)B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010!\u001a\u00020 2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0.0-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010#2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010.2\u0006\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u001c\u0010<\u001a\n ;*\u0004\u0018\u00010:0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/disney/wdpro/park/dashboard/b;", "Lcom/disney/wdpro/park/dashboard/h;", "Lcom/couchbase/lite/Database;", "database", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/couchbase/lite/Database;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/analytics/o;)V", "", "id", "Lcom/couchbase/lite/Document;", "d", "(Ljava/lang/String;)Lcom/couchbase/lite/Document;", "Lcom/couchbase/lite/Query;", "f", "()Lcom/couchbase/lite/Query;", "moduleId", "h", "(Ljava/lang/String;)Lcom/couchbase/lite/Query;", "groupId", "g", "Lcom/couchbase/lite/Expression;", "whereStatement", "Lcom/couchbase/lite/Where;", "c", "(Lcom/couchbase/lite/Expression;)Lcom/couchbase/lite/Where;", "", "", "old", "new", "", "e", "(Ljava/util/Map;Ljava/util/Map;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem;", "item", "", "upsert", "(Lcom/disney/wdpro/support/dashboard/CardItem;)V", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "a", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;)V", "remove", "(Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "", "getAll", "()Landroidx/lifecycle/m0;", "get", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CardItem;", "b", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/couchbase/lite/Database;", "getDatabase", "()Lcom/couchbase/lite/Database;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Lcom/disney/wdpro/analytics/o;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "com/disney/wdpro/park/dashboard/b$d", "mapReference", "Lcom/disney/wdpro/park/dashboard/b$d;", "featureFieldCondition", "Lcom/couchbase/lite/Expression;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDashboardCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDashboardCache.kt\ncom/disney/wdpro/park/dashboard/CBDashboardCache\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,172:1\n126#2:173\n153#2,3:174\n1803#3,3:177\n536#4:180\n521#4,6:181\n*S KotlinDebug\n*F\n+ 1 CBDashboardCache.kt\ncom/disney/wdpro/park/dashboard/CBDashboardCache\n*L\n44#1:173\n44#1:174,3\n45#1:177,3\n72#1:180\n72#1:181,6\n*E\n"})
public final class b implements h {

    @NotNull
    private static final PropertyExpression featureFieldExpression;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final Database database;

    @NotNull
    private final CardItem.Feature feature;

    @NotNull
    private final Expression featureFieldCondition;

    @NotNull
    private final d mapReference;
    private final ObjectMapper objectMapper;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/dashboard/b$a;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "T", "Lcom/disney/wdpro/dash/couchbase/b0;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "mapper", "<init>", "(Lcom/fasterxml/jackson/databind/ObjectMapper;)V", "objectMapper", "", "", "", "map", "", "deserialize", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/util/Map;)Ljava/util/List;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a<T extends CardItem> implements com.disney.wdpro.dash.couchbase.b0<T> {
        public static final int $stable = 8;

        @NotNull
        private final ObjectMapper mapper;

        public a(@NotNull ObjectMapper objectMapper) {
            Intrinsics.checkNotNullParameter(objectMapper, "mapper");
            this.mapper = objectMapper;
        }

        @NotNull
        public List<T> deserialize(@NotNull ObjectMapper objectMapper, @NotNull Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
            Intrinsics.checkNotNullParameter(map, "map");
            Object objFirst = CollectionsKt.first(map.values());
            ArrayList arrayListI = n1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            CardItem cardItem = (CardItem) this.mapper.convertValue(objFirst, new C0007b());
            if (cardItem != null) {
                arrayListI.add(cardItem);
            }
            return arrayListI;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/park/dashboard/b$b;", "Lcom/fasterxml/jackson/core/type/TypeReference;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "<init>", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0007b extends TypeReference<CardItem> {
        public static final int $stable = 8;
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/dashboard/b$d", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "", "", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends TypeReference<Map<String, ? extends Object>> {
        d() {
        }
    }

    static {
        PropertyExpression propertyExpressionProperty = Expression.property("feature");
        Intrinsics.checkNotNullExpressionValue(propertyExpressionProperty, "property(...)");
        featureFieldExpression = propertyExpressionProperty;
    }

    public b(@NotNull Database database, @NotNull CardItem.Feature feature, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.database = database;
        this.feature = feature;
        this.crashHelper = oVar;
        this.objectMapper = new ObjectMapper().registerModule(new KotlinModule());
        this.mapReference = new d();
        PropertyExpression propertyExpression = featureFieldExpression;
        String lowerCase = feature.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Expression expressionEqualTo = propertyExpression.equalTo(Expression.string(lowerCase));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        this.featureFieldCondition = expressionEqualTo;
    }

    private final Where c(Expression whereStatement) {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.database(this.database)).where(whereStatement);
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return where;
    }

    private final Document d(String id) {
        return this.database.getDefaultCollection().getDocument(id);
    }

    private final Query f() {
        return c(this.featureFieldCondition);
    }

    private final Query g(String groupId) {
        Expression expressionAnd = this.featureFieldCondition.and(Expression.property("sourceGroupId").equalTo(Expression.string(groupId)));
        Intrinsics.checkNotNullExpressionValue(expressionAnd, "and(...)");
        return c(expressionAnd);
    }

    private final Query h(String moduleId) {
        Expression expressionAnd = this.featureFieldCondition.and(Expression.property("moduleId").equalTo(Expression.string(moduleId)));
        Intrinsics.checkNotNullExpressionValue(expressionAnd, "and(...)");
        return c(expressionAnd);
    }

    @Override // com.disney.wdpro.park.dashboard.h
    public void a(@NotNull CardItem.Module id) {
        Intrinsics.checkNotNullParameter(id, "id");
        remove(id.getId());
    }

    @Override // com.disney.wdpro.park.dashboard.h
    @Nullable
    public List<CardItem> b(@NotNull String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Query queryG = g(groupId);
        ObjectMapper objectMapper = this.objectMapper;
        Intrinsics.checkNotNullExpressionValue(objectMapper, "objectMapper");
        return new com.disney.wdpro.dash.couchbase.g(queryG, (Class) null, new a(objectMapper), (Long) null, 10, (DefaultConstructorMarker) null);
    }

    public final boolean e(@Nullable Map<String, ? extends Object> old, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "new");
        if (old == null || old.size() != map.size()) {
            return true;
        }
        ArrayList<Map.Entry> arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, ? extends Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        for (Map.Entry entry : arrayList) {
            if (!Intrinsics.areEqual(entry.getKey(), "updatedAt") && !Intrinsics.areEqual(old.get(entry.getKey()), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.park.dashboard.h
    @Nullable
    public CardItem get(@NotNull String moduleId) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Query queryH = h(moduleId);
        ObjectMapper objectMapper = this.objectMapper;
        Intrinsics.checkNotNullExpressionValue(objectMapper, "objectMapper");
        return (CardItem) CollectionsKt.firstOrNull(new com.disney.wdpro.dash.couchbase.g(queryH, (Class) null, new a(objectMapper), (Long) null, 10, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.park.dashboard.h
    @NotNull
    public androidx.lifecycle.m0<List<CardItem>> getAll() {
        Query queryF = f();
        ObjectMapper objectMapper = this.objectMapper;
        Intrinsics.checkNotNullExpressionValue(objectMapper, "objectMapper");
        return e.a(new com.disney.wdpro.dash.couchbase.g(queryF, (Class) null, new a(objectMapper), (Long) null, 10, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.park.dashboard.h
    public void remove(@NotNull String id) {
        Document documentD;
        Intrinsics.checkNotNullParameter(id, "id");
        if (com.disney.wdpro.dash.util.f.b(this.database) && (documentD = d(id)) != null) {
            this.database.getDefaultCollection().delete(documentD);
        }
    }

    @Override // com.disney.wdpro.park.dashboard.h
    public void upsert(@NotNull CardItem item) {
        MutableDocument mutableDocument;
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            if (item.getDynamicModuleId().length() != 0 && com.disney.wdpro.dash.util.f.b(this.database)) {
                Map<String, ? extends Object> linkedHashMap = new LinkedHashMap<>();
                Object objConvertValue = this.objectMapper.convertValue(item, this.mapReference);
                Intrinsics.checkNotNullExpressionValue(objConvertValue, "convertValue(...)");
                linkedHashMap.putAll((Map) objConvertValue);
                Collection defaultCollection = this.database.getDefaultCollection();
                Document document = defaultCollection != null ? defaultCollection.getDocument(item.getDynamicModuleId()) : null;
                if (document != null) {
                    Map map = document.toMap();
                    Intrinsics.checkNotNullExpressionValue(map, "toMap(...)");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), "WRITE_TIMESTAMP")) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (!e(linkedHashMap2, linkedHashMap)) {
                        return;
                    }
                }
                if (document == null || (mutableDocument = document.toMutable()) == null) {
                    mutableDocument = new MutableDocument(item.getDynamicModuleId());
                }
                mutableDocument.setData(linkedHashMap);
                mutableDocument.setLong("WRITE_TIMESTAMP", System.currentTimeMillis());
                Collection defaultCollection2 = this.database.getDefaultCollection();
                if (defaultCollection2 != null) {
                    defaultCollection2.save(mutableDocument);
                    return;
                }
                this.crashHelper.recordHandledException(new IllegalStateException("CBDashboardCache : Error saving doc = " + mutableDocument.getId()));
            }
        } catch (Exception e) {
            this.crashHelper.recordHandledException(new IllegalStateException("CBDashboardCache : Error making upsert", e));
        }
    }
}
