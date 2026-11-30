package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.Query;
import com.couchbase.lite.Result;
import com.couchbase.lite.ResultSet;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.sequences.Sequence;
import p000kotlin.sequences.SequencesKt;
import p000kotlin.time.DurationKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0016\u0018\u0000 8*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u00029:B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b\"\u0010&J\u0018\u0010'\u001a\u00028\u00002\u0006\u0010%\u001a\u00020$H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010.R$\u00101\u001a\u00020/2\u0006\u00100\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/c;", "E", "Ljava/util/AbstractList;", "Lcom/couchbase/lite/Query;", "query", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/b0;", "deserializer", "", "ttl", "<init>", "(Lcom/couchbase/lite/Query;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/b0;Ljava/lang/Long;)V", "", "Lcom/couchbase/lite/Result;", com.disney.wdpro.dash.dao.f0.ROWS_PROPERTY, "j", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "", "i", "()V", "h", "Lcom/couchbase/lite/ResultSet;", "resultSet", "o", "(Lcom/couchbase/lite/ResultSet;)V", "", "elements", "m", "(Ljava/util/List;)V", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "", "index", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", "clear", "Lcom/couchbase/lite/Query;", "Ljava/lang/Class;", "Lcom/disney/wdpro/dash/couchbase/b0;", "Ljava/lang/Long;", "Ljava/util/List;", "", "value", "isDataExpired", "Z", "g", "()Z", "e", "()I", "size", "Companion", "b", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBList.kt\ncom/disney/wdpro/dash/couchbase/CBList\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n463#2:194\n413#2:195\n1252#3,4:196\n*S KotlinDebug\n*F\n+ 1 CBList.kt\ncom/disney/wdpro/dash/couchbase/CBList\n*L\n104#1:194\n104#1:195\n104#1:196,4\n*E\n"})
public class c<E> extends AbstractList<E> {

    @NotNull
    public static final String EVENT_NAME = "CBDocsNullContent";

    @NotNull
    public static final String EVENT_TYPE = "MobileCBLogs";

    @NotNull
    public static final String SOFT_DELETED = "softDeleted";

    @NotNull
    private static final String TAG;

    @Nullable
    private final Class<E> clazz;

    @Nullable
    private final b0<E> deserializer;

    @Nullable
    private List<E> elements;
    private boolean isDataExpired;

    @NotNull
    private final Query query;

    @Nullable
    private final Long ttl;

    @Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u001c\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006*\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR<\u0010 \u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00060\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/c$b;", "", "<init>", "()V", "Lcom/couchbase/lite/Result;", "result", "", "", "j", "(Lcom/couchbase/lite/Result;)Ljava/util/Map;", "", "k", "m", "(Ljava/lang/String;)Ljava/util/Map;", "", "shouldUseCouchbaseMap", "", "l", "(Z)V", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "mapper$delegate", "Lkotlin/Lazy;", "f", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "mapper", "objectMapper$delegate", "g", "objectMapper", "com/disney/wdpro/dash/couchbase/c$b$d", DineCrashHelper.DINE_RESERVATION_TYPE, "Lcom/disney/wdpro/dash/couchbase/c$b$d;", "Lkotlin/Function1;", "functionMapper", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "setFunctionMapper", "(Lkotlin/jvm/functions/Function1;)V", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBList.kt\ncom/disney/wdpro/dash/couchbase/CBList$MapperProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
    public static final class b {

        @NotNull
        public static final b INSTANCE;

        @NotNull
        private static Function1<? super Result, ? extends Map<String, ? extends Object>> functionMapper;

        /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy mapper;

        /* JADX INFO: renamed from: objectMapper$delegate, reason: from kotlin metadata */
        @NotNull
        private static final Lazy objectMapper;

        @NotNull
        private static final d type;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Result, Map<String, ? extends Object>> {
            a(Object obj) {
                super(1, obj, b.class, "resultToJsonMap", "resultToJsonMap(Lcom/couchbase/lite/Result;)Ljava/util/Map;", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, Object> invoke(Result result) {
                Intrinsics.checkNotNullParameter(result, "p0");
                return ((b) ((CallableReference) this).receiver).j(result);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.c$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C0026b extends FunctionReferenceImpl implements Function1<Result, Map<String, Object>> {
            C0026b(Object obj) {
                super(1, obj, b.class, "resultToMap", "resultToMap(Lcom/couchbase/lite/Result;)Ljava/util/Map;", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, Object> invoke(Result result) {
                Intrinsics.checkNotNullParameter(result, "p0");
                return ((b) ((CallableReference) this).receiver).k(result);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.c$b$c, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C0027c extends FunctionReferenceImpl implements Function1<Result, Map<String, ? extends Object>> {
            C0027c(Object obj) {
                super(1, obj, b.class, "resultToJsonMap", "resultToJsonMap(Lcom/couchbase/lite/Result;)Ljava/util/Map;", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Map<String, Object> invoke(Result result) {
                Intrinsics.checkNotNullParameter(result, "p0");
                return ((b) ((CallableReference) this).receiver).j(result);
            }
        }

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/disney/wdpro/dash/couchbase/c$b$d", "Lcom/fasterxml/jackson/core/type/TypeReference;", "", "", "", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends TypeReference<Map<String, ? extends Object>> {
            d() {
            }
        }

        static {
            b bVar = new b();
            INSTANCE = bVar;
            mapper = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dash.couchbase.d
                public final Object invoke() {
                    return c.b.h();
                }
            });
            objectMapper = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dash.couchbase.e
                public final Object invoke() {
                    return c.b.i();
                }
            });
            type = new d();
            functionMapper = new a(bVar);
        }

        private b() {
        }

        private final ObjectMapper g() {
            return (ObjectMapper) objectMapper.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ObjectMapper h() {
            ObjectMapper objectMapper2 = new ObjectMapper();
            objectMapper2.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper2.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE);
            objectMapper2.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
            return objectMapper2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ObjectMapper i() {
            ObjectMapper objectMapperJacksonObjectMapper = ExtensionsKt.jacksonObjectMapper();
            objectMapperJacksonObjectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
            return objectMapperJacksonObjectMapper;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> j(Result result) {
            Object obj;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(m(result.toJSON()));
            } catch (Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                obj = null;
            }
            return (Map) obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> k(Result result) {
            Object obj;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(result.toMap());
            } catch (Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                obj = null;
            }
            return (Map) obj;
        }

        private final Map<String, Object> m(String str) {
            if (str != null) {
                return (Map) INSTANCE.g().readValue(str, type);
            }
            return null;
        }

        @NotNull
        public final Function1<Result, Map<String, Object>> e() {
            return functionMapper;
        }

        @NotNull
        public final ObjectMapper f() {
            return (ObjectMapper) mapper.getValue();
        }

        public final void l(boolean shouldUseCouchbaseMap) {
            functionMapper = shouldUseCouchbaseMap ? new C0026b(this) : new C0027c(this);
        }
    }

    static {
        String simpleName = c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    public c(@NotNull Query query, @Nullable Class<E> cls, @Nullable b0<E> b0Var, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.clazz = cls;
        this.deserializer = b0Var;
        this.ttl = l;
    }

    private final void i() {
        gn.e.h(EVENT_TYPE, EVENT_NAME, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("query", this.query.toString())}));
    }

    private final Iterable<E> j(Iterable<Result> rows) {
        return SequencesKt.asIterable(SequencesKt.flatMap(CollectionsKt.asSequence(rows), new Function1() { // from class: com.disney.wdpro.dash.couchbase.b
            public final Object invoke(Object obj) {
                return c.k(this.a, (Result) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00da A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:5:0x0015, B:8:0x0021, B:10:0x002b, B:12:0x003e, B:15:0x0045, B:42:0x00e1, B:16:0x004b, B:18:0x0059, B:19:0x0070, B:21:0x0076, B:23:0x008c, B:26:0x0093, B:28:0x00a2, B:32:0x00ad, B:33:0x00b1, B:35:0x00b5, B:38:0x00d1, B:37:0x00c1, B:41:0x00da), top: B:53:0x0005 }] */
    public static final Sequence k(c cVar, Result result) {
        Object obj;
        Sequence sequenceEmptySequence;
        List<E> listListOf;
        Intrinsics.checkNotNullParameter(result, "it");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            if (Intrinsics.areEqual(com.disney.wdpro.dash.g.EXPIRATION_DOCUMENT, result.getString("_id"))) {
                Date date = result.getDate(com.disney.wdpro.dash.g.LAST_OFFLINE_TRANSITION);
                Long l = cVar.ttl;
                if (l != null && date != null && l.longValue() > 0 && System.currentTimeMillis() - date.getTime() >= cVar.ttl.longValue()) {
                    cVar.isDataExpired = true;
                }
                sequenceEmptySequence = SequencesKt.emptySequence();
            } else {
                Map map = (Map) b.INSTANCE.e().invoke(result);
                if (map != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                    for (Object obj2 : map.entrySet()) {
                        Object key = ((Map.Entry) obj2).getKey();
                        Map.Entry entry = (Map.Entry) obj2;
                        Object value = entry.getValue();
                        Map map2 = value instanceof Map ? (Map) value : null;
                        boolean zAreEqual = map2 != null ? Intrinsics.areEqual(map2.get(SOFT_DELETED), Boolean.TRUE) : false;
                        Objects.toString(entry.getKey());
                        if (zAreEqual) {
                            value = null;
                        }
                        linkedHashMap.put(key, value);
                    }
                    b0<E> b0Var = cVar.deserializer;
                    if (b0Var == null || (listListOf = b0Var.deserialize(b.INSTANCE.f(), linkedHashMap)) == null) {
                        listListOf = CollectionsKt.listOf(b.INSTANCE.f().convertValue(linkedHashMap, cVar.clazz));
                    }
                    sequenceEmptySequence = CollectionsKt.asSequence(listListOf);
                    if (sequenceEmptySequence == null) {
                        cVar.i();
                        sequenceEmptySequence = SequencesKt.emptySequence();
                    }
                } else {
                    cVar.i();
                    sequenceEmptySequence = SequencesKt.emptySequence();
                }
            }
            obj = kotlin.Result.constructor-impl(sequenceEmptySequence);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
            cVar.i();
            Objects.toString(cVar.query);
        }
        Sequence sequenceEmptySequence2 = SequencesKt.emptySequence();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = sequenceEmptySequence2;
        }
        return (Sequence) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ResultSet resultSet) {
        resultSet.close();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.elements = null;
    }

    public int e() {
        h();
        List<E> list = this.elements;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsDataExpired() {
        return this.isDataExpired;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        h();
        List<E> list = this.elements;
        Intrinsics.checkNotNull(list);
        return list.get(index);
    }

    public final synchronized void h() {
        if (this.elements == null) {
            try {
                long jNanoTime = System.nanoTime();
                ResultSet resultSetExecute = this.query.execute();
                long jNanoTime2 = System.nanoTime();
                this.query.explain();
                long j = (jNanoTime2 - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS);
                Intrinsics.checkNotNull(resultSetExecute);
                o(resultSetExecute);
            } catch (CouchbaseLiteException unused) {
            }
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        Iterator<E> it;
        h();
        synchronized (this) {
            try {
                List<E> list = this.elements;
                if (list == null || (it = list.iterator()) == null) {
                    it = new ArrayList().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return it;
    }

    public /* bridge */ Object l(int i) {
        return super.remove(i);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        h();
        ListIterator<E> listIterator = super.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        return listIterator;
    }

    protected void m(@NotNull List<E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
    }

    protected final synchronized void o(@NotNull final ResultSet resultSet) {
        Intrinsics.checkNotNullParameter(resultSet, "resultSet");
        this.isDataExpired = false;
        m(new c0(j(resultSet), new Runnable() { // from class: com.disney.wdpro.dash.couchbase.a
            @Override // java.lang.Runnable
            public final void run() {
                c.p(resultSet);
            }
        }));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) l(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return e();
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<E> listIterator(int index) {
        h();
        ListIterator<E> listIterator = super.listIterator(index);
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        return listIterator;
    }

    public /* synthetic */ c(Query query, Class cls, b0 b0Var, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(query, (i & 2) != 0 ? null : cls, (i & 4) != 0 ? null : b0Var, (i & 8) != 0 ? null : l);
    }
}
