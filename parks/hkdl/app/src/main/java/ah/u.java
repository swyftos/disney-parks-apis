package ah;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class u<DataT> implements o<Uri, DataT> {
    private final Context a;
    private final o<Integer, DataT> b;

    private static final class a implements p<Uri, AssetFileDescriptor> {
        private final Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Uri, AssetFileDescriptor> e(s sVar) {
            return new u(this.a, sVar.d(Integer.class, AssetFileDescriptor.class));
        }
    }

    private static final class b implements p<Uri, InputStream> {
        private final Context a;

        b(Context context) {
            this.a = context;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Uri, InputStream> e(s sVar) {
            return new u(this.a, sVar.d(Integer.class, InputStream.class));
        }
    }

    u(Context context, o<Integer, DataT> oVar) {
        this.a = context.getApplicationContext();
        this.b = oVar;
    }

    public static p<Uri, AssetFileDescriptor> e(Context context) {
        return new a(context);
    }

    public static p<Uri, InputStream> f(Context context) {
        return new b(context);
    }

    private o.a<DataT> g(Uri uri, int i, int i2, ug.i iVar) {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.b.a(Integer.valueOf(i3), i, i2, iVar);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                LogInstrumentation.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                LogInstrumentation.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
            }
            return null;
        }
    }

    private o.a<DataT> h(Uri uri, int i, int i2, ug.i iVar) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.a.getPackageName());
        if (identifier != 0) {
            return this.b.a(Integer.valueOf(identifier), i, i2, iVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        LogInstrumentation.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<DataT> a(Uri uri, int i, int i2, ug.i iVar) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i, i2, iVar);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i, i2, iVar);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        LogInstrumentation.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.a.getPackageName().equals(uri.getAuthority());
    }
}
