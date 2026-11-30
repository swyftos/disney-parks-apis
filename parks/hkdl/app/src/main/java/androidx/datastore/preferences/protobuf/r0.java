package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface r0 extends s0 {

    public interface a extends s0, Cloneable {
        a a0(h hVar, o oVar) throws IOException;

        r0 build();

        r0 f();

        a q(r0 r0Var);
    }

    void a(j jVar) throws IOException;

    z0<? extends r0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    g toByteString();
}
