package apptentive.com.android.feedback;

import ab.f;
import android.graphics.Bitmap;
import apptentive.com.android.feedback.conversation.ConversationMetaData;
import apptentive.com.android.feedback.platform.DefaultStateMachine;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import fb.d;
import fb.g;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u0003J\u001b\u0010\u0011\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\fJ\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b#\u0010 R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lapptentive/com/android/feedback/PrefetchManager;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bitmap", "", "fileName", "", "saveBitmapToFile", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "loadImageFromDisk", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "initPrefetchDirectory", "", "Ljava/net/URL;", "prefetchFromManifest", "downloadPrefetchableResources", "(Ljava/util/List;)V", "deleteOutdatedResourcesFromLocal$apptentive_feedback_release", "deleteOutdatedResourcesFromLocal", "url", "hashCodedFileName", "downloadFile$apptentive_feedback_release", "(Ljava/net/URL;Ljava/lang/String;)V", "downloadFile", "files", "getAsHashCodeNames$apptentive_feedback_release", "(Ljava/util/List;)Ljava/util/List;", "getAsHashCodeNames", "file", "getFileNameFromFilePath$apptentive_feedback_release", "(Ljava/lang/String;)Ljava/lang/String;", "getFileNameFromFilePath", "getImage", "getHashCodedFileNameFromUrl$apptentive_feedback_release", "getHashCodedFileNameFromUrl", "prefetchPath", "Ljava/lang/String;", "", "prefetchedFileURIFromDisk", "Ljava/util/List;", "getPrefetchedFileURIFromDisk$apptentive_feedback_release", "()Ljava/util/List;", "Lab/f;", "downloadExecutor", "Lab/f;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class PrefetchManager {
    private static String prefetchPath;

    @NotNull
    public static final PrefetchManager INSTANCE = new PrefetchManager();

    @NotNull
    private static final List<String> prefetchedFileURIFromDisk = new ArrayList();

    @NotNull
    private static final f downloadExecutor = f.a.c(f.b, "Prefetch", (Integer) null, 2, (Object) null);

    private PrefetchManager() {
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
            d.l(g.a.u(), "Image loaded from disk: " + prefetchFileForActiveUser.getAbsolutePath());
            return BitmapFactoryInstrumentation.decodeFile(prefetchFileForActiveUser.getAbsolutePath());
        } catch (IOException e) {
            d.d(g.a.u(), "Error loading image from disk: " + e.getMessage());
            return null;
        }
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

    public final void deleteOutdatedResourcesFromLocal$apptentive_feedback_release(@NotNull List<String> prefetchFromManifest) {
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

    public final void downloadFile$apptentive_feedback_release(@NotNull final URL url, @NotNull final String hashCodedFileName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hashCodedFileName, "hashCodedFileName");
        downloadExecutor.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.PrefetchManager$downloadFile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m44invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m44invoke() {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(url.openStream());
                    PrefetchManager prefetchManager = PrefetchManager.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(bitmapDecodeStream, "prefetchFile");
                    String string = url.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "url.toString()");
                    prefetchManager.saveBitmapToFile(bitmapDecodeStream, prefetchManager.getHashCodedFileNameFromUrl$apptentive_feedback_release(string));
                    prefetchManager.getPrefetchedFileURIFromDisk$apptentive_feedback_release().add(hashCodedFileName);
                } catch (IOException e) {
                    d.d(g.a.u(), "Error downloading file: " + e.getMessage());
                }
            }
        });
    }

    public final void downloadPrefetchableResources(@NotNull List<URL> prefetchFromManifest) {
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

    @NotNull
    public final List<String> getAsHashCodeNames$apptentive_feedback_release(@NotNull List<URL> files) {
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

    @NotNull
    public final String getFileNameFromFilePath$apptentive_feedback_release(@NotNull String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String strSubstring = file.substring(StringsKt.lastIndexOf$default(file, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    @NotNull
    public final String getHashCodedFileNameFromUrl$apptentive_feedback_release(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return String.valueOf(url.hashCode());
    }

    @Nullable
    public final Bitmap getImage(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String hashCodedFileNameFromUrl$apptentive_feedback_release = getHashCodedFileNameFromUrl$apptentive_feedback_release(url);
        List<String> list = prefetchedFileURIFromDisk;
        if (list.contains(hashCodedFileNameFromUrl$apptentive_feedback_release)) {
            d.b(g.a.u(), "Loading image from disk " + url);
            return loadImageFromDisk(hashCodedFileNameFromUrl$apptentive_feedback_release);
        }
        try {
            d.b(g.a.u(), "downloading image from URL " + url);
            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new URL(url).openStream());
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeStream, "bitmap");
            saveBitmapToFile(bitmapDecodeStream, hashCodedFileNameFromUrl$apptentive_feedback_release);
            list.add(hashCodedFileNameFromUrl$apptentive_feedback_release);
            return bitmapDecodeStream;
        } catch (IOException e) {
            d.d(g.a.u(), "Error downloading file: " + e.getMessage());
            return null;
        }
    }

    @NotNull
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
}
