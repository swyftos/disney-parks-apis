package com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository;

import android.content.Intent;
import android.graphics.Bitmap;
import com.disney.wdpro.photopasscommons.ext.m;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\n¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "", "Ljava/io/File;", "fileCache", "", "fileType", "fileName", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "saveFile", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopasscommons/ext/m;", "Landroid/graphics/Bitmap;", "image", "getFileFromImage", "(Landroid/graphics/Bitmap;)Lcom/disney/wdpro/photopasscommons/ext/m;", "fileToShare", "contentText", "Landroid/content/Intent;", "getShareIntentFromFile", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FileManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ m getShareIntentFromFile$default(FileManager fileManager, File file, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShareIntentFromFile");
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        return fileManager.getShareIntentFromFile(file, str, str2);
    }

    @NotNull
    m<File> getFileFromImage(@NotNull Bitmap image);

    @NotNull
    m<Intent> getShareIntentFromFile(@NotNull File fileToShare, @NotNull String fileType, @NotNull String contentText);

    @NotNull
    m<Boolean> saveFile(@NotNull File fileCache, @NotNull String fileType, @NotNull String fileName);
}
