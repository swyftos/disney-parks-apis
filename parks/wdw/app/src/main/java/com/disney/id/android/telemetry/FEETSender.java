package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.FEETService;
import com.google.gson.Gson;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/disney/id/android/telemetry/FEETSender;", "Lcom/disney/id/android/telemetry/Sender;", "<init>", "()V", "feetService", "Lcom/disney/id/android/network/FEETService;", "getFeetService$IdentitySDK_release", "()Lcom/disney/id/android/network/FEETService;", "setFeetService$IdentitySDK_release", "(Lcom/disney/id/android/network/FEETService;)V", "gson", "Lcom/google/gson/Gson;", "getGson$IdentitySDK_release", "()Lcom/google/gson/Gson;", "setGson$IdentitySDK_release", "(Lcom/google/gson/Gson;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "connectivityMonitor", "Lcom/disney/id/android/network/ConnectivityMonitor;", "getConnectivityMonitor$IdentitySDK_release", "()Lcom/disney/id/android/network/ConnectivityMonitor;", "setConnectivityMonitor$IdentitySDK_release", "(Lcom/disney/id/android/network/ConnectivityMonitor;)V", "send", "Lcom/disney/id/android/telemetry/Sender$SenderResponse;", "events", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/telemetry/TelemetryEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptSend", "request", "Lcom/disney/id/android/telemetry/LogsRequest;", "eventCount", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nFEETSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FEETSender.kt\ncom/disney/id/android/telemetry/FEETSender\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1563#2:116\n1634#2,3:117\n1#3:120\n*S KotlinDebug\n*F\n+ 1 FEETSender.kt\ncom/disney/id/android/telemetry/FEETSender\n*L\n52#1:116\n52#1:117,3\n*E\n"})
public final class FEETSender implements Sender {
    private static final int MAX_SEND_ATTEMPTS = 2;
    private static final int NO_CONNECTION_CODE = -1;
    private static final long RETRY_DELAY_MS = 2000;

    @NotNull
    private static final String TAG = "FEETSender";

    @Inject
    public ConnectivityMonitor connectivityMonitor;

    @Inject
    public FEETService feetService;

    @Inject
    public Gson gson;

    @Inject
    public Stumper stumper;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.telemetry.FEETSender$send$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.telemetry.FEETSender", f = "FEETSender.kt", i = {0, 0, 0, 0, 0}, l = {64}, m = "send", n = {"events", "request", "lastFailure", "attempt", "$i$a$-repeat-FEETSender$send$2"}, s = {"L$0", "L$1", "L$2", "I$2", "I$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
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
            return FEETSender.this.send(null, this);
        }
    }

    public FEETSender() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    private final Sender.SenderResponse attemptSend(LogsRequest request, int eventCount) {
        try {
            Response responseExecute = getFeetService$IdentitySDK_release().sendEvent(request).execute();
            if (responseExecute.isSuccessful()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Batch sent // " + eventCount + " event(s)", null, null, 12, null);
                return Sender.SenderResponse.Success.INSTANCE;
            }
            ResponseBody responseBodyErrorBody = responseExecute.errorBody();
            String str = null;
            if (responseBodyErrorBody != null) {
                try {
                    String strString = responseBodyErrorBody.string();
                    CloseableKt.closeFinally(responseBodyErrorBody, (Throwable) null);
                    str = strString;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(responseBodyErrorBody, th);
                        throw th2;
                    }
                }
            }
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Batch send failed // " + eventCount + " event(s), ERROR: " + str, null, null, 12, null);
            return new Sender.SenderResponse.Failure(responseExecute.code(), str);
        } catch (IOException e) {
            String message = e.getMessage();
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Batch send failed // " + eventCount + " event(s), ERROR: " + message, null, null, 12, null);
            return new Sender.SenderResponse.Failure(-1, message);
        }
    }

    @NotNull
    public final ConnectivityMonitor getConnectivityMonitor$IdentitySDK_release() {
        ConnectivityMonitor connectivityMonitor = this.connectivityMonitor;
        if (connectivityMonitor != null) {
            return connectivityMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityMonitor");
        return null;
    }

    @NotNull
    public final FEETService getFeetService$IdentitySDK_release() {
        FEETService fEETService = this.feetService;
        if (fEETService != null) {
            return fEETService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feetService");
        return null;
    }

    @NotNull
    public final Gson getGson$IdentitySDK_release() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0103  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008f -> B:38:0x00e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e6 -> B:37:0x00e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.telemetry.Sender
    @org.jetbrains.annotations.Nullable
    public java.lang.Object send(@org.jetbrains.annotations.NotNull java.util.List<com.disney.id.android.telemetry.TelemetryEvent> r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.disney.id.android.telemetry.Sender.SenderResponse> r22) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.telemetry.FEETSender.send(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setConnectivityMonitor$IdentitySDK_release(@NotNull ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(connectivityMonitor, "<set-?>");
        this.connectivityMonitor = connectivityMonitor;
    }

    public final void setFeetService$IdentitySDK_release(@NotNull FEETService fEETService) {
        Intrinsics.checkNotNullParameter(fEETService, "<set-?>");
        this.feetService = fEETService;
    }

    public final void setGson$IdentitySDK_release(@NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }
}
