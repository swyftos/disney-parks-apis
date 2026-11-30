package com.disney.hkdlprofile.data.repository;

import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlprofile.data.datasource.RemoteAuthTokenJWTDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteAuthTokenUrlDataSource;
import com.google.android.gms.vision.barcode.Barcode;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\fJ&\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlprofile/data/repository/AuthTokenGenerationRepository;", "", "remoteAuthTokenUrlDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteAuthTokenUrlDataSource;", "remoteAuthTokenJWTDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteAuthTokenJWTDataSource;", "<init>", "(Lcom/disney/hkdlprofile/data/datasource/RemoteAuthTokenUrlDataSource;Lcom/disney/hkdlprofile/data/datasource/RemoteAuthTokenJWTDataSource;)V", "fetchReturnUrl", "", "callback", "regexStr", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchJWT", "url", "profileSessionToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractWithRegex", "text", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthTokenGenerationRepository {
    private final RemoteAuthTokenJWTDataSource remoteAuthTokenJWTDataSource;
    private final RemoteAuthTokenUrlDataSource remoteAuthTokenUrlDataSource;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.repository.AuthTokenGenerationRepository$fetchJWT$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.repository.AuthTokenGenerationRepository", f = "AuthTokenGenerationRepository.kt", i = {0, 0, 0}, l = {Barcode.EAN_13}, m = "fetchJWT", n = {"url", "profileSessionToken", "regexStr"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthTokenGenerationRepository.this.fetchJWT(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.repository.AuthTokenGenerationRepository$fetchReturnUrl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.repository.AuthTokenGenerationRepository", f = "AuthTokenGenerationRepository.kt", i = {0, 0}, l = {Barcode.DATA_MATRIX}, m = "fetchReturnUrl", n = {"callback", "regexStr"}, s = {"L$0", "L$1"}, v = 1)
    static final class C01611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01611(Continuation<? super C01611> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthTokenGenerationRepository.this.fetchReturnUrl(null, null, this);
        }
    }

    @Inject
    public AuthTokenGenerationRepository(RemoteAuthTokenUrlDataSource remoteAuthTokenUrlDataSource, RemoteAuthTokenJWTDataSource remoteAuthTokenJWTDataSource) {
        Intrinsics.checkNotNullParameter(remoteAuthTokenUrlDataSource, "remoteAuthTokenUrlDataSource");
        Intrinsics.checkNotNullParameter(remoteAuthTokenJWTDataSource, "remoteAuthTokenJWTDataSource");
        this.remoteAuthTokenUrlDataSource = remoteAuthTokenUrlDataSource;
        this.remoteAuthTokenJWTDataSource = remoteAuthTokenJWTDataSource;
    }

    private final String extractWithRegex(String text, String regexStr) {
        MatchGroupCollection groups;
        MatchGroup matchGroup;
        String value = null;
        MatchResult matchResultFind$default = Regex.find$default(new Regex(regexStr), text, 0, 2, (Object) null);
        if (matchResultFind$default != null && (groups = matchResultFind$default.getGroups()) != null && (matchGroup = groups.get(1)) != null) {
            value = matchGroup.getValue();
        }
        if (value == null || StringsKt.isBlank(value)) {
            throw new IllegalArgumentException("String not found with regex");
        }
        return value;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchJWT(String str, String str2, String str3, Continuation<? super String> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError {
        AnonymousClass1 anonymousClass1;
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
        Object objFetchJWT = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchJWT);
            RemoteAuthTokenJWTDataSource remoteAuthTokenJWTDataSource = this.remoteAuthTokenJWTDataSource;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$2 = str3;
            anonymousClass1.label = 1;
            objFetchJWT = remoteAuthTokenJWTDataSource.fetchJWT(str, str2, anonymousClass1);
            if (objFetchJWT == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) anonymousClass1.L$2;
            ResultKt.throwOnFailure(objFetchJWT);
        }
        return extractWithRegex((String) objFetchJWT, str3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchReturnUrl(String str, String str2, Continuation<? super String> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError, UnsupportedEncodingException {
        C01611 c01611;
        if (continuation instanceof C01611) {
            c01611 = (C01611) continuation;
            int i = c01611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01611.label = i - Integer.MIN_VALUE;
            } else {
                c01611 = new C01611(continuation);
            }
        } else {
            c01611 = new C01611(continuation);
        }
        Object objFetchReturnUrl = c01611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01611.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchReturnUrl);
            RemoteAuthTokenUrlDataSource remoteAuthTokenUrlDataSource = this.remoteAuthTokenUrlDataSource;
            c01611.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01611.L$1 = str2;
            c01611.label = 1;
            objFetchReturnUrl = remoteAuthTokenUrlDataSource.fetchReturnUrl(str, c01611);
            if (objFetchReturnUrl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01611.L$1;
            ResultKt.throwOnFailure(objFetchReturnUrl);
        }
        String strDecode = URLDecoder.decode(extractWithRegex((String) objFetchReturnUrl, str2), "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }
}
