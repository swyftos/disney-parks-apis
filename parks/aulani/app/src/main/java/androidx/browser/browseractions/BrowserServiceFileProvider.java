package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.FileProvider;
import androidx.core.util.AtomicFile;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {
    private static final String AUTHORITY_SUFFIX = ".image_provider";
    private static final String CLIP_DATA_LABEL = "image_provider_uris";
    private static final String CONTENT_SCHEME = "content";
    private static final String FILE_EXTENSION = ".png";
    private static final String FILE_SUB_DIR = "image_provider";
    private static final String FILE_SUB_DIR_NAME = "image_provider_images/";
    private static final String LAST_CLEANUP_TIME_KEY = "last_cleanup_time";
    private static final String TAG = "BrowserServiceFP";
    static Object sFileCleanupLock;

    private static class FileCleanupTask extends AsyncTask<Void, Void, Void> {
        private static final long CLEANUP_REQUIRED_TIME_SPAN = 0;
        private static final long DELETION_FAILED_REATTEMPT_DURATION = 0;
        private static final long IMAGE_RETENTION_DURATION = 0;
        private final Context mAppContext;

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] r1) {
            return doInBackground2(r1);
        }

        static {
            IMAGE_RETENTION_DURATION = TimeUnit.DAYS.toMillis(7);
            CLEANUP_REQUIRED_TIME_SPAN = TimeUnit.DAYS.toMillis(7);
            DELETION_FAILED_REATTEMPT_DURATION = TimeUnit.DAYS.toMillis(1);
        }

        FileCleanupTask(Context r1) {
            this.mAppContext = r1.getApplicationContext();
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(Void... r12) {
            SharedPreferences r13 = this.mAppContext.getSharedPreferences(this.mAppContext.getPackageName() + BrowserServiceFileProvider.AUTHORITY_SUFFIX, 0);
            if (shouldCleanUp(r13) == true) goto L5;
            return null;
        L5:
            Object r0 = BrowserServiceFileProvider.sFileCleanupLock;
            monitor-enter(r0);
            File r3 = new File(this.mAppContext.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);     // Catch: Throwable -> L28
            if (r3.exists() == true) goto L11;
            monitor-exit(r0);     // Catch: Throwable -> L28
            return null;
        L11:
            File[] r11 = r3.listFiles();     // Catch: Throwable -> L28
            long r4 = System.currentTimeMillis() - IMAGE_RETENTION_DURATION;     // Catch: Throwable -> L28
            int r5 = r11.length;     // Catch: Throwable -> L28
            boolean r6 = true;
            int r7 = 0;
        L12:
            if (r7 >= r5) goto L22;
            File r8 = r11[r7];     // Catch: Throwable -> L28
            if (isImageFile(r8) == true) goto L17;
        L21:
            r7 = r7 + 1;     // Catch: Throwable -> L28
            goto L12
        L17:
            if (r8.lastModified() >= r4) goto L21;
            if (r8.delete() == true) goto L21;
            Log.e(BrowserServiceFileProvider.TAG, "Fail to delete image: " + r8.getAbsoluteFile());     // Catch: Throwable -> L28
            r6 = false;
            goto L21
        L22:
            if (r6 == false) goto L24;
            long r9 = System.currentTimeMillis();     // Catch: Throwable -> L28
        L25:
            SharedPreferences.Editor r14 = r13.edit();     // Catch: Throwable -> L28
            r14.putLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, r9);     // Catch: Throwable -> L28
            r14.apply();     // Catch: Throwable -> L28
            monitor-exit(r0);     // Catch: Throwable -> L28
            return null;
        L24:
            r9 = (System.currentTimeMillis() - CLEANUP_REQUIRED_TIME_SPAN) + DELETION_FAILED_REATTEMPT_DURATION;     // Catch: Throwable -> L28
        L28:
            th = move-exception;
            throw th;
        }

        private static boolean isImageFile(File r1) {
            return r1.getName().endsWith("..png");
        }

        private static boolean shouldCleanUp(SharedPreferences r6) {
            long r0 = r6.getLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, System.currentTimeMillis());
            if (System.currentTimeMillis() <= (r0 + CLEANUP_REQUIRED_TIME_SPAN)) goto L6;
            return true;
        L6:
            return false;
        }
    }

    private static class FileSaveTask extends AsyncTask<String, Void, Void> {
        private final Context mAppContext;
        private final Bitmap mBitmap;
        private final Uri mFileUri;
        private final String mFilename;
        private final ResolvableFuture<Uri> mResultFuture;

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(String[] r1) {
            return doInBackground2(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Void r1) {
            onPostExecute2(r1);
        }

        FileSaveTask(Context r1, String r2, Bitmap r3, Uri r4, ResolvableFuture<Uri> r5) {
            this.mAppContext = r1.getApplicationContext();
            this.mFilename = r2;
            this.mBitmap = r3;
            this.mFileUri = r4;
            this.mResultFuture = r5;
        }

        /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
        protected Void doInBackground2(String... r1) {
            saveFileIfNeededBlocking();
            return null;
        }

        /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
        protected void onPostExecute2(Void r2) {
            new FileCleanupTask(this.mAppContext).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }

        private void saveFileIfNeededBlocking() {
            File r0 = new File(this.mAppContext.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);
            Object r1 = BrowserServiceFileProvider.sFileCleanupLock;
            monitor-enter(r1);
        L18:
            th = move-exception;
            throw th;
        L5:
            if (r0.exists() == false) goto L7;
        L11:
            File r2 = new File(r0, this.mFilename + BrowserServiceFileProvider.FILE_EXTENSION);     // Catch: Throwable -> L18
            if (r2.exists() == false) goto L14;
            this.mResultFuture.set(this.mFileUri);     // Catch: Throwable -> L18
        L15:
            r2.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L18
            monitor-exit(r1);     // Catch: Throwable -> L18
            return;
        L14:
            saveFileBlocking(r2);     // Catch: Throwable -> L18
            goto L15
        L7:
            if (r0.mkdir() == true) goto L11;
            this.mResultFuture.setException(new IOException("Could not create file directory."));     // Catch: Throwable -> L18
            monitor-exit(r1);     // Catch: Throwable -> L18
        }

        private void saveFileBlocking(File r5) {
            AtomicFile r0 = new AtomicFile(r5);
            FileOutputStream r6 = r0.startWrite();     // Catch: IOException -> L8
            this.mBitmap.compress(Bitmap.CompressFormat.PNG, 100, r6);     // Catch: IOException -> L6
            r6.close();     // Catch: IOException -> L6
            r0.finishWrite(r6);     // Catch: IOException -> L6
            this.mResultFuture.set(this.mFileUri);     // Catch: IOException -> L6
            return;
        L6:
            e = e;
        L10:
            r0.failWrite(r6);
            this.mResultFuture.setException(e);
            return;
        L8:
            e = e;
            r6 = null;
            goto L10
        }
    }

    public BrowserServiceFileProvider() {
    }

    static {
        sFileCleanupLock = new Object();
    }

    public static ResolvableFuture<Uri> saveBitmap(Context r6, Bitmap r7, String r8, int r9) {
        String r2 = r8 + "_" + Integer.toString(r9);
        Uri r4 = generateUri(r6, r2);
        ResolvableFuture<Uri> r5 = ResolvableFuture.create();
        new FileSaveTask(r6, r2, r7, r4, r5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return r5;
    }

    private static Uri generateUri(Context r2, String r3) {
        return new Uri.Builder().scheme(CONTENT_SCHEME).authority(r2.getPackageName() + AUTHORITY_SUFFIX).path(FILE_SUB_DIR_NAME + r3 + FILE_EXTENSION).build();
    }

    public static void grantReadPermission(Intent r3, List<Uri> r4, Context r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() == 0) goto L14;
        ContentResolver r6 = r5.getContentResolver();
        int r0 = 1;
        r3.addFlags(1);
        ClipData r7 = ClipData.newUri(r6, CLIP_DATA_LABEL, r4.get(0));
    L8:
        if (r0 >= r4.size()) goto L10;
        r7.addItem(new ClipData.Item(r4.get(r0)));
        r0 = r0 + 1;
        goto L8
    L10:
        r3.setClipData(r7);
        return;
    }

    public static ListenableFuture<Bitmap> loadBitmap(final ContentResolver r3, final Uri r4) {
        final ResolvableFuture r0 = ResolvableFuture.create();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new AnonymousClass1(r3, r4, r0));
        return r0;
    }
}
