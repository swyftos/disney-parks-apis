package cucumber.runtime.io;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface Resource {
    InputStream getInputStream() throws IOException;

    URI getPath();
}
