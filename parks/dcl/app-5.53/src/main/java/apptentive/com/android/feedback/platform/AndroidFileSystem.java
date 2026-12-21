package apptentive.com.android.feedback.platform;

import android.content.Context;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/platform/AndroidFileSystem;", "Lapptentive/com/android/feedback/platform/FileSystem;", "applicationContext", "Landroid/content/Context;", "domain", "", "(Landroid/content/Context;Ljava/lang/String;)V", "containsFile", "", "path", "getInternalDir", "Ljava/io/File;", "createIfNecessary", "hasOldConversationFile", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class AndroidFileSystem implements FileSystem {
    private final Context applicationContext;
    private final String domain;

    public AndroidFileSystem(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(str, "domain");
        this.applicationContext = context;
        this.domain = str;
    }

    @Override // apptentive.com.android.feedback.platform.FileSystem
    public File getInternalDir(String path, boolean createIfNecessary) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(this.applicationContext.getFilesDir(), this.domain + '/' + path);
        if (!file.exists() && createIfNecessary && !file.mkdirs()) {
            Log.w(LogTags.INSTANCE.getCORE(), "Unable to create internal directory: " + file);
        }
        return file;
    }

    @Override // apptentive.com.android.feedback.platform.FileSystem
    public boolean containsFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(this.applicationContext.getFilesDir(), this.domain + '/' + path);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if ((fileArrListFiles != null ? fileArrListFiles.length : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // apptentive.com.android.feedback.platform.FileSystem
    public boolean hasOldConversationFile() {
        return new File(this.applicationContext.getFilesDir(), this.domain + "/conversations/conversation.bin").exists();
    }
}
