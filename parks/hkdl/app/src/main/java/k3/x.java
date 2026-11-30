package k3;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lk3/x;", "", "<init>", "()V", "", "Lk3/k;", "fontList", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "a", "(Ljava/util/List;Lk3/d0;I)Ljava/util/List;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontMatcher.kt\nandroidx/compose/ui/text/font/FontMatcher\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n102#1,41:190\n102#1,41:239\n110#1,33:288\n110#1,33:329\n231#2,2:173\n35#2,5:175\n233#2:180\n231#2,2:181\n35#2,5:183\n233#2:188\n231#2,2:231\n35#2,5:233\n233#2:238\n231#2,2:280\n35#2,5:282\n233#2:287\n231#2,2:321\n35#2,5:323\n233#2:328\n231#2,2:362\n35#2,5:364\n233#2:369\n231#2,2:370\n35#2,5:372\n233#2:377\n231#2,2:378\n35#2,5:380\n233#2:385\n1#3:189\n*S KotlinDebug\n*F\n+ 1 FontMatcher.kt\nandroidx/compose/ui/text/font/FontMatcher\n*L\n65#1:190,41\n72#1:239,41\n82#1:288,33\n89#1:329,33\n46#1:173,2\n46#1:175,5\n46#1:180\n55#1:181,2\n55#1:183,5\n55#1:188\n65#1:231,2\n65#1:233,5\n65#1:238\n72#1:280,2\n72#1:282,5\n72#1:287\n82#1:321,2\n82#1:323,5\n82#1:328\n89#1:362,2\n89#1:364,5\n89#1:369\n142#1:370,2\n142#1:372,5\n142#1:377\n142#1:378,2\n142#1:380,5\n142#1:385\n*E\n"})
public final class x {
    public final List<k> a(List<? extends k> fontList, FontWeight fontWeight, int fontStyle) {
        ArrayList arrayList = new ArrayList(fontList.size());
        List<? extends k> list = fontList;
        int size = list.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            k kVar = fontList.get(i7);
            k kVar2 = kVar;
            if (Intrinsics.areEqual(kVar2.c(), fontWeight) && y.f(kVar2.b(), fontStyle)) {
                arrayList.add(kVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(fontList.size());
        int size2 = list.size();
        for (int i8 = 0; i8 < size2; i8++) {
            k kVar3 = fontList.get(i8);
            if (y.f(kVar3.b(), fontStyle)) {
                arrayList2.add(kVar3);
            }
        }
        if (!arrayList2.isEmpty()) {
            fontList = arrayList2;
        }
        List<? extends k> list2 = fontList;
        FontWeight.Companion companion = FontWeight.INSTANCE;
        FontWeight fontWeight2 = null;
        if (fontWeight.compareTo(companion.l()) < 0) {
            List<? extends k> list3 = list2;
            int size3 = list3.size();
            FontWeight fontWeight3 = null;
            for (int i9 = 0; i9 < size3; i9++) {
                FontWeight fontWeightC = list2.get(i9).c();
                if (fontWeightC.compareTo(fontWeight) >= 0) {
                    if (fontWeightC.compareTo(fontWeight) <= 0) {
                        fontWeight2 = fontWeightC;
                        fontWeight3 = fontWeight2;
                        break;
                    }
                    if (fontWeight3 == null || fontWeightC.compareTo(fontWeight3) < 0) {
                        fontWeight3 = fontWeightC;
                    }
                } else if (fontWeight2 == null || fontWeightC.compareTo(fontWeight2) > 0) {
                    fontWeight2 = fontWeightC;
                }
            }
            if (fontWeight2 == null) {
                fontWeight2 = fontWeight3;
            }
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size4 = list3.size();
            while (i6 < size4) {
                k kVar4 = list2.get(i6);
                if (Intrinsics.areEqual(kVar4.c(), fontWeight2)) {
                    arrayList3.add(kVar4);
                }
                i6++;
            }
            return arrayList3;
        }
        if (fontWeight.compareTo(companion.m()) > 0) {
            List<? extends k> list4 = list2;
            int size5 = list4.size();
            FontWeight fontWeight4 = null;
            for (int i10 = 0; i10 < size5; i10++) {
                FontWeight fontWeightC2 = list2.get(i10).c();
                if (fontWeightC2.compareTo(fontWeight) >= 0) {
                    if (fontWeightC2.compareTo(fontWeight) <= 0) {
                        fontWeight2 = fontWeightC2;
                        fontWeight4 = fontWeight2;
                        break;
                    }
                    if (fontWeight4 == null || fontWeightC2.compareTo(fontWeight4) < 0) {
                        fontWeight4 = fontWeightC2;
                    }
                } else if (fontWeight2 == null || fontWeightC2.compareTo(fontWeight2) > 0) {
                    fontWeight2 = fontWeightC2;
                }
            }
            if (fontWeight4 != null) {
                fontWeight2 = fontWeight4;
            }
            ArrayList arrayList4 = new ArrayList(list2.size());
            int size6 = list4.size();
            while (i6 < size6) {
                k kVar5 = list2.get(i6);
                if (Intrinsics.areEqual(kVar5.c(), fontWeight2)) {
                    arrayList4.add(kVar5);
                }
                i6++;
            }
            return arrayList4;
        }
        FontWeight fontWeightM = companion.m();
        List<? extends k> list5 = list2;
        int size7 = list5.size();
        FontWeight fontWeight5 = null;
        FontWeight fontWeight6 = null;
        for (int i11 = 0; i11 < size7; i11++) {
            FontWeight fontWeightC3 = list2.get(i11).c();
            if (fontWeightM == null || fontWeightC3.compareTo(fontWeightM) <= 0) {
                if (fontWeightC3.compareTo(fontWeight) >= 0) {
                    if (fontWeightC3.compareTo(fontWeight) <= 0) {
                        fontWeight5 = fontWeightC3;
                        fontWeight6 = fontWeight5;
                        break;
                    }
                    if (fontWeight6 == null || fontWeightC3.compareTo(fontWeight6) < 0) {
                        fontWeight6 = fontWeightC3;
                    }
                } else if (fontWeight5 == null || fontWeightC3.compareTo(fontWeight5) > 0) {
                    fontWeight5 = fontWeightC3;
                }
            }
        }
        if (fontWeight6 != null) {
            fontWeight5 = fontWeight6;
        }
        ArrayList arrayList5 = new ArrayList(list2.size());
        int size8 = list5.size();
        for (int i12 = 0; i12 < size8; i12++) {
            k kVar6 = list2.get(i12);
            if (Intrinsics.areEqual(kVar6.c(), fontWeight5)) {
                arrayList5.add(kVar6);
            }
        }
        if (arrayList5.isEmpty()) {
            FontWeight fontWeightM2 = FontWeight.INSTANCE.m();
            int size9 = list5.size();
            FontWeight fontWeight7 = null;
            for (int i13 = 0; i13 < size9; i13++) {
                FontWeight fontWeightC4 = list2.get(i13).c();
                if (fontWeightM2 == null || fontWeightC4.compareTo(fontWeightM2) >= 0) {
                    if (fontWeightC4.compareTo(fontWeight) >= 0) {
                        if (fontWeightC4.compareTo(fontWeight) <= 0) {
                            fontWeight2 = fontWeightC4;
                            fontWeight7 = fontWeight2;
                            break;
                        }
                        if (fontWeight7 == null || fontWeightC4.compareTo(fontWeight7) < 0) {
                            fontWeight7 = fontWeightC4;
                        }
                    } else if (fontWeight2 == null || fontWeightC4.compareTo(fontWeight2) > 0) {
                        fontWeight2 = fontWeightC4;
                    }
                }
            }
            if (fontWeight7 != null) {
                fontWeight2 = fontWeight7;
            }
            arrayList5 = new ArrayList(list2.size());
            int size10 = list5.size();
            while (i6 < size10) {
                k kVar7 = list2.get(i6);
                if (Intrinsics.areEqual(kVar7.c(), fontWeight2)) {
                    arrayList5.add(kVar7);
                }
                i6++;
            }
        }
        return arrayList5;
    }
}
