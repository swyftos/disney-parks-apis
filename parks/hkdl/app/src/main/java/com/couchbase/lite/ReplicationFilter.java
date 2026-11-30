package com.couchbase.lite;

import java.util.EnumSet;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@FunctionalInterface
public interface ReplicationFilter {
    boolean filtered(Document document, EnumSet<DocumentFlag> enumSet);
}
