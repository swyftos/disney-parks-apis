package androidx.media3.exoplayer.audio;

import J0.C0884c;
import J0.r;
import J0.y;
import M0.C1466a;
import M0.G;
import S0.C1793a;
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
import p267u5.AbstractC5173t;
import p267u5.AbstractC5174u;
import p267u5.AbstractC5175v;
import p267u5.Y;

/* JADX INFO: compiled from: AudioCapabilities.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19752c = new a(AbstractC5173t.C(e.f19757d));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    private static final AbstractC5173t<Integer> f19753d = AbstractC5173t.H(2, 5, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final AbstractC5174u<Integer, Integer> f19754e = new AbstractC5174u.a().f(5, 6).f(17, 6).f(7, 6).f(30, 10).f(18, 6).f(6, 8).f(8, 8).f(14, 8).c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<e> f19755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19756b;

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class b {
        private static AbstractC5175v<Integer> a() {
            AbstractC5175v.a aVarI = new AbstractC5175v.a().i(8, 7);
            int i10 = G.f7399a;
            if (i10 >= 31) {
                aVarI.i(26, 27);
            }
            if (i10 >= 33) {
                aVarI.a(30);
            }
            return aVarI.l();
        }

        public static boolean b(AudioManager audioManager, androidx.media3.exoplayer.audio.c cVar) {
            AudioDeviceInfo[] devices = cVar == null ? ((AudioManager) C1466a.e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{cVar.f19776a};
            AbstractC5175v<Integer> abstractC5175vA = a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (abstractC5175vA.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class c {
        public static AbstractC5173t<Integer> a(C0884c c0884c) {
            AbstractC5173t.a aVarS = AbstractC5173t.s();
            Y<Integer> it = a.f19754e.keySet().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (G.f7399a >= G.J(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c0884c.a().f3343a)) {
                    aVarS.a(next);
                }
            }
            aVarS.a(2);
            return aVarS.k();
        }

        public static int b(int i10, int i11, C0884c c0884c) {
            for (int i12 = 10; i12 > 0; i12--) {
                int iL = G.L(i12);
                if (iL != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(iL).build(), c0884c.a().f3343a)) {
                    return i12;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class d {
        public static a a(AudioManager audioManager, C0884c c0884c) {
            return new a(a.c(audioManager.getDirectProfilesForAttributes(c0884c.a().f3343a)));
        }

        public static androidx.media3.exoplayer.audio.c b(AudioManager audioManager, C0884c c0884c) {
            try {
                List audioDevicesForAttributes = ((AudioManager) C1466a.e(audioManager)).getAudioDevicesForAttributes(c0884c.a().f3343a);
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
        String str = G.f7401c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    public static AbstractC5173t<e> c(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(p306x5.f.c(12)));
        for (int i10 = 0; i10 < list.size(); i10++) {
            AudioProfile audioProfileA = C1793a.a(list.get(i10));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (G.C0(format) || f19754e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) C1466a.e((Set) map.get(Integer.valueOf(format)))).addAll(p306x5.f.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(p306x5.f.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC5173t.a aVarS = AbstractC5173t.s();
        for (Map.Entry entry : map.entrySet()) {
            aVarS.a(new e(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarS.k();
    }

    private static AbstractC5173t<e> d(int[] iArr, int i10) {
        AbstractC5173t.a aVarS = AbstractC5173t.s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            aVarS.a(new e(i11, i10));
        }
        return aVarS.k();
    }

    public static a e(Context context, C0884c c0884c, AudioDeviceInfo audioDeviceInfo) {
        return f(context, c0884c, (G.f7399a < 23 || audioDeviceInfo == null) ? null : new androidx.media3.exoplayer.audio.c(audioDeviceInfo));
    }

    @SuppressLint({"UnprotectedReceiver"})
    static a f(Context context, C0884c c0884c, androidx.media3.exoplayer.audio.c cVar) {
        return g(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c0884c, cVar);
    }

    @SuppressLint({"InlinedApi"})
    static a g(Context context, Intent intent, C0884c c0884c, androidx.media3.exoplayer.audio.c cVar) {
        AudioManager audioManager = (AudioManager) C1466a.e(context.getSystemService("audio"));
        if (cVar == null) {
            cVar = G.f7399a >= 33 ? d.b(audioManager, c0884c) : null;
        }
        int i10 = G.f7399a;
        if (i10 >= 33 && (G.G0(context) || G.z0(context))) {
            return d.a(audioManager, c0884c);
        }
        if (i10 >= 23 && b.b(audioManager, cVar)) {
            return f19752c;
        }
        AbstractC5175v.a aVar = new AbstractC5175v.a();
        aVar.a(2);
        if (i10 >= 29 && (G.G0(context) || G.z0(context))) {
            aVar.j(c.a(c0884c));
            return new a(d(p306x5.f.m(aVar.l()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z10 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z10 || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.j(f19753d);
        }
        if (intent == null || z10 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new a(d(p306x5.f.m(aVar.l()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.j(p306x5.f.c(intArrayExtra));
        }
        return new a(d(p306x5.f.m(aVar.l()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    private static int h(int i10) {
        int i11 = G.f7399a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(G.f7400b) && i10 == 1) {
            i10 = 2;
        }
        return G.L(i10);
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
        return G.s(this.f19755a, aVar.f19755a) && this.f19756b == aVar.f19756b;
    }

    public int hashCode() {
        return this.f19756b + (G.t(this.f19755a) * 31);
    }

    public Pair<Integer, Integer> i(r rVar, C0884c c0884c) {
        int iD = y.d((String) C1466a.e(rVar.f3463n), rVar.f3459j);
        if (!f19754e.containsKey(Integer.valueOf(iD))) {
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
        e eVar = (e) C1466a.e(this.f19755a.get(iD));
        int iB = rVar.f3439B;
        if (iB == -1 || iD == 18) {
            int i10 = rVar.f3440C;
            if (i10 == -1) {
                i10 = 48000;
            }
            iB = eVar.b(i10, c0884c);
        } else if (!rVar.f3463n.equals("audio/vnd.dts.uhd;profile=p2") || G.f7399a >= 33) {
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

    public boolean k(r rVar, C0884c c0884c) {
        return i(rVar, c0884c) != null;
    }

    public boolean l(int i10) {
        return G.q(this.f19755a, i10);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f19756b + ", audioProfiles=" + this.f19755a + "]";
    }

    private a(List<e> list) {
        this.f19755a = new SparseArray<>();
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = list.get(i10);
            this.f19755a.put(eVar.f19758a, eVar);
        }
        int iMax = 0;
        for (int i11 = 0; i11 < this.f19755a.size(); i11++) {
            iMax = Math.max(iMax, this.f19755a.valueAt(i11).f19759b);
        }
        this.f19756b = iMax;
    }

    /* JADX INFO: compiled from: AudioCapabilities.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f19757d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AbstractC5175v<Integer> f19760c;

        static {
            f19757d = G.f7399a >= 33 ? new e(2, a(10)) : new e(2, 10);
        }

        public e(int i10, Set<Integer> set) {
            this.f19758a = i10;
            AbstractC5175v<Integer> abstractC5175vU = AbstractC5175v.u(set);
            this.f19760c = abstractC5175vU;
            Y<Integer> it = abstractC5175vU.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f19759b = iMax;
        }

        private static AbstractC5175v<Integer> a(int i10) {
            AbstractC5175v.a aVar = new AbstractC5175v.a();
            for (int i11 = 1; i11 <= i10; i11++) {
                aVar.a(Integer.valueOf(G.L(i11)));
            }
            return aVar.l();
        }

        public int b(int i10, C0884c c0884c) {
            if (this.f19760c != null) {
                return this.f19759b;
            }
            return G.f7399a >= 29 ? c.b(this.f19758a, i10, c0884c) : ((Integer) C1466a.e(a.f19754e.getOrDefault(Integer.valueOf(this.f19758a), 0))).intValue();
        }

        public boolean c(int i10) {
            if (this.f19760c == null) {
                return i10 <= this.f19759b;
            }
            int iL = G.L(i10);
            if (iL == 0) {
                return false;
            }
            return this.f19760c.contains(Integer.valueOf(iL));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f19758a == eVar.f19758a && this.f19759b == eVar.f19759b && G.c(this.f19760c, eVar.f19760c);
        }

        public int hashCode() {
            int i10 = ((this.f19758a * 31) + this.f19759b) * 31;
            AbstractC5175v<Integer> abstractC5175v = this.f19760c;
            return i10 + (abstractC5175v == null ? 0 : abstractC5175v.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f19758a + ", maxChannelCount=" + this.f19759b + ", channelMasks=" + this.f19760c + "]";
        }

        public e(int i10, int i11) {
            this.f19758a = i10;
            this.f19759b = i11;
            this.f19760c = null;
        }
    }
}
