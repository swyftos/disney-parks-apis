package com.baidu.mapauto.auth.org.spongycastle.util;

import java.security.AccessControlException;
import java.security.AccessController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public static final ThreadLocal a = new ThreadLocal();

    public static boolean a() {
        try {
            String str = (String) AccessController.doPrivileged(new b());
            if (str == null) {
                return false;
            }
            int i = d.a;
            char[] charArray = str.toCharArray();
            boolean z = false;
            for (int i2 = 0; i2 != charArray.length; i2++) {
                char c = charArray[i2];
                if ('A' <= c && 'Z' >= c) {
                    charArray[i2] = (char) (c + ' ');
                    z = true;
                }
            }
            if (z) {
                str = new String(charArray);
            }
            return "true".equals(str);
        } catch (AccessControlException unused) {
            return false;
        }
    }
}
