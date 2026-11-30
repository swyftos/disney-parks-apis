package yx;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ud.j;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005DEFGHB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR,\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!R&\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\t0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0014R(\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R4\u00104\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0)\u0012\u0004\u0012\u00020\u000b038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R0\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0012038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R$\u0010>\u001a\u0004\u0018\u00010=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lyx/f;", "", "<init>", "()V", "", "url", "Lyx/f$b;", "i", "(Ljava/lang/String;)Lyx/f$b;", "Lyx/f$a;", "action", "", "l", "(Lyx/f$a;)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/util/LruCache;", "Lud/j;", "cache", "Landroid/util/LruCache;", "", "maxAttemptsPerUrl", "I", "bannedUrlCacheSize", "", "TTL", "J", "PERSISTENT_CACHE_TTL", "Ljava/util/concurrent/ConcurrentHashMap;", "cacheValidator", "Ljava/util/concurrent/ConcurrentHashMap;", "getCacheValidator", "()Ljava/util/concurrent/ConcurrentHashMap;", "getCacheValidator$annotations", "", "", "pendingActionsPerUrlMap", "Ljava/util/Map;", "viewActionMap", "bannedUrlStatusMap", "Lkotlin/Function0;", "getCurrentTimeInMilliseconds", "Lkotlin/jvm/functions/Function0;", "getGetCurrentTimeInMilliseconds$opp_dine_ui_release", "()Lkotlin/jvm/functions/Function0;", "setGetCurrentTimeInMilliseconds$opp_dine_ui_release", "(Lkotlin/jvm/functions/Function0;)V", "checkIsMainThread", "getCheckIsMainThread$opp_dine_ui_release", "setCheckIsMainThread$opp_dine_ui_release", "Lkotlin/Function1;", "runOnUiThread", "Lkotlin/jvm/functions/Function1;", "getRunOnUiThread$opp_dine_ui_release", "()Lkotlin/jvm/functions/Function1;", "setRunOnUiThread$opp_dine_ui_release", "(Lkotlin/jvm/functions/Function1;)V", "createLottieComposition", "getCreateLottieComposition$opp_dine_ui_release", "setCreateLottieComposition$opp_dine_ui_release", "Lyx/f$c;", "listener", "Lyx/f$c;", "getListener$opp_dine_ui_release", "()Lyx/f$c;", "setListener$opp_dine_ui_release", "(Lyx/f$c;)V", "c", "b", "d", "a", "e", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKaleidoscope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope\n+ 2 FutureExt.kt\ncom/disney/wdpro/opp/dine/common/FutureExtKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,604:1\n327#1:616\n342#1:617\n327#1:618\n342#1:619\n22#2,11:605\n216#3,2:620\n*S KotlinDebug\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/opp/dine/common/kaleidoscope/Kaleidoscope\n*L\n302#1:616\n302#1:617\n321#1:618\n321#1:619\n281#1:605,11\n410#1:620,2\n*E\n"})
public final class f {
    private static c listener;
    public static final f INSTANCE = new f();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final LruCache<String, j> cache = new LruCache<>(30);
    private static int maxAttemptsPerUrl = 2;
    private static int bannedUrlCacheSize = 20;
    private static long TTL = 60000;
    private static long PERSISTENT_CACHE_TTL = 3600000;
    private static final ConcurrentHashMap<String, String> cacheValidator = new ConcurrentHashMap<>();
    private static final Map<String, List<a>> pendingActionsPerUrlMap = new LinkedHashMap();
    private static final Map<Object, a> viewActionMap = new LinkedHashMap();
    private static final LruCache<String, Object> bannedUrlStatusMap = new LruCache<>(bannedUrlCacheSize);
    private static Function0<Long> getCurrentTimeInMilliseconds = new Function0() { // from class: yx.a
        public final Object invoke() {
            return Long.valueOf(f.h());
        }
    };
    private static Function0<Unit> checkIsMainThread = new Function0() { // from class: yx.b
        public final Object invoke() {
            return f.f();
        }
    };
    private static Function1<? super Function0<Unit>, Unit> runOnUiThread = new Function1() { // from class: yx.c
        public final Object invoke(Object obj) {
            return f.j((Function0) obj);
        }
    };
    private static Function1<? super String, ? extends j> createLottieComposition = new Function1() { // from class: yx.d
        public final Object invoke(Object obj) {
            return f.g((String) obj);
        }
    };
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lyx/f$c;", "", "", "url", "", "onError", "(Ljava/lang/String;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void onError(String url);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lyx/f$d;", "", "", "repeatCount", "", "playAnimation", "<init>", "(IZ)V", "I", "getRepeatCount", "()I", "Z", "getPlayAnimation", "()Z", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class d {
        private final boolean playAnimation;
        private final int repeatCount;

        public d(int i, boolean z) {
            this.repeatCount = i;
            this.playAnimation = z;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lyx/f$e;", "Lyx/f$d;", "", "assetPath", "", "playAnimation", "", "repeatCount", "<init>", "(Ljava/lang/String;ZI)V", "Ljava/lang/String;", "getAssetPath", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e extends d {
        private final String assetPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z, int i) {
            super(i, z);
            Intrinsics.checkNotNullParameter(str, "assetPath");
            this.assetPath = str;
        }

        public /* synthetic */ e(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0 : i);
        }
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Method call should happen in the main thread.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j g(String str) {
        Intrinsics.checkNotNullParameter(str, "lottieJsonString");
        return (j) v.E(str, (String) null).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h() {
        return System.currentTimeMillis();
    }

    @JvmStatic
    public static final b i(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new b(url, null, null, null, false, 0, null, 126, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "it");
        handler.post(new Runnable() { // from class: yx.e
            @Override // java.lang.Runnable
            public final void run() {
                f.k(function0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Function0 function0) {
        function0.invoke();
    }

    public final void l(a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        listener = action.getListener();
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0001\u0018\u00002\u00020\u0001Bi\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lyx/f$a;", "Lyx/f$d;", "Ljava/lang/ref/WeakReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "weakView", "", "url", "Lyx/f$e;", "placeholder", "placeholderOnError", "imageAssetsFolder", "", "repeatCount", "", "playAnimation", "cancelled", "Lyx/f$c;", "listener", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lyx/f$e;Lyx/f$e;Ljava/lang/String;IZZLyx/f$c;)V", "Ljava/lang/ref/WeakReference;", "getWeakView", "()Ljava/lang/ref/WeakReference;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lyx/f$e;", "getPlaceholder", "()Lyx/f$e;", "getPlaceholderOnError", "getImageAssetsFolder", "Z", "getCancelled", "()Z", "setCancelled", "(Z)V", "Lyx/f$c;", "a", "()Lyx/f$c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends d {
        private boolean cancelled;
        private final String imageAssetsFolder;
        private final c listener;
        private final e placeholder;
        private final e placeholderOnError;
        private final String url;
        private final WeakReference<LottieAnimationView> weakView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<LottieAnimationView> weakReference, String str, e eVar, e eVar2, String str2, int i, boolean z, boolean z2, c cVar) {
            super(i, z);
            Intrinsics.checkNotNullParameter(weakReference, "weakView");
            Intrinsics.checkNotNullParameter(str, "url");
            this.weakView = weakReference;
            this.url = str;
            this.placeholder = eVar;
            this.placeholderOnError = eVar2;
            this.imageAssetsFolder = str2;
            this.cancelled = z2;
            this.listener = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getListener() {
            return this.listener;
        }

        public /* synthetic */ a(WeakReference weakReference, String str, e eVar, e eVar2, String str2, int i, boolean z, boolean z2, c cVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, str, (i2 & 4) != 0 ? null : eVar, (i2 & 8) != 0 ? null : eVar2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2, cVar);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BU\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006 "}, d2 = {"Lyx/f$b;", "", "", "url", "Lyx/f$e;", "placeholder", "placeholderOnError", "imageAssetsFolder", "", "playAnimation", "", "repeatCount", "Lyx/f$c;", "listener", "<init>", "(Ljava/lang/String;Lyx/f$e;Lyx/f$e;Ljava/lang/String;ZILyx/f$c;)V", "b", "(Lyx/f$c;)Lyx/f$b;", "c", "(Lyx/f$e;)Lyx/f$b;", "Lcom/airbnb/lottie/LottieAnimationView;", "view", "", "a", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lyx/f$e;", "Z", "I", "Lyx/f$c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        private String imageAssetsFolder;
        private c listener;
        private e placeholder;
        private e placeholderOnError;
        private boolean playAnimation;
        private int repeatCount;
        private final String url;

        public b(String str, e eVar, e eVar2, String str2, boolean z, int i, c cVar) {
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.placeholder = eVar;
            this.placeholderOnError = eVar2;
            this.imageAssetsFolder = str2;
            this.playAnimation = z;
            this.repeatCount = i;
            this.listener = cVar;
        }

        public final void a(LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            f.INSTANCE.l(new a(new WeakReference(view), this.url, this.placeholder, this.placeholderOnError, this.imageAssetsFolder, this.repeatCount, this.playAnimation, false, this.listener, 128, null));
        }

        public final b b(c listener) {
            this.listener = listener;
            return this;
        }

        public final b c(e placeholder) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            this.placeholder = placeholder;
            return this;
        }

        public /* synthetic */ b(String str, e eVar, e eVar2, String str2, boolean z, int i, c cVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : eVar, (i2 & 4) != 0 ? null : eVar2, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? null : cVar);
        }
    }
}
