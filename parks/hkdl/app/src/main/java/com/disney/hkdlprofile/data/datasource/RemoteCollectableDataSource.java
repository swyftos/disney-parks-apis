package com.disney.hkdlprofile.data.datasource;

import com.disney.hkdlcore.data.datasource.entity.AkamaiListResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlprofile.profile.apimodels.GetCollectablesResponse;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.squareup.moshi.s;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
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
@Deprecated(message = "/uds/svc/collectables does not exist anymore")
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource;", "", "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "collectable", "", "Lcom/disney/hkdlprofile/profile/apimodels/GetCollectablesResponse;", "a2sAccessToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteCollectableDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteCollectableDataSource.kt\ncom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1617#2,9:40\n1869#2:49\n1870#2:51\n1626#2:52\n1#3:50\n*S KotlinDebug\n*F\n+ 1 RemoteCollectableDataSource.kt\ncom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource\n*L\n34#1:40,9\n34#1:49\n34#1:51\n34#1:52\n34#1:50\n*E\n"})
public final class RemoteCollectableDataSource {
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.data.datasource.RemoteCollectableDataSource$collectable$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.data.datasource.RemoteCollectableDataSource", f = "RemoteCollectableDataSource.kt", i = {0}, l = {WebToNativeBridgeBase.CLOSE_WAIT_ATTEMPTS}, m = "collectable", n = {"a2sAccessToken"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteCollectableDataSource.this.collectable(null, this);
        }
    }

    @Inject
    public RemoteCollectableDataSource(NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.networkManager = networkManager;
    }

    public static /* synthetic */ Object collectable$default(RemoteCollectableDataSource remoteCollectableDataSource, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return remoteCollectableDataSource.collectable(str, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object collectable(String str, Continuation<? super List<GetCollectablesResponse>> continuation) throws GenericError, NoWhenBranchMatchedException, CustomError {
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
        Object objRequest$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRequest$default);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            ParameterizedType parameterizedTypeJ = s.j(AkamaiListResponse.class, new Type[]{GetCollectablesResponse.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objRequest$default = NetworkManager.request$default(networkManager, networkDomain, (String) null, "/collectables/", hTTPMethod, str, (Map) null, (Object) null, AkamaiListResponse.class, parameterizedTypeJ, false, (Map) null, (DecoderType) null, (Function1) null, anonymousClass1, 7778, (Object) null);
            if (objRequest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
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
        List data = ((AkamaiListResponse) success.getData()).getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            GetCollectablesResponse getCollectablesResponse = obj instanceof GetCollectablesResponse ? (GetCollectablesResponse) obj : null;
            if (getCollectablesResponse != null) {
                arrayList.add(getCollectablesResponse);
            }
        }
        return arrayList;
    }
}
