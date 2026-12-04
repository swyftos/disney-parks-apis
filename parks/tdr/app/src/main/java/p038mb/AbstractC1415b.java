package p038mb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.a;
import p022hb.j;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p041nb.D;
import p041nb.G;
import p041nb.H;
import p041nb.L;
import p041nb.n;
import p041nb.w;
import p041nb.x;
import p044ob.c;

/* JADX INFO: renamed from: mb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010 \u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0001!¨\u0006\""}, d2 = {"Lmb/b;", "", "Lmb/f;", "configuration", "Lob/c;", "serializersModule", "<init>", "(Lmb/f;Lob/c;)V", "T", "Lhb/j;", "serializer", "value", "", "b", "(Lhb/j;Ljava/lang/Object;)Ljava/lang/String;", "Lhb/a;", "deserializer", "string", "a", "(Lhb/a;Ljava/lang/String;)Ljava/lang/Object;", "Lmb/f;", "c", "()Lmb/f;", "Lob/c;", "d", "()Lob/c;", "Lnb/n;", "Lnb/n;", "e", "()Lnb/n;", "get_schemaCache$kotlinx_serialization_json$annotations", "()V", "_schemaCache", "Lmb/b$a;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1415b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final c serializersModule;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final n _schemaCache;

    public /* synthetic */ AbstractC1415b(JsonConfiguration jsonConfiguration, c cVar, C1338k c1338k) {
        this(jsonConfiguration, cVar);
    }

    public final <T> T a(a<? extends T> deserializer, String string) {
        C1346t.f(deserializer, "deserializer");
        C1346t.f(string, "string");
        G gA = H.a(this, string);
        T t = (T) new D(this, L.OBJ, gA, deserializer.getDescriptor(), null).r(deserializer);
        gA.x();
        return t;
    }

    public final <T> String b(j<? super T> serializer, T value) {
        C1346t.f(serializer, "serializer");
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

    private AbstractC1415b(JsonConfiguration jsonConfiguration, c cVar) {
        this.configuration = jsonConfiguration;
        this.serializersModule = cVar;
        this._schemaCache = new n();
    }
}
