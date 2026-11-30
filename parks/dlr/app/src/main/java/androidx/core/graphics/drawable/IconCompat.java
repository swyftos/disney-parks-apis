package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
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
import android.graphics.drawable.Drawable;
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
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f7277k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f7279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f7280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f7281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f7284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f7285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f7287j;

    static class a {
        static IconCompat a(Object obj) {
            j.j(obj);
            int iD = d(obj);
            if (iD == 2) {
                return IconCompat.l(null, c(obj), b(obj));
            }
            if (iD == 4) {
                return IconCompat.i(e(obj));
            }
            if (iD == 6) {
                return IconCompat.f(e(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f7279b = obj;
            return iconCompat;
        }

        static int b(Object obj) {
            return c.a(obj);
        }

        static String c(Object obj) {
            return c.b(obj);
        }

        static int d(Object obj) {
            return c.c(obj);
        }

        static Uri e(Object obj) {
            return c.d(obj);
        }

        static Icon f(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f7278a) {
                case -1:
                    return (Icon) iconCompat.f7279b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f7279b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.o(), iconCompat.f7282e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f7279b, iconCompat.f7282e, iconCompat.f7283f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f7279b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.a((Bitmap) iconCompat.f7279b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.r());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.r());
                        }
                        InputStream inputStreamS = iconCompat.s(context);
                        if (inputStreamS == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.r());
                        }
                        iconCreateWithBitmap = b.a(BitmapFactory.decodeStream(inputStreamS));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f7284g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f7285h;
            if (mode != IconCompat.f7277k) {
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
        this.f7278a = -1;
        this.f7280c = null;
        this.f7281d = null;
        this.f7282e = 0;
        this.f7283f = 0;
        this.f7284g = null;
        this.f7285h = f7277k;
        this.f7286i = null;
    }

    public static IconCompat b(Bundle bundle) {
        int i6 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i6);
        iconCompat.f7282e = bundle.getInt("int1");
        iconCompat.f7283f = bundle.getInt("int2");
        iconCompat.f7287j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f7284g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f7285h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i6) {
            case -1:
            case 1:
            case 5:
                iconCompat.f7279b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f7279b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f7279b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    public static IconCompat c(Icon icon) {
        return a.a(icon);
    }

    public static IconCompat d(Icon icon) {
        if (a.d(icon) == 2 && a.b(icon) == 0) {
            return null;
        }
        return a.a(icon);
    }

    static Bitmap e(Bitmap bitmap, boolean z5) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f6 = iMin;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z5) {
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

    public static IconCompat f(Uri uri) {
        x4.d.c(uri);
        return g(uri.toString());
    }

    public static IconCompat g(String str) {
        x4.d.c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f7279b = str;
        return iconCompat;
    }

    public static IconCompat h(Bitmap bitmap) {
        x4.d.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f7279b = bitmap;
        return iconCompat;
    }

    public static IconCompat i(Uri uri) {
        x4.d.c(uri);
        return j(uri.toString());
    }

    public static IconCompat j(String str) {
        x4.d.c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f7279b = str;
        return iconCompat;
    }

    public static IconCompat k(Context context, int i6) {
        x4.d.c(context);
        return l(context.getResources(), context.getPackageName(), i6);
    }

    public static IconCompat l(Resources resources, String str, int i6) {
        x4.d.c(str);
        if (i6 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f7282e = i6;
        if (resources != null) {
            try {
                iconCompat.f7279b = resources.getResourceName(i6);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f7279b = str;
        }
        iconCompat.f7287j = str;
        return iconCompat;
    }

    static Resources p(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            String.format("Unable to find pkg=%s for icon", str);
            return null;
        }
    }

    private static String z(int i6) {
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

    public void a(Context context) {
        Object obj;
        int identifier;
        if (this.f7278a != 2 || (obj = this.f7279b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(":")) {
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4) || this.f7282e == (identifier = p(context, o()).getIdentifier(str4, str3, str5))) {
                return;
            }
            this.f7282e = identifier;
        }
    }

    public Bitmap m() {
        int i6 = this.f7278a;
        if (i6 == -1) {
            Object obj = this.f7279b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i6 == 1) {
            return (Bitmap) this.f7279b;
        }
        if (i6 == 5) {
            return e((Bitmap) this.f7279b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int n() {
        int i6 = this.f7278a;
        if (i6 == -1) {
            return a.b(this.f7279b);
        }
        if (i6 == 2) {
            return this.f7282e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String o() {
        int i6 = this.f7278a;
        if (i6 == -1) {
            return a.c(this.f7279b);
        }
        if (i6 == 2) {
            String str = this.f7287j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f7279b).split(":", -1)[0] : this.f7287j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int q() {
        int i6 = this.f7278a;
        return i6 == -1 ? a.d(this.f7279b) : i6;
    }

    public Uri r() {
        int i6 = this.f7278a;
        if (i6 == -1) {
            return a.e(this.f7279b);
        }
        if (i6 == 4 || i6 == 6) {
            return Uri.parse((String) this.f7279b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream s(Context context) {
        Uri uriR = r();
        String scheme = uriR.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriR);
            } catch (Exception unused) {
                uriR.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f7279b));
        } catch (FileNotFoundException unused2) {
            uriR.toString();
            return null;
        }
    }

    public Drawable t(Context context) {
        a(context);
        return y(context).loadDrawable(context);
    }

    public String toString() {
        if (this.f7278a == -1) {
            return String.valueOf(this.f7279b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(z(this.f7278a));
        switch (this.f7278a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f7279b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f7279b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f7287j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(n())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f7282e);
                if (this.f7283f != 0) {
                    sb.append(" off=");
                    sb.append(this.f7283f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f7279b);
                break;
        }
        if (this.f7284g != null) {
            sb.append(" tint=");
            sb.append(this.f7284g);
        }
        if (this.f7285h != f7277k) {
            sb.append(" mode=");
            sb.append(this.f7285h);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.f7285h = PorterDuff.Mode.valueOf(this.f7286i);
        switch (this.f7278a) {
            case -1:
                Parcelable parcelable = this.f7281d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f7279b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f7281d;
                if (parcelable2 != null) {
                    this.f7279b = parcelable2;
                    return;
                }
                byte[] bArr = this.f7280c;
                this.f7279b = bArr;
                this.f7278a = 3;
                this.f7282e = 0;
                this.f7283f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f7280c, Charset.forName("UTF-16"));
                this.f7279b = str;
                if (this.f7278a == 2 && this.f7287j == null) {
                    this.f7287j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f7279b = this.f7280c;
                return;
        }
    }

    public void v(boolean z5) {
        this.f7286i = this.f7285h.name();
        switch (this.f7278a) {
            case -1:
                if (z5) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f7281d = (Parcelable) this.f7279b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z5) {
                    this.f7281d = (Parcelable) this.f7279b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f7279b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f7280c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f7280c = ((String) this.f7279b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f7280c = (byte[]) this.f7279b;
                return;
            case 4:
            case 6:
                this.f7280c = this.f7279b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Bundle w() {
        Bundle bundle = new Bundle();
        switch (this.f7278a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f7279b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f7279b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f7279b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f7279b);
                break;
        }
        bundle.putInt("type", this.f7278a);
        bundle.putInt("int1", this.f7282e);
        bundle.putInt("int2", this.f7283f);
        bundle.putString("string1", this.f7287j);
        ColorStateList colorStateList = this.f7284g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f7285h;
        if (mode != f7277k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    public Icon x() {
        return y(null);
    }

    public Icon y(Context context) {
        return a.f(this, context);
    }

    IconCompat(int i6) {
        this.f7280c = null;
        this.f7281d = null;
        this.f7282e = 0;
        this.f7283f = 0;
        this.f7284g = null;
        this.f7285h = f7277k;
        this.f7286i = null;
        this.f7278a = i6;
    }
}
