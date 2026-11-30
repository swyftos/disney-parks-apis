package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface n1 extends l1 {
    Map<q.g, Object> getAllFields();

    @Override // com.google.protobuf.l1
    h1 getDefaultInstanceForType();

    q.b getDescriptorForType();

    Object getField(q.g gVar);

    x2 getUnknownFields();

    boolean hasField(q.g gVar);
}
