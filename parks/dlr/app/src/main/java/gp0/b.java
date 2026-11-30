package gp0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u00060\tR\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001f¨\u0006 "}, d2 = {"Lgp0/b;", "Lgp0/f;", "", "Lgp0/a;", "parsers", "<init>", "([Lgp0/a;)V", "Lgp0/i;", "tokens", "Lgp0/i$a;", "iterator", "Ljava/util/ArrayList;", "Lgp0/a$b;", "Lkotlin/collections/ArrayList;", "c", "(Lgp0/i;Lgp0/i$a;)Ljava/util/ArrayList;", "delimiters", "", "b", "(Ljava/util/ArrayList;)V", "opener", "closer", "", "d", "(Lgp0/a$b;Lgp0/a$b;)Z", "", "Lkotlin/ranges/IntRange;", "rangesToGlue", "Lgp0/f$b;", "a", "(Lgp0/i;Ljava/util/List;)Lgp0/f$b;", "[Lgp0/a;", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final a[] parsers;

    public b(@NotNull a... aVarArr) {
        Intrinsics.checkNotNullParameter(aVarArr, "parsers");
        this.parsers = aVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0111  */
    private final void b(ArrayList<a.Info> delimiters) {
        int i;
        int iIntValue;
        int size = delimiters.size();
        Integer[] numArr = new Integer[size];
        for (int i2 = 0; i2 < size; i2++) {
            numArr[i2] = 0;
        }
        HashMap map = new HashMap();
        int i3 = 0;
        int i4 = 0;
        int i5 = -2;
        for (a.Info info : delimiters) {
            int i6 = i4 + 1;
            int i7 = (delimiters.get(i3).getMarker() == info.getMarker() && i5 == info.getPosition() + (-1)) ? i3 : i4;
            int position = info.getPosition();
            if (info.getCanClose()) {
                if (!map.containsKey(Character.valueOf(info.getMarker()))) {
                    map.put(Character.valueOf(info.getMarker()), new Integer[]{-1, -1, -1, -1, -1, -1});
                }
                Object obj = map.get(Character.valueOf(info.getMarker()));
                Intrinsics.checkNotNull(obj);
                int i8 = 3;
                int iIntValue2 = ((Integer[]) obj)[(info.getCanOpen() ? 3 : 0) + (info.getLength() % 3)].intValue();
                int iIntValue3 = (i7 - numArr[i7].intValue()) - 1;
                int iIntValue4 = iIntValue3;
                while (true) {
                    if (iIntValue4 <= iIntValue2) {
                        i = i8;
                        break;
                    }
                    a.Info info2 = delimiters.get(iIntValue4);
                    Intrinsics.checkNotNullExpressionValue(info2, "delimiters[openerIndex]");
                    a.Info info3 = info2;
                    i = i8;
                    if (info3.getMarker() != info.getMarker()) {
                        iIntValue4 -= numArr[iIntValue4].intValue() + 1;
                    } else {
                        if (info3.getCanOpen() && info3.getCloserIndex() < 0) {
                            if (!d(info3, info)) {
                                if (iIntValue4 > 0) {
                                    int i9 = iIntValue4 - 1;
                                    if (delimiters.get(i9).getCanOpen()) {
                                        iIntValue = 0;
                                    } else {
                                        iIntValue = numArr[i9].intValue() + 1;
                                    }
                                } else {
                                    iIntValue = 0;
                                }
                                numArr[iIntValue4] = Integer.valueOf(iIntValue);
                                numArr[i4] = Integer.valueOf((i4 - iIntValue4) + iIntValue);
                                info.i(false);
                                info3.j(i4);
                                info3.h(false);
                                iIntValue3 = -1;
                                position = -2;
                                break;
                            }
                        }
                        iIntValue4 -= numArr[iIntValue4].intValue() + 1;
                    }
                    i8 = i;
                }
                if (iIntValue3 != -1) {
                    Object obj2 = map.get(Character.valueOf(info.getMarker()));
                    Intrinsics.checkNotNull(obj2);
                    ((Integer[]) obj2)[(info.getCanOpen() ? i : 0) + (info.getLength() % 3)] = Integer.valueOf(iIntValue3);
                }
            }
            i4 = i6;
            i3 = i7;
            i5 = position;
        }
    }

    private final ArrayList<a.Info> c(i tokens, i.a iterator) {
        ArrayList<a.Info> arrayList = new ArrayList<>();
        loop0: while (iterator.h() != null) {
            int i = 0;
            for (a aVar : this.parsers) {
                int iG = aVar.g(tokens, iterator, arrayList);
                i += iG;
                for (int i2 = 0; i2 < iG; i2++) {
                    if (iterator.h() == null) {
                        break loop0;
                    }
                    iterator = iterator.a();
                }
            }
            if (i == 0) {
                iterator = iterator.a();
            }
        }
        return arrayList;
    }

    private final boolean d(a.Info opener, a.Info closer) {
        if ((opener.getCanClose() || closer.getCanOpen()) && (opener.getLength() + closer.getLength()) % 3 == 0) {
            return (opener.getLength() % 3 == 0 && closer.getLength() % 3 == 0) ? false : true;
        }
        return false;
    }

    @Override // gp0.f
    @NotNull
    public f.b a(@NotNull i tokens, @NotNull List<IntRange> rangesToGlue) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(rangesToGlue, "rangesToGlue");
        f.c cVar = new f.c();
        i.b bVar = new i.b(tokens, rangesToGlue);
        ArrayList<a.Info> arrayListC = c(tokens, bVar);
        b(arrayListC);
        for (a aVar : this.parsers) {
            aVar.f(tokens, bVar, arrayListC, cVar);
        }
        return cVar;
    }
}
