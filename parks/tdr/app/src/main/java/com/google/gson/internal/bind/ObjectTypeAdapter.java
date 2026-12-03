package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p047q6.e;
import p047q6.t;
import p047q6.u;
import p047q6.v;
import p047q6.w;
import p053s6.g;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class ObjectTypeAdapter extends v<Object> {
    private static final w c = f(t.a);
    private final e a;
    private final u b;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p064v6.b.values().length];
            a = iArr;
            try {
                iArr[p064v6.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p064v6.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[p064v6.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[p064v6.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[p064v6.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[p064v6.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static w e(u uVar) {
        return uVar == t.a ? c : f(uVar);
    }

    private static w f(final u uVar) {
        return new w() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // p047q6.w
            public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == Object.class) {
                    return new ObjectTypeAdapter(eVar, uVar);
                }
                return null;
            }
        };
    }

    private Object g(p064v6.a aVar, p064v6.b bVar) throws IOException {
        int i = a.a[bVar.ordinal()];
        if (i == 3) {
            return aVar.L0();
        }
        if (i == 4) {
            return this.b.a(aVar);
        }
        if (i == 5) {
            return Boolean.valueOf(aVar.Z());
        }
        if (i == 6) {
            aVar.F0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + bVar);
    }

    private Object h(p064v6.a aVar, p064v6.b bVar) throws IOException {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            aVar.a();
            return new ArrayList();
        }
        if (i != 2) {
            return null;
        }
        aVar.c();
        return new g();
    }

    @Override // p047q6.v
    public Object b(p064v6.a aVar) throws IOException {
        p064v6.b bVarU0 = aVar.U0();
        Object objH = h(aVar, bVarU0);
        if (objH == null) {
            return g(aVar, bVarU0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.R()) {
                String strW0 = objH instanceof Map ? aVar.w0() : null;
                p064v6.b bVarU1 = aVar.U0();
                Object objH2 = h(aVar, bVarU1);
                boolean z = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(aVar, bVarU1);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strW0, objH2);
                }
                if (z) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    aVar.E();
                } else {
                    aVar.G();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // p047q6.v
    public void d(p064v6.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.Y();
            return;
        }
        v vVarL = this.a.l(obj.getClass());
        if (!(vVarL instanceof ObjectTypeAdapter)) {
            vVarL.d(cVar, obj);
        } else {
            cVar.i();
            cVar.G();
        }
    }

    private ObjectTypeAdapter(e eVar, u uVar) {
        this.a = eVar;
        this.b = uVar;
    }
}
