package uc0;

import com.disney.wdpro.commons.x;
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
import sc0.f;
import sc0.g;

/* JADX INFO: loaded from: classes35.dex */
public final class d implements tc0.b<d> {
    private static final sc0.d<Object> e = new sc0.d() { // from class: uc0.a
        @Override // sc0.d
        public final void encode(Object obj, Object obj2) {
            d.b(obj, (sc0.e) obj2);
        }
    };
    private static final f<String> f = new f() { // from class: uc0.b
        @Override // sc0.f
        public final void encode(Object obj, Object obj2) throws IOException {
            ((g) obj2).add((String) obj);
        }
    };
    private static final f<Boolean> g = new f() { // from class: uc0.c
        @Override // sc0.f
        public final void encode(Object obj, Object obj2) throws IOException {
            ((g) obj2).add(((Boolean) obj).booleanValue());
        }
    };
    private static final b h = new b(null);
    private final Map<Class<?>, sc0.d<?>> a = new HashMap();
    private final Map<Class<?>, f<?>> b = new HashMap();
    private sc0.d<Object> c = e;
    private boolean d = false;

    class a implements sc0.a {
        a() {
        }

        @Override // sc0.a
        public void a(Object obj, Writer writer) throws IOException {
            e eVar = new e(writer, d.this.a, d.this.b, d.this.c, d.this.d);
            eVar.c(obj, false);
            eVar.k();
        }

        @Override // sc0.a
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
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(x.SF_TIMESTAMP_MILLIS, Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // sc0.f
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

    public static /* synthetic */ void b(Object obj, sc0.e eVar) {
        throw new sc0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public sc0.a h() {
        return new a();
    }

    public d i(tc0.a aVar) {
        aVar.configure(this);
        return this;
    }

    public d j(boolean z) {
        this.d = z;
        return this;
    }

    @Override // tc0.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public <T> d registerEncoder(Class<T> cls, sc0.d<? super T> dVar) {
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
