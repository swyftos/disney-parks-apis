package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f7391k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f7393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f7394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f7395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f7398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f7399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f7401j;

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
            switch (iconCompat.f7392a) {
                case -1:
                    return (Icon) iconCompat.f7393b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f7393b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.g(), iconCompat.f7396e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f7393b, iconCompat.f7396e, iconCompat.f7397f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f7393b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.a((Bitmap) iconCompat.f7393b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.i());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.i());
                        }
                        InputStream inputStreamJ = iconCompat.j(context);
                        if (inputStreamJ == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.i());
                        }
                        iconCreateWithBitmap = b.a(BitmapFactory.decodeStream(inputStreamJ));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f7398g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f7399h;
            if (mode != IconCompat.f7391k) {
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
        this.f7392a = -1;
        this.f7394c = null;
        this.f7395d = null;
        this.f7396e = 0;
        this.f7397f = 0;
        this.f7398g = null;
        this.f7399h = f7391k;
        this.f7400i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z6) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f6 = iMin;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z6) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        t4.d.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f7393b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Context context, int i6) {
        t4.d.c(context);
        return d(context.getResources(), context.getPackageName(), i6);
    }

    public static IconCompat d(Resources resources, String str, int i6) {
        t4.d.c(str);
        if (i6 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f7396e = i6;
        if (resources != null) {
            try {
                iconCompat.f7393b = resources.getResourceName(i6);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f7393b = str;
        }
        iconCompat.f7401j = str;
        return iconCompat;
    }

    private static String p(int i6) {
        switch (i6) {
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
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap e() {
        int i6 = this.f7392a;
        if (i6 == -1) {
            Object obj = this.f7393b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i6 == 1) {
            return (Bitmap) this.f7393b;
        }
        if (i6 == 5) {
            return a((Bitmap) this.f7393b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int f() {
        int i6 = this.f7392a;
        if (i6 == -1) {
            return a.a(this.f7393b);
        }
        if (i6 == 2) {
            return this.f7396e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String g() {
        int i6 = this.f7392a;
        if (i6 == -1) {
            return a.b(this.f7393b);
        }
        if (i6 == 2) {
            String str = this.f7401j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f7393b).split(":", -1)[0] : this.f7401j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int h() {
        int i6 = this.f7392a;
        return i6 == -1 ? a.c(this.f7393b) : i6;
    }

    public Uri i() {
        int i6 = this.f7392a;
        if (i6 == -1) {
            return a.d(this.f7393b);
        }
        if (i6 == 4 || i6 == 6) {
            return Uri.parse((String) this.f7393b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream j(Context context) {
        Uri uriI = i();
        String scheme = uriI.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriI);
            } catch (Exception unused) {
                uriI.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f7393b));
        } catch (FileNotFoundException unused2) {
            uriI.toString();
            return null;
        }
    }

    public void k() {
        this.f7399h = PorterDuff.Mode.valueOf(this.f7400i);
        switch (this.f7392a) {
            case -1:
                Parcelable parcelable = this.f7395d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f7393b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f7395d;
                if (parcelable2 != null) {
                    this.f7393b = parcelable2;
                    return;
                }
                byte[] bArr = this.f7394c;
                this.f7393b = bArr;
                this.f7392a = 3;
                this.f7396e = 0;
                this.f7397f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f7394c, Charset.forName("UTF-16"));
                this.f7393b = str;
                if (this.f7392a == 2 && this.f7401j == null) {
                    this.f7401j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f7393b = this.f7394c;
                return;
        }
    }

    public void l(boolean z6) {
        this.f7400i = this.f7399h.name();
        switch (this.f7392a) {
            case -1:
                if (z6) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f7395d = (Parcelable) this.f7393b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z6) {
                    this.f7395d = (Parcelable) this.f7393b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f7393b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f7394c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f7394c = ((String) this.f7393b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f7394c = (byte[]) this.f7393b;
                return;
            case 4:
            case 6:
                this.f7394c = this.f7393b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Bundle m() {
        Bundle bundle = new Bundle();
        switch (this.f7392a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f7393b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f7393b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f7393b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f7393b);
                break;
        }
        bundle.putInt("type", this.f7392a);
        bundle.putInt("int1", this.f7396e);
        bundle.putInt("int2", this.f7397f);
        bundle.putString("string1", this.f7401j);
        ColorStateList colorStateList = this.f7398g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f7399h;
        if (mode != f7391k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    public Icon n() {
        return o(null);
    }

    public Icon o(Context context) {
        return a.e(this, context);
    }

    public String toString() {
        if (this.f7392a == -1) {
            return String.valueOf(this.f7393b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(p(this.f7392a));
        switch (this.f7392a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f7393b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f7393b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f7401j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f7396e);
                if (this.f7397f != 0) {
                    sb.append(" off=");
                    sb.append(this.f7397f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f7393b);
                break;
        }
        if (this.f7398g != null) {
            sb.append(" tint=");
            sb.append(this.f7398g);
        }
        if (this.f7399h != f7391k) {
            sb.append(" mode=");
            sb.append(this.f7399h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i6) {
        this.f7394c = null;
        this.f7395d = null;
        this.f7396e = 0;
        this.f7397f = 0;
        this.f7398g = null;
        this.f7399h = f7391k;
        this.f7400i = null;
        this.f7392a = i6;
    }
}
