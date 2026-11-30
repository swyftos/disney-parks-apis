package ak;

import android.os.SystemClock;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nBatchDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatchDispatcher.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/dispatcher/BatchDispatcher\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,70:1\n1295#2,2:71\n*S KotlinDebug\n*F\n+ 1 BatchDispatcher.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/dispatcher/BatchDispatcher\n*L\n33#1:71,2\n*E\n"})
public final class ta {

    @NotNull
    public final fj.e a;

    @NotNull
    public final ah b;

    @NotNull
    public final rb c;

    @NotNull
    public final q3 d;

    @NotNull
    public final bj.a e;

    @NotNull
    public final cj.c f;

    public ta(fj.e eVar, ah ahVar, rb rbVar) {
        q3 q3Var = new q3(new e5());
        bj.a aVar = new bj.a();
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(ahVar, "configuration");
        Intrinsics.checkNotNullParameter(rbVar, "batchStorageProcessor");
        Intrinsics.checkNotNullParameter(q3Var, "networkTracker");
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        this.a = eVar;
        this.b = ahVar;
        this.c = rbVar;
        this.d = q3Var;
        this.e = aVar;
        this.f = new cj.c("SrEventsDispatcher");
    }

    public final void a() {
        JsonConfig.SessionReplay sessionReplay;
        rb rbVar = this.c;
        rbVar.getClass();
        for (Pair pair : SequencesKt.sequence(new gb(rbVar, null))) {
            long jLongValue = ((Number) pair.component1()).longValue();
            e4 e4Var = (e4) pair.component2();
            String str = e4Var.a;
            byte[] bArr = e4Var.b;
            JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b.b();
            boolean z = (projectConfigurationB == null || (sessionReplay = projectConfigurationB.getSessionReplay()) == null || sessionReplay.getRecordViaCellularNetwork()) ? false : true;
            fj.d dVarC = this.a.c();
            if (z && dVarC != fj.d.WIFI) {
                this.f.j("can't send data because connection is not on WIFI");
            } else if (z || dVarC != fj.d.OFFLINE) {
                bj.d dVarI = bj.a.i(this.e, str, bArr, "1", null, 8, null);
                Throwable exception = dVarI.getException();
                if (exception == null) {
                    q3 q3Var = this.d;
                    q3Var.getClass();
                    Intrinsics.checkNotNullParameter(dVarI, "httpResponse");
                    long timeSpentMsec = dVarI.getTimeSpentMsec();
                    q3Var.e += timeSpentMsec;
                    q3Var.f = timeSpentMsec;
                    long dataSentBytes = dVarI.getDataSentBytes();
                    q3Var.c += dataSentBytes;
                    q3Var.d = dataSentBytes;
                    q3Var.g++;
                    cj.c cVar = this.f;
                    q3 q3Var2 = this.d;
                    e5 e5Var = q3Var2.a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - q3Var2.b;
                    StringBuilder sb = new StringBuilder("statistics of http post private calls:\n\trun from = ");
                    sb.append(jElapsedRealtime);
                    sb.append(" ms\n\tlast request size = ");
                    sb.append(q3Var2.d);
                    sb.append(" bytes\n\ttotal sent = ");
                    sb.append(q3Var2.c);
                    sb.append(" bytes\n\ttotal time spent = ");
                    sb.append(q3Var2.e);
                    sb.append(" ms\n\taverage throughput = ");
                    long j = q3Var2.c;
                    long j2 = q3Var2.e;
                    sb.append(j2 == 0 ? 0L : j / j2);
                    sb.append(" KB/sec\n\tlast request throughput = ");
                    long j3 = q3Var2.d;
                    long j4 = q3Var2.f;
                    sb.append(j4 == 0 ? 0L : j3 / j4);
                    sb.append(" KB/sec\n\tdata usage = ");
                    long j5 = jElapsedRealtime / 60;
                    sb.append(j5 != 0 ? q3Var2.c / j5 : 0L);
                    sb.append(" KB/min\n\ttotal number of requests = ");
                    sb.append(q3Var2.g);
                    cVar.f(sb.toString());
                    this.c.a(jLongValue);
                } else {
                    wd.a(this.f, "network error, can't send batch", exception);
                }
            } else {
                this.f.j("can't send data because mobile connection is not available");
            }
        }
    }
}
