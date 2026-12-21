package co.ujet.android.commons.libs.graffiti.loader;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/loader/FileLoader;", "Lco/ujet/android/commons/libs/graffiti/loader/ImageLoader;", "path", "", "(Ljava/lang/String;)V", "load", "Ljava/io/File;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileLoader implements ImageLoader {
    private final String path;

    public FileLoader(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.path = str;
    }

    @Override // co.ujet.android.commons.libs.graffiti.loader.ImageLoader
    public File load() {
        File file = new File(this.path);
        if (file.exists()) {
            return file;
        }
        return null;
    }
}
