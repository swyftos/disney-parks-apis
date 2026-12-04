package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class MediaControllerCompat$Callback implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MediaController.Callback f5689a = new a(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IMediaControllerCallback f5690b;

    private static class a extends MediaController.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<MediaControllerCompat$Callback> f5692a;

        a(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.f5692a = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.a(new android.support.v4.media.session.a(playbackInfo.getPlaybackType(), AudioAttributesCompat.c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.a(bundle);
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.c(MediaMetadataCompat.b(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback == null || mediaControllerCompat$Callback.f5690b != null) {
                return;
            }
            mediaControllerCompat$Callback.d(PlaybackStateCompat.a(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.e(MediaSessionCompat.QueueItem.b(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5692a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.h(str, bundle);
            }
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        i(8, null, null);
    }

    public void g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class StubCompat extends IMediaControllerCallback.Stub {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WeakReference<MediaControllerCompat$Callback> f5691f;

        StubCompat(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.f5691f = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void B0() throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void F0(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(5, list, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void I3(CharSequence charSequence) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(6, charSequence, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void K1(int i5) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(12, Integer.valueOf(i5), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void P(int i5) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(9, Integer.valueOf(i5), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void X2(Bundle bundle) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(7, bundle, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void o2(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(4, parcelableVolumeInfo != null ? new android.support.v4.media.session.a(parcelableVolumeInfo.f5740a, parcelableVolumeInfo.f5741b, parcelableVolumeInfo.f5742c, parcelableVolumeInfo.f5743d, parcelableVolumeInfo.f5744e) : null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void p4(PlaybackStateCompat playbackStateCompat) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void q1() throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(8, null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void s1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void z(String str, Bundle bundle) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void z3(boolean z4) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f5691f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(11, Boolean.valueOf(z4), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void H3(boolean z4) throws RemoteException {
        }
    }

    public void a(android.support.v4.media.session.a aVar) {
    }

    public void b(Bundle bundle) {
    }

    public void c(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void d(PlaybackStateCompat playbackStateCompat) {
    }

    public void e(List<MediaSessionCompat.QueueItem> list) {
    }

    public void f(CharSequence charSequence) {
    }

    public void h(String str, Bundle bundle) {
    }

    void i(int i5, Object obj, Bundle bundle) {
    }
}
