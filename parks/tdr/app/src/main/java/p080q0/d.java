package p080q0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f19393a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f19394a;

        a(Object obj) {
            this.f19394a = (InputContentInfo) obj;
        }

        @Override // q0.d.b
        public Object a() {
            return this.f19394a;
        }

        @Override // q0.d.b
        public Uri b() {
            return this.f19394a.getContentUri();
        }

        @Override // q0.d.b
        public void c() {
            this.f19394a.requestPermission();
        }

        @Override // q0.d.b
        public Uri d() {
            return this.f19394a.getLinkUri();
        }

        @Override // q0.d.b
        public ClipDescription getDescription() {
            return this.f19394a.getDescription();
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
        this.f19393a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f19393a.b();
    }

    public ClipDescription b() {
        return this.f19393a.getDescription();
    }

    public Uri c() {
        return this.f19393a.d();
    }

    public void d() {
        this.f19393a.c();
    }

    public Object e() {
        return this.f19393a.a();
    }
}
