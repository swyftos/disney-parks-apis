package yj;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class vm implements bj.d.b, ComponentCallbacks, ComponentCallbacks2 {
    public final bj.d a;
    public final zl b;
    public final aj.c c;
    public boolean d;
    public final int e;
    public final int f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bj.c.values().length];
            try {
                iArr[bj.c.SESSION_REPLAY_FORCE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bj.c.SCREEN_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bj.c.RAW_CONFIGURATION_AS_JSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bj.c.TRACKING_ENABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[bj.c.FORGET_ME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[bj.c.PAUSE_TRACKING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[bj.c.LOCAL_SESSION_REPLAY_MODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public vm(Application application, bj.d dVar, zl zlVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(zlVar, "startStopRules");
        this.a = dVar;
        this.b = zlVar;
        this.c = new aj.c("SessionReplayStartStopController");
        this.e = dVar.d(bj.c.SESSION_ID, 0);
        this.f = dVar.d(bj.c.SCREEN_NUMBER, 0);
        application.registerComponentCallbacks(this);
        dVar.n(this);
    }

    @Override // bj.d.b
    public final void c(bj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        switch (a.a[cVar.ordinal()]) {
            case 1:
                this.b.a(false, false, this.d);
                break;
            case 2:
                boolean z = this.a.d(bj.c.PAUSED_SESSION_ID, -1) != -1;
                int iD = this.a.d(bj.c.SESSION_ID, 0);
                int iD2 = this.a.d(bj.c.SCREEN_NUMBER, 0);
                int i = this.e;
                boolean z2 = iD != i && iD2 == 1;
                boolean z3 = iD == i && iD2 == this.f + 1;
                boolean z4 = z || z2 || z3;
                if (z2) {
                    this.c.f("New session detected. New session/screen: " + iD + '/' + iD2 + ". Started with: " + this.e + '/' + this.f);
                }
                if (z3) {
                    this.c.f("Session resumed. Session/screen: " + iD + '/' + iD2 + ". Started with: " + this.e + '/' + this.f);
                }
                this.b.a(z4, z2, this.d);
                break;
            case 3:
                this.b.a(true, false, this.d);
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                this.b.a(true, true, this.d);
                break;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.c.j("Low Memory Detected");
        rj.a.a.d("sr.low_memory", Boolean.TRUE);
        this.d = true;
        this.b.a(false, false, true);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 15) {
            this.c.j("Low Memory Detected");
            rj.a.a.d("sr.trim_memory", Boolean.TRUE);
            this.d = true;
            this.b.a(false, false, true);
        }
    }
}
