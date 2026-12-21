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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class MediaControllerCompat$Callback implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MediaController.Callback f15041a = new a(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IMediaControllerCallback f15042b;

    private static class a extends MediaController.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<MediaControllerCompat$Callback> f15044a;

        a(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.f15044a = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.a(new android.support.v4.media.session.a(playbackInfo.getPlaybackType(), AudioAttributesCompat.c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.a(bundle);
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.c(MediaMetadataCompat.b(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback == null || mediaControllerCompat$Callback.f15042b != null) {
                return;
            }
            mediaControllerCompat$Callback.d(PlaybackStateCompat.a(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.e(MediaSessionCompat.QueueItem.b(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15044a.get();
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
        private final WeakReference<MediaControllerCompat$Callback> f15043f;

        StubCompat(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.f15043f = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void B0() throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(13, null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void F0(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(5, list, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void H3(CharSequence charSequence) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(6, charSequence, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void J1(int i10) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(12, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void P(int i10) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(9, Integer.valueOf(i10), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void Y2(Bundle bundle) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(7, bundle, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void p1() throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(8, null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void p4(PlaybackStateCompat playbackStateCompat) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void q2(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(4, parcelableVolumeInfo != null ? new android.support.v4.media.session.a(parcelableVolumeInfo.f15092a, parcelableVolumeInfo.f15093b, parcelableVolumeInfo.f15094c, parcelableVolumeInfo.f15095d, parcelableVolumeInfo.f15096e) : null, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void r1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void z(String str, Bundle bundle) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(1, str, bundle);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void z3(boolean z10) throws RemoteException {
            MediaControllerCompat$Callback mediaControllerCompat$Callback = this.f15043f.get();
            if (mediaControllerCompat$Callback != null) {
                mediaControllerCompat$Callback.i(11, Boolean.valueOf(z10), null);
            }
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void G3(boolean z10) throws RemoteException {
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

    void i(int i10, Object obj, Bundle bundle) {
    }
}
