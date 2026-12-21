package cucumber.runtime.io;

import java.io.File;
import java.net.URI;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class FileResourceIteratorFactory implements ResourceIteratorFactory {
    @Override // cucumber.runtime.io.ResourceIteratorFactory
    public boolean isFactoryFor(URI uri) {
        return true;
    }

    FileResourceIteratorFactory() {
    }

    @Override // cucumber.runtime.io.ResourceIteratorFactory
    public Iterator createIterator(URI uri, String str, String str2) {
        File file = new File(uri);
        return FileResourceIterator.createClasspathFileResourceIterator(new File(file.getAbsolutePath().substring(0, file.getAbsolutePath().length() - str.length())), file, str2);
    }
}
