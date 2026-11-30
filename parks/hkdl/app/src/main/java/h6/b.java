package h6;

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
import com.google.common.collect.b2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b {
    public static final b c = new b(com.google.common.collect.j0.x(d.d));

    @SuppressLint({"InlinedApi"})
    private static final com.google.common.collect.j0<Integer> d = com.google.common.collect.j0.A(2, 5, 6);
    static final com.google.common.collect.l0<Integer, Integer> e = new com.google.common.collect.l0.a().g(5, 6).g(17, 6).g(7, 6).g(30, 10).g(18, 6).g(6, 8).g(8, 8).g(14, 8).d();
    private final SparseArray<d> a;
    private final int b;

    /* JADX INFO: renamed from: h6.b$b, reason: collision with other inner class name */
    private static final class C0181b {
        public static com.google.common.collect.j0<Integer> a(x5.c cVar) {
            com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
            b2 b2VarH = b.e.m().h();
            while (b2VarH.hasNext()) {
                Integer num = (Integer) b2VarH.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= z5.t0.K(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), cVar.a())) {
                    aVarM.i(num);
                }
            }
            aVarM.i(2);
            return aVarM.m();
        }

        public static int b(int i, int i2, x5.c cVar) {
            for (int i3 = 10; i3 > 0; i3--) {
                int iM = z5.t0.M(i3);
                if (iM != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(iM).build(), cVar.a())) {
                    return i3;
                }
            }
            return 0;
        }
    }

    private static final class c {
        public static b a(AudioManager audioManager, x5.c cVar) {
            return new b(b.d(audioManager.getDirectProfilesForAttributes(cVar.a())));
        }

        public static AudioDeviceInfo b(AudioManager audioManager, x5.c cVar) {
            List<AudioDeviceInfo> audioDevicesForAttributes = ((AudioManager) com.google.common.base.p.s(audioManager)).getAudioDevicesForAttributes(cVar.a());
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

    private static com.google.common.collect.p0<Integer> c() {
        com.google.common.collect.p0.a aVarJ = new com.google.common.collect.p0.a().j(new Integer[]{8, 7});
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
    public static com.google.common.collect.j0<d> d(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(com.google.common.primitives.g.c(new int[]{12})));
        for (int i = 0; i < list.size(); i++) {
            AudioProfile audioProfileA = h6.a.a(list.get(i));
            if (audioProfileA.getEncapsulationType() != 1) {
                int format = audioProfileA.getFormat();
                if (z5.t0.J0(format) || e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) com.google.common.base.p.s((Set) map.get(Integer.valueOf(format)))).addAll(com.google.common.primitives.g.c(audioProfileA.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(com.google.common.primitives.g.c(audioProfileA.getChannelMasks())));
                    }
                }
            }
        }
        com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
        for (Map.Entry entry : map.entrySet()) {
            aVarM.i(new d(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarM.m();
    }

    private static com.google.common.collect.j0<d> e(int[] iArr, int i) {
        com.google.common.collect.j0.a aVarM = com.google.common.collect.j0.m();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            aVarM.i(new d(i2, i));
        }
        return aVarM.m();
    }

    @Deprecated
    public static b f(Context context) {
        return g(context, x5.c.i, null);
    }

    public static b g(Context context, x5.c cVar, AudioDeviceInfo audioDeviceInfo) {
        return i(context, cVar, audioDeviceInfo);
    }

    @SuppressLint({"InlinedApi"})
    static b h(Context context, Intent intent, x5.c cVar, AudioDeviceInfo audioDeviceInfo) {
        AudioManager audioManagerC = androidx.media3.common.audio.j.c(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? c.b(audioManagerC, cVar) : null;
        }
        if (Build.VERSION.SDK_INT >= 33 && (z5.t0.O0(context) || z5.t0.G0(context))) {
            return c.a(audioManagerC, cVar);
        }
        if (m(audioManagerC, audioDeviceInfo)) {
            return c;
        }
        com.google.common.collect.p0.a aVar = new com.google.common.collect.p0.a();
        aVar.i(2);
        if (z5.t0.O0(context) || z5.t0.G0(context)) {
            aVar.k(C0181b.a(cVar));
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
    static b i(Context context, x5.c cVar, AudioDeviceInfo audioDeviceInfo) {
        return h(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), cVar, audioDeviceInfo);
    }

    private static int j(int i) {
        return z5.t0.M(i);
    }

    static Uri l() {
        if (b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean m(AudioManager audioManager, AudioDeviceInfo audioDeviceInfo) {
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? ((AudioManager) com.google.common.base.p.s(audioManager)).getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        com.google.common.collect.p0<Integer> p0VarC = c();
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (p0VarC.contains(Integer.valueOf(audioDeviceInfo2.getType()))) {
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
        return z5.t0.s(this.a, bVar.a) && this.b == bVar.b;
    }

    public int hashCode() {
        return this.b + (z5.t0.t(this.a) * 31);
    }

    public Pair<Integer, Integer> k(androidx.media3.common.a aVar, x5.c cVar) {
        int iF = x5.v.f((String) com.google.common.base.p.s(aVar.o), aVar.k);
        if (!e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !o(18)) {
            iF = 6;
        } else if ((iF == 8 && !o(8)) || (iF == 30 && !o(30))) {
            iF = 7;
        }
        if (!o(iF)) {
            return null;
        }
        d dVar = (d) com.google.common.base.p.s(this.a.get(iF));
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
        int iJ = j(iB);
        if (iJ == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iJ));
    }

    public boolean n(androidx.media3.common.a aVar, x5.c cVar) {
        return k(aVar, cVar) != null;
    }

    public boolean o(int i) {
        return z5.t0.q(this.a, i);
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
        private final com.google.common.collect.p0<Integer> c;

        static {
            d = Build.VERSION.SDK_INT >= 33 ? new d(2, (Set<Integer>) a(10)) : new d(2, 10);
        }

        public d(int i, Set<Integer> set) {
            this.a = i;
            com.google.common.collect.p0<Integer> p0VarQ = com.google.common.collect.p0.q(set);
            this.c = p0VarQ;
            b2 b2VarH = p0VarQ.h();
            int iMax = 0;
            while (b2VarH.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) b2VarH.next()).intValue()));
            }
            this.b = iMax;
        }

        private static com.google.common.collect.p0<Integer> a(int i) {
            com.google.common.collect.p0.a aVar = new com.google.common.collect.p0.a();
            for (int i2 = 1; i2 <= i; i2++) {
                aVar.i(Integer.valueOf(z5.t0.M(i2)));
            }
            return aVar.n();
        }

        public int b(int i, x5.c cVar) {
            return this.c != null ? this.b : C0181b.b(this.a, i, cVar);
        }

        public boolean c(int i) {
            if (this.c == null) {
                return i <= this.b;
            }
            int iM = z5.t0.M(i);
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
            com.google.common.collect.p0<Integer> p0Var = this.c;
            return i + (p0Var == null ? 0 : p0Var.hashCode());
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
