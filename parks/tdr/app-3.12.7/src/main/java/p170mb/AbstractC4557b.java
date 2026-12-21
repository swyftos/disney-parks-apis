package p170mb;

import p104hb.a;
import p104hb.j;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p182nb.D;
import p182nb.G;
import p182nb.H;
import p182nb.L;
import p182nb.n;
import p182nb.w;
import p182nb.x;
import p195ob.c;
import p195ob.d;

/* JADX INFO: renamed from: mb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010 \u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0001!¨\u0006\""}, d2 = {"Lmb/b;", "", "Lmb/f;", "configuration", "Lob/c;", "serializersModule", "<init>", "(Lmb/f;Lob/c;)V", "T", "Lhb/j;", "serializer", "value", "", "b", "(Lhb/j;Ljava/lang/Object;)Ljava/lang/String;", "Lhb/a;", "deserializer", "string", "a", "(Lhb/a;Ljava/lang/String;)Ljava/lang/Object;", "Lmb/f;", "c", "()Lmb/f;", "Lob/c;", "d", "()Lob/c;", "Lnb/n;", "Lnb/n;", "e", "()Lnb/n;", "get_schemaCache$kotlinx_serialization_json$annotations", "()V", "_schemaCache", "Lmb/b$a;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4557b {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c serializersModule;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n _schemaCache;

    /* JADX INFO: renamed from: mb.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Json.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmb/b$a;", "Lmb/b;", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion extends AbstractC4557b {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private Companion() {
            super(new JsonConfiguration(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), d.a(), null);
        }
    }

    public /* synthetic */ AbstractC4557b(JsonConfiguration jsonConfiguration, c cVar, C4440k c4440k) {
        this(jsonConfiguration, cVar);
    }

    public final <T> T a(a<? extends T> deserializer, String string) {
        C4448t.f(deserializer, "deserializer");
        C4448t.f(string, "string");
        G gA = H.a(this, string);
        T t10 = (T) new D(this, L.OBJ, gA, deserializer.getDescriptor(), null).r(deserializer);
        gA.x();
        return t10;
    }

    public final <T> String b(j<? super T> serializer, T value) {
        C4448t.f(serializer, "serializer");
        x xVar = new x();
        try {
            w.a(this, xVar, serializer, value);
            return xVar.toString();
        } finally {
            xVar.h();
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final JsonConfiguration getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public c getSerializersModule() {
        return this.serializersModule;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final n get_schemaCache() {
        return this._schemaCache;
    }

    private AbstractC4557b(JsonConfiguration jsonConfiguration, c cVar) {
        this.configuration = jsonConfiguration;
        this.serializersModule = cVar;
        this._schemaCache = new n();
    }
}
