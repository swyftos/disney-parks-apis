package com.snap.camerakit.internal;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d35 implements qk {
    public final Resources a;
    public final zb3 b;
    public final LinkedHashMap c;

    public d35(Context context, zb3 zb3Var) {
        Resources resources = context.getResources();
        vc0.i(resources, "context.resources");
        this.a = resources;
        this.b = zb3Var;
        this.c = new LinkedHashMap();
    }

    public final synchronized ma a(int i, String... strArr) {
        Object obj;
        try {
            LinkedHashMap linkedHashMap = this.c;
            Integer numValueOf = Integer.valueOf(i);
            int length = strArr.length;
            if (length > 429496729) {
                length = 429496729;
            }
            StringBuilder sb = new StringBuilder((length * 5) + 2);
            so2.a(strArr, sb, new ArrayList());
            String string = sb.toString();
            vc0.i(string, "StringBuilder(capacity).…builderAction).toString()");
            y56 y56Var = new y56(numValueOf, string);
            obj = linkedHashMap.get(y56Var);
            if (obj == null) {
                String strB = b(i);
                if (strArr.length != 0) {
                    StringBuilder sb2 = new StringBuilder(strB);
                    int iD = rn.d(strB, "#version", 0, false, 6);
                    if (iD == -1) {
                        throw new q72("Missing #version in shader code");
                    }
                    int iD2 = rn.d(strB, "\n", iD, false, 4) + 1;
                    for (String str : strArr) {
                        if (str.length() > 0) {
                            sb2.insert(iD2, "#define " + str + '\n');
                        }
                    }
                    strB = sb2.toString();
                    vc0.i(strB, "shaderCodeBuilder.toString()");
                }
                zb3 zb3Var = this.b;
                vc0.j(zb3Var, "gles20Wrapper");
                ma maVar = new ma(zb3Var, 35632, strB);
                fu0.a.a("DefaultShaderCache", "Created fragment shader %s for resourceId = %d", maVar, Integer.valueOf(i));
                linkedHashMap.put(y56Var, maVar);
                obj = maVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ma) obj;
    }

    public final String b(int i) throws IllegalAccessException, q72, InvocationTargetException {
        try {
            InputStream inputStreamOpenRawResource = this.a.openRawResource(i);
            try {
                vc0.i(inputStreamOpenRawResource, "it");
                byte[] bArrB = o41.b(inputStreamOpenRawResource);
                Charset charset = ox0.b;
                vc0.i(charset, "UTF_8");
                String str = new String(bArrB, charset);
                wd0.a(inputStreamOpenRawResource, null);
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wd0.a(inputStreamOpenRawResource, th);
                    throw th2;
                }
            }
        } catch (Resources.NotFoundException e) {
            throw new q72(ue5.a(i, "Unable to find resource: "), e);
        } catch (IOException e2) {
            throw new q72(ue5.a(i, "Unable to read resource: "), e2);
        }
    }
}
