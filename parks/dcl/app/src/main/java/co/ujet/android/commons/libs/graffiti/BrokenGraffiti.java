package co.ujet.android.commons.libs.graffiti;

import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.fallback_indication.element.FallbackIndicationElement;

/* JADX INFO: compiled from: BrokenGraffiti.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\t\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\bH\u0016J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0016¨\u0006\u001a"}, d2 = {"Lco/ujet/android/commons/libs/graffiti/BrokenGraffiti;", "Lco/ujet/android/commons/libs/graffiti/Graffiti;", "()V", "diskCache", "use", "", FallbackIndicationElement.ELEMENT, "resId", "", "from", "uri", "Landroid/net/Uri;", "path", "", "get", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "into", "imageView", "Landroid/widget/ImageView;", "memCache", "radius", "resize", "width", "height", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BrokenGraffiti extends Graffiti {
    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public BrokenGraffiti diskCache(boolean use) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public BrokenGraffiti fallback(int resId) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiSource
    public BrokenGraffiti from(Uri uri) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiSource
    public BrokenGraffiti from(String path) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public void get(BitmapListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public void into(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public BrokenGraffiti listener(BitmapListener listener) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public BrokenGraffiti memCache(boolean use) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public BrokenGraffiti radius(int radius) {
        return this;
    }

    @Override // co.ujet.android.commons.libs.graffiti.Graffiti, co.ujet.android.commons.libs.graffiti.misc.GraffitiChaining
    public BrokenGraffiti resize(int width, int height) {
        return this;
    }
}
