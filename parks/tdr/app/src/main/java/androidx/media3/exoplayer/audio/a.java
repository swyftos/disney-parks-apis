package androidx.media3.exoplayer.audio;

import K0.C0396c;
import K0.r;
import K0.y;
import N0.C0574a;
import N0.G;
import T0.C0644a;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import v5.Y;
import v5.t;
import v5.u;
import v5.v;

/* JADX INFO: compiled from: AudioCapabilities.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10400c = new a(t.C(e.f10405d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    private static final t<Integer> f10401d = t.E(2, 5, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final u<Integer, Integer> f10402e = new u.a().f(5, 6).f(17, 6).f(7, 6).f(30, 10).f(18, 6).f(6, 8).f(8, 8).f(14, 8).c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<e> f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10404b;

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class b {
        private static v<Integer> a() {
            v.a aVarI = new v.a().i(new Integer[]{8, 7});
            int i5 = G.f3052a;
            if (i5 >= 31) {
                aVarI.i(new Integer[]{26, 27});
            }
            if (i5 >= 33) {
                aVarI.h(30);
            }
            return aVarI.l();
        }

        public static boolean b(AudioManager audioManager, androidx.media3.exoplayer.audio.c cVar) {
            AudioDeviceInfo[] devices = cVar == null ? ((AudioManager) C0574a.e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{cVar.f10424a};
            v<Integer> vVarA = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (vVarA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class c {
        public static t<Integer> a(C0396c c0396c) {
            t.a aVarS = t.s();
            Y yK = a.f10402e.k().k();
            while (yK.hasNext()) {
                Integer num = (Integer) yK.next();
                int iIntValue = num.intValue();
                if (G.f3052a >= G.J(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c0396c.a().f1788a)) {
                    aVarS.h(num);
                }
            }
            aVarS.h(2);
            return aVarS.k();
        }

        public static int b(int i5, int i6, C0396c c0396c) {
            for (int i7 = 10; i7 > 0; i7--) {
                int iL = G.L(i7);
                if (iL != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i5).setSampleRate(i6).setChannelMask(iL).build(), c0396c.a().f1788a)) {
                    return i7;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class d {
        public static a a(AudioManager audioManager, C0396c c0396c) {
            return new a(a.c(audioManager.getDirectProfilesForAttributes(c0396c.a().f1788a)));
        }

        public static androidx.media3.exoplayer.audio.c b(AudioManager audioManager, C0396c c0396c) {
            try {
                List audioDevicesForAttributes = ((AudioManager) C0574a.e(audioManager)).getAudioDevicesForAttributes(c0396c.a().f1788a);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new androidx.media3.exoplayer.audio.c((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    private static boolean b() {
        String str = G.f3054c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    public static t<e> c(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(y5.f.c(new int[]{12})));
        for (int i5 = 0; i5 < list.size(); i5++) {
            AudioProfile audioProfileA = C0644a.a(list.get(i5));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (G.C0(format) || f10402e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) C0574a.e((Set) map.get(Integer.valueOf(format)))).addAll(y5.f.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(y5.f.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        t.a aVarS = t.s();
        for (Map.Entry entry : map.entrySet()) {
            aVarS.h(new e(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarS.k();
    }

    private static t<e> d(int[] iArr, int i5) {
        t.a aVarS = t.s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i6 : iArr) {
            aVarS.h(new e(i6, i5));
        }
        return aVarS.k();
    }

    public static a e(Context context, C0396c c0396c, AudioDeviceInfo audioDeviceInfo) {
        return f(context, c0396c, (G.f3052a < 23 || audioDeviceInfo == null) ? null : new androidx.media3.exoplayer.audio.c(audioDeviceInfo));
    }

    @SuppressLint({"UnprotectedReceiver"})
    static a f(Context context, C0396c c0396c, androidx.media3.exoplayer.audio.c cVar) {
        return g(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c0396c, cVar);
    }

    @SuppressLint({"InlinedApi"})
    static a g(Context context, Intent intent, C0396c c0396c, androidx.media3.exoplayer.audio.c cVar) {
        AudioManager audioManager = (AudioManager) C0574a.e(context.getSystemService("audio"));
        if (cVar == null) {
            cVar = G.f3052a >= 33 ? d.b(audioManager, c0396c) : null;
        }
        int i5 = G.f3052a;
        if (i5 >= 33 && (G.G0(context) || G.z0(context))) {
            return d.a(audioManager, c0396c);
        }
        if (i5 >= 23 && b.b(audioManager, cVar)) {
            return f10400c;
        }
        v.a aVar = new v.a();
        aVar.h(2);
        if (i5 >= 29 && (G.G0(context) || G.z0(context))) {
            aVar.j(c.a(c0396c));
            return new a(d(y5.f.m(aVar.l()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z4 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z4 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.j(f10401d);
        }
        if (intent == null || z4 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new a(d(y5.f.m(aVar.l()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.j(y5.f.c(intArrayExtra));
        }
        return new a(d(y5.f.m(aVar.l()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    private static int h(int i5) {
        int i6 = G.f3052a;
        if (i6 <= 28) {
            if (i5 == 7) {
                i5 = 8;
            } else if (i5 == 3 || i5 == 4 || i5 == 5) {
                i5 = 6;
            }
        }
        if (i6 <= 26 && "fugu".equals(G.f3053b) && i5 == 1) {
            i5 = 2;
        }
        return G.L(i5);
    }

    static Uri j() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return G.s(this.f10403a, aVar.f10403a) && this.f10404b == aVar.f10404b;
    }

    public int hashCode() {
        return this.f10404b + (G.t(this.f10403a) * 31);
    }

    public Pair<Integer, Integer> i(r rVar, C0396c c0396c) {
        int iD = y.d((String) C0574a.e(rVar.f1908n), rVar.f1904j);
        if (!f10402e.containsKey(Integer.valueOf(iD))) {
            return null;
        }
        if (iD == 18 && !l(18)) {
            iD = 6;
        } else if ((iD == 8 && !l(8)) || (iD == 30 && !l(30))) {
            iD = 7;
        }
        if (!l(iD)) {
            return null;
        }
        e eVar = (e) C0574a.e(this.f10403a.get(iD));
        int iB = rVar.f1884B;
        if (iB == -1 || iD == 18) {
            int i5 = rVar.f1885C;
            if (i5 == -1) {
                i5 = 48000;
            }
            iB = eVar.b(i5, c0396c);
        } else if (!rVar.f1908n.equals("audio/vnd.dts.uhd;profile=p2") || G.f3052a >= 33) {
            if (!eVar.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iH = h(iB);
        if (iH == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iD), Integer.valueOf(iH));
    }

    public boolean k(r rVar, C0396c c0396c) {
        return i(rVar, c0396c) != null;
    }

    public boolean l(int i5) {
        return G.q(this.f10403a, i5);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f10404b + ", audioProfiles=" + this.f10403a + "]";
    }

    private a(List<e> list) {
        this.f10403a = new SparseArray<>();
        for (int i5 = 0; i5 < list.size(); i5++) {
            e eVar = list.get(i5);
            this.f10403a.put(eVar.f10406a, eVar);
        }
        int iMax = 0;
        for (int i6 = 0; i6 < this.f10403a.size(); i6++) {
            iMax = Math.max(iMax, this.f10403a.valueAt(i6).f10407b);
        }
        this.f10404b = iMax;
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f10405d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v<Integer> f10408c;

        static {
            f10405d = G.f3052a >= 33 ? new e(2, (Set<Integer>) a(10)) : new e(2, 10);
        }

        public e(int i5, Set<Integer> set) {
            this.f10406a = i5;
            v<Integer> vVarU = v.u(set);
            this.f10408c = vVarU;
            Y yK = vVarU.k();
            int iMax = 0;
            while (yK.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) yK.next()).intValue()));
            }
            this.f10407b = iMax;
        }

        private static v<Integer> a(int i5) {
            v.a aVar = new v.a();
            for (int i6 = 1; i6 <= i5; i6++) {
                aVar.h(Integer.valueOf(G.L(i6)));
            }
            return aVar.l();
        }

        public int b(int i5, C0396c c0396c) {
            if (this.f10408c != null) {
                return this.f10407b;
            }
            return G.f3052a >= 29 ? c.b(this.f10406a, i5, c0396c) : ((Integer) C0574a.e((Integer) a.f10402e.getOrDefault(Integer.valueOf(this.f10406a), 0))).intValue();
        }

        public boolean c(int i5) {
            if (this.f10408c == null) {
                return i5 <= this.f10407b;
            }
            int iL = G.L(i5);
            if (iL == 0) {
                return false;
            }
            return this.f10408c.contains(Integer.valueOf(iL));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f10406a == eVar.f10406a && this.f10407b == eVar.f10407b && G.c(this.f10408c, eVar.f10408c);
        }

        public int hashCode() {
            int i5 = ((this.f10406a * 31) + this.f10407b) * 31;
            v<Integer> vVar = this.f10408c;
            return i5 + (vVar == null ? 0 : vVar.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f10406a + ", maxChannelCount=" + this.f10407b + ", channelMasks=" + this.f10408c + "]";
        }

        public e(int i5, int i6) {
            this.f10406a = i5;
            this.f10407b = i6;
            this.f10408c = null;
        }
    }
}
