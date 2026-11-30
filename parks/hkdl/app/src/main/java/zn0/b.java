package zn0;

import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class b {
    private static final OpenOption[] a;
    private static final OpenOption[] b;
    public static final CopyOption[] c;
    public static final a[] d;
    public static final FileAttribute<?>[] e;
    public static final FileVisitOption[] f;
    public static final LinkOption[] g;

    @Deprecated
    public static final LinkOption[] h;
    static final LinkOption i;
    public static final OpenOption[] j;
    public static final Path[] k;

    static {
        StandardOpenOption standardOpenOption = StandardOpenOption.CREATE;
        a = new OpenOption[]{standardOpenOption, StandardOpenOption.TRUNCATE_EXISTING};
        b = new OpenOption[]{standardOpenOption, StandardOpenOption.APPEND};
        c = new CopyOption[0];
        d = new a[0];
        e = new FileAttribute[0];
        f = new FileVisitOption[0];
        g = new LinkOption[0];
        h = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
        i = null;
        j = new OpenOption[0];
        k = new Path[0];
    }
}
