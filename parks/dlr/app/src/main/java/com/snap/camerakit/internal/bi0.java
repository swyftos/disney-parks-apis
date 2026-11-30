package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bi0 extends xi4 {
    @Override // com.snap.camerakit.internal.xi4
    public final wv3 a(ab3 ab3Var) {
        return wv3.d;
    }

    public final String toString() {
        String simpleName = bi0.class.getSimpleName();
        StringBuilder sb = new StringBuilder(32);
        sb.append(simpleName);
        sb.append('{');
        en0 en0Var = null;
        String str = Utils.Str.EMPTY_STRING;
        while (en0Var != null) {
            Object obj = en0Var.b;
            sb.append(str);
            String str2 = en0Var.a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            en0Var = en0Var.c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
