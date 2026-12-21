package p182nb;

import Ca.e;
import Ka.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p144kotlin.KotlinNothingValueException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.k;
import p144kotlin.jvm.internal.C4448t;
import p170mb.A;
import p170mb.C;
import p170mb.C4558c;
import p170mb.JsonConfiguration;
import p170mb.h;
import p170mb.t;
import p170mb.x;
import p337za.AbstractC5824c;
import p337za.C5822a;
import p337za.C5823b;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\b*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lnb/B;", "", "Lmb/f;", "configuration", "Lnb/a;", "lexer", "<init>", "(Lmb/f;Lnb/a;)V", "Lmb/h;", "i", "()Lmb/h;", "Lza/c;", "Lza/G;", "h", "(Lza/c;LCa/e;)Ljava/lang/Object;", "f", "", "isString", "Lmb/C;", "j", "(Z)Lmb/C;", "g", "e", "a", "Lnb/a;", "b", "Z", "isLenient", "c", "trailingCommaAllowed", "", "d", "I", "stackDepth", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final JsonReader lexer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isLenient;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean trailingCommaAllowed;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int stackDepth;

    /* JADX INFO: compiled from: JsonTreeReader.kt */
    @f(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {115}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lza/c;", "Lza/G;", "Lmb/h;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, k = 3, mv = {2, 1, 0})
    static final class a extends k implements q<AbstractC5824c<G, h>, G, e<? super h>, Object> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f49096k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f49097l;

        a(e<? super a> eVar) {
            super(3, eVar);
        }

        @Override // Ka.q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC5824c<G, h> abstractC5824c, G g10, e<? super h> eVar) {
            a aVar = B.this.new a(eVar);
            aVar.f49097l = abstractC5824c;
            return aVar.invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f49096k;
            if (i10 == 0) {
                s.b(obj);
                AbstractC5824c abstractC5824c = (AbstractC5824c) this.f49097l;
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
                B b10 = B.this;
                this.f49096k = 1;
                obj = b10.h(abstractC5824c, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return (h) obj;
        }
    }

    /* JADX INFO: compiled from: JsonTreeReader.kt */
    @f(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {24}, m = "readObject")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f49099j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f49100k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f49101l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f49102m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f49103n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f49105p;

        b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f49103n = obj;
            this.f49105p |= Integer.MIN_VALUE;
            return B.this.h(null, this);
        }
    }

    public B(JsonConfiguration configuration, JsonReader lexer) {
        C4448t.f(configuration, "configuration");
        C4448t.f(lexer, "lexer");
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
                boolean z10 = bK == 9;
                int i10 = jsonReader.currentPosition;
                if (!z10) {
                    JsonReader.z(jsonReader, "Expected end of the array or comma", i10, null, 4, null);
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
        return new C4558c(arrayList);
    }

    private final h g() {
        return (h) C5823b.b(new C5822a(new a(null)), G.f62060a);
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
    public final java.lang.Object h(p337za.AbstractC5824c<p337za.G, p170mb.h> r19, Ca.e<? super p170mb.h> r20) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p182nb.B.h(za.c, Ca.e):java.lang.Object");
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
        return (isString || !C4448t.a(strS, "null")) ? new t(strS, isString, null, 4, null) : x.INSTANCE;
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
            int i10 = this.stackDepth + 1;
            this.stackDepth = i10;
            h hVarG = i10 == 200 ? g() : i();
            this.stackDepth--;
            return hVarG;
        }
        if (bF == 8) {
            return f();
        }
        JsonReader.z(this.lexer, "Cannot read Json element because of unexpected " + C4716b.c(bF), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
