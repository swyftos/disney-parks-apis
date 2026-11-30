package com.couchbase.lite;

import com.couchbase.lite.internal.ReplicatorWorker;
import com.couchbase.lite.internal.core.C4Constants;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ3\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\n\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\f\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/couchbase/lite/WorkManagerReplicatorFactory;", C4Constants.LogDomain.DEFAULT, "Lcom/couchbase/lite/WorkManagerReplicatorConfiguration;", "getConfig", "()Lcom/couchbase/lite/WorkManagerReplicatorConfiguration;", "Landroidx/work/d0$a;", "oneTimeWorkRequestBuilder", "()Landroidx/work/d0$a;", "Ljava/time/Duration;", "repeatInterval", "flexInterval", "Landroidx/work/k0$a;", "periodicWorkRequestBuilder", "(Ljava/time/Duration;Ljava/time/Duration;)Landroidx/work/k0$a;", C4Constants.LogDomain.DEFAULT, "Ljava/util/concurrent/TimeUnit;", "repeatIntervalTimeUnit", "flexIntervalTimeUnit", "(JLjava/util/concurrent/TimeUnit;JLjava/util/concurrent/TimeUnit;)Landroidx/work/k0$a;", "Landroidx/work/u0$a;", "req", C4Constants.LogDomain.DEFAULT, "buildRequest", "(Landroidx/work/u0$a;)V", C4Constants.LogDomain.DEFAULT, "getTag", "()Ljava/lang/String;", "tag", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface WorkManagerReplicatorFactory {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nWorkManagerReplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkManagerReplication.kt\ncom/couchbase/lite/WorkManagerReplicatorFactory$DefaultImpls\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n+ 3 PeriodicWorkRequest.kt\nandroidx/work/PeriodicWorkRequestKt\n*L\n1#1,213:1\n104#2:214\n253#3:215\n233#3,6:216\n*S KotlinDebug\n*F\n+ 1 WorkManagerReplication.kt\ncom/couchbase/lite/WorkManagerReplicatorFactory$DefaultImpls\n*L\n66#1:214\n75#1:215\n86#1:216,6\n*E\n"})
    public static final class DefaultImpls {
        private static void buildRequest(WorkManagerReplicatorFactory workManagerReplicatorFactory, androidx.work.u0.a<?, ?> aVar) {
            androidx.work.u0.a aVarA = aVar.a(workManagerReplicatorFactory.getTag());
            androidx.work.f fVarA = new androidx.work.f.a().i(ReplicatorWorker.KEY_REPLICATOR, workManagerReplicatorFactory.getClass().getCanonicalName()).a();
            Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
            aVarA.m(fVarA);
        }

        @NotNull
        public static androidx.work.d0.a oneTimeWorkRequestBuilder(@NotNull WorkManagerReplicatorFactory workManagerReplicatorFactory) {
            androidx.work.d0.a aVar = new androidx.work.d0.a(ReplicatorWorker.class);
            buildRequest(workManagerReplicatorFactory, aVar);
            return aVar;
        }

        @NotNull
        public static androidx.work.k0.a periodicWorkRequestBuilder(@NotNull WorkManagerReplicatorFactory workManagerReplicatorFactory, @NotNull Duration duration, @NotNull Duration duration2) {
            Intrinsics.checkNotNullParameter(duration, "repeatInterval");
            Intrinsics.checkNotNullParameter(duration2, "flexInterval");
            androidx.work.k0.a aVar = new androidx.work.k0.a(ReplicatorWorker.class, duration, duration2);
            buildRequest(workManagerReplicatorFactory, aVar);
            return aVar;
        }

        public static /* synthetic */ androidx.work.k0.a periodicWorkRequestBuilder$default(WorkManagerReplicatorFactory workManagerReplicatorFactory, Duration duration, Duration duration2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: periodicWorkRequestBuilder");
            }
            if ((i & 2) != 0) {
                duration2 = duration;
            }
            return workManagerReplicatorFactory.periodicWorkRequestBuilder(duration, duration2);
        }

        public static /* synthetic */ androidx.work.k0.a periodicWorkRequestBuilder$default(WorkManagerReplicatorFactory workManagerReplicatorFactory, long j, TimeUnit timeUnit, long j2, TimeUnit timeUnit2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: periodicWorkRequestBuilder");
            }
            if ((i & 4) != 0) {
                j2 = j;
            }
            if ((i & 8) != 0) {
                timeUnit2 = timeUnit;
            }
            return workManagerReplicatorFactory.periodicWorkRequestBuilder(j, timeUnit, j2, timeUnit2);
        }

        @NotNull
        public static androidx.work.k0.a periodicWorkRequestBuilder(@NotNull WorkManagerReplicatorFactory workManagerReplicatorFactory, long j, @NotNull TimeUnit timeUnit, long j2, @NotNull TimeUnit timeUnit2) {
            Intrinsics.checkNotNullParameter(timeUnit, "repeatIntervalTimeUnit");
            Intrinsics.checkNotNullParameter(timeUnit2, "flexIntervalTimeUnit");
            androidx.work.k0.a aVar = new androidx.work.k0.a(ReplicatorWorker.class, j, timeUnit, j2, timeUnit2);
            buildRequest(workManagerReplicatorFactory, aVar);
            return aVar;
        }
    }

    @Nullable
    WorkManagerReplicatorConfiguration getConfig();

    @NotNull
    String getTag();

    @NotNull
    androidx.work.d0.a oneTimeWorkRequestBuilder();

    @NotNull
    androidx.work.k0.a periodicWorkRequestBuilder(long repeatInterval, @NotNull TimeUnit repeatIntervalTimeUnit, long flexInterval, @NotNull TimeUnit flexIntervalTimeUnit);

    @NotNull
    androidx.work.k0.a periodicWorkRequestBuilder(@NotNull Duration repeatInterval, @NotNull Duration flexInterval);
}
