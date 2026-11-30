package co.ujet.android.commons.libs.graffiti;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import co.ujet.android.commons.libs.graffiti.cache.BitmapCache;
import co.ujet.android.commons.libs.graffiti.cache.BitmapDiskCache;
import co.ujet.android.commons.libs.graffiti.cache.BitmapDiskCacheRemover;
import co.ujet.android.commons.libs.graffiti.cache.BitmapMemCache;
import co.ujet.android.commons.libs.graffiti.cache.BitmapMemCacheRemover;
import co.ujet.android.commons.libs.graffiti.decoder.BitmapDecoder;
import co.ujet.android.commons.libs.graffiti.decoder.DecodeOptions;
import co.ujet.android.commons.libs.graffiti.loader.DiskCacheLoader;
import co.ujet.android.commons.libs.graffiti.loader.FileLoader;
import co.ujet.android.commons.libs.graffiti.loader.ImageLoader;
import co.ujet.android.commons.libs.graffiti.loader.UriLoader;
import co.ujet.android.commons.libs.graffiti.loader.UrlLoader;
import co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining;
import co.ujet.android.commons.libs.graffiti.misc.GraffitiSource;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.fallback_indication.element.FallbackIndicationElement;

/* JADX INFO: compiled from: Graffiti.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 12\u00020\u00012\u00020\u0002:\u0003012B\u0007\b\u0010¢\u0006\u0002\u0010\u0003B\u000f\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\fH\u0002J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0012\u0010\u001e\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u001e\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016J\u0011\u0010!\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002J\b\u0010\"\u001a\u00020\u0011H\u0002J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002J\u0014\u0010&\u001a\u0004\u0018\u00010'2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010(\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0011H\u0002J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0016J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010,\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\nH\u0016J\u0018\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\nH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Graffiti;", "Lco/ujet/android/commons/libs/graffiti/misc/GraffitiSource;", "Lco/ujet/android/commons/libs/graffiti/misc/GraffitiChaining;", "()V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "decodeOptions", "Lco/ujet/android/commons/libs/graffiti/decoder/DecodeOptions;", "fallbackResId", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "radius", "resources", "Landroid/content/res/Resources;", "source", "", "sourceUri", "Landroid/net/Uri;", "useDiskCache", "", "useMemCache", "diskCache", "use", "enqueue", "", "doneListener", FallbackIndicationElement.ELEMENT, "resId", "from", "uri", "path", "get", "getCacheKey", "getDiskCache", "Lco/ujet/android/commons/libs/graffiti/cache/BitmapCache;", "cacheKey", "getImageLoader", "Lco/ujet/android/commons/libs/graffiti/loader/ImageLoader;", "getMemCache", "into", "imageView", "Landroid/widget/ImageView;", "memCache", "resize", "width", "height", "BitmapListenerCaller", "Companion", "ImageViewBitmapSetter", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Graffiti implements GraffitiSource, GraffitiChaining {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    private final DecodeOptions decodeOptions;
    private int fallbackResId;
    private BitmapListener listener;
    private int radius;
    private final Resources resources;
    private String source;
    private Uri sourceUri;
    private boolean useDiskCache;
    private boolean useMemCache;

    public /* synthetic */ Graffiti(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @JvmStatic
    public static final GraffitiSource with(Context context) {
        return INSTANCE.with(context);
    }

    public Graffiti() {
        this.decodeOptions = new DecodeOptions();
        this.useMemCache = true;
        this.useDiskCache = true;
        this.context = null;
        this.resources = null;
    }

    private Graffiti(Context context) {
        this.decodeOptions = new DecodeOptions();
        this.useMemCache = true;
        this.useDiskCache = true;
        this.context = context;
        this.resources = context.getResources();
    }

    @Override // co.ujet.android.commons.libs.graffiti.misc.GraffitiSource
    public GraffitiChaining from(String path) {
        this.source = path;
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.misc.GraffitiSource
    public GraffitiChaining from(Uri uri) {
        this.sourceUri = uri;
        return this;
    }

    public GraffitiChaining fallback(int resId) {
        this.fallbackResId = resId;
        return this;
    }

    public GraffitiChaining resize(int width, int height) {
        this.decodeOptions.setResize(width, height);
        return this;
    }

    public GraffitiChaining listener(BitmapListener listener) {
        this.listener = listener;
        return this;
    }

    public GraffitiChaining memCache(boolean use) {
        this.useMemCache = use;
        return this;
    }

    public GraffitiChaining diskCache(boolean use) {
        this.useDiskCache = use;
        return this;
    }

    public GraffitiChaining radius(int radius) {
        this.radius = radius;
        return this;
    }

    public void into(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        enqueue(new ImageViewBitmapSetter(this, imageView));
    }

    public void get(BitmapListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        enqueue(listener);
    }

    private final void enqueue(BitmapListener doneListener) {
        String cacheKey = getCacheKey();
        Bitmap cache = BitmapMemCache.INSTANCE.getCache(cacheKey);
        if (cache != null) {
            new BitmapListenerCaller(CollectionsKt.listOfNotNull((Object[]) new BitmapListener[]{this.listener, doneListener})).onReady(cache);
            return;
        }
        ImageLoader imageLoader = getImageLoader(cacheKey);
        if (imageLoader == null) {
            return;
        }
        Worker.INSTANCE.enqueue(new Job().cacheKey(cacheKey).loader(new DiskCacheLoader(this.context, this.source, cacheKey)).loader(imageLoader).decoder(new BitmapDecoder(this.decodeOptions)).cache(getMemCache(cacheKey)).cache(getDiskCache(cacheKey)).radius(this.radius).done(new BitmapListenerCaller(CollectionsKt.listOfNotNull((Object[]) new BitmapListener[]{this.listener, doneListener}))));
    }

    private final String getCacheKey() {
        int resizeWidth = this.decodeOptions.getResizeWidth();
        int resizeHeight = this.decodeOptions.getResizeHeight();
        String strValueOf = this.source;
        if (strValueOf == null) {
            strValueOf = String.valueOf(this.sourceUri);
        }
        if (resizeHeight <= 0 || resizeWidth <= 0) {
            return GraffitiUtil.INSTANCE.getCacheKey(strValueOf);
        }
        return GraffitiUtil.INSTANCE.getCacheKey(strValueOf, resizeWidth, resizeHeight);
    }

    private final ImageLoader getImageLoader(String cacheKey) {
        Uri uri = this.sourceUri;
        if (uri != null) {
            return new UriLoader(this.context, uri, cacheKey);
        }
        String str = this.source;
        if (str != null && StringsKt.startsWith$default(str, "http", false, 2, (Object) null)) {
            return new UrlLoader(this.context, this.source, cacheKey);
        }
        String str2 = this.source;
        if (str2 == null) {
            return null;
        }
        return new FileLoader(str2);
    }

    private final BitmapCache getMemCache(String cacheKey) {
        if (this.useMemCache) {
            return new BitmapMemCache(cacheKey);
        }
        return new BitmapMemCacheRemover(cacheKey);
    }

    private final BitmapCache getDiskCache(String cacheKey) {
        if (this.useDiskCache) {
            return new BitmapDiskCache(this.context, this.source, cacheKey);
        }
        return new BitmapDiskCacheRemover(this.context, this.source, cacheKey);
    }

    /* JADX INFO: compiled from: Graffiti.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Graffiti$BitmapListenerCaller;", "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "listeners", "", "(Ljava/util/List;)V", "onFailed", "", "onReady", "bitmap", "Landroid/graphics/Bitmap;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGraffiti.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Graffiti.kt\nco/ujet/android/commons/libs/graffiti/Graffiti$BitmapListenerCaller\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n1855#2,2:264\n1855#2,2:266\n*S KotlinDebug\n*F\n+ 1 Graffiti.kt\nco/ujet/android/commons/libs/graffiti/Graffiti$BitmapListenerCaller\n*L\n228#1:264,2\n234#1:266,2\n*E\n"})
    private static final class BitmapListenerCaller implements BitmapListener {
        private final List<BitmapListener> listeners;

        /* JADX WARN: Multi-variable type inference failed */
        public BitmapListenerCaller(List<? extends BitmapListener> listeners) {
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this.listeners = listeners;
        }

        @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
        public void onReady(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((BitmapListener) it.next()).onReady(bitmap);
            }
        }

        @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
        public void onFailed() {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((BitmapListener) it.next()).onFailed();
            }
        }
    }

    /* JADX INFO: compiled from: Graffiti.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Graffiti$ImageViewBitmapSetter;", "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "imageView", "Landroid/widget/ImageView;", "(Lco/ujet/android/commons/libs/graffiti/Graffiti;Landroid/widget/ImageView;)V", "onFailed", "", "onReady", "bitmap", "Landroid/graphics/Bitmap;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class ImageViewBitmapSetter implements BitmapListener {
        private final ImageView imageView;
        final /* synthetic */ Graffiti this$0;

        public ImageViewBitmapSetter(Graffiti graffiti, ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            this.this$0 = graffiti;
            this.imageView = imageView;
        }

        @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
        public void onReady(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.imageView.setImageBitmap(bitmap);
        }

        @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
        public void onFailed() {
            if (this.this$0.fallbackResId == 0 || this.this$0.resources == null || this.this$0.context == null) {
                return;
            }
            this.imageView.setImageDrawable(ResourcesCompat.getDrawable(this.this$0.resources, this.this$0.fallbackResId, this.this$0.context.getTheme()));
        }
    }

    /* JADX INFO: compiled from: Graffiti.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Graffiti$Companion;", "", "()V", "with", "Lco/ujet/android/commons/libs/graffiti/misc/GraffitiSource;", "context", "Landroid/content/Context;", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final GraffitiSource with(Context context) {
            if (context != null) {
                return new Graffiti(context, null);
            }
            return new BrokenGraffiti();
        }
    }
}
