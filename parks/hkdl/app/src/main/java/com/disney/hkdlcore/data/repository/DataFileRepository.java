package com.disney.hkdlcore.data.repository;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.LocalFileDataSource;
import com.disney.hkdlcore.data.datasource.RemoteFileDataSource;
import com.disney.hkdlcore.models.bases.S3APIResponse;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/hkdlcore/data/repository/DataFileRepository;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "remoteFileDataSource", "Lcom/disney/hkdlcore/data/datasource/RemoteFileDataSource;", "localFileDataSource", "Lcom/disney/hkdlcore/data/datasource/LocalFileDataSource;", "preferenceRepository", "Lcom/disney/hkdlcore/data/repository/PreferenceRepository;", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/data/datasource/RemoteFileDataSource;Lcom/disney/hkdlcore/data/datasource/LocalFileDataSource;Lcom/disney/hkdlcore/data/repository/PreferenceRepository;)V", "downloadS3Path", C4Constants.LogDomain.DEFAULT, "path", "fileName", "ifModifiedSince", "pathPrefix", "withWebcPrefix", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readFileByFilePath", "formatFileName", "getRawFileContent", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDataFileRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataFileRepository.kt\ncom/disney/hkdlcore/data/repository/DataFileRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class DataFileRepository {
    public static final int $stable = 8;
    private final Context context;
    private final LocalFileDataSource localFileDataSource;
    private final PreferenceRepository preferenceRepository;
    private final RemoteFileDataSource remoteFileDataSource;

    /* JADX INFO: renamed from: com.disney.hkdlcore.data.repository.DataFileRepository$downloadS3Path$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.data.repository.DataFileRepository", f = "DataFileRepository.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {23, C4Constants.LiteCoreError.UNUSED}, m = "downloadS3Path", n = {"path", "fileName", "ifModifiedSince", "pathPrefix", "withWebcPrefix", "path", "fileName", "ifModifiedSince", "pathPrefix", "response", "it", "withWebcPrefix", "$i$a$-let-DataFileRepository$downloadS3Path$2"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataFileRepository.this.downloadS3Path(null, null, null, null, false, this);
        }
    }

    @Inject
    public DataFileRepository(Context context, RemoteFileDataSource remoteFileDataSource, LocalFileDataSource localFileDataSource, PreferenceRepository preferenceRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteFileDataSource, "remoteFileDataSource");
        Intrinsics.checkNotNullParameter(localFileDataSource, "localFileDataSource");
        Intrinsics.checkNotNullParameter(preferenceRepository, "preferenceRepository");
        this.context = context;
        this.remoteFileDataSource = remoteFileDataSource;
        this.localFileDataSource = localFileDataSource;
        this.preferenceRepository = preferenceRepository;
    }

    public static /* synthetic */ Object downloadS3Path$default(DataFileRepository dataFileRepository, String str, String str2, String str3, String str4, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        String str5 = str4;
        if ((i & 16) != 0) {
            z = true;
        }
        return dataFileRepository.downloadS3Path(str, str2, str3, str5, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object downloadS3Path(String str, String str2, String str3, String str4, boolean z, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String str5;
        String str6;
        String str7;
        boolean z2;
        S3APIResponse s3APIResponse;
        S3APIResponse s3APIResponse2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objDownloadS3Path = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDownloadS3Path);
            RemoteFileDataSource remoteFileDataSource = this.remoteFileDataSource;
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$1 = str2;
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass2.Z$0 = z;
            anonymousClass2.label = 1;
            objDownloadS3Path = remoteFileDataSource.downloadS3Path(str, str3, str4, z, anonymousClass2);
            if (objDownloadS3Path != coroutine_suspended) {
                str5 = str;
                str6 = str3;
                str7 = str4;
                z2 = z;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            z2 = anonymousClass2.Z$0;
            str7 = (String) anonymousClass2.L$3;
            str6 = (String) anonymousClass2.L$2;
            str2 = (String) anonymousClass2.L$1;
            str5 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objDownloadS3Path);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s3APIResponse2 = (S3APIResponse) anonymousClass2.L$4;
            ResultKt.throwOnFailure(objDownloadS3Path);
        }
        s3APIResponse = s3APIResponse2;
        return ((ResponseBody) ((S3APIResponse.Success) s3APIResponse).getData()).string();
        s3APIResponse = (S3APIResponse) objDownloadS3Path;
        if (!(s3APIResponse instanceof S3APIResponse.Success)) {
            if (s3APIResponse instanceof S3APIResponse.NotModified) {
                return this.localFileDataSource.readFile(this.context, str2);
            }
            return null;
        }
        S3APIResponse.Success success = (S3APIResponse.Success) s3APIResponse;
        String lastModified = success.getLastModified();
        if (lastModified != null) {
            PreferenceRepository preferenceRepository = this.preferenceRepository;
            String lastModified2 = success.getLastModified();
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str5);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str6);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str7);
            anonymousClass2.L$4 = s3APIResponse;
            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(lastModified);
            anonymousClass2.Z$0 = z2;
            anonymousClass2.I$0 = 0;
            anonymousClass2.label = 2;
            if (preferenceRepository.setPreferenceString(str2, lastModified2, anonymousClass2) != coroutine_suspended) {
                s3APIResponse2 = s3APIResponse;
                s3APIResponse = s3APIResponse2;
            }
            return coroutine_suspended;
        }
        return ((ResponseBody) ((S3APIResponse.Success) s3APIResponse).getData()).string();
    }

    public final String formatFileName(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return StringsKt.replace$default(StringsKt.replace$default(path, "/", "_", false, 4, (Object) null), "-", "_", false, 4, (Object) null);
    }

    public final String getRawFileContent(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(this.context.getResources().getIdentifier(path, "raw", this.context.getPackageName()));
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
            return text;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final String readFileByFilePath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.localFileDataSource.readFile(this.context, formatFileName(path));
    }
}
