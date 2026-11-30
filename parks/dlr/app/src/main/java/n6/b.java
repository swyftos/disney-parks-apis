package n6;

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
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.d3;
import com.google.common.collect.e1;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b {
    public static final b c = new b(com.google.common.collect.v0.z(d.d));

    @SuppressLint({"InlinedApi"})
    private static final com.google.common.collect.v0<Integer> d = com.google.common.collect.v0.B(2, 5, 6);
    static final com.google.common.collect.x0<Integer, Integer> e = new com.google.common.collect.x0.b().g(5, 6).g(17, 6).g(7, 6).g(30, 10).g(18, 6).g(6, 8).g(8, 8).g(14, 8).d();
    private final SparseArray<d> a;
    private final int b;

    /* JADX INFO: renamed from: n6.b$b, reason: collision with other inner class name */
    private static final class C0266b {
        public static com.google.common.collect.v0<Integer> a(e6.c cVar) {
            com.google.common.collect.v0.a aVarM = com.google.common.collect.v0.m();
            d3 d3VarJ = b.e.o().j();
            while (d3VarJ.hasNext()) {
                Integer num = (Integer) d3VarJ.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= h6.q0.K(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), cVar.a())) {
                    aVarM.i(num);
                }
            }
            aVarM.i(2);
            return aVarM.m();
        }

        public static int b(int i, int i2, e6.c cVar) {
            for (int i3 = 10; i3 > 0; i3--) {
                int iM = h6.q0.M(i3);
                if (iM != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iM).build(), cVar.a())) {
                    return i3;
                }
            }
            return 0;
        }
    }

    private static final class c {
        public static b a(AudioManager audioManager, e6.c cVar) {
            return new b(b.d(audioManager.getDirectProfilesForAttributes(cVar.a())));
        }

        public static AudioDeviceInfo b(AudioManager audioManager, e6.c cVar) {
            List<AudioDeviceInfo> audioDevicesForAttributes = ((AudioManager) com.google.common.base.s.s(audioManager)).getAudioDevicesForAttributes(cVar.a());
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return audioDevicesForAttributes.get(0);
        }
    }

    private static boolean b() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    private static e1<Integer> c() {
        e1.a aVarJ = new e1.a().j(new Integer[]{8, 7});
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            aVarJ.j(new Integer[]{26, 27});
        }
        if (i >= 33) {
            aVarJ.i(30);
        }
        return aVarJ.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    public static com.google.common.collect.v0<d> d(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(com.google.common.primitives.g.c(new int[]{12})));
        for (int i = 0; i < list.size(); i++) {
            AudioProfile audioProfileA = n6.a.a(list.get(i));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (h6.q0.J0(format) || e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) com.google.common.base.s.s((Set) map.get(Integer.valueOf(format)))).addAll(com.google.common.primitives.g.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(com.google.common.primitives.g.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        com.google.common.collect.v0.a aVarM = com.google.common.collect.v0.m();
        for (Map.Entry entry : map.entrySet()) {
            aVarM.i(new d(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarM.m();
    }

    private static com.google.common.collect.v0<d> e(int[] iArr, int i) {
        com.google.common.collect.v0.a aVarM = com.google.common.collect.v0.m();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            aVarM.i(new d(i2, i));
        }
        return aVarM.m();
    }

    @SuppressLint({"InlinedApi"})
    static b f(Context context, Intent intent, e6.c cVar, AudioDeviceInfo audioDeviceInfo) {
        AudioManager audioManagerC = f6.j.c(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? c.b(audioManagerC, cVar) : null;
        }
        if (Build.VERSION.SDK_INT >= 33 && (h6.q0.O0(context) || h6.q0.G0(context))) {
            return c.a(audioManagerC, cVar);
        }
        if (k(audioManagerC, audioDeviceInfo)) {
            return c;
        }
        e1.a aVar = new e1.a();
        aVar.i(2);
        if (h6.q0.O0(context) || h6.q0.G0(context)) {
            aVar.k(C0266b.a(cVar));
            return new b(e(com.google.common.primitives.g.p(aVar.n()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z || b()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            aVar.k(d);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new b(e(com.google.common.primitives.g.p(aVar.n()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.k(com.google.common.primitives.g.c(intArrayExtra));
        }
        return new b(e(com.google.common.primitives.g.p(aVar.n()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    @SuppressLint({"UnprotectedReceiver"})
    static b g(Context context, e6.c cVar, AudioDeviceInfo audioDeviceInfo) {
        return f(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), cVar, audioDeviceInfo);
    }

    private static int h(int i) {
        return h6.q0.M(i);
    }

    static Uri j() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean k(AudioManager audioManager, AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? ((AudioManager) com.google.common.base.s.s(audioManager)).getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        e1<Integer> e1VarC = c();
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (e1VarC.contains(Integer.valueOf(audioDeviceInfo2.getType()))) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h6.q0.s(this.a, bVar.a) && this.b == bVar.b;
    }

    public int hashCode() {
        return this.b + (h6.q0.t(this.a) * 31);
    }

    public Pair<Integer, Integer> i(androidx.media3.common.a aVar, e6.c cVar) {
        int iF = e6.v.f((String) com.google.common.base.s.s(aVar.o), aVar.k);
        if (!e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !m(18)) {
            iF = 6;
        } else if ((iF == 8 && !m(8)) || (iF == 30 && !m(30))) {
            iF = 7;
        }
        if (!m(iF)) {
            return null;
        }
        d dVar = (d) com.google.common.base.s.s(this.a.get(iF));
        int iB = aVar.G;
        if (iB == -1 || iF == 18) {
            int i = aVar.H;
            if (i == -1) {
                i = 48000;
            }
            iB = dVar.b(i, cVar);
        } else if (!aVar.o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (!dVar.c(iB)) {
                return null;
            }
        } else if (iB > 10) {
            return null;
        }
        int iH = h(iB);
        if (iH == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iH));
    }

    public boolean l(androidx.media3.common.a aVar, e6.c cVar) {
        return i(aVar, cVar) != null;
    }

    public boolean m(int i) {
        return h6.q0.q(this.a, i);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }

    private b(List<d> list) {
        this.a = new SparseArray<>();
        for (int i = 0; i < list.size(); i++) {
            d dVar = list.get(i);
            this.a.put(dVar.a, dVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, this.a.valueAt(i2).b);
        }
        this.b = iMax;
    }

    private static final class d {
        public static final d d;
        public final int a;
        public final int b;
        private final e1<Integer> c;

        static {
            d = Build.VERSION.SDK_INT >= 33 ? new d(2, (Set<Integer>) a(10)) : new d(2, 10);
        }

        public d(int i, Set<Integer> set) {
            this.a = i;
            e1<Integer> e1VarS = e1.s(set);
            this.c = e1VarS;
            d3 d3VarJ = e1VarS.j();
            int iMax = 0;
            while (d3VarJ.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) d3VarJ.next()).intValue()));
            }
            this.b = iMax;
        }

        private static e1<Integer> a(int i) {
            e1.a aVar = new e1.a();
            for (int i2 = 1; i2 <= i; i2++) {
                aVar.i(Integer.valueOf(h6.q0.M(i2)));
            }
            return aVar.n();
        }

        public int b(int i, e6.c cVar) {
            return this.c != null ? this.b : C0266b.b(this.a, i, cVar);
        }

        public boolean c(int i) {
            if (this.c == null) {
                return i <= this.b;
            }
            int iM = h6.q0.M(i);
            if (iM == 0) {
                return false;
            }
            return this.c.contains(Integer.valueOf(iM));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.a == dVar.a && this.b == dVar.b && Objects.equals(this.c, dVar.c);
        }

        public int hashCode() {
            int i = ((this.a * 31) + this.b) * 31;
            e1<Integer> e1Var = this.c;
            return i + (e1Var == null ? 0 : e1Var.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
        }

        public d(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = null;
        }
    }
}
