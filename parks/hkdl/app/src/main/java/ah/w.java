package ah;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class w<Data> implements o<String, Data> {
    private final o<Uri, Data> a;

    public static final class a implements p<String, AssetFileDescriptor> {
        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<String, AssetFileDescriptor> e(s sVar) {
            return new w(sVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements p<String, ParcelFileDescriptor> {
        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<String, ParcelFileDescriptor> e(s sVar) {
            return new w(sVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements p<String, InputStream> {
        @Override // ah.p
        public void d() {
        }

        @Override // ah.p
        public o<String, InputStream> e(s sVar) {
            return new w(sVar.d(Uri.class, InputStream.class));
        }
    }

    public w(o<Uri, Data> oVar) {
        this.a = oVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // ah.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> a(String str, int i, int i2, ug.i iVar) {
        Uri uriE = e(str);
        if (uriE == null || !this.a.b(uriE)) {
            return null;
        }
        return this.a.a(uriE, i, i2, iVar);
    }

    @Override // ah.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(String str) {
        return true;
    }
}
