package co.ujet.android.commons.libs.graffiti;

import android.graphics.Bitmap;
import co.ujet.android.commons.libs.graffiti.cache.BitmapCache;
import co.ujet.android.commons.libs.graffiti.cache.BitmapMemCache;
import co.ujet.android.commons.libs.graffiti.decoder.BitmapDecoder;
import co.ujet.android.commons.libs.graffiti.loader.ImageLoader;
import co.ujet.android.commons.util.MainLooper;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bJ\t\u0010\u000f\u001a\u00020\fH\u0082\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Worker;", "", "()V", "executorService", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "jobs", "Ljava/util/Queue;", "Lco/ujet/android/commons/libs/graffiti/Job;", "processors", "", "doNext", "", "enqueue", "job", "next", "DoJob", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Worker {
    private static final ExecutorService executorService;
    private static final int processors;
    public static final Worker INSTANCE = new Worker();
    private static final Queue<Job> jobs = new LinkedList();

    private Worker() {
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        processors = iAvailableProcessors;
        executorService = Executors.newFixedThreadPool(iAvailableProcessors > 1 ? iAvailableProcessors / 2 : 1);
    }

    public final void enqueue(Job job) {
        Intrinsics.checkNotNullParameter(job, "job");
        Queue<Job> queue = jobs;
        synchronized (queue) {
            queue.add(job);
            INSTANCE.doNext();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void next() {
        synchronized (jobs) {
            INSTANCE.doNext();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void doNext() {
        final Job jobPoll;
        Queue<Job> queue = jobs;
        if (queue.isEmpty() || (jobPoll = queue.poll()) == null) {
            return;
        }
        BitmapMemCache.Companion companion = BitmapMemCache.INSTANCE;
        String cacheKey = jobPoll.getCacheKey();
        if (cacheKey == null) {
            return;
        }
        final Bitmap cache = companion.getCache(cacheKey);
        if (cache != null) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.commons.libs.graffiti.Worker$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Worker.doNext$lambda$2(jobPoll, cache);
                }
            });
        } else {
            executorService.execute(new DoJob(jobPoll));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doNext$lambda$2(Job job, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(job, "$job");
        BitmapListener callback = job.getCallback();
        if (callback != null) {
            callback.onReady(bitmap);
        }
        INSTANCE.next();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Worker.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Worker$DoJob;", "Ljava/lang/Runnable;", "job", "Lco/ujet/android/commons/libs/graffiti/Job;", "(Lco/ujet/android/commons/libs/graffiti/Job;)V", "notifyOnFailed", "", "notifyOnReady", "bitmap", "Landroid/graphics/Bitmap;", "run", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Worker.kt\nco/ujet/android/commons/libs/graffiti/Worker$DoJob\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1855#2,2:114\n*S KotlinDebug\n*F\n+ 1 Worker.kt\nco/ujet/android/commons/libs/graffiti/Worker$DoJob\n*L\n83#1:114,2\n*E\n"})
    static final class DoJob implements Runnable {
        private final Job job;

        public DoJob(Job job) {
            Intrinsics.checkNotNullParameter(job, "job");
            this.job = job;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r1v14, types: [T, android.graphics.Bitmap] */
        @Override // java.lang.Runnable
        public void run() {
            ?? roundedCornerBitmap;
            try {
                try {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    BitmapMemCache.Companion companion = BitmapMemCache.INSTANCE;
                    String cacheKey = this.job.getCacheKey();
                    if (cacheKey != null) {
                        ?? cache = companion.getCache(cacheKey);
                        objectRef.element = cache;
                        if (cache != 0) {
                            notifyOnReady(cache);
                        } else if (this.job.getDecoder() == null) {
                            notifyOnFailed();
                        } else {
                            Iterator<ImageLoader> it = this.job.getImageLoaders().iterator();
                            File fileLoad = null;
                            while (it.hasNext() && (fileLoad = it.next().load()) == null) {
                            }
                            if (fileLoad == null) {
                                notifyOnFailed();
                            } else {
                                BitmapDecoder decoder = this.job.getDecoder();
                                T tDecode = decoder != null ? decoder.decode(fileLoad) : 0;
                                objectRef.element = tDecode;
                                if (tDecode == 0) {
                                    notifyOnFailed();
                                } else {
                                    BitmapDecoder decoder2 = this.job.getDecoder();
                                    if (decoder2 != null && (roundedCornerBitmap = decoder2.getRoundedCornerBitmap((Bitmap) objectRef.element, this.job.getRadius())) != 0) {
                                        objectRef.element = roundedCornerBitmap;
                                        notifyOnReady(roundedCornerBitmap);
                                    }
                                    for (BitmapCache bitmapCache : this.job.getBitmapCaches()) {
                                        try {
                                            Bitmap bitmap = (Bitmap) objectRef.element;
                                            if (bitmap != null) {
                                                bitmapCache.cache(bitmap);
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    Worker.INSTANCE.next();
                                    return;
                                }
                            }
                        }
                    }
                    Worker.INSTANCE.next();
                } catch (Exception unused) {
                    notifyOnFailed();
                }
            } catch (Throwable th) {
                Worker.INSTANCE.next();
                throw th;
            }
        }

        private final void notifyOnReady(final Bitmap bitmap) {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.commons.libs.graffiti.Worker$DoJob$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Worker.DoJob.notifyOnReady$lambda$2(this.f$0, bitmap);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notifyOnReady$lambda$2(DoJob this$0, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
            BitmapListener callback = this$0.job.getCallback();
            if (callback != null) {
                callback.onReady(bitmap);
            }
            Worker.INSTANCE.next();
        }

        private final void notifyOnFailed() {
            MainLooper.post(new Runnable() { // from class: co.ujet.android.commons.libs.graffiti.Worker$DoJob$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Worker.DoJob.notifyOnFailed$lambda$3(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void notifyOnFailed$lambda$3(DoJob this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            BitmapListener callback = this$0.job.getCallback();
            if (callback != null) {
                callback.onFailed();
            }
            Worker.INSTANCE.next();
        }
    }
}
