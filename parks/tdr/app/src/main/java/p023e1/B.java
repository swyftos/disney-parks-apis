package p023e1;

import K0.x;
import N0.G;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p091s1.e;
import p091s1.k;

/* JADX INFO: compiled from: GaplessInfoHolder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f16960c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16961a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16962b = -1;

    private boolean b(String str) {
        Matcher matcher = f16960c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i5 = Integer.parseInt((String) G.h(matcher.group(1)), 16);
            int i6 = Integer.parseInt((String) G.h(matcher.group(2)), 16);
            if (i5 <= 0 && i6 <= 0) {
                return false;
            }
            this.f16961a = i5;
            this.f16962b = i6;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f16961a == -1 || this.f16962b == -1) ? false : true;
    }

    public boolean c(x xVar) {
        for (int i5 = 0; i5 < xVar.e(); i5++) {
            x.b bVarD = xVar.d(i5);
            if (bVarD instanceof e) {
                e eVar = (e) bVarD;
                if ("iTunSMPB".equals(eVar.f19772c) && b(eVar.f19773d)) {
                    return true;
                }
            } else if (bVarD instanceof k) {
                k kVar = (k) bVarD;
                if ("com.apple.iTunes".equals(kVar.f19785b) && "iTunSMPB".equals(kVar.f19786c) && b(kVar.f19787d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
