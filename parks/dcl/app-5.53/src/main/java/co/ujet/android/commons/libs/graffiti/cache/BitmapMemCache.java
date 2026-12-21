package co.ujet.android.commons.libs.graffiti.cache;

import android.graphics.Bitmap;
import android.util.LruCache;
import apptentive.com.android.feedback.utils.StreamSearcher;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BitmapMemCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/cache/BitmapMemCache;", "Lco/ujet/android/commons/libs/graffiti/cache/BitmapCache;", "cacheKey", "", "(Ljava/lang/String;)V", "cache", "", "bitmap", "Landroid/graphics/Bitmap;", "Companion", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BitmapMemCache implements BitmapCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BitmapMemCache$Companion$LRU_CACHE$1 LRU_CACHE;
    private static final int cacheSize;
    private static final ReentrantReadWriteLock lock;
    private static final int maxMemory;
    private final String cacheKey;

    /* JADX INFO: compiled from: BitmapMemCache.kt */
    @Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/cache/BitmapMemCache$Companion;", "", "()V", "LRU_CACHE", "co/ujet/android/commons/libs/graffiti/cache/BitmapMemCache$Companion$LRU_CACHE$1", "Lco/ujet/android/commons/libs/graffiti/cache/BitmapMemCache$Companion$LRU_CACHE$1;", "cacheSize", "", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "maxMemory", "clear", "", "getCache", "Landroid/graphics/Bitmap;", "cacheKey", "", "remove", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Bitmap getCache(String cacheKey) {
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            ReentrantReadWriteLock.ReadLock lock = BitmapMemCache.lock.readLock();
            lock.lock();
            try {
                return BitmapMemCache.LRU_CACHE.get(cacheKey);
            } finally {
                lock.unlock();
            }
        }

        public final Bitmap remove(String cacheKey) {
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            ReentrantReadWriteLock reentrantReadWriteLock = BitmapMemCache.lock;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                Bitmap bitmapRemove = BitmapMemCache.LRU_CACHE.remove(cacheKey);
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                return bitmapRemove;
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }

        public final void clear() {
            ReentrantReadWriteLock reentrantReadWriteLock = BitmapMemCache.lock;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                BitmapMemCache.LRU_CACHE.evictAll();
                Unit unit = Unit.INSTANCE;
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
    }

    public BitmapMemCache(String str) {
        Intrinsics.checkNotNullParameter(str, "cacheKey");
        this.cacheKey = str;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.commons.libs.graffiti.cache.BitmapMemCache$Companion$LRU_CACHE$1] */
    static {
        int iMaxMemory = (int) (Runtime.getRuntime().maxMemory() / ((long) StreamSearcher.MAX_PATTERN_LENGTH));
        maxMemory = iMaxMemory;
        final int i = iMaxMemory / 8;
        cacheSize = i;
        LRU_CACHE = new LruCache<String, Bitmap>(i) { // from class: co.ujet.android.commons.libs.graffiti.cache.BitmapMemCache$Companion$LRU_CACHE$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String key, Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                return bitmap.getByteCount() / StreamSearcher.MAX_PATTERN_LENGTH;
            }
        };
        lock = new ReentrantReadWriteLock();
    }

    @Override // co.ujet.android.commons.libs.graffiti.cache.BitmapCache
    public boolean cache(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ReentrantReadWriteLock reentrantReadWriteLock = lock;
        ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock2.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            LRU_CACHE.put(this.cacheKey, bitmap);
            while (i < readHoldCount) {
                lock2.lock();
                i++;
            }
            return true;
        } finally {
            while (i < readHoldCount) {
                lock2.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
