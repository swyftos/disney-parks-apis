package j7;

import com.google.common.collect.d3;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f0 {
    private static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public static /* synthetic */ boolean b(x7.k kVar) {
        return kVar.b.equals("com.apple.iTunes") && kVar.c.equals("iTunSMPB");
    }

    private boolean d(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) h6.q0.i(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) h6.q0.i(matcher.group(2)), 16);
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

    public boolean e(e6.u uVar) {
        d3 d3VarJ = uVar.i(x7.e.class, new com.google.common.base.t() { // from class: j7.d0
            public final boolean apply(Object obj) {
                return ((x7.e) obj).c.equals("iTunSMPB");
            }
        }).j();
        while (d3VarJ.hasNext()) {
            if (d(((x7.e) d3VarJ.next()).d)) {
                return true;
            }
        }
        d3 d3VarJ2 = uVar.i(x7.k.class, new com.google.common.base.t() { // from class: j7.e0
            public final boolean apply(Object obj) {
                return f0.b((x7.k) obj);
            }
        }).j();
        while (d3VarJ2.hasNext()) {
            if (d(((x7.k) d3VarJ2.next()).d)) {
                return true;
            }
        }
        return false;
    }
}
