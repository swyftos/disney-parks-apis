package cucumber.runtime.io;

import io.cucumber.core.model.Classpath;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class MultiLoader implements ResourceLoader {
    private final ClasspathResourceLoader classpath;
    private final FileResourceLoader fs = new FileResourceLoader();

    public MultiLoader(ClassLoader classLoader) {
        this.classpath = new ClasspathResourceLoader(classLoader);
    }

    @Override // cucumber.runtime.io.ResourceLoader
    public Iterable<Resource> resources(URI uri, String str) {
        if (Classpath.CLASSPATH_SCHEME.equals(uri.getScheme())) {
            return this.classpath.resources(uri, str);
        }
        if ("file".equals(uri.getScheme())) {
            return this.fs.resources(uri, str);
        }
        throw new IllegalArgumentException("Unsupported scheme: " + uri);
    }
}
