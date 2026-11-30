package dd;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class i {
    private final a a;
    private final String b;
    private String c;
    private i d;

    private enum a {
        FUNCTION,
        VARIABLE
    }

    i(String str) {
        Matcher matcher = Pattern.compile("\\(([^)]+)\\)").matcher(str);
        this.b = str;
        if (!matcher.find()) {
            this.a = a.VARIABLE;
            return;
        }
        this.d = new i(matcher.group(1));
        this.c = str.substring(0, matcher.start());
        this.a = a.FUNCTION;
    }

    protected Object a(x xVar, a0 a0Var) {
        return this.a == a.FUNCTION ? a0Var.a(this.c, this.d.a(xVar, a0Var)) : xVar.get(this.b);
    }
}
