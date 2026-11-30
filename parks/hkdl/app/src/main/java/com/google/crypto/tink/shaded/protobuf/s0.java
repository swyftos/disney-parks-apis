package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface s0 extends t0 {

    public interface a extends t0, Cloneable {
        s0 build();

        s0 f();

        a j0(i iVar, p pVar) throws IOException;

        a l0(s0 s0Var);
    }

    void a(k kVar) throws IOException;

    a1<? extends s0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    h toByteString();
}
