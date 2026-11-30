package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class c implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f789a = e.a(new a(this));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    android.support.v4.media.session.a f790b;

    private static class a implements e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f791a;

        a(c cVar) {
            this.f791a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.e.a
        public void a(List<?> list) {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.e(MediaSessionCompat.QueueItem.b(list));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void b() {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.g();
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void c(Object obj) {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.c(MediaMetadataCompat.a(obj));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void d(String str, Bundle bundle) {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.h(str, bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void e(int i6, int i7, int i8, int i9, int i10) {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.a(new d(i6, i7, i8, i9, i10));
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void f(Bundle bundle) {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.b(bundle);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void g(CharSequence charSequence) {
            c cVar = this.f791a.get();
            if (cVar != null) {
                cVar.f(charSequence);
            }
        }

        @Override // android.support.v4.media.session.e.a
        public void h(Object obj) {
            c cVar = this.f791a.get();
            if (cVar == null || cVar.f790b != null) {
                return;
            }
            cVar.d(PlaybackStateCompat.a(obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends android.support.v4.media.session.a.AbstractBinderC0009a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f792a;

        b(c cVar) {
            this.f792a = new WeakReference<>(cVar);
        }

        @Override // android.support.v4.media.session.a
        public void K(int i6) throws RemoteException {
            c cVar = this.f792a.get();
            if (cVar != null) {
                cVar.i(12, Integer.valueOf(i6), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void R(boolean z6) throws RemoteException {
            c cVar = this.f792a.get();
            if (cVar != null) {
                cVar.i(11, Boolean.valueOf(z6), null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void S(boolean z6) throws RemoteException {
        }

        @Override // android.support.v4.media.session.a
        public void X(PlaybackStateCompat playbackStateCompat) throws RemoteException {
            c cVar = this.f792a.get();
            if (cVar != null) {
                cVar.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void h() throws RemoteException {
            c cVar = this.f792a.get();
            if (cVar != null) {
                cVar.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.a
        public void onEvent(String str, Bundle bundle) throws RemoteException {
            c cVar = this.f792a.get();
            if (cVar != null) {
                cVar.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.a
        public void onRepeatModeChanged(int i6) throws RemoteException {
            c cVar = this.f792a.get();
            if (cVar != null) {
                cVar.i(9, Integer.valueOf(i6), null);
            }
        }
    }

    public void a(d dVar) {
    }

    public void b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void g() {
    }

    public void h(String str, Bundle bundle) {
    }

    void i(int i6, Object obj, Bundle bundle) {
    }
}
