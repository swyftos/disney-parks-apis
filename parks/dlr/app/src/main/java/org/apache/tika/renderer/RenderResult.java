package org.apache.tika.renderer;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class RenderResult implements Closeable {
    private final int id;
    private final Metadata metadata;
    private final Object result;
    private final STATUS status;
    TemporaryResources tmp;

    public enum STATUS {
        SUCCESS,
        EXCEPTION,
        TIMEOUT
    }

    public RenderResult(STATUS status, int i, final Object obj, Metadata metadata) {
        TemporaryResources temporaryResources = new TemporaryResources();
        this.tmp = temporaryResources;
        this.status = status;
        this.id = i;
        this.result = obj;
        this.metadata = metadata;
        if (obj instanceof Path) {
            temporaryResources.addResource(new Closeable() { // from class: org.apache.tika.renderer.RenderResult.1
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    Files.delete((Path) obj);
                }
            });
        } else if (obj instanceof Closeable) {
            temporaryResources.addResource((Closeable) obj);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.tmp.close();
    }

    public int getId() {
        return this.id;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream, org.apache.tika.io.TikaInputStream] */
    public InputStream getInputStream() throws IOException {
        Object obj = this.result;
        if (obj instanceof Path) {
            return TikaInputStream.get((Path) obj, this.metadata);
        }
        ?? r0 = TikaInputStream.get(new byte[0]);
        r0.setOpenContainer(this.result);
        return r0;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public STATUS getStatus() {
        return this.status;
    }
}
