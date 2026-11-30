package hb;

import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.utils.StreamSearcher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.ImageRequest;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0017J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Lhb/s;", "", "Lyb/f;", "request", "Lyb/d;", "b", "(Lyb/f;)Lyb/d;", "Lyb/k;", "d", "(Lyb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyb/f$b;", "c", "()Lyb/f$b;", "defaults", "Lhb/h;", "getComponents", "()Lhb/h;", "components", "Ltb/d;", "e", "()Ltb/d;", "memoryCache", "Lmb/a;", "a", "()Lmb/a;", "diskCache", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public interface s {

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R \u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R \u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010/R\u0017\u00105\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lhb/s$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lhb/h;", "components", "h", "(Lhb/h;)Lhb/s$a;", "Lmb/a;", "diskCache", "i", "(Lmb/a;)Lhb/s$a;", "Lyb/c;", "policy", "l", "(Lyb/c;)Lhb/s$a;", "j", "Lhb/s;", "d", "()Lhb/s;", "a", "Landroid/content/Context;", "application", "Lyb/f$b;", "b", "Lyb/f$b;", "defaults", "Lkotlin/Lazy;", "Lkotlin/coroutines/CoroutineContext;", "c", "Lkotlin/Lazy;", "mainCoroutineContextLazy", "Ltb/d;", "memoryCacheLazy", "e", "diskCacheLazy", "Lhb/j$c;", "f", "Lhb/j$c;", "eventListenerFactory", "g", "Lhb/h;", "componentRegistry", "Ldc/r;", "Ldc/r;", "logger", "Lhb/l$a;", "Lhb/l$a;", "k", "()Lhb/l$a;", "extras", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Context application;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private ImageRequest.Defaults defaults = ImageRequest.Defaults.p;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private Lazy<? extends CoroutineContext> mainCoroutineContextLazy = null;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private Lazy<? extends tb.d> memoryCacheLazy = null;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private Lazy<? extends mb.a> diskCacheLazy = null;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private j.c eventListenerFactory = null;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private h componentRegistry = null;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private okio.r logger = null;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        private final Extras.a extras = new Extras.a();

        public a(@NotNull Context context) {
            this.application = okio.d.b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p2 e() {
            return g1.c().getImmediate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final tb.d f(a aVar) {
            return tb.d.a.d(new tb.d.a(), aVar.application, 0.0d, 2, null).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final mb.a g() {
            return mb.g.d();
        }

        @NotNull
        public final s d() {
            Context context = this.application;
            ImageRequest.Defaults defaults = this.defaults;
            ImageRequest.Defaults defaultsA = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : null, (8191 & 32) != 0 ? defaults.diskCachePolicy : null, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : this.extras.a());
            Lazy<? extends CoroutineContext> lazy = this.mainCoroutineContextLazy;
            if (lazy == null) {
                lazy = LazyKt.lazy(new Function0() { // from class: hb.p
                    public final Object invoke() {
                        return s.a.e();
                    }
                });
            }
            Lazy<? extends tb.d> lazy2 = this.memoryCacheLazy;
            if (lazy2 == null) {
                lazy2 = LazyKt.lazy(new Function0() { // from class: hb.q
                    public final Object invoke() {
                        return s.a.f(this.a);
                    }
                });
            }
            Lazy<? extends mb.a> lazy3 = this.diskCacheLazy;
            if (lazy3 == null) {
                lazy3 = LazyKt.lazy(new Function0() { // from class: hb.r
                    public final Object invoke() {
                        return s.a.g();
                    }
                });
            }
            j.c cVar = this.eventListenerFactory;
            if (cVar == null) {
                cVar = j.c.b;
            }
            h hVar = this.componentRegistry;
            if (hVar == null) {
                hVar = new h();
            }
            return new w(new w.Options(context, defaultsA, lazy, lazy2, lazy3, cVar, hVar, this.logger));
        }

        @NotNull
        public final a h(@NotNull h components) {
            this.componentRegistry = components;
            return this;
        }

        @NotNull
        public final a i(@Nullable mb.a diskCache) {
            this.diskCacheLazy = LazyKt.lazyOf(diskCache);
            return this;
        }

        @NotNull
        public final a j(@NotNull yb.c policy) {
            ImageRequest.Defaults defaults = this.defaults;
            this.defaults = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : null, (8191 & 32) != 0 ? defaults.diskCachePolicy : policy, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : null);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final Extras.a getExtras() {
            return this.extras;
        }

        @NotNull
        public final a l(@NotNull yb.c policy) {
            ImageRequest.Defaults defaults = this.defaults;
            this.defaults = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : policy, (8191 & 32) != 0 ? defaults.diskCachePolicy : null, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : null);
            return this;
        }
    }

    @Nullable
    mb.a a();

    @NotNull
    yb.d b(@NotNull ImageRequest request);

    @NotNull
    ImageRequest.Defaults c();

    @Nullable
    Object d(@NotNull ImageRequest imageRequest, @NotNull Continuation<? super yb.k> continuation);

    @Nullable
    tb.d e();

    @NotNull
    h getComponents();
}
