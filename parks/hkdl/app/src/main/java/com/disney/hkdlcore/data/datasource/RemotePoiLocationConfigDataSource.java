package com.disney.hkdlcore.data.datasource;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.moshi.q;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/hkdlcore/data/datasource/RemotePoiLocationConfigDataSource;", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "getPoiLocationConfig", "Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeFileInLocalStorage", C4Constants.LogDomain.DEFAULT, "poiLocationConfig", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nRemotePoiLocationConfigDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemotePoiLocationConfigDataSource.kt\ncom/disney/hkdlcore/data/datasource/RemotePoiLocationConfigDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n*L\n1#1,54:1\n3#2:55\n*S KotlinDebug\n*F\n+ 1 RemotePoiLocationConfigDataSource.kt\ncom/disney/hkdlcore/data/datasource/RemotePoiLocationConfigDataSource\n*L\n32#1:55\n*E\n"})
public final class RemotePoiLocationConfigDataSource {
    public static final int $stable = 8;
    private final Context context;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: com.disney.hkdlcore.data.datasource.RemotePoiLocationConfigDataSource$getPoiLocationConfig$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.data.datasource.RemotePoiLocationConfigDataSource", f = "RemotePoiLocationConfigDataSource.kt", i = {0}, l = {21}, m = "getPoiLocationConfig", n = {"url"}, s = {"L$0"}, v = 1)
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
            return RemotePoiLocationConfigDataSource.this.getPoiLocationConfig(null, this);
        }
    }

    @Inject
    public RemotePoiLocationConfigDataSource(Context context, NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.context = context;
        this.networkManager = networkManager;
    }

    private final void writeFileInLocalStorage(String url, PoiLocationConfig poiLocationConfig) {
        String json = GsonInstrumentation.toJson(new Gson(), poiLocationConfig);
        LocalFileUtils localFileUtils = LocalFileUtils.INSTANCE;
        Context context = this.context;
        String fileNameFromString = HKDLCommonResourceManager.ResourcePath.INSTANCE.getFileNameFromString(url);
        Intrinsics.checkNotNull(json);
        localFileUtils.writeFile(context, fileNameFromString, json);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getPoiLocationConfig(String str, Continuation<? super PoiLocationConfig> continuation) throws NoWhenBranchMatchedException, CustomError {
        AnonymousClass1 anonymousClass1;
        String str2;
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
            NetworkDomain networkDomain = NetworkDomain.NONE;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            Object objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, str, hTTPMethod, (3650 & 16) != 0 ? null : null, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, PoiLocationConfig.class, PoiLocationConfig.class, (3650 & 512) != 0, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj2) {
                    return NetworkManager.request$lambda$0((q.b) obj2);
                }
            } : null, anonymousClass1);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRequest;
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
        if (httpResult instanceof HttpResult.Success) {
            PoiLocationConfig poiLocationConfig = (PoiLocationConfig) ((HttpResult.Success) httpResult).getData();
            Intrinsics.checkNotNull(poiLocationConfig, "null cannot be cast to non-null type kotlin.Any");
            if (poiLocationConfig == null) {
                throw new GenericError(null, null, null, null, 15, null);
            }
            writeFileInLocalStorage(str2, poiLocationConfig);
            return poiLocationConfig;
        }
        if (!(httpResult instanceof HttpResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        CustomError exception = ((HttpResult.Failure) httpResult).getException();
        if (exception != null) {
            throw exception;
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
