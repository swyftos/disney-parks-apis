package ed0;

import dd0.l;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class b implements a {
    private final c a = new c(100);

    private b() {
    }

    public static a b() {
        return new b();
    }

    private static boolean c(CharSequence charSequence, Pattern pattern, boolean z) {
        Matcher matcher = pattern.matcher(charSequence);
        if (!matcher.lookingAt()) {
            return false;
        }
        if (matcher.matches()) {
            return true;
        }
        return z;
    }

    @Override // ed0.a
    public boolean a(CharSequence charSequence, l lVar, boolean z) {
        String strA = lVar.a();
        if (strA.length() == 0) {
            return false;
        }
        return c(charSequence, this.a.a(strA), z);
    }
}
