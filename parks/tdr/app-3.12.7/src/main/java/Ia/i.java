package Ia;

import java.io.File;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: FileTreeWalk.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljava/io/File;", "LIa/e;", "direction", "LIa/d;", "c", "(Ljava/io/File;LIa/e;)LIa/d;", "d", "(Ljava/io/File;)LIa/d;", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/io/FilesKt")
class i extends h {
    public static final d c(File file, e direction) {
        C4448t.f(file, "<this>");
        C4448t.f(direction, "direction");
        return new d(file, direction);
    }

    public static final d d(File file) {
        C4448t.f(file, "<this>");
        return c(file, e.BOTTOM_UP);
    }
}
