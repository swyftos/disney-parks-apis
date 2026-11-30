package com.snap.camerakit.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes31.dex */
public final class v6 implements pq2 {
    public final /* synthetic */ em0 a;

    public v6(em0 em0Var) {
        this.a = em0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) throws IOException {
        q40 q40VarS;
        Object next;
        Object next2;
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        Map map = (Map) y56Var.a;
        ur0 ur0Var = (ur0) y56Var.b;
        Object obj2 = map.get("CAMERA_KIT_LEGAL_PROMPT");
        Object obj3 = null;
        byte[] bArr = obj2 instanceof byte[] ? (byte[]) obj2 : null;
        if (bArr != null) {
            try {
                q40VarS = q40.s(bArr);
            } catch (hr1 e) {
                fu0.a.d("DefaultLegalProcessor", e, "Failed to parse LegalPrompt from bytes: " + bArr, new Object[0]);
                q40VarS = null;
            }
        } else {
            q40VarS = null;
        }
        if (q40VarS == null || q40VarS.u()) {
            return qi1.a;
        }
        b75 b75VarV = q40VarS.v();
        Set<i9> setR = b75VarV != null ? wy4.r(b75VarV) : bu5.d(pw0.a, pw0.b, pw0.c);
        Iterator it = setR.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((i9) next).y() != r.TERMS_OF_SERVICE);
        i9 i9Var = (i9) next;
        if (i9Var == null) {
            i9Var = pw0.a;
            setR = bu5.e(setR, i9Var);
        }
        Iterator it2 = setR.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((i9) next2).y() != r.PRIVACY_POLICY);
        i9 i9Var2 = (i9) next2;
        if (i9Var2 == null) {
            i9Var2 = pw0.b;
            setR = bu5.e(setR, i9Var2);
        }
        for (Object obj4 : setR) {
            if (((i9) obj4).y() == r.LEARN_MORE) {
                obj3 = obj4;
                break;
            }
        }
        i9 i9Var3 = (i9) obj3;
        if (i9Var3 == null) {
            i9Var3 = pw0.c;
            setR = bu5.e(setR, i9Var3);
        }
        Boolean bool = (Boolean) ur0Var.c(Boolean.FALSE);
        String string = !bool.booleanValue() ? this.a.d.getString(wl0.p.camera_kit_legal_prompt, i9Var2.A(), i9Var.A(), i9Var3.A()) : this.a.d.getString(wl0.p.camera_kit_legal_prompt_variant_g);
        vc0.i(string, "if (!childrenProtectionA…iant_g)\n                }");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bool.booleanValue()) {
            byte[] bytes = string.getBytes(hn0.a);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
            byteArrayOutputStream.write(bytes);
        }
        for (i9 i9Var4 : setR) {
            String strA = i9Var4.A();
            if (strA != null) {
                byte[] bytes2 = strA.getBytes(hn0.a);
                vc0.i(bytes2, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
            }
            String strZ = i9Var4.z();
            if (strZ != null) {
                byte[] bytes3 = strZ.getBytes(hn0.a);
                vc0.i(bytes3, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes3);
            }
            nk4 nk4VarX = i9Var4.x();
            if (nk4VarX != null) {
                byteArrayOutputStream.write(nk4VarX.e());
            }
        }
        int i = un3.a;
        tb4 tb4Var = tb4.b;
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        tb4Var.getClass();
        int length = byteArray.length;
        gt0.d(0, length, byteArray.length);
        if (!(length >= 0)) {
            throw new IllegalArgumentException(yv3.a("expectedInputSize must be >= 0 but was %s", Integer.valueOf(length)));
        }
        String string2 = ((n14) tb4Var.a()).a(byteArray, 0, length).a().toString();
        vc0.i(string2, "murmur3_128()\n          …              .toString()");
        return new fo(new com.snap.camerakit.c.a.a(string2, string));
    }
}
