package a5;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f628a;

    private static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f629a;

        a(Object obj) {
            this.f629a = (InputContentInfo) obj;
        }

        @Override // a5.d.b
        public Object a() {
            return this.f629a;
        }

        @Override // a5.d.b
        public Uri b() {
            return this.f629a.getContentUri();
        }

        @Override // a5.d.b
        public Uri c() {
            return this.f629a.getLinkUri();
        }

        @Override // a5.d.b
        public ClipDescription getDescription() {
            return this.f629a.getDescription();
        }

        @Override // a5.d.b
        public void requestPermission() {
            this.f629a.requestPermission();
        }
    }

    private interface b {
        Object a();

        Uri b();

        Uri c();

        ClipDescription getDescription();

        void requestPermission();
    }

    private d(b bVar) {
        this.f628a = bVar;
    }

    public static d f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f628a.b();
    }

    public ClipDescription b() {
        return this.f628a.getDescription();
    }

    public Uri c() {
        return this.f628a.c();
    }

    public void d() {
        this.f628a.requestPermission();
    }

    public Object e() {
        return this.f628a.a();
    }
}
