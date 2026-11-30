package ah;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class t<Data> implements o<Integer, Data> {
    private final o<Uri, Data> a;
    private final Resources b;

    public static final class a implements p<Integer, AssetFileDescriptor> {
        private final Resources a;

        public a(Resources resources) {
            this.a = resources;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Integer, AssetFileDescriptor> e(s sVar) {
            return new t(this.a, sVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements p<Integer, InputStream> {
        private final Resources a;

        public b(Resources resources) {
            this.a = resources;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Integer, InputStream> e(s sVar) {
            return new t(this.a, sVar.d(Uri.class, InputStream.class));
        }
    }

    public static class c implements p<Integer, Uri> {
        private final Resources a;

        public c(Resources resources) {
            this.a = resources;
        }

        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<Integer, Uri> e(s sVar) {
            return new t(this.a, x.c());
        }
    }

    public t(Resources resources, o<Uri, Data> oVar) {
        this.b = resources;
        this.a = oVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + '/' + this.b.getResourceTypeName(num.intValue()) + '/' + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            LogInstrumentation.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(Integer num, int i, int i2, ug.i iVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.a.a(uriD, i, i2, iVar);
    }

    @Override // ah.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }
}
