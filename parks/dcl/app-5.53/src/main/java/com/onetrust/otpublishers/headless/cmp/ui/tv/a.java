package com.onetrust.otpublishers.headless.cmp.ui.tv;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.cmp.ui.helper.j;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVButtonOrderingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVButtonOrderingHelper.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/OTCMPTVButtonOrderingHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,326:1\n1#2:327\n1045#3:328\n1549#3:329\n1620#3,3:330\n350#3,7:333\n1864#3,3:340\n1864#3,3:343\n766#3:346\n857#3,2:347\n1549#3:349\n1620#3,3:350\n1045#3:353\n1549#3:354\n1620#3,3:355\n1855#3,2:358\n1864#3,3:360\n1045#3:363\n1549#3:364\n1620#3,3:365\n1864#3,3:368\n1864#3,3:371\n1855#3,2:374\n1855#3,2:376\n*S KotlinDebug\n*F\n+ 1 OTCMPTVButtonOrderingHelper.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/OTCMPTVButtonOrderingHelper\n*L\n60#1:328\n61#1:329\n61#1:330,3\n64#1:333,7\n89#1:340,3\n144#1:343,3\n186#1:346\n186#1:347,2\n187#1:349\n187#1:350,3\n190#1:353\n191#1:354\n191#1:355,3\n194#1:358,2\n197#1:360,3\n236#1:363\n237#1:364\n237#1:365,3\n244#1:368,3\n255#1:371,3\n211#1:374,2\n267#1:376,2\n*E\n"})
public final class a {
    public static List<C0072a> a = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.a$a, reason: collision with other inner class name */
    public static final class C0072a {
        public final int a;
        public final Button b;
        public final boolean c;

        public C0072a(int i, Button button, boolean z) {
            Intrinsics.checkNotNullParameter(button, "view");
            this.a = i;
            this.b = button;
            this.c = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0072a)) {
                return false;
            }
            C0072a c0072a = (C0072a) obj;
            return this.a == c0072a.a && Intrinsics.areEqual(this.b, c0072a.b) && this.c == c0072a.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public final int hashCode() {
            int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
            boolean z = this.c;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            return "ButtonWithPosition(position=" + this.a + ", view=" + this.b + ", isConfirmButton=" + this.c + ")";
        }
    }

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 OTCMPTVButtonOrderingHelper.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/OTCMPTVButtonOrderingHelper\n*L\n1#1,328:1\n236#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Triple) t).getFirst(), (Integer) ((Triple) t2).getFirst());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    public static List a(LinearLayout linearLayout, Button button, Button button2, Button button3, View view, View view2, u uVar, Resources resources) {
        Triple triple;
        Triple triple2;
        int iIntValue;
        C0150c c0150c;
        int iIntValue2;
        C0150c c0150c2;
        int iIntValue3;
        C0150c c0150c3;
        Intrinsics.checkNotNullParameter(linearLayout, "container");
        Intrinsics.checkNotNullParameter(button, "confirmButton");
        Intrinsics.checkNotNullParameter(button2, "acceptButton");
        Intrinsics.checkNotNullParameter(button3, "rejectButton");
        Intrinsics.checkNotNullParameter(view, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        Intrinsics.checkNotNullParameter(view2, "divider");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Integer triple3 = null;
        int i = 0;
        if (button.getVisibility() == 0) {
            if (uVar == null || (c0150c3 = uVar.L) == null) {
                iIntValue3 = 0;
            } else {
                int i2 = c0150c3.n;
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue3 = numValueOf.intValue();
                } else {
                    iIntValue3 = 0;
                }
            }
            triple = new Triple(Integer.valueOf(iIntValue3), button, Boolean.TRUE);
        } else {
            triple = null;
        }
        if (button2.getVisibility() == 0) {
            if (uVar == null || (c0150c2 = uVar.J) == null) {
                iIntValue2 = 0;
            } else {
                int i3 = c0150c2.n;
                Integer numValueOf2 = Integer.valueOf(i3);
                if (i3 < 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
            }
            triple2 = new Triple(Integer.valueOf(iIntValue2), button2, Boolean.FALSE);
        } else {
            triple2 = null;
        }
        if (button3.getVisibility() == 0) {
            if (uVar == null || (c0150c = uVar.K) == null) {
                iIntValue = 0;
            } else {
                int i4 = c0150c.n;
                triple3 = i4 >= 0 ? Integer.valueOf(i4) : null;
                if (triple3 != null) {
                    iIntValue = triple3.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            triple3 = new Triple(Integer.valueOf(iIntValue), button3, Boolean.FALSE);
        }
        List<Triple> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.listOfNotNull(new Triple[]{triple, triple2, triple3}), new c());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Triple triple4 : listSortedWith) {
            arrayList.add(new C0072a(((Number) triple4.component1()).intValue(), (Button) triple4.component2(), ((Boolean) triple4.component3()).booleanValue()));
        }
        a = arrayList;
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            }
            if (((C0072a) it.next()).c) {
                break;
            }
            i5++;
        }
        boolean z = a.size() > 1 && !(i5 > 0 && i5 < a.size() - 1);
        view2.setVisibility(z ? 0 : 8);
        linearLayout.removeView(view2);
        linearLayout.removeView(button2);
        linearLayout.removeView(button3);
        linearLayout.removeView(button);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, resources.getDimensionPixelSize(R$dimen.ot_tv_divider_height));
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.ot_margin_medium);
        for (Object obj : a) {
            int i6 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C0072a c0072a = (C0072a) obj;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.bottomMargin = resources.getDimensionPixelSize(R$dimen.ot_margin_medium);
            c0072a.b.setMaxLines(3);
            c0072a.b.setEllipsize(TextUtils.TruncateAt.END);
            if (z && i5 == a.size() - 1 && i == i5) {
                linearLayout.addView(view2, layoutParams);
            }
            linearLayout.addView(c0072a.b, layoutParams2);
            if (z && c0072a.c && i < a.size() - 1) {
                linearLayout.addView(view2, layoutParams);
            }
            i = i6;
        }
        a(a, view);
        return a;
    }

    public static final void b() {
        Integer num;
        Iterator<T> it = a.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((C0072a) it.next()).b.getHeight());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((C0072a) it.next()).b.getHeight());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            Iterator<T> it2 = a.iterator();
            while (it2.hasNext()) {
                Button button = ((C0072a) it2.next()).b;
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                layoutParams.height = iIntValue;
                button.setLayoutParams(layoutParams);
            }
        }
    }

    public static int c() {
        Button button;
        C0072a c0072a = (C0072a) CollectionsKt.firstOrNull(a);
        if (c0072a == null || (button = c0072a.b) == null) {
            return -1;
        }
        return button.getId();
    }

    public static void a(List list, View view) {
        int id;
        Intrinsics.checkNotNullParameter(list, OTUXParamsKeys.OT_UX_BUTTONS);
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Button button = ((C0072a) obj).b;
            if (i == 0) {
                button.setNextFocusUpId((view == null || view.getVisibility() != 0) ? button.getId() : view.getId());
                if (list.size() > 1) {
                    id = ((C0072a) list.get(1)).b.getId();
                } else {
                    id = button.getId();
                }
                button.setNextFocusDownId(id);
            } else if (i == list.size() - 1) {
                button.setNextFocusUpId(((C0072a) list.get(i - 1)).b.getId());
                button.setNextFocusDownId(button.getId());
            } else {
                button.setNextFocusUpId(((C0072a) list.get(i - 1)).b.getId());
                button.setNextFocusDownId(((C0072a) list.get(i2)).b.getId());
            }
            j.b(button, button.getId());
            i = i2;
        }
    }

    public static final void a() {
        Integer num;
        Iterator<T> it = a.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((C0072a) it.next()).b.getHeight());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((C0072a) it.next()).b.getHeight());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            Iterator<T> it2 = a.iterator();
            while (it2.hasNext()) {
                Button button = ((C0072a) it2.next()).b;
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                layoutParams.height = iIntValue;
                button.setLayoutParams(layoutParams);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    public static List a(LinearLayout linearLayout, Button button, Button button2, Button button3, u uVar, Resources resources) {
        Triple triple;
        Triple triple2;
        int id;
        int iIntValue;
        C0150c c0150c;
        int iIntValue2;
        C0150c c0150c2;
        int iIntValue3;
        C0150c c0150c3;
        Intrinsics.checkNotNullParameter(linearLayout, "container");
        Intrinsics.checkNotNullParameter(button, "confirmButton");
        Intrinsics.checkNotNullParameter(button2, "acceptButton");
        Intrinsics.checkNotNullParameter(button3, "rejectButton");
        Intrinsics.checkNotNullParameter(resources, "resources");
        int i = 0;
        Integer triple3 = null;
        if (button.getVisibility() == 0) {
            if (uVar == null || (c0150c3 = uVar.L) == null) {
                iIntValue3 = 0;
            } else {
                int i2 = c0150c3.n;
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue3 = numValueOf.intValue();
                } else {
                    iIntValue3 = 0;
                }
            }
            triple = new Triple(Integer.valueOf(iIntValue3), button, Boolean.TRUE);
        } else {
            triple = null;
        }
        if (button2.getVisibility() == 0) {
            if (uVar == null || (c0150c2 = uVar.J) == null) {
                iIntValue2 = 0;
            } else {
                int i3 = c0150c2.n;
                Integer numValueOf2 = Integer.valueOf(i3);
                if (i3 < 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
            }
            triple2 = new Triple(Integer.valueOf(iIntValue2), button2, Boolean.FALSE);
        } else {
            triple2 = null;
        }
        if (button3.getVisibility() == 0) {
            if (uVar == null || (c0150c = uVar.K) == null) {
                iIntValue = 0;
            } else {
                int i4 = c0150c.n;
                triple3 = i4 >= 0 ? Integer.valueOf(i4) : null;
                if (triple3 != null) {
                    iIntValue = triple3.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            triple3 = new Triple(Integer.valueOf(iIntValue), button3, Boolean.FALSE);
        }
        List<Triple> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.listOfNotNull(new Triple[]{triple, triple2, triple3}), new b());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Triple triple4 : listSortedWith) {
            arrayList.add(new C0072a(((Number) triple4.component1()).intValue(), (Button) triple4.component2(), ((Boolean) triple4.component3()).booleanValue()));
        }
        a = arrayList;
        linearLayout.removeView(button);
        linearLayout.removeView(button2);
        linearLayout.removeView(button3);
        int i5 = 0;
        for (Object obj : a) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C0072a c0072a = (C0072a) obj;
            boolean z = i5 == a.size() - 1;
            c0072a.b.setMaxLines(3);
            c0072a.b.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(c0072a.b, i5, a(z, true, resources));
            i5 = i6;
        }
        if (!a.isEmpty()) {
            for (Object obj2 : a) {
                int i7 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Button button4 = ((C0072a) obj2).b;
                button4.setNextFocusDownId(button4.getId());
                if (i == 0) {
                    id = button4.getId();
                } else {
                    id = a.get(i - 1).b.getId();
                }
                j.a(button4, id);
                j.b(button4, i == a.size() - 1 ? button4.getId() : a.get(i7).b.getId());
                i = i7;
            }
        }
        linearLayout.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.b();
            }
        });
        return a;
    }

    public static LinearLayout.LayoutParams a(boolean z, boolean z2, Resources resources) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(z2 ? 0 : -1, -2);
        if (z2) {
            layoutParams.weight = 1.0f;
        }
        layoutParams.setMarginStart(0);
        layoutParams.topMargin = 0;
        layoutParams.setMarginEnd((!z2 || z) ? 0 : resources.getDimensionPixelSize(R$dimen.ot_margin_medium));
        layoutParams.bottomMargin = z2 ? 0 : resources.getDimensionPixelSize(R$dimen.ot_margin_medium);
        layoutParams.gravity = 16;
        return layoutParams;
    }

    public static void a(List list) {
        C0072a c0072a;
        Button button;
        Intrinsics.checkNotNullParameter(list, OTUXParamsKeys.OT_UX_BUTTONS);
        if (list.isEmpty() || (c0072a = (C0072a) CollectionsKt.firstOrNull(list)) == null || (button = c0072a.b) == null) {
            return;
        }
        button.requestFocus();
    }

    public static void a(LinearLayout linearLayout, List list, boolean z, Button button) {
        Intrinsics.checkNotNullParameter(linearLayout, "container");
        Intrinsics.checkNotNullParameter(list, OTUXParamsKeys.OT_UX_BUTTONS);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Button) ((Pair) obj).getFirst()).getVisibility() == 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            Button button2 = (Button) pair.component1();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            Integer numValueOf = Integer.valueOf(iIntValue2);
            if (iIntValue2 < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            arrayList2.add(new Triple(Integer.valueOf(iIntValue), button2, Boolean.FALSE));
        }
        List<Triple> listSortedWith = CollectionsKt.sortedWith(arrayList2, new com.onetrust.otpublishers.headless.cmp.ui.tv.b());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Triple triple : listSortedWith) {
            arrayList3.add(new C0072a(((Number) triple.component1()).intValue(), (Button) triple.component2(), false));
        }
        a = arrayList3;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            linearLayout.removeView((Button) ((Pair) it2.next()).component1());
        }
        int i = 0;
        for (Object obj2 : a) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C0072a c0072a = (C0072a) obj2;
            boolean z2 = true;
            if (i != a.size() - 1) {
                z2 = false;
            }
            c0072a.b.setMaxLines(3);
            c0072a.b.setEllipsize(TextUtils.TruncateAt.END);
            Button button3 = c0072a.b;
            Resources resources = linearLayout.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            linearLayout.addView(button3, i, a(z2, z, resources));
            i = i2;
        }
        if (z) {
            linearLayout.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.a$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    a.a();
                }
            });
        }
        if (z || button == null) {
            return;
        }
        a(a, button);
    }
}
