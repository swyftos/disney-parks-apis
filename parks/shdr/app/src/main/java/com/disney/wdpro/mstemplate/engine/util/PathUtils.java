package com.disney.wdpro.mstemplate.engine.util;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import java.io.File;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\u0016\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001cJ\u0018\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0010\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010*\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010+\u001a\u0004\u0018\u00010\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0003\u001a\u0004\b-\u0010\u000f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/PathUtils;", "", "<init>", "()V", "ASSET_DOWNLOAD_DIRECTORY", "", "ASSET_DOWNLOAD_DIRECTORY_COMPILE", "CRASH_LOG_DIRECTORY", "COMPILE_CACHE", "VIDEO_CONVERT_DIRECTORY", "ASSET_DOWNLOAD_TEMPLATE", "getFolderDirPath", "dstDirPathToCreate", "rootDir", "getRootDir", "()Ljava/lang/String;", "getFileName", "filename", "videoConvertDir", "getVideoConvertDir", "getVideoConvertFilePath", "fileName", "getVideoSavePath", "videoName", "getVideoSavePathNewQ", "getCoverEditPath", "templateId", "timestampUs", "", "getCoverEditDir", "getCompileVideoFrameIntervalMkdirs", "getCompileVideoFrameIntervalSecPath", "frameIntervalSec", "scanInnerFile", "", "originalSavePath", "callBack", "Lcom/disney/wdpro/mstemplate/engine/util/PathUtils$OnScanCallBack;", "getVideoSaveName", "getCompileCache", "getTemplateDir", "getTemplateSaveDir", "getTestTemplate", "logDir", "getLogDir$annotations", "getLogDir", "OnScanCallBack", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PathUtils {
    private static final String ASSET_DOWNLOAD_DIRECTORY_COMPILE = "Compile";
    private static final String COMPILE_CACHE = "CompileCache";
    private static final String CRASH_LOG_DIRECTORY = "Log";
    private static final String VIDEO_CONVERT_DIRECTORY = "VideoConvert";
    public static final PathUtils INSTANCE = new PathUtils();
    private static final String ASSET_DOWNLOAD_DIRECTORY = "Asset";
    private static String ASSET_DOWNLOAD_TEMPLATE = ASSET_DOWNLOAD_DIRECTORY + File.separator + "Template";

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/PathUtils$OnScanCallBack;", "", "onSuccess", "", "filePath", "", "onFail", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnScanCallBack {
        void onFail();

        void onSuccess(String filePath);
    }

    private PathUtils() {
    }

    public static final String getFileName(String filename) {
        if (filename == null || filename.length() == 0) {
            return filename;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) filename, '.', 0, false, 6, (Object) null);
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) filename, '/', 0, false, 6, (Object) null);
        if (iIndexOf$default <= -1) {
            return filename;
        }
        String strSubstring = filename.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String getLogDir() {
        return INSTANCE.getFolderDirPath(CRASH_LOG_DIRECTORY);
    }

    public static /* synthetic */ void getLogDir$annotations() {
    }

    private final String getRootDir() {
        File externalFilesDir = VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return externalFilesDir.getAbsolutePath();
        }
        return null;
    }

    public static final String getVideoConvertFilePath(String fileName) {
        return INSTANCE.getVideoConvertDir() + File.separator + "glimmer_" + System.currentTimeMillis() + BridgeUtil.UNDERLINE_STR + fileName;
    }

    public final String getCompileCache(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        File file = new File(new File(VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null), COMPILE_CACHE), templateId);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final String getCompileVideoFrameIntervalMkdirs(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        File file = new File(new File(VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null), "FrameInterval"), templateId);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }

    public final String getCompileVideoFrameIntervalSecPath(String templateId, long frameIntervalSec) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        File file = new File(new File(VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null), "FrameInterval"), templateId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator + templateId + BridgeUtil.UNDERLINE_STR + frameIntervalSec + FacialPassConstants.PICTURE_FORMAT;
    }

    public final String getCoverEditDir(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        File file = new File(new File(VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null), "CoverEdit"), templateId);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final String getCoverEditPath(String templateId, long timestampUs) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        File file = new File(new File(VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null), "CoverEdit"), templateId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator + templateId + BridgeUtil.UNDERLINE_STR + timestampUs + ".png";
    }

    public final String getFolderDirPath(String dstDirPathToCreate) {
        Intrinsics.checkNotNullParameter(dstDirPathToCreate, "dstDirPathToCreate");
        String rootDir = getRootDir();
        if (TextUtils.isEmpty(rootDir)) {
            return null;
        }
        File file = new File(rootDir, dstDirPathToCreate);
        if (file.exists() || file.mkdirs()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public final String getTemplateDir() {
        return getFolderDirPath(ASSET_DOWNLOAD_TEMPLATE);
    }

    public final String getTemplateSaveDir(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return getFolderDirPath(ASSET_DOWNLOAD_TEMPLATE) + File.separator + templateId;
    }

    public final String getTestTemplate() {
        File file = new File(VideoTemplateContext.INSTANCE.getInstance().getContext().getExternalFilesDir(null), "TestTemplate");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final String getVideoConvertDir() {
        return getFolderDirPath(VIDEO_CONVERT_DIRECTORY);
    }

    public final String getVideoSaveName(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return "glimmer_" + templateId + BridgeUtil.UNDERLINE_STR + System.currentTimeMillis() + BridgeUtil.UNDERLINE_STR + ".mp4";
    }

    public final String getVideoSavePath(String videoName) {
        Intrinsics.checkNotNullParameter(videoName, "videoName");
        if (TextUtils.isEmpty(videoName)) {
            return null;
        }
        String folderDirPath = getFolderDirPath(ASSET_DOWNLOAD_DIRECTORY_COMPILE);
        if (TextUtils.isEmpty(folderDirPath)) {
            return null;
        }
        File file = new File(folderDirPath, videoName);
        if (file.exists()) {
            file.delete();
        }
        return file.getAbsolutePath();
    }

    public final String getVideoSavePathNewQ(String videoName) {
        Intrinsics.checkNotNullParameter(videoName, "videoName");
        return getVideoSavePath(videoName);
    }

    public final void scanInnerFile(String originalSavePath, OnScanCallBack callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", "video_" + System.currentTimeMillis() + ".mp4");
        contentValues.put("mime_type", "video/mp4");
        contentValues.put("relative_path", Environment.DIRECTORY_MOVIES + "/GlimmerApp");
        VideoTemplateContext.Companion companion = VideoTemplateContext.INSTANCE;
        Uri uriInsert = companion.getInstance().getContext().getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            callBack.onFail();
            return;
        }
        try {
            OutputStream outputStreamOpenOutputStream = companion.getInstance().getContext().getContentResolver().openOutputStream(uriInsert);
            try {
                Files.copy(Paths.get(originalSavePath, new String[0]), outputStreamOpenOutputStream);
                callBack.onSuccess(originalSavePath);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            callBack.onFail();
        }
    }
}
