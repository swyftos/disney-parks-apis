package com.contentsquare.android.sdk;

import android.view.View;
import com.contentsquare.android.api.bridge.xpf.XpfMasker;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.VersionMatcher;
import com.contentsquare.android.internal.core.telemetry.Telemetry;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class U1 {

    @NotNull
    public final D5 a;

    @Nullable
    public final C0351x b;

    @NotNull
    public final XpfMasker c;

    @NotNull
    public final Logger d;

    public U1(D5 d5, C0351x c0351x) {
        XpfMasker xpfMasker = XpfMasker.INSTANCE;
        Intrinsics.checkNotNullParameter(d5, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(xpfMasker, "xpfMasker");
        this.a = d5;
        this.b = c0351x;
        this.c = xpfMasker;
        this.d = new Logger("ForceMaskingResolver");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:69:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:0: B:32:0x0077->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:1: B:21:0x0053->B:74:?, LOOP_END, SYNTHETIC] */
    @NotNull
    public final int a(@NotNull View view) {
        boolean z;
        int i;
        String str;
        JsonConfig.SessionReplay sessionReplay;
        List<String> app;
        Iterator<T> it;
        boolean z2;
        List<String> sdk;
        Iterator<T> it2;
        Intrinsics.checkNotNullParameter(view, "view");
        D5 d5 = this.a;
        JsonConfig.ProjectConfiguration projectConfig = d5.b.getProjectConfig();
        boolean z3 = false;
        if (projectConfig == null || (sessionReplay = projectConfig.getSessionReplay()) == null) {
            z = false;
        } else {
            JsonConfig.MaskingRulesFullMasking fullMasking = sessionReplay.getMaskingRules().getFullMasking();
            String applicationVersion = d5.c.getApplicationVersion();
            String sdkVersion = d5.c.getSdkVersion();
            int iHashCode = fullMasking.hashCode();
            D5.a aVar = d5.d;
            if (aVar == null) {
                app = fullMasking.getApp();
                if (app == null && app.isEmpty()) {
                    sdk = fullMasking.getSdk();
                    if (sdk != null) {
                        it2 = sdk.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        it2 = sdk.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    z2 = false;
                } else {
                    it = app.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            sdk = fullMasking.getSdk();
                            if (sdk != null || !sdk.isEmpty()) {
                                it2 = sdk.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                        }
                                    }
                                }
                            }
                            z2 = false;
                        } else if (VersionMatcher.match((String) it.next(), applicationVersion)) {
                        }
                        z2 = true;
                    }
                }
                d5.d = new D5.a(iHashCode, z2);
                z = z2;
            } else {
                if (aVar.b != iHashCode) {
                    aVar = null;
                }
                if (aVar != null) {
                    z = aVar.a;
                } else {
                    app = fullMasking.getApp();
                    if (app == null) {
                        it = app.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                sdk = fullMasking.getSdk();
                                if (sdk != null) {
                                    it2 = sdk.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = sdk.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                d5.d = new D5.a(iHashCode, z2);
                                z = z2;
                            } else if (VersionMatcher.match((String) it.next(), applicationVersion)) {
                            }
                        }
                    } else {
                        it = app.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                sdk = fullMasking.getSdk();
                                if (sdk != null) {
                                    it2 = sdk.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = sdk.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (VersionMatcher.match((String) it2.next(), sdkVersion)) {
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                                d5.d = new D5.a(iHashCode, z2);
                                z = z2;
                            } else if (VersionMatcher.match((String) it.next(), applicationVersion)) {
                            }
                        }
                    }
                    z2 = true;
                    d5.d = new D5.a(iHashCode, z2);
                    z = z2;
                }
            }
        }
        if (z) {
            i = 4;
        } else if (this.c.isForceMaskEnabled()) {
            i = 3;
        } else {
            C0351x c0351x = this.b;
            if (c0351x != null && c0351x.a(view)) {
                z3 = true;
            }
            i = z3 ? 2 : 1;
        }
        if (i != 1) {
            Logger logger = this.d;
            if (i == 1) {
                str = "No force masking detected";
            } else if (i == 2) {
                str = "Animation Detected";
            } else if (i == 3) {
                str = "XPF Bridge force masking";
            } else {
                if (i != 4) {
                    throw null;
                }
                str = "Remote Force Masking";
            }
            logger.i("Force Masking is enabled. Reason: ".concat(str));
        }
        if (i == 4) {
            Telemetry.INSTANCE.collect$library_release("remote_force_masking", Boolean.TRUE);
        }
        return i;
    }
}
