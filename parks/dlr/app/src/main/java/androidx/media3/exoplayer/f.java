package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class f implements s2 {
    private final s2 a;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements s2 {
        private AudioManager a;
        private AudioDeviceCallback b;
        private h6.e<Boolean> c;

        class a extends AudioDeviceCallback {
            a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.c.g(Boolean.valueOf(b.this.h()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.c.g(Boolean.valueOf(b.this.h()));
            }
        }

        private b() {
        }

        public static /* synthetic */ void d(b bVar, Context context) {
            AudioManager audioManager;
            com.google.common.base.s.s(bVar.c);
            if (h6.q0.P0(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
                bVar.a = audioManager;
                a aVar = bVar.new a();
                bVar.b = aVar;
                audioManager.registerAudioDeviceCallback(aVar, new Handler((Looper) com.google.common.base.s.s(Looper.myLooper())));
                bVar.c.g(Boolean.valueOf(bVar.h()));
            }
        }

        public static /* synthetic */ void e(b bVar) {
            AudioManager audioManager = bVar.a;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) com.google.common.base.s.s(bVar.b));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h() {
            for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) com.google.common.base.s.s(this.a)).getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i = Build.VERSION.SDK_INT;
                if (audioDeviceInfo.getType() == 22 || audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.s2
        public boolean a() {
            h6.e<Boolean> eVar = this.c;
            if (eVar == null) {
                return true;
            }
            return eVar.d().booleanValue();
        }

        @Override // androidx.media3.exoplayer.s2
        public void b(final s2.a aVar, final Context context, Looper looper, Looper looper2, h6.g gVar) {
            h6.e<Boolean> eVar = new h6.e<>(Boolean.TRUE, looper2, looper, gVar, new h6.e.a() { // from class: androidx.media3.exoplayer.h
                @Override // h6.e.a
                public final void a(Object obj, Object obj2) {
                    aVar.a(((Boolean) obj2).booleanValue());
                }
            });
            this.c = eVar;
            eVar.e(new Runnable() { // from class: androidx.media3.exoplayer.i
                @Override // java.lang.Runnable
                public final void run() {
                    f.b.d(this.a, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.s2
        public void disable() {
            ((h6.e) com.google.common.base.s.s(this.c)).e(new Runnable() { // from class: androidx.media3.exoplayer.g
                @Override // java.lang.Runnable
                public final void run() {
                    f.b.e(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c implements s2 {
        private static final RouteDiscoveryPreference e;
        private MediaRouter2 a;
        private MediaRouter2.RouteCallback b;
        private MediaRouter2.ControllerCallback c;
        private h6.e<Boolean> d;

        class a extends MediaRouter2.RouteCallback {
            a() {
            }
        }

        class b extends MediaRouter2.ControllerCallback {
            b() {
            }

            @Override // android.media.MediaRouter2.ControllerCallback
            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.d.g(Boolean.valueOf(c.j(c.this.a)));
            }
        }

        static {
            l6.g.a();
            e = l6.f.a(com.google.common.collect.v0.y(), false).build();
        }

        private c() {
        }

        public static /* synthetic */ void c(c cVar) {
            ((MediaRouter2) com.google.common.base.s.s(cVar.a)).unregisterControllerCallback((MediaRouter2.ControllerCallback) com.google.common.base.s.s(cVar.c));
            cVar.c = null;
            cVar.a.unregisterRouteCallback((MediaRouter2.RouteCallback) com.google.common.base.s.s(cVar.b));
        }

        public static /* synthetic */ void e(c cVar, Context context) {
            com.google.common.base.s.s(cVar.d);
            cVar.a = MediaRouter2.getInstance(context);
            cVar.b = cVar.new a();
            final h6.e<Boolean> eVar = cVar.d;
            Objects.requireNonNull(eVar);
            Executor executor = new Executor() { // from class: l6.j
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    eVar.e(runnable);
                }
            };
            cVar.a.registerRouteCallback(executor, cVar.b, e);
            b bVar = cVar.new b();
            cVar.c = bVar;
            cVar.a.registerControllerCallback(executor, bVar);
            cVar.d.g(Boolean.valueOf(j(cVar.a)));
        }

        private static boolean i(MediaRoute2Info mediaRoute2Info, int i, boolean z) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            if (suitabilityStatus == 1) {
                return (i == 1 || i == 2) && z;
            }
            return suitabilityStatus == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean j(MediaRouter2 mediaRouter2) {
            int transferReason = l6.h.a(com.google.common.base.s.s(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator<MediaRoute2Info> it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (i(l6.i.a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.s2
        public boolean a() {
            h6.e<Boolean> eVar = this.d;
            if (eVar == null) {
                return true;
            }
            return eVar.d().booleanValue();
        }

        @Override // androidx.media3.exoplayer.s2
        @SuppressLint({"ThreadSafe"})
        public void b(final s2.a aVar, final Context context, Looper looper, Looper looper2, h6.g gVar) {
            h6.e<Boolean> eVar = new h6.e<>(Boolean.TRUE, looper2, looper, gVar, new h6.e.a() { // from class: androidx.media3.exoplayer.k
                @Override // h6.e.a
                public final void a(Object obj, Object obj2) {
                    aVar.a(((Boolean) obj2).booleanValue());
                }
            });
            this.d = eVar;
            eVar.e(new Runnable() { // from class: androidx.media3.exoplayer.l
                @Override // java.lang.Runnable
                public final void run() {
                    f.c.e(this.a, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.s2
        public void disable() {
            ((h6.e) com.google.common.base.s.s(this.d)).e(new Runnable() { // from class: androidx.media3.exoplayer.j
                @Override // java.lang.Runnable
                public final void run() {
                    f.c.c(this.a);
                }
            });
        }
    }

    public f() {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new c();
        } else {
            this.a = new b();
        }
    }

    @Override // androidx.media3.exoplayer.s2
    public boolean a() {
        return this.a.a();
    }

    @Override // androidx.media3.exoplayer.s2
    public void b(s2.a aVar, Context context, Looper looper, Looper looper2, h6.g gVar) {
        this.a.b(aVar, context, looper, looper2, gVar);
    }

    @Override // androidx.media3.exoplayer.s2
    public void disable() {
        this.a.disable();
    }
}
