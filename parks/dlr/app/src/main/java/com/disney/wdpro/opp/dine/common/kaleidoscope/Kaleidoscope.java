package com.disney.wdpro.opp.dine.common.kaleidoscope;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import be.j;
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.fnb.commons.util.x;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.google.common.util.concurrent.h;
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
import java.util.concurrent.ConcurrentHashMap;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\f\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001d\u0010\u0010J'\u0010!\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J.\u0010*\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0014\b\u0004\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00060'H\u0082\b¢\u0006\u0004\b*\u0010+J\u001d\u0010/\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u00020(2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\u00020\u0006*\u00020-2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J'\u0010;\u001a\u00020\u00142\u0006\u0010:\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00101\u001a\u00020(H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@J)\u0010C\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010A\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u0017H\u0002¢\u0006\u0004\bC\u0010DJ#\u0010E\u001a\u0004\u0018\u00010\u00172\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010A\u001a\u00020\u0017H\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bG\u0010@J\u0017\u0010J\u001a\u00020\u00062\u0006\u00101\u001a\u00020(H\u0000¢\u0006\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010P\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bP\u0010QR \u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u0002020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010QR\u0016\u0010V\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010QR\u0014\u0010W\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bW\u0010QR\u0016\u0010X\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010QR\u0016\u0010Y\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0014\u0010\\\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010^\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b^\u0010]R,\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170_8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b`\u0010a\u0012\u0004\bd\u0010\u0003\u001a\u0004\bb\u0010cR&\u0010f\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0,0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\"\u0010h\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020(0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010gR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020i0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010TR(\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00040k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00060k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\br\u0010m\u001a\u0004\bs\u0010o\"\u0004\bt\u0010qR4\u0010u\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060k\u0012\u0004\u0012\u00020\u00060'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR0\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u0001020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b{\u0010v\u001a\u0004\b|\u0010x\"\u0004\b}\u0010zR)\u0010\u007f\u001a\u0004\u0018\u00010~8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope;", "", "<init>", "()V", "", "ttl", "", "setBannedUrlTtl", "(J)V", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;", "kaleidoscopeProvider", "setProvider", "(Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;)V", "", "attempts", "setMaxAttemptsPerUrl", "(I)V", "size", "setBannedUrlsCacheSize", "resetBannedUrls", "", "isInitialized", "()Z", "", "url", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoActionBuilder;", "load", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoActionBuilder;", "invalidateCache", "resizeCache", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/google/gson/JsonObject;", "response", "handleSuccess", "(Ljava/lang/String;Lcom/disney/wdpro/httpclient/f0;)V", "", "e", "handleError", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lkotlin/Function1;", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoAction;", "block", "cleanupAndPerformActionOnMainThread", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/airbnb/lottie/LottieAnimationView;", "viewsToCleanup", "removeViewsPerActions", "(Ljava/util/List;)V", "action", "Lbe/j;", "lottieComposition", "setupLottieOnView", "(Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoAction;Lbe/j;)V", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottieActions;", "lottieActions", "applyLottieActions", "(Lcom/airbnb/lottie/LottieAnimationView;Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottieActions;)V", "lottieAnimationView", "validatePersistentCache", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoAction;)Z", "Landroid/content/Context;", "context", "validatePersistentCacheIsUpdated", "(Landroid/content/Context;)V", "key", ServicesConstants.VALUE, "setValueOnPreferences", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "getValueFromPreferences", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "checkTTLStatusOnPreferences", "submit$opp_dine_ui_release", "(Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoAction;)V", "submit", "provider", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "DEFAULT_CACHE_SIZE", "I", "Landroid/util/LruCache;", "cache", "Landroid/util/LruCache;", "DEFAULT_REQUEST_ATTEMPTS", "maxAttemptsPerUrl", "DEFAULT_BANNED_URL_CACHE_SIZE", "bannedUrlCacheSize", "TTL", "J", "PERSISTENT_CACHE_TTL", Kaleidoscope.TTL_KEY, "Ljava/lang/String;", Kaleidoscope.KALEIDOSCOPE_PREFERENCES, "Ljava/util/concurrent/ConcurrentHashMap;", "cacheValidator", "Ljava/util/concurrent/ConcurrentHashMap;", "getCacheValidator", "()Ljava/util/concurrent/ConcurrentHashMap;", "getCacheValidator$annotations", "", "pendingActionsPerUrlMap", "Ljava/util/Map;", "viewActionMap", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoUrlStatus;", "bannedUrlStatusMap", "Lkotlin/Function0;", "getCurrentTimeInMilliseconds", "Lkotlin/jvm/functions/Function0;", "getGetCurrentTimeInMilliseconds$opp_dine_ui_release", "()Lkotlin/jvm/functions/Function0;", "setGetCurrentTimeInMilliseconds$opp_dine_ui_release", "(Lkotlin/jvm/functions/Function0;)V", "checkIsMainThread", "getCheckIsMainThread$opp_dine_ui_release", "setCheckIsMainThread$opp_dine_ui_release", "runOnUiThread", "Lkotlin/jvm/functions/Function1;", "getRunOnUiThread$opp_dine_ui_release", "()Lkotlin/jvm/functions/Function1;", "setRunOnUiThread$opp_dine_ui_release", "(Lkotlin/jvm/functions/Function1;)V", "createLottieComposition", "getCreateLottieComposition$opp_dine_ui_release", "setCreateLottieComposition$opp_dine_ui_release", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "getListener$opp_dine_ui_release", "()Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "setListener$opp_dine_ui_release", "(Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;)V", "Listener", "KaleidoActionBuilder", "LottieActions", "KaleidoAction", "LottiePlaceholder", "KaleidoUrlStatus", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKaleidoscope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope\n+ 2 FutureExt.kt\ncom/disney/wdpro/opp/dine/common/FutureExtKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,604:1\n327#1:616\n342#1:617\n327#1:618\n342#1:619\n22#2,11:605\n216#3,2:620\n*S KotlinDebug\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope\n*L\n302#1:616\n302#1:617\n321#1:618\n321#1:619\n281#1:605,11\n410#1:620,2\n*E\n"})
public final class Kaleidoscope {
    private static final int DEFAULT_CACHE_SIZE = 30;
    private static final int DEFAULT_REQUEST_ATTEMPTS = 2;

    @NotNull
    private static final String KALEIDOSCOPE_PREFERENCES = "KALEIDOSCOPE_PREFERENCES";

    @NotNull
    private static final String TTL_KEY = "TTL_KEY";

    @Nullable
    private static Listener listener;

    @Nullable
    private static KaleidoscopeProvider provider;

    @NotNull
    public static final Kaleidoscope INSTANCE = new Kaleidoscope();

    @NotNull
    private static final Handler handler = new Handler(Looper.getMainLooper());

    @NotNull
    private static final LruCache<String, j> cache = new LruCache<>(30);
    private static int maxAttemptsPerUrl = 2;
    private static final int DEFAULT_BANNED_URL_CACHE_SIZE = 20;
    private static int bannedUrlCacheSize = DEFAULT_BANNED_URL_CACHE_SIZE;
    private static long TTL = 60000;
    private static long PERSISTENT_CACHE_TTL = 3600000;

    @NotNull
    private static final ConcurrentHashMap<String, String> cacheValidator = new ConcurrentHashMap<>();

    @NotNull
    private static final Map<String, List<KaleidoAction>> pendingActionsPerUrlMap = new LinkedHashMap();

    @NotNull
    private static final Map<Object, KaleidoAction> viewActionMap = new LinkedHashMap();

    @NotNull
    private static final LruCache<String, KaleidoUrlStatus> bannedUrlStatusMap = new LruCache<>(bannedUrlCacheSize);

    @NotNull
    private static Function0<Long> getCurrentTimeInMilliseconds = new Function0() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.a
        public final Object invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    };

    @NotNull
    private static Function0<Unit> checkIsMainThread = new Function0() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.b
        public final Object invoke() {
            return Kaleidoscope.checkIsMainThread$lambda$0();
        }
    };

    @NotNull
    private static Function1<? super Function0<Unit>, Unit> runOnUiThread = new Function1() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.c
        public final Object invoke(Object obj) {
            return Kaleidoscope.runOnUiThread$lambda$0((Function0) obj);
        }
    };

    @NotNull
    private static Function1<? super String, ? extends j> createLottieComposition = new Function1() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.d
        public final Object invoke(Object obj) {
            return Kaleidoscope.createLottieComposition$lambda$0((String) obj);
        }
    };
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoUrlStatus;", "", "count", "", "<init>", "(I)V", "getCount", "()I", "setCount", "initTime", "", "getInitTime", "()J", "isTtlReached", "", "limitReached", "incrementCounter", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            return this.initTime + Kaleidoscope.TTL <= ((Number) Kaleidoscope.INSTANCE.getGetCurrentTimeInMilliseconds$opp_dine_ui_release().invoke()).longValue();
        }

        public final boolean limitReached() {
            return this.count >= Kaleidoscope.maxAttemptsPerUrl;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public KaleidoUrlStatus(int i) {
            this.count = i;
            this.initTime = ((Number) Kaleidoscope.INSTANCE.getGetCurrentTimeInMilliseconds$opp_dine_ui_release().invoke()).longValue();
        }

        public /* synthetic */ KaleidoUrlStatus(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "", "onError", "", "url", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onError(@Nullable String url);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottieActions;", "", "repeatCount", "", "playAnimation", "", "<init>", "(IZ)V", "getRepeatCount", "()I", "getPlayAnimation", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottieActions;", "assetPath", "", "playAnimation", "", "repeatCount", "", "<init>", "(Ljava/lang/String;ZI)V", "getAssetPath", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    private final void checkTTLStatusOnPreferences(Context context) {
        long jLongValue = ((Number) getCurrentTimeInMilliseconds.invoke()).longValue();
        long j = PERSISTENT_CACHE_TTL + jLongValue;
        if (context != null) {
            x xVar = x.INSTANCE;
            String strD = xVar.d(context, KALEIDOSCOPE_PREFERENCES, TTL_KEY, "0");
            long j2 = strD != null ? Long.parseLong(strD) : 0L;
            if (j2 <= jLongValue && j2 > 0) {
                xVar.c(context, KALEIDOSCOPE_PREFERENCES).edit().clear().apply();
                xVar.f(context, KALEIDOSCOPE_PREFERENCES, TTL_KEY, String.valueOf(j));
                return;
            }
            String strD2 = xVar.d(context, KALEIDOSCOPE_PREFERENCES, TTL_KEY, "");
            if (strD2 == null || strD2.length() == 0) {
                xVar.f(context, KALEIDOSCOPE_PREFERENCES, TTL_KEY, String.valueOf(j));
            }
        }
    }

    private final void cleanupAndPerformActionOnMainThread(final String url, final Function1<? super KaleidoAction, Unit> block) {
        runOnUiThread.invoke(new Function0<Unit>() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope.cleanupAndPerformActionOnMainThread.1
            public /* bridge */ /* synthetic */ Object invoke() {
                m999invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m999invoke() {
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

    public static /* synthetic */ void getCacheValidator$annotations() {
    }

    private final String getValueFromPreferences(Context context, String key) {
        return context != null ? x.INSTANCE.d(context, KALEIDOSCOPE_PREFERENCES, key, "") : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(final String url, Throwable e) {
        if (e != null) {
            e.getMessage();
        }
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.onError(url);
        }
        LruCache<String, KaleidoUrlStatus> lruCache = bannedUrlStatusMap;
        KaleidoUrlStatus kaleidoUrlStatus = lruCache.get(url);
        if (kaleidoUrlStatus == null) {
            kaleidoUrlStatus = new KaleidoUrlStatus(0, 1, null);
        }
        kaleidoUrlStatus.incrementCounter();
        lruCache.put(url, kaleidoUrlStatus);
        runOnUiThread.invoke(new Function0<Unit>() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope$handleError$$inlined$cleanupAndPerformActionOnMainThread$1
            public /* bridge */ /* synthetic */ Object invoke() {
                m1000invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1000invoke() {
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
            cacheValidator.put(url, string);
            cache.put(url, jVar);
            bannedUrlStatusMap.remove(url);
            runOnUiThread.invoke(new Function0<Unit>() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope$handleSuccess$$inlined$cleanupAndPerformActionOnMainThread$1
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1001invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1001invoke() {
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
        return new KaleidoActionBuilder(url, null, null, null, false, 0, null, 126, null);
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
        handler.post(new Runnable() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.e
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

    private final void setValueOnPreferences(Context context, String key, String value) {
        if (context == null || value.length() <= 0) {
            return;
        }
        x.INSTANCE.f(context, KALEIDOSCOPE_PREFERENCES, key, value);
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

    private final boolean validatePersistentCache(LottieAnimationView lottieAnimationView, String url, KaleidoAction action) {
        validatePersistentCacheIsUpdated(lottieAnimationView.getContext());
        checkTTLStatusOnPreferences(lottieAnimationView.getContext());
        String valueFromPreferences = getValueFromPreferences(lottieAnimationView.getContext(), url);
        if (valueFromPreferences == null || valueFromPreferences.length() == 0) {
            return false;
        }
        j jVar = (j) createLottieComposition.invoke(valueFromPreferences);
        if (jVar == null) {
            return true;
        }
        INSTANCE.setupLottieOnView(action, jVar);
        return true;
    }

    private final void validatePersistentCacheIsUpdated(Context context) {
        if (context != null) {
            for (Map.Entry<String, String> entry : cacheValidator.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String strD = x.INSTANCE.d(context, KALEIDOSCOPE_PREFERENCES, key, "");
                if (strD == null || strD.length() == 0) {
                    INSTANCE.setValueOnPreferences(context, key, value);
                }
            }
        }
    }

    @NotNull
    public final ConcurrentHashMap<String, String> getCacheValidator() {
        return cacheValidator;
    }

    @NotNull
    public final Function0<Unit> getCheckIsMainThread$opp_dine_ui_release() {
        return checkIsMainThread;
    }

    @NotNull
    public final Function1<String, j> getCreateLottieComposition$opp_dine_ui_release() {
        return createLottieComposition;
    }

    @NotNull
    public final Function0<Long> getGetCurrentTimeInMilliseconds$opp_dine_ui_release() {
        return getCurrentTimeInMilliseconds;
    }

    @Nullable
    public final Listener getListener$opp_dine_ui_release() {
        return listener;
    }

    @NotNull
    public final Function1<Function0<Unit>, Unit> getRunOnUiThread$opp_dine_ui_release() {
        return runOnUiThread;
    }

    public final void setCheckIsMainThread$opp_dine_ui_release(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        checkIsMainThread = function0;
    }

    public final void setCreateLottieComposition$opp_dine_ui_release(@NotNull Function1<? super String, ? extends j> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        createLottieComposition = function1;
    }

    public final void setGetCurrentTimeInMilliseconds$opp_dine_ui_release(@NotNull Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        getCurrentTimeInMilliseconds = function0;
    }

    public final void setListener$opp_dine_ui_release(@Nullable Listener listener2) {
        listener = listener2;
    }

    public final void setRunOnUiThread$opp_dine_ui_release(@NotNull Function1<? super Function0<Unit>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        runOnUiThread = function1;
    }

    public final void submit$opp_dine_ui_release(@NotNull KaleidoAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        listener = action.getListener();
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
        if (validatePersistentCache(lottieAnimationView, url, action)) {
            return;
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
        i.a(n.a(futureFetchLottie), new h<f0<JsonObject>>() { // from class: com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope$submit$$inlined$addCallback$1
            public void onFailure(Throwable t) {
                kaleidoscope.handleError(url, t);
            }

            public void onSuccess(f0<JsonObject> result) {
                kaleidoscope.handleSuccess(url, result);
            }
        }, r.a());
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001Bi\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020#R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoAction;", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottieActions;", "weakView", "Ljava/lang/ref/WeakReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "url", "", "placeholder", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;", "placeholderOnError", "imageAssetsFolder", "repeatCount", "", "playAnimation", "", "cancelled", "listener", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;Ljava/lang/String;IZZLcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;)V", "getWeakView", "()Ljava/lang/ref/WeakReference;", "getUrl", "()Ljava/lang/String;", "getPlaceholder", "()Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;", "getPlaceholderOnError", "getImageAssetsFolder", "getCancelled", "()Z", "setCancelled", "(Z)V", "getListener", "()Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "applyPlaceholder", "", "applyDefaultPlaceholder", "applyPlaceholderOnError", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KaleidoAction extends LottieActions {
        public static final int $stable = 8;
        private boolean cancelled;

        @Nullable
        private final String imageAssetsFolder;

        @Nullable
        private final Listener listener;

        @Nullable
        private final LottiePlaceholder placeholder;

        @Nullable
        private final LottiePlaceholder placeholderOnError;

        @NotNull
        private final String url;

        @NotNull
        private final WeakReference<LottieAnimationView> weakView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KaleidoAction(@NotNull WeakReference<LottieAnimationView> weakReference, @NotNull String str, @Nullable LottiePlaceholder lottiePlaceholder, @Nullable LottiePlaceholder lottiePlaceholder2, @Nullable String str2, int i, boolean z, boolean z2, @Nullable Listener listener) {
            super(i, z);
            Intrinsics.checkNotNullParameter(weakReference, "weakView");
            Intrinsics.checkNotNullParameter(str, "url");
            this.weakView = weakReference;
            this.url = str;
            this.placeholder = lottiePlaceholder;
            this.placeholderOnError = lottiePlaceholder2;
            this.imageAssetsFolder = str2;
            this.cancelled = z2;
            this.listener = listener;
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
        public final Listener getListener() {
            return this.listener;
        }

        @Nullable
        public final LottiePlaceholder getPlaceholder() {
            return this.placeholder;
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

        public /* synthetic */ KaleidoAction(WeakReference weakReference, String str, LottiePlaceholder lottiePlaceholder, LottiePlaceholder lottiePlaceholder2, String str2, int i, boolean z, boolean z2, Listener listener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, str, (i2 & 4) != 0 ? null : lottiePlaceholder, (i2 & 8) != 0 ? null : lottiePlaceholder2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2, listener);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BU\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$KaleidoActionBuilder;", "", "url", "", "placeholder", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;", "placeholderOnError", "imageAssetsFolder", "playAnimation", "", "repeatCount", "", "listener", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;Lcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$LottiePlaceholder;Ljava/lang/String;ZILcom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope$Listener;)V", "getUrl", "()Ljava/lang/String;", "setPlaceholder", "setPlaceholderOnError", "setPlayAnimation", "play", "setImageAssetsFolder", "setRepeatCount", "setAutoPlay", "autoPlay", "into", "", "view", "Lcom/airbnb/lottie/LottieAnimationView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KaleidoActionBuilder {
        public static final int $stable = 8;

        @Nullable
        private String imageAssetsFolder;

        @Nullable
        private Listener listener;

        @Nullable
        private LottiePlaceholder placeholder;

        @Nullable
        private LottiePlaceholder placeholderOnError;
        private boolean playAnimation;
        private int repeatCount;

        @NotNull
        private final String url;

        public KaleidoActionBuilder(@NotNull String str, @Nullable LottiePlaceholder lottiePlaceholder, @Nullable LottiePlaceholder lottiePlaceholder2, @Nullable String str2, boolean z, int i, @Nullable Listener listener) {
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.placeholder = lottiePlaceholder;
            this.placeholderOnError = lottiePlaceholder2;
            this.imageAssetsFolder = str2;
            this.playAnimation = z;
            this.repeatCount = i;
            this.listener = listener;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final void into(@NotNull LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Kaleidoscope.INSTANCE.submit$opp_dine_ui_release(new KaleidoAction(new WeakReference(view), this.url, this.placeholder, this.placeholderOnError, this.imageAssetsFolder, this.repeatCount, this.playAnimation, false, this.listener, 128, null));
        }

        @NotNull
        public final KaleidoActionBuilder listener(@Nullable Listener listener) {
            this.listener = listener;
            return this;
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

        public /* synthetic */ KaleidoActionBuilder(String str, LottiePlaceholder lottiePlaceholder, LottiePlaceholder lottiePlaceholder2, String str2, boolean z, int i, Listener listener, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : lottiePlaceholder, (i2 & 4) != 0 ? null : lottiePlaceholder2, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : listener);
        }
    }
}
