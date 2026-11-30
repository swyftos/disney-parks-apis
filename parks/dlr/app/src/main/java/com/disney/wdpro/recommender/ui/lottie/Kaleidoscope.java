package com.disney.wdpro.recommender.ui.lottie;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import be.j;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.recommender.ui.interfaces.KaleidoscopeProvider;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.n;
import com.google.common.util.concurrent.r;
import com.google.gson.JsonObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005fghijB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001d\u0010\u0010J'\u0010!\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J.\u0010*\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0014\b\u0004\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00060'H\u0082\b¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u00020(2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u00020\u0006*\u00020-2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00062\u0006\u00101\u001a\u00020(H\u0000¢\u0006\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010CR \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010CR\u0016\u0010H\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010CR\u0014\u0010I\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010CR\u0016\u0010J\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010CR\u0016\u0010K\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR&\u0010N\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0,0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010P\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020(0M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010OR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020Q0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010FR(\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00040S8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060S8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010YR4\u0010]\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060S\u0012\u0004\u0012\u00020\u00060'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR0\u0010c\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u0001020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bc\u0010^\u001a\u0004\bd\u0010`\"\u0004\be\u0010b¨\u0006k"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope;", "", "<init>", "()V", "", "ttl", "", "setBannedUrlTtl", "(J)V", "Lcom/disney/wdpro/recommender/ui/interfaces/KaleidoscopeProvider;", "kaleidoscopeProvider", "setProvider", "(Lcom/disney/wdpro/recommender/ui/interfaces/KaleidoscopeProvider;)V", "", "attempts", "setMaxAttemptsPerUrl", "(I)V", "size", "setBannedUrlsCacheSize", "resetBannedUrls", "", "isInitialized", "()Z", "", "url", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoActionBuilder;", "load", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoActionBuilder;", "invalidateCache", "resizeCache", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/google/gson/JsonObject;", "response", "handleSuccess", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/f0;)V", "", "e", "handleError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lkotlin/Function1;", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoAction;", "block", "cleanupAndPerformActionOnMainThread", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/airbnb/lottie/LottieAnimationView;", "viewsToCleanup", "removeViewsPerActions", "(Ljava/util/List;)V", "action", "Lbe/j;", "lottieComposition", "setupLottieOnView", "(Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoAction;Lbe/j;)V", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottieActions;", "lottieActions", "applyLottieActions", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottieActions;)V", "submit$recommender_lib_release", "(Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoAction;)V", "submit", "provider", "Lcom/disney/wdpro/recommender/ui/interfaces/KaleidoscopeProvider;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "DEFAULT_CACHE_SIZE", "I", "Landroid/util/LruCache;", "cache", "Landroid/util/LruCache;", "DEFAULT_REQUEST_ATTEMPTS", "maxAttemptsPerUrl", "DEFAULT_BANNED_URL_CACHE_SIZE", "bannedUrlCacheSize", "TTL", "J", "", "pendingActionsPerUrlMap", "Ljava/util/Map;", "viewActionMap", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoUrlStatus;", "bannedUrlStatusMap", "Lkotlin/Function0;", "getCurrentTimeInMilliseconds", "Lkotlin/jvm/functions/Function0;", "getGetCurrentTimeInMilliseconds$recommender_lib_release", "()Lkotlin/jvm/functions/Function0;", "setGetCurrentTimeInMilliseconds$recommender_lib_release", "(Lkotlin/jvm/functions/Function0;)V", "checkIsMainThread", "getCheckIsMainThread$recommender_lib_release", "setCheckIsMainThread$recommender_lib_release", "runOnUiThread", "Lkotlin/jvm/functions/Function1;", "getRunOnUiThread$recommender_lib_release", "()Lkotlin/jvm/functions/Function1;", "setRunOnUiThread$recommender_lib_release", "(Lkotlin/jvm/functions/Function1;)V", "createLottieComposition", "getCreateLottieComposition$recommender_lib_release", "setCreateLottieComposition$recommender_lib_release", "KaleidoActionBuilder", "LottieActions", "KaleidoAction", "LottiePlaceholder", "KaleidoUrlStatus", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKaleidoscope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/recommender/ui/lottie/Kaleidoscope\n+ 2 FutureExt.kt\ncom/disney/wdpro/recommender/core/utils/FutureExtKt\n*L\n1#1,484:1\n298#1:496\n313#1:497\n298#1:498\n313#1:499\n22#2,11:485\n*S KotlinDebug\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/recommender/ui/lottie/Kaleidoscope\n*L\n275#1:496\n275#1:497\n292#1:498\n292#1:499\n255#1:485,11\n*E\n"})
public final class Kaleidoscope {
    private static final int DEFAULT_BANNED_URL_CACHE_SIZE = 20;
    private static final int DEFAULT_CACHE_SIZE = 20;
    private static final int DEFAULT_REQUEST_ATTEMPTS = 2;

    @Nullable
    private static KaleidoscopeProvider provider;

    @NotNull
    public static final Kaleidoscope INSTANCE = new Kaleidoscope();

    @NotNull
    private static final Handler handler = new Handler(Looper.getMainLooper());

    @NotNull
    private static final LruCache<String, j> cache = new LruCache<>(20);
    private static int maxAttemptsPerUrl = 2;
    private static int bannedUrlCacheSize = 20;
    private static long TTL = 60000;

    @NotNull
    private static final Map<String, List<KaleidoAction>> pendingActionsPerUrlMap = new LinkedHashMap();

    @NotNull
    private static final Map<Object, KaleidoAction> viewActionMap = new LinkedHashMap();

    @NotNull
    private static final LruCache<String, KaleidoUrlStatus> bannedUrlStatusMap = new LruCache<>(bannedUrlCacheSize);

    @NotNull
    private static Function0<Long> getCurrentTimeInMilliseconds = new Function0() { // from class: com.disney.wdpro.recommender.ui.lottie.b
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    };

    @NotNull
    private static Function0<Unit> checkIsMainThread = new Function0() { // from class: com.disney.wdpro.recommender.ui.lottie.c
        public final Object invoke() {
            return Kaleidoscope.checkIsMainThread$lambda$0();
        }
    };

    @NotNull
    private static Function1<? super Function0<Unit>, Unit> runOnUiThread = new Function1() { // from class: com.disney.wdpro.recommender.ui.lottie.d
        public final Object invoke(Object obj) {
            return Kaleidoscope.runOnUiThread$lambda$0((Function0) obj);
        }
    };

    @NotNull
    private static Function1<? super String, ? extends j> createLottieComposition = new Function1() { // from class: com.disney.wdpro.recommender.ui.lottie.e
        public final Object invoke(Object obj) {
            return Kaleidoscope.createLottieComposition$lambda$0((String) obj);
        }
    };
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoUrlStatus;", "", "count", "", "<init>", "(I)V", "getCount", "()I", "setCount", "initTime", "", "getInitTime", "()J", "isTtlReached", "", "limitReached", "incrementCounter", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    private static final class KaleidoUrlStatus {
        private int count;
        private final long initTime;

        public KaleidoUrlStatus() {
            this(0, 1, null);
        }

        public final int getCount() {
            return this.count;
        }

        public final long getInitTime() {
            return this.initTime;
        }

        public final void incrementCounter() {
            this.count++;
        }

        public final boolean isTtlReached() {
            return this.initTime + Kaleidoscope.TTL <= ((Number) Kaleidoscope.INSTANCE.getGetCurrentTimeInMilliseconds$recommender_lib_release().invoke()).longValue();
        }

        public final boolean limitReached() {
            return this.count >= Kaleidoscope.maxAttemptsPerUrl;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public KaleidoUrlStatus(int i) {
            this.count = i;
            this.initTime = ((Number) Kaleidoscope.INSTANCE.getGetCurrentTimeInMilliseconds$recommender_lib_release().invoke()).longValue();
        }

        public /* synthetic */ KaleidoUrlStatus(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottieActions;", "", "repeatCount", "", "playAnimation", "", "<init>", "(IZ)V", "getRepeatCount", "()I", "getPlayAnimation", "()Z", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    public static abstract class LottieActions {
        public static final int $stable = 0;
        private final boolean playAnimation;
        private final int repeatCount;

        public LottieActions(int i, boolean z) {
            this.repeatCount = i;
            this.playAnimation = z;
        }

        public final boolean getPlayAnimation() {
            return this.playAnimation;
        }

        public final int getRepeatCount() {
            return this.repeatCount;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottieActions;", "assetPath", "", "playAnimation", "", "repeatCount", "", "<init>", "(Ljava/lang/String;ZI)V", "getAssetPath", "()Ljava/lang/String;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    public static final class LottiePlaceholder extends LottieActions {
        public static final int $stable = 0;

        @NotNull
        private final String assetPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LottiePlaceholder(@NotNull String str, boolean z, int i) {
            super(i, z);
            Intrinsics.checkNotNullParameter(str, "assetPath");
            this.assetPath = str;
        }

        @NotNull
        public final String getAssetPath() {
            return this.assetPath;
        }

        public /* synthetic */ LottiePlaceholder(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0 : i);
        }
    }

    private Kaleidoscope() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyLottieActions(LottieAnimationView lottieAnimationView, LottieActions lottieActions) {
        lottieAnimationView.setRepeatCount(lottieActions.getRepeatCount());
        if (lottieActions.getPlayAnimation()) {
            lottieAnimationView.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkIsMainThread$lambda$0() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Method call should happen in the main thread.");
    }

    private final void cleanupAndPerformActionOnMainThread(final String url, final Function1<? super KaleidoAction, Unit> block) {
        runOnUiThread.invoke(new Function0<Unit>() { // from class: com.disney.wdpro.recommender.ui.lottie.Kaleidoscope.cleanupAndPerformActionOnMainThread.1
            public /* bridge */ /* synthetic */ Object invoke() {
                m81invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m81invoke() {
                ArrayList arrayList = new ArrayList();
                List<KaleidoAction> list = (List) Kaleidoscope.pendingActionsPerUrlMap.remove(url);
                if (list != null) {
                    Function1<KaleidoAction, Unit> function1 = block;
                    for (KaleidoAction kaleidoAction : list) {
                        if (!kaleidoAction.getCancelled()) {
                            function1.invoke(kaleidoAction);
                            LottieAnimationView lottieAnimationView = kaleidoAction.getWeakView().get();
                            if (lottieAnimationView != null) {
                                arrayList.add(lottieAnimationView);
                            }
                        }
                    }
                }
                Kaleidoscope.INSTANCE.removeViewsPerActions(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j createLottieComposition$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "lottieJsonString");
        return (j) v.E(str, (String) null).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(final String url, Throwable e) {
        if (e != null) {
            e.getMessage();
        }
        LruCache<String, KaleidoUrlStatus> lruCache = bannedUrlStatusMap;
        KaleidoUrlStatus kaleidoUrlStatus = lruCache.get(url);
        if (kaleidoUrlStatus == null) {
            kaleidoUrlStatus = new KaleidoUrlStatus(0, 1, null);
        }
        kaleidoUrlStatus.incrementCounter();
        lruCache.put(url, kaleidoUrlStatus);
        runOnUiThread.invoke(new Function0<Unit>() { // from class: com.disney.wdpro.recommender.ui.lottie.Kaleidoscope$handleError$$inlined$cleanupAndPerformActionOnMainThread$1
            public /* bridge */ /* synthetic */ Object invoke() {
                m82invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m82invoke() {
                ArrayList arrayList = new ArrayList();
                List<Kaleidoscope.KaleidoAction> list = (List) Kaleidoscope.pendingActionsPerUrlMap.remove(url);
                if (list != null) {
                    for (Kaleidoscope.KaleidoAction kaleidoAction : list) {
                        if (!kaleidoAction.getCancelled()) {
                            kaleidoAction.applyPlaceholder();
                            LottieAnimationView lottieAnimationView = kaleidoAction.getWeakView().get();
                            if (lottieAnimationView != null) {
                                arrayList.add(lottieAnimationView);
                            }
                        }
                    }
                }
                Kaleidoscope.INSTANCE.removeViewsPerActions(arrayList);
            }
        });
    }

    static /* synthetic */ void handleError$default(Kaleidoscope kaleidoscope, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        kaleidoscope.handleError(str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccess(final String url, f0<JsonObject> response) {
        if (response == null) {
            return;
        }
        try {
            String string = ((JsonObject) response.c()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final j jVar = (j) createLottieComposition.invoke(string);
            if (jVar == null) {
                handleError$default(this, url, null, 2, null);
                return;
            }
            cache.put(url, jVar);
            bannedUrlStatusMap.remove(url);
            runOnUiThread.invoke(new Function0<Unit>() { // from class: com.disney.wdpro.recommender.ui.lottie.Kaleidoscope$handleSuccess$$inlined$cleanupAndPerformActionOnMainThread$1
                public /* bridge */ /* synthetic */ Object invoke() {
                    m83invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m83invoke() {
                    ArrayList arrayList = new ArrayList();
                    List<Kaleidoscope.KaleidoAction> list = (List) Kaleidoscope.pendingActionsPerUrlMap.remove(url);
                    if (list != null) {
                        for (Kaleidoscope.KaleidoAction kaleidoAction : list) {
                            if (!kaleidoAction.getCancelled()) {
                                Kaleidoscope.INSTANCE.setupLottieOnView(kaleidoAction, jVar);
                                LottieAnimationView lottieAnimationView = kaleidoAction.getWeakView().get();
                                if (lottieAnimationView != null) {
                                    arrayList.add(lottieAnimationView);
                                }
                            }
                        }
                    }
                    Kaleidoscope.INSTANCE.removeViewsPerActions(arrayList);
                }
            });
        } catch (Throwable th) {
            handleError(url, th);
        }
    }

    @JvmStatic
    public static final void invalidateCache() {
        cache.evictAll();
    }

    @JvmStatic
    public static final boolean isInitialized() {
        return provider != null;
    }

    @JvmStatic
    @NotNull
    public static final KaleidoActionBuilder load(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new KaleidoActionBuilder(url, null, null, null, false, 0, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeViewsPerActions(List<LottieAnimationView> viewsToCleanup) {
        if (pendingActionsPerUrlMap.isEmpty()) {
            viewActionMap.clear();
            return;
        }
        Iterator<Map.Entry<Object, KaleidoAction>> it = viewActionMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, KaleidoAction> next = it.next();
            if (next.getKey() != null) {
                if (TypeIntrinsics.asMutableCollection(viewsToCleanup).remove(next.getKey())) {
                }
            }
            it.remove();
        }
    }

    @JvmStatic
    public static final void resetBannedUrls() {
        bannedUrlStatusMap.evictAll();
    }

    @JvmStatic
    public static final void resizeCache(int size) {
        cache.resize(size);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runOnUiThread$lambda$0(final Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "it");
        handler.post(new Runnable() { // from class: com.disney.wdpro.recommender.ui.lottie.a
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void setBannedUrlTtl(long ttl) {
        TTL = ttl;
    }

    @JvmStatic
    public static final void setBannedUrlsCacheSize(int size) {
        bannedUrlStatusMap.resize(size);
    }

    @JvmStatic
    public static final void setMaxAttemptsPerUrl(int attempts) {
        maxAttemptsPerUrl = attempts;
    }

    @JvmStatic
    public static final void setProvider(@Nullable KaleidoscopeProvider kaleidoscopeProvider) {
        provider = kaleidoscopeProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupLottieOnView(KaleidoAction action, j lottieComposition) {
        LottieAnimationView lottieAnimationView = action.getWeakView().get();
        if (lottieAnimationView != null) {
            if (action.getImageAssetsFolder() != null) {
                lottieAnimationView.setImageAssetsFolder(action.getImageAssetsFolder());
            }
            lottieAnimationView.setComposition(lottieComposition);
            INSTANCE.applyLottieActions(lottieAnimationView, action);
        }
    }

    @NotNull
    public final Function0<Unit> getCheckIsMainThread$recommender_lib_release() {
        return checkIsMainThread;
    }

    @NotNull
    public final Function1<String, j> getCreateLottieComposition$recommender_lib_release() {
        return createLottieComposition;
    }

    @NotNull
    public final Function0<Long> getGetCurrentTimeInMilliseconds$recommender_lib_release() {
        return getCurrentTimeInMilliseconds;
    }

    @NotNull
    public final Function1<Function0<Unit>, Unit> getRunOnUiThread$recommender_lib_release() {
        return runOnUiThread;
    }

    public final void setCheckIsMainThread$recommender_lib_release(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        checkIsMainThread = function0;
    }

    public final void setCreateLottieComposition$recommender_lib_release(@NotNull Function1<? super String, ? extends j> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        createLottieComposition = function1;
    }

    public final void setGetCurrentTimeInMilliseconds$recommender_lib_release(@NotNull Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        getCurrentTimeInMilliseconds = function0;
    }

    public final void setRunOnUiThread$recommender_lib_release(@NotNull Function1<? super Function0<Unit>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        runOnUiThread = function1;
    }

    public final void submit$recommender_lib_release(@NotNull KaleidoAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        KaleidoscopeProvider kaleidoscopeProvider = provider;
        if (kaleidoscopeProvider == null) {
            return;
        }
        checkIsMainThread.invoke();
        final String url = action.getUrl();
        LottieAnimationView lottieAnimationView = action.getWeakView().get();
        if (lottieAnimationView == null) {
            return;
        }
        Map<Object, KaleidoAction> map = viewActionMap;
        KaleidoAction kaleidoActionRemove = map.remove(lottieAnimationView);
        if (kaleidoActionRemove != null) {
            kaleidoActionRemove.setCancelled(true);
        }
        LruCache<String, KaleidoUrlStatus> lruCache = bannedUrlStatusMap;
        KaleidoUrlStatus kaleidoUrlStatus = lruCache.get(url);
        if (kaleidoUrlStatus != null) {
            if (kaleidoUrlStatus.isTtlReached()) {
                lruCache.remove(url);
            } else if (kaleidoUrlStatus.limitReached()) {
                action.applyPlaceholder();
                return;
            }
        }
        j jVar = cache.get(url);
        if (jVar != null) {
            setupLottieOnView(action, jVar);
            return;
        }
        map.put(lottieAnimationView, action);
        action.applyDefaultPlaceholder();
        Map<String, List<KaleidoAction>> map2 = pendingActionsPerUrlMap;
        List<KaleidoAction> list = map2.get(url);
        if (list != null && (!list.isEmpty())) {
            list.add(action);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(action);
        map2.put(url, arrayList);
        Future<f0<JsonObject>> futureFetchLottie = kaleidoscopeProvider.fetchLottie(url);
        final Kaleidoscope kaleidoscope = INSTANCE;
        i.a(n.a(futureFetchLottie), new com.google.common.util.concurrent.h<f0<JsonObject>>() { // from class: com.disney.wdpro.recommender.ui.lottie.Kaleidoscope$submit$$inlined$addCallback$1
            public void onFailure(Throwable t) {
                kaleidoscope.handleError(url, t);
            }

            public void onSuccess(f0<JsonObject> result) {
                kaleidoscope.handleSuccess(url, result);
            }
        }, r.a());
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010 \u001a\u00020\u001eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoAction;", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottieActions;", "weakView", "Ljava/lang/ref/WeakReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "url", "", "placeholder", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;", "placeholderOnError", "imageAssetsFolder", "repeatCount", "", "playAnimation", "", "cancelled", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;Ljava/lang/String;IZZ)V", "getWeakView", "()Ljava/lang/ref/WeakReference;", "getUrl", "()Ljava/lang/String;", "getPlaceholderOnError", "()Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;", "getImageAssetsFolder", "getCancelled", "()Z", "setCancelled", "(Z)V", "applyPlaceholder", "", "applyDefaultPlaceholder", "applyPlaceholderOnError", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    public static final class KaleidoAction extends LottieActions {
        public static final int $stable = 8;
        private boolean cancelled;

        @Nullable
        private final String imageAssetsFolder;

        @Nullable
        private final LottiePlaceholder placeholder;

        @Nullable
        private final LottiePlaceholder placeholderOnError;

        @NotNull
        private final String url;

        @NotNull
        private final WeakReference<LottieAnimationView> weakView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KaleidoAction(@NotNull WeakReference<LottieAnimationView> weakReference, @NotNull String str, @Nullable LottiePlaceholder lottiePlaceholder, @Nullable LottiePlaceholder lottiePlaceholder2, @Nullable String str2, int i, boolean z, boolean z2) {
            super(i, z);
            Intrinsics.checkNotNullParameter(weakReference, "weakView");
            Intrinsics.checkNotNullParameter(str, "url");
            this.weakView = weakReference;
            this.url = str;
            this.placeholder = lottiePlaceholder;
            this.placeholderOnError = lottiePlaceholder2;
            this.imageAssetsFolder = str2;
            this.cancelled = z2;
        }

        public final void applyDefaultPlaceholder() {
            LottieAnimationView lottieAnimationView;
            LottiePlaceholder lottiePlaceholder = this.placeholder;
            if (lottiePlaceholder == null || (lottieAnimationView = this.weakView.get()) == null) {
                return;
            }
            lottieAnimationView.setAnimation(lottiePlaceholder.getAssetPath());
            Kaleidoscope.INSTANCE.applyLottieActions(lottieAnimationView, lottiePlaceholder);
        }

        public final void applyPlaceholder() {
            if (this.placeholderOnError != null) {
                applyPlaceholderOnError();
            } else {
                applyDefaultPlaceholder();
            }
        }

        public final void applyPlaceholderOnError() {
            LottieAnimationView lottieAnimationView;
            LottiePlaceholder lottiePlaceholder = this.placeholderOnError;
            if (lottiePlaceholder == null || (lottieAnimationView = this.weakView.get()) == null) {
                return;
            }
            lottieAnimationView.setAnimation(lottiePlaceholder.getAssetPath());
            Kaleidoscope.INSTANCE.applyLottieActions(lottieAnimationView, lottiePlaceholder);
        }

        public final boolean getCancelled() {
            return this.cancelled;
        }

        @Nullable
        public final String getImageAssetsFolder() {
            return this.imageAssetsFolder;
        }

        @Nullable
        public final LottiePlaceholder getPlaceholderOnError() {
            return this.placeholderOnError;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final WeakReference<LottieAnimationView> getWeakView() {
            return this.weakView;
        }

        public final void setCancelled(boolean z) {
            this.cancelled = z;
        }

        public /* synthetic */ KaleidoAction(WeakReference weakReference, String str, LottiePlaceholder lottiePlaceholder, LottiePlaceholder lottiePlaceholder2, String str2, int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, str, (i2 & 4) != 0 ? null : lottiePlaceholder, (i2 & 8) != 0 ? null : lottiePlaceholder2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BI\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$KaleidoActionBuilder;", "", "url", "", "placeholder", "Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;", "placeholderOnError", "imageAssetsFolder", "playAnimation", "", "repeatCount", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;Lcom/disney/wdpro/recommender/ui/lottie/Kaleidoscope$LottiePlaceholder;Ljava/lang/String;ZI)V", "getUrl", "()Ljava/lang/String;", "setPlaceholder", "setPlaceholderOnError", "setPlayAnimation", "play", "setImageAssetsFolder", "setRepeatCount", "setAutoPlay", "autoPlay", "into", "", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {2, 2, 0}, xi = 48)
    public static final class KaleidoActionBuilder {
        public static final int $stable = 8;

        @Nullable
        private String imageAssetsFolder;

        @Nullable
        private LottiePlaceholder placeholder;

        @Nullable
        private LottiePlaceholder placeholderOnError;
        private boolean playAnimation;
        private int repeatCount;

        @NotNull
        private final String url;

        public KaleidoActionBuilder(@NotNull String str, @Nullable LottiePlaceholder lottiePlaceholder, @Nullable LottiePlaceholder lottiePlaceholder2, @Nullable String str2, boolean z, int i) {
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.placeholder = lottiePlaceholder;
            this.placeholderOnError = lottiePlaceholder2;
            this.imageAssetsFolder = str2;
            this.playAnimation = z;
            this.repeatCount = i;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final void into(@NotNull LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Kaleidoscope.INSTANCE.submit$recommender_lib_release(new KaleidoAction(new WeakReference(view), this.url, this.placeholder, this.placeholderOnError, this.imageAssetsFolder, this.repeatCount, this.playAnimation, false, 128, null));
        }

        @NotNull
        public final KaleidoActionBuilder setAutoPlay(boolean autoPlay) {
            this.repeatCount = autoPlay ? -1 : 0;
            return this;
        }

        @NotNull
        public final KaleidoActionBuilder setImageAssetsFolder(@NotNull String imageAssetsFolder) {
            Intrinsics.checkNotNullParameter(imageAssetsFolder, "imageAssetsFolder");
            this.imageAssetsFolder = imageAssetsFolder;
            return this;
        }

        @NotNull
        public final KaleidoActionBuilder setPlaceholder(@NotNull LottiePlaceholder placeholder) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            this.placeholder = placeholder;
            return this;
        }

        @NotNull
        public final KaleidoActionBuilder setPlaceholderOnError(@NotNull LottiePlaceholder placeholder) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            this.placeholderOnError = placeholder;
            return this;
        }

        @NotNull
        public final KaleidoActionBuilder setPlayAnimation(boolean play) {
            this.playAnimation = play;
            return this;
        }

        @NotNull
        public final KaleidoActionBuilder setRepeatCount(int repeatCount) {
            this.repeatCount = repeatCount;
            return this;
        }

        public /* synthetic */ KaleidoActionBuilder(String str, LottiePlaceholder lottiePlaceholder, LottiePlaceholder lottiePlaceholder2, String str2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : lottiePlaceholder, (i2 & 4) != 0 ? null : lottiePlaceholder2, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i);
        }
    }
}
