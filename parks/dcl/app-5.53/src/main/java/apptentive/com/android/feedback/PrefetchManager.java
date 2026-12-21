package apptentive.com.android.feedback;

import android.graphics.Bitmap;
import apptentive.com.android.concurrent.ExecutorQueue;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PrefetchManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0014J\u0014\u0010\u0015\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eJ!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0000¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0011\u001a\u00020\u0006J\u0006\u0010 \u001a\u00020\fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\u0006H\u0002J\u0018\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006%"}, d2 = {"Lapptentive/com/android/feedback/PrefetchManager;", "", "()V", "downloadExecutor", "Lapptentive/com/android/concurrent/ExecutorQueue;", "prefetchPath", "", "prefetchedFileURIFromDisk", "", "getPrefetchedFileURIFromDisk$apptentive_feedback_release", "()Ljava/util/List;", "deleteOutdatedResourcesFromLocal", "", "prefetchFromManifest", "", "deleteOutdatedResourcesFromLocal$apptentive_feedback_release", "downloadFile", "url", "Ljava/net/URL;", "hashCodedFileName", "downloadFile$apptentive_feedback_release", "downloadPrefetchableResources", "getAsHashCodeNames", "files", "getAsHashCodeNames$apptentive_feedback_release", "getFileNameFromFilePath", "file", "getFileNameFromFilePath$apptentive_feedback_release", "getHashCodedFileNameFromUrl", "getHashCodedFileNameFromUrl$apptentive_feedback_release", "getImage", "Landroid/graphics/Bitmap;", "initPrefetchDirectory", "loadImageFromDisk", "fileName", "saveBitmapToFile", "bitmap", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PrefetchManager {
    private static String prefetchPath;
    public static final PrefetchManager INSTANCE = new PrefetchManager();
    private static final List<String> prefetchedFileURIFromDisk = new ArrayList();
    private static final ExecutorQueue downloadExecutor = ExecutorQueue.Companion.createConcurrentQueue$default(ExecutorQueue.Companion, "Prefetch", (Integer) null, 2, (Object) null);

    private PrefetchManager() {
    }

    public final List<String> getPrefetchedFileURIFromDisk$apptentive_feedback_release() {
        return prefetchedFileURIFromDisk;
    }

    public final void initPrefetchDirectory() {
        String path;
        ConversationMetaData activeConversation = DefaultStateMachine.INSTANCE.getConversationRoster().getActiveConversation();
        if (activeConversation == null || (path = activeConversation.getPath()) == null) {
            return;
        }
        prefetchPath = path;
        File prefetchDirForActiveUser = FileStorageUtil.INSTANCE.getPrefetchDirForActiveUser(path);
        if (prefetchDirForActiveUser.isDirectory()) {
            File[] fileArrListFiles = prefetchDirForActiveUser.listFiles();
            if (fileArrListFiles == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    prefetchedFileURIFromDisk.add(file.getPath());
                }
            }
        }
    }

    public final void downloadPrefetchableResources(List<URL> prefetchFromManifest) {
        Intrinsics.checkNotNullParameter(prefetchFromManifest, "prefetchFromManifest");
        deleteOutdatedResourcesFromLocal$apptentive_feedback_release(getAsHashCodeNames$apptentive_feedback_release(prefetchFromManifest));
        for (URL url : prefetchFromManifest) {
            String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "file.toString()");
            String hashCodedFileNameFromUrl$apptentive_feedback_release = getHashCodedFileNameFromUrl$apptentive_feedback_release(string);
            List<String> list = prefetchedFileURIFromDisk;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(INSTANCE.getFileNameFromFilePath$apptentive_feedback_release((String) it.next()));
            }
            if (!arrayList.contains(hashCodedFileNameFromUrl$apptentive_feedback_release)) {
                downloadFile$apptentive_feedback_release(url, hashCodedFileNameFromUrl$apptentive_feedback_release);
            }
        }
    }

    public final void deleteOutdatedResourcesFromLocal$apptentive_feedback_release(List<String> prefetchFromManifest) {
        Intrinsics.checkNotNullParameter(prefetchFromManifest, "prefetchFromManifest");
        Iterator<String> it = prefetchedFileURIFromDisk.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!prefetchFromManifest.contains(getFileNameFromFilePath$apptentive_feedback_release(next))) {
                FileUtil.INSTANCE.deleteFile(next);
                it.remove();
            }
        }
    }

    public final void downloadFile$apptentive_feedback_release(final URL url, final String hashCodedFileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hashCodedFileName, "hashCodedFileName");
        downloadExecutor.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.PrefetchManager$downloadFile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m40invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m40invoke() {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(url.openStream());
                    PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(bitmapDecodeStream, "prefetchFile");
                    String string = url.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "url.toString()");
                    prefetchManager.saveBitmapToFile(bitmapDecodeStream, prefetchManager.getHashCodedFileNameFromUrl$apptentive_feedback_release(string));
                    prefetchManager.getPrefetchedFileURIFromDisk$apptentive_feedback_release().add(hashCodedFileName);
                } catch (IOException e) {
                    Log.e(LogTags.INSTANCE.getPREFETCH_RESOURCES(), "Error downloading file: " + e.getMessage());
                }
            }
        });
    }

    public final List<String> getAsHashCodeNames$apptentive_feedback_release(List<URL> files) {
        Intrinsics.checkNotNullParameter(files, "files");
        List<URL> list = files;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (URL url : list) {
            PrefetchManager prefetchManager = INSTANCE;
            String string = url.toString();
            Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
            arrayList.add(prefetchManager.getHashCodedFileNameFromUrl$apptentive_feedback_release(string));
        }
        return arrayList;
    }

    public final String getFileNameFromFilePath$apptentive_feedback_release(String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String strSubstring = file.substring(StringsKt.lastIndexOf$default(file, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveBitmapToFile(Bitmap bitmap, String fileName) throws IOException {
        FileStorageUtil fileStorageUtil = FileStorageUtil.INSTANCE;
        String str = prefetchPath;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("prefetchPath");
            str = null;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(fileStorageUtil.getPrefetchFileForActiveUser(str, fileName));
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    public final Bitmap getImage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String hashCodedFileNameFromUrl$apptentive_feedback_release = getHashCodedFileNameFromUrl$apptentive_feedback_release(url);
        List<String> list = prefetchedFileURIFromDisk;
        if (list.contains(hashCodedFileNameFromUrl$apptentive_feedback_release)) {
            Log.d(LogTags.INSTANCE.getPREFETCH_RESOURCES(), "Loading image from disk " + url);
            return loadImageFromDisk(hashCodedFileNameFromUrl$apptentive_feedback_release);
        }
        try {
            Log.d(LogTags.INSTANCE.getPREFETCH_RESOURCES(), "downloading image from URL " + url);
            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new URL(url).openStream());
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeStream, "bitmap");
            saveBitmapToFile(bitmapDecodeStream, hashCodedFileNameFromUrl$apptentive_feedback_release);
            list.add(hashCodedFileNameFromUrl$apptentive_feedback_release);
            return bitmapDecodeStream;
        } catch (IOException e) {
            Log.e(LogTags.INSTANCE.getPREFETCH_RESOURCES(), "Error downloading file: " + e.getMessage());
            return null;
        }
    }

    private final Bitmap loadImageFromDisk(String fileName) {
        try {
            FileStorageUtil fileStorageUtil = FileStorageUtil.INSTANCE;
            String str = prefetchPath;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("prefetchPath");
                str = null;
            }
            File prefetchFileForActiveUser = fileStorageUtil.getPrefetchFileForActiveUser(str, fileName);
            Log.v(LogTags.INSTANCE.getPREFETCH_RESOURCES(), "Image loaded from disk: " + prefetchFileForActiveUser.getAbsolutePath());
            return BitmapFactoryInstrumentation.decodeFile(prefetchFileForActiveUser.getAbsolutePath());
        } catch (IOException e) {
            Log.e(LogTags.INSTANCE.getPREFETCH_RESOURCES(), "Error loading image from disk: " + e.getMessage());
            return null;
        }
    }

    public final String getHashCodedFileNameFromUrl$apptentive_feedback_release(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return String.valueOf(url.hashCode());
    }
}
