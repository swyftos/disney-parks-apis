package p042d1;

import J0.x;
import M0.G;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p224r1.e;
import p224r1.k;

/* JADX INFO: compiled from: GaplessInfoHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f32467c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32468a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32469b = -1;

    private boolean b(String str) {
        Matcher matcher = f32467c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) G.h(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) G.h(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f32468a = i10;
            this.f32469b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f32468a == -1 || this.f32469b == -1) ? false : true;
    }

    public boolean c(x xVar) {
        for (int i10 = 0; i10 < xVar.e(); i10++) {
            x.b bVarD = xVar.d(i10);
            if (bVarD instanceof e) {
                e eVar = (e) bVarD;
                if ("iTunSMPB".equals(eVar.f50961c) && b(eVar.f50962d)) {
                    return true;
                }
            } else if (bVarD instanceof k) {
                k kVar = (k) bVarD;
                if ("com.apple.iTunes".equals(kVar.f50974b) && "iTunSMPB".equals(kVar.f50975c) && b(kVar.f50976d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
