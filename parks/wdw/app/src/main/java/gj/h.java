package gj;

import android.os.StatFs;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0014\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00132\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00132\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u000eJ\u001d\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b \u0010!J1\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010\u0005\u001a\u00020\n2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b&\u0010\u000eJ\u0015\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0004¢\u0006\u0004\b-\u0010)J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u0002032\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\fH\u0001¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010,\u001a\u00020\u0004H\u0001¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u000106H\u0001¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010:H\u0001¢\u0006\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lgj/h;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Ljava/io/File;", "directory", ResidentOffersDataFactory.EMPTY_STRING, "blockSize", "i", "(Ljava/io/File;J)J", ResidentOffersDataFactory.EMPTY_STRING, "path", ResidentOffersDataFactory.EMPTY_STRING, "o", "(Ljava/lang/String;)Z", "filename", "data", "append", "Ljava/lang/Exception;", "Lkotlin/Exception;", "t", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/Exception;", ResidentOffersDataFactory.EMPTY_STRING, "s", "(Ljava/lang/String;[BZ)Ljava/lang/Exception;", ResidentOffersDataFactory.EMPTY_STRING, "q", "(Ljava/lang/String;)Ljava/util/List;", "p", "(Ljava/lang/String;)[B", "l", ResidentOffersDataFactory.EMPTY_STRING, "n", "(Ljava/lang/String;)[Ljava/lang/String;", "Lkotlin/Function1;", "transform", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "b", "fileOrDirectory", "c", "(Ljava/io/File;)Z", "e", "(Ljava/lang/String;)Ljava/io/File;", "file", "r", "j", "(Ljava/lang/String;)J", "Landroid/os/StatFs;", "k", "(Ljava/lang/String;)Landroid/os/StatFs;", "Ljava/io/FileOutputStream;", "g", "(Ljava/io/File;Z)Ljava/io/FileOutputStream;", "Ljava/io/FileInputStream;", "f", "(Ljava/io/File;)Ljava/io/FileInputStream;", "fileInputStream", "Ljava/io/InputStreamReader;", "h", "(Ljava/io/FileInputStream;)Ljava/io/InputStreamReader;", "inputStreamReader", "Ljava/io/BufferedReader;", "d", "(Ljava/io/InputStreamReader;)Ljava/io/BufferedReader;", "Lcj/c;", "a", "Lcj/c;", "logger", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileStorageUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileStorageUtil.kt\ncom/contentsquare/android/core/utils/FileStorageUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,272:1\n11335#2:273\n11670#2,3:274\n13579#2,2:277\n*S KotlinDebug\n*F\n+ 1 FileStorageUtil.kt\ncom/contentsquare/android/core/utils/FileStorageUtil\n*L\n167#1:273\n167#1:274,3\n186#1:277,2\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final byte[] c = new byte[0];

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger = new cj.c("FileStorageUtil");

    /* JADX INFO: renamed from: gj.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lgj/h$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "INVALID_FILE", "[B", "a", "()[B", ResidentOffersDataFactory.EMPTY_STRING, "CS_FILES_FOLDER", "Ljava/lang/String;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final byte[] a() {
            return h.c;
        }

        private Companion() {
        }
    }

    private final long i(File directory, long blockSize) {
        long length;
        long length2 = directory.length();
        File[] fileArrListFiles = directory.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    Intrinsics.checkNotNullExpressionValue(file, "file");
                    length = i(file, blockSize);
                } else {
                    length = file.length() % blockSize == 0 ? file.length() : ((file.length() / blockSize) + 1) * blockSize;
                }
                length2 += length;
            }
        }
        return length2;
    }

    public final boolean b(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        return e(filename).delete();
    }

    public final boolean c(File fileOrDirectory) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(fileOrDirectory, "fileOrDirectory");
        if (fileOrDirectory.isDirectory() && (fileArrListFiles = fileOrDirectory.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNullExpressionValue(file, "child");
                c(file);
            }
        }
        return fileOrDirectory.delete();
    }

    @NotNull
    public final BufferedReader d(InputStreamReader inputStreamReader) {
        return new BufferedReader(inputStreamReader);
    }

    @NotNull
    public final File e(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new File(path);
    }

    @NotNull
    public final FileInputStream f(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new FileInputStream(file);
    }

    @NotNull
    public final FileOutputStream g(File file, boolean append) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new FileOutputStream(file, append);
    }

    @NotNull
    public final InputStreamReader h(FileInputStream fileInputStream) {
        return new InputStreamReader(fileInputStream, Charsets.UTF_8);
    }

    public final long j(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return i(e(path), k(path).getBlockSizeLong());
    }

    @NotNull
    public final StatFs k(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new StatFs(path);
    }

    public final boolean l(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File fileE = e(path);
        return fileE.isDirectory() && fileE.canRead() && fileE.canWrite();
    }

    @NotNull
    public final List<String> m(String directory, Function1<? super File, String> transform) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(transform, "transform");
        File[] fileArrListFiles = e(directory).listFiles();
        if (fileArrListFiles != null) {
            arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                Intrinsics.checkNotNullExpressionValue(file, "it");
                arrayList.add((String) transform.invoke(file));
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    @Nullable
    public final String[] n(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File fileE = e(path);
        if (fileE.isDirectory() && fileE.canRead()) {
            return fileE.list();
        }
        return null;
    }

    public final boolean o(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return e(path).mkdirs();
    }

    @NotNull
    public final byte[] p(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        File file = new File(filename);
        if (!file.exists()) {
            return c;
        }
        try {
            FileInputStream fileInputStreamF = f(file);
            try {
                byte[] bytes = ByteStreamsKt.readBytes(fileInputStreamF);
                CloseableKt.closeFinally(fileInputStreamF, (Throwable) null);
                return bytes;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileInputStreamF, th2);
                    throw th3;
                }
            }
        } catch (IOException e) {
            this.logger.i(e, "Failed while reading file : " + filename);
            return c;
        }
    }

    @NotNull
    public final List<String> q(String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        File file = new File(filename);
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            try {
                FileInputStream fileInputStreamF = f(file);
                try {
                    BufferedReader bufferedReaderD = d(h(fileInputStreamF));
                    try {
                        arrayList.addAll(TextStreamsKt.readLines(bufferedReaderD));
                        CloseableKt.closeFinally(bufferedReaderD, (Throwable) null);
                        CloseableKt.closeFinally(fileInputStreamF, (Throwable) null);
                        return arrayList;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(bufferedReaderD, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(fileInputStreamF, th4);
                        throw th5;
                    }
                }
            } catch (FileNotFoundException e) {
                this.logger.i(e, "Failed while reading file : " + filename);
            } catch (IOException e2) {
                this.logger.i(e2, "Failed while reading file : " + filename);
            }
        }
        return arrayList;
    }

    public final boolean r(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            this.logger.i(e, "Failed to create File. exiting... ");
            return false;
        }
    }

    @Nullable
    public final Exception s(String filename, byte[] data, boolean append) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        File fileE = e(filename);
        if (!r(fileE)) {
            this.logger.h("Failed to open File: " + filename);
            return null;
        }
        try {
            FileOutputStream fileOutputStreamG = g(fileE, append);
            try {
                this.logger.f("Writing to file: " + filename + ", size: " + data.length);
                fileOutputStreamG.write(data);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStreamG, (Throwable) null);
                return null;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(fileOutputStreamG, th2);
                    throw th3;
                }
            }
        } catch (IOException e) {
            this.logger.i(e, "Data not written to file. Filename : " + filename);
            return e;
        }
    }

    @Nullable
    public final Exception t(String filename, String data, boolean append) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(data, "data");
        return s(filename, StringsKt.encodeToByteArray(data), append);
    }
}
