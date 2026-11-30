package com.disney.wdpro.park.workmanager;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import b40.a;
import com.disney.wdpro.dash.couchbase.h;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/workmanager/DownLoadFileWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "Lb40/a;", "adapter", "Lcom/disney/wdpro/park/util/h;", "fileUtils", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lb40/a;Lcom/disney/wdpro/park/util/h;)V", "Landroidx/work/z$a;", "doWork", "()Landroidx/work/z$a;", "Landroid/content/Context;", "Lb40/a;", "Lcom/disney/wdpro/park/util/h;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownLoadFileWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownLoadFileWorker.kt\ncom/disney/wdpro/park/workmanager/DownLoadFileWorker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class DownLoadFileWorker extends Worker {

    @NotNull
    public static final String KEY_URL = "url";

    @NotNull
    private final a adapter;

    @NotNull
    private final Context context;

    @NotNull
    private final h fileUtils;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DownLoadFileWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull a aVar, @NotNull h hVar) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
        Intrinsics.checkNotNullParameter(aVar, "adapter");
        Intrinsics.checkNotNullParameter(hVar, "fileUtils");
        this.context = context;
        this.adapter = aVar;
        this.fileUtils = hVar;
    }

    @NotNull
    public z.a doWork() {
        String strG = getInputData().g("url");
        try {
            h hVar = this.fileUtils;
            Intrinsics.checkNotNull(strG);
            File file = new File(hVar.g(strG));
            HttpURLConnection httpURLConnectionP = this.adapter.p(new URL(strG));
            Intrinsics.checkNotNullExpressionValue(httpURLConnectionP, "openUrlConnection(...)");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            InputStream inputStream = httpURLConnectionP.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    inputStream.close();
                    z.a aVarD = z.a.d();
                    Intrinsics.checkNotNullExpressionValue(aVarD, "success(...)");
                    return aVarD;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception unused) {
            h hVar2 = this.fileUtils;
            Intrinsics.checkNotNull(strG);
            hVar2.b(strG);
            z.a aVarA = z.a.a();
            Intrinsics.checkNotNullExpressionValue(aVarA, "failure(...)");
            return aVarA;
        }
    }
}
