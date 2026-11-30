package a2;

import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n*\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\r\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "data", "La2/x;", "e", "(Ljava/lang/String;)La2/x;", "f", "La2/w;", "", "a", "(La2/w;)Z", "", "La2/t;", "c", "(La2/w;)Ljava/util/List;", "d", "La2/q;", "b", "g", "(Ljava/lang/String;)Ljava/lang/String;", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSourceInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SourceInformation.kt\nandroidx/compose/runtime/tooling/SourceInformationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,354:1\n1#2:355\n91#3:356\n34#3,5:357\n92#3:362\n91#3:363\n34#3,5:364\n92#3:369\n*S KotlinDebug\n*F\n+ 1 SourceInformation.kt\nandroidx/compose/runtime/tooling/SourceInformationKt\n*L\n239#1:356\n239#1:357,5\n239#1:362\n261#1:363\n261#1:364,5\n261#1:369\n*E\n"})
public final class y {
    private static final boolean a(w wVar) {
        return wVar.getI() < wVar.getData().length() - 1 && Character.isLetter(wVar.getData().charAt(wVar.getI())) && wVar.getData().charAt(wVar.getI() + 1) == '(';
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final List<q> b(w wVar) throws u, KotlinNothingValueException {
        boolean z5;
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        while (!wVar.c() && !wVar.h(':')) {
            if (wVar.h('*')) {
                w.b(wVar, 0, 1, null);
                z5 = true;
            } else {
                z5 = false;
            }
            Integer numValueOf2 = !wVar.h('@') ? Integer.valueOf(wVar.j("@") + 1) : null;
            w.b(wVar, 0, 1, null);
            int iJ = wVar.j("L,:");
            if (wVar.h('L')) {
                w.b(wVar, 0, 1, null);
                numValueOf = Integer.valueOf(wVar.j(",:"));
            } else {
                numValueOf = null;
            }
            arrayList.add(new q(numValueOf2 != null ? numValueOf2.intValue() : -1, iJ, numValueOf != null ? numValueOf.intValue() : -1, z5));
            if (wVar.h(',')) {
                w.b(wVar, 0, 1, null);
            }
        }
        w.b(wVar, 0, 1, null);
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final List<t> c(w wVar) throws u, KotlinNothingValueException {
        String strG;
        wVar.a(2);
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        while (!wVar.c() && !wVar.h(')')) {
            if (wVar.h('!')) {
                w.b(wVar, 0, 1, null);
                String strK = wVar.k("!,)");
                if (strK.length() != 0) {
                    int i6 = Integer.parseInt(strK);
                    int i7 = 0;
                    while (i6 > 0) {
                        int size = arrayList.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                arrayList.add(new t(i7, null, null, 6, null));
                                i6--;
                                break;
                            }
                            if (((t) arrayList.get(i8)).getSortedIndex() == i7) {
                                i7++;
                                break;
                            }
                            i8++;
                        }
                    }
                } else {
                    z5 = true;
                }
            } else {
                int iJ = wVar.j("!:,)");
                if (wVar.h(':')) {
                    w.b(wVar, 0, 1, null);
                    strG = g(wVar.k("!,)"));
                } else {
                    strG = null;
                }
                if (z5) {
                    int i9 = 0;
                    while (i9 < iJ) {
                        int size2 = arrayList.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size2) {
                                arrayList.add(new t(i9, null, null, 6, null));
                                break;
                            }
                            if (((t) arrayList.get(i10)).getSortedIndex() == i9) {
                                i9++;
                                break;
                            }
                            i10++;
                        }
                    }
                    z5 = false;
                }
                arrayList.add(new t(iJ, null, strG, 2, null));
            }
            if (wVar.h(',')) {
                w.b(wVar, 0, 1, null);
            }
        }
        wVar.e(')');
        w.b(wVar, 0, 1, null);
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final List<t> d(w wVar) throws u, KotlinNothingValueException {
        String strG;
        wVar.a(2);
        ArrayList arrayList = new ArrayList();
        while (!wVar.c() && !wVar.h(')')) {
            String strK = wVar.k(":,)");
            if (wVar.h(':')) {
                w.b(wVar, 0, 1, null);
                strG = g(wVar.k(",)"));
            } else {
                strG = null;
            }
            arrayList.add(new t(arrayList.size(), strK, strG));
            if (wVar.h(',')) {
                w.b(wVar, 0, 1, null);
            }
        }
        wVar.e(')');
        w.b(wVar, 0, 1, null);
        return arrayList;
    }

    @Nullable
    public static final x e(@NotNull String str) {
        if (str.length() == 0) {
            return null;
        }
        try {
            return f(str);
        } catch (u e6) {
            l0.a(e6.getMessage(), e6);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0082 A[SYNTHETIC] */
    @NotNull
    public static final x f(@NotNull String str) throws u, KotlinNothingValueException {
        boolean z5;
        boolean z6;
        String strK;
        List<t> listEmptyList;
        List<q> listEmptyList2;
        String strK2;
        char cD;
        int i6;
        w wVar = new w(str);
        String strL = null;
        if (wVar.h('C')) {
            w.b(wVar, 0, 1, null);
            if (wVar.h('C')) {
                w.b(wVar, 0, 1, null);
                z5 = true;
            } else {
                z5 = false;
            }
            if (wVar.h('(')) {
                w.b(wVar, 0, 1, null);
                strK = wVar.k(")");
                wVar.e(')');
                w.b(wVar, 0, 1, null);
                z6 = true;
            } else {
                z6 = true;
            }
            listEmptyList = CollectionsKt.emptyList();
            while (a(wVar)) {
                cD = wVar.d();
                if (cD != 'N') {
                    listEmptyList = d(wVar);
                } else if (cD != 'P') {
                    wVar.a(2);
                    i6 = 0;
                    while (true) {
                        if (i6 > 0 && wVar.h(')')) {
                            wVar.e(')');
                            w.b(wVar, 0, 1, null);
                            break;
                        }
                        if (!wVar.c()) {
                            wVar.m("unexpected end");
                            throw new KotlinNothingValueException();
                        }
                        if (wVar.h('(')) {
                            i6++;
                        } else if (wVar.h(')')) {
                            i6--;
                        }
                        w.b(wVar, 0, 1, null);
                    }
                } else {
                    listEmptyList = c(wVar);
                }
            }
            listEmptyList2 = CollectionsKt.emptyList();
            if (wVar.h(':')) {
                w.b(wVar, 0, 1, null);
            } else {
                listEmptyList2 = b(wVar);
            }
            strK2 = wVar.k("#");
            if (strK2.length() <= 0) {
                strK2 = null;
            }
            if (wVar.h('#')) {
                w.b(wVar, 0, 1, null);
                strL = wVar.l();
            }
            String str2 = strK2;
            return new x(z6, z5, strK, str2, listEmptyList, strL, listEmptyList2, str);
        }
        z5 = false;
        z6 = false;
        strK = null;
        listEmptyList = CollectionsKt.emptyList();
        while (a(wVar)) {
            cD = wVar.d();
            if (cD != 'N') {
                listEmptyList = d(wVar);
            } else if (cD != 'P') {
                wVar.a(2);
                i6 = 0;
                while (true) {
                    if (i6 > 0) {
                    }
                    if (!wVar.c()) {
                        wVar.m("unexpected end");
                        throw new KotlinNothingValueException();
                    }
                    if (wVar.h('(')) {
                        i6++;
                    } else if (wVar.h(')')) {
                        i6--;
                    }
                    w.b(wVar, 0, 1, null);
                }
            } else {
                listEmptyList = c(wVar);
            }
        }
        listEmptyList2 = CollectionsKt.emptyList();
        if (wVar.h(':')) {
            listEmptyList2 = b(wVar);
        } else {
            w.b(wVar, 0, 1, null);
        }
        strK2 = wVar.k("#");
        if (strK2.length() <= 0) {
            strK2 = null;
        }
        if (wVar.h('#')) {
            w.b(wVar, 0, 1, null);
            strL = wVar.l();
        }
        String str3 = strK2;
        return new x(z6, z5, strK, str3, listEmptyList, strL, listEmptyList2, str);
    }

    private static final String g(String str) {
        return StringsKt.replaceFirst$default(str, "c#", "androidx.compose.", false, 4, (Object) null);
    }
}
