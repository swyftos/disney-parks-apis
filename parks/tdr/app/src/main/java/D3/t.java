package D3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class t<Data> implements o<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<Uri, Data> f757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f758b;

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f759a;

        public a(Resources resources) {
            this.f759a = resources;
        }

        @Override // D3.p
        public o<Integer, AssetFileDescriptor> d(s sVar) {
            return new t(this.f759a, sVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements p<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f760a;

        public b(Resources resources) {
            this.f760a = resources;
        }

        @Override // D3.p
        public o<Integer, InputStream> d(s sVar) {
            return new t(this.f760a, sVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements p<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f761a;

        public c(Resources resources) {
            this.f761a = resources;
        }

        @Override // D3.p
        public o<Integer, Uri> d(s sVar) {
            return new t(this.f761a, x.c());
        }
    }

    public t(Resources resources, o<Uri, Data> oVar) {
        this.f758b = resources;
        this.f757a = oVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f758b.getResourcePackageName(num.intValue()) + '/' + this.f758b.getResourceTypeName(num.intValue()) + '/' + this.f758b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e5) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e5);
            return null;
        }
    }

    @Override // D3.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(Integer num, int i5, int i6, p116x3.h hVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f757a.a(uriD, i5, i6, hVar);
    }

    @Override // D3.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean b(Integer num) {
        return true;
    }
}
