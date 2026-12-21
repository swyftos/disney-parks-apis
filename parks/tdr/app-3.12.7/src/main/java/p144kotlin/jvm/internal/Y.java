package p144kotlin.jvm.internal;

import Ja.a;
import Ka.l;
import Qa.d;
import Qa.e;
import Qa.q;
import Qa.s;
import Qa.t;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;

/* JADX INFO: compiled from: TypeReference.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001\u001dB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&R \u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b,\u0010(\u001a\u0004\b+\u0010\u001aR\u001c\u00100\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u00101¨\u00062"}, d2 = {"Lkotlin/jvm/internal/Y;", "LQa/q;", "LQa/e;", "classifier", "", "LQa/s;", "arguments", "platformTypeUpperBound", "", "flags", "<init>", "(LQa/e;Ljava/util/List;LQa/q;I)V", "", "isMarkedNullable", "(LQa/e;Ljava/util/List;Z)V", "convertPrimitiveToWrapper", "", "c", "(Z)Ljava/lang/String;", "b", "(LQa/s;)Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "LQa/e;", "getClassifier", "()LQa/e;", "Ljava/util/List;", "getArguments", "()Ljava/util/List;", "LQa/q;", "g", "()LQa/q;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "d", "I", "f", "getFlags$kotlin_stdlib$annotations", "Ljava/lang/Class;", "e", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "()Z", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Y implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e classifier;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<s> arguments;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final q platformTypeUpperBound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int flags;

    /* JADX INFO: compiled from: TypeReference.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47276a;

        static {
            int[] iArr = new int[t.values().length];
            try {
                iArr[t.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47276a = iArr;
        }
    }

    public Y(e classifier, List<s> arguments, q qVar, int i10) {
        C4448t.f(classifier, "classifier");
        C4448t.f(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = qVar;
        this.flags = i10;
    }

    private final String b(s sVar) {
        String strValueOf;
        if (sVar.d() == null) {
            return "*";
        }
        q qVarC = sVar.c();
        Y y10 = qVarC instanceof Y ? (Y) qVarC : null;
        if (y10 == null || (strValueOf = y10.c(true)) == null) {
            strValueOf = String.valueOf(sVar.c());
        }
        t tVarD = sVar.d();
        int i10 = tVarD == null ? -1 : b.f47276a[tVarD.ordinal()];
        if (i10 == 1) {
            return strValueOf;
        }
        if (i10 == 2) {
            return "in " + strValueOf;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + strValueOf;
    }

    private final String c(boolean convertPrimitiveToWrapper) {
        String name;
        e classifier = getClassifier();
        d dVar = classifier instanceof d ? (d) classifier : null;
        Class<?> clsB = dVar != null ? a.b(dVar) : null;
        if (clsB == null) {
            name = getClassifier().toString();
        } else if ((this.flags & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsB.isArray()) {
            name = e(clsB);
        } else if (convertPrimitiveToWrapper && clsB.isPrimitive()) {
            e classifier2 = getClassifier();
            C4448t.d(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = a.c((d) classifier2).getName();
        } else {
            name = clsB.getName();
        }
        String str = name + (getArguments().isEmpty() ? "" : C4423q.v0(getArguments(), ", ", "<", ">", 0, null, new l() { // from class: kotlin.jvm.internal.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Y.d(this.f47270a, (s) obj);
            }
        }, 24, null)) + (isMarkedNullable() ? "?" : "");
        q qVar = this.platformTypeUpperBound;
        if (qVar instanceof Y) {
            String strC = ((Y) qVar).c(true);
            if (!C4448t.a(strC, str)) {
                if (C4448t.a(strC, str + '?')) {
                    return str + '!';
                }
                return '(' + str + ".." + strC + ')';
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(Y y10, s it) {
        C4448t.f(it, "it");
        return y10.b(it);
    }

    private final String e(Class<?> cls) {
        if (C4448t.a(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (C4448t.a(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (C4448t.a(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (C4448t.a(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (C4448t.a(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (C4448t.a(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (C4448t.a(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return C4448t.a(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public boolean equals(Object other) {
        if (!(other instanceof Y)) {
            return false;
        }
        Y y10 = (Y) other;
        return C4448t.a(getClassifier(), y10.getClassifier()) && C4448t.a(getArguments(), y10.getArguments()) && C4448t.a(this.platformTypeUpperBound, y10.platformTypeUpperBound) && this.flags == y10.flags;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final q getPlatformTypeUpperBound() {
        return this.platformTypeUpperBound;
    }

    @Override // Qa.q
    public List<s> getArguments() {
        return this.arguments;
    }

    @Override // Qa.q
    public e getClassifier() {
        return this.classifier;
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + getArguments().hashCode()) * 31) + Integer.hashCode(this.flags);
    }

    @Override // Qa.q
    public boolean isMarkedNullable() {
        return (this.flags & 1) != 0;
    }

    public String toString() {
        return c(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y(e classifier, List<s> arguments, boolean z10) {
        this(classifier, arguments, null, z10 ? 1 : 0);
        C4448t.f(classifier, "classifier");
        C4448t.f(arguments, "arguments");
    }
}
