package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlprofile.profile.apimodels.GetQrCodeResponse;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlprofile/data/datasource/RemoteQrCodeDataSource;", "", "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "qrCode", "Lcom/disney/hkdlprofile/profile/apimodels/GetQrCodeResponse;", "profileA2SAccessToken", "", "width", "", "height", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteQrCodeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteQrCodeDataSource.kt\ncom/disney/hkdlprofile/data/datasource/RemoteQrCodeDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,50:1\n3#2:51\n*S KotlinDebug\n*F\n+ 1 RemoteQrCodeDataSource.kt\ncom/disney/hkdlprofile/data/datasource/RemoteQrCodeDataSource\n*L\n41#1:51\n*E\n"})
public final class RemoteQrCodeDataSource {
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.datasource.RemoteQrCodeDataSource$qrCode$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.datasource.RemoteQrCodeDataSource", f = "RemoteQrCodeDataSource.kt", i = {0, 0, 0}, l = {22}, m = "qrCode", n = {"profileA2SAccessToken", "width", "height"}, s = {"L$0", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteQrCodeDataSource.this.qrCode(null, 0, 0, this);
        }
    }

    @Inject
    public RemoteQrCodeDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object qrCode(String str, int i, int i2, Continuation<? super GetQrCodeResponse> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRequest$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objRequest$default);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("width", String.valueOf(i)), TuplesKt.to("height", String.valueOf(i2))});
            ParameterizedType parameterizedTypeJ = s.j(AkamaiResponse.class, new Type[]{GetQrCodeResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = i2;
            anonymousClass1.label = 1;
            objRequest$default = NetworkManager.request$default(networkManager, networkDomain, (String) null, "/profile/barcode/base64-qr/", hTTPMethod, str, mapMapOf, (Object) null, AkamaiResponse.class, parameterizedTypeJ, false, (Map) null, (DecoderType) null, (Function1) null, anonymousClass1, 7746, (Object) null);
            if (objRequest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest$default);
        }
        HttpResult.Success success = (HttpResult) objRequest$default;
        if (!(success instanceof HttpResult.Success)) {
            if (!(success instanceof HttpResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CustomError exception = ((HttpResult.Failure) success).getException();
            if (exception != null) {
                throw exception;
            }
            throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        AkamaiResponse akamaiResponse = (AkamaiResponse) success.getData();
        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
        if (akamaiResponse == null) {
            throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        Object data = akamaiResponse.getData();
        GetQrCodeResponse getQrCodeResponse = data instanceof GetQrCodeResponse ? (GetQrCodeResponse) data : null;
        if (getQrCodeResponse != null) {
            return getQrCodeResponse;
        }
        throw new GenericError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }
}
