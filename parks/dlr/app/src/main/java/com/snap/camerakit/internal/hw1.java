package com.snap.camerakit.internal;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hw1 {
    public static final n71 c = new n71(String.valueOf(','));
    public static final hw1 d = new hw1(k22.a, false, new hw1(new hs1(), true, new hw1()));
    public final Map a;
    public final byte[] b;

    public hw1(ic2 ic2Var, boolean z, hw1 hw1Var) {
        String strA = ic2Var.a();
        if (strA.contains(",")) {
            throw new IllegalArgumentException("Comma is currently not allowed in message encoding");
        }
        int size = hw1Var.a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(hw1Var.a.containsKey(ic2Var.a()) ? size : size + 1);
        for (im1 im1Var : hw1Var.a.values()) {
            String strA2 = im1Var.a.a();
            if (!strA2.equals(strA)) {
                linkedHashMap.put(strA2, new im1(im1Var.a, im1Var.b));
            }
        }
        linkedHashMap.put(strA, new im1(ic2Var, z));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.a = mapUnmodifiableMap;
        n71 n71Var = c;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((im1) entry.getValue()).b) {
                hashSet.add((String) entry.getKey());
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        n71Var.getClass();
        Iterator it = setUnmodifiableSet.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) n71Var.a);
                    Object next2 = it.next();
                    next2.getClass();
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            this.b = sb.toString().getBytes(Charset.forName("US-ASCII"));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public hw1() {
        this.a = new LinkedHashMap(0);
        this.b = new byte[0];
    }
}
