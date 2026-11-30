package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface r0 extends s0 {

    public interface a extends s0, Cloneable {
        r0 build();

        r0 buildPartial();

        a j1(h hVar, o oVar) throws IOException;

        a l(r0 r0Var);
    }

    void a(j jVar) throws IOException;

    z0<? extends r0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    g toByteString();
}
