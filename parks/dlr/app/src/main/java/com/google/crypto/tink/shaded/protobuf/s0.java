package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public interface s0 extends t0 {

    public interface a extends t0, Cloneable {
        s0 build();

        s0 buildPartial();

        a k0(i iVar, p pVar) throws IOException;

        a n0(s0 s0Var);
    }

    void a(k kVar) throws IOException;

    a1<? extends s0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    h toByteString();
}
