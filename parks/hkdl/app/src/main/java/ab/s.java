package ab;

import android.content.Context;
import apptentive.com.android.feedback.utils.StreamSearcher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p2;
import rb.ImageRequest;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u001aJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0001"}, d2 = {"Lab/s;", "", "Lrb/f;", "request", "Lrb/d;", "d", "(Lrb/f;)Lrb/d;", "Lrb/l;", "e", "(Lrb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lab/s$a;", "c", "()Lab/s$a;", "Lrb/f$b;", "b", "()Lrb/f$b;", "defaults", "Lab/h;", "getComponents", "()Lab/h;", "components", "Lmb/d;", "f", "()Lmb/d;", "memoryCache", "Lfb/a;", "a", "()Lfb/a;", "diskCache", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface s {
    fb.a a();

    ImageRequest.Defaults b();

    a c();

    rb.d d(ImageRequest request);

    Object e(ImageRequest imageRequest, Continuation<? super rb.l> continuation);

    mb.d f();

    h getComponents();

    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00002\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R \u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010(R \u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00106R\u0017\u0010<\u001a\u0002088\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lab/s$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lab/w$a;", "options", "(Lab/w$a;)V", "Lab/h;", "components", "h", "(Lab/h;)Lab/s$a;", "Lfb/a;", "diskCache", "i", "(Lfb/a;)Lab/s$a;", "Lkotlin/Function0;", "initializer", "j", "(Lkotlin/jvm/functions/Function0;)Lab/s$a;", "Lrb/c;", "policy", "m", "(Lrb/c;)Lab/s$a;", "k", "Lab/s;", "d", "()Lab/s;", "a", "Landroid/content/Context;", "application", "Lrb/f$b;", "b", "Lrb/f$b;", "defaults", "Lkotlin/Lazy;", "Lkotlin/coroutines/CoroutineContext;", "c", "Lkotlin/Lazy;", "mainCoroutineContextLazy", "Lmb/d;", "memoryCacheLazy", "e", "diskCacheLazy", "Lab/j$c;", "f", "Lab/j$c;", "eventListenerFactory", "g", "Lab/h;", "componentRegistry", "Lwb/r;", "Lwb/r;", "logger", "Lab/l$a;", "Lab/l$a;", "l", "()Lab/l$a;", "extras", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Context application;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private ImageRequest.Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Lazy<? extends CoroutineContext> mainCoroutineContextLazy;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Lazy<? extends mb.d> memoryCacheLazy;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private Lazy<? extends fb.a> diskCacheLazy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private j.c eventListenerFactory;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private h componentRegistry;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private p002wb.r logger;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final Extras.a extras;

        public a(Context context) {
            this.application = p002wb.d.b(context);
            this.defaults = ImageRequest.Defaults.p;
            this.mainCoroutineContextLazy = null;
            this.memoryCacheLazy = null;
            this.diskCacheLazy = null;
            this.eventListenerFactory = null;
            this.componentRegistry = null;
            this.logger = null;
            this.extras = new Extras.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p2 e() {
            return g1.c().getImmediate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final mb.d f(a aVar) {
            return mb.d.a.d(new mb.d.a(), aVar.application, 0.0d, 2, null).b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fb.a g() {
            return fb.h.d();
        }

        public final s d() {
            Context context = this.application;
            ImageRequest.Defaults defaults = this.defaults;
            ImageRequest.Defaults defaultsA = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : null, (8191 & 32) != 0 ? defaults.diskCachePolicy : null, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : this.extras.a());
            Lazy<? extends CoroutineContext> lazy = this.mainCoroutineContextLazy;
            if (lazy == null) {
                lazy = LazyKt.lazy(new Function0() { // from class: ab.p
                    public final Object invoke() {
                        return s.a.e();
                    }
                });
            }
            Lazy<? extends mb.d> lazy2 = this.memoryCacheLazy;
            if (lazy2 == null) {
                lazy2 = LazyKt.lazy(new Function0() { // from class: ab.q
                    public final Object invoke() {
                        return s.a.f(this.a);
                    }
                });
            }
            Lazy<? extends fb.a> lazy3 = this.diskCacheLazy;
            if (lazy3 == null) {
                lazy3 = LazyKt.lazy(new Function0() { // from class: ab.r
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

        public final a h(h components) {
            this.componentRegistry = components;
            return this;
        }

        public final a i(fb.a diskCache) {
            this.diskCacheLazy = LazyKt.lazyOf(diskCache);
            return this;
        }

        public final a j(Function0<? extends fb.a> initializer) {
            this.diskCacheLazy = LazyKt.lazy(initializer);
            return this;
        }

        public final a k(rb.c policy) {
            ImageRequest.Defaults defaults = this.defaults;
            this.defaults = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : null, (8191 & 32) != 0 ? defaults.diskCachePolicy : policy, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : null);
            return this;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Extras.a getExtras() {
            return this.extras;
        }

        public final a m(rb.c policy) {
            ImageRequest.Defaults defaults = this.defaults;
            this.defaults = defaults.a((8191 & 1) != 0 ? defaults.fileSystem : null, (8191 & 2) != 0 ? defaults.interceptorCoroutineContext : null, (8191 & 4) != 0 ? defaults.fetcherCoroutineContext : null, (8191 & 8) != 0 ? defaults.decoderCoroutineContext : null, (8191 & 16) != 0 ? defaults.memoryCachePolicy : policy, (8191 & 32) != 0 ? defaults.diskCachePolicy : null, (8191 & 64) != 0 ? defaults.networkCachePolicy : null, (8191 & 128) != 0 ? defaults.placeholderFactory : null, (8191 & 256) != 0 ? defaults.errorFactory : null, (8191 & 512) != 0 ? defaults.fallbackFactory : null, (8191 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? defaults.sizeResolver : null, (8191 & 2048) != 0 ? defaults.scale : null, (8191 & 4096) != 0 ? defaults.precision : null, (8191 & 8192) != 0 ? defaults.extras : null);
            return this;
        }

        public a(w.Options aVar) {
            this.application = aVar.getApplication();
            this.defaults = aVar.getDefaults();
            this.mainCoroutineContextLazy = aVar.g();
            this.memoryCacheLazy = aVar.h();
            this.diskCacheLazy = aVar.d();
            this.eventListenerFactory = aVar.getEventListenerFactory();
            this.componentRegistry = aVar.getComponentRegistry();
            this.logger = aVar.getLogger();
            this.extras = aVar.getDefaults().getExtras().d();
        }
    }
}
