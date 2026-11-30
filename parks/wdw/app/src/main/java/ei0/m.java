package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.x;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
final class m<T> extends x<T> {
    private final com.newrelic.com.google.gson.e a;
    private final x<T> b;
    private final Type c;

    m(com.newrelic.com.google.gson.e eVar, x<T> xVar, Type type) {
        this.a = eVar;
        this.b = xVar;
        this.c = type;
    }

    private Type e(Type type, Object obj) {
        return (obj == null || !(type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) ? type : obj.getClass();
    }

    @Override // com.newrelic.com.google.gson.x
    public T b(ii0.a aVar) throws IOException {
        return this.b.b(aVar);
    }

    @Override // com.newrelic.com.google.gson.x
    public void d(ii0.c cVar, T t) throws IOException {
        x<T> xVarL = this.b;
        Type typeE = e(this.c, t);
        if (typeE != this.c) {
            xVarL = this.a.l(TypeToken.get(typeE));
            if (xVarL instanceof k.b) {
                x<T> xVar = this.b;
                if (!(xVar instanceof k.b)) {
                    xVarL = xVar;
                }
            }
        }
        xVarL.d(cVar, t);
    }
}
