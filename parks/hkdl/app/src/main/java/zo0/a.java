package zo0;

import cp0.e;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0002#%B)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00002\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00002\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J/\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u00002\f\u0010\u000e\u001a\b\u0018\u00010\fR\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\u00002\f\u0010\u000e\u001a\b\u0018\u00010\fR\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\u0010\u000e\u001a\u00060\fR\u00020\rH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010(\u001a\u0004\b%\u0010)R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00008TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010-¨\u00063"}, d2 = {"Lzo0/a;", "Lzo0/b;", "", "indents", "", "types", "", "isExplicit", "", "charsEaten", "<init>", "([I[C[ZI)V", "Lyo0/c$a;", "Lyo0/c;", "pos", "q", "(Lyo0/c$a;)Lzo0/a;", "p", "m", "([I[C[ZI)Lzo0/a;", "other", "", "c", "(Lzo0/b;)Z", "upToIndex", "e", "(I)Z", "k", "l", "Lzo0/a$b;", "n", "(Lyo0/c$a;)Lzo0/a$b;", "", "toString", "()Ljava/lang/String;", "a", "[I", "b", "[C", "()[C", "[Z", "()[Z", "d", "I", "g", "()I", "o", "()Lzo0/a;", "base", "h", "indent", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonMarkdownConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonMarkdownConstraints.kt\norg/intellij/markdown/parser/constraints/CommonMarkdownConstraints\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Compat.kt\norg/intellij/markdown/lexer/Compat\n*L\n1#1,293:1\n2632#2,3:294\n1755#2,3:297\n107#3,4:300\n*S KotlinDebug\n*F\n+ 1 CommonMarkdownConstraints.kt\norg/intellij/markdown/parser/constraints/CommonMarkdownConstraints\n*L\n33#1:294,3\n37#1:297,3\n53#1:300,4\n*E\n"})
public class a implements b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final a f = new a(new int[0], new char[0], new boolean[0], 0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int[] indents;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final char[] types;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean[] isExplicit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int charsEaten;

    /* JADX INFO: renamed from: zo0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lzo0/a$a;", "", "<init>", "()V", "Lzo0/a;", "parent", "", "newIndentDelta", "", "newType", "", "newExplicit", "newOffset", "b", "(Lzo0/a;ICZI)Lzo0/a;", "BASE", "Lzo0/a;", "c", "()Lzo0/a;", "BQ_CHAR", "C", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final a b(a parent, int newIndentDelta, char newType, boolean newExplicit, int newOffset) {
            int length = parent.indents.length;
            int i = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(parent.indents, i);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            char[] cArrCopyOf = Arrays.copyOf(parent.getTypes(), i);
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            boolean[] zArrCopyOf = Arrays.copyOf(parent.getIsExplicit(), i);
            Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
            iArrCopyOf[length] = parent.h() + newIndentDelta;
            cArrCopyOf[length] = newType;
            zArrCopyOf[length] = newExplicit;
            return parent.m(iArrCopyOf, cArrCopyOf, zArrCopyOf, newOffset);
        }

        public final a c() {
            return a.f;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: zo0.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0084\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"Lzo0/a$b;", "", "", "markerLength", "", "markerType", "markerIndent", "<init>", "(ICI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "C", "c", "()C", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    protected static final /* data */ class ListMarkerInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int markerLength;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final char markerType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int markerIndent;

        public ListMarkerInfo(int i, char c, int i2) {
            this.markerLength = i;
            this.markerType = c;
            this.markerIndent = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getMarkerIndent() {
            return this.markerIndent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMarkerLength() {
            return this.markerLength;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final char getMarkerType() {
            return this.markerType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListMarkerInfo)) {
                return false;
            }
            ListMarkerInfo listMarkerInfo = (ListMarkerInfo) other;
            return this.markerLength == listMarkerInfo.markerLength && this.markerType == listMarkerInfo.markerType && this.markerIndent == listMarkerInfo.markerIndent;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.markerLength) * 31) + Character.hashCode(this.markerType)) * 31) + Integer.hashCode(this.markerIndent);
        }

        public String toString() {
            return "ListMarkerInfo(markerLength=" + this.markerLength + ", markerType=" + this.markerType + ", markerIndent=" + this.markerIndent + ')';
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzo0/a;", "constraints", "a", "(Lzo0/a;)Lzo0/a;"}, k = 3, mv = {1, 7, 0})
    static final class c extends Lambda implements Function1<a, a> {
        final /* synthetic */ Ref.IntRef a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;
        final /* synthetic */ Function1<Integer, Integer> e;

        /* JADX INFO: renamed from: zo0.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "k", "", "a", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 0})
        static final class C0184a extends Lambda implements Function1<Integer, Boolean> {
            final /* synthetic */ Ref.IntRef a;
            final /* synthetic */ Ref.IntRef b;
            final /* synthetic */ String c;
            final /* synthetic */ Ref.IntRef d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0184a(Ref.IntRef intRef, Ref.IntRef intRef2, String str, Ref.IntRef intRef3) {
                super(1);
                this.a = intRef;
                this.b = intRef2;
                this.c = str;
                this.d = intRef3;
            }

            public final Boolean a(int i) {
                boolean z;
                int i2;
                int i3 = this.a.element;
                int i4 = this.b.element;
                while (true) {
                    z = true;
                    if (this.a.element >= i || this.b.element >= this.c.length()) {
                        break;
                    }
                    char cCharAt = this.c.charAt(this.b.element);
                    if (cCharAt != ' ') {
                        if (cCharAt != '\t') {
                            break;
                        }
                        i2 = 4 - (this.d.element % 4);
                    } else {
                        i2 = 1;
                    }
                    this.a.element += i2;
                    this.d.element += i2;
                    this.b.element++;
                }
                if (this.b.element == this.c.length()) {
                    this.a.element = IntCompanionObject.MAX_VALUE;
                }
                Ref.IntRef intRef = this.a;
                int i5 = intRef.element;
                if (i <= i5) {
                    intRef.element = i5 - i;
                } else {
                    this.b.element = i4;
                    intRef.element = i3;
                    z = false;
                }
                return Boolean.valueOf(z);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                return a(num.intValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Ref.IntRef intRef, int i, String str, a aVar, Function1<? super Integer, Integer> function1) {
            super(1);
            this.a = intRef;
            this.b = i;
            this.c = str;
            this.d = aVar;
            this.e = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke(a constraints) {
            Integer numInvoke;
            a aVarB;
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            if (this.a.element < this.b) {
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = zo0.c.f(constraints, this.c);
                C0184a c0184a = new C0184a(new Ref.IntRef(), intRef, this.c, new Ref.IntRef());
                if (this.d.getTypes()[this.a.element] == '>') {
                    numInvoke = this.e.invoke(Integer.valueOf(intRef.element));
                    if (numInvoke != null) {
                        intRef.element += numInvoke.intValue();
                        this.a.element++;
                    }
                } else {
                    numInvoke = null;
                }
                int i = this.a.element;
                while (this.a.element < this.b && this.d.getTypes()[this.a.element] != '>') {
                    int[] iArr = this.d.indents;
                    int i2 = this.a.element;
                    if (!c0184a.invoke(Integer.valueOf(iArr[i2] - (i2 == 0 ? 0 : this.d.indents[this.a.element - 1]))).booleanValue()) {
                        break;
                    }
                    this.a.element++;
                }
                if (numInvoke != null) {
                    aVarB = a.INSTANCE.b(constraints, (c0184a.invoke(1).booleanValue() ? 1 : 0) + numInvoke.intValue(), Typography.greater, true, intRef.element);
                } else {
                    aVarB = constraints;
                }
                int i3 = this.a.element;
                a aVarB2 = aVarB;
                while (i < i3) {
                    aVarB2 = a.INSTANCE.b(aVarB2, this.d.indents[i] - (i == 0 ? 0 : this.d.indents[i - 1]), this.d.getTypes()[i], false, intRef.element);
                    i++;
                }
                return aVarB2;
            }
            return constraints;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "startOffset", "a", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 0})
    static final class d extends Lambda implements Function1<Integer, Integer> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.a = str;
        }

        public final Integer a(int i) {
            int i2 = 0;
            while (i2 < 3 && i < this.a.length() && this.a.charAt(i) == ' ') {
                i2++;
                i++;
            }
            if (i >= this.a.length() || this.a.charAt(i) != '>') {
                return null;
            }
            return Integer.valueOf(i2 + 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return a(num.intValue());
        }
    }

    protected a(int[] indents, char[] types, boolean[] isExplicit, int i) {
        Intrinsics.checkNotNullParameter(indents, "indents");
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(isExplicit, "isExplicit");
        this.indents = indents;
        this.types = types;
        this.isExplicit = isExplicit;
        this.charsEaten = i;
    }

    private final a p(yo0.c.a pos) {
        int i;
        String currentLine = pos.getCurrentLine();
        int localPos = pos.getLocalPos();
        int i2 = 0;
        int i3 = 0;
        while (localPos < currentLine.length() && currentLine.charAt(localPos) == ' ' && i3 < 3) {
            i3++;
            localPos++;
        }
        if (localPos == currentLine.length() || currentLine.charAt(localPos) != '>') {
            return null;
        }
        int i4 = localPos + 1;
        if (i4 >= currentLine.length() || currentLine.charAt(i4) == ' ' || currentLine.charAt(i4) == '\t') {
            if (i4 < currentLine.length()) {
                i4 = localPos + 2;
            }
            i = i4;
            i2 = 1;
        } else {
            i = i4;
        }
        return INSTANCE.b(this, i3 + 1 + i2, Typography.greater, true, i);
    }

    private final a q(yo0.c.a pos) {
        String currentLine = pos.getCurrentLine();
        int localPos = pos.getLocalPos();
        int i = 0;
        int iH = (localPos <= 0 || currentLine.charAt(localPos + (-1)) != '\t') ? 0 : (4 - (h() % 4)) % 4;
        while (localPos < currentLine.length() && currentLine.charAt(localPos) == ' ' && iH < 3) {
            iH++;
            localPos++;
        }
        if (localPos == currentLine.length()) {
            return null;
        }
        yo0.c.a aVarM = pos.m(localPos - pos.getLocalPos());
        Intrinsics.checkNotNull(aVarM);
        ListMarkerInfo listMarkerInfoN = n(aVarM);
        if (listMarkerInfoN == null) {
            return null;
        }
        int markerLength = localPos + listMarkerInfoN.getMarkerLength();
        int i2 = markerLength;
        while (i2 < currentLine.length()) {
            char cCharAt = currentLine.charAt(i2);
            if (cCharAt != ' ') {
                if (cCharAt != '\t') {
                    break;
                }
                i += 4 - (i % 4);
            } else {
                i++;
            }
            i2++;
        }
        if (1 <= i && i < 5 && i2 < currentLine.length()) {
            return INSTANCE.b(this, iH + listMarkerInfoN.getMarkerIndent() + i, listMarkerInfoN.getMarkerType(), true, i2);
        }
        if ((i < 5 || i2 >= currentLine.length()) && i2 != currentLine.length()) {
            return null;
        }
        return INSTANCE.b(this, iH + listMarkerInfoN.getMarkerIndent() + 1, listMarkerInfoN.getMarkerType(), true, Math.min(i2, markerLength + 1));
    }

    @Override // zo0.b
    /* JADX INFO: renamed from: a, reason: from getter */
    public char[] getTypes() {
        return this.types;
    }

    @Override // zo0.b
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean[] getIsExplicit() {
        return this.isExplicit;
    }

    @Override // zo0.b
    public boolean c(b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof a)) {
            return false;
        }
        int length = this.indents.length;
        int length2 = ((a) other).indents.length;
        if (length < length2) {
            return false;
        }
        Iterable iterableUntil = RangesKt.until(0, length2);
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            return true;
        }
        Iterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (getTypes()[iNextInt] != other.getTypes()[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    @Override // zo0.b
    public boolean e(int upToIndex) {
        Iterable iterableUntil = RangesKt.until(0, upToIndex);
        if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
            return false;
        }
        Iterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (getTypes()[iNextInt] != '>' && getIsExplicit()[iNextInt]) {
                return true;
            }
        }
        return false;
    }

    @Override // zo0.b
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getCharsEaten() {
        return this.charsEaten;
    }

    @Override // zo0.b
    public int h() {
        Integer numLastOrNull = ArraysKt.lastOrNull(this.indents);
        if (numLastOrNull != null) {
            return numLastOrNull.intValue();
        }
        return 0;
    }

    @Override // zo0.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a f(yo0.c.a pos) {
        a aVarQ = null;
        if (pos != null && pos.getLocalPos() != -1) {
            if (e.INSTANCE.a(pos.getCurrentLine(), pos.getLocalPos())) {
                return null;
            }
            aVarQ = q(pos);
            if (aVarQ == null) {
                return p(pos);
            }
        }
        return aVarQ;
    }

    @Override // zo0.b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a d(yo0.c.a pos) {
        if (pos == null) {
            return o();
        }
        xo0.a aVar = xo0.a.a;
        if (!(pos.getLocalPos() == -1)) {
            throw new no0.d("given " + pos);
        }
        String currentLine = pos.getCurrentLine();
        c cVar = new c(new Ref.IntRef(), this.indents.length, currentLine, this, new d(currentLine));
        a aVarO = o();
        while (true) {
            a aVarInvoke = cVar.invoke(aVarO);
            if (Intrinsics.areEqual(aVarInvoke, aVarO)) {
                return aVarO;
            }
            aVarO = aVarInvoke;
        }
    }

    protected a m(int[] indents, char[] types, boolean[] isExplicit, int charsEaten) {
        Intrinsics.checkNotNullParameter(indents, "indents");
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(isExplicit, "isExplicit");
        return new a(indents, types, isExplicit, charsEaten);
    }

    protected ListMarkerInfo n(yo0.c.a pos) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(pos, "pos");
        char cB = pos.b();
        if (cB == '*' || cB == '-' || cB == '+') {
            return new ListMarkerInfo(1, cB, 1);
        }
        String currentLine = pos.getCurrentLine();
        int localPos = pos.getLocalPos();
        while (localPos < currentLine.length() && '0' <= (cCharAt = currentLine.charAt(localPos)) && cCharAt < ':') {
            localPos++;
        }
        if (localPos <= pos.getLocalPos() || localPos - pos.getLocalPos() > 9 || localPos >= currentLine.length()) {
            return null;
        }
        if (currentLine.charAt(localPos) != '.' && currentLine.charAt(localPos) != ')') {
            return null;
        }
        int i = localPos + 1;
        return new ListMarkerInfo(i - pos.getLocalPos(), currentLine.charAt(localPos), i - pos.getLocalPos());
    }

    protected a o() {
        return f;
    }

    public String toString() {
        return "MdConstraints: " + StringsKt.concatToString(getTypes()) + '(' + h() + ')';
    }
}
