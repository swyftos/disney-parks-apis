package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes35.dex */
public interface s0 extends t0 {

    public interface a extends t0, Cloneable {
        a A1(i iVar, p pVar) throws IOException;

        a J1(s0 s0Var);

        s0 build();

        s0 buildPartial();
    }

    void a(k kVar) throws IOException;

    a1<? extends s0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    h toByteString();
}
