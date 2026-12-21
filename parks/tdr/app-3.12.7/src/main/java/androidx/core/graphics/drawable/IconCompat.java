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
import p314y0.e;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f17901k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f17903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f17904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f17905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f17908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f17909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17910i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f17911j;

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
            switch (iconCompat.f17902a) {
                case BuildConfig.VERSION_CODE /* -1 */:
                    return (Icon) iconCompat.f17903b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f17903b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.g(), iconCompat.f17906e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f17903b, iconCompat.f17906e, iconCompat.f17907f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f17903b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.a((Bitmap) iconCompat.f17903b);
                    break;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    iconCreateWithBitmap = d.a(iconCompat.i());
                    break;
            }
            ColorStateList colorStateList = iconCompat.f17908g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f17909h;
            if (mode != IconCompat.f17901k) {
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
        this.f17902a = -1;
        this.f17904c = null;
        this.f17905d = null;
        this.f17906e = 0;
        this.f17907f = 0;
        this.f17908g = null;
        this.f17909h = f17901k;
        this.f17910i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z10) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        p146l0.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f17903b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Context context, int i10) {
        p146l0.c.c(context);
        return d(context.getResources(), context.getPackageName(), i10);
    }

    public static IconCompat d(Resources resources, String str, int i10) {
        p146l0.c.c(str);
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f17906e = i10;
        if (resources != null) {
            try {
                iconCompat.f17903b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f17903b = str;
        }
        iconCompat.f17911j = str;
        return iconCompat;
    }

    private static String o(int i10) {
        switch (i10) {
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
        int i10 = this.f17902a;
        if (i10 == -1) {
            Object obj = this.f17903b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f17903b;
        }
        if (i10 == 5) {
            return a((Bitmap) this.f17903b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int f() {
        int i10 = this.f17902a;
        if (i10 == -1) {
            return a.a(this.f17903b);
        }
        if (i10 == 2) {
            return this.f17906e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String g() {
        int i10 = this.f17902a;
        if (i10 == -1) {
            return a.b(this.f17903b);
        }
        if (i10 == 2) {
            String str = this.f17911j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f17903b).split(":", -1)[0] : this.f17911j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int h() {
        int i10 = this.f17902a;
        return i10 == -1 ? a.c(this.f17903b) : i10;
    }

    public Uri i() {
        int i10 = this.f17902a;
        if (i10 == -1) {
            return a.d(this.f17903b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f17903b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public void j() {
        this.f17909h = PorterDuff.Mode.valueOf(this.f17910i);
        switch (this.f17902a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                Parcelable parcelable = this.f17905d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f17903b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f17905d;
                if (parcelable2 != null) {
                    this.f17903b = parcelable2;
                    return;
                }
                byte[] bArr = this.f17904c;
                this.f17903b = bArr;
                this.f17902a = 3;
                this.f17906e = 0;
                this.f17907f = bArr.length;
                return;
            case 2:
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = new String(this.f17904c, Charset.forName("UTF-16"));
                this.f17903b = str;
                if (this.f17902a == 2 && this.f17911j == null) {
                    this.f17911j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f17903b = this.f17904c;
                return;
        }
    }

    public void k(boolean z10) {
        this.f17910i = this.f17909h.name();
        switch (this.f17902a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f17905d = (Parcelable) this.f17903b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f17905d = (Parcelable) this.f17903b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f17903b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f17904c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f17904c = ((String) this.f17903b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f17904c = (byte[]) this.f17903b;
                return;
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f17904c = this.f17903b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Bundle l() {
        Bundle bundle = new Bundle();
        switch (this.f17902a) {
            case BuildConfig.VERSION_CODE /* -1 */:
                bundle.putParcelable("obj", (Parcelable) this.f17903b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f17903b);
                break;
            case 2:
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                bundle.putString("obj", (String) this.f17903b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f17903b);
                break;
        }
        bundle.putInt("type", this.f17902a);
        bundle.putInt("int1", this.f17906e);
        bundle.putInt("int2", this.f17907f);
        bundle.putString("string1", this.f17911j);
        ColorStateList colorStateList = this.f17908g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f17909h;
        if (mode != f17901k) {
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
        if (this.f17902a == -1) {
            return String.valueOf(this.f17903b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(o(this.f17902a));
        switch (this.f17902a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f17903b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f17903b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f17911j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f17906e);
                if (this.f17907f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f17907f);
                }
                break;
            case 4:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                sb2.append(" uri=");
                sb2.append(this.f17903b);
                break;
        }
        if (this.f17908g != null) {
            sb2.append(" tint=");
            sb2.append(this.f17908g);
        }
        if (this.f17909h != f17901k) {
            sb2.append(" mode=");
            sb2.append(this.f17909h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    IconCompat(int i10) {
        this.f17904c = null;
        this.f17905d = null;
        this.f17906e = 0;
        this.f17907f = 0;
        this.f17908g = null;
        this.f17909h = f17901k;
        this.f17910i = null;
        this.f17902a = i10;
    }
}
