package com.contentsquare.android.sdk;

import android.os.SystemClock;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.http.HttpResponse;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.ConnectionType;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.error.analysis.crash.CrashDataUploader;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nBatchDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatchDispatcher.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/dispatcher/BatchDispatcher\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,68:1\n1295#2,2:69\n*S KotlinDebug\n*F\n+ 1 BatchDispatcher.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/dispatcher/BatchDispatcher\n*L\n32#1:69,2\n*E\n"})
public final class S {

    @NotNull
    public final DeviceInfo a;

    @NotNull
    public final D5 b;

    @NotNull
    public final U c;

    @NotNull
    public final C0288q3 d;

    @NotNull
    public final HttpConnection e;

    @NotNull
    public final Logger f;

    public S(DeviceInfo deviceInfo, D5 d5, U u) {
        C0288q3 c0288q3 = new C0288q3(new V6());
        HttpConnection httpConnection = new HttpConnection();
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(d5, "configuration");
        Intrinsics.checkNotNullParameter(u, "batchStorageProcessor");
        Intrinsics.checkNotNullParameter(c0288q3, "networkTracker");
        Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
        this.a = deviceInfo;
        this.b = d5;
        this.c = u;
        this.d = c0288q3;
        this.e = httpConnection;
        this.f = new Logger("SrEventsDispatcher");
    }

    public final void a() {
        Logger logger;
        String str;
        JsonConfig.SessionReplay sessionReplay;
        U u = this.c;
        u.getClass();
        for (Pair pair : SequencesKt.sequence(new T(u, null))) {
            long jLongValue = ((Number) pair.component1()).longValue();
            T6 t6 = (T6) pair.component2();
            String str2 = t6.a;
            byte[] bArr = t6.b;
            JsonConfig.ProjectConfiguration projectConfig = this.b.b.getProjectConfig();
            boolean z = (projectConfig == null || (sessionReplay = projectConfig.getSessionReplay()) == null || sessionReplay.getRecordViaCellularNetwork()) ? false : true;
            ConnectionType activeConnectionType = this.a.getActiveConnectionType();
            if (z && activeConnectionType != ConnectionType.WIFI) {
                logger = this.f;
                str = "can't send data because connection is not on WIFI";
            } else if (z || activeConnectionType != ConnectionType.OFFLINE) {
                HttpResponse httpResponsePerformPostWithProto$default = HttpConnection.performPostWithProto$default(this.e, str2, bArr, CrashDataUploader.CRASH_EVENT_PROTOBUF_VERSION, null, 8, null);
                if (httpResponsePerformPostWithProto$default.getException() == null) {
                    C0288q3 c0288q3 = this.d;
                    c0288q3.getClass();
                    Intrinsics.checkNotNullParameter(httpResponsePerformPostWithProto$default, "httpResponse");
                    long timeSpentMsec = httpResponsePerformPostWithProto$default.getTimeSpentMsec();
                    c0288q3.e += timeSpentMsec;
                    c0288q3.f = timeSpentMsec;
                    long dataSentBytes = httpResponsePerformPostWithProto$default.getDataSentBytes();
                    c0288q3.c += dataSentBytes;
                    c0288q3.d = dataSentBytes;
                    c0288q3.g++;
                    Logger logger2 = this.f;
                    C0288q3 c0288q4 = this.d;
                    c0288q4.a.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - c0288q4.b;
                    StringBuilder sb = new StringBuilder("statistics of http post private calls:\n\trun from = ");
                    sb.append(jElapsedRealtime);
                    sb.append(" ms\n\tlast request size = ");
                    sb.append(c0288q4.d);
                    sb.append(" bytes\n\ttotal sent = ");
                    sb.append(c0288q4.c);
                    sb.append(" bytes\n\ttotal time spent = ");
                    sb.append(c0288q4.e);
                    sb.append(" ms\n\taverage throughput = ");
                    long j = c0288q4.c;
                    long j2 = c0288q4.e;
                    sb.append(j2 == 0 ? 0L : j / j2);
                    sb.append(" KB/sec\n\tlast request throughput = ");
                    long j3 = c0288q4.d;
                    long j4 = c0288q4.f;
                    sb.append(j4 == 0 ? 0L : j3 / j4);
                    sb.append(" KB/sec\n\tdata usage = ");
                    long j5 = jElapsedRealtime / 60;
                    sb.append(j5 != 0 ? c0288q4.c / j5 : 0L);
                    sb.append(" KB/min\n\ttotal number of requests = ");
                    sb.append(c0288q4.g);
                    logger2.d(sb.toString());
                    this.c.a(jLongValue);
                }
            } else {
                logger = this.f;
                str = "can't send data because mobile connection is not available";
            }
            logger.i(str);
        }
    }
}
