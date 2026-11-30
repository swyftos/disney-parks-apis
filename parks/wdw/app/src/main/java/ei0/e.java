package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.s;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements y {
    private final di0.c a;

    public e(di0.c cVar) {
        this.a = cVar;
    }

    @Override // com.newrelic.com.google.gson.y
    public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
        ci0.b bVar = (ci0.b) typeToken.getRawType().getAnnotation(ci0.b.class);
        if (bVar == null) {
            return null;
        }
        return (x<T>) b(this.a, eVar, typeToken, bVar);
    }

    x<?> b(di0.c cVar, com.newrelic.com.google.gson.e eVar, TypeToken<?> typeToken, ci0.b bVar) {
        x<?> lVar;
        Object objConstruct = cVar.a(TypeToken.get((Class) bVar.value())).construct();
        if (objConstruct instanceof x) {
            lVar = (x) objConstruct;
        } else if (objConstruct instanceof y) {
            lVar = ((y) objConstruct).a(eVar, typeToken);
        } else {
            boolean z = objConstruct instanceof s;
            if (!z && !(objConstruct instanceof com.newrelic.com.google.gson.j)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objConstruct.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            lVar = new l(z ? (s) objConstruct : null, objConstruct instanceof com.newrelic.com.google.gson.j ? (com.newrelic.com.google.gson.j) objConstruct : null, eVar, typeToken, null);
        }
        return (lVar == null || !bVar.nullSafe()) ? lVar : lVar.a();
    }
}
