package com.couchbase.lite;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CollectionConfiguration {
    private List<String> channels;
    private ConflictResolver conflictResolver;
    private List<String> documentIDs;
    private ReplicationFilter pullFilter;
    private ReplicationFilter pushFilter;

    public CollectionConfiguration() {
    }

    public CollectionConfiguration(List<String> list, List<String> list2, ReplicationFilter replicationFilter, ReplicationFilter replicationFilter2, ConflictResolver conflictResolver) {
        this.channels = list;
        this.documentIDs = list2;
        this.pullFilter = replicationFilter;
        this.pushFilter = replicationFilter2;
        this.conflictResolver = conflictResolver;
    }

    CollectionConfiguration(CollectionConfiguration collectionConfiguration) {
        this(collectionConfiguration.channels, collectionConfiguration.documentIDs, collectionConfiguration.pullFilter, collectionConfiguration.pushFilter, collectionConfiguration.conflictResolver);
    }

    public final CollectionConfiguration setDocumentIDs(List<String> list) {
        this.documentIDs = list == null ? null : new ArrayList(list);
        return this;
    }

    public final CollectionConfiguration setChannels(List<String> list) {
        this.channels = list == null ? null : new ArrayList(list);
        return this;
    }

    public final CollectionConfiguration setConflictResolver(ConflictResolver conflictResolver) {
        this.conflictResolver = conflictResolver;
        return this;
    }

    public final CollectionConfiguration setPullFilter(ReplicationFilter replicationFilter) {
        this.pullFilter = replicationFilter;
        return this;
    }

    public final CollectionConfiguration setPushFilter(ReplicationFilter replicationFilter) {
        this.pushFilter = replicationFilter;
        return this;
    }

    public final List<String> getChannels() {
        if (this.channels == null) {
            return null;
        }
        return new ArrayList(this.channels);
    }

    public final List<String> getDocumentIDs() {
        if (this.documentIDs == null) {
            return null;
        }
        return new ArrayList(this.documentIDs);
    }

    public ConflictResolver getConflictResolver() {
        return this.conflictResolver;
    }

    public ReplicationFilter getPullFilter() {
        return this.pullFilter;
    }

    public ReplicationFilter getPushFilter() {
        return this.pushFilter;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CollectionConfiguration{(");
        sb.append(this.pullFilter != null ? "<" : "");
        sb.append(this.conflictResolver != null ? "!" : "");
        sb.append(this.pushFilter != null ? ">" : "");
        sb.append("): ");
        sb.append(this.channels);
        sb.append(", ");
        sb.append(this.documentIDs);
        sb.append("}");
        return sb.toString();
    }
}
