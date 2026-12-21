package p197p0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f49830a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f49831a;

        a(Object obj) {
            this.f49831a = (InputContentInfo) obj;
        }

        @Override // p0.d.b
        public Object a() {
            return this.f49831a;
        }

        @Override // p0.d.b
        public Uri b() {
            return this.f49831a.getContentUri();
        }

        @Override // p0.d.b
        public void c() {
            this.f49831a.requestPermission();
        }

        @Override // p0.d.b
        public Uri d() {
            return this.f49831a.getLinkUri();
        }

        @Override // p0.d.b
        public ClipDescription getDescription() {
            return this.f49831a.getDescription();
        }
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private interface b {
        Object a();

        Uri b();

        void c();

        Uri d();

        ClipDescription getDescription();
    }

    private d(b bVar) {
        this.f49830a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f49830a.b();
    }

    public ClipDescription b() {
        return this.f49830a.getDescription();
    }

    public Uri c() {
        return this.f49830a.d();
    }

    public void d() {
        this.f49830a.c();
    }

    public Object e() {
        return this.f49830a.a();
    }
}
