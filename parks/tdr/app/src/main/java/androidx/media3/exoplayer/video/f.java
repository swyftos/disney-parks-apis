package androidx.media3.exoplayer.video;

import K0.L;
import K0.n;
import K0.r;
import K0.y;
import N0.C;
import N0.C0574a;
import N0.G;
import N0.m;
import N0.p;
import N0.x;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.j;
import androidx.media3.exoplayer.mediacodec.l;
import androidx.media3.exoplayer.q0;
import com.disney.id.android.Guest;
import java.nio.ByteBuffer;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p013c1.t;

/* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends MediaCodecRenderer implements g.b {

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    private static final int[] f11429H1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    private static boolean f11430I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    private static boolean f11431J1;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    private L f11432A1;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    private L f11433B1;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    private int f11434C1;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    private boolean f11435D1;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    private int f11436E1;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    d f11437F1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    private p013c1.h f11438G1;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private final Context f11439a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private final t f11440b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final boolean f11441c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final i.a f11442d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private final int f11443e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private final boolean f11444f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private final g f11445g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private final g.a f11446h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private c f11447i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private boolean f11448j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private boolean f11449k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private VideoSink f11450l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f11451m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private List<n> f11452n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private Surface f11453o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private p013c1.e f11454p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private x f11455q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f11456r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private int f11457s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private long f11458t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private int f11459u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int f11460v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private int f11461w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private long f11462x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private int f11463y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private long f11464z1;

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    private static final class b {
        public static boolean a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i5 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i5 == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    protected static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11468c;

        public c(int i5, int i6, int i7) {
            this.f11466a = i5;
            this.f11467b = i6;
            this.f11468c = i7;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    private final class d implements androidx.media3.exoplayer.mediacodec.h.d, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f11469a;

        public d(androidx.media3.exoplayer.mediacodec.h hVar) {
            Handler handlerA = G.A(this);
            this.f11469a = handlerA;
            hVar.f(this, handlerA);
        }

        private void b(long j5) {
            f fVar = f.this;
            if (this != fVar.f11437F1 || fVar.Q0() == null) {
                return;
            }
            if (j5 == Long.MAX_VALUE) {
                f.this.H2();
                return;
            }
            try {
                f.this.G2(j5);
            } catch (ExoPlaybackException e5) {
                f.this.Q1(e5);
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.h.d
        public void a(androidx.media3.exoplayer.mediacodec.h hVar, long j5, long j6) {
            if (G.f3052a >= 30) {
                b(j5);
            } else {
                this.f11469a.sendMessageAtFrontOfQueue(Message.obtain(this.f11469a, 0, (int) (j5 >> 32), (int) j5));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(G.f1(message.arg1, message.arg2));
            return true;
        }
    }

    public f(Context context, androidx.media3.exoplayer.mediacodec.h.b bVar, l lVar, long j5, boolean z4, Handler handler, i iVar, int i5) {
        this(context, bVar, lVar, j5, z4, handler, iVar, i5, 30.0f);
    }

    private void A2() {
        Surface surface = this.f11453o1;
        if (surface == null || !this.f11456r1) {
            return;
        }
        this.f11442d1.q(surface);
    }

    private void B2() {
        L l5 = this.f11433B1;
        if (l5 != null) {
            this.f11442d1.t(l5);
        }
    }

    private void C2(MediaFormat mediaFormat) {
        VideoSink videoSink = this.f11450l1;
        if (videoSink == null || videoSink.l()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void D2() {
        int i5;
        androidx.media3.exoplayer.mediacodec.h hVarQ0;
        if (!this.f11435D1 || (i5 = G.f3052a) < 23 || (hVarQ0 = Q0()) == null) {
            return;
        }
        this.f11437F1 = new d(hVarQ0);
        if (i5 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            hVarQ0.c(bundle);
        }
    }

    private void E2(long j5, long j6, r rVar) {
        p013c1.h hVar = this.f11438G1;
        if (hVar != null) {
            hVar.b(j5, j6, rVar, V0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull({"displaySurface"})
    public void F2() {
        this.f11442d1.q(this.f11453o1);
        this.f11456r1 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H2() {
        P1();
    }

    private void J2() {
        Surface surface = this.f11453o1;
        p013c1.e eVar = this.f11454p1;
        if (surface == eVar) {
            this.f11453o1 = null;
        }
        if (eVar != null) {
            eVar.release();
            this.f11454p1 = null;
        }
    }

    private void L2(androidx.media3.exoplayer.mediacodec.h hVar, int i5, long j5, long j6) {
        if (G.f3052a >= 21) {
            M2(hVar, i5, j5, j6);
        } else {
            K2(hVar, i5, j5);
        }
    }

    private static void N2(androidx.media3.exoplayer.mediacodec.h hVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        hVar.c(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.media3.exoplayer.video.g] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.video.f] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r6v8, types: [c1.e] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void O2(Object obj) throws ExoPlaybackException {
        ?? C4;
        Surface surface;
        if (obj instanceof Surface) {
            surface = (Surface) obj;
        } else {
            C4 = 0;
        }
        if (C4 == 0) {
            p013c1.e eVar = this.f11454p1;
            if (eVar != null) {
                C4 = surface;
                C4 = eVar;
            } else {
                j jVarS0 = S0();
                if (jVarS0 != null && V2(jVarS0)) {
                    C4 = surface;
                    C4 = p013c1.e.c(this.f11439a1, jVarS0.f10947g);
                    this.f11454p1 = C4;
                }
            }
        }
        C4 = surface;
        C4 = surface;
        C4 = surface;
        if (this.f11453o1 == C4) {
            if (C4 == 0 || C4 == this.f11454p1) {
                return;
            }
            B2();
            A2();
            return;
        }
        this.f11453o1 = C4;
        if (this.f11450l1 == null) {
            this.f11445g1.q(C4);
        }
        this.f11456r1 = false;
        int state = getState();
        androidx.media3.exoplayer.mediacodec.h hVarQ0 = Q0();
        if (hVarQ0 != null && this.f11450l1 == null) {
            if (G.f3052a < 23 || C4 == 0 || this.f11448j1) {
                H1();
                q1();
            } else {
                P2(hVarQ0, C4);
            }
        }
        if (C4 == 0 || C4 == this.f11454p1) {
            this.f11433B1 = null;
            VideoSink videoSink = this.f11450l1;
            if (videoSink != null) {
                videoSink.u();
            }
        } else {
            B2();
            if (state == 2) {
                this.f11445g1.e(true);
            }
        }
        D2();
    }

    private boolean V2(j jVar) {
        if (G.f3052a < 23 || this.f11435D1 || h2(jVar.f10941a)) {
            return false;
        }
        return !jVar.f10947g || p013c1.e.b(this.f11439a1);
    }

    private void X2() {
        androidx.media3.exoplayer.mediacodec.h hVarQ0 = Q0();
        if (hVarQ0 != null && G.f3052a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f11434C1));
            hVarQ0.c(bundle);
        }
    }

    private static boolean g2() {
        return G.f3052a >= 21;
    }

    private static void i2(MediaFormat mediaFormat, int i5) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i5);
    }

    private static boolean j2() {
        return "NVIDIA".equals(G.f3054c);
    }

    private static boolean l2() {
        byte b5 = 26;
        int i5 = G.f3052a;
        if (i5 <= 28) {
            String str = G.f3053b;
            str.getClass();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i5 <= 27 && "HWEML".equals(G.f3053b)) {
            return true;
        }
        String str2 = G.f3055d;
        str2.getClass();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i5 <= 26) {
                    String str3 = G.f3053b;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b5 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b5 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b5 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b5 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b5 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b5 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b5 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b5 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b5 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b5 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b5 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b5 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b5 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b5 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b5 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b5 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b5 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b5 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b5 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b5 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b5 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b5 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b5 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b5 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b5 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b5 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b5 = -1;
                            }
                            break;
                        case -965403638:
                            b5 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b5 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b5 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b5 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b5 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b5 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b5 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b5 = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b5 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b5 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b5 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b5 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b5 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b5 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b5 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b5 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b5 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b5 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b5 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b5 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b5 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b5 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b5 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b5 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b5 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b5 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b5 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b5 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b5 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b5 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b5 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b5 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b5 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b5 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b5 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b5 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b5 = !str3.equals("1713") ? (byte) -1 : (byte) 63;
                            break;
                        case 1514185:
                            b5 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b5 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b5 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b5 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b5 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b5 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b5 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b5 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b5 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b5 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b5 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b5 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b5 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b5 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b5 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b5 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b5 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b5 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b5 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b5 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b5 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b5 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b5 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b5 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b5 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b5 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b5 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b5 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b5 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b5 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b5 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b5 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b5 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b5 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b5 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b5 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b5 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b5 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b5 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b5 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b5 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b5 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b5 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b5 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b5 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b5 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b5 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b5 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b5 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b5 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b5 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b5 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b5 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b5 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b5 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b5 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b5 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b5 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b5 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b5 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b5 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b5 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b5 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b5 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b5 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b5 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b5 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b5 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b5 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b5 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b5 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b5 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b5 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b5 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b5 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b5 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b5 = -1;
                            break;
                    }
                    switch (b5) {
                        default:
                            str2.getClass();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                        case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                        case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    public static int n2(j jVar, r rVar) {
        int iIntValue;
        byte b5 = 1;
        int i5 = rVar.f1914t;
        int i6 = rVar.f1915u;
        if (i5 == -1 || i6 == -1) {
            return -1;
        }
        String str = (String) C0574a.e(rVar.f1908n);
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairR = MediaCodecUtil.r(rVar);
            str = (pairR == null || !((iIntValue = ((Integer) pairR.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1664118616:
                b5 = !str.equals("video/3gpp") ? (byte) -1 : (byte) 0;
                break;
            case -1662735862:
                if (!str.equals("video/av01")) {
                    b5 = -1;
                }
                break;
            case -1662541442:
                b5 = !str.equals("video/hevc") ? (byte) -1 : (byte) 2;
                break;
            case 1187890754:
                b5 = !str.equals("video/mp4v-es") ? (byte) -1 : (byte) 3;
                break;
            case 1331836730:
                b5 = !str.equals("video/avc") ? (byte) -1 : (byte) 4;
                break;
            case 1599127256:
                b5 = !str.equals("video/x-vnd.on2.vp8") ? (byte) -1 : (byte) 5;
                break;
            case 1599127257:
                b5 = !str.equals("video/x-vnd.on2.vp9") ? (byte) -1 : (byte) 6;
                break;
            default:
                b5 = -1;
                break;
        }
        switch (b5) {
            case 0:
            case 1:
            case 3:
            case 5:
                return s2(i5 * i6, 2);
            case 2:
                return Math.max(2097152, s2(i5 * i6, 2));
            case 4:
                String str2 = G.f3055d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(G.f3054c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && jVar.f10947g)))) {
                    return -1;
                }
                return s2(G.j(i5, 16) * G.j(i6, 16) * 256, 2);
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return s2(i5 * i6, 4);
            default:
                return -1;
        }
    }

    private static Point o2(j jVar, r rVar) {
        int i5 = rVar.f1915u;
        int i6 = rVar.f1914t;
        boolean z4 = i5 > i6;
        int i7 = z4 ? i5 : i6;
        if (z4) {
            i5 = i6;
        }
        float f5 = i5 / i7;
        for (int i8 : f11429H1) {
            int i9 = (int) (i8 * f5);
            if (i8 <= i7 || i9 <= i5) {
                break;
            }
            if (G.f3052a >= 21) {
                int i10 = z4 ? i9 : i8;
                if (!z4) {
                    i8 = i9;
                }
                Point pointB = jVar.b(i10, i8);
                float f6 = rVar.f1916v;
                if (pointB != null && jVar.u(pointB.x, pointB.y, f6)) {
                    return pointB;
                }
            } else {
                try {
                    int iJ = G.j(i8, 16) * 16;
                    int iJ2 = G.j(i9, 16) * 16;
                    if (iJ * iJ2 <= MediaCodecUtil.L()) {
                        int i11 = z4 ? iJ2 : iJ;
                        if (!z4) {
                            iJ = iJ2;
                        }
                        return new Point(i11, iJ);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    private static List<j> q2(Context context, l lVar, r rVar, boolean z4, boolean z5) throws MediaCodecUtil.DecoderQueryException {
        String str = rVar.f1908n;
        if (str == null) {
            return v5.t.z();
        }
        if (G.f3052a >= 26 && "video/dolby-vision".equals(str) && !b.a(context)) {
            List<j> listN = MediaCodecUtil.n(lVar, rVar, z4, z5);
            if (!listN.isEmpty()) {
                return listN;
            }
        }
        return MediaCodecUtil.v(lVar, rVar, z4, z5);
    }

    protected static int r2(j jVar, r rVar) {
        if (rVar.f1909o == -1) {
            return n2(jVar, rVar);
        }
        int size = rVar.f1911q.size();
        int length = 0;
        for (int i5 = 0; i5 < size; i5++) {
            length += rVar.f1911q.get(i5).length;
        }
        return rVar.f1909o + length;
    }

    private static int s2(int i5, int i6) {
        return (i5 * 3) / (i6 * 2);
    }

    private void v2() {
        if (this.f11459u1 > 0) {
            long jC = W().c();
            this.f11442d1.n(this.f11459u1, jC - this.f11458t1);
            this.f11459u1 = 0;
            this.f11458t1 = jC;
        }
    }

    private void w2() {
        if (!this.f11445g1.i() || this.f11453o1 == null) {
            return;
        }
        F2();
    }

    private void x2() {
        int i5 = this.f11463y1;
        if (i5 != 0) {
            this.f11442d1.r(this.f11462x1, i5);
            this.f11462x1 = 0L;
            this.f11463y1 = 0;
        }
    }

    private void y2(L l5) {
        if (l5.equals(L.f1731e) || l5.equals(this.f11433B1)) {
            return;
        }
        this.f11433B1 = l5;
        this.f11442d1.t(l5);
    }

    private boolean z2(androidx.media3.exoplayer.mediacodec.h hVar, int i5, long j5, r rVar) {
        long jG = this.f11446h1.g();
        long jF = this.f11446h1.f();
        if (G.f3052a >= 21) {
            if (U2() && jG == this.f11464z1) {
                W2(hVar, i5, j5);
            } else {
                E2(j5, jG, rVar);
                M2(hVar, i5, j5, jG);
                jG = jG;
            }
            Z2(jF);
            this.f11464z1 = jG;
            return true;
        }
        if (jF >= 30000) {
            return false;
        }
        if (jF > 11000) {
            try {
                Thread.sleep((jF - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        E2(j5, jG, rVar);
        K2(hVar, i5, j5);
        Z2(jF);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void A1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        boolean z4 = this.f11435D1;
        if (!z4) {
            this.f11461w1++;
        }
        if (G.f3052a >= 23 || !z4) {
            return;
        }
        G2(decoderInputBuffer.f9968f);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void B1(r rVar) throws ExoPlaybackException {
        VideoSink videoSink = this.f11450l1;
        if (videoSink == null || videoSink.isInitialized()) {
            return;
        }
        try {
            this.f11450l1.p(rVar);
        } catch (VideoSink.VideoSinkException e5) {
            throw U(e5, rVar, 7000);
        }
    }

    @Override // androidx.media3.exoplayer.video.g.b
    public boolean C(long j5, long j6) {
        return T2(j5, j6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean D1(long j5, long j6, androidx.media3.exoplayer.mediacodec.h hVar, ByteBuffer byteBuffer, int i5, int i6, int i7, long j7, boolean z4, boolean z5, r rVar) throws ExoPlaybackException {
        C0574a.e(hVar);
        long jA1 = j7 - a1();
        int iC = this.f11445g1.c(j7, j5, j6, b1(), z5, this.f11446h1);
        if (iC == 4) {
            return false;
        }
        if (z4 && !z5) {
            W2(hVar, i5, jA1);
            return true;
        }
        if (this.f11453o1 == this.f11454p1 && this.f11450l1 == null) {
            if (this.f11446h1.f() >= 30000) {
                return false;
            }
            W2(hVar, i5, jA1);
            Z2(this.f11446h1.f());
            return true;
        }
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            try {
                videoSink.i(j5, j6);
                long jG = this.f11450l1.g(j7 + m2(), z5);
                if (jG == -9223372036854775807L) {
                    return false;
                }
                L2(hVar, i5, jA1, jG);
                return true;
            } catch (VideoSink.VideoSinkException e5) {
                throw U(e5, e5.f11375a, 7001);
            }
        }
        if (iC == 0) {
            long jB = W().b();
            E2(jA1, jB, rVar);
            L2(hVar, i5, jA1, jB);
            Z2(this.f11446h1.f());
            return true;
        }
        if (iC == 1) {
            return z2((androidx.media3.exoplayer.mediacodec.h) C0574a.i(hVar), i5, jA1, rVar);
        }
        if (iC == 2) {
            k2(hVar, i5, jA1);
            Z2(this.f11446h1.f());
            return true;
        }
        if (iC != 3) {
            if (iC == 5) {
                return false;
            }
            throw new IllegalStateException(String.valueOf(iC));
        }
        W2(hVar, i5, jA1);
        Z2(this.f11446h1.f());
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException E0(Throwable th, j jVar) {
        return new MediaCodecVideoDecoderException(th, jVar, this.f11453o1);
    }

    @Override // androidx.media3.exoplayer.video.g.b
    public boolean F(long j5, long j6, long j7, boolean z4, boolean z5) throws ExoPlaybackException {
        return R2(j5, j7, z4) && u2(j6, z5);
    }

    protected void G2(long j5) throws ExoPlaybackException {
        a2(j5);
        y2(this.f11432A1);
        this.f10834V0.f3788e++;
        w2();
        y1(j5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void J1() {
        super.J1();
        this.f11461w1 = 0;
    }

    protected void K2(androidx.media3.exoplayer.mediacodec.h hVar, int i5, long j5) {
        C.a("releaseOutputBuffer");
        hVar.o(i5, true);
        C.b();
        this.f10834V0.f3788e++;
        this.f11460v1 = 0;
        if (this.f11450l1 == null) {
            y2(this.f11432A1);
            w2();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.p0
    public void M(float f5, float f6) throws ExoPlaybackException {
        super.M(f5, f6);
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.N(f5);
        } else {
            this.f11445g1.r(f5);
        }
    }

    protected void M2(androidx.media3.exoplayer.mediacodec.h hVar, int i5, long j5, long j6) {
        C.a("releaseOutputBuffer");
        hVar.l(i5, j6);
        C.b();
        this.f10834V0.f3788e++;
        this.f11460v1 = 0;
        if (this.f11450l1 == null) {
            y2(this.f11432A1);
            w2();
        }
    }

    @Override // androidx.media3.exoplayer.video.g.b
    public boolean N(long j5, long j6, boolean z4) {
        return S2(j5, j6, z4);
    }

    protected void P2(androidx.media3.exoplayer.mediacodec.h hVar, Surface surface) {
        hVar.j(surface);
    }

    public void Q2(List<n> list) {
        this.f11452n1 = list;
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.j(list);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int R0(DecoderInputBuffer decoderInputBuffer) {
        return (G.f3052a < 34 || !this.f11435D1 || decoderInputBuffer.f9968f >= a0()) ? 0 : 32;
    }

    protected boolean R2(long j5, long j6, boolean z4) {
        return j5 < -500000 && !z4;
    }

    protected boolean S2(long j5, long j6, boolean z4) {
        return j5 < -30000 && !z4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean T0() {
        return this.f11435D1 && G.f3052a < 23;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean T1(j jVar) {
        return this.f11453o1 != null || V2(jVar);
    }

    protected boolean T2(long j5, long j6) {
        return j5 < -30000 && j6 > 100000;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float U0(float f5, r rVar, r[] rVarArr) {
        float fMax = -1.0f;
        for (r rVar2 : rVarArr) {
            float f6 = rVar2.f1916v;
            if (f6 != -1.0f) {
                fMax = Math.max(fMax, f6);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f5;
    }

    protected boolean U2() {
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List<j> W0(l lVar, r rVar, boolean z4) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.w(q2(this.f11439a1, lVar, rVar, z4, this.f11435D1), rVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int W1(l lVar, r rVar) throws MediaCodecUtil.DecoderQueryException {
        boolean z4;
        int i5 = 0;
        if (!y.o(rVar.f1908n)) {
            return q0.w(0);
        }
        boolean z5 = rVar.f1912r != null;
        List<j> listQ2 = q2(this.f11439a1, lVar, rVar, z5, false);
        if (z5 && listQ2.isEmpty()) {
            listQ2 = q2(this.f11439a1, lVar, rVar, false, false);
        }
        if (listQ2.isEmpty()) {
            return q0.w(1);
        }
        if (!MediaCodecRenderer.X1(rVar)) {
            return q0.w(2);
        }
        j jVar = listQ2.get(0);
        boolean zM = jVar.m(rVar);
        if (!zM) {
            int i6 = 1;
            while (true) {
                if (i6 >= listQ2.size()) {
                    z4 = true;
                    break;
                }
                j jVar2 = listQ2.get(i6);
                if (jVar2.m(rVar)) {
                    z4 = false;
                    zM = true;
                    jVar = jVar2;
                    break;
                }
                i6++;
            }
        } else {
            z4 = true;
            break;
        }
        int i7 = zM ? 4 : 3;
        int i8 = jVar.p(rVar) ? 16 : 8;
        int i9 = jVar.f10948h ? 64 : 0;
        int i10 = z4 ? 128 : 0;
        if (G.f3052a >= 26 && "video/dolby-vision".equals(rVar.f1908n) && !b.a(this.f11439a1)) {
            i10 = 256;
        }
        if (zM) {
            List<j> listQ3 = q2(this.f11439a1, lVar, rVar, z5, true);
            if (!listQ3.isEmpty()) {
                j jVar3 = MediaCodecUtil.w(listQ3, rVar).get(0);
                if (jVar3.m(rVar) && jVar3.p(rVar)) {
                    i5 = 32;
                }
            }
        }
        return q0.s(i7, i8, i5, i9, i10);
    }

    protected void W2(androidx.media3.exoplayer.mediacodec.h hVar, int i5, long j5) {
        C.a("skipVideoBuffer");
        hVar.o(i5, false);
        C.b();
        this.f10834V0.f3789f++;
    }

    protected void Y2(int i5, int i6) {
        R0.b bVar = this.f10834V0;
        bVar.f3791h += i5;
        int i7 = i5 + i6;
        bVar.f3790g += i7;
        this.f11459u1 += i7;
        int i8 = this.f11460v1 + i7;
        this.f11460v1 = i8;
        bVar.f3792i = Math.max(i8, bVar.f3792i);
        int i9 = this.f11443e1;
        if (i9 <= 0 || this.f11459u1 < i9) {
            return;
        }
        v2();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected androidx.media3.exoplayer.mediacodec.h.a Z0(j jVar, r rVar, MediaCrypto mediaCrypto, float f5) {
        p013c1.e eVar = this.f11454p1;
        if (eVar != null && eVar.f13629a != jVar.f10947g) {
            J2();
        }
        String str = jVar.f10943c;
        c cVarP2 = p2(jVar, rVar, c0());
        this.f11447i1 = cVarP2;
        MediaFormat mediaFormatT2 = t2(rVar, str, cVarP2, f5, this.f11444f1, this.f11435D1 ? this.f11436E1 : 0);
        if (this.f11453o1 == null) {
            if (!V2(jVar)) {
                throw new IllegalStateException();
            }
            if (this.f11454p1 == null) {
                this.f11454p1 = p013c1.e.c(this.f11439a1, jVar.f10947g);
            }
            this.f11453o1 = this.f11454p1;
        }
        C2(mediaFormatT2);
        VideoSink videoSink = this.f11450l1;
        return androidx.media3.exoplayer.mediacodec.h.a.b(jVar, mediaFormatT2, rVar, videoSink != null ? videoSink.b() : this.f11453o1, mediaCrypto);
    }

    protected void Z2(long j5) {
        this.f10834V0.a(j5);
        this.f11462x1 += j5;
        this.f11463y1++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.p0
    public boolean d() {
        if (!super.d()) {
            return false;
        }
        VideoSink videoSink = this.f11450l1;
        return videoSink == null || videoSink.d();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.p0
    public boolean e() {
        p013c1.e eVar;
        VideoSink videoSink;
        boolean z4 = super.e() && ((videoSink = this.f11450l1) == null || videoSink.e());
        if (z4 && (((eVar = this.f11454p1) != null && this.f11453o1 == eVar) || Q0() == null || this.f11435D1)) {
            return true;
        }
        return this.f11445g1.d(z4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void e0() {
        this.f11433B1 = null;
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.t();
        } else {
            this.f11445g1.g();
        }
        D2();
        this.f11456r1 = false;
        this.f11437F1 = null;
        try {
            super.e0();
        } finally {
            this.f11442d1.m(this.f10834V0);
            this.f11442d1.t(L.f1731e);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    protected void e1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.f11449k1) {
            ByteBuffer byteBuffer = (ByteBuffer) C0574a.e(decoderInputBuffer.f9969g);
            if (byteBuffer.remaining() >= 7) {
                byte b5 = byteBuffer.get();
                short s5 = byteBuffer.getShort();
                short s6 = byteBuffer.getShort();
                byte b6 = byteBuffer.get();
                byte b7 = byteBuffer.get();
                byteBuffer.position(0);
                if (b5 == -75 && s5 == 60 && s6 == 1 && b6 == 4) {
                    if (b7 == 0 || b7 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        N2((androidx.media3.exoplayer.mediacodec.h) C0574a.e(Q0()), bArr);
                    }
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.p0
    public void f() {
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.f();
        } else {
            this.f11445g1.a();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void f0(boolean z4, boolean z5) throws ExoPlaybackException {
        super.f0(z4, z5);
        boolean z6 = X().f3817b;
        C0574a.g((z6 && this.f11436E1 == 0) ? false : true);
        if (this.f11435D1 != z6) {
            this.f11435D1 = z6;
            H1();
        }
        this.f11442d1.o(this.f10834V0);
        if (!this.f11451m1) {
            if ((this.f11452n1 != null || !this.f11441c1) && this.f11450l1 == null) {
                t tVarE = this.f11440b1;
                if (tVarE == null) {
                    tVarE = new androidx.media3.exoplayer.video.a.b(this.f11439a1, this.f11445g1).f(W()).e();
                }
                this.f11450l1 = tVarE.b();
            }
            this.f11451m1 = true;
        }
        VideoSink videoSink = this.f11450l1;
        if (videoSink == null) {
            this.f11445g1.o(W());
            this.f11445g1.h(z5);
            return;
        }
        videoSink.x(new a(), com.google.common.util.concurrent.g.a());
        p013c1.h hVar = this.f11438G1;
        if (hVar != null) {
            this.f11450l1.n(hVar);
        }
        if (this.f11453o1 != null && !this.f11455q1.equals(x.f3130c)) {
            this.f11450l1.c(this.f11453o1, this.f11455q1);
        }
        this.f11450l1.N(c1());
        List<n> list = this.f11452n1;
        if (list != null) {
            this.f11450l1.j(list);
        }
        this.f11450l1.o(z5);
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void g0() {
        super.g0();
    }

    @Override // androidx.media3.exoplayer.p0, androidx.media3.exoplayer.q0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void h0(long j5, boolean z4) throws ExoPlaybackException {
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.w(true);
            this.f11450l1.k(a1(), m2());
        }
        super.h0(j5, z4);
        if (this.f11450l1 == null) {
            this.f11445g1.m();
        }
        if (z4) {
            this.f11445g1.e(false);
        }
        D2();
        this.f11460v1 = 0;
    }

    protected boolean h2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (f.class) {
            try {
                if (!f11430I1) {
                    f11431J1 = l2();
                    f11430I1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11431J1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.p0
    public void i(long j5, long j6) throws ExoPlaybackException {
        super.i(j5, j6);
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            try {
                videoSink.i(j5, j6);
            } catch (VideoSink.VideoSinkException e5) {
                throw U(e5, e5.f11375a, 7001);
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC0872d
    protected void i0() {
        super.i0();
        VideoSink videoSink = this.f11450l1;
        if (videoSink == null || !this.f11441c1) {
            return;
        }
        videoSink.a();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void k0() {
        try {
            super.k0();
        } finally {
            this.f11451m1 = false;
            if (this.f11454p1 != null) {
                J2();
            }
        }
    }

    protected void k2(androidx.media3.exoplayer.mediacodec.h hVar, int i5, long j5) {
        C.a("dropVideoBuffer");
        hVar.o(i5, false);
        C.b();
        Y2(0, 1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void l0() {
        super.l0();
        this.f11459u1 = 0;
        this.f11458t1 = W().c();
        this.f11462x1 = 0L;
        this.f11463y1 = 0;
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.q();
        } else {
            this.f11445g1.k();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d
    protected void m0() {
        v2();
        x2();
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.h();
        } else {
            this.f11445g1.l();
        }
        super.m0();
    }

    protected long m2() {
        return 0L;
    }

    protected c p2(j jVar, r rVar, r[] rVarArr) {
        int iN2;
        int iMax = rVar.f1914t;
        int iMax2 = rVar.f1915u;
        int iR2 = r2(jVar, rVar);
        if (rVarArr.length == 1) {
            if (iR2 != -1 && (iN2 = n2(jVar, rVar)) != -1) {
                iR2 = Math.min((int) (iR2 * 1.5f), iN2);
            }
            return new c(iMax, iMax2, iR2);
        }
        int length = rVarArr.length;
        boolean z4 = false;
        for (int i5 = 0; i5 < length; i5++) {
            r rVarK = rVarArr[i5];
            if (rVar.f1883A != null && rVarK.f1883A == null) {
                rVarK = rVarK.a().P(rVar.f1883A).K();
            }
            if (jVar.e(rVar, rVarK).f3799d != 0) {
                int i6 = rVarK.f1914t;
                z4 |= i6 == -1 || rVarK.f1915u == -1;
                iMax = Math.max(iMax, i6);
                iMax2 = Math.max(iMax2, rVarK.f1915u);
                iR2 = Math.max(iR2, r2(jVar, rVarK));
            }
        }
        if (z4) {
            m.h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointO2 = o2(jVar, rVar);
            if (pointO2 != null) {
                iMax = Math.max(iMax, pointO2.x);
                iMax2 = Math.max(iMax2, pointO2.y);
                iR2 = Math.max(iR2, n2(jVar, rVar.a().t0(iMax).Y(iMax2).K()));
                m.h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new c(iMax, iMax2, iR2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void s1(Exception exc) {
        m.d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f11442d1.s(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void t1(String str, androidx.media3.exoplayer.mediacodec.h.a aVar, long j5, long j6) {
        this.f11442d1.k(str, j5, j6);
        this.f11448j1 = h2(str);
        this.f11449k1 = ((j) C0574a.e(S0())).n();
        D2();
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    protected MediaFormat t2(r rVar, String str, c cVar, float f5, boolean z4, int i5) {
        Pair<Integer, Integer> pairR;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", rVar.f1914t);
        mediaFormat.setInteger("height", rVar.f1915u);
        p.e(mediaFormat, rVar.f1911q);
        p.c(mediaFormat, "frame-rate", rVar.f1916v);
        p.d(mediaFormat, "rotation-degrees", rVar.f1917w);
        p.b(mediaFormat, rVar.f1883A);
        if ("video/dolby-vision".equals(rVar.f1908n) && (pairR = MediaCodecUtil.r(rVar)) != null) {
            p.d(mediaFormat, Guest.PROFILE, ((Integer) pairR.first).intValue());
        }
        mediaFormat.setInteger("max-width", cVar.f11466a);
        mediaFormat.setInteger("max-height", cVar.f11467b);
        p.d(mediaFormat, "max-input-size", cVar.f11468c);
        int i6 = G.f3052a;
        if (i6 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f5 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f5);
            }
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i5 != 0) {
            i2(mediaFormat, i5);
        }
        if (i6 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f11434C1));
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void u1(String str) {
        this.f11442d1.l(str);
    }

    protected boolean u2(long j5, boolean z4) throws ExoPlaybackException {
        int iR0 = r0(j5);
        if (iR0 == 0) {
            return false;
        }
        if (z4) {
            R0.b bVar = this.f10834V0;
            bVar.f3787d += iR0;
            bVar.f3789f += this.f11461w1;
        } else {
            this.f10834V0.f3793j++;
            Y2(iR0, this.f11461w1);
        }
        N0();
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.w(false);
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected R0.c v0(j jVar, r rVar, r rVar2) {
        R0.c cVarE = jVar.e(rVar, rVar2);
        int i5 = cVarE.f3800e;
        c cVar = (c) C0574a.e(this.f11447i1);
        if (rVar2.f1914t > cVar.f11466a || rVar2.f1915u > cVar.f11467b) {
            i5 |= 256;
        }
        if (r2(jVar, rVar2) > cVar.f11468c) {
            i5 |= 64;
        }
        int i6 = i5;
        return new R0.c(jVar.f10941a, rVar, rVar2, i6 != 0 ? 0 : cVarE.f3799d, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected R0.c v1(R0.m mVar) throws ExoPlaybackException {
        R0.c cVarV1 = super.v1(mVar);
        this.f11442d1.p((r) C0574a.e(mVar.f3814b), cVarV1);
        return cVarV1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void w1(r rVar, MediaFormat mediaFormat) {
        int integer;
        int i5;
        androidx.media3.exoplayer.mediacodec.h hVarQ0 = Q0();
        if (hVarQ0 != null) {
            hVarQ0.h(this.f11457s1);
        }
        int i6 = 0;
        if (this.f11435D1) {
            i5 = rVar.f1914t;
            integer = rVar.f1915u;
        } else {
            C0574a.e(mediaFormat);
            boolean z4 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z4 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z4 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i5 = integer2;
        }
        float f5 = rVar.f1918x;
        if (g2()) {
            int i7 = rVar.f1917w;
            if (i7 == 90 || i7 == 270) {
                f5 = 1.0f / f5;
                int i8 = integer;
                integer = i5;
                i5 = i8;
            }
        } else if (this.f11450l1 == null) {
            i6 = rVar.f1917w;
        }
        this.f11432A1 = new L(i5, integer, i6, f5);
        if (this.f11450l1 == null) {
            this.f11445g1.p(rVar.f1916v);
        } else {
            I2();
            this.f11450l1.m(1, rVar.a().t0(i5).Y(integer).n0(i6).k0(f5).K());
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC0872d, androidx.media3.exoplayer.n0.b
    public void y(int i5, Object obj) throws ExoPlaybackException {
        if (i5 == 1) {
            O2(obj);
            return;
        }
        if (i5 == 7) {
            p013c1.h hVar = (p013c1.h) C0574a.e(obj);
            this.f11438G1 = hVar;
            VideoSink videoSink = this.f11450l1;
            if (videoSink != null) {
                videoSink.n(hVar);
                return;
            }
            return;
        }
        if (i5 == 10) {
            int iIntValue = ((Integer) C0574a.e(obj)).intValue();
            if (this.f11436E1 != iIntValue) {
                this.f11436E1 = iIntValue;
                if (this.f11435D1) {
                    H1();
                    return;
                }
                return;
            }
            return;
        }
        if (i5 == 16) {
            this.f11434C1 = ((Integer) C0574a.e(obj)).intValue();
            X2();
            return;
        }
        if (i5 == 4) {
            this.f11457s1 = ((Integer) C0574a.e(obj)).intValue();
            androidx.media3.exoplayer.mediacodec.h hVarQ0 = Q0();
            if (hVarQ0 != null) {
                hVarQ0.h(this.f11457s1);
                return;
            }
            return;
        }
        if (i5 == 5) {
            this.f11445g1.n(((Integer) C0574a.e(obj)).intValue());
            return;
        }
        if (i5 == 13) {
            Q2((List) C0574a.e(obj));
            return;
        }
        if (i5 != 14) {
            super.y(i5, obj);
            return;
        }
        x xVar = (x) C0574a.e(obj);
        if (xVar.b() == 0 || xVar.a() == 0) {
            return;
        }
        this.f11455q1 = xVar;
        VideoSink videoSink2 = this.f11450l1;
        if (videoSink2 != null) {
            videoSink2.c((Surface) C0574a.i(this.f11453o1), xVar);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void y1(long j5) {
        super.y1(j5);
        if (this.f11435D1) {
            return;
        }
        this.f11461w1--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void z1() {
        super.z1();
        VideoSink videoSink = this.f11450l1;
        if (videoSink != null) {
            videoSink.k(a1(), m2());
        } else {
            this.f11445g1.j();
        }
        D2();
    }

    public f(Context context, androidx.media3.exoplayer.mediacodec.h.b bVar, l lVar, long j5, boolean z4, Handler handler, i iVar, int i5, float f5) {
        this(context, bVar, lVar, j5, z4, handler, iVar, i5, f5, null);
    }

    public f(Context context, androidx.media3.exoplayer.mediacodec.h.b bVar, l lVar, long j5, boolean z4, Handler handler, i iVar, int i5, float f5, t tVar) {
        super(2, bVar, lVar, z4, f5);
        Context applicationContext = context.getApplicationContext();
        this.f11439a1 = applicationContext;
        this.f11443e1 = i5;
        this.f11440b1 = tVar;
        this.f11442d1 = new i.a(handler, iVar);
        this.f11441c1 = tVar == null;
        if (tVar == null) {
            this.f11445g1 = new g(applicationContext, this, j5);
        } else {
            this.f11445g1 = tVar.a();
        }
        this.f11446h1 = new g.a();
        this.f11444f1 = j2();
        this.f11455q1 = x.f3130c;
        this.f11457s1 = 1;
        this.f11432A1 = L.f1731e;
        this.f11436E1 = 0;
        this.f11433B1 = null;
        this.f11434C1 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
    }

    protected void I2() {
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    class a implements VideoSink.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.a
        public void a(VideoSink videoSink) {
            C0574a.i(f.this.f11453o1);
            f.this.F2();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.a
        public void c(VideoSink videoSink) {
            f.this.Y2(0, 1);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.a
        public void b(VideoSink videoSink, L l5) {
        }
    }
}
