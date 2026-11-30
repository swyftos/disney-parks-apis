package co.ujet.android.commons.libs.graffiti;

import co.ujet.android.commons.libs.graffiti.cache.BitmapCache;
import co.ujet.android.commons.libs.graffiti.decoder.BitmapDecoder;
import co.ujet.android.commons.libs.graffiti.loader.ImageLoader;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\rJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lco/ujet/android/commons/libs/graffiti/Job;", "", "()V", "bitmapCaches", "Ljava/util/ArrayList;", "Lco/ujet/android/commons/libs/graffiti/cache/BitmapCache;", "getBitmapCaches", "()Ljava/util/ArrayList;", "<set-?>", "", "cacheKey", "getCacheKey", "()Ljava/lang/String;", "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "callback", "getCallback", "()Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "Lco/ujet/android/commons/libs/graffiti/decoder/BitmapDecoder;", "decoder", "getDecoder", "()Lco/ujet/android/commons/libs/graffiti/decoder/BitmapDecoder;", "imageLoaders", "Lco/ujet/android/commons/libs/graffiti/loader/ImageLoader;", "getImageLoaders", "", "radius", "getRadius", "()I", "cache", "bitmapCache", AnalyticsConstants.DONE_ACTION, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "loader", "imageLoader", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Job {
    private String cacheKey;
    private BitmapListener callback;
    private BitmapDecoder decoder;
    private int radius;
    private final ArrayList<ImageLoader> imageLoaders = new ArrayList<>();
    private final ArrayList<BitmapCache> bitmapCaches = new ArrayList<>();

    public final ArrayList<ImageLoader> getImageLoaders() {
        return this.imageLoaders;
    }

    public final ArrayList<BitmapCache> getBitmapCaches() {
        return this.bitmapCaches;
    }

    public final BitmapDecoder getDecoder() {
        return this.decoder;
    }

    public final BitmapListener getCallback() {
        return this.callback;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final Job loader(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.imageLoaders.add(imageLoader);
        return this;
    }

    public final Job decoder(BitmapDecoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.decoder = decoder;
        return this;
    }

    public final Job cache(BitmapCache bitmapCache) {
        Intrinsics.checkNotNullParameter(bitmapCache, "bitmapCache");
        this.bitmapCaches.add(bitmapCache);
        return this;
    }

    public final Job cacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.cacheKey = cacheKey;
        return this;
    }

    public final Job done(BitmapListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callback = listener;
        return this;
    }

    public final Job radius(int radius) {
        this.radius = radius;
        return this;
    }
}
