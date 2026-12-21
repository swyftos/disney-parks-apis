package cucumber.runtime.io;

import io.cucumber.core.model.Classpath;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class ZipResource implements Resource {
    private final ZipEntry jarEntry;
    private final ZipFile jarFile;

    ZipResource(ZipFile zipFile, ZipEntry zipEntry) {
        this.jarFile = zipFile;
        this.jarEntry = zipEntry;
    }

    @Override // cucumber.runtime.io.Resource
    public URI getPath() {
        try {
            return new URI(Classpath.CLASSPATH_SCHEME, this.jarEntry.getName(), null);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // cucumber.runtime.io.Resource
    public InputStream getInputStream() {
        return this.jarFile.getInputStream(this.jarEntry);
    }
}
