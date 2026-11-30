package com.disney.hkdlcore.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.models.bases.APIResponseKt;
import com.disney.hkdlcore.models.bases.S3APIResponse;
import com.disney.hkdlcore.services.CommonResourceService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/RemoteFileDataSource;", C4Constants.LogDomain.DEFAULT, "commonResourceService", "Lcom/disney/hkdlcore/services/CommonResourceService;", "<init>", "(Lcom/disney/hkdlcore/services/CommonResourceService;)V", "downloadS3Path", "Lcom/disney/hkdlcore/models/bases/S3APIResponse;", "Lokhttp3/ResponseBody;", "path", C4Constants.LogDomain.DEFAULT, "ifModifiedSince", "pathPrefix", "withWebcPrefix", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RemoteFileDataSource {
    public static final int $stable = 8;
    private final CommonResourceService commonResourceService;

    /* JADX INFO: renamed from: com.disney.hkdlcore.data.datasource.RemoteFileDataSource$downloadS3Path$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.data.datasource.RemoteFileDataSource$downloadS3Path$2", f = "RemoteFileDataSource.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Response<ResponseBody>>, Object> {
        final /* synthetic */ String $downloadPath;
        final /* synthetic */ String $ifModifiedSince;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$ifModifiedSince = str;
            this.$downloadPath = str2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RemoteFileDataSource.this.new AnonymousClass2(this.$ifModifiedSince, this.$downloadPath, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CommonResourceService commonResourceService = RemoteFileDataSource.this.commonResourceService;
            String str = this.$ifModifiedSince;
            String str2 = this.$downloadPath;
            this.label = 1;
            Object s3File = commonResourceService.getS3File(str, str2, this);
            return s3File == coroutine_suspended ? coroutine_suspended : s3File;
        }

        public final Object invoke(Continuation<? super Response<ResponseBody>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public RemoteFileDataSource(CommonResourceService commonResourceService) {
        Intrinsics.checkNotNullParameter(commonResourceService, "commonResourceService");
        this.commonResourceService = commonResourceService;
    }

    public static /* synthetic */ Object downloadS3Path$default(RemoteFileDataSource remoteFileDataSource, String str, String str2, String str3, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i & 8) != 0) {
            z = true;
        }
        return remoteFileDataSource.downloadS3Path(str, str2, str4, z, continuation);
    }

    public final Object downloadS3Path(String str, String str2, String str3, boolean z, Continuation<? super S3APIResponse<? extends ResponseBody>> continuation) {
        String str4;
        if (str3 == null) {
            str3 = C4Constants.LogDomain.DEFAULT;
        }
        if (z) {
            str4 = str3 + CoreConstant.API_WEBC_PREFIX + str;
        } else {
            str4 = str3 + str;
        }
        return APIResponseKt.callApiForS3(new AnonymousClass2(str2, str4, null), continuation);
    }
}
