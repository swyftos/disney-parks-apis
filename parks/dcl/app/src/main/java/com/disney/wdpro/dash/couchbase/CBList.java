package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.Query;
import com.couchbase.lite.Result;
import com.couchbase.lite.ResultSet;
import com.disney.wdpro.dlog.DLog;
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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.time.DurationKt;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;
import org.jivesoftware.smackx.mam.element.MamElements;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;

/* JADX INFO: compiled from: CBList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u0000 7*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u000278B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b\"\u0010&J\u0018\u0010'\u001a\u00028\u00002\u0006\u0010%\u001a\u00020$H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010.R$\u00101\u001a\u00020/2\u0006\u00100\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0014\u00106\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/CBList;", "E", "Ljava/util/AbstractList;", "Lcom/couchbase/lite/Query;", "query", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;", "deserializer", "", "ttl", "<init>", "(Lcom/couchbase/lite/Query;Ljava/lang/Class;Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;Ljava/lang/Long;)V", "", "Lcom/couchbase/lite/Result;", "rows", "parse", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "", "logQueryData", "()V", "load", "Lcom/couchbase/lite/ResultSet;", "resultSet", "setResultSet", "(Lcom/couchbase/lite/ResultSet;)V", "", "elements", "setElements", "(Ljava/util/List;)V", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "", "index", "(I)Ljava/util/ListIterator;", "get", "(I)Ljava/lang/Object;", FasteningElement.ATTR_CLEAR, "Lcom/couchbase/lite/Query;", "Ljava/lang/Class;", "Lcom/disney/wdpro/dash/couchbase/DocumentDeserializer;", "Ljava/lang/Long;", "Ljava/util/List;", "", "<set-?>", "isDataExpired", "Z", "()Z", "getSize", "()I", JingleFileTransferChild.ELEM_SIZE, "Companion", "MapperProvider", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class CBList<E> extends AbstractList<E> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG;
    private final Class<E> clazz;
    private final DocumentDeserializer<E> deserializer;
    private List<E> elements;
    private boolean isDataExpired;
    private final Query query;
    private final Long ttl;

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public CBList(Query query, Class<E> cls, DocumentDeserializer<E> documentDeserializer, Long l) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.clazz = cls;
        this.deserializer = documentDeserializer;
        this.ttl = l;
    }

    /* JADX INFO: compiled from: CBList.kt */
    @Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006*\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0014\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R<\u0010\u0019\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00060\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/CBList$MapperProvider;", "", "<init>", "()V", "Lcom/couchbase/lite/Result;", MamElements.MamResultExtension.ELEMENT, "", "", "resultToJsonMap", "(Lcom/couchbase/lite/Result;)Ljava/util/Map;", "toMap", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "mapper$delegate", "Lkotlin/Lazy;", "getMapper", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "mapper", "objectMapper$delegate", "getObjectMapper", "objectMapper", "com/disney/wdpro/dash/couchbase/CBList$MapperProvider$type$1", "type", "Lcom/disney/wdpro/dash/couchbase/CBList$MapperProvider$type$1;", "Lkotlin/Function1;", "functionMapper", "Lkotlin/jvm/functions/Function1;", "getFunctionMapper", "()Lkotlin/jvm/functions/Function1;", "setFunctionMapper", "(Lkotlin/jvm/functions/Function1;)V", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBList.kt\ncom/disney/wdpro/dash/couchbase/CBList$MapperProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
    public static final class MapperProvider {
        public static final MapperProvider INSTANCE;
        private static Function1<? super Result, ? extends Map<String, ? extends Object>> functionMapper;

        /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
        private static final Lazy mapper;

        /* JADX INFO: renamed from: objectMapper$delegate, reason: from kotlin metadata */
        private static final Lazy objectMapper;
        private static final CBList$MapperProvider$type$1 type;

        private MapperProvider() {
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.disney.wdpro.dash.couchbase.CBList$MapperProvider$type$1] */
        static {
            MapperProvider mapperProvider = new MapperProvider();
            INSTANCE = mapperProvider;
            mapper = LazyKt.lazy(new Function0<ObjectMapper>() { // from class: com.disney.wdpro.dash.couchbase.CBList$MapperProvider$mapper$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ObjectMapper invoke() {
                    ObjectMapper objectMapper2 = new ObjectMapper();
                    objectMapper2.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                    objectMapper2.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE);
                    objectMapper2.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
                    return objectMapper2;
                }
            });
            objectMapper = LazyKt.lazy(new Function0<ObjectMapper>() { // from class: com.disney.wdpro.dash.couchbase.CBList$MapperProvider$objectMapper$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ObjectMapper invoke() {
                    ObjectMapper objectMapperJacksonObjectMapper = ExtensionsKt.jacksonObjectMapper();
                    objectMapperJacksonObjectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
                    return objectMapperJacksonObjectMapper;
                }
            });
            type = new TypeReference<Map<String, ? extends Object>>() { // from class: com.disney.wdpro.dash.couchbase.CBList$MapperProvider$type$1
            };
            functionMapper = new CBList$MapperProvider$functionMapper$1(mapperProvider);
        }

        public final ObjectMapper getMapper() {
            return (ObjectMapper) mapper.getValue();
        }

        private final ObjectMapper getObjectMapper() {
            return (ObjectMapper) objectMapper.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> resultToJsonMap(Result result) {
            Object objM7411constructorimpl;
            try {
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                objM7411constructorimpl = kotlin.Result.m7411constructorimpl(toMap(result.toJSON()));
            } catch (Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                objM7411constructorimpl = kotlin.Result.m7411constructorimpl(ResultKt.createFailure(th));
            }
            if (kotlin.Result.m7414exceptionOrNullimpl(objM7411constructorimpl) != null) {
                objM7411constructorimpl = null;
            }
            return (Map) objM7411constructorimpl;
        }

        private final Map<String, Object> toMap(String str) {
            if (str != null) {
                return (Map) INSTANCE.getObjectMapper().readValue(str, type);
            }
            return null;
        }

        public final Function1<Result, Map<String, Object>> getFunctionMapper() {
            return functionMapper;
        }
    }

    public final synchronized void load() {
        if (this.elements == null) {
            try {
                long jNanoTime = System.nanoTime();
                ResultSet it = this.query.execute();
                long jNanoTime2 = System.nanoTime();
                DLog.d("CB query " + this.query.explain() + ", time: " + ((jNanoTime2 - jNanoTime) / ((long) DurationKt.NANOS_IN_MILLIS)), new Object[0]);
                Intrinsics.checkNotNullExpressionValue(it, "it");
                setResultSet(it);
            } catch (CouchbaseLiteException e) {
                DLog.e("Error executing couchbase query", e);
            }
        }
    }

    private final Iterable<E> parse(Iterable<Result> rows) {
        return SequencesKt.asIterable(SequencesKt.flatMap(CollectionsKt.asSequence(rows), new Function1<Result, Sequence<? extends E>>(this) { // from class: com.disney.wdpro.dash.couchbase.CBList.parse.1
            final /* synthetic */ CBList<E> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            /* JADX WARN: Code duplicated, block: B:40:0x0111 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:3:0x000a, B:5:0x001a, B:8:0x0029, B:10:0x0037, B:12:0x004c, B:15:0x0053, B:41:0x0118, B:16:0x0059, B:18:0x0067, B:19:0x007e, B:21:0x0085, B:23:0x009a, B:26:0x00a1, B:28:0x00b0, B:31:0x00e0, B:32:0x00e4, B:34:0x00ea, B:36:0x00f6, B:37:0x0108, B:40:0x0111), top: B:52:0x000a }] */
            @Override // kotlin.jvm.functions.Function1
            public final Sequence<E> invoke(Result it) {
                Object objM7411constructorimpl;
                Sequence sequenceEmptySequence;
                Object objDeserialize;
                Intrinsics.checkNotNullParameter(it, "it");
                CBList<E> cBList = this.this$0;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                    if (Intrinsics.areEqual("doc_expiration", it.getString("_id"))) {
                        Date date = it.getDate("lastOfflineTransition");
                        if (((CBList) cBList).ttl != null && date != null && ((CBList) cBList).ttl.longValue() > 0 && System.currentTimeMillis() - date.getTime() >= ((CBList) cBList).ttl.longValue()) {
                            ((CBList) cBList).isDataExpired = true;
                        }
                        sequenceEmptySequence = SequencesKt.emptySequence();
                    } else {
                        Map<String, Object> mapInvoke = MapperProvider.INSTANCE.getFunctionMapper().invoke(it);
                        if (mapInvoke == null) {
                            cBList.logQueryData();
                            sequenceEmptySequence = SequencesKt.emptySequence();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapInvoke.size()));
                            Iterator<T> it2 = mapInvoke.entrySet().iterator();
                            while (true) {
                                objDeserialize = null;
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next = it2.next();
                                Object key = ((Map.Entry) next).getKey();
                                Map.Entry entry = (Map.Entry) next;
                                Object value = entry.getValue();
                                Map map = value instanceof Map ? (Map) value : null;
                                boolean zAreEqual = map != null ? Intrinsics.areEqual(map.get("softDeleted"), Boolean.TRUE) : false;
                                String tag = CBList.INSTANCE.getTAG();
                                Object key2 = entry.getKey();
                                StringBuilder sb = new StringBuilder();
                                sb.append(tag);
                                sb.append(": Document ");
                                sb.append(key2);
                                sb.append(" soft Deleted: ");
                                sb.append(!zAreEqual);
                                DLog.i(sb.toString(), new Object[0]);
                                if (!zAreEqual) {
                                    objDeserialize = value;
                                }
                                linkedHashMap.put(key, objDeserialize);
                            }
                            DocumentDeserializer documentDeserializer = ((CBList) cBList).deserializer;
                            objDeserialize = documentDeserializer != null ? documentDeserializer.deserialize(MapperProvider.INSTANCE.getMapper(), linkedHashMap) : null;
                            if (objDeserialize == null) {
                                objDeserialize = CollectionsKt.listOf(MapperProvider.INSTANCE.getMapper().convertValue(linkedHashMap, ((CBList) cBList).clazz));
                            }
                            sequenceEmptySequence = CollectionsKt.asSequence((Iterable) objDeserialize);
                            if (sequenceEmptySequence == null) {
                                cBList.logQueryData();
                                sequenceEmptySequence = SequencesKt.emptySequence();
                            }
                        }
                    }
                    objM7411constructorimpl = kotlin.Result.m7411constructorimpl(sequenceEmptySequence);
                } catch (Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                    objM7411constructorimpl = kotlin.Result.m7411constructorimpl(ResultKt.createFailure(th));
                }
                CBList<E> cBList2 = this.this$0;
                Throwable thM7414exceptionOrNullimpl = kotlin.Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                if (thM7414exceptionOrNullimpl != null) {
                    cBList2.logQueryData();
                    DLog.e(1, thM7414exceptionOrNullimpl, "Error parsing document " + ((CBList) cBList2).query, new Object[0]);
                }
                Sequence sequenceEmptySequence2 = SequencesKt.emptySequence();
                if (kotlin.Result.m7417isFailureimpl(objM7411constructorimpl)) {
                    objM7411constructorimpl = sequenceEmptySequence2;
                }
                return (Sequence) objM7411constructorimpl;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logQueryData() {
        DLog.logCustomEvent("MobileCBLogs", "CBDocsNullContent", MapsKt.mutableMapOf(TuplesKt.to("query", this.query.toString())));
    }

    protected final synchronized void setResultSet(final ResultSet resultSet) {
        Intrinsics.checkNotNullParameter(resultSet, "resultSet");
        this.isDataExpired = false;
        setElements(new LazyList(parse(resultSet), new Runnable() { // from class: com.disney.wdpro.dash.couchbase.CBList$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CBList.setResultSet$lambda$1(resultSet);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setResultSet$lambda$1(ResultSet resultSet) {
        Intrinsics.checkNotNullParameter(resultSet, "$resultSet");
        resultSet.close();
    }

    protected void setElements(List<E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        Iterator<E> it;
        load();
        synchronized (this) {
            try {
                List<E> list = this.elements;
                if (list == null || (it = list.iterator()) == null) {
                    it = new ArrayList().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "ArrayList<E>().iterator()");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        load();
        ListIterator<E> listIterator = super.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "super.listIterator()");
        return listIterator;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int index) {
        load();
        ListIterator<E> listIterator = super.listIterator(index);
        Intrinsics.checkNotNullExpressionValue(listIterator, "super.listIterator(index)");
        return listIterator;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        load();
        List<E> list = this.elements;
        Intrinsics.checkNotNull(list);
        return list.get(index);
    }

    public int getSize() {
        load();
        List<E> list = this.elements;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.elements = null;
    }

    /* JADX INFO: compiled from: CBList.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/CBList$Companion;", "", "()V", "EVENT_NAME", "", "EVENT_TYPE", "SOFT_DELETED", "TAG", "getTAG", "()Ljava/lang/String;", "dash-android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTAG() {
            return CBList.TAG;
        }
    }

    static {
        String simpleName = CBList.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "CBList::class.java.simpleName");
        TAG = simpleName;
    }
}
