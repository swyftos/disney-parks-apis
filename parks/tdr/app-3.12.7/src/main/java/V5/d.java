package V5;

import T5.f;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class d implements U5.b<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final T5.c<Object> f11950e = new T5.c() { // from class: V5.a
        @Override // T5.c
        public final void a(Object obj, Object obj2) {
            d.c(obj, (T5.d) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final T5.e<String> f11951f = new T5.e() { // from class: V5.b
        @Override // T5.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((f) obj2).a((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final T5.e<Boolean> f11952g = new T5.e() { // from class: V5.c
        @Override // T5.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((f) obj2).f(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f11953h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, T5.c<?>> f11954a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, T5.e<?>> f11955b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T5.c<Object> f11956c = f11950e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11957d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements T5.a {
        a() {
        }

        @Override // T5.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.f11954a, d.this.f11955b, d.this.f11956c, d.this.f11957d);
            eVar.i(obj, false);
            eVar.r();
        }

        @Override // T5.a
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
    private static final class b implements T5.e<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f11959a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f11959a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // T5.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, f fVar) throws IOException {
            fVar.a(f11959a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f11951f);
        m(Boolean.class, f11952g);
        m(Date.class, f11953h);
    }

    public static /* synthetic */ void c(Object obj, T5.d dVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public T5.a i() {
        return new a();
    }

    public d j(U5.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z10) {
        this.f11957d = z10;
        return this;
    }

    @Override // U5.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public <T> d a(Class<T> cls, T5.c<? super T> cVar) {
        this.f11954a.put(cls, cVar);
        this.f11955b.remove(cls);
        return this;
    }

    public <T> d m(Class<T> cls, T5.e<? super T> eVar) {
        this.f11955b.put(cls, eVar);
        this.f11954a.remove(cls);
        return this;
    }
}
