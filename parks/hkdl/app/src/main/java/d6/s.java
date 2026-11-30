package d6;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class s extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f11998g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f11999h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f12000i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private s(String str, long j6, long j7, long j8, File file) {
        super(str, j6, j7, j8, file);
    }

    public static s f(File file, long j6, long j7, l lVar) {
        String strI;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = m(file, lVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f12000i.matcher(name);
        if (!matcher.matches() || (strI = lVar.i(Integer.parseInt((String) com.google.common.base.p.s(matcher.group(1))))) == null) {
            return null;
        }
        if (j6 == -1) {
            j6 = file2.length();
        }
        long j8 = j6;
        if (j8 == 0) {
            return null;
        }
        return new s(strI, Long.parseLong((String) com.google.common.base.p.s(matcher.group(2))), j8, j7 == -9223372036854775807L ? Long.parseLong((String) com.google.common.base.p.s(matcher.group(3))) : j7, file2);
    }

    public static s g(File file, long j6, l lVar) {
        return f(file, j6, -9223372036854775807L, lVar);
    }

    public static s h(String str, long j6, long j7) {
        return new s(str, j6, j7, -9223372036854775807L, null);
    }

    public static s j(String str, long j6) {
        return new s(str, j6, -1L, -9223372036854775807L, null);
    }

    public static File l(File file, int i6, long j6, long j7) {
        return new File(file, i6 + "." + j6 + "." + j7 + ".v3.exo");
    }

    private static File m(File file, l lVar) {
        String strE1;
        String name = file.getName();
        Matcher matcher = f11999h.matcher(name);
        if (matcher.matches()) {
            strE1 = t0.E1((String) com.google.common.base.p.s(matcher.group(1)));
        } else {
            matcher = f11998g.matcher(name);
            strE1 = matcher.matches() ? (String) com.google.common.base.p.s(matcher.group(1)) : null;
        }
        if (strE1 == null) {
            return null;
        }
        File fileL = l((File) com.google.common.base.p.s(file.getParentFile()), lVar.e(strE1), Long.parseLong((String) com.google.common.base.p.s(matcher.group(2))), Long.parseLong((String) com.google.common.base.p.s(matcher.group(3))));
        if (file.renameTo(fileL)) {
            return fileL;
        }
        return null;
    }

    public s e(File file, long j6) {
        com.google.common.base.p.y(this.f11940d);
        return new s(this.f11937a, this.f11938b, this.f11939c, j6, file);
    }
}
