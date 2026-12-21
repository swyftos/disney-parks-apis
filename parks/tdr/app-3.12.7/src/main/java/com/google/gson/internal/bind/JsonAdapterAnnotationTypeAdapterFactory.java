package com.google.gson.internal.bind;

import com.google.gson.reflect.TypeToken;
import p165m6.e;
import p165m6.j;
import p165m6.q;
import p165m6.v;
import p165m6.w;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p190o6.c f32137a;

    public JsonAdapterAnnotationTypeAdapterFactory(p190o6.c cVar) {
        this.f32137a = cVar;
    }

    v<?> a(p190o6.c cVar, e eVar, TypeToken<?> typeToken, p177n6.b bVar) {
        v<?> treeTypeAdapter;
        Object objA = cVar.a(TypeToken.get((Class) bVar.value())).a();
        if (objA instanceof v) {
            treeTypeAdapter = (v) objA;
        } else if (objA instanceof w) {
            treeTypeAdapter = ((w) objA).b(eVar, typeToken);
        } else {
            boolean z10 = objA instanceof q;
            if (!z10 && !(objA instanceof j)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            treeTypeAdapter = new TreeTypeAdapter(z10 ? (q) objA : null, objA instanceof j ? (j) objA : null, eVar, typeToken, null);
        }
        return (treeTypeAdapter == null || !bVar.nullSafe()) ? treeTypeAdapter : treeTypeAdapter.a();
    }

    @Override // p165m6.w
    public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
        p177n6.b bVar = (p177n6.b) typeToken.getRawType().getAnnotation(p177n6.b.class);
        if (bVar == null) {
            return null;
        }
        return (v<T>) a(this.f32137a, eVar, typeToken, bVar);
    }
}
