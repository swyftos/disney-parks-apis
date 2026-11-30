package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface h1 extends k1, n1 {

    public interface a extends k1.a, n1 {
        a addRepeatedField(q.g gVar, Object obj);

        @Override // com.google.protobuf.k1.a
        h1 build();

        @Override // com.google.protobuf.k1.a
        h1 buildPartial();

        a clearField(q.g gVar);

        @Override // com.google.protobuf.n1
        q.b getDescriptorForType();

        a getFieldBuilder(q.g gVar);

        a mergeFrom(h1 h1Var);

        a mergeFrom(j jVar) throws n0;

        a mergeFrom(j jVar, z zVar) throws n0;

        @Override // com.google.protobuf.k1.a
        a mergeFrom(k kVar, z zVar) throws IOException;

        a mergeFrom(byte[] bArr) throws n0;

        a newBuilderForField(q.g gVar);

        a setField(q.g gVar, Object obj);

        a setUnknownFields(x2 x2Var);
    }

    @Override // com.google.protobuf.k1
    a newBuilderForType();

    @Override // com.google.protobuf.k1
    a toBuilder();
}
