package Y5;

import W5.f;
import com.google.firebase.encoders.EncodingException;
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

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class d implements X5.b<d> {
    private static final W5.c<Object> e = new W5.c() { // from class: Y5.a
        @Override // W5.c
        public final void a(Object obj, Object obj2) {
            d.c(obj, (W5.d) obj2);
        }
    };
    private static final W5.e<String> f = new W5.e() { // from class: Y5.b
        @Override // W5.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((f) obj2).b((String) obj);
        }
    };
    private static final W5.e<Boolean> g = new W5.e() { // from class: Y5.c
        @Override // W5.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((f) obj2).f(((Boolean) obj).booleanValue());
        }
    };
    private static final b h = new b(null);
    private final Map<Class<?>, W5.c<?>> a = new HashMap();
    private final Map<Class<?>, W5.e<?>> b = new HashMap();
    private W5.c<Object> c = e;
    private boolean d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements W5.a {
        a() {
        }

        @Override // W5.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.a, d.this.b, d.this.c, d.this.d);
            eVar.i(obj, false);
            eVar.r();
        }

        @Override // W5.a
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    private static final class b implements W5.e<Date> {
        private static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // W5.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, f fVar) throws IOException {
            fVar.b(a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    public static /* synthetic */ void c(Object obj, W5.d dVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public W5.a i() {
        return new a();
    }

    public d j(X5.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // X5.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public <T> d a(Class<T> cls, W5.c<? super T> cVar) {
        this.a.put(cls, cVar);
        this.b.remove(cls);
        return this;
    }

    public <T> d m(Class<T> cls, W5.e<? super T> eVar) {
        this.b.put(cls, eVar);
        this.a.remove(cls);
        return this;
    }
}
