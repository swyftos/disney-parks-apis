package cucumber.runtime;

import java.net.URI;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface ClassFinder {
    <T> Collection<Class<? extends T>> getDescendants(Class<T> cls, URI uri);

    <T> Class<? extends T> loadClass(String str) throws ClassNotFoundException;
}
