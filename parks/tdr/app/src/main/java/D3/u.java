package D3;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: ResourceUriLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u<DataT> implements o<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o<Integer, DataT> f763b;

    /* JADX INFO: compiled from: ResourceUriLoader.java */
    private static final class a implements p<Uri, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f764a;

        a(Context context) {
            this.f764a = context;
        }

        @Override // D3.p
        public o<Uri, AssetFileDescriptor> d(s sVar) {
            return new u(this.f764a, sVar.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceUriLoader.java */
    private static final class b implements p<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f765a;

        b(Context context) {
            this.f765a = context;
        }

        @Override // D3.p
        public o<Uri, InputStream> d(s sVar) {
            return new u(this.f765a, sVar.d(Integer.class, InputStream.class));
        }
    }

    u(Context context, o<Integer, DataT> oVar) {
        this.f762a = context.getApplicationContext();
        this.f763b = oVar;
    }

    public static p<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static p<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    private o.a<DataT> g(Uri uri, int i5, int i6, p116x3.h hVar) {
        try {
            int i7 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i7 != 0) {
                return this.f763b.a(Integer.valueOf(i7), i5, i6, hVar);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e5) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e5);
            }
            return null;
        }
    }

    private o.a<DataT> h(Uri uri, int i5, int i6, p116x3.h hVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f762a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f762a.getPackageName());
        if (identifier != 0) {
            return this.f763b.a(Integer.valueOf(identifier), i5, i6, hVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> a(Uri uri, int i5, int i6, p116x3.h hVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i5, i6, hVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i5, i6, hVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // D3.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f762a.getPackageName().equals(uri.getAuthority());
    }
}
