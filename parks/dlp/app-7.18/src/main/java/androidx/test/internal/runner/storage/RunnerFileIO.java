package androidx.test.internal.runner.storage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class RunnerFileIO implements RunnerIO {
    @Override // androidx.test.internal.runner.storage.RunnerIO
    public InputStream openInputStream(String str) throws FileNotFoundException {
        return new FileInputStream(str);
    }

    @Override // androidx.test.internal.runner.storage.RunnerIO
    public OutputStream openOutputStream(String str) throws FileNotFoundException {
        return new FileOutputStream(str);
    }
}
