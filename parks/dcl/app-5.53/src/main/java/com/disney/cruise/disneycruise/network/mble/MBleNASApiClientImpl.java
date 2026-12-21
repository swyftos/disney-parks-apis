package com.disney.cruise.disneycruise.network.mble;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.NetworkUtils;
import com.google.gson.JsonElement;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: MBleNASApiClientImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0082@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/network/mble/MBleNASApiClientImpl;", "Lcom/disney/cruise/disneycruise/network/mble/MBleNASApiClient;", "retrofitHelper", "Lcom/go/disney/disneycruise/network/RetrofitHelper;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "context", "Landroid/content/Context;", "<init>", "(Lcom/go/disney/disneycruise/network/RetrofitHelper;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/cache/GuestData;Landroid/content/Context;)V", "retryCount", "", "getMBleResource", "Lretrofit2/Response;", "Lcom/google/gson/JsonElement;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMBleUiResource", "Lcom/go/disney/disneycruise/data/model/Resource;", "resetLaunchCounterToOneBelowValid", "", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMBleNASApiClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MBleNASApiClientImpl.kt\ncom/disney/cruise/disneycruise/network/mble/MBleNASApiClientImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class MBleNASApiClientImpl implements MBleNASApiClient {
    private final Context context;
    private final GuestData guestData;
    private final RemoteConfig remoteConfig;
    private final RetrofitHelper retrofitHelper;
    private int retryCount;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.network.mble.MBleNASApiClientImpl$getMBleResource$1, reason: invalid class name */
    /* JADX INFO: compiled from: MBleNASApiClientImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.network.mble.MBleNASApiClientImpl", f = "MBleNASApiClientImpl.kt", i = {}, l = {33}, m = "getMBleResource", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MBleNASApiClientImpl.this.getMBleResource(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.network.mble.MBleNASApiClientImpl$getMBleUiResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MBleNASApiClientImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.network.mble.MBleNASApiClientImpl", f = "MBleNASApiClientImpl.kt", i = {0, 1}, l = {46, 58, 61}, m = "getMBleUiResource", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C02801 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02801(Continuation<? super C02801> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MBleNASApiClientImpl.this.getMBleUiResource(this);
        }
    }

    @Inject
    public MBleNASApiClientImpl(RetrofitHelper retrofitHelper, RemoteConfig remoteConfig, GuestData guestData, Context context) {
        Intrinsics.checkNotNullParameter(retrofitHelper, "retrofitHelper");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(context, "context");
        this.retrofitHelper = retrofitHelper;
        this.remoteConfig = remoteConfig;
        this.guestData = guestData;
        this.context = context;
        this.retryCount = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMBleResource(Continuation<? super Response<JsonElement>> continuation) {
        AnonymousClass1 anonymousClass1;
        ResponseBody responseBodyErrorBody;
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
        Object jsonResponse = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(jsonResponse);
                MBleUiNASApiService mBleUiNASApiService = (MBleUiNASApiService) this.retrofitHelper.createService(this.context.getString(R.string.settings_assembly_base_url), MBleUiNASApiService.class);
                String dclAssemblyServiceMagicBle = this.remoteConfig.getDclAssemblyServiceMagicBle();
                Intrinsics.checkNotNullExpressionValue(dclAssemblyServiceMagicBle, "getDclAssemblyServiceMagicBle(...)");
                String authorizationHeaderValue = NetworkUtils.getAuthorizationHeaderValue(this.guestData.getToken());
                Intrinsics.checkNotNullExpressionValue(authorizationHeaderValue, "getAuthorizationHeaderValue(...)");
                anonymousClass1.label = 1;
                jsonResponse = mBleUiNASApiService.getJsonResponse(dclAssemblyServiceMagicBle, authorizationHeaderValue, anonymousClass1);
                if (jsonResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(jsonResponse);
            }
            return (Response) jsonResponse;
        } catch (Exception e) {
            if (!(e instanceof HttpException)) {
                return Response.error(C4Constants.HttpError.INTERNAL_SERVER_ERROR, ResponseBody.Companion.create((MediaType) null, ""));
            }
            HttpException httpException = e;
            Response response = httpException.response();
            if (response == null || (responseBodyErrorBody = response.errorBody()) == null) {
                return null;
            }
            return Response.error(httpException.code(), responseBodyErrorBody);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.cruise.disneycruise.network.mble.MBleNASApiClient
    public Object getMBleUiResource(Continuation<? super Resource<? extends JsonElement>> continuation) {
        C02801 c02801;
        Object mBleUiResource;
        if (continuation instanceof C02801) {
            c02801 = (C02801) continuation;
            int i = c02801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02801.label = i - Integer.MIN_VALUE;
            } else {
                c02801 = new C02801(continuation);
            }
        } else {
            c02801 = new C02801(continuation);
        }
        Object mBleResource = c02801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02801.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mBleResource);
            c02801.L$0 = this;
            c02801.label = 1;
            mBleResource = getMBleResource(c02801);
            if (mBleResource != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (MBleNASApiClientImpl) c02801.L$0;
            ResultKt.throwOnFailure(mBleResource);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(mBleResource);
                return mBleResource;
            }
            this = (MBleNASApiClientImpl) c02801.L$0;
            ResultKt.throwOnFailure(mBleResource);
        }
        if (this.retryCount <= this.remoteConfig.getDclMbleRetryMaxAmount()) {
            this.retryCount++;
            c02801.L$0 = null;
            c02801.label = 3;
            mBleUiResource = this.getMBleUiResource(c02801);
            if (mBleUiResource != coroutine_suspended) {
                return coroutine_suspended;
            }
            return mBleUiResource;
        }
        this.retryCount = 1;
        this.resetLaunchCounterToOneBelowValid();
        return new Resource.Error("Max retry count reached");
        Response response = (Response) mBleResource;
        if (response == null) {
            return null;
        }
        int iCode = response.code();
        if (iCode == 200) {
            JsonElement jsonElement = (JsonElement) response.body();
            if (jsonElement != null) {
                return new Resource.Success(jsonElement);
            }
            return new Resource.Error("JsonElement is null");
        }
        if (iCode != 404 && iCode != 500 && iCode != 400) {
            if (iCode == 401) {
                return new Resource.Error(String.valueOf(response.code()));
            }
            return new Resource.Error(String.valueOf(response.code()));
        }
        long dclMbleRetryDelayTime = this.remoteConfig.getDclMbleRetryDelayTime();
        c02801.L$0 = this;
        c02801.label = 2;
        if (DelayKt.delay(dclMbleRetryDelayTime, c02801) != coroutine_suspended) {
            if (this.retryCount <= this.remoteConfig.getDclMbleRetryMaxAmount()) {
                this.retryCount++;
                c02801.L$0 = null;
                c02801.label = 3;
                mBleUiResource = this.getMBleUiResource(c02801);
                if (mBleUiResource != coroutine_suspended) {
                    return mBleUiResource;
                }
            } else {
                this.retryCount = 1;
                this.resetLaunchCounterToOneBelowValid();
                return new Resource.Error("Max retry count reached");
            }
        }
        return coroutine_suspended;
    }

    private final void resetLaunchCounterToOneBelowValid() {
        this.remoteConfig.setDclActualLaunchCountToOneBelowValid();
    }
}
