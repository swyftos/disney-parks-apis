package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface q0 extends r0 {

    public interface a extends r0, Cloneable {
        a A(q0 q0Var);

        a X(i iVar, p pVar) throws IOException;

        q0 build();

        q0 f();
    }

    y0<? extends q0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    h toByteString();

    void writeTo(k kVar) throws IOException;
}
