package com.allegion.accesssdk.actions;

import com.allegion.accesshub.api.MAHAPIService;
import com.allegion.accesshub.models.GetRightsMAHResponse;
import com.allegion.accesshub.services.RightsService;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.enums.AlSdkEnvironment;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.RightsProvidable;
import com.allegion.accesssdk.models.BLEConnectedAccountRight;
import com.allegion.accesssdk.models.BLERight;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.KotlinExtensions;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/allegion/accesssdk/actions/RightsProvider;", "Lcom/allegion/accesssdk/interfaces/RightsProvidable;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "dateToISO", "", "date", "Ljava/util/Date;", "errorMapping", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "errorCode", "", "filterRightsByType", "", "Lcom/allegion/accesshub/models/GetRightsMAHResponse;", "rights", "([Lcom/allegion/accesshub/models/GetRightsMAHResponse;)[Lcom/allegion/accesshub/models/GetRightsMAHResponse;", "retrieveRights", "Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;", "accountID", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRightsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RightsProvider.kt\ncom/allegion/accesssdk/actions/RightsProvider\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,139:1\n120#2,8:140\n129#2:154\n11065#3:148\n11400#3,3:149\n3792#3:155\n4307#3,2:156\n37#4,2:152\n37#4,2:158\n*S KotlinDebug\n*F\n+ 1 RightsProvider.kt\ncom/allegion/accesssdk/actions/RightsProvider\n*L\n35#1:140,8\n35#1:154\n46#1:148\n46#1:149,3\n80#1:155\n80#1:156,2\n55#1:152,2\n82#1:158,2\n*E\n"})
public final class RightsProvider implements RightsProvidable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String ISO_8601_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";

    @NotNull
    private final Mutex mutex;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.RightsProvider$retrieveRights$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.RightsProvider", f = "RightsProvider.kt", i = {0, 0, 0, 1, 1}, l = {145, 42}, m = "retrieveRights", n = {"this", "accountID", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RightsProvider.this.retrieveRights(null, this);
        }
    }

    public RightsProvider(@NotNull SDKConfiguration sDKConfiguration) {
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.sdkConfiguration = sDKConfiguration;
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/accesssdk/actions/RightsProvider$Companion;", "", "()V", "ISO_8601_FORMAT", "", "getISO_8601_FORMAT", "()Ljava/lang/String;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final String getISO_8601_FORMAT() {
            return RightsProvider.ISO_8601_FORMAT;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00aa A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:13:0x0037, B:30:0x00a0, B:32:0x00aa, B:34:0x00c4, B:38:0x00dd, B:37:0x00d9, B:39:0x00e9, B:42:0x00f5, B:43:0x00fd), top: B:52:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4 A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:13:0x0037, B:30:0x00a0, B:32:0x00aa, B:34:0x00c4, B:38:0x00dd, B:37:0x00d9, B:39:0x00e9, B:42:0x00f5, B:43:0x00fd), top: B:52:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9 A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:13:0x0037, B:30:0x00a0, B:32:0x00aa, B:34:0x00c4, B:38:0x00dd, B:37:0x00d9, B:39:0x00e9, B:42:0x00f5, B:43:0x00fd), top: B:52:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5 A[Catch: all -> 0x003b, Exception -> 0x003e, TRY_ENTER, TryCatch #0 {Exception -> 0x003e, blocks: (B:13:0x0037, B:30:0x00a0, B:32:0x00aa, B:34:0x00c4, B:38:0x00dd, B:37:0x00d9, B:39:0x00e9, B:42:0x00f5, B:43:0x00fd), top: B:52:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00aa, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // com.allegion.accesssdk.interfaces.RightsProvidable
    @Nullable
    public Object retrieveRights(@NotNull UUID uuid, @NotNull Continuation<? super BLEConnectedAccountRight[]> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        UUID uuid2;
        Object serviceInstance;
        Exception exc;
        Mutex mutex2;
        Response response;
        GetRightsMAHResponse[] getRightsMAHResponseArr;
        String strDateToISO;
        GetRightsMAHResponse[] getRightsMAHResponseArrFilterRightsByType;
        ArrayList arrayList;
        int i;
        Map attributes;
        RightsProvider rightsProvider = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = rightsProvider.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = rightsProvider.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Mutex coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(obj);
                        mutex = rightsProvider.mutex;
                        anonymousClass1.L$0 = rightsProvider;
                        uuid2 = uuid;
                        anonymousClass1.L$1 = uuid2;
                        anonymousClass1.L$2 = mutex;
                        anonymousClass1.label = 1;
                        if (mutex.lock((Object) null, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutex2 = (Mutex) anonymousClass1.L$1;
                            rightsProvider = (RightsProvider) anonymousClass1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                response = (Response) obj;
                                getRightsMAHResponseArr = (GetRightsMAHResponse[]) response.body();
                                if (getRightsMAHResponseArr != null) {
                                    strDateToISO = rightsProvider.dateToISO(new Date());
                                    Intrinsics.checkNotNull(getRightsMAHResponseArr);
                                    getRightsMAHResponseArrFilterRightsByType = rightsProvider.filterRightsByType(getRightsMAHResponseArr);
                                    arrayList = new ArrayList(getRightsMAHResponseArrFilterRightsByType.length);
                                    for (GetRightsMAHResponse getRightsMAHResponse : getRightsMAHResponseArrFilterRightsByType) {
                                        UUID connectedAccountId = getRightsMAHResponse.getConnectedAccountId();
                                        UUID id = getRightsMAHResponse.getId();
                                        attributes = getRightsMAHResponse.getAttributes();
                                        if (attributes != null) {
                                            attributes = MapsKt.emptyMap();
                                        }
                                        arrayList.add(new BLEConnectedAccountRight(connectedAccountId, new BLERight(id, attributes, strDateToISO)));
                                    }
                                    BLEConnectedAccountRight[] bLEConnectedAccountRightArr = (BLEConnectedAccountRight[]) arrayList.toArray(new BLEConnectedAccountRight[0]);
                                    mutex2.unlock((Object) null);
                                    return bLEConnectedAccountRightArr;
                                }
                                throw rightsProvider.errorMapping(response.code());
                            } catch (Exception e) {
                                exc = e;
                                AlLog.e("Failed to retrieve rights from server", new Object[0]);
                                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                                StringHelper.Companion companion = StringHelper.INSTANCE;
                                throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.retrieve_ble_rights_failed_error_description), companion.getString(R.string.retrieve_rights_from_server_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
                            }
                        }
                        Mutex mutex3 = (Mutex) anonymousClass1.L$2;
                        uuid2 = (UUID) anonymousClass1.L$1;
                        RightsProvider rightsProvider2 = (RightsProvider) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutex = mutex3;
                        rightsProvider = rightsProvider2;
                    }
                    Call<GetRightsMAHResponse[]> callAccessRights = ((RightsService) serviceInstance).accessRights(uuid2);
                    anonymousClass1.L$0 = rightsProvider;
                    anonymousClass1.L$1 = mutex;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    Object objAwaitResponse = KotlinExtensions.awaitResponse(callAccessRights, anonymousClass1);
                    if (objAwaitResponse == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex2 = mutex;
                    obj = objAwaitResponse;
                    response = (Response) obj;
                    getRightsMAHResponseArr = (GetRightsMAHResponse[]) response.body();
                    if (getRightsMAHResponseArr != null) {
                        strDateToISO = rightsProvider.dateToISO(new Date());
                        Intrinsics.checkNotNull(getRightsMAHResponseArr);
                        getRightsMAHResponseArrFilterRightsByType = rightsProvider.filterRightsByType(getRightsMAHResponseArr);
                        arrayList = new ArrayList(getRightsMAHResponseArrFilterRightsByType.length);
                        while (i < r4) {
                            UUID connectedAccountId2 = getRightsMAHResponse.getConnectedAccountId();
                            UUID id2 = getRightsMAHResponse.getId();
                            attributes = getRightsMAHResponse.getAttributes();
                            if (attributes != null) {
                                attributes = MapsKt.emptyMap();
                            }
                            arrayList.add(new BLEConnectedAccountRight(connectedAccountId2, new BLERight(id2, attributes, strDateToISO)));
                        }
                        BLEConnectedAccountRight[] bLEConnectedAccountRightArr2 = (BLEConnectedAccountRight[]) arrayList.toArray(new BLEConnectedAccountRight[0]);
                        mutex2.unlock((Object) null);
                        return bLEConnectedAccountRightArr2;
                    }
                    throw rightsProvider.errorMapping(response.code());
                } catch (Exception e2) {
                    exc = e2;
                    AlLog.e("Failed to retrieve rights from server", new Object[0]);
                    MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
                    StringHelper.Companion companion2 = StringHelper.INSTANCE;
                    throw new MobileAccessException(exc, mobileAccessExceptionType2, companion2.getString(R.string.retrieve_ble_rights_failed_error_description), companion2.getString(R.string.retrieve_rights_from_server_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
                }
                serviceInstance = MAHAPIService.getServiceInstance(AlSdkEnvironment.INSTANCE.getCurrent(), RightsService.class, rightsProvider.sdkConfiguration.getHubConfiguration());
                Intrinsics.checkNotNull(serviceInstance, "null cannot be cast to non-null type com.allegion.accesshub.services.RightsService");
            } catch (Throwable th) {
                th = th;
                coroutine_suspended = mutex;
                coroutine_suspended.unlock((Object) null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final String dateToISO(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ISO_8601_FORMAT, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final MobileAccessException errorMapping(int errorCode) {
        AlLog.e("Received an error code of " + errorCode + " from MAH during the rights process", new Object[0]);
        if (errorCode == 400) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            return new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.mah_400_error_code_rights_error_description), companion.getString(R.string.mah_400_error_code_generic_failure_reason), companion.getString(R.string.format_failure_retry_rights_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 401) {
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            return new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.mah_401_error_code_rights_error_description), companion2.getString(R.string.mah_401_error_code_generic_failure_reason), companion2.getString(R.string.format_failure_retry_rights_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 403) {
            Exception exc3 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion3 = StringHelper.INSTANCE;
            return new MobileAccessException(exc3, mobileAccessExceptionType3, companion3.getString(R.string.mah_403_error_code_rights_error_description), companion3.getString(R.string.mah_403_error_code_generic_failure_reason), companion3.getString(R.string.mah_403_error_code_rights_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 404) {
            Exception exc4 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType4 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion4 = StringHelper.INSTANCE;
            return new MobileAccessException(exc4, mobileAccessExceptionType4, companion4.getString(R.string.mah_404_error_code_rights_error_description), companion4.getString(R.string.mah_404_error_code_generic_failure_reason), companion4.getString(R.string.format_failure_retry_rights_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 415) {
            Exception exc5 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType5 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion5 = StringHelper.INSTANCE;
            return new MobileAccessException(exc5, mobileAccessExceptionType5, companion5.getString(R.string.mah_415_error_code_rights_error_description), companion5.getString(R.string.mah_415_error_code_failure_reason), companion5.getString(R.string.mah_415_error_code_rights_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 500) {
            Exception exc6 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType6 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion6 = StringHelper.INSTANCE;
            return new MobileAccessException(exc6, mobileAccessExceptionType6, companion6.getString(R.string.mah_500_error_code_rights_error_description), companion6.getString(R.string.mah_500_error_code_rights_failure_reason), companion6.getString(R.string.retry_rights_operation_recovery_suggestion), null, 32, null);
        }
        Exception exc7 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType7 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion7 = StringHelper.INSTANCE;
        return new MobileAccessException(exc7, mobileAccessExceptionType7, companion7.getString(R.string.mah_unknown_error_code_rights_error_description), companion7.getString(R.string.mah_unknown_error_code_rights_failure_reason), companion7.getString(R.string.retry_rights_operation_recovery_suggestion), null, 32, null);
    }

    private final GetRightsMAHResponse[] filterRightsByType(GetRightsMAHResponse[] rights) {
        ArrayList arrayList = new ArrayList();
        for (GetRightsMAHResponse getRightsMAHResponse : rights) {
            if (ArraysKt.contains(getRightsMAHResponse.getPayloadTypes(), "BLE_Platinum")) {
                arrayList.add(getRightsMAHResponse);
            }
        }
        return (GetRightsMAHResponse[]) arrayList.toArray(new GetRightsMAHResponse[0]);
    }
}
