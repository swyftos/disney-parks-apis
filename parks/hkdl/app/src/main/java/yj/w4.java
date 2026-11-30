package yj;

import android.os.SystemClock;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w4 implements bj.d.b, dj.h {
    public final bj.d a;
    public final xi.b b;
    public final dj.e c;
    public final b4 d;
    public final hk e;
    public final aj.c f;
    public int g;
    public int h;
    public com.contentsquare.android.core.features.config.model.a i;
    public String j;
    public dj.d k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[bj.c.values().length];
            try {
                iArr[bj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bj.c.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bj.c.DEVELOPER_SESSION_REPLAY_FPS_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bj.c.RAW_CONFIGURATION_AS_JSON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[com.contentsquare.android.core.features.config.model.a.values().length];
            try {
                iArr2[com.contentsquare.android.core.features.config.model.a.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.contentsquare.android.core.features.config.model.a.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.contentsquare.android.core.features.config.model.a.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public w4(bj.d dVar, xi.b bVar, dj.e eVar, b4 b4Var) throws NoWhenBranchMatchedException {
        hk hkVar = new hk(new e5());
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(b4Var, "srEventProvider");
        Intrinsics.checkNotNullParameter(hkVar, "performanceMeasurement");
        this.a = dVar;
        this.b = bVar;
        this.c = eVar;
        this.d = b4Var;
        this.e = hkVar;
        aj.c cVar = new aj.c("QualitySettings");
        this.f = cVar;
        com.contentsquare.android.core.features.config.model.a.Companion companion = com.contentsquare.android.core.features.config.model.a.INSTANCE;
        this.i = companion.b(companion.a());
        this.j = companion.a();
        dVar.n(this);
        this.k = eVar.c();
        eVar.u(this);
        b();
        com.contentsquare.android.core.features.config.model.a aVar = com.contentsquare.android.core.features.config.model.a.values()[this.h];
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        b4Var.b = aVar;
        cVar.f("Parameters at instantiation:\nIs forced quality: " + dVar.b(bj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false) + "\nFPS: " + this.g + "\nImage quality: " + this.h + "\nMax millisecond ui thread usage: " + dVar.d(bj.c.DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, 40) + "\nSample number: 10");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // dj.h
    public final void a() throws NoWhenBranchMatchedException {
        this.k = this.c.c();
        m4 m4Var = m4.NETWORK_CHANGED;
        b();
        d(m4Var);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        JsonConfig.SessionReplay sessionReplay;
        String str;
        if (this.a.b(bj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false)) {
            bj.d dVar = this.a;
            bj.c cVar = bj.c.DEVELOPER_SESSION_REPLAY_FPS_VALUE;
            com.contentsquare.android.core.features.config.model.a aVar = com.contentsquare.android.core.features.config.model.a.MEDIUM;
            this.g = dVar.d(cVar, aVar.getFPS());
            this.h = this.a.d(bj.c.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, aVar.ordinal());
        } else {
            com.contentsquare.android.core.features.config.model.a.Companion companion = com.contentsquare.android.core.features.config.model.a.INSTANCE;
            String strA = companion.a();
            JsonConfig.ProjectConfiguration projectConfigurationB = this.b.b();
            if (projectConfigurationB != null && (sessionReplay = projectConfigurationB.getSessionReplay()) != null) {
                dj.d dVarC = this.c.c();
                this.k = dVarC;
                strA = dVarC == dj.d.WIFI ? sessionReplay.getRecordingQualityWifi() : sessionReplay.getRecordingQualityCellular();
            }
            this.j = strA;
            com.contentsquare.android.core.features.config.model.a aVarB = companion.b(strA);
            this.i = aVarB;
            this.g = aVarB.getFPS();
            this.h = this.i.ordinal();
        }
        try {
            int i = a.b[com.contentsquare.android.core.features.config.model.a.INSTANCE.b(this.j).ordinal()];
            if (i == 1) {
                str = "Best quality";
            } else if (i == 2) {
                str = "Standard";
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "Optimized";
            }
        } catch (IllegalArgumentException unused) {
            str = "UNKNOWN";
        }
        String str2 = this.c.c() == dj.d.WIFI ? "Wifi" : "Cellular";
        this.f.j("Session Replay quality settings applied: " + str2 + " - Data usage " + str + " (Image: " + this.h + " - FPS: " + this.g + ')');
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // bj.d.b
    public final void c(bj.c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cVar, "key");
        int i = a.a[cVar.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            m4 m4Var = m4.CONFIG_APPLIED;
            b();
            d(m4Var);
        }
    }

    public final void d(m4 m4Var) {
        String str;
        String str2;
        b4 b4Var = this.d;
        com.contentsquare.android.core.features.config.model.a aVar = this.i;
        dj.d dVar = this.k;
        synchronized (b4Var) {
            try {
                Intrinsics.checkNotNullParameter(m4Var, "reason");
                Intrinsics.checkNotNullParameter(aVar, "currentQualityLevel");
                Intrinsics.checkNotNullParameter(dVar, "currentConnectionType");
                if (dVar != dj.d.OFFLINE && aVar != b4Var.b) {
                    b4Var.a.b(new n5(System.currentTimeMillis(), m4Var, b4Var.b, aVar, b4Var.c, dVar));
                    com.contentsquare.android.core.features.config.model.a aVar2 = b4Var.b;
                    dj.d dVar2 = b4Var.c;
                    String string = "Sr QualityChanged event added: " + m4Var + " | " + aVar2.name() + " -> " + aVar.name();
                    if (m4Var == m4.NETWORK_CHANGED) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        sb.append(" | ");
                        int[] iArr = b4.a.a;
                        int i = iArr[dVar2.ordinal()];
                        if (i == 1 || i == 2) {
                            str = "Error";
                        } else {
                            str = i != 3 ? "Cellular" : "Wifi";
                        }
                        sb.append(str);
                        sb.append(" -> ");
                        int i2 = iArr[dVar.ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            str2 = "Error";
                        } else {
                            str2 = i2 != 3 ? "Cellular" : "Wifi";
                        }
                        sb.append(str2);
                        string = sb.toString();
                    }
                    b4Var.d.f(string);
                    b4Var.b = aVar;
                    b4Var.c = dVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e() {
        hk hkVar = this.e;
        e5 e5Var = hkVar.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - hkVar.d;
        long[] jArr = hkVar.b;
        int i = hkVar.c;
        jArr[i] = jElapsedRealtime;
        int i2 = i + 1;
        hkVar.c = i2;
        if (i2 >= jArr.length) {
            hkVar.c = 0;
            hkVar.e = true;
        }
        hk hkVar2 = this.e;
        long jRoundToLong = hkVar2.e ? MathKt.roundToLong(ArraysKt.average(hkVar2.b)) : -1L;
        if (jRoundToLong != -1) {
            aj.c cVar = this.f;
            StringBuilder sb = new StringBuilder("Session Replay quality performance was ");
            sb.append(jRoundToLong);
            sb.append(" ms. Forced Quality: ");
            bj.d dVar = this.a;
            bj.c cVar2 = bj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL;
            sb.append(dVar.b(cVar2, false));
            cVar.f(sb.toString());
            if (this.a.b(cVar2, false)) {
                bj.d dVar2 = this.a;
                bj.c cVar3 = bj.c.DEVELOPER_SESSION_REPLAY_FPS_VALUE;
                com.contentsquare.android.core.features.config.model.a aVar = com.contentsquare.android.core.features.config.model.a.MEDIUM;
                this.g = dVar2.d(cVar3, aVar.getFPS());
                this.h = this.a.d(bj.c.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, aVar.ordinal());
            } else if (jRoundToLong >= this.a.d(bj.c.DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, 40)) {
                int iOrdinal = this.i.ordinal();
                if (iOrdinal <= 0) {
                    pg.k.getClass();
                    pg.a.c();
                    this.f.f("Session Replay stopped due to too much performance impact on UI thread");
                } else {
                    com.contentsquare.android.core.features.config.model.a aVar2 = com.contentsquare.android.core.features.config.model.a.values()[iOrdinal - 1];
                    this.i = aVar2;
                    this.g = aVar2.getFPS();
                    this.h = this.i.ordinal();
                    d(m4.CPU_USAGE);
                    this.f.f("Session Replay quality reduced from " + com.contentsquare.android.core.features.config.model.a.values()[iOrdinal] + " to " + this.i);
                }
                hk hkVar3 = this.e;
                hkVar3.c = 0;
                hkVar3.e = false;
            } else {
                com.contentsquare.android.core.features.config.model.a aVarB = com.contentsquare.android.core.features.config.model.a.INSTANCE.b(this.j);
                if (this.i.ordinal() < aVarB.ordinal()) {
                    this.i = aVarB;
                    this.g = aVarB.getFPS();
                    this.h = this.i.ordinal();
                    d(m4.CPU_USAGE);
                    this.f.f("Session Replay quality increased to " + this.i);
                    hk hkVar4 = this.e;
                    hkVar4.c = 0;
                    hkVar4.e = false;
                }
            }
        }
        com.contentsquare.android.internal.features.sessionreplay.a aVar3 = (com.contentsquare.android.internal.features.sessionreplay.a) com.contentsquare.android.internal.features.sessionreplay.a.f.getValue();
        com.contentsquare.android.internal.features.sessionreplay.a.b bVar = com.contentsquare.android.internal.features.sessionreplay.a.b.ANDROID_VIEW_TO_VIEW_LIGHT_PROCESS;
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        synchronized (aVar3) {
            try {
                Intrinsics.checkNotNullParameter(lValueOf, "value");
                if (aVar3.e && aVar3.b()) {
                    LinkedHashMap linkedHashMap = aVar3.c;
                    Object tlVar = linkedHashMap.get(bVar);
                    if (tlVar == null) {
                        tlVar = new tl(aVar3.b);
                        linkedHashMap.put(bVar, tlVar);
                    }
                    ((tl) tlVar).b(new h4.a(aVar3.a.a(), lValueOf));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
