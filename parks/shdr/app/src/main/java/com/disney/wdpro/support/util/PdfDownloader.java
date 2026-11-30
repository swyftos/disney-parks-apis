package com.disney.wdpro.support.util;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Okio__JvmOkioKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000e2\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\t0\u000eJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\fJ\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0005J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J2\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\f2\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\t0\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/util/PdfDownloader;", "", "<init>", "()V", "pdfFileSuffix", "", "okHttpClient", "Lokhttp3/OkHttpClient;", "downloadPdf", "", "url", "destinationFile", "Ljava/io/File;", "onComplete", "Lkotlin/Function1;", "onFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "buildPdfFileName", "pdfFileTag", "buildPdfFile", "context", "Landroid/content/Context;", "pdfFileName", "getCachePdfFile", "deleteFile", "", "file", "deleteCachePdfFile", "findPdfFileInFilesDir", "fileName", "savePdfToFile", FacialPassConstants.KEY_REQUEST_SOURCE, "Lokio/BufferedSource;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfDownloader {
    public static final PdfDownloader INSTANCE = new PdfDownloader();
    private static final String pdfFileSuffix = ".pdf";
    private static final OkHttpClient okHttpClient = NBSOkHttp3Instrumentation.init();

    private PdfDownloader() {
    }

    private final File findPdfFileInFilesDir(Context context, String fileName) {
        File[] fileArrListFiles = context.getFilesDir().listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
        while (it.hasNext()) {
            File file = (File) it.next();
            if (Intrinsics.areEqual(file.getName(), fileName)) {
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File savePdfToFile(BufferedSource source, File destinationFile, Function1 onFailure) {
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(Okio__JvmOkioKt.sink$default(destinationFile, false, 1, null));
            try {
                bufferedSinkBuffer.writeAll(source);
                CloseableKt.closeFinally(bufferedSinkBuffer, null);
                return destinationFile;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedSinkBuffer, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            onFailure.invoke(e);
            return null;
        }
    }

    public final File buildPdfFile(Context context, String pdfFileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdfFileName, "pdfFileName");
        return new File(context.getFilesDir(), pdfFileName);
    }

    public final String buildPdfFileName(String pdfFileTag) {
        Intrinsics.checkNotNullParameter(pdfFileTag, "pdfFileTag");
        return pdfFileTag + pdfFileSuffix;
    }

    public final void deleteCachePdfFile(Context context, String pdfFileTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdfFileTag, "pdfFileTag");
        File fileFindPdfFileInFilesDir = findPdfFileInFilesDir(context, buildPdfFileName(pdfFileTag));
        if (fileFindPdfFileInFilesDir == null || !fileFindPdfFileInFilesDir.exists()) {
            return;
        }
        fileFindPdfFileInFilesDir.delete();
    }

    public final boolean deleteFile(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    public final void downloadPdf(String url, final File destinationFile, final Function1 onComplete, final Function1 onFailure) {
        Intrinsics.checkNotNullParameter(destinationFile, "destinationFile");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (TextUtils.isEmpty(url)) {
            onFailure.invoke(new Exception("pdf url is null"));
            return;
        }
        if (destinationFile.exists()) {
            destinationFile.delete();
        }
        Request.Builder builder = new Request.Builder();
        Intrinsics.checkNotNull(url);
        okHttpClient.newCall(builder.url(url).build()).enqueue(new Callback() { // from class: com.disney.wdpro.support.util.PdfDownloader.downloadPdf.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                onFailure.invoke(e);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    File file = destinationFile;
                    Function1 function1 = onFailure;
                    Function1 function2 = onComplete;
                    try {
                        File fileSavePdfToFile = PdfDownloader.INSTANCE.savePdfToFile(responseBodyBody.source(), file, function1);
                        if (fileSavePdfToFile != null) {
                            function2.invoke(fileSavePdfToFile);
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (IOException e) {
                        function1.invoke(e);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
        });
    }

    public final File getCachePdfFile(Context context, String pdfFileTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pdfFileTag, "pdfFileTag");
        return findPdfFileInFilesDir(context, buildPdfFileName(pdfFileTag));
    }
}
