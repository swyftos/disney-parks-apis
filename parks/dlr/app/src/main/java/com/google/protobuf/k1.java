package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface k1 extends l1 {

    public interface a extends l1, Cloneable {
        k1 build();

        k1 buildPartial();

        a mergeFrom(k1 k1Var);

        a mergeFrom(k kVar, z zVar) throws IOException;

        a mergeFrom(byte[] bArr) throws n0;
    }

    y1<? extends k1> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    j toByteString();

    void writeTo(m mVar) throws IOException;
}
