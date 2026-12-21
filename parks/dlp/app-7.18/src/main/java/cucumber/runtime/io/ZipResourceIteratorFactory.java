package cucumber.runtime.io;

import cucumber.runtime.CucumberException;
import java.io.IOException;
import java.net.URI;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class ZipResourceIteratorFactory implements ResourceIteratorFactory {
    ZipResourceIteratorFactory() {
    }

    @Override // cucumber.runtime.io.ResourceIteratorFactory
    public boolean isFactoryFor(URI uri) {
        return uri.getSchemeSpecificPart().contains("!/");
    }

    @Override // cucumber.runtime.io.ResourceIteratorFactory
    public Iterator createIterator(URI uri, String str, String str2) {
        try {
            return new ZipResourceIterator(Helpers.jarFilePath(uri), str, str2);
        } catch (IOException e) {
            throw new CucumberException(e);
        }
    }
}
