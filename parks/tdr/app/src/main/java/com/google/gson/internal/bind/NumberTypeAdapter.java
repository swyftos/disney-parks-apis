package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import p047q6.e;
import p047q6.t;
import p047q6.u;
import p047q6.v;
import p047q6.w;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class NumberTypeAdapter extends v<Number> {
    private static final w b = f(t.b);
    private final u a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p064v6.b.values().length];
            a = iArr;
            try {
                iArr[p064v6.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p064v6.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[p064v6.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private NumberTypeAdapter(u uVar) {
        this.a = uVar;
    }

    public static w e(u uVar) {
        return uVar == t.b ? b : f(uVar);
    }

    private static w f(u uVar) {
        return new w() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // p047q6.w
            public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(p064v6.a aVar) throws IOException {
        p064v6.b bVarU0 = aVar.U0();
        int i = a.a[bVarU0.ordinal()];
        if (i == 1) {
            aVar.F0();
            return null;
        }
        if (i == 2 || i == 3) {
            return this.a.a(aVar);
        }
        throw new JsonSyntaxException("Expecting number, got: " + bVarU0 + "; at path " + aVar.getPath());
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(p064v6.c cVar, Number number) throws IOException {
        cVar.V0(number);
    }
}
