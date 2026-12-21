package com.couchbase.lite;

import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.couchbase.lite.internal.ReplicatorWorker;
import com.couchbase.lite.internal.core.C4Constants;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkManagerReplication.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\tH\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0016J,\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0017"}, d2 = {"Lcom/couchbase/lite/WorkManagerReplicatorFactory;", "", "tag", "", "getTag", "()Ljava/lang/String;", "buildRequest", "", "req", "Landroidx/work/WorkRequest$Builder;", "getConfig", "Lcom/couchbase/lite/WorkManagerReplicatorConfiguration;", "oneTimeWorkRequestBuilder", "Landroidx/work/OneTimeWorkRequest$Builder;", "periodicWorkRequestBuilder", "Landroidx/work/PeriodicWorkRequest$Builder;", "repeatInterval", "Ljava/time/Duration;", "flexInterval", "", "repeatIntervalTimeUnit", "Ljava/util/concurrent/TimeUnit;", "flexIntervalTimeUnit", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface WorkManagerReplicatorFactory {
    WorkManagerReplicatorConfiguration getConfig();

    String getTag();

    OneTimeWorkRequest.Builder oneTimeWorkRequestBuilder();

    PeriodicWorkRequest.Builder periodicWorkRequestBuilder(long repeatInterval, TimeUnit repeatIntervalTimeUnit, long flexInterval, TimeUnit flexIntervalTimeUnit);

    PeriodicWorkRequest.Builder periodicWorkRequestBuilder(Duration repeatInterval, Duration flexInterval);

    /* JADX INFO: compiled from: WorkManagerReplication.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nWorkManagerReplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkManagerReplication.kt\ncom/couchbase/lite/WorkManagerReplicatorFactory$DefaultImpls\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n+ 3 PeriodicWorkRequest.kt\nandroidx/work/PeriodicWorkRequestKt\n*L\n1#1,213:1\n104#2:214\n253#3:215\n233#3,6:216\n*S KotlinDebug\n*F\n+ 1 WorkManagerReplication.kt\ncom/couchbase/lite/WorkManagerReplicatorFactory$DefaultImpls\n*L\n66#1:214\n75#1:215\n86#1:216,6\n*E\n"})
    public static final class DefaultImpls {
        public static /* synthetic */ PeriodicWorkRequest.Builder periodicWorkRequestBuilder$default(WorkManagerReplicatorFactory workManagerReplicatorFactory, Duration duration, Duration duration2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: periodicWorkRequestBuilder");
            }
            if ((i & 2) != 0) {
                duration2 = duration;
            }
            return workManagerReplicatorFactory.periodicWorkRequestBuilder(duration, duration2);
        }

        public static /* synthetic */ PeriodicWorkRequest.Builder periodicWorkRequestBuilder$default(WorkManagerReplicatorFactory workManagerReplicatorFactory, long j, TimeUnit timeUnit, long j2, TimeUnit timeUnit2, int i, Object obj) {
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

        private static void buildRequest(WorkManagerReplicatorFactory workManagerReplicatorFactory, WorkRequest.Builder<?, ?> builder) {
            WorkRequest.Builder builderAddTag = builder.addTag(workManagerReplicatorFactory.getTag());
            Data dataBuild = new Data.Builder().putString(ReplicatorWorker.KEY_REPLICATOR, workManagerReplicatorFactory.getClass().getCanonicalName()).build();
            Intrinsics.checkNotNullExpressionValue(dataBuild, "build(...)");
            builderAddTag.setInputData(dataBuild);
        }

        public static OneTimeWorkRequest.Builder oneTimeWorkRequestBuilder(WorkManagerReplicatorFactory workManagerReplicatorFactory) {
            OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(ReplicatorWorker.class);
            buildRequest(workManagerReplicatorFactory, builder);
            return builder;
        }

        public static PeriodicWorkRequest.Builder periodicWorkRequestBuilder(WorkManagerReplicatorFactory workManagerReplicatorFactory, Duration duration, Duration duration2) {
            Intrinsics.checkNotNullParameter(duration, "repeatInterval");
            Intrinsics.checkNotNullParameter(duration2, "flexInterval");
            PeriodicWorkRequest.Builder builder = new PeriodicWorkRequest.Builder(ReplicatorWorker.class, duration, duration2);
            buildRequest(workManagerReplicatorFactory, builder);
            return builder;
        }

        public static PeriodicWorkRequest.Builder periodicWorkRequestBuilder(WorkManagerReplicatorFactory workManagerReplicatorFactory, long j, TimeUnit timeUnit, long j2, TimeUnit timeUnit2) {
            Intrinsics.checkNotNullParameter(timeUnit, "repeatIntervalTimeUnit");
            Intrinsics.checkNotNullParameter(timeUnit2, "flexIntervalTimeUnit");
            PeriodicWorkRequest.Builder builder = new PeriodicWorkRequest.Builder(ReplicatorWorker.class, j, timeUnit, j2, timeUnit2);
            buildRequest(workManagerReplicatorFactory, builder);
            return builder;
        }
    }
}
