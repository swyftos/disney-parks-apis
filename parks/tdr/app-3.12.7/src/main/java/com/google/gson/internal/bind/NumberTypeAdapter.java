package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import p165m6.e;
import p165m6.t;
import p165m6.u;
import p165m6.v;
import p165m6.w;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class NumberTypeAdapter extends v<Number> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w f32144b = f(t.f47892b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f32145a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32147a;

        static {
            int[] iArr = new int[p229r6.b.values().length];
            f32147a = iArr;
            try {
                iArr[p229r6.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32147a[p229r6.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32147a[p229r6.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private NumberTypeAdapter(u uVar) {
        this.f32145a = uVar;
    }

    public static w e(u uVar) {
        return uVar == t.f47892b ? f32144b : f(uVar);
    }

    private static w f(u uVar) {
        return new w() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // p165m6.w
            public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(p229r6.a aVar) throws IOException {
        p229r6.b bVarN0 = aVar.N0();
        int i10 = a.f32147a[bVarN0.ordinal()];
        if (i10 == 1) {
            aVar.G0();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f32145a.a(aVar);
        }
        throw new JsonSyntaxException("Expecting number, got: " + bVarN0 + "; at path " + aVar.getPath());
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(p229r6.c cVar, Number number) throws IOException {
        cVar.V0(number);
    }
}
