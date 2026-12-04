package cucumber.runtime.io;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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
