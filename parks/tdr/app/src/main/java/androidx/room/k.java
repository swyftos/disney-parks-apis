package androidx.room;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: compiled from: SQLiteCopyOpenHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class k implements T1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f12669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final T1.c f12671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f12672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12673g;

    k(Context context, String str, File file, int i5, T1.c cVar) {
        this.f12667a = context;
        this.f12668b = str;
        this.f12669c = file;
        this.f12670d = i5;
        this.f12671e = cVar;
    }

    private void a(File file) throws IOException {
        ReadableByteChannel channel;
        if (this.f12668b != null) {
            channel = Channels.newChannel(this.f12667a.getAssets().open(this.f12668b));
        } else {
            if (this.f12669c == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f12669c).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f12667a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        R1.d.a(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private void h() {
        String databaseName = getDatabaseName();
        File databasePath = this.f12667a.getDatabasePath(databaseName);
        a aVar = this.f12672f;
        R1.a aVar2 = new R1.a(databaseName, this.f12667a.getFilesDir(), aVar == null || aVar.f12571j);
        try {
            aVar2.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar2.c();
                    return;
                } catch (IOException e5) {
                    throw new RuntimeException("Unable to copy database file.", e5);
                }
            }
            if (this.f12672f == null) {
                aVar2.c();
                return;
            }
            try {
                int iC = R1.c.c(databasePath);
                int i5 = this.f12670d;
                if (iC == i5) {
                    aVar2.c();
                    return;
                }
                if (this.f12672f.a(iC, i5)) {
                    aVar2.c();
                    return;
                }
                if (this.f12667a.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e6) {
                        Log.w("ROOM", "Unable to copy database file.", e6);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.c();
                return;
            } catch (IOException e7) {
                Log.w("ROOM", "Unable to read database version.", e7);
                aVar2.c();
                return;
            }
        } catch (Throwable th) {
            aVar2.c();
            throw th;
        }
        aVar2.c();
        throw th;
    }

    void c(a aVar) {
        this.f12672f = aVar;
    }

    @Override // T1.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f12671e.close();
        this.f12673g = false;
    }

    @Override // T1.c
    public String getDatabaseName() {
        return this.f12671e.getDatabaseName();
    }

    @Override // T1.c
    public void setWriteAheadLoggingEnabled(boolean z4) {
        this.f12671e.setWriteAheadLoggingEnabled(z4);
    }

    @Override // T1.c
    public synchronized T1.b x0() {
        try {
            if (!this.f12673g) {
                h();
                this.f12673g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f12671e.x0();
    }
}
