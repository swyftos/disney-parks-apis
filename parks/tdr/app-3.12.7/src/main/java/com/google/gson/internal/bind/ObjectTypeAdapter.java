package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p165m6.e;
import p165m6.t;
import p165m6.u;
import p165m6.v;
import p165m6.w;
import p190o6.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class ObjectTypeAdapter extends v<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w f32148c = f(t.f47891a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f32149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f32150b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32152a;

        static {
            int[] iArr = new int[p229r6.b.values().length];
            f32152a = iArr;
            try {
                iArr[p229r6.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32152a[p229r6.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32152a[p229r6.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32152a[p229r6.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32152a[p229r6.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32152a[p229r6.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static w e(u uVar) {
        return uVar == t.f47891a ? f32148c : f(uVar);
    }

    private static w f(final u uVar) {
        return new w() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // p165m6.w
            public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == Object.class) {
                    return new ObjectTypeAdapter(eVar, uVar);
                }
                return null;
            }
        };
    }

    private Object g(p229r6.a aVar, p229r6.b bVar) throws IOException {
        int i10 = a.f32152a[bVar.ordinal()];
        if (i10 == 3) {
            return aVar.L0();
        }
        if (i10 == 4) {
            return this.f32150b.a(aVar);
        }
        if (i10 == 5) {
            return Boolean.valueOf(aVar.X());
        }
        if (i10 == 6) {
            aVar.G0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + bVar);
    }

    private Object h(p229r6.a aVar, p229r6.b bVar) throws IOException {
        int i10 = a.f32152a[bVar.ordinal()];
        if (i10 == 1) {
            aVar.a();
            return new ArrayList();
        }
        if (i10 != 2) {
            return null;
        }
        aVar.c();
        return new g();
    }

    @Override // p165m6.v
    public Object b(p229r6.a aVar) throws IOException {
        p229r6.b bVarN0 = aVar.N0();
        Object objH = h(aVar, bVarN0);
        if (objH == null) {
            return g(aVar, bVarN0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.S()) {
                String strT0 = objH instanceof Map ? aVar.t0() : null;
                p229r6.b bVarN1 = aVar.N0();
                Object objH2 = h(aVar, bVarN1);
                boolean z10 = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(aVar, bVarN1);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strT0, objH2);
                }
                if (z10) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    aVar.D();
                } else {
                    aVar.H();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // p165m6.v
    public void d(p229r6.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.W();
            return;
        }
        v vVarM = this.f32149a.m(obj.getClass());
        if (!(vVarM instanceof ObjectTypeAdapter)) {
            vVarM.d(cVar, obj);
        } else {
            cVar.i();
            cVar.H();
        }
    }

    private ObjectTypeAdapter(e eVar, u uVar) {
        this.f32149a = eVar;
        this.f32150b = uVar;
    }
}
