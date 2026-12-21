package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface P extends Q {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends Q, Cloneable {
        P H();

        a I(AbstractC2284h abstractC2284h, C2290n c2290n) throws IOException;

        a a(P p10);

        P build();
    }

    AbstractC2283g b();

    void d(CodedOutputStream codedOutputStream) throws IOException;

    Y<? extends P> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
