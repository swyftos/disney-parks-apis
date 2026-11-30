package e9;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006<"}, d2 = {"Le9/o;", "Lk9/d;", "Landroidx/room/g;", "Landroid/content/Context;", "context", "", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "", "databaseVersion", "delegate", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILk9/d;)V", "", "writable", "", "i", "(Z)V", "destinationFile", "a", "(Ljava/io/File;Z)V", "databaseFile", "b", "enabled", "setWriteAheadLoggingEnabled", "close", "()V", "Landroidx/room/f;", "databaseConfiguration", "f", "(Landroidx/room/f;)V", "Landroid/content/Context;", "Ljava/lang/String;", "c", "Ljava/io/File;", com.baidu.mapsdkplatform.comapi.d.a, "Ljava/util/concurrent/Callable;", "e", "I", "Lk9/d;", "getDelegate", "()Lk9/d;", "g", "Landroidx/room/f;", "h", "Z", "verified", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lk9/c;", "getWritableDatabase", "()Lk9/c;", "writableDatabase", "getReadableDatabase", "readableDatabase", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements k9.d, androidx.coroutines.g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String copyFromAssetPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final File copyFromFile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Callable<InputStream> copyFromInputStream;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int databaseVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final k9.d delegate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private androidx.coroutines.f databaseConfiguration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean verified;

    public o(Context context, String str, File file, Callable<InputStream> callable, int i, k9.d dVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "delegate");
        this.context = context;
        this.copyFromAssetPath = str;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.databaseVersion = i;
        this.delegate = dVar;
    }

    private final void a(File destinationFile, boolean writable) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.copyFromAssetPath != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.context.getAssets().open(this.copyFromAssetPath));
            Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(...)");
        } else if (this.copyFromFile != null) {
            readableByteChannelNewChannel = new FileInputStream(this.copyFromFile).getChannel();
            Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "getChannel(...)");
        } else {
            Callable<InputStream> callable = this.copyFromInputStream;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                readableByteChannelNewChannel = Channels.newChannel(callable.call());
                Intrinsics.checkNotNullExpressionValue(readableByteChannelNewChannel, "newChannel(...)");
            } catch (Exception e) {
                throw new IOException("inputStreamCallable exception on call", e);
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.context.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(fileCreateTempFile).getChannel();
        Intrinsics.checkNotNull(channel);
        f9.f.a(readableByteChannelNewChannel, channel);
        File parentFile = destinationFile.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + destinationFile.getAbsolutePath());
        }
        Intrinsics.checkNotNull(fileCreateTempFile);
        b(fileCreateTempFile, writable);
        if (fileCreateTempFile.renameTo(destinationFile)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + destinationFile.getAbsolutePath() + ").");
    }

    private final void b(File databaseFile, boolean writable) {
        androidx.coroutines.f fVar = this.databaseConfiguration;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
            fVar = null;
        }
        fVar.getClass();
    }

    private final void i(boolean writable) {
        String str = getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String();
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.context.getDatabasePath(str);
        androidx.coroutines.f fVar = this.databaseConfiguration;
        androidx.coroutines.f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
            fVar = null;
        }
        n9.a aVar = new n9.a(str, this.context.getFilesDir(), fVar.multiInstanceInvalidation);
        try {
            n9.a.c(aVar, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    Intrinsics.checkNotNull(databasePath);
                    a(databasePath, writable);
                    aVar.d();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            try {
                Intrinsics.checkNotNull(databasePath);
                int iH = f9.c.h(databasePath);
                if (iH == this.databaseVersion) {
                    aVar.d();
                    return;
                }
                androidx.coroutines.f fVar3 = this.databaseConfiguration;
                if (fVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
                    fVar3 = null;
                }
                if (fVar3.migrationContainer.d(iH, this.databaseVersion) != null) {
                    aVar.d();
                    return;
                }
                androidx.coroutines.f fVar4 = this.databaseConfiguration;
                if (fVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("databaseConfiguration");
                } else {
                    fVar2 = fVar4;
                }
                if (fVar2.e(iH, this.databaseVersion)) {
                    aVar.d();
                    return;
                }
                if (this.context.deleteDatabase(str)) {
                    try {
                        a(databasePath, writable);
                        Unit unit = Unit.INSTANCE;
                    } catch (IOException unused) {
                    }
                }
                aVar.d();
            } catch (IOException unused2) {
                aVar.d();
            }
        } catch (Throwable th2) {
            aVar.d();
            throw th2;
        }
    }

    @Override // k9.d, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        getDelegate().close();
        this.verified = false;
    }

    public final void f(androidx.coroutines.f databaseConfiguration) {
        Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
        this.databaseConfiguration = databaseConfiguration;
    }

    @Override // k9.d
    /* JADX INFO: renamed from: getDatabaseName */
    public String getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String() {
        return getDelegate().getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String();
    }

    @Override // androidx.coroutines.g
    public k9.d getDelegate() {
        return this.delegate;
    }

    @Override // k9.d
    public k9.c getReadableDatabase() {
        if (!this.verified) {
            i(false);
            this.verified = true;
        }
        return getDelegate().getReadableDatabase();
    }

    @Override // k9.d
    public k9.c getWritableDatabase() {
        if (!this.verified) {
            i(true);
            this.verified = true;
        }
        return getDelegate().getWritableDatabase();
    }

    @Override // k9.d
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        getDelegate().setWriteAheadLoggingEnabled(enabled);
    }
}
