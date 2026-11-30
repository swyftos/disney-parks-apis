package com.disney.cruise.disneycruise.feature.dmuster.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.DownloadModelNewRelicHandler;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.muster.DownloadModelManager;
import com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener;
import com.go.disney.disneycruise.onboard.model.RecognitionModel;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.ResponseBody;
import org.jivesoftware.smack.util.StringUtils;
import org.jivesoftware.smackx.jingle_filetransfer.element.Checksum;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: DownloadModelWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 42\u00020\u0001:\u000245B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0015H\u0002J-\u0010\"\u001a\u0004\u0018\u00010\u001f2\b\u0010#\u001a\u0004\u0018\u00010\u00152\b\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010%J.\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0002J\u001c\u0010+\u001a\u00020\u001f2\b\u0010,\u001a\u0004\u0018\u00010\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020*H\u0002J\u0018\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020*H\u0002J\u0014\u00102\u001a\u0004\u0018\u00010\u00152\b\u00103\u001a\u0004\u0018\u00010*H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u00020\u00158BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00066"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/workers/DownloadModelWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "parameters", "Landroidx/work/WorkerParameters;", "downloadModelManager", "Lcom/go/disney/disneycruise/onboard/data/muster/DownloadModelManager;", "downloadModelNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/DownloadModelNewRelicHandler;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/go/disney/disneycruise/onboard/data/muster/DownloadModelManager;Lcom/disney/cruise/disneycruise/feature/dmuster/DownloadModelNewRelicHandler;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/cache/GuestData;)V", "isLoading", "", "modelFileName", "", "getModelFileName", "()Ljava/lang/String;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldStartModelDownload", "isDownloadModelAvailable", "isMusterDrillStationEnabled", "fetchDownloadModelInfo", "", "isSameChecksum", Checksum.ELEMENT, "downloadModel", "modelUrl", Guest.ETAG, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;", "saveToFile", "byteStream", "Ljava/io/InputStream;", "filesDir", "Ljava/io/File;", "saveModelNameChecksumAndEtag", "downloadedChecksum", "dirOrFileExists", "targetFile", "moveFile", "sourcePath", "targetPath", "calculateMD5", JingleFileTransferChild.ELEMENT, "Companion", "Factory", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadModelWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadModelWorker.kt\ncom/disney/cruise/disneycruise/feature/dmuster/workers/DownloadModelWorker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
public final class DownloadModelWorker extends CoroutineWorker {
    private final DownloadModelManager downloadModelManager;
    private final DownloadModelNewRelicHandler downloadModelNewRelicHandler;
    private final GuestData guestData;
    private boolean isLoading;
    private String modelFileName;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadModelWorker(Context context, WorkerParameters parameters, DownloadModelManager downloadModelManager, DownloadModelNewRelicHandler downloadModelNewRelicHandler, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(downloadModelManager, "downloadModelManager");
        Intrinsics.checkNotNullParameter(downloadModelNewRelicHandler, "downloadModelNewRelicHandler");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.downloadModelManager = downloadModelManager;
        this.downloadModelNewRelicHandler = downloadModelNewRelicHandler;
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
        this.guestData = guestData;
        this.modelFileName = "";
    }

    private final String getModelFileName() {
        return this.modelFileName.length() == 0 ? "dmuster-v2.1.0.tflite" : this.modelFileName;
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        try {
            if (!this.isLoading && shouldStartModelDownload()) {
                this.isLoading = true;
                fetchDownloadModelInfo();
            }
            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        } catch (Exception e) {
            DLog.e("DownloadModelWorker " + e.getMessage(), new Object[0]);
            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
            Intrinsics.checkNotNullExpressionValue(resultFailure, "failure(...)");
            return resultFailure;
        }
    }

    private final boolean shouldStartModelDownload() {
        boolean zShouldDownloadModelByStatus = AppFlowControlPreferences.getInstance().shouldDownloadModelByStatus();
        if (this.guestData.isAuthenticated()) {
            return zShouldDownloadModelByStatus && isDownloadModelAvailable();
        }
        return isDownloadModelAvailable();
    }

    private final boolean isDownloadModelAvailable() {
        String assemblyDownloadModelMinVersion = this.remoteConfig.getAssemblyDownloadModelMinVersion();
        return assemblyDownloadModelMinVersion != null && assemblyDownloadModelMinVersion.length() != 0 && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getAssemblyDownloadModelMinVersion()) <= 0 && this.remoteConfig.isAssemblyDownloadModelEnabled() && isMusterDrillStationEnabled();
    }

    private final boolean isMusterDrillStationEnabled() {
        String musterDrillMinVersion = this.remoteConfig.getMusterDrillMinVersion();
        return musterDrillMinVersion != null && musterDrillMinVersion.length() != 0 && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getMusterDrillMinVersion()) <= 0 && this.remoteConfig.isMusterDrillEnabled();
    }

    private final void fetchDownloadModelInfo() {
        this.downloadModelManager.fetchDownloadModelInfo(new OnMusterDrillListener<RecognitionModel>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker.fetchDownloadModelInfo.1
            private final List<String> invalidFields = new ArrayList();

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onInternalServerError() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onNoContent() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onUnauthorized() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onSuccess(RecognitionModel response, Headers headers) {
                if (response != null) {
                    DownloadModelWorker downloadModelWorker = DownloadModelWorker.this;
                    String modelChecksum = response.getModelChecksum();
                    if (modelChecksum == null || StringsKt.isBlank(modelChecksum)) {
                        this.invalidFields.add(OnBoardMetricsAnalyticsConstants.DOWNLOAD_MODEL_CHECKSUM);
                    }
                    String modelUrl = response.getModelUrl();
                    if (modelUrl == null || StringsKt.isBlank(modelUrl)) {
                        this.invalidFields.add(OnBoardMetricsAnalyticsConstants.DOWNLOAD_MODEL_URL);
                    }
                    downloadModelWorker.downloadModelNewRelicHandler.trackMissingField(this.invalidFields);
                    if (downloadModelWorker.isSameChecksum(response.getModelChecksum())) {
                        return;
                    }
                    downloadModelWorker.downloadModel(response.getModelUrl(), response.getModelChecksum(), headers != null ? headers.get(Guest.ETAG) : null);
                }
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onFailed(String errorCode, String url) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(url, "url");
                DownloadModelWorker.this.isLoading = false;
                this.invalidFields.add(errorCode);
                this.invalidFields.add(url);
                DownloadModelWorker.this.downloadModelNewRelicHandler.trackAssemblyServiceFails(this.invalidFields);
            }
        }, AppFlowControlPreferences.getInstance().getPrefsKeyAssemblyModelEtag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSameChecksum(String checksum) {
        return Intrinsics.areEqual(checksum, AppFlowControlPreferences.getInstance().getPrefsKeyAssemblyModelChecksum());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit downloadModel(final String modelUrl, final String checksum, final String etag) {
        if (modelUrl == null) {
            return null;
        }
        this.downloadModelManager.downloadModel(modelUrl, new OnMusterDrillListener<ResponseBody>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker$downloadModel$1$1
            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onInternalServerError() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onNoContent() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onUnauthorized() {
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onSuccess(ResponseBody response, Headers headers) {
                this.this$0.isLoading = false;
                if (response != null) {
                    DownloadModelWorker downloadModelWorker = this.this$0;
                    String str = modelUrl;
                    String str2 = checksum;
                    String str3 = etag;
                    String str4 = (String) CollectionsKt.lastOrNull(StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null));
                    if (str4 == null) {
                        str4 = "";
                    }
                    downloadModelWorker.modelFileName = str4;
                    downloadModelWorker.saveToFile(response.byteStream(), downloadModelWorker.getApplicationContext().getFilesDir(), str2, str3);
                }
            }

            @Override // com.go.disney.disneycruise.onboard.data.muster.OnMusterDrillListener
            public void onFailed(String errorCode, String url) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(url, "url");
                this.this$0.isLoading = false;
                this.this$0.downloadModelNewRelicHandler.trackDownloadModelFailed(modelUrl);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveToFile(InputStream byteStream, File filesDir, String checksum, String etag) {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(filesDir, getModelFileName()));
        try {
            ByteStreamsKt.copyTo$default(byteStream, fileOutputStream, 0, 2, null);
            CloseableKt.closeFinally(fileOutputStream, null);
            saveModelNameChecksumAndEtag(checksum, etag);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003b  */
    private final void saveModelNameChecksumAndEtag(String downloadedChecksum, String etag) {
        String upperCase;
        String str;
        File file = new File(getApplicationContext().getFilesDir(), getModelFileName());
        File file2 = new File(getApplicationContext().getFilesDir(), "documents");
        String strCalculateMD5 = calculateMD5(file);
        if (strCalculateMD5 != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            upperCase = strCalculateMD5.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase == null) {
                upperCase = "";
            }
        } else {
            upperCase = "";
        }
        if (upperCase.length() == 0) {
            str = "dmuster-v2.1.0.tflite - Bundle";
        } else {
            str = getModelFileName() + " - " + StringsKt.takeLast(upperCase, 4);
        }
        if (Intrinsics.areEqual(upperCase, downloadedChecksum)) {
            if (!dirOrFileExists(file2)) {
                file2.mkdir();
            }
            AppFlowControlPreferences.getInstance().setPrefsKeyAssemblyModelName(str);
            AppFlowControlPreferences.getInstance().setPrefsKeyAssemblyModelChecksum(upperCase);
            AppFlowControlPreferences.getInstance().setPrefsKeyAssemblyModelEtag(etag);
            moveFile(file, file2);
            return;
        }
        if (dirOrFileExists(file)) {
            file.delete();
            this.downloadModelNewRelicHandler.trackInvalidChecksum(upperCase);
        }
    }

    private final boolean dirOrFileExists(File targetFile) {
        try {
            new FileInputStream(targetFile);
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    private final void moveFile(File sourcePath, File targetPath) {
        sourcePath.renameTo(new File(targetPath, getModelFileName()));
    }

    private final String calculateMD5(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(StringUtils.MD5);
            Intrinsics.checkNotNull(messageDigest);
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i > 0) {
                                messageDigest.update(bArr, 0, i);
                            } else {
                                String string = new BigInteger(1, messageDigest.digest()).toString(16);
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String str = String.format("%32s", Arrays.copyOf(new Object[]{string}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                String strReplace$default = StringsKt.replace$default(str, SafeJsonPrimitive.NULL_CHAR, '0', false, 4, (Object) null);
                                try {
                                    fileInputStream.close();
                                    return strReplace$default;
                                } catch (IOException e) {
                                    DLog.e("Exception on closing MD5 input stream", e);
                                    return strReplace$default;
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e2) {
                                DLog.e("Exception on closing MD5 input stream", e2);
                                throw th;
                            }
                        }
                    } catch (IOException e3) {
                        throw new RuntimeException("Unable to process file for MD5", e3);
                    }
                }
            } catch (FileNotFoundException e4) {
                DLog.e("Exception while getting FileInputStream", e4);
                return null;
            }
        } catch (NoSuchAlgorithmException e5) {
            DLog.e("Exception while getting digest", e5);
            return null;
        }
    }

    /* JADX INFO: compiled from: DownloadModelWorker.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/workers/DownloadModelWorker$Factory;", "Lcom/go/disney/disneycruise/factories/ListenableWorkerFactory;", "downloadModelManager", "Lcom/go/disney/disneycruise/onboard/data/muster/DownloadModelManager;", "downloadModelNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/dmuster/DownloadModelNewRelicHandler;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/muster/DownloadModelManager;Lcom/disney/cruise/disneycruise/feature/dmuster/DownloadModelNewRelicHandler;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/cache/GuestData;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroidx/work/ListenableWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements ListenableWorkerFactory {
        private final DownloadModelManager downloadModelManager;
        private final DownloadModelNewRelicHandler downloadModelNewRelicHandler;
        private final GuestData guestData;
        private final ParkAppConfiguration parkAppConfiguration;
        private final RemoteConfig remoteConfig;

        @Inject
        public Factory(DownloadModelManager downloadModelManager, DownloadModelNewRelicHandler downloadModelNewRelicHandler, RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, GuestData guestData) {
            Intrinsics.checkNotNullParameter(downloadModelManager, "downloadModelManager");
            Intrinsics.checkNotNullParameter(downloadModelNewRelicHandler, "downloadModelNewRelicHandler");
            Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
            Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
            Intrinsics.checkNotNullParameter(guestData, "guestData");
            this.downloadModelManager = downloadModelManager;
            this.downloadModelNewRelicHandler = downloadModelNewRelicHandler;
            this.remoteConfig = remoteConfig;
            this.parkAppConfiguration = parkAppConfiguration;
            this.guestData = guestData;
        }

        @Override // com.go.disney.disneycruise.factories.ListenableWorkerFactory
        public ListenableWorker create(Context appContext, WorkerParameters params) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(params, "params");
            return new DownloadModelWorker(appContext, params, this.downloadModelManager, this.downloadModelNewRelicHandler, this.remoteConfig, this.parkAppConfiguration, this.guestData);
        }
    }
}
