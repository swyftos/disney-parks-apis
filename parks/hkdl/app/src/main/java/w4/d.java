package w4;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f22741a;

    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f22742a;

        a(Object obj) {
            this.f22742a = (InputContentInfo) obj;
        }

        @Override // w4.d.b
        public Object a() {
            return this.f22742a;
        }

        @Override // w4.d.b
        public Uri b() {
            return this.f22742a.getContentUri();
        }

        @Override // w4.d.b
        public void c() {
            this.f22742a.requestPermission();
        }

        @Override // w4.d.b
        public Uri d() {
            return this.f22742a.getLinkUri();
        }

        @Override // w4.d.b
        public ClipDescription getDescription() {
            return this.f22742a.getDescription();
        }
    }

    private interface b {
        Object a();

        Uri b();

        void c();

        Uri d();

        ClipDescription getDescription();
    }

    private d(b bVar) {
        this.f22741a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f22741a.b();
    }

    public ClipDescription b() {
        return this.f22741a.getDescription();
    }

    public Uri c() {
        return this.f22741a.d();
    }

    public void d() {
        this.f22741a.c();
    }

    public Object e() {
        return this.f22741a.a();
    }
}
