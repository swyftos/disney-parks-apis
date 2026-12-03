package H3;

import R3.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
import p116x3.h;
import p116x3.j;

/* JADX INFO: compiled from: ResourceDrawableDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f implements j<Uri, Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p116x3.g<Resources.Theme> f1257b = p116x3.g.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1258a;

    public f(Context context) {
        this.f1258a = context.getApplicationContext();
    }

    private Context d(Uri uri, String str) {
        if (str.equals(this.f1258a.getPackageName())) {
            return this.f1258a;
        }
        try {
            return this.f1258a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e5) {
            if (str.contains(this.f1258a.getPackageName())) {
                return this.f1258a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e5);
        }
    }

    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e5) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e5);
        }
    }

    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<Drawable> a(Uri uri, int i5, int i6, h hVar) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextD = d(uri, authority);
            int iG = g(contextD, uri);
            Resources.Theme theme = ((String) k.d(authority)).equals(this.f1258a.getPackageName()) ? (Resources.Theme) hVar.c(f1257b) : null;
            return e.f(theme == null ? b.b(this.f1258a, contextD, iG) : b.a(this.f1258a, iG, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri, h hVar) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
