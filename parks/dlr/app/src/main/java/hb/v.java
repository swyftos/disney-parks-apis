package hb;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u000e\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0006*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016*\n\u0010\u0017\"\u00020\u00002\u00020\u0000*\n\u0010\u0019\"\u00020\u00182\u00020\u0018¨\u0006\u001a"}, d2 = {"Landroid/graphics/Bitmap;", "", "shareable", "Lhb/a;", "b", "(Landroid/graphics/Bitmap;Z)Lhb/a;", "Lhb/n;", "", "width", "height", "e", "(Lhb/n;II)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "config", "f", "(Lhb/n;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Drawable;", "c", "(Landroid/graphics/drawable/Drawable;)Lhb/n;", "Landroid/content/res/Resources;", "resources", "a", "(Lhb/n;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;", "Bitmap", "Landroid/graphics/Canvas;", "Canvas", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nImage.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Image.android.kt\ncoil3/Image_androidKt\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,161:1\n89#2:162\n42#2,3:163\n27#3:166\n*S KotlinDebug\n*F\n+ 1 Image.android.kt\ncoil3/Image_androidKt\n*L\n54#1:162\n54#1:163,3\n96#1:166\n*E\n"})
public final class v {
    @NotNull
    public static final Drawable a(@NotNull n nVar, @NotNull Resources resources) {
        if (nVar instanceof DrawableImage) {
            return ((DrawableImage) nVar).getDrawable();
        }
        return nVar instanceof BitmapImage ? new BitmapDrawable(resources, ((BitmapImage) nVar).getBitmap()) : new o(nVar);
    }

    @JvmOverloads
    @NotNull
    public static final BitmapImage b(@NotNull Bitmap bitmap, boolean z) {
        return new BitmapImage(bitmap, z);
    }

    @NotNull
    public static final n c(@NotNull Drawable drawable) {
        return drawable instanceof BitmapDrawable ? d(((BitmapDrawable) drawable).getBitmap(), false, 1, null) : new DrawableImage(drawable, false);
    }

    public static /* synthetic */ BitmapImage d(Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return b(bitmap, z);
    }

    @JvmOverloads
    @NotNull
    public static final Bitmap e(@NotNull n nVar, int i, int i2) {
        Bitmap.Config config = nVar instanceof BitmapImage ? ((BitmapImage) nVar).getBitmap().getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return f(nVar, i, i2, config);
    }

    @NotNull
    public static final Bitmap f(@NotNull n nVar, int i, int i2, @NotNull Bitmap.Config config) {
        if (nVar instanceof BitmapImage) {
            BitmapImage bitmapImage = (BitmapImage) nVar;
            if (bitmapImage.getBitmap().getWidth() == i && bitmapImage.getBitmap().getHeight() == i2 && bitmapImage.getBitmap().getConfig() == config) {
                return bitmapImage.getBitmap();
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        nVar.b(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap g(n nVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = nVar.getWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = nVar.getHeight();
        }
        return e(nVar, i, i2);
    }
}
