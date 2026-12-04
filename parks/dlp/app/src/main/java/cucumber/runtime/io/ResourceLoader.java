package cucumber.runtime.io;

import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface ResourceLoader {
    Iterable<Resource> resources(URI uri, String str);
}
