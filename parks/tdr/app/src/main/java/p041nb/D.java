package p041nb;

import Ua.s;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.f;
import p028jb.m;
import p031kb.e;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p035lb.AbstractC1365b;
import p038mb.A;
import p038mb.AbstractC1415b;
import p038mb.C;
import p038mb.JsonConfiguration;
import p038mb.g;
import p038mb.h;
import p038mb.i;
import p044ob.c;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00010B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0017J\u000f\u00103\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J=\u00109\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001a2\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+2\b\u00108\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010!J\u000f\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u00104J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u001aH\u0016¢\u0006\u0004\bC\u0010\u001cJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010'J\u0017\u0010R\u001a\u00020Q2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\nH\u0016¢\u0006\u0004\bU\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b2\u0010[R\u001a\u0010`\u001a\u00020\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\bV\u0010_R\u0016\u0010b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010aR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010l\u001a\u0004\u0018\u00010i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006m"}, d2 = {"Lnb/D;", "Lmb/g;", "", "Lkb/a;", "Lmb/b;", "json", "Lnb/L;", "mode", "Lnb/a;", "lexer", "Ljb/f;", "descriptor", "Lnb/D$a;", "discriminatorHolder", "<init>", "(Lmb/b;Lnb/L;Lnb/a;Ljb/f;Lnb/D$a;)V", "", "unknownKey", "", "T", "(Lnb/D$a;Ljava/lang/String;)Z", "Lza/G;", "S", "(Ljb/f;)V", "L", "()V", "", "O", "()I", "index", "M", "(Ljb/f;I)Z", "P", "(Ljb/f;)I", "key", "R", "(Ljb/f;Ljava/lang/String;)Z", "N", "Q", "()Ljava/lang/String;", "Lmb/h;", "l", "()Lmb/h;", "Lhb/a;", "deserializer", "r", "(Lhb/a;)Ljava/lang/Object;", "Lkb/c;", "a", "(Ljb/f;)Lkb/c;", "d", "G", "()Z", "", "o", "()Ljava/lang/Void;", "previousValue", "D", "(Ljb/f;ILhb/a;Ljava/lang/Object;)Ljava/lang/Object;", "u", "B", "", "H", "()B", "", "v", "()S", "m", "", "p", "()J", "", "w", "()F", "", "y", "()D", "", "C", "()C", "E", "Lkb/e;", "A", "(Ljb/f;)Lkb/e;", "enumDescriptor", "f", "b", "Lmb/b;", "c", "()Lmb/b;", "Lnb/L;", "Lnb/a;", "Lob/c;", "e", "Lob/c;", "()Lob/c;", "serializersModule", "I", "currentIndex", "g", "Lnb/D$a;", "Lmb/f;", "h", "Lmb/f;", "configuration", "Lnb/q;", "i", "Lnb/q;", "elementMarker", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class D extends p031kb.a implements g {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AbstractC1415b json;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final L mode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonReader lexer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final c serializersModule;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int currentIndex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private a discriminatorHolder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final q elementMarker;

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnb/D$a;", "", "", "discriminatorToSkip", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String discriminatorToSkip;

        public a(String str) {
            this.discriminatorToSkip = str;
        }
    }

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[L.values().length];
            try {
                iArr[L.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[L.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public D(AbstractC1415b json, L mode, JsonReader lexer, f descriptor, a aVar) {
        C1346t.f(json, "json");
        C1346t.f(mode, "mode");
        C1346t.f(lexer, "lexer");
        C1346t.f(descriptor, "descriptor");
        this.json = json;
        this.mode = mode;
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
        this.currentIndex = -1;
        this.discriminatorHolder = aVar;
        JsonConfiguration jsonConfigurationC = json.getConfiguration();
        this.configuration = jsonConfigurationC;
        this.elementMarker = jsonConfigurationC.getExplicitNulls() ? null : new q(descriptor);
    }

    private final void L() {
        if (this.lexer.F() != 4) {
            return;
        }
        JsonReader.z(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean M(f descriptor, int index) {
        String strG;
        AbstractC1415b abstractC1415b = this.json;
        boolean zI = descriptor.i(index);
        f fVarG = descriptor.g(index);
        if (zI && !fVarG.b() && this.lexer.N(true)) {
            return true;
        }
        if (!C1346t.a(fVarG.getKind(), m.b.a) || ((fVarG.b() && this.lexer.N(false)) || (strG = this.lexer.G(this.configuration.getIsLenient())) == null)) {
            return false;
        }
        int i = t.i(fVarG, abstractC1415b, strG);
        boolean z = !abstractC1415b.getConfiguration().getExplicitNulls() && fVarG.b();
        if (i == -3 && (zI || z)) {
            this.lexer.q();
            return true;
        }
        return false;
    }

    private final int N() {
        boolean zM = this.lexer.M();
        if (!this.lexer.f()) {
            if (!zM || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            r.f(this.lexer, "array");
            throw new KotlinNothingValueException();
        }
        int i = this.currentIndex;
        if (i != -1 && !zM) {
            JsonReader.z(this.lexer, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i2 = i + 1;
        this.currentIndex = i2;
        return i2;
    }

    private final int O() {
        int i = this.currentIndex;
        boolean zM = false;
        boolean z = i % 2 != 0;
        if (!z) {
            this.lexer.m(':');
        } else if (i != -1) {
            zM = this.lexer.M();
        }
        if (!this.lexer.f()) {
            if (!zM || this.json.getConfiguration().getAllowTrailingComma()) {
                return -1;
            }
            r.g(this.lexer, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z) {
            if (this.currentIndex == -1) {
                JsonReader jsonReader = this.lexer;
                int i2 = jsonReader.currentPosition;
                if (zM) {
                    JsonReader.z(jsonReader, "Unexpected leading comma", i2, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                JsonReader jsonReader2 = this.lexer;
                int i3 = jsonReader2.currentPosition;
                if (!zM) {
                    JsonReader.z(jsonReader2, "Expected comma after the key-value pair", i3, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i4 = this.currentIndex + 1;
        this.currentIndex = i4;
        return i4;
    }

    private final int P(f descriptor) {
        boolean zM;
        boolean zM2 = this.lexer.M();
        while (true) {
            boolean z = true;
            if (!this.lexer.f()) {
                if (zM2 && !this.json.getConfiguration().getAllowTrailingComma()) {
                    r.g(this.lexer, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                q qVar = this.elementMarker;
                if (qVar != null) {
                    return qVar.d();
                }
                return -1;
            }
            String strQ = Q();
            this.lexer.m(':');
            int i = t.i(descriptor, this.json, strQ);
            if (i == -3) {
                zM = false;
            } else {
                if (!this.configuration.getCoerceInputValues() || !M(descriptor, i)) {
                    q qVar2 = this.elementMarker;
                    if (qVar2 != null) {
                        qVar2.c(i);
                    }
                    return i;
                }
                zM = this.lexer.M();
                z = false;
            }
            zM2 = z ? R(descriptor, strQ) : zM;
        }
    }

    private final String Q() {
        return this.configuration.getIsLenient() ? this.lexer.t() : this.lexer.j();
    }

    private final boolean R(f descriptor, String key) {
        if (t.m(descriptor, this.json) || T(this.discriminatorHolder, key)) {
            this.lexer.I(this.configuration.getIsLenient());
        } else {
            this.lexer.path.b();
            this.lexer.A(key);
        }
        return this.lexer.M();
    }

    private final void S(f descriptor) {
        while (u(descriptor) != -1) {
        }
    }

    private final boolean T(a aVar, String str) {
        if (aVar == null || !C1346t.a(aVar.discriminatorToSkip, str)) {
            return false;
        }
        aVar.discriminatorToSkip = null;
        return true;
    }

    @Override // p031kb.a, p031kb.e
    public e A(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        return F.b(descriptor) ? new p(this.lexer, this.json) : super.A(descriptor);
    }

    @Override // p031kb.a, p031kb.e
    public boolean B() {
        return this.lexer.h();
    }

    @Override // p031kb.a, p031kb.e
    public char C() {
        String strS = this.lexer.s();
        if (strS.length() == 1) {
            return strS.charAt(0);
        }
        JsonReader.z(this.lexer, "Expected single char, but got '" + strS + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p031kb.a, p031kb.c
    public <T> T D(f descriptor, int index, p022hb.a<? extends T> deserializer, T previousValue) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(deserializer, "deserializer");
        boolean z = this.mode == L.MAP && (index & 1) == 0;
        if (z) {
            this.lexer.path.d();
        }
        T t = (T) super.D(descriptor, index, deserializer, previousValue);
        if (z) {
            this.lexer.path.f(t);
        }
        return t;
    }

    @Override // p031kb.a, p031kb.e
    public String E() {
        return this.configuration.getIsLenient() ? this.lexer.t() : this.lexer.q();
    }

    @Override // p031kb.a, p031kb.e
    public boolean G() {
        q qVar = this.elementMarker;
        return ((qVar != null ? qVar.getIsUnmarkedNull() : false) || JsonReader.O(this.lexer, false, 1, null)) ? false : true;
    }

    @Override // p031kb.a, p031kb.e
    public byte H() {
        long jN = this.lexer.n();
        byte b2 = (byte) jN;
        if (jN == b2) {
            return b2;
        }
        JsonReader.z(this.lexer, "Failed to parse byte for input '" + jN + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // p031kb.a, p031kb.e
    public p031kb.c a(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        L lB = M.b(this.json, descriptor);
        this.lexer.path.c(descriptor);
        this.lexer.m(lB.begin);
        L();
        int i = b.a[lB.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return new D(this.json, lB, this.lexer, descriptor, this.discriminatorHolder);
        }
        return (this.mode == lB && this.json.getConfiguration().getExplicitNulls()) ? this : new D(this.json, lB, this.lexer, descriptor, this.discriminatorHolder);
    }

    @Override // p031kb.c
    /* JADX INFO: renamed from: b, reason: from getter */
    public c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // p038mb.g
    /* JADX INFO: renamed from: c, reason: from getter */
    public final AbstractC1415b getJson() {
        return this.json;
    }

    @Override // p031kb.a, p031kb.c
    public void d(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        if (descriptor.getElementsCount() == 0 && t.m(descriptor, this.json)) {
            S(descriptor);
        }
        if (this.lexer.M() && !this.json.getConfiguration().getAllowTrailingComma()) {
            r.f(this.lexer, "");
            throw new KotlinNothingValueException();
        }
        this.lexer.m(this.mode.end);
        this.lexer.path.b();
    }

    @Override // p031kb.a, p031kb.e
    public int f(f enumDescriptor) {
        C1346t.f(enumDescriptor, "enumDescriptor");
        return t.j(enumDescriptor, this.json, E(), " at path " + this.lexer.path.a());
    }

    @Override // p038mb.g
    public h l() {
        return new B(this.json.getConfiguration(), this.lexer).e();
    }

    @Override // p031kb.a, p031kb.e
    public int m() {
        long jN = this.lexer.n();
        int i = (int) jN;
        if (jN == i) {
            return i;
        }
        JsonReader.z(this.lexer, "Failed to parse int for input '" + jN + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // p031kb.a, p031kb.e
    public Void o() {
        return null;
    }

    @Override // p031kb.a, p031kb.e
    public long p() {
        return this.lexer.n();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x015a  */
    /* JADX WARN: Code duplicated, block: B:46:0x015b  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x015b, please report this as an issue */
    @Override // p031kb.e
    public <T> T r(p022hb.a<? extends T> deserializer) {
        String message;
        C cG;
        C1346t.f(deserializer, "deserializer");
        try {
            if ((deserializer instanceof AbstractC1365b) && !this.json.getConfiguration().getUseArrayPolymorphism()) {
                String strC = C.c(((AbstractC1365b) deserializer).getDescriptor(), this.json);
                String strE = this.lexer.E(strC, this.configuration.getIsLenient());
                if (strE != null) {
                    try {
                        p022hb.a aVarA = p022hb.g.a((AbstractC1365b) deserializer, this, strE);
                        C1346t.d(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                        this.discriminatorHolder = new a(strC);
                        return (T) aVarA.deserialize(this);
                    } catch (SerializationException e) {
                        String message2 = e.getMessage();
                        C1346t.c(message2);
                        String strB0 = s.B0(s.Z0(message2, '\n', null, 2, null), ".");
                        String message3 = e.getMessage();
                        C1346t.c(message3);
                        JsonReader.z(this.lexer, strB0, 0, s.P0(message3, '\n', ""), 2, null);
                        throw new KotlinNothingValueException();
                    }
                }
                if (deserializer != null && !getJson().getConfiguration().getUseArrayPolymorphism()) {
                    String strC2 = C.c(((AbstractC1365b) deserializer).getDescriptor(), getJson());
                    h hVarL = l();
                    String serialName = ((AbstractC1365b) deserializer).getDescriptor().getSerialName();
                    if (hVarL instanceof A) {
                        A a2 = (A) hVarL;
                        h hVar = (h) a2.get(strC2);
                        try {
                            p022hb.a aVarA2 = p022hb.g.a((AbstractC1365b) deserializer, this, (hVar == null || (cG = i.g(hVar)) == null) ? null : i.d(cG));
                            C1346t.d(aVarA2, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                            return (T) K.a(getJson(), strC2, a2, aVarA2);
                        } catch (SerializationException e2) {
                            String message4 = e2.getMessage();
                            C1346t.c(message4);
                            throw r.e(-1, message4, a2.toString());
                        }
                    }
                    throw r.e(-1, "Expected " + O.b(A.class).getSimpleName() + ", but had " + O.b(hVarL.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + this.lexer.path.a(), hVarL.toString());
                }
                return deserializer.deserialize(this);
                message = e.getMessage();
                C1346t.c(message);
                if (s.T(message, "at path", false, 2, null)) {
                    throw e;
                }
                throw new MissingFieldException(e.a(), e.getMessage() + " at path: " + this.lexer.path.a(), e);
            }
            return deserializer.deserialize(this);
        } catch (MissingFieldException e3) {
            message = e3.getMessage();
            C1346t.c(message);
            if (s.T(message, "at path", false, 2, null)) {
                throw e3;
            }
            throw new MissingFieldException(e3.a(), e3.getMessage() + " at path: " + this.lexer.path.a(), e3);
        }
    }

    @Override // p031kb.c
    public int u(f descriptor) {
        int iO;
        C1346t.f(descriptor, "descriptor");
        int i = b.a[this.mode.ordinal()];
        if (i != 2) {
            iO = i != 4 ? N() : P(descriptor);
        } else {
            iO = O();
        }
        if (this.mode != L.MAP) {
            this.lexer.path.g(iO);
        }
        return iO;
    }

    @Override // p031kb.a, p031kb.e
    public short v() {
        long jN = this.lexer.n();
        short s = (short) jN;
        if (jN == s) {
            return s;
        }
        JsonReader.z(this.lexer, "Failed to parse short for input '" + jN + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // p031kb.a, p031kb.e
    public float w() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            float f = Float.parseFloat(strS);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues()) {
                return f;
            }
            if (!Float.isInfinite(f) && !Float.isNaN(f)) {
                return f;
            }
            r.j(this.lexer, Float.valueOf(f));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'float' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // p031kb.a, p031kb.e
    public double y() {
        JsonReader jsonReader = this.lexer;
        String strS = jsonReader.s();
        try {
            double d = Double.parseDouble(strS);
            if (this.json.getConfiguration().getAllowSpecialFloatingPointValues()) {
                return d;
            }
            if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                return d;
            }
            r.j(this.lexer, Double.valueOf(d));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            JsonReader.z(jsonReader, "Failed to parse type 'double' for input '" + strS + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
