package org.apache.tika.extractor;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.apache.tika.metadata.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface EmbeddedDocumentBytesHandler extends Closeable {
    void add(int i, Metadata metadata, InputStream inputStream) throws IOException;

    List<Integer> getIds();
}
