package ql0;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class k {
    private static final Pattern b = Pattern.compile("\\p{XDigit}+");
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> a = new ConcurrentHashMap<>();

    ConcurrentHashMap<String, ConcurrentHashMap<String, String>> a() {
        return this.a;
    }

    void b() {
        this.a.clear();
    }
}
