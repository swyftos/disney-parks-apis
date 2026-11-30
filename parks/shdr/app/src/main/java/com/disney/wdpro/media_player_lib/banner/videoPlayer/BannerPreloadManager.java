package com.disney.wdpro.media_player_lib.banner.videoPlayer;

import android.content.Context;
import androidx.collection.ArrayMap;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.media_player_lib.cache.PreloadTask;
import com.disney.wdpro.media_player_lib.cache.ProxyVideoCacheManager;
import com.disney.wdpro.media_player_lib.cache.http.HttpProxyCacheServer;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerPreloadManager {
    public static final Companion Companion = new Companion(null);
    private final CoroutineExceptionHandler exceptionHandler;
    private final LifecycleOwner lifecycleOwner;
    private final Channel loadChannel;
    private final HttpProxyCacheServer mHttpProxyCacheServer;
    private final boolean mIsStartPreload;
    private final ArrayMap mNoStarTasks;
    private final ArrayMap mPreloadTasks;
    private Job preloadJob;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager$consumer$1, reason: invalid class name and case insensitive filesystem */
    static final class C03741 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        C03741(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BannerPreloadManager.this.new C03741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0034 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:12:0x0035). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r4)
                goto L35
            L13:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L1c:
                kotlin.ResultKt.throwOnFailure(r4)
                com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager r4 = com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager.this
                kotlinx.coroutines.channels.Channel r4 = com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager.access$getLoadChannel$p(r4)
                kotlinx.coroutines.channels.ChannelIterator r4 = r4.iterator()
                r1 = r4
            L2a:
                r3.L$0 = r1
                r3.label = r2
                java.lang.Object r4 = r1.hasNext(r3)
                if (r4 != r0) goto L35
                return r0
            L35:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L47
                java.lang.Object r4 = r1.next()
                com.disney.wdpro.media_player_lib.cache.PreloadTask r4 = (com.disney.wdpro.media_player_lib.cache.PreloadTask) r4
                r4.run()
                goto L2a
            L47:
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager.C03741.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager$enqueueAsync$1, reason: invalid class name and case insensitive filesystem */
    static final class C03751 extends SuspendLambda implements Function2 {
        final /* synthetic */ PreloadTask $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03751(PreloadTask preloadTask, Continuation continuation) {
            super(2, continuation);
            this.$task = preloadTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BannerPreloadManager.this.new C03751(this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Channel channel = BannerPreloadManager.this.loadChannel;
                PreloadTask preloadTask = this.$task;
                this.label = 1;
                if (channel.send(preloadTask, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public BannerPreloadManager(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
        this.mNoStarTasks = new ArrayMap();
        this.mPreloadTasks = new ArrayMap();
        this.mIsStartPreload = true;
        HttpProxyCacheServer proxy = ProxyVideoCacheManager.getProxy(context);
        Intrinsics.checkNotNullExpressionValue(proxy, "getProxy(...)");
        this.mHttpProxyCacheServer = proxy;
        this.exceptionHandler = new BannerPreloadManager$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
        this.loadChannel = ChannelKt.Channel$default(0, null, null, 7, null);
        lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                BannerPreloadManager.this.removeAllPreloadTask();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStart(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                if (BannerPreloadManager.this.preloadJob != null) {
                    Job job = BannerPreloadManager.this.preloadJob;
                    if (job == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preloadJob");
                        job = null;
                    }
                    if (job.isActive()) {
                        return;
                    }
                }
                BannerPreloadManager.this.consumer();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void consumer() {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.preloadJob = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, ExecutorsKt.from(executorServiceNewSingleThreadExecutor).plus(this.exceptionHandler), null, new C03741(null), 2, null);
    }

    private final void enqueueAsync(PreloadTask preloadTask) {
        if (this.mIsStartPreload) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), this.exceptionHandler, null, new C03751(preloadTask, null), 2, null);
        }
    }

    private final boolean isPreloaded(String str) {
        File cacheFile = this.mHttpProxyCacheServer.getCacheFile(str);
        if (!cacheFile.exists()) {
            File tempCacheFile = this.mHttpProxyCacheServer.getTempCacheFile(str);
            return tempCacheFile.exists() && tempCacheFile.length() >= 5242880;
        }
        if (cacheFile.length() >= 1024) {
            return true;
        }
        cacheFile.delete();
        return false;
    }

    public final void addPreloadTaskNotStart(String rawUrl, int i) {
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        if (this.mNoStarTasks.containsKey(rawUrl) || isPreloaded(rawUrl)) {
            return;
        }
        PreloadTask preloadTask = new PreloadTask();
        preloadTask.mRawUrl = rawUrl;
        preloadTask.mPosition = i;
        preloadTask.mCacheServer = this.mHttpProxyCacheServer;
        this.mNoStarTasks.put(rawUrl, preloadTask);
    }

    public final String getPlayUrlWithCache(String rawUrl) {
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        if (!isPreloaded(rawUrl)) {
            return rawUrl;
        }
        String proxyUrl = this.mHttpProxyCacheServer.getProxyUrl(rawUrl);
        Intrinsics.checkNotNull(proxyUrl);
        return proxyUrl;
    }

    public final void removeAllPreloadTask() {
        Iterator<Map.Entry<Object, Object>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            ((PreloadTask) it.next().getValue()).cancel();
            it.remove();
        }
    }

    public final void statAllTask() {
        Iterator it = this.mNoStarTasks.entrySet().iterator();
        while (it.hasNext()) {
            PreloadTask preloadTask = (PreloadTask) ((Map.Entry) it.next()).getValue();
            if (!this.mPreloadTasks.containsKey(preloadTask.mRawUrl)) {
                this.mPreloadTasks.put(preloadTask.mRawUrl, preloadTask);
                Intrinsics.checkNotNull(preloadTask);
                enqueueAsync(preloadTask);
            }
        }
    }
}
