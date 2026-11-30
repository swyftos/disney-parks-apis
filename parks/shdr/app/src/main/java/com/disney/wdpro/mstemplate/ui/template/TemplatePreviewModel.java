package com.disney.wdpro.mstemplate.ui.template;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.mstemplate.base.BaseViewModel;
import com.disney.wdpro.mstemplate.bean.Template;
import com.disney.wdpro.mstemplate.engine.util.PathUtils;
import com.disney.wdpro.mstemplate.listener.DownloadTemplateListener;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.disney.wdpro.mstemplate.utils.ZipExt;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J*\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u0010J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/template/TemplatePreviewModel;", "Lcom/disney/wdpro/mstemplate/base/BaseViewModel;", "<init>", "()V", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "Lkotlin/Lazy;", "listener", "Lcom/disney/wdpro/mstemplate/listener/DownloadTemplateListener;", "setListener", "", HarmonyAnalyticsValue.CTA_SHARE_DOWNLOAD, "packageId", "", "url", "isTemplate", "", "filePath", "fileName", "Lcom/disney/wdpro/mstemplate/listener/DownloadListener;", "checkTemplateUpdate", "template", "Lcom/disney/wdpro/mstemplate/bean/Template;", "getVideoPath", "templateId", "getInfoPath", "getFilePath", "postfix", "getTemplatePath", "Ljava/io/File;", "onDestroy", "owner", "Landroidx/lifecycle/LifecycleOwner;", "DownloadListener", "Companion", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplatePreviewModel extends BaseViewModel {
    private static final String INFO_POSTFIX = ".json";
    private static final String TEMPLATE_POSTFIX = ".template";
    private static final String VIDEO_POSTFIX = ".mp4";

    /* JADX INFO: renamed from: httpClient$delegate, reason: from kotlin metadata */
    private final Lazy httpClient = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return TemplatePreviewModel.httpClient_delegate$lambda$0();
        }
    });
    private DownloadTemplateListener listener;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/template/TemplatePreviewModel$DownloadListener;", "Lcom/disney/wdpro/mstemplate/listener/DownloadListener;", "listener", "Lcom/disney/wdpro/mstemplate/listener/DownloadTemplateListener;", "mFileName", "", "mIsTemplate", "", "<init>", "(Lcom/disney/wdpro/mstemplate/listener/DownloadTemplateListener;Ljava/lang/String;Z)V", "onError", "", "onFinish", "file", "Ljava/io/File;", "onStart", "contentLength", "", "onProgress", NotificationCompat.CATEGORY_PROGRESS, "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DownloadListener implements com.disney.wdpro.mstemplate.listener.DownloadListener {
        private final DownloadTemplateListener listener;
        private final String mFileName;
        private final boolean mIsTemplate;

        public DownloadListener(DownloadTemplateListener downloadTemplateListener, String mFileName, boolean z) {
            Intrinsics.checkNotNullParameter(mFileName, "mFileName");
            this.listener = downloadTemplateListener;
            this.mFileName = mFileName;
            this.mIsTemplate = z;
        }

        @Override // com.disney.wdpro.mstemplate.listener.DownloadListener
        public void onError() {
            FileExt.delete(PathUtils.INSTANCE.getTemplateDir() + File.separator + this.mFileName);
        }

        @Override // com.disney.wdpro.mstemplate.listener.DownloadListener
        public void onFinish(final File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            final String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
            if (StringsKt.endsWith$default(absolutePath, ".zip", false, 2, (Object) null)) {
                ThreadUtils.getIoPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewModel$DownloadListener$onFinish$1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        String absolutePath2;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            File parentFile = file.getParentFile();
                            if (parentFile != null && (absolutePath2 = parentFile.getAbsolutePath()) != null) {
                                final List<File> listUnzipFile = ZipExt.INSTANCE.unzipFile(file, new File(absolutePath2));
                                if (listUnzipFile != null) {
                                    try {
                                        if (!listUnzipFile.isEmpty()) {
                                            for (File file2 : listUnzipFile) {
                                                String name = file2.getName();
                                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                                if (StringsKt.endsWith$default(name, ".webp", false, 2, (Object) null)) {
                                                    FileExt.INSTANCE.delete(file2);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        ExceptionHandler.normal(e);
                                    }
                                }
                                FileExt.delete(absolutePath);
                                final TemplatePreviewModel.DownloadListener downloadListener = this;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewModel$DownloadListener$onFinish$1$run$1
                                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NBSRunnableInstrumentation.preRunMethod(this);
                                        List<File> list = listUnzipFile;
                                        if (list == null || list.isEmpty()) {
                                            downloadListener.onError();
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        }
                                        Iterator<File> it = listUnzipFile.iterator();
                                        String str = "";
                                        String str2 = "";
                                        while (it.hasNext()) {
                                            String absolutePath3 = it.next().getAbsolutePath();
                                            Intrinsics.checkNotNull(absolutePath3);
                                            if (StringsKt.endsWith$default(absolutePath3, ".template", false, 2, (Object) null)) {
                                                str = absolutePath3;
                                            }
                                            if (StringsKt.endsWith$default(absolutePath3, ".lic", false, 2, (Object) null)) {
                                                str2 = absolutePath3;
                                            }
                                        }
                                        DownloadTemplateListener downloadTemplateListener = downloadListener.listener;
                                        if (downloadTemplateListener != null) {
                                            downloadTemplateListener.onDownloadTemplateSuccess(str, str2, downloadListener.mIsTemplate);
                                        }
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                });
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            this.onError();
                        }
                    }
                });
                return;
            }
            DownloadTemplateListener downloadTemplateListener = this.listener;
            if (downloadTemplateListener != null) {
                downloadTemplateListener.onDownloadTemplateSuccess(absolutePath, "", this.mIsTemplate);
            }
        }

        @Override // com.disney.wdpro.mstemplate.listener.DownloadListener
        public void onProgress(long progress) {
        }

        @Override // com.disney.wdpro.mstemplate.listener.DownloadListener
        public void onStart(long contentLength) {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.template.TemplatePreviewModel$download$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.template.TemplatePreviewModel$download$1", f = "TemplatePreviewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $filePath;
        final /* synthetic */ com.disney.wdpro.mstemplate.listener.DownloadListener $listener;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TemplatePreviewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, com.disney.wdpro.mstemplate.listener.DownloadListener downloadListener, TemplatePreviewModel templatePreviewModel, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.$url = str;
            this.$listener = downloadListener;
            this.this$0 = templatePreviewModel;
            this.$filePath = str2;
            this.$fileName = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$url, this.$listener, this.this$0, this.$filePath, this.$fileName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:72:0x00df  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            com.disney.wdpro.mstemplate.listener.DownloadListener downloadListener;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Request requestBuild = new Request.Builder().url(this.$url).build();
            com.disney.wdpro.mstemplate.listener.DownloadListener downloadListener2 = this.$listener;
            long j = 0;
            if (downloadListener2 != null) {
                downloadListener2.onStart(0L);
            }
            try {
                Response responseExecute = this.this$0.getHttpClient().newCall(requestBuild).execute();
                com.disney.wdpro.mstemplate.listener.DownloadListener downloadListener3 = this.$listener;
                String str = this.$filePath;
                String str2 = this.$fileName;
                try {
                    if (!responseExecute.isSuccessful()) {
                        if (downloadListener3 != null) {
                            downloadListener3.onError();
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(responseExecute, null);
                        return unit;
                    }
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null) {
                        if (downloadListener3 != null) {
                            downloadListener3.onError();
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(responseExecute, null);
                        return unit2;
                    }
                    long jContentLength = responseBodyBody.contentLength();
                    if (downloadListener3 != null) {
                        downloadListener3.onStart(jContentLength);
                    }
                    File file = new File(str);
                    if (!file.exists() && !file.mkdirs()) {
                        if (downloadListener3 != null) {
                            downloadListener3.onError();
                        }
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(responseExecute, null);
                        return unit3;
                    }
                    File file2 = new File(file, str2);
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = inputStreamByteStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                j += (long) i;
                                if (downloadListener3 != null) {
                                    downloadListener3.onProgress(j);
                                }
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                    CloseableKt.closeFinally(inputStreamByteStream, th);
                                    throw th;
                                }
                            }
                            fileOutputStream.flush();
                            Unit unit4 = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            CloseableKt.closeFinally(inputStreamByteStream, null);
                            if (downloadListener3 != null) {
                                downloadListener3.onFinish(file2);
                            }
                            CloseableKt.closeFinally(responseExecute, null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(responseExecute, th5);
                        throw th6;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                downloadListener = this.$listener;
                if (downloadListener != null) {
                    downloadListener.onError();
                }
            }
            e.printStackTrace();
            downloadListener = this.$listener;
            if (downloadListener != null) {
                downloadListener.onError();
            }
            return Unit.INSTANCE;
        }
    }

    private final String getFilePath(String templateId, String postfix) {
        List<File> listListFilesInDir$default;
        if (TextUtils.isEmpty(postfix)) {
            return null;
        }
        String str = PathUtils.INSTANCE.getTemplateDir() + "/" + templateId;
        FileExt fileExt = FileExt.INSTANCE;
        if (fileExt.isDir(str) && (listListFilesInDir$default = FileExt.listFilesInDir$default(fileExt, str, null, 2, null)) != null && !listListFilesInDir$default.isEmpty()) {
            for (File file : listListFilesInDir$default) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.endsWith$default(lowerCase, postfix, false, 2, (Object) null)) {
                    return file.getAbsolutePath();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getHttpClient() {
        return (OkHttpClient) this.httpClient.getValue();
    }

    private final File getTemplatePath(String templateId) {
        List<File> listListFilesInDir$default;
        String str = PathUtils.INSTANCE.getTemplateDir() + File.separator + templateId;
        FileExt fileExt = FileExt.INSTANCE;
        if (fileExt.isDir(str) && (listListFilesInDir$default = FileExt.listFilesInDir$default(fileExt, str, null, 2, null)) != null && !listListFilesInDir$default.isEmpty()) {
            for (File file : listListFilesInDir$default) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, TEMPLATE_POSTFIX, false, 2, (Object) null)) {
                    return file;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient httpClient_delegate$lambda$0() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builder.connectTimeout(15L, timeUnit).readTimeout(30L, timeUnit);
        return timeout == null ? timeout.build() : NBSOkHttp3Instrumentation.builderInit(timeout);
    }

    public final boolean checkTemplateUpdate(Template template) {
        List listEmptyList;
        DownloadTemplateListener downloadTemplateListener;
        String id;
        String packageUrl;
        Intrinsics.checkNotNullParameter(template, "template");
        if (template.getId() == null) {
            return false;
        }
        String id2 = template.getId();
        if (id2 == null) {
            id2 = "";
        }
        File templatePath = getTemplatePath(id2);
        if (templatePath != null) {
            try {
                String name = templatePath.getName();
                Intrinsics.checkNotNull(name);
                List listSplit = new Regex("\\.").split(name, 0);
                if (!listSplit.isEmpty()) {
                    ListIterator listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            listEmptyList = CollectionsKt.emptyList();
                            break;
                        }
                        if (((String) listIterator.previous()).length() != 0) {
                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                if ((strArr.length == 3 && Integer.parseInt(strArr[1]) >= template.getVersion()) || (strArr.length == 2 && template.getVersion() <= 1)) {
                    String id3 = template.getId();
                    if (id3 != null && (downloadTemplateListener = this.listener) != null) {
                        String absolutePath = templatePath.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        downloadTemplateListener.onDownloadTemplateSuccess(absolutePath, getFilePath(id3, ".lic"), true);
                    }
                    return false;
                }
                FileExt.INSTANCE.deleteFilesInDir(templatePath.getParentFile());
                id = template.getId();
                if (id != null && (packageUrl = template.getPackageUrl()) != null) {
                    download(id, packageUrl, true);
                }
            } catch (Exception e) {
                ExceptionHandler.normal(e);
            }
        } else {
            id = template.getId();
            if (id != null) {
                download(id, packageUrl, true);
            }
        }
        return true;
    }

    public final void download(String url, String filePath, String fileName, com.disney.wdpro.mstemplate.listener.DownloadListener listener) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (url != null && !StringsKt.isBlank(url)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(url, listener, this, filePath, fileName, null), 2, null);
        } else if (listener != null) {
            listener.onError();
        }
    }

    public final void download(String packageId, String url, boolean isTemplate) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(url, "url");
        String str = PathUtils.INSTANCE.getTemplateDir() + File.separator + packageId;
        DownloadListener downloadListener = new DownloadListener(this.listener, packageId, isTemplate);
        if (TextUtils.isEmpty(url)) {
            return;
        }
        download(url, str, StringsKt.substringAfterLast$default(url, "/", (String) null, 2, (Object) null), downloadListener);
    }

    public final String getInfoPath(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return getFilePath(templateId, INFO_POSTFIX);
    }

    public final String getVideoPath(String templateId) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        return getFilePath(templateId, VIDEO_POSTFIX);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        this.listener = null;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final void setListener(DownloadTemplateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
