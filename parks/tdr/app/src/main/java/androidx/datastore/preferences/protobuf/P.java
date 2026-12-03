package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface P extends Q {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends Q, Cloneable {
        P G();

        a O(AbstractC0811h abstractC0811h, C0817n c0817n) throws IOException;

        a a(P p5);

        P build();
    }

    AbstractC0810g b();

    void d(CodedOutputStream codedOutputStream) throws IOException;

    Y<? extends P> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
