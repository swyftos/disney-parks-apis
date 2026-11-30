package com.couchbase.lite.internal;

import com.couchbase.lite.Collection;
import com.couchbase.lite.CollectionConfiguration;
import com.couchbase.lite.ConflictResolver;
import com.couchbase.lite.DocumentFlag;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.ReplicationFilter;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;
import com.couchbase.lite.internal.exec.ClientTask;
import com.couchbase.lite.internal.fleece.FLDict;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.logging.Log;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ReplicationCollection implements AutoCloseable {
    public final C4Filter c4PullFilter;
    public final C4Filter c4PushFilter;
    public final String name;
    final byte[] options;
    public final ConflictResolver resolver;
    public final String scope;
    public final long token;
    private static final LogDomain LOG_DOMAIN = LogDomain.REPLICATOR;
    static final TaggedWeakPeerBinding<ReplicationCollection> BOUND_COLLECTIONS = new TaggedWeakPeerBinding<>();

    @FunctionalInterface
    interface C4Filter {
        boolean test(String str, String str2, long j, int i);
    }

    private static final class CollectionFilter implements C4Filter {
        private final BaseCollection collection;
        private final ReplicationFilter filter;

        CollectionFilter(Collection collection, ReplicationFilter replicationFilter) {
            this.collection = collection;
            this.filter = replicationFilter;
        }

        private EnumSet<DocumentFlag> getDocumentFlags(int i) {
            EnumSet<DocumentFlag> enumSetNoneOf = EnumSet.noneOf(DocumentFlag.class);
            if (C4Constants.hasFlags(i, 1)) {
                enumSetNoneOf.add(DocumentFlag.DELETED);
            }
            if (C4Constants.hasFlags(i, 128)) {
                enumSetNoneOf.add(DocumentFlag.ACCESS_REMOVED);
            }
            return enumSetNoneOf;
        }

        @Override // com.couchbase.lite.internal.ReplicationCollection.C4Filter
        public boolean test(String str, String str2, long j, int i) {
            return this.filter.filtered(this.collection.createFilterDocument(str, str2, FLDict.create(j)), getDocumentFlags(i));
        }
    }

    private ReplicationCollection(long j, String str, String str2, byte[] bArr, C4Filter c4Filter, C4Filter c4Filter2, ConflictResolver conflictResolver) {
        this.token = j;
        this.scope = str;
        this.name = str2;
        this.options = bArr;
        this.c4PushFilter = c4Filter;
        this.c4PullFilter = c4Filter2;
        this.resolver = conflictResolver;
    }

    public static ReplicationCollection create(Collection collection, CollectionConfiguration collectionConfiguration) {
        HashMap map = new HashMap();
        List<String> documentIDs = collectionConfiguration.getDocumentIDs();
        if (documentIDs != null && !documentIDs.isEmpty()) {
            map.put(C4Replicator.REPLICATOR_OPTION_DOC_IDS, documentIDs);
        }
        List<String> channels = collectionConfiguration.getChannels();
        if (channels != null && !channels.isEmpty()) {
            map.put("channels", channels);
        }
        return create(collection, map, collectionConfiguration.getPushFilter(), collectionConfiguration.getPullFilter(), collectionConfiguration.getConflictResolver());
    }

    public static ReplicationCollection[] createAll(Set<Collection> set) {
        ReplicationCollection[] replicationCollectionArr = new ReplicationCollection[set.size()];
        Iterator<Collection> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            replicationCollectionArr[i] = create(it.next(), null, null, null, null);
            i++;
        }
        return replicationCollectionArr;
    }

    static boolean filterCallback(long j, String str, String str2, final String str3, final String str4, final int i, final long j2, boolean z) {
        ReplicationCollection binding = BOUND_COLLECTIONS.getBinding(j);
        LogDomain logDomain = LOG_DOMAIN;
        Log.d(logDomain, "Running %s filter for doc %s@%s, %s@%s", z ? "push" : "pull", str3, str4, Long.valueOf(j), binding);
        if (binding == null) {
            Log.w(logDomain, "Request to filter unrecognized collection: " + str + "." + str2);
            return true;
        }
        final C4Filter c4Filter = z ? binding.c4PushFilter : binding.c4PullFilter;
        if (c4Filter == null) {
            return true;
        }
        if (str3 == null || str4 == null) {
            Log.w(logDomain, "Ignoring filter request for null %s/%s", str3, str4);
            return true;
        }
        ClientTask clientTask = new ClientTask(new Callable() { // from class: com.couchbase.lite.internal.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(c4Filter.test(str3, str4, j2, i));
            }
        });
        clientTask.execute();
        Exception failure = clientTask.getFailure();
        if (failure != null) {
            Log.w(logDomain, "Replication filter failed", failure);
            return false;
        }
        Boolean bool = (Boolean) clientTask.getResult();
        return bool != null && bool.booleanValue();
    }

    public static ReplicationCollection getBinding(long j) {
        return BOUND_COLLECTIONS.getBinding(j);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        BOUND_COLLECTIONS.unbind(this.token);
    }

    protected void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public ConflictResolver getConflictResolver() {
        return this.resolver;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ReplicationCollection{@");
        sb.append(Long.toHexString(this.token));
        sb.append(this.scope);
        sb.append(".");
        sb.append(this.name);
        sb.append("(");
        C4Filter c4Filter = this.c4PullFilter;
        String str = C4Constants.LogDomain.DEFAULT;
        sb.append(c4Filter != null ? "<" : C4Constants.LogDomain.DEFAULT);
        sb.append(this.resolver != null ? "!" : C4Constants.LogDomain.DEFAULT);
        if (this.c4PushFilter != null) {
            str = ">";
        }
        sb.append(str);
        sb.append(")}");
        return sb.toString();
    }

    public static ReplicationCollection[] createAll(Map<Collection, CollectionConfiguration> map) {
        ReplicationCollection[] replicationCollectionArr = new ReplicationCollection[map.size()];
        int i = 0;
        for (Map.Entry<Collection, CollectionConfiguration> entry : map.entrySet()) {
            replicationCollectionArr[i] = create(entry.getKey(), entry.getValue());
            i++;
        }
        return replicationCollectionArr;
    }

    public static ReplicationCollection create(Collection collection, Map<String, Object> map, ReplicationFilter replicationFilter, ReplicationFilter replicationFilter2, ConflictResolver conflictResolver) {
        TaggedWeakPeerBinding<ReplicationCollection> taggedWeakPeerBinding = BOUND_COLLECTIONS;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        ReplicationCollection replicationCollection = new ReplicationCollection(jReserveKey, collection.getScope().getName(), collection.getName(), (map == null || map.isEmpty()) ? null : FLEncoder.encodeMap(map), replicationFilter == null ? null : new CollectionFilter(collection, replicationFilter), replicationFilter2 != null ? new CollectionFilter(collection, replicationFilter2) : null, conflictResolver);
        taggedWeakPeerBinding.bind(jReserveKey, replicationCollection);
        return replicationCollection;
    }
}
