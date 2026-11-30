package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 92\u00020\u0001:\u0001\rB7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020+2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020+2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u0010-J\u001f\u00102\u001a\u00020+2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0002H\u0016¢\u0006\u0004\b2\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00103R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00104R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lokio/t0;", "Lokio/k;", "Lokio/g0;", "zipPath", "fileSystem", _UrlKt.FRAGMENT_ENCODE_SET, "Lep0/o;", "entries", _UrlKt.FRAGMENT_ENCODE_SET, "comment", "<init>", "(Lokio/g0;Lokio/k;Ljava/util/Map;Ljava/lang/String;)V", "path", "a", "(Lokio/g0;)Lokio/g0;", "dir", _UrlKt.FRAGMENT_ENCODE_SET, "throwOnFailure", _UrlKt.FRAGMENT_ENCODE_SET, "b", "(Lokio/g0;Z)Ljava/util/List;", "canonicalize", "Lokio/j;", "metadataOrNull", "(Lokio/g0;)Lokio/j;", "file", "Lokio/i;", "openReadOnly", "(Lokio/g0;)Lokio/i;", "mustCreate", "mustExist", "openReadWrite", "(Lokio/g0;ZZ)Lokio/i;", "list", "(Lokio/g0;)Ljava/util/List;", "listOrNull", "Lokio/q0;", "source", "(Lokio/g0;)Lokio/q0;", "Lokio/o0;", "sink", "(Lokio/g0;Z)Lokio/o0;", "appendingSink", _UrlKt.FRAGMENT_ENCODE_SET, "createDirectory", "(Lokio/g0;Z)V", "target", "atomicMove", "(Lokio/g0;Lokio/g0;)V", "delete", "createSymlink", "Lokio/g0;", "Lokio/k;", "c", "Ljava/util/Map;", "d", "Ljava/lang/String;", "e", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,142:1\n58#2,4:143\n58#2,22:147\n66#2,10:169\n62#2,3:179\n77#2,3:182\n58#2,22:185\n*S KotlinDebug\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n*L\n55#1:143,4\n56#1:147,22\n55#1:169,10\n55#1:179,3\n55#1:182,3\n99#1:185,22\n*E\n"})
public final class t0 extends k {

    @NotNull
    private static final a e = new a(null);

    @NotNull
    private static final g0 f = g0.Companion.f(g0.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g0 zipPath;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final k fileSystem;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<g0, ep0.o> entries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String comment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokio/t0$a;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "okio"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public t0(@NotNull g0 g0Var, @NotNull k kVar, @NotNull Map<g0, ep0.o> map, @Nullable String str) {
        Intrinsics.checkNotNullParameter(g0Var, "zipPath");
        Intrinsics.checkNotNullParameter(kVar, "fileSystem");
        Intrinsics.checkNotNullParameter(map, "entries");
        this.zipPath = g0Var;
        this.fileSystem = kVar;
        this.entries = map;
        this.comment = str;
    }

    private final g0 a(g0 path) {
        return f.o(path, true);
    }

    private final List<g0> b(g0 dir, boolean throwOnFailure) throws IOException {
        ep0.o oVar = this.entries.get(a(dir));
        if (oVar != null) {
            return CollectionsKt.toList(oVar.c());
        }
        if (!throwOnFailure) {
            return null;
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // okio.k
    @NotNull
    public o0 appendingSink(@NotNull g0 file, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.k
    public void atomicMove(@NotNull g0 source, @NotNull g0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.k
    @NotNull
    public g0 canonicalize(@NotNull g0 path) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(path, "path");
        g0 g0VarA = a(path);
        if (this.entries.containsKey(g0VarA)) {
            return g0VarA;
        }
        throw new FileNotFoundException(String.valueOf(path));
    }

    @Override // okio.k
    public void createDirectory(@NotNull g0 dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.k
    public void createSymlink(@NotNull g0 source, @NotNull g0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.k
    public void delete(@NotNull g0 path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.k
    @NotNull
    public List<g0> list(@NotNull g0 dir) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        List<g0> listB = b(dir, true);
        Intrinsics.checkNotNull(listB);
        return listB;
    }

    @Override // okio.k
    @Nullable
    public List<g0> listOrNull(@NotNull g0 dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return b(dir, false);
    }

    @Override // okio.k
    @Nullable
    public j metadataOrNull(@NotNull g0 path) throws Throwable {
        Throwable th;
        Throwable th2;
        Intrinsics.checkNotNullParameter(path, "path");
        ep0.o oVarQ = this.entries.get(a(path));
        if (oVarQ == null) {
            return null;
        }
        if (oVarQ.getOffset() != -1) {
            i iVarOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
            try {
                BufferedSource bufferedSourceC = a0.c(iVarOpenReadOnly.K(oVarQ.getOffset()));
                try {
                    oVarQ = ep0.t.q(bufferedSourceC, oVarQ);
                    if (bufferedSourceC != null) {
                        try {
                            bufferedSourceC.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (bufferedSourceC != null) {
                        try {
                            bufferedSourceC.close();
                        } catch (Throwable th5) {
                            ExceptionsKt.addSuppressed(th4, th5);
                        }
                    }
                    th2 = th4;
                    oVarQ = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (iVarOpenReadOnly != null) {
                    try {
                        iVarOpenReadOnly.close();
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                th = null;
            } catch (Throwable th7) {
                if (iVarOpenReadOnly != null) {
                    try {
                        iVarOpenReadOnly.close();
                    } catch (Throwable th8) {
                        ExceptionsKt.addSuppressed(th7, th8);
                    }
                }
                th = th7;
                oVarQ = null;
            }
            if (th != null) {
                throw th;
            }
        }
        return new j(!oVarQ.getIsDirectory(), oVarQ.getIsDirectory(), null, oVarQ.getIsDirectory() ? null : Long.valueOf(oVarQ.getSize()), oVarQ.f(), oVarQ.h(), oVarQ.g(), null, 128, null);
    }

    @Override // okio.k
    @NotNull
    public i openReadOnly(@NotNull g0 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.k
    @NotNull
    public i openReadWrite(@NotNull g0 file, boolean mustCreate, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.k
    @NotNull
    public o0 sink(@NotNull g0 file, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // okio.k
    @NotNull
    public q0 source(@NotNull g0 file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        ep0.o oVar = this.entries.get(a(file));
        if (oVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        i iVarOpenReadOnly = this.fileSystem.openReadOnly(this.zipPath);
        BufferedSource th = null;
        try {
            BufferedSource bufferedSourceC = a0.c(iVarOpenReadOnly.K(oVar.getOffset()));
            if (iVarOpenReadOnly != null) {
                try {
                    iVarOpenReadOnly.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = bufferedSourceC;
        } catch (Throwable th3) {
            th = th3;
            if (iVarOpenReadOnly != null) {
                try {
                    iVarOpenReadOnly.close();
                } catch (Throwable th4) {
                    ExceptionsKt.addSuppressed((Throwable) th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        ep0.t.u(th);
        return oVar.getCompressionMethod() == 0 ? new ep0.j(th, oVar.getSize(), true) : new ep0.j(new t(new ep0.j(th, oVar.getCompressedSize(), true), new Inflater(true)), oVar.getSize(), false);
    }
}
