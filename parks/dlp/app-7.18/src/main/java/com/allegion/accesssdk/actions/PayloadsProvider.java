package com.allegion.accesssdk.actions;

import ch.qos.logback.core.net.SyslogConstants;
import com.allegion.accesshub.api.MAHAPIService;
import com.allegion.accesshub.models.AccessPayloadsMAHResponse;
import com.allegion.accesshub.models.AccessPayloadsMAHResponseData;
import com.allegion.accesshub.models.AccessPayloadsMAHWebRequest;
import com.allegion.accesshub.models.AccessPayloadsMAHWebRequestData;
import com.allegion.accesshub.services.RightsService;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.enums.AlSdkEnvironment;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.PayloadsProvidable;
import com.allegion.accesssdk.models.AccessPayload;
import com.allegion.accesssdk.models.NoTourPayload;
import com.allegion.accesssdk.models.Payload;
import com.allegion.accesssdk.models.PayloadRequestMetadata;
import com.allegion.accesssdk.models.requests.PayloadsProvidableRequest;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.KotlinExtensions;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/allegion/accesssdk/actions/PayloadsProvider;", "Lcom/allegion/accesssdk/interfaces/PayloadsProvidable;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "errorMapping", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "errorCode", "", "retrievePayloads", "", "Lcom/allegion/accesssdk/models/Payload;", "request", "Lcom/allegion/accesssdk/models/requests/PayloadsProvidableRequest;", "accountID", "Ljava/util/UUID;", "(Lcom/allegion/accesssdk/models/requests/PayloadsProvidableRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPayloadsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayloadsProvider.kt\ncom/allegion/accesssdk/actions/PayloadsProvider\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n120#2,8:146\n129#2:175\n11065#3:154\n11400#3,3:155\n11383#3,9:160\n13309#3:169\n13310#3:171\n11392#3:172\n37#4,2:158\n37#4,2:173\n1#5:170\n*S KotlinDebug\n*F\n+ 1 PayloadsProvider.kt\ncom/allegion/accesssdk/actions/PayloadsProvider\n*L\n36#1:146,8\n36#1:175\n48#1:154\n48#1:155,3\n59#1:160,9\n59#1:169\n59#1:171\n59#1:172\n54#1:158,2\n74#1:173,2\n59#1:170\n*E\n"})
public final class PayloadsProvider implements PayloadsProvidable {

    @NotNull
    private final Mutex mutex;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.PayloadsProvider$retrievePayloads$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.PayloadsProvider", f = "PayloadsProvider.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {151, SyslogConstants.LOG_NEWS}, m = "retrievePayloads", n = {"this", "request", "accountID", "$this$withLock_u24default$iv", "this", "request", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PayloadsProvider.this.retrievePayloads(null, null, this);
        }
    }

    public PayloadsProvider(@NotNull SDKConfiguration sDKConfiguration) {
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.sdkConfiguration = sDKConfiguration;
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0110 A[Catch: Exception -> 0x0043, all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:38:0x0106, B:40:0x0110, B:42:0x011d, B:45:0x012d, B:47:0x0133, B:55:0x017d, B:56:0x0180, B:50:0x0155, B:52:0x0161, B:57:0x0183, B:60:0x018f, B:61:0x0197, B:62:0x0198, B:63:0x01c0), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x011d A[Catch: Exception -> 0x0043, all -> 0x0153, TRY_LEAVE, TryCatch #1 {all -> 0x0153, blocks: (B:38:0x0106, B:40:0x0110, B:42:0x011d, B:45:0x012d, B:47:0x0133, B:55:0x017d, B:56:0x0180, B:50:0x0155, B:52:0x0161, B:57:0x0183, B:60:0x018f, B:61:0x0197, B:62:0x0198, B:63:0x01c0), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0155 A[Catch: Exception -> 0x0043, all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:38:0x0106, B:40:0x0110, B:42:0x011d, B:45:0x012d, B:47:0x0133, B:55:0x017d, B:56:0x0180, B:50:0x0155, B:52:0x0161, B:57:0x0183, B:60:0x018f, B:61:0x0197, B:62:0x0198, B:63:0x01c0), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0161 A[Catch: Exception -> 0x0043, all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:38:0x0106, B:40:0x0110, B:42:0x011d, B:45:0x012d, B:47:0x0133, B:55:0x017d, B:56:0x0180, B:50:0x0155, B:52:0x0161, B:57:0x0183, B:60:0x018f, B:61:0x0197, B:62:0x0198, B:63:0x01c0), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x017d A[Catch: Exception -> 0x0043, all -> 0x0153, TryCatch #1 {all -> 0x0153, blocks: (B:38:0x0106, B:40:0x0110, B:42:0x011d, B:45:0x012d, B:47:0x0133, B:55:0x017d, B:56:0x0180, B:50:0x0155, B:52:0x0161, B:57:0x0183, B:60:0x018f, B:61:0x0197, B:62:0x0198, B:63:0x01c0), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x018f A[Catch: Exception -> 0x0043, all -> 0x0153, TRY_ENTER, TryCatch #1 {all -> 0x0153, blocks: (B:38:0x0106, B:40:0x0110, B:42:0x011d, B:45:0x012d, B:47:0x0133, B:55:0x017d, B:56:0x0180, B:50:0x0155, B:52:0x0161, B:57:0x0183, B:60:0x018f, B:61:0x0197, B:62:0x0198, B:63:0x01c0), top: B:68:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x0110, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.allegion.accesssdk.interfaces.PayloadsProvidable
    @Nullable
    public Object retrievePayloads(@NotNull PayloadsProvidableRequest payloadsProvidableRequest, @NotNull UUID uuid, @NotNull Continuation<? super Payload[]> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        Object obj2;
        Mutex mutex;
        Mutex mutex2;
        PayloadsProvidableRequest payloadsProvidableRequest2;
        UUID uuid2;
        RightsService rightsService;
        Exception exc;
        Mutex mutex3;
        PayloadsProvider payloadsProvider;
        PayloadsProvidableRequest payloadsProvidableRequest3;
        Response response;
        AccessPayloadsMAHResponse accessPayloadsMAHResponse;
        AccessPayloadsMAHResponseData[] payloads;
        ArrayList arrayList;
        int i;
        Object accessPayload;
        PayloadsProvider payloadsProvider2 = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = payloadsProvider2.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = payloadsProvider2.new AnonymousClass1(continuation);
        }
        Object obj3 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj3);
                        mutex2 = payloadsProvider2.mutex;
                        anonymousClass1.L$0 = payloadsProvider2;
                        payloadsProvidableRequest2 = payloadsProvidableRequest;
                        anonymousClass1.L$1 = payloadsProvidableRequest2;
                        uuid2 = uuid;
                        anonymousClass1.L$2 = uuid2;
                        anonymousClass1.L$3 = mutex2;
                        anonymousClass1.label = 1;
                        if (mutex2.lock((Object) null, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Mutex mutex4 = (Mutex) anonymousClass1.L$2;
                            payloadsProvidableRequest3 = (PayloadsProvidableRequest) anonymousClass1.L$1;
                            payloadsProvider = (PayloadsProvider) anonymousClass1.L$0;
                            try {
                                try {
                                    ResultKt.throwOnFailure(obj3);
                                    mutex3 = mutex4;
                                    response = (Response) obj3;
                                    accessPayloadsMAHResponse = (AccessPayloadsMAHResponse) response.body();
                                    if (accessPayloadsMAHResponse != null) {
                                        payloads = accessPayloadsMAHResponse.getPayloads();
                                        arrayList = new ArrayList();
                                        for (AccessPayloadsMAHResponseData accessPayloadsMAHResponseData : payloads) {
                                            if (!Intrinsics.areEqual(accessPayloadsMAHResponseData.getPayloadType(), "BLE_Platinum_NoTour") && accessPayloadsMAHResponseData.getDeviceId() != null) {
                                                UUID id = payloadsProvidableRequest3.getRight().getId();
                                                byte[] bArrDecode = Hex.decode(accessPayloadsMAHResponseData.getPayload());
                                                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                                                String deviceId = accessPayloadsMAHResponseData.getDeviceId();
                                                Intrinsics.checkNotNull(deviceId);
                                                accessPayload = new NoTourPayload(id, bArrDecode, deviceId);
                                            } else if (Intrinsics.areEqual(accessPayloadsMAHResponseData.getPayloadType(), "BLE_Platinum")) {
                                                UUID id2 = payloadsProvidableRequest3.getRight().getId();
                                                byte[] bArrDecode2 = Hex.decode(accessPayloadsMAHResponseData.getPayload());
                                                Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
                                                accessPayload = new AccessPayload(id2, bArrDecode2);
                                            } else {
                                                accessPayload = null;
                                            }
                                            if (accessPayload != null) {
                                                arrayList.add(accessPayload);
                                            }
                                        }
                                        Object[] array = arrayList.toArray(new Payload[0]);
                                        mutex3.unlock((Object) null);
                                        return array;
                                    }
                                    throw payloadsProvider.errorMapping(response.code());
                                } catch (Exception e) {
                                    exc = e;
                                    AlLog.e("Failed to retrieve payloads from server", new Object[0]);
                                    MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                                    StringHelper.Companion companion = StringHelper.INSTANCE;
                                    throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.retrieve_payloads_from_server_failed_error_description), companion.getString(R.string.retrieve_payloads_from_server_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
                                }
                            } catch (Throwable th) {
                                th = th;
                                obj2 = null;
                                mutex = mutex4;
                                mutex.unlock(obj2);
                                throw th;
                            }
                        }
                        Mutex mutex5 = (Mutex) anonymousClass1.L$3;
                        UUID uuid3 = (UUID) anonymousClass1.L$2;
                        PayloadsProvidableRequest payloadsProvidableRequest4 = (PayloadsProvidableRequest) anonymousClass1.L$1;
                        PayloadsProvider payloadsProvider3 = (PayloadsProvider) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj3);
                        mutex2 = mutex5;
                        payloadsProvider2 = payloadsProvider3;
                        uuid2 = uuid3;
                        payloadsProvidableRequest2 = payloadsProvidableRequest4;
                    }
                    UUID id3 = payloadsProvidableRequest2.getRight().getId();
                    String accessToken = payloadsProvidableRequest2.getAccessToken();
                    PayloadRequestMetadata[] payloadRequestMetadata = payloadsProvidableRequest2.getPayloadRequestMetadata();
                    ArrayList arrayList2 = new ArrayList(payloadRequestMetadata.length);
                    int length = payloadRequestMetadata.length;
                    int i4 = 0;
                    while (i4 < length) {
                        PayloadRequestMetadata payloadRequestMetadata2 = payloadRequestMetadata[i4];
                        arrayList2.add(new AccessPayloadsMAHWebRequestData(payloadRequestMetadata2.getPayloadType(), payloadRequestMetadata2.getPropertyBag(), payloadRequestMetadata2.getPayloadArgs()));
                        i4++;
                        payloadRequestMetadata = payloadRequestMetadata;
                    }
                    Call<AccessPayloadsMAHResponse> callAccessPayloads = rightsService.accessPayloads(uuid2, id3, new AccessPayloadsMAHWebRequest(accessToken, (AccessPayloadsMAHWebRequestData[]) arrayList2.toArray(new AccessPayloadsMAHWebRequestData[0])));
                    anonymousClass1.L$0 = payloadsProvider2;
                    anonymousClass1.L$1 = payloadsProvidableRequest2;
                    anonymousClass1.L$2 = mutex2;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 2;
                    Object objAwaitResponse = KotlinExtensions.awaitResponse(callAccessPayloads, anonymousClass1);
                    if (objAwaitResponse == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex3 = mutex2;
                    obj3 = objAwaitResponse;
                    payloadsProvider = payloadsProvider2;
                    payloadsProvidableRequest3 = payloadsProvidableRequest2;
                    response = (Response) obj3;
                    accessPayloadsMAHResponse = (AccessPayloadsMAHResponse) response.body();
                    if (accessPayloadsMAHResponse != null) {
                        payloads = accessPayloadsMAHResponse.getPayloads();
                        arrayList = new ArrayList();
                        while (i < r4) {
                            if (!Intrinsics.areEqual(accessPayloadsMAHResponseData.getPayloadType(), "BLE_Platinum_NoTour")) {
                                if (Intrinsics.areEqual(accessPayloadsMAHResponseData.getPayloadType(), "BLE_Platinum")) {
                                    UUID id4 = payloadsProvidableRequest3.getRight().getId();
                                    byte[] bArrDecode3 = Hex.decode(accessPayloadsMAHResponseData.getPayload());
                                    Intrinsics.checkNotNullExpressionValue(bArrDecode3, "decode(...)");
                                    accessPayload = new AccessPayload(id4, bArrDecode3);
                                } else {
                                    accessPayload = null;
                                }
                            } else if (Intrinsics.areEqual(accessPayloadsMAHResponseData.getPayloadType(), "BLE_Platinum")) {
                                UUID id5 = payloadsProvidableRequest3.getRight().getId();
                                byte[] bArrDecode4 = Hex.decode(accessPayloadsMAHResponseData.getPayload());
                                Intrinsics.checkNotNullExpressionValue(bArrDecode4, "decode(...)");
                                accessPayload = new AccessPayload(id5, bArrDecode4);
                            } else {
                                accessPayload = null;
                            }
                            if (accessPayload != null) {
                                arrayList.add(accessPayload);
                            }
                        }
                        Object[] array2 = arrayList.toArray(new Payload[0]);
                        mutex3.unlock((Object) null);
                        return array2;
                    }
                    throw payloadsProvider.errorMapping(response.code());
                } catch (Exception e2) {
                    exc = e2;
                    AlLog.e("Failed to retrieve payloads from server", new Object[0]);
                    MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
                    StringHelper.Companion companion2 = StringHelper.INSTANCE;
                    throw new MobileAccessException(exc, mobileAccessExceptionType2, companion2.getString(R.string.retrieve_payloads_from_server_failed_error_description), companion2.getString(R.string.retrieve_payloads_from_server_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
                }
                Object serviceInstance = MAHAPIService.getServiceInstance(AlSdkEnvironment.INSTANCE.getCurrent(), RightsService.class, payloadsProvider2.sdkConfiguration.getHubConfiguration());
                Intrinsics.checkNotNull(serviceInstance, "null cannot be cast to non-null type com.allegion.accesshub.services.RightsService");
                rightsService = (RightsService) serviceInstance;
            } catch (Throwable th2) {
                th = th2;
                obj = mutex2;
                obj2 = null;
                mutex = obj;
                mutex.unlock(obj2);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            obj = coroutine_suspended;
        }
    }

    private final MobileAccessException errorMapping(int errorCode) {
        AlLog.e("Received an error code of " + errorCode + " from MAH during the retrieve payloads process", new Object[0]);
        if (errorCode == 400) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            return new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.mah_400_error_code_payloads_error_description), companion.getString(R.string.mah_400_error_code_generic_failure_reason), companion.getString(R.string.format_failure_retry_payloads_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 401) {
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            return new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.mah_401_error_code_payloads_error_description), companion2.getString(R.string.mah_401_error_code_generic_failure_reason), companion2.getString(R.string.format_failure_retry_payloads_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 403) {
            Exception exc3 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion3 = StringHelper.INSTANCE;
            return new MobileAccessException(exc3, mobileAccessExceptionType3, companion3.getString(R.string.mah_403_error_code_payloads_error_description), companion3.getString(R.string.mah_403_error_code_generic_failure_reason), companion3.getString(R.string.mah_403_error_code_payloads_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 404) {
            Exception exc4 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType4 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion4 = StringHelper.INSTANCE;
            return new MobileAccessException(exc4, mobileAccessExceptionType4, companion4.getString(R.string.mah_404_error_code_payloads_error_description), companion4.getString(R.string.mah_404_error_code_generic_failure_reason), companion4.getString(R.string.format_failure_retry_payloads_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 415) {
            Exception exc5 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType5 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion5 = StringHelper.INSTANCE;
            return new MobileAccessException(exc5, mobileAccessExceptionType5, companion5.getString(R.string.mah_415_error_code_payloads_error_description), companion5.getString(R.string.mah_415_error_code_failure_reason), companion5.getString(R.string.mah_415_error_code_payloads_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 500) {
            Exception exc6 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType6 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion6 = StringHelper.INSTANCE;
            return new MobileAccessException(exc6, mobileAccessExceptionType6, companion6.getString(R.string.mah_500_error_code_payloads_error_description), companion6.getString(R.string.mah_500_error_code_payloads_failure_reason), companion6.getString(R.string.retry_payloads_operation_recovery_suggestion), null, 32, null);
        }
        Exception exc7 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType7 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion7 = StringHelper.INSTANCE;
        return new MobileAccessException(exc7, mobileAccessExceptionType7, companion7.getString(R.string.mah_unknown_error_code_payloads_error_description), companion7.getString(R.string.mah_unknown_error_code_payloads_failure_reason), companion7.getString(R.string.retry_payloads_operation_recovery_suggestion), null, 32, null);
    }
}
