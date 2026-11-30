package com.go.disney.disneycruise.onboard.pin.data;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.pin.data.model.ForbiddenError;
import com.go.disney.disneycruise.onboard.pin.data.model.InternalServerError;
import com.go.disney.disneycruise.onboard.pin.data.model.LockedError;
import com.go.disney.disneycruise.onboard.pin.data.model.NotFoundError;
import com.go.disney.disneycruise.onboard.pin.data.model.PinHalfStackErrorState;
import com.go.disney.disneycruise.onboard.pin.data.model.UnknownError;
import com.go.disney.disneycruise.onboard.pin.data.remote.PinRemoteDataSource;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinScope;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.vo.Resource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.ResponseBody;
import org.bouncycastle.asn1.eac.EACTags;
import org.jivesoftware.smack.sasl.packet.SaslNonza;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: PinRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\b\u0010\u001f\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/data/PinRepository;", "", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "pinRemoteDataSource", "Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinRemoteDataSource;", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "dclApplicationGlobalActionListener", "Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/onboard/pin/data/remote/PinRemoteDataSource;Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;)V", "shouldShowPinScreen", "", "isPinSet", "createPin", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "pin", "", "validatePin", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPinStatus", "", "callback", "Lretrofit2/Callback;", "Lokhttp3/ResponseBody;", "clearAppData", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@DclOnBoardPinScope
public final class PinRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private final GuestData guestData;
    private final ParkAppConfiguration parkAppConfiguration;
    private final PinRemoteDataSource pinRemoteDataSource;
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.pin.data.PinRepository$validatePin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PinRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.pin.data.PinRepository", f = "PinRepository.kt", i = {0, 0, 1, 1, 1}, l = {EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID, 84}, m = "validatePin", n = {"this", "pin", "pin", SaslNonza.Response.ELEMENT, "errorState"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C14361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14361(Continuation<? super C14361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PinRepository.this.validatePin(null, this);
        }
    }

    @Inject
    public PinRepository(GuestData guestData, ParkAppConfiguration parkAppConfiguration, RemoteConfig remoteConfig, PinRemoteDataSource pinRemoteDataSource, AssemblyServiceApiClient assemblyServiceApiClient, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(pinRemoteDataSource, "pinRemoteDataSource");
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(dclApplicationGlobalActionListener, "dclApplicationGlobalActionListener");
        this.guestData = guestData;
        this.parkAppConfiguration = parkAppConfiguration;
        this.remoteConfig = remoteConfig;
        this.pinRemoteDataSource = pinRemoteDataSource;
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
    }

    public final boolean shouldShowPinScreen() {
        return this.guestData.hasChargingPrivileges() && !TextUtils.isEmpty(this.remoteConfig.getTransactionalPinMinVersion()) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getTransactionalPinMinVersion()) <= 0 && this.remoteConfig.isTransactionalPinEnabled();
    }

    public final boolean isPinSet() {
        return this.guestData.hasChargingPrivileges() && !this.guestData.hasPurchasePin();
    }

    public final LiveData<Resource<Object>> createPin(String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        final MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.assemblyServiceApiClient.createPin(pin, new DclApiCallback<ResponseBody>() { // from class: com.go.disney.disneycruise.onboard.pin.data.PinRepository.createPin.1
            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseSuccess(ResponseBody responseBody, boolean fromCache) {
                Intrinsics.checkNotNullParameter(responseBody, "responseBody");
                mutableLiveData.setValue(Resource.success(responseBody));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseError(int errorCode, ResponseBody responseBody) {
                Intrinsics.checkNotNullParameter(responseBody, "responseBody");
                mutableLiveData.setValue(Resource.error(null, Integer.valueOf(errorCode)));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onFailure(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                mutableLiveData.setValue(Resource.error(e.toString(), e));
            }
        });
        return mutableLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object validatePin(String str, Continuation<? super Resource<Object>> continuation) {
        C14361 c14361;
        Response response;
        PinHalfStackErrorState unknownError;
        String str2;
        Response response2;
        PinHalfStackErrorState pinHalfStackErrorState;
        Resource resourceSuccess;
        if (continuation instanceof C14361) {
            c14361 = (C14361) continuation;
            int i = c14361.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14361.label = i - Integer.MIN_VALUE;
            } else {
                c14361 = new C14361(continuation);
            }
        } else {
            c14361 = new C14361(continuation);
        }
        Object objValidatePin = c14361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c14361.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objValidatePin);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                c14361.L$0 = this;
                c14361.L$1 = str;
                c14361.label = 1;
                objValidatePin = assemblyServiceApiClient.validatePin(str, c14361);
                if (objValidatePin == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                str = (String) c14361.L$1;
                this = (PinRepository) c14361.L$0;
                ResultKt.throwOnFailure(objValidatePin);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pinHalfStackErrorState = (PinHalfStackErrorState) c14361.L$2;
                response2 = (Response) c14361.L$1;
                str2 = (String) c14361.L$0;
                try {
                    ResultKt.throwOnFailure(objValidatePin);
                } catch (Exception e) {
                    e = e;
                    str = str2;
                    Resource resourceError = Resource.error(e.getMessage(), new UnknownError(str));
                    Intrinsics.checkNotNull(resourceError);
                    return resourceError;
                }
            }
            unknownError = pinHalfStackErrorState;
            response = response2;
            str = str2;
            resourceSuccess = Resource.error(response.message(), unknownError);
            Intrinsics.checkNotNull(resourceSuccess);
            return resourceSuccess;
            response = (Response) objValidatePin;
            if (response.isSuccessful()) {
                resourceSuccess = Resource.success(response.body());
            } else {
                unknownError = new UnknownError(str);
                int iCode = response.code();
                if (iCode == 401) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass2 anonymousClass2 = this.new AnonymousClass2(null);
                    c14361.L$0 = str;
                    c14361.L$1 = response;
                    c14361.L$2 = unknownError;
                    c14361.label = 2;
                    if (BuildersKt.withContext(main, anonymousClass2, c14361) != coroutine_suspended) {
                        str2 = str;
                        response2 = response;
                        pinHalfStackErrorState = unknownError;
                        unknownError = pinHalfStackErrorState;
                        response = response2;
                        str = str2;
                    }
                    return coroutine_suspended;
                }
                if (iCode == 423) {
                    unknownError = new LockedError(str);
                } else if (iCode == 500) {
                    unknownError = new InternalServerError(str);
                } else if (iCode == 403) {
                    unknownError = new ForbiddenError(str);
                } else if (iCode == 404) {
                    unknownError = new NotFoundError(str);
                }
                resourceSuccess = Resource.error(response.message(), unknownError);
            }
            Intrinsics.checkNotNull(resourceSuccess);
            return resourceSuccess;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.pin.data.PinRepository$validatePin$2, reason: invalid class name */
    /* JADX INFO: compiled from: PinRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.pin.data.PinRepository$validatePin$2", f = "PinRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PinRepository.this.clearAppData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void getPinStatus(Callback<ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.pinRemoteDataSource.getPinStatus(callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAppData() {
        this.dclApplicationGlobalActionListener.clearAppData();
    }
}
