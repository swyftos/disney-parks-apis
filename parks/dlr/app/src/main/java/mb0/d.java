package mb0;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kb0.f;
import kb0.g;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class d implements lb0.b<d> {
    private static final kb0.d<Object> e = new kb0.d() { // from class: mb0.a
        @Override // kb0.d
        public final void encode(Object obj, Object obj2) {
            d.b(obj, (kb0.e) obj2);
        }
    };
    private static final f<String> f = new f() { // from class: mb0.b
        @Override // kb0.f
        public final void encode(Object obj, Object obj2) throws IOException {
            ((g) obj2).add((String) obj);
        }
    };
    private static final f<Boolean> g = new f() { // from class: mb0.c
        @Override // kb0.f
        public final void encode(Object obj, Object obj2) throws IOException {
            ((g) obj2).add(((Boolean) obj).booleanValue());
        }
    };
    private static final b h = new b(null);
    private final Map<Class<?>, kb0.d<?>> a = new HashMap();
    private final Map<Class<?>, f<?>> b = new HashMap();
    private kb0.d<Object> c = e;
    private boolean d = false;

    class a implements kb0.a {
        a() {
        }

        @Override // kb0.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.a, d.this.b, d.this.c, d.this.d);
            eVar.c(obj, false);
            eVar.k();
        }

        @Override // kb0.a
        public String encode(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    private static final class b implements f<Date> {
        private static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // kb0.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(Date date, g gVar) throws IOException {
            gVar.add(a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        l(String.class, f);
        l(Boolean.class, g);
        l(Date.class, h);
    }

    public static /* synthetic */ void b(Object obj, kb0.e eVar) {
        throw new kb0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public kb0.a h() {
        return new a();
    }

    public d i(lb0.a aVar) {
        aVar.configure(this);
        return this;
    }

    public d j(boolean z) {
        this.d = z;
        return this;
    }

    @Override // lb0.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public <T> d registerEncoder(Class<T> cls, kb0.d<? super T> dVar) {
        this.a.put(cls, dVar);
        this.b.remove(cls);
        return this;
    }

    public <T> d l(Class<T> cls, f<? super T> fVar) {
        this.b.put(cls, fVar);
        this.a.remove(cls);
        return this;
    }
}
