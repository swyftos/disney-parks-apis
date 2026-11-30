package ak;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class vm implements dj.d.b, ComponentCallbacks, ComponentCallbacks2 {

    @NotNull
    public final dj.d a;

    @NotNull
    public final zl b;

    @NotNull
    public final cj.c c;
    public boolean d;
    public final int e;
    public final int f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dj.c.values().length];
            try {
                iArr[dj.c.SESSION_REPLAY_FORCE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dj.c.SCREEN_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[dj.c.RAW_CONFIGURATION_AS_JSON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[dj.c.TRACKING_ENABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[dj.c.FORGET_ME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[dj.c.PAUSE_TRACKING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[dj.c.LOCAL_SESSION_REPLAY_MODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public vm(@NotNull Application application, @NotNull dj.d dVar, @NotNull zl zlVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(zlVar, "startStopRules");
        this.a = dVar;
        this.b = zlVar;
        this.c = new cj.c("SessionReplayStartStopController");
        this.e = dVar.d(dj.c.SESSION_ID, 0);
        this.f = dVar.d(dj.c.SCREEN_NUMBER, 0);
        application.registerComponentCallbacks(this);
        dVar.n(this);
    }

    @Override // dj.d.b
    public final void l(@NotNull dj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        switch (a.a[cVar.ordinal()]) {
            case 1:
                this.b.a(false, false, this.d);
                break;
            case 2:
                boolean z = this.a.d(dj.c.PAUSED_SESSION_ID, -1) != -1;
                int iD = this.a.d(dj.c.SESSION_ID, 0);
                int iD2 = this.a.d(dj.c.SCREEN_NUMBER, 0);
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
    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.c.j("Low Memory Detected");
        tj.a.a.d("sr.low_memory", Boolean.TRUE);
        this.d = true;
        this.b.a(false, false, true);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 15) {
            this.c.j("Low Memory Detected");
            tj.a.a.d("sr.trim_memory", Boolean.TRUE);
            this.d = true;
            this.b.a(false, false, true);
        }
    }
}
