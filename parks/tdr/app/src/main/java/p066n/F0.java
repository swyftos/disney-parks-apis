package p066n;

import java.util.HashMap;
import java.util.Map;
import p098u.O;
import p112x.N;
import p112x.k0;

/* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class F0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f18349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Object> f18351d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k0 f18352e;

    public F0(String str, k0 k0Var) {
        boolean z4;
        int i5;
        this.f18349b = str;
        try {
            i5 = Integer.parseInt(str);
            z4 = true;
        } catch (NumberFormatException unused) {
            O.l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z4 = false;
            i5 = -1;
        }
        this.f18348a = z4;
        this.f18350c = i5;
        this.f18352e = k0Var;
    }
}
