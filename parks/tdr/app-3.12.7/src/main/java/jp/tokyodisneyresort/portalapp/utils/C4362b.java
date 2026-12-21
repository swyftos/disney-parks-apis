package jp.tokyodisneyresort.portalapp.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AtomicFileWriter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aG\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072&\b\u0002\u0010\f\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u00070\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljava/io/File;", "destination", "Lkotlin/Function1;", "Lza/G;", "writeTemporaryFile", "e", "(Ljava/io/File;LKa/l;)V", "Ljava/nio/file/Path;", "source", "Lkotlin/Function3;", "", "Ljava/nio/file/CopyOption;", "move", "b", "(Ljava/nio/file/Path;Ljava/nio/file/Path;LKa/q;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4362b {
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.nio.file.CopyOption[]] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.nio.file.CopyOption[]] */
    public static final void b(Path source, Path destination, Ka.q<? super Path, ? super Path, ? super CopyOption[], ? extends Path> move) {
        C4448t.f(source, "source");
        C4448t.f(destination, "destination");
        C4448t.f(move, "move");
        try {
            move.invoke(source, destination, new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING});
        } catch (AtomicMoveNotSupportedException unused) {
            move.invoke(source, destination, new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
        }
    }

    public static /* synthetic */ void c(Path path, Path path2, Ka.q qVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            qVar = new Ka.q() { // from class: jp.tokyodisneyresort.portalapp.utils.a
                @Override // Ka.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return C4362b.d((Path) obj2, (Path) obj3, (CopyOption[]) obj4);
                }
            };
        }
        b(path, path2, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path d(Path from, Path to, CopyOption[] options) {
        C4448t.f(from, "from");
        C4448t.f(to, "to");
        C4448t.f(options, "options");
        return Files.move(from, to, (CopyOption[]) Arrays.copyOf(options, options.length));
    }

    public static final void e(File destination, Ka.l<? super File, p337za.G> writeTemporaryFile) throws IOException {
        C4448t.f(destination, "destination");
        C4448t.f(writeTemporaryFile, "writeTemporaryFile");
        File parentFile = destination.getParentFile();
        if (parentFile == null) {
            throw new IllegalArgumentException("Destination must have a parent directory.");
        }
        File fileCreateTempFile = File.createTempFile(destination.getName(), ".download", parentFile);
        try {
            C4448t.c(fileCreateTempFile);
            writeTemporaryFile.invoke(fileCreateTempFile);
            Path path = fileCreateTempFile.toPath();
            C4448t.e(path, "toPath(...)");
            Path path2 = destination.toPath();
            C4448t.e(path2, "toPath(...)");
            c(path, path2, null, 4, null);
        } finally {
            Files.deleteIfExists(fileCreateTempFile.toPath());
        }
    }
}
