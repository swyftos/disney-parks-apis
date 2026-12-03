package p041nb;

import Ua.J;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p031kb.a;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;
import p044ob.c;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Lnb/p;", "Lkb/a;", "Lnb/a;", "lexer", "Lmb/b;", "json", "<init>", "(Lnb/a;Lmb/b;)V", "Ljb/f;", "descriptor", "", "u", "(Ljb/f;)I", "m", "()I", "", "p", "()J", "", "H", "()B", "", "v", "()S", "b", "Lnb/a;", "Lob/c;", "c", "Lob/c;", "()Lob/c;", "serializersModule", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p extends a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final c serializersModule;

    public p(JsonReader lexer, AbstractC1415b json) {
        C1346t.f(lexer, "lexer");
        C1346t.f(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }

    @Override // p031kb.a, p031kb.e
    public byte H() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return J.a(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'UByte' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // p031kb.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // p031kb.a, p031kb.e
    public int m() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return J.d(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'UInt' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // p031kb.a, p031kb.e
    public long p() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return J.g(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'ULong' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // p031kb.c
    public int u(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // p031kb.a, p031kb.e
    public short v() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            return J.j(strS);
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'UShort' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
