package cucumber.runtime.io;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class FileResourceIterable implements Iterable {
    private final File file;
    private final File root;
    private final String suffix;

    FileResourceIterable(File file, File file2, String str) {
        this.root = file;
        this.file = file2;
        this.suffix = str;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return FileResourceIterator.createFileResourceIterator(this.root, this.file, this.suffix);
    }
}
