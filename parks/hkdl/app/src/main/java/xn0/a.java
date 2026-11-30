package xn0;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    private static final SortedMap<String, Charset> a;

    @Deprecated
    public static final Charset b;

    @Deprecated
    public static final Charset c;

    @Deprecated
    public static final Charset d;

    @Deprecated
    public static final Charset e;

    @Deprecated
    public static final Charset f;

    @Deprecated
    public static final Charset g;

    static {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Charset charset = StandardCharsets.ISO_8859_1;
        treeMap.put(charset.name(), charset);
        Charset charset2 = StandardCharsets.US_ASCII;
        treeMap.put(charset2.name(), charset2);
        Charset charset3 = StandardCharsets.UTF_16;
        treeMap.put(charset3.name(), charset3);
        Charset charset4 = StandardCharsets.UTF_16BE;
        treeMap.put(charset4.name(), charset4);
        Charset charset5 = StandardCharsets.UTF_16LE;
        treeMap.put(charset5.name(), charset5);
        Charset charset6 = StandardCharsets.UTF_8;
        treeMap.put(charset6.name(), charset6);
        a = Collections.unmodifiableSortedMap(treeMap);
        b = charset;
        c = charset2;
        d = charset3;
        e = charset4;
        f = charset5;
        g = charset6;
    }

    public static Charset a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
