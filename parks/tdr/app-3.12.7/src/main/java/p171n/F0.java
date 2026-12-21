package p171n;

import java.util.HashMap;
import java.util.Map;
import p261u.O;
import p300x.N;
import p300x.k0;

/* JADX INFO: compiled from: Camera2EncoderProfilesProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class F0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f48096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Object> f48099d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k0 f48100e;

    public F0(String str, k0 k0Var) {
        boolean z10;
        int i10;
        this.f48097b = str;
        try {
            i10 = Integer.parseInt(str);
            z10 = true;
        } catch (NumberFormatException unused) {
            O.l("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
            z10 = false;
            i10 = -1;
        }
        this.f48096a = z10;
        this.f48098c = i10;
        this.f48100e = k0Var;
    }
}
