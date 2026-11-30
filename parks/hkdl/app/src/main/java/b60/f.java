package b60;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ud.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u00046789B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR&\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\t0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0014R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R4\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\"\u0012\u0004\u0012\u00020\u000b0,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R0\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00120,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102¨\u0006:"}, d2 = {"Lb60/f;", "", "<init>", "()V", "", "url", "Lb60/f$b;", "i", "(Ljava/lang/String;)Lb60/f$b;", "Lb60/f$a;", "action", "", "l", "(Lb60/f$a;)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/util/LruCache;", "Lud/j;", "cache", "Landroid/util/LruCache;", "", "maxAttemptsPerUrl", "I", "bannedUrlCacheSize", "", "TTL", "J", "", "", "pendingActionsPerUrlMap", "Ljava/util/Map;", "viewActionMap", "bannedUrlStatusMap", "Lkotlin/Function0;", "getCurrentTimeInMilliseconds", "Lkotlin/jvm/functions/Function0;", "getGetCurrentTimeInMilliseconds$recommender_lib_release", "()Lkotlin/jvm/functions/Function0;", "setGetCurrentTimeInMilliseconds$recommender_lib_release", "(Lkotlin/jvm/functions/Function0;)V", "checkIsMainThread", "getCheckIsMainThread$recommender_lib_release", "setCheckIsMainThread$recommender_lib_release", "Lkotlin/Function1;", "runOnUiThread", "Lkotlin/jvm/functions/Function1;", "getRunOnUiThread$recommender_lib_release", "()Lkotlin/jvm/functions/Function1;", "setRunOnUiThread$recommender_lib_release", "(Lkotlin/jvm/functions/Function1;)V", "createLottieComposition", "getCreateLottieComposition$recommender_lib_release", "setCreateLottieComposition$recommender_lib_release", "b", "c", "a", "d", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKaleidoscope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/recommender/ui/lottie/Kaleidoscope\n+ 2 FutureExt.kt\ncom/disney/wdpro/recommender/core/utils/FutureExtKt\n*L\n1#1,484:1\n298#1:496\n313#1:497\n298#1:498\n313#1:499\n22#2,11:485\n*S KotlinDebug\n*F\n+ 1 Kaleidoscope.kt\ncom/disney/wdpro/recommender/ui/lottie/Kaleidoscope\n*L\n275#1:496\n275#1:497\n292#1:498\n292#1:499\n255#1:485,11\n*E\n"})
public final class f {
    public static final f INSTANCE = new f();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final LruCache<String, ud.j> cache = new LruCache<>(20);
    private static int maxAttemptsPerUrl = 2;
    private static int bannedUrlCacheSize = 20;
    private static long TTL = 60000;
    private static final Map<String, List<a>> pendingActionsPerUrlMap = new LinkedHashMap();
    private static final Map<Object, a> viewActionMap = new LinkedHashMap();
    private static final LruCache<String, Object> bannedUrlStatusMap = new LruCache<>(bannedUrlCacheSize);
    private static Function0<Long> getCurrentTimeInMilliseconds = new Function0() { // from class: b60.a
        public final Object invoke() {
            return Long.valueOf(f.h());
        }
    };
    private static Function0<Unit> checkIsMainThread = new Function0() { // from class: b60.b
        public final Object invoke() {
            return f.f();
        }
    };
    private static Function1<? super Function0<Unit>, Unit> runOnUiThread = new Function1() { // from class: b60.c
        public final Object invoke(Object obj) {
            return f.j((Function0) obj);
        }
    };
    private static Function1<? super String, ? extends ud.j> createLottieComposition = new Function1() { // from class: b60.d
        public final Object invoke(Object obj) {
            return f.g((String) obj);
        }
    };
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lb60/f$c;", "", "", "repeatCount", "", "playAnimation", "<init>", "(IZ)V", "I", "getRepeatCount", "()I", "Z", "getPlayAnimation", "()Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {
        private final boolean playAnimation;
        private final int repeatCount;

        public c(int i, boolean z) {
            this.repeatCount = i;
            this.playAnimation = z;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lb60/f$d;", "Lb60/f$c;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends c {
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
    public static final ud.j g(String str) {
        Intrinsics.checkNotNullParameter(str, "lottieJsonString");
        return (ud.j) v.E(str, (String) null).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h() {
        return System.currentTimeMillis();
    }

    @JvmStatic
    public static final b i(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new b(url, null, null, null, false, 0, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "it");
        handler.post(new Runnable() { // from class: b60.e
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
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lb60/f$a;", "Lb60/f$c;", "Ljava/lang/ref/WeakReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "weakView", "", "url", "Lb60/f$d;", "placeholder", "placeholderOnError", "imageAssetsFolder", "", "repeatCount", "", "playAnimation", "cancelled", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lb60/f$d;Lb60/f$d;Ljava/lang/String;IZZ)V", "Ljava/lang/ref/WeakReference;", "getWeakView", "()Ljava/lang/ref/WeakReference;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getImageAssetsFolder", "Z", "getCancelled", "()Z", "setCancelled", "(Z)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends c {
        private boolean cancelled;
        private final String imageAssetsFolder;
        private final String url;
        private final WeakReference<LottieAnimationView> weakView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<LottieAnimationView> weakReference, String str, d dVar, d dVar2, String str2, int i, boolean z, boolean z2) {
            super(i, z);
            Intrinsics.checkNotNullParameter(weakReference, "weakView");
            Intrinsics.checkNotNullParameter(str, "url");
            this.weakView = weakReference;
            this.url = str;
            this.imageAssetsFolder = str2;
            this.cancelled = z2;
        }

        public /* synthetic */ a(WeakReference weakReference, String str, d dVar, d dVar2, String str2, int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, str, (i2 & 4) != 0 ? null : dVar, (i2 & 8) != 0 ? null : dVar2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? false : z2);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BI\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, d2 = {"Lb60/f$b;", "", "", "url", "Lb60/f$d;", "placeholder", "placeholderOnError", "imageAssetsFolder", "", "playAnimation", "", "repeatCount", "<init>", "(Ljava/lang/String;Lb60/f$d;Lb60/f$d;Ljava/lang/String;ZI)V", "autoPlay", "b", "(Z)Lb60/f$b;", "Lcom/airbnb/lottie/LottieAnimationView;", "view", "", "a", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Z", "I", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        private String imageAssetsFolder;
        private boolean playAnimation;
        private int repeatCount;
        private final String url;

        public b(String str, d dVar, d dVar2, String str2, boolean z, int i) {
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.imageAssetsFolder = str2;
            this.playAnimation = z;
            this.repeatCount = i;
        }

        public final void a(LottieAnimationView view) {
            Intrinsics.checkNotNullParameter(view, "view");
            f.INSTANCE.l(new a(new WeakReference(view), this.url, null, null, this.imageAssetsFolder, this.repeatCount, this.playAnimation, false, 128, null));
        }

        public final b b(boolean autoPlay) {
            this.repeatCount = autoPlay ? -1 : 0;
            return this;
        }

        public /* synthetic */ b(String str, d dVar, d dVar2, String str2, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : dVar, (i2 & 4) != 0 ? null : dVar2, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i);
        }
    }
}
