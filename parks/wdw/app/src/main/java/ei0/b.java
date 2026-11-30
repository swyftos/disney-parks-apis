package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements y {
    private final di0.c a;

    private static final class a<E> extends x<Collection<E>> {
        private final x<E> a;
        private final di0.i<? extends Collection<E>> b;

        public a(com.newrelic.com.google.gson.e eVar, Type type, x<E> xVar, di0.i<? extends Collection<E>> iVar) {
            this.a = new m(eVar, xVar, type);
            this.b = iVar;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            Collection<E> collectionConstruct = this.b.construct();
            aVar.b();
            while (aVar.Q()) {
                collectionConstruct.add(this.a.b(aVar));
            }
            aVar.H();
            return collectionConstruct;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.b0();
                return;
            }
            cVar.q();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.d(cVar, it.next());
            }
            cVar.H();
        }
    }

    public b(di0.c cVar) {
        this.a = cVar;
    }

    @Override // com.newrelic.com.google.gson.y
    public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        Class<? super T> rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeH = di0.b.h(type, rawType);
        return new a(eVar, typeH, eVar.l(TypeToken.get(typeH)), this.a.a(typeToken));
    }
}
