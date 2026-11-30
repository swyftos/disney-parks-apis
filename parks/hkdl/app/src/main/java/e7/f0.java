package e7;

import com.google.common.collect.b2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f0 {
    private static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public static /* synthetic */ boolean b(s7.k kVar) {
        return kVar.b.equals("com.apple.iTunes") && kVar.c.equals("iTunSMPB");
    }

    private boolean d(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) z5.t0.i(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) z5.t0.i(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean c() {
        return (this.a == -1 || this.b == -1) ? false : true;
    }

    public boolean e(x5.u uVar) {
        b2 b2VarH = uVar.i(s7.e.class, new com.google.common.base.q() { // from class: e7.d0
            public final boolean apply(Object obj) {
                return ((s7.e) obj).c.equals("iTunSMPB");
            }
        }).h();
        while (b2VarH.hasNext()) {
            if (d(((s7.e) b2VarH.next()).d)) {
                return true;
            }
        }
        b2 b2VarH2 = uVar.i(s7.k.class, new com.google.common.base.q() { // from class: e7.e0
            public final boolean apply(Object obj) {
                return f0.b((s7.k) obj);
            }
        }).h();
        while (b2VarH2.hasNext()) {
            if (d(((s7.k) b2VarH2.next()).d)) {
                return true;
            }
        }
        return false;
    }
}
