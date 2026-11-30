package com.disney.wdpro.lambdareportinglib.work;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.b0;
import androidx.work.d0;
import androidx.work.e;
import androidx.work.f;
import androidx.work.m;
import androidx.work.t0;
import androidx.work.z;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.AnalyticEvent;
import sy.AnalyticEventBatchUpdate;
import sy.c;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/lambdareportinglib/work/AnalyticEnqueueWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "Lry/a;", "analyticsRepository", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lry/a;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lsy/a;", "analyticEvents", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "b", "(Ljava/util/List;)V", "Lsy/b;", "batch", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "batchId", "c", "(Ljava/util/List;Ljava/lang/String;)V", "Landroidx/work/z$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lry/a;", "Companion", "a", "lambdareporting_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticEnqueueWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticEnqueueWorker.kt\ncom/disney/wdpro/lambdareportinglib/work/AnalyticEnqueueWorker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n+ 4 Data.kt\nandroidx/work/DataKt\n*L\n1#1,65:1\n774#2:66\n865#2,2:67\n1869#2:69\n1563#2:70\n1634#2,3:71\n1870#2:74\n105#3:75\n31#4,5:76\n*S KotlinDebug\n*F\n+ 1 AnalyticEnqueueWorker.kt\ncom/disney/wdpro/lambdareportinglib/work/AnalyticEnqueueWorker\n*L\n33#1:66\n33#1:67,2\n40#1:69\n42#1:70\n42#1:71,3\n40#1:74\n53#1:75\n54#1:76,5\n*E\n"})
public final class AnalyticEnqueueWorker extends CoroutineWorker {
    private static final int MAX_RECORDS_PER_BATCH = 30;

    @NotNull
    private final ry.a analyticsRepository;

    @NotNull
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticEnqueueWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull ry.a aVar) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "params");
        Intrinsics.checkNotNullParameter(aVar, "analyticsRepository");
        this.context = context;
        this.analyticsRepository = aVar;
    }

    private final void b(List<AnalyticEvent> analyticEvents) {
        for (List list : CollectionsKt.chunked(analyticEvents, MAX_RECORDS_PER_BATCH)) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new AnalyticEventBatchUpdate(((AnalyticEvent) it.next()).getEventId(), string, c.PENDING));
            }
            c(arrayList, string);
        }
    }

    private final void c(List<AnalyticEventBatchUpdate> batch, String batchId) {
        this.analyticsRepository.g(batch);
        d0.a aVar = new d0.a(AnalyticsUploadWorker.class);
        Pair[] pairArr = {TuplesKt.to(AnalyticsUploadWorker.INPUT_DATA_BATCH_ID, batchId)};
        f.a aVar2 = new f.a();
        Pair pair = pairArr[0];
        aVar2.b((String) pair.getFirst(), pair.getSecond());
        t0.a.a(this.context).h(batchId, m.KEEP, aVar.m(aVar2.a()).j(new e.a().b(b0.CONNECTED).a()).a(batchId).b());
    }

    @Nullable
    public Object doWork(@NotNull Continuation<? super z.a> continuation) {
        List<AnalyticEvent> listC = this.analyticsRepository.c("NO_BATCH_ID");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((AnalyticEvent) obj).getUploadState() == c.FAILED) {
                arrayList.add(obj);
            }
        }
        b(arrayList);
        z.a aVarD = z.a.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "success(...)");
        return aVarD;
    }
}
