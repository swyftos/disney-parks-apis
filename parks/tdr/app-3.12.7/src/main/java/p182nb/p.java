package p182nb;

import Ua.J;
import p130jb.f;
import p143kb.a;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p170mb.AbstractC4557b;
import p195ob.c;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Lnb/p;", "Lkb/a;", "Lnb/a;", "lexer", "Lmb/b;", "json", "<init>", "(Lnb/a;Lmb/b;)V", "Ljb/f;", "descriptor", "", "u", "(Ljb/f;)I", "m", "()I", "", "p", "()J", "", "H", "()B", "", "v", "()S", "b", "Lnb/a;", "Lob/c;", "c", "Lob/c;", "()Lob/c;", "serializersModule", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c serializersModule;

    public p(JsonReader lexer, AbstractC4557b json) {
        C4448t.f(lexer, "lexer");
        C4448t.f(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }

    @Override // p143kb.a, p143kb.e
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

    @Override // p143kb.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // p143kb.a, p143kb.e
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

    @Override // p143kb.a, p143kb.e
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

    @Override // p143kb.c
    public int u(f descriptor) {
        C4448t.f(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // p143kb.a, p143kb.e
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
