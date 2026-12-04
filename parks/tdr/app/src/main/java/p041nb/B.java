package p041nb;

import Ca.e;
import Ka.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.k;
import p032kotlin.jvm.internal.C1346t;
import p038mb.A;
import p038mb.C;
import p038mb.C1416c;
import p038mb.JsonConfiguration;
import p038mb.h;
import p038mb.t;
import p038mb.x;
import p079za.AbstractC1963c;
import p079za.C1961a;
import p079za.C1962b;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lnb/B;", "", "Lmb/f;", "configuration", "Lnb/a;", "lexer", "<init>", "(Lmb/f;Lnb/a;)V", "Lmb/h;", "i", "()Lmb/h;", "Lza/c;", "Lza/G;", "h", "(Lza/c;LCa/e;)Ljava/lang/Object;", "f", "", "isString", "Lmb/C;", "j", "(Z)Lmb/C;", "g", "e", "a", "Lnb/a;", "b", "Z", "isLenient", "c", "trailingCommaAllowed", "", "d", "I", "stackDepth", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isLenient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean trailingCommaAllowed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int stackDepth;

    /* JADX INFO: compiled from: JsonTreeReader.kt */
    @f(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {115}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lza/c;", "Lza/G;", "Lmb/h;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends k implements q<AbstractC1963c<G, h>, G, e<? super h>, Object> {
        int k;
        private /* synthetic */ Object l;

        a(e<? super a> eVar) {
            super(3, eVar);
        }

        @Override // Ka.q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC1963c<G, h> abstractC1963c, G g, e<? super h> eVar) {
            a aVar = B.this.new a(eVar);
            aVar.l = abstractC1963c;
            return aVar.invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i = this.k;
            if (i == 0) {
                s.b(obj);
                AbstractC1963c abstractC1963c = (AbstractC1963c) this.l;
                byte bF = B.this.lexer.F();
                if (bF == 1) {
                    return B.this.j(true);
                }
                if (bF == 0) {
                    return B.this.j(false);
                }
                if (bF != 6) {
                    if (bF == 8) {
                        return B.this.f();
                    }
                    JsonReader.z(B.this.lexer, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
                B b = B.this;
                this.k = 1;
                obj = b.h(abstractC1963c, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return (h) obj;
        }
    }

    /* JADX INFO: compiled from: JsonTreeReader.kt */
    @f(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {24}, m = "readObject")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b extends d {
        Object j;
        Object k;
        Object l;
        Object m;
        /* synthetic */ Object n;
        int p;

        b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= Integer.MIN_VALUE;
            return B.this.h(null, this);
        }
    }

    public B(JsonConfiguration configuration, JsonReader lexer) {
        C1346t.f(configuration, "configuration");
        C1346t.f(lexer, "lexer");
        this.lexer = lexer;
        this.isLenient = configuration.getIsLenient();
        this.trailingCommaAllowed = configuration.getAllowTrailingComma();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h f() {
        byte bK = this.lexer.k();
        if (this.lexer.F() == 4) {
            JsonReader.z(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        ArrayList arrayList = new ArrayList();
        while (this.lexer.f()) {
            arrayList.add(e());
            bK = this.lexer.k();
            if (bK != 4) {
                JsonReader jsonReader = this.lexer;
                boolean z = bK == 9;
                int i = jsonReader.currentPosition;
                if (!z) {
                    JsonReader.z(jsonReader, "Expected end of the array or comma", i, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        if (bK == 8) {
            this.lexer.l((byte) 9);
        } else if (bK == 4) {
            if (!this.trailingCommaAllowed) {
                r.f(this.lexer, "array");
                throw new KotlinNothingValueException();
            }
            this.lexer.l((byte) 9);
        }
        return new C1416c(arrayList);
    }

    private final h g() {
        return (h) C1962b.b(new C1961a(new a(null)), G.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009a -> B:27:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(p079za.AbstractC1963c<p079za.G, p038mb.h> r19, Ca.e<? super p038mb.h> r20) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p041nb.B.h(za.c, Ca.e):java.lang.Object");
    }

    private final h i() {
        byte bL = this.lexer.l((byte) 6);
        if (this.lexer.F() == 4) {
            JsonReader.z(this.lexer, "Unexpected leading comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (this.lexer.f()) {
            String strS = this.isLenient ? this.lexer.s() : this.lexer.q();
            this.lexer.l((byte) 5);
            linkedHashMap.put(strS, e());
            bL = this.lexer.k();
            if (bL != 4) {
                if (bL == 7) {
                    break;
                }
                JsonReader.z(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                throw new KotlinNothingValueException();
            }
        }
        if (bL == 6) {
            this.lexer.l((byte) 7);
        } else if (bL == 4) {
            if (!this.trailingCommaAllowed) {
                r.g(this.lexer, null, 1, null);
                throw new KotlinNothingValueException();
            }
            this.lexer.l((byte) 7);
        }
        return new A(linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C j(boolean isString) {
        String strS = (this.isLenient || !isString) ? this.lexer.s() : this.lexer.q();
        return (isString || !C1346t.a(strS, "null")) ? new t(strS, isString, null, 4, null) : x.INSTANCE;
    }

    public final h e() {
        byte bF = this.lexer.F();
        if (bF == 1) {
            return j(true);
        }
        if (bF == 0) {
            return j(false);
        }
        if (bF == 6) {
            int i = this.stackDepth + 1;
            this.stackDepth = i;
            h hVarG = i == 200 ? g() : i();
            this.stackDepth--;
            return hVarG;
        }
        if (bF == 8) {
            return f();
        }
        JsonReader.z(this.lexer, "Cannot read Json element because of unexpected " + C1445b.c(bF), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
