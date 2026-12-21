package cucumber.runtime.io;

import java.io.File;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class FileResourceLoader implements ResourceLoader {
    FileResourceLoader() {
    }

    @Override // cucumber.runtime.io.ResourceLoader
    public Iterable resources(URI uri, String str) {
        if (!"file".equals(uri.getScheme())) {
            throw new IllegalArgumentException("path must have file scheme " + uri);
        }
        File file = new File(uri.getSchemeSpecificPart());
        if (file.isAbsolute()) {
            return new FileResourceIterable(file, file, str);
        }
        return new FileResourceIterable(new File(""), file, str);
    }
}
