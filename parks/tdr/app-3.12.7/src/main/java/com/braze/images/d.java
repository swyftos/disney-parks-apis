package com.braze.images;

import Ka.p;
import android.content.Context;
import com.braze.support.BrazeLogger;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f23984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DefaultBrazeImageLoader f23985b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, DefaultBrazeImageLoader defaultBrazeImageLoader, Ca.e eVar) {
        super(2, eVar);
        this.f23984a = context;
        this.f23985b = defaultBrazeImageLoader;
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

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new d(this.f23984a, this.f23985b, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new d(this.f23984a, this.f23985b, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        Da.b.f();
        s.b(obj);
        c cVar = DefaultBrazeImageLoader.Companion;
        Context context = this.f23984a;
        cVar.getClass();
        File fileA = c.a(context, "appboy.imageloader.lru.cache");
        ReentrantLock reentrantLock = this.f23985b.diskCacheLock;
        DefaultBrazeImageLoader defaultBrazeImageLoader = this.f23985b;
        reentrantLock.lock();
        try {
            try {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, DefaultBrazeImageLoader.TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: J2.v
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.images.d.a();
                    }
                }, 14, (Object) null);
                defaultBrazeImageLoader.diskLruCache = new a(fileA);
                if (defaultBrazeImageLoader.isOffline.get()) {
                    BrazeLogger.brazelog$default(brazeLogger, DefaultBrazeImageLoader.TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: J2.x
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.images.d.c();
                        }
                    }, 14, (Object) null);
                    a aVar = defaultBrazeImageLoader.diskLruCache;
                    if (aVar == null) {
                        C4448t.w("diskLruCache");
                        aVar = null;
                    }
                    aVar.a();
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, DefaultBrazeImageLoader.TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: J2.w
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.images.d.b();
                        }
                    }, 14, (Object) null);
                    defaultBrazeImageLoader.isDiskCacheStarting = false;
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DefaultBrazeImageLoader.TAG, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: J2.y
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.images.d.d();
                    }
                }, 8, (Object) null);
            }
            return G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
