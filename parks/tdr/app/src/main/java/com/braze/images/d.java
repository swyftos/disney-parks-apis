package com.braze.images;

import Ka.p;
import android.content.Context;
import com.braze.support.BrazeLogger;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.t;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DefaultBrazeImageLoader f14507b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, DefaultBrazeImageLoader defaultBrazeImageLoader, Ca.e eVar) {
        super(2, eVar);
        this.f14506a = context;
        this.f14507b = defaultBrazeImageLoader;
    }

    public static final String a() {
        return "Initializing disk cache";
    }

    public static final String b() {
        return "Disk cache initialized";
    }

    public static final String c() {
        return "Image loader was replaced. Disk cache shut down";
    }

    public static final String d() {
        return "Caught exception creating new disk cache. Unable to create new disk cache";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new d(this.f14506a, this.f14507b, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d(this.f14506a, this.f14507b, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        c cVar = DefaultBrazeImageLoader.Companion;
        Context context = this.f14506a;
        cVar.getClass();
        File fileA = c.a(context, "appboy.imageloader.lru.cache");
        ReentrantLock reentrantLock = this.f14507b.diskCacheLock;
        DefaultBrazeImageLoader defaultBrazeImageLoader = this.f14507b;
        reentrantLock.lock();
        try {
            try {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, DefaultBrazeImageLoader.TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: K2.v
                    public final Object invoke() {
                        return com.braze.images.d.a();
                    }
                }, 14, (Object) null);
                defaultBrazeImageLoader.diskLruCache = new a(fileA);
                if (defaultBrazeImageLoader.isOffline.get()) {
                    BrazeLogger.brazelog$default(brazeLogger, DefaultBrazeImageLoader.TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: K2.x
                        public final Object invoke() {
                            return com.braze.images.d.c();
                        }
                    }, 14, (Object) null);
                    a aVar = defaultBrazeImageLoader.diskLruCache;
                    if (aVar == null) {
                        t.w("diskLruCache");
                        aVar = null;
                    }
                    aVar.a();
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, DefaultBrazeImageLoader.TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: K2.w
                        public final Object invoke() {
                            return com.braze.images.d.b();
                        }
                    }, 14, (Object) null);
                    defaultBrazeImageLoader.isDiskCacheStarting = false;
                }
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DefaultBrazeImageLoader.TAG, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: K2.y
                    public final Object invoke() {
                        return com.braze.images.d.d();
                    }
                }, 8, (Object) null);
            }
            return G.a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
