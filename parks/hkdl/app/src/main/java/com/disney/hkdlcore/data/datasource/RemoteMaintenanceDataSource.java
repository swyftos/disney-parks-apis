package com.disney.hkdlcore.data.datasource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.MaintenanceResponse;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.squareup.moshi.q;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/RemoteMaintenanceDataSource;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;Lqm/n;)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomain", C4Constants.LogDomain.DEFAULT, "maintenanceUrl", "(Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "getMaintenance", "(Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "Lqm/n;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RemoteMaintenanceDataSource {
    public static final int $stable = 8;
    private final n crashHelper;
    private final NetworkManager networkManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MaintenanceDomain.values().length];
            try {
                iArr[MaintenanceDomain.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MaintenanceDomain.PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MaintenanceDomain.COMMERCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MaintenanceDomain.RESERVATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MaintenanceDomain.AR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MaintenanceDomain.FULFILLMENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.data.datasource.RemoteMaintenanceDataSource$getMaintenance$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.data.datasource.RemoteMaintenanceDataSource", f = "RemoteMaintenanceDataSource.kt", i = {0}, l = {20}, m = "getMaintenance", n = {"maintenanceDomain"}, s = {"L$0"}, v = 1)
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
            return RemoteMaintenanceDataSource.this.getMaintenance(null, this);
        }
    }

    @Inject
    public RemoteMaintenanceDataSource(NetworkManager networkManager, n nVar) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.networkManager = networkManager;
        this.crashHelper = nVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String maintenanceUrl(MaintenanceDomain maintenanceDomain) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[maintenanceDomain.ordinal()]) {
            case 1:
                return "/hkdl-mobile/core/config.json";
            case 2:
                return "/hkdl-mobile/profile/config.json";
            case 3:
                return "/hkdl-mobile/commerce/config.json";
            case 4:
                return "/hkdl-mobile/reservation/config.json";
            case 5:
                return "/hkdl-mobile/ar/config.json";
            case 6:
                return "/hkdl-mobile/fulfillment/config.json";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getMaintenance(MaintenanceDomain maintenanceDomain, Continuation<? super Boolean> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        MaintenanceDomain maintenanceDomain2;
        Throwable error;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.WEBC_STORE;
            String strMaintenanceUrl = maintenanceUrl(maintenanceDomain);
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            anonymousClass1.L$0 = maintenanceDomain;
            anonymousClass1.label = 1;
            Object objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, strMaintenanceUrl, hTTPMethod, (3650 & 16) != 0 ? null : null, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, MaintenanceResponse.class, MaintenanceResponse.class, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : null, anonymousClass1);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRequest;
            maintenanceDomain2 = maintenanceDomain;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            maintenanceDomain2 = (MaintenanceDomain) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
        if (httpResult instanceof HttpResult.Success) {
            return Boxing.boxBoolean(((MaintenanceResponse) ((HttpResult.Success) httpResult).getData()).isMaintenance());
        }
        if (!(httpResult instanceof HttpResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        HttpResult.Failure failure = (HttpResult.Failure) httpResult;
        CustomError exception = failure.getException();
        Throwable error2 = exception != null ? exception.getError() : null;
        CustomError exception2 = failure.getException();
        this.crashHelper.recordHandledException(new Exception("Maintenance " + maintenanceDomain2 + " error=" + error2 + "; message=" + ((exception2 == null || (error = exception2.getError()) == null) ? null : error.getMessage())));
        return null;
    }
}
