package co.ujet.android.commons.libs.graffiti.misc;

import android.widget.ImageView;
import co.ujet.android.commons.libs.graffiti.BitmapListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jivesoftware.smackx.fallback_indication.element.FallbackIndicationElement;

/* JADX INFO: compiled from: GraffitiChaining.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0012\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH&J\u0012\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H&¨\u0006\u0014"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/misc/GraffitiChaining;", "", "diskCache", "use", "", FallbackIndicationElement.ELEMENT, "resId", "", "get", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "into", "imageView", "Landroid/widget/ImageView;", "memCache", "radius", "resize", "width", "height", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GraffitiChaining {
    GraffitiChaining diskCache(boolean use);

    GraffitiChaining fallback(int resId);

    void get(BitmapListener listener);

    void into(ImageView imageView);

    GraffitiChaining listener(BitmapListener listener);

    GraffitiChaining memCache(boolean use);

    GraffitiChaining radius(int radius);

    GraffitiChaining resize(int width, int height);
}
