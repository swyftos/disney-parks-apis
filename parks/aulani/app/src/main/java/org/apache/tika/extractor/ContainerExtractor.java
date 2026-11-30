package org.apache.tika.extractor;

import java.io.IOException;
import java.io.Serializable;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TikaInputStream;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface ContainerExtractor extends Serializable {
    void extract(TikaInputStream tikaInputStream, ContainerExtractor containerExtractor, EmbeddedResourceHandler embeddedResourceHandler) throws TikaException, IOException;

    boolean isSupported(TikaInputStream tikaInputStream) throws IOException;
}
