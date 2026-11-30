package p001fp0;

import bp0.c;
import bp0.e;
import cp0.b;
import dp0.d;
import gp0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qo0.a;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00112\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lfp0/g;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class g implements d<e.a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fp0.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u000fR\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lfp0/g$a;", "", "<init>", "()V", "", TextBundle.TEXT_ENTRY, "", "start", "g", "(Ljava/lang/CharSequence;I)I", "Lkotlin/ranges/IntRange;", "range", "t", "a", "(Lkotlin/ranges/IntRange;I)Lkotlin/ranges/IntRange;", "Lbp0/c$a;", "Lbp0/c;", "pos", "", "b", "(Lbp0/c$a;)Z", "startOffset", "", "c", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "d", "(Ljava/lang/CharSequence;I)Lkotlin/ranges/IntRange;", "f", "e", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLinkReferenceDefinitionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkReferenceDefinitionProvider.kt\norg/intellij/markdown/parser/markerblocks/providers/LinkReferenceDefinitionProvider$Companion\n*L\n1#1,223:1\n218#1:224\n220#1:225\n218#1:226\n220#1:227\n218#1:228\n220#1:229\n218#1:230\n220#1:231\n218#1:232\n218#1:233\n220#1:234\n218#1:235\n218#1:236\n218#1:237\n218#1:238\n*S KotlinDebug\n*F\n+ 1 LinkReferenceDefinitionProvider.kt\norg/intellij/markdown/parser/markerblocks/providers/LinkReferenceDefinitionProvider$Companion\n*L\n78#1:224\n99#1:225\n99#1:226\n101#1:227\n101#1:228\n112#1:229\n112#1:230\n126#1:231\n126#1:232\n162#1:233\n166#1:234\n166#1:235\n208#1:236\n212#1:237\n220#1:238\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int g(CharSequence text, int start) {
            char cCharAt;
            char cCharAt2;
            while (start < text.length() && ((cCharAt2 = text.charAt(start)) == ' ' || cCharAt2 == '\t')) {
                start++;
            }
            if (start < text.length() && text.charAt(start) == '\n') {
                while (true) {
                    start++;
                    if (start >= text.length() || ((cCharAt = text.charAt(start)) != ' ' && cCharAt != '\t')) {
                        break;
                    }
                }
            }
            return start;
        }

        @NotNull
        public final IntRange a(@NotNull IntRange range, int t) {
            Intrinsics.checkNotNullParameter(range, "range");
            return new IntRange(range.getFirst() + t, range.getLast() + t + 1);
        }

        public final boolean b(@NotNull c.a pos) {
            Intrinsics.checkNotNullParameter(pos, "pos");
            return pos.getLocalPos() == -1 || pos.a() == null;
        }

        @Nullable
        public final List<IntRange> c(@NotNull CharSequence text, int startOffset) {
            char cCharAt;
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            IntRange intRangeE = e(text, d.INSTANCE.b(text, startOffset));
            ArrayList arrayList = null;
            if (intRangeE == null) {
                return null;
            }
            int last = intRangeE.getLast();
            int i = last + 1;
            if (i < text.length() && text.charAt(i) == ':') {
                IntRange intRangeD = d(text, g(text, last + 2));
                if (intRangeD == null) {
                    return null;
                }
                IntRange intRangeF = f(text, g(text, intRangeD.getLast() + 1));
                arrayList = new ArrayList();
                arrayList.add(intRangeE);
                arrayList.add(intRangeD);
                if (intRangeF != null) {
                    int last2 = intRangeF.getLast();
                    while (true) {
                        last2++;
                        if (last2 >= text.length() || ((cCharAt = text.charAt(last2)) != ' ' && cCharAt != '\t')) {
                            break;
                        }
                    }
                    if (last2 >= text.length() || text.charAt(last2) == '\n') {
                        arrayList.add(intRangeF);
                    }
                }
            }
            return arrayList;
        }

        @Nullable
        public final IntRange d(@NotNull CharSequence text, int start) {
            char cCharAt;
            int i;
            char cCharAt2;
            int i2;
            char cCharAt3;
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            if (start >= text.length()) {
                return null;
            }
            if (text.charAt(start) == '<') {
                int i3 = start + 1;
                while (i3 < text.length()) {
                    char cCharAt4 = text.charAt(i3);
                    if (cCharAt4 == '>') {
                        return new IntRange(start, i3);
                    }
                    if (cCharAt4 == '<' || cCharAt4 == '>' || cCharAt4 == ' ' || cCharAt4 == '\t' || cCharAt4 == '\n') {
                        break;
                    }
                    if (cCharAt4 == '\\' && (i2 = i3 + 1) < text.length() && (cCharAt3 = text.charAt(i2)) != ' ' && cCharAt3 != '\t' && cCharAt3 != '\n') {
                        i3 = i2;
                    }
                    i3++;
                }
                return null;
            }
            boolean z = false;
            int i4 = start;
            while (i4 < text.length() && (cCharAt = text.charAt(i4)) != ' ' && cCharAt != '\t' && cCharAt != '\n' && cCharAt > 27) {
                if (cCharAt != '(') {
                    if (cCharAt == ')') {
                        if (!z) {
                            break;
                        }
                        z = false;
                    } else if (cCharAt == '\\' && (i = i4 + 1) < text.length() && (cCharAt2 = text.charAt(i)) != ' ' && cCharAt2 != '\t' && cCharAt2 != '\n') {
                        i4 = i;
                    }
                    i4++;
                } else {
                    if (z) {
                        break;
                    }
                    z = true;
                    i4++;
                }
            }
            if (start == i4) {
                return null;
            }
            return new IntRange(start, i4 - 1);
        }

        @Nullable
        public final IntRange e(@NotNull CharSequence text, int start) {
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            if (start < text.length() && text.charAt(start) == '[') {
                int i = start + 1;
                boolean z = false;
                for (int i2 = 1; i2 < 1000; i2++) {
                    if (i >= text.length()) {
                        return null;
                    }
                    char cCharAt = text.charAt(i);
                    if (cCharAt == '[' || cCharAt == ']') {
                        break;
                    }
                    if (cCharAt == '\\') {
                        i++;
                        if (i >= text.length()) {
                            return null;
                        }
                        cCharAt = text.charAt(i);
                    }
                    if (!CharsKt.isWhitespace(cCharAt)) {
                        z = true;
                    }
                    i++;
                }
                if (z && i < text.length() && text.charAt(i) == ']') {
                    return new IntRange(start, i);
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0021 A[PHI: r1
  0x0021: PHI (r1v1 char) = (r1v0 char), (r1v2 char), (r1v4 char) binds: [B:6:0x0013, B:9:0x0018, B:13:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:17:0x002b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0037  */
        /* JADX WARN: Code duplicated, block: B:23:0x0040 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:25:0x0043  */
        /* JADX WARN: Code duplicated, block: B:26:0x0045  */
        /* JADX WARN: Code duplicated, block: B:27:0x0047 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:32:0x004f  */
        /* JADX WARN: Code duplicated, block: B:44:0x0031 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x0042 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x0064 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        @Nullable
        public final IntRange f(@NotNull CharSequence text, int start) {
            int i;
            boolean z;
            char cCharAt;
            int i2;
            char cCharAt2;
            Intrinsics.checkNotNullParameter(text, TextBundle.TEXT_ENTRY);
            if (start >= text.length()) {
                return null;
            }
            char cCharAt3 = text.charAt(start);
            char c = '\'';
            if (cCharAt3 == '\'') {
                i = start + 1;
                z = false;
                while (i < text.length()) {
                    cCharAt = text.charAt(i);
                    if (cCharAt == c) {
                        return new IntRange(start, i);
                    }
                    if (cCharAt == '\n') {
                        if (z) {
                            return null;
                        }
                        z = true;
                    } else if (cCharAt != ' ' && cCharAt != '\t') {
                        z = false;
                    }
                    if (cCharAt != '\\' && (i2 = i + 1) < text.length() && (cCharAt2 = text.charAt(i2)) != ' ' && cCharAt2 != '\t' && cCharAt2 != '\n') {
                        i = i2;
                    }
                    i++;
                }
            } else {
                c = '\"';
                if (cCharAt3 == '\"') {
                    i = start + 1;
                    z = false;
                    while (i < text.length()) {
                        cCharAt = text.charAt(i);
                        if (cCharAt == c) {
                            return new IntRange(start, i);
                        }
                        if (cCharAt == '\n') {
                            if (z) {
                                return null;
                            }
                            z = true;
                        } else if (cCharAt != ' ') {
                            z = false;
                        }
                        if (cCharAt != '\\') {
                        }
                        i++;
                    }
                } else if (cCharAt3 == '(') {
                    c = ')';
                    i = start + 1;
                    z = false;
                    while (i < text.length()) {
                        cCharAt = text.charAt(i);
                        if (cCharAt == c) {
                            return new IntRange(start, i);
                        }
                        if (cCharAt == '\n') {
                            if (z) {
                                return null;
                            }
                            z = true;
                        } else if (cCharAt != ' ') {
                            z = false;
                        }
                        if (cCharAt != '\\') {
                        }
                        i++;
                    }
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        return false;
    }

    @Override // dp0.d
    @NotNull
    public List<dp0.b> b(@NotNull c.a pos, @NotNull bp0.g productionHolder, @NotNull e.a stateInfo) {
        List<IntRange> listC;
        a aVar;
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        if (d.INSTANCE.a(pos, stateInfo.getCurrentConstraints()) && (listC = INSTANCE.c(pos.j(), pos.getGlobalPos())) != null) {
            Iterator<T> it = listC.iterator();
            int i = 0;
            while (it.hasNext()) {
                int i2 = i + 1;
                IntRange intRangeA = INSTANCE.a((IntRange) it.next(), 0);
                if (i == 0) {
                    aVar = qo0.c.LINK_LABEL;
                } else if (i == 1) {
                    aVar = qo0.c.LINK_DESTINATION;
                } else {
                    if (i != 2) {
                        throw new AssertionError("There are no more than three groups in this regex");
                    }
                    aVar = qo0.c.LINK_TITLE;
                }
                productionHolder.b(CollectionsKt.listOf(new f.Node(intRangeA, aVar)));
                i = i2;
            }
            int last = (((IntRange) CollectionsKt.last(listC)).getLast() - pos.getGlobalPos()) + 1;
            c.a aVarM = pos.m(last);
            return (aVarM == null || INSTANCE.b(aVarM)) ? CollectionsKt.listOf(new ep0.g(stateInfo.getCurrentConstraints(), productionHolder.e(), pos.getGlobalPos() + last)) : CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }
}
