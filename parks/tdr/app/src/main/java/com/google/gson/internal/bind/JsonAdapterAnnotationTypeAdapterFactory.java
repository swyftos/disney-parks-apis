package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import p047q6.e;
import p047q6.j;
import p047q6.q;
import p047q6.v;
import p047q6.w;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements w {
    private final p053s6.c a;

    public JsonAdapterAnnotationTypeAdapterFactory(p053s6.c cVar) {
        this.a = cVar;
    }

    v<?> a(p053s6.c cVar, e eVar, TypeToken<?> typeToken, p050r6.b bVar) {
        v<?> treeTypeAdapter;
        Object objA = cVar.a(TypeToken.get((Class) bVar.value())).a();
        if (objA instanceof v) {
            treeTypeAdapter = (v) objA;
        } else if (objA instanceof w) {
            treeTypeAdapter = ((w) objA).b(eVar, typeToken);
        } else {
            boolean z = objA instanceof q;
            if (!z && !(objA instanceof j)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter(z ? (q) objA : null, objA instanceof j ? (j) objA : null, eVar, typeToken, null);
        }
        return (treeTypeAdapter == null || !bVar.nullSafe()) ? treeTypeAdapter : treeTypeAdapter.a();
    }

    @Override // p047q6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        p050r6.b bVar = (p050r6.b) typeToken.getRawType().getAnnotation(p050r6.b.class);
        if (bVar == null) {
            return null;
        }
        return (v<T>) a(this.a, eVar, typeToken, bVar);
    }
}
