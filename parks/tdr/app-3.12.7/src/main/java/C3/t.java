package C3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class t<Data> implements o<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<Uri, Data> f976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f977b;

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f978a;

        public a(Resources resources) {
            this.f978a = resources;
        }

        @Override // C3.p
        public o<Integer, AssetFileDescriptor> d(s sVar) {
            return new t(this.f978a, sVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements p<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f979a;

        public b(Resources resources) {
            this.f979a = resources;
        }

        @Override // C3.p
        public o<Integer, InputStream> d(s sVar) {
            return new t(this.f979a, sVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements p<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f980a;

        public c(Resources resources) {
            this.f980a = resources;
        }

        @Override // C3.p
        public o<Integer, Uri> d(s sVar) {
            return new t(this.f980a, x.c());
        }
    }

    public t(Resources resources, o<Uri, Data> oVar) {
        this.f977b = resources;
        this.f976a = oVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f977b.getResourcePackageName(num.intValue()) + '/' + this.f977b.getResourceTypeName(num.intValue()) + '/' + this.f977b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    @Override // C3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(Integer num, int i10, int i11, p291w3.h hVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f976a.b(uriD, i10, i11, hVar);
    }

    @Override // C3.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(Integer num) {
        return true;
    }
}
