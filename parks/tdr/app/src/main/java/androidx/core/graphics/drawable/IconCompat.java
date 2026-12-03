package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import p123z0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f8549k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f8551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f8552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f8553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f8556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f8557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f8559j;

    static class a {
        static int a(Object obj) {
            return c.a(obj);
        }

        static String b(Object obj) {
            return c.b(obj);
        }

        static int c(Object obj) {
            return c.c(obj);
        }

        static Uri d(Object obj) {
            return c.d(obj);
        }

        static Icon e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f8550a) {
                case BuildConfig.VERSION_CODE /* -1 */:
                    return (Icon) iconCompat.f8551b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f8551b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.g(), iconCompat.f8554e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f8551b, iconCompat.f8554e, iconCompat.f8555f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f8551b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.a((Bitmap) iconCompat.f8551b);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iconCreateWithBitmap = d.a(iconCompat.i());
                    break;
            }
            ColorStateList colorStateList = iconCompat.f8556g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f8557h;
            if (mode != IconCompat.f8549k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    static class b {
        static Icon a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f8550a = -1;
        this.f8552c = null;
        this.f8553d = null;
        this.f8554e = 0;
        this.f8555f = 0;
        this.f8556g = null;
        this.f8557h = f8549k;
        this.f8558i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z4) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f5 = iMin;
        float f6 = 0.5f * f5;
        float f7 = 0.9166667f * f6;
        if (z4) {
            float f8 = 0.010416667f * f5;
            paint.setColor(0);
            paint.setShadowLayer(f8, 0.0f, f5 * 0.020833334f, 1023410176);
            canvas.drawCircle(f6, f6, f7, paint);
            paint.setShadowLayer(f8, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f6, f6, f7, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f6, f6, f7, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        p062m0.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f8551b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Context context, int i5) {
        p062m0.c.c(context);
        return d(context.getResources(), context.getPackageName(), i5);
    }

    public static IconCompat d(Resources resources, String str, int i5) {
        p062m0.c.c(str);
        if (i5 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f8554e = i5;
        if (resources != null) {
            try {
                iconCompat.f8551b = resources.getResourceName(i5);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f8551b = str;
        }
        iconCompat.f8559j = str;
        return iconCompat;
    }

    private static String o(int i5) {
        switch (i5) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap e() {
        int i5 = this.f8550a;
        if (i5 == -1) {
            Object obj = this.f8551b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i5 == 1) {
            return (Bitmap) this.f8551b;
        }
        if (i5 == 5) {
            return a((Bitmap) this.f8551b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int f() {
        int i5 = this.f8550a;
        if (i5 == -1) {
            return a.a(this.f8551b);
        }
        if (i5 == 2) {
            return this.f8554e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String g() {
        int i5 = this.f8550a;
        if (i5 == -1) {
            return a.b(this.f8551b);
        }
        if (i5 == 2) {
            String str = this.f8559j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f8551b).split(":", -1)[0] : this.f8559j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int h() {
        int i5 = this.f8550a;
        return i5 == -1 ? a.c(this.f8551b) : i5;
    }

    public Uri i() {
        int i5 = this.f8550a;
        if (i5 == -1) {
            return a.d(this.f8551b);
        }
        if (i5 == 4 || i5 == 6) {
            return Uri.parse((String) this.f8551b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public void j() {
        this.f8557h = PorterDuff.Mode.valueOf(this.f8558i);
        switch (this.f8550a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                Parcelable parcelable = this.f8553d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f8551b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f8553d;
                if (parcelable2 != null) {
                    this.f8551b = parcelable2;
                    return;
                }
                byte[] bArr = this.f8552c;
                this.f8551b = bArr;
                this.f8550a = 3;
                this.f8554e = 0;
                this.f8555f = bArr.length;
                return;
            case 2:
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(this.f8552c, Charset.forName("UTF-16"));
                this.f8551b = str;
                if (this.f8550a == 2 && this.f8559j == null) {
                    this.f8559j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f8551b = this.f8552c;
                return;
        }
    }

    public void k(boolean z4) {
        this.f8558i = this.f8557h.name();
        switch (this.f8550a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                if (z4) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f8553d = (Parcelable) this.f8551b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z4) {
                    this.f8553d = (Parcelable) this.f8551b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f8551b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f8552c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f8552c = ((String) this.f8551b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f8552c = (byte[]) this.f8551b;
                return;
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f8552c = this.f8551b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Bundle l() {
        Bundle bundle = new Bundle();
        switch (this.f8550a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                bundle.putParcelable("obj", (Parcelable) this.f8551b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f8551b);
                break;
            case 2:
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                bundle.putString("obj", (String) this.f8551b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f8551b);
                break;
        }
        bundle.putInt("type", this.f8550a);
        bundle.putInt("int1", this.f8554e);
        bundle.putInt("int2", this.f8555f);
        bundle.putString("string1", this.f8559j);
        ColorStateList colorStateList = this.f8556g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f8557h;
        if (mode != f8549k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    public Icon m() {
        return n(null);
    }

    public Icon n(Context context) {
        return a.e(this, context);
    }

    public String toString() {
        if (this.f8550a == -1) {
            return String.valueOf(this.f8551b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(o(this.f8550a));
        switch (this.f8550a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f8551b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f8551b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f8559j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f8554e);
                if (this.f8555f != 0) {
                    sb.append(" off=");
                    sb.append(this.f8555f);
                }
                break;
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                sb.append(" uri=");
                sb.append(this.f8551b);
                break;
        }
        if (this.f8556g != null) {
            sb.append(" tint=");
            sb.append(this.f8556g);
        }
        if (this.f8557h != f8549k) {
            sb.append(" mode=");
            sb.append(this.f8557h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i5) {
        this.f8552c = null;
        this.f8553d = null;
        this.f8554e = 0;
        this.f8555f = 0;
        this.f8556g = null;
        this.f8557h = f8549k;
        this.f8558i = null;
        this.f8550a = i5;
    }
}
