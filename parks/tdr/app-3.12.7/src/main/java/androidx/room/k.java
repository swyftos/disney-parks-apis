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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class k implements S1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f22021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S1.c f22023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f22024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22025g;

    k(Context context, String str, File file, int i10, S1.c cVar) {
        this.f22019a = context;
        this.f22020b = str;
        this.f22021c = file;
        this.f22022d = i10;
        this.f22023e = cVar;
    }

    private void a(File file) throws IOException {
        ReadableByteChannel channel;
        if (this.f22020b != null) {
            channel = Channels.newChannel(this.f22019a.getAssets().open(this.f22020b));
        } else {
            if (this.f22021c == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.f22021c).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f22019a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        Q1.d.a(channel, new FileOutputStream(fileCreateTempFile).getChannel());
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
        File databasePath = this.f22019a.getDatabasePath(databaseName);
        a aVar = this.f22024f;
        Q1.a aVar2 = new Q1.a(databaseName, this.f22019a.getFilesDir(), aVar == null || aVar.f21923j);
        try {
            aVar2.b();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                    aVar2.c();
                    return;
                } catch (IOException e10) {
                    throw new RuntimeException("Unable to copy database file.", e10);
                }
            }
            if (this.f22024f == null) {
                aVar2.c();
                return;
            }
            try {
                int iC = Q1.c.c(databasePath);
                int i10 = this.f22022d;
                if (iC == i10) {
                    aVar2.c();
                    return;
                }
                if (this.f22024f.a(iC, i10)) {
                    aVar2.c();
                    return;
                }
                if (this.f22019a.deleteDatabase(databaseName)) {
                    try {
                        a(databasePath);
                    } catch (IOException e11) {
                        Log.w("ROOM", "Unable to copy database file.", e11);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar2.c();
                return;
            } catch (IOException e12) {
                Log.w("ROOM", "Unable to read database version.", e12);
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

    @Override // S1.c
    public synchronized S1.b B0() {
        try {
            if (!this.f22025g) {
                h();
                this.f22025g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f22023e.B0();
    }

    void c(a aVar) {
        this.f22024f = aVar;
    }

    @Override // S1.c, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f22023e.close();
        this.f22025g = false;
    }

    @Override // S1.c
    public String getDatabaseName() {
        return this.f22023e.getDatabaseName();
    }

    @Override // S1.c
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f22023e.setWriteAheadLoggingEnabled(z10);
    }
}
