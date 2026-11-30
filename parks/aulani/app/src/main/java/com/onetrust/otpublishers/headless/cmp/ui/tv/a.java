package com.onetrust.otpublishers.headless.cmp.ui.tv;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.k;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static List<C0034a> a = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.a$a, reason: collision with other inner class name */
    public static final class C0034a {
        public final int a;
        public final Button b;
        public final boolean c;

        public C0034a(int i, Button button, boolean z) {
            Intrinsics.checkNotNullParameter(button, "view");
            this.a = i;
            this.b = button;
            this.c = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0034a)) {
                return false;
            }
            C0034a c0034a = (C0034a) obj;
            return this.a == c0034a.a && Intrinsics.areEqual(this.b, c0034a.b) && this.c == c0034a.c;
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

    public static int b() {
        Button button;
        C0034a c0034a = (C0034a) CollectionsKt.firstOrNull(a);
        if (c0034a == null || (button = c0034a.b) == null) {
            return -1;
        }
        return button.getId();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    public static List a(ViewGroup viewGroup, Button button, Button button2, Button button3, View view, View view2, u uVar, Resources resources, Button button4) {
        Triple triple;
        Triple triple2;
        int iIntValue;
        C0202c c0202c;
        int iIntValue2;
        C0202c c0202c2;
        int iIntValue3;
        C0202c c0202c3;
        View view3 = button4;
        Intrinsics.checkNotNullParameter(viewGroup, "container");
        Intrinsics.checkNotNullParameter(button, "confirmButton");
        Intrinsics.checkNotNullParameter(button2, "acceptButton");
        Intrinsics.checkNotNullParameter(button3, "rejectButton");
        Intrinsics.checkNotNullParameter(view, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        Intrinsics.checkNotNullParameter(view2, "divider");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Integer triple3 = null;
        if (button.getVisibility() == 0) {
            if (uVar == null || (c0202c3 = uVar.N) == null) {
                iIntValue3 = 0;
            } else {
                int i = c0202c3.n;
                Integer numValueOf = Integer.valueOf(i);
                if (i < 0) {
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
            if (uVar == null || (c0202c2 = uVar.L) == null) {
                iIntValue2 = 0;
            } else {
                int i2 = c0202c2.n;
                Integer numValueOf2 = Integer.valueOf(i2);
                if (i2 < 0) {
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
            if (uVar == null || (c0202c = uVar.M) == null) {
                iIntValue = 0;
            } else {
                int i3 = c0202c.n;
                triple3 = i3 >= 0 ? Integer.valueOf(i3) : null;
                if (triple3 != null) {
                    iIntValue = triple3.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            triple3 = new Triple(Integer.valueOf(iIntValue), button3, Boolean.FALSE);
        }
        int i4 = 3;
        boolean z = true;
        List<Triple> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.listOfNotNull(new Triple[]{triple, triple2, triple3}), new c());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Triple triple4 : listSortedWith) {
            arrayList.add(new C0034a(((Number) triple4.component1()).intValue(), (Button) triple4.component2(), ((Boolean) triple4.component3()).booleanValue()));
        }
        a = arrayList;
        Iterator it = arrayList.iterator();
        int i5 = 0;
        while (true) {
            if (!it.hasNext()) {
                i5 = -1;
                break;
            }
            if (((C0034a) it.next()).c) {
                break;
            }
            i5++;
        }
        boolean z2 = a.size() > 1 && !(i5 > 0 && i5 < a.size() - 1);
        view2.setVisibility(z2 ? 0 : 8);
        viewGroup.removeView(view2);
        viewGroup.removeView(button2);
        viewGroup.removeView(button3);
        viewGroup.removeView(button);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, resources.getDimensionPixelSize(R.dimen.ot_tv_divider_height));
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.ot_margin_medium);
        int i6 = 0;
        for (Object obj : a) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C0034a c0034a = (C0034a) obj;
            boolean z3 = z;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.bottomMargin = resources.getDimensionPixelSize(R.dimen.ot_margin_medium);
            c0034a.b.setMaxLines(i4);
            c0034a.b.setEllipsize(TextUtils.TruncateAt.END);
            if (z2 && i5 == a.size() - 1 && i6 == i5) {
                viewGroup.addView(view2, layoutParams);
            }
            viewGroup.addView(c0034a.b, layoutParams2);
            if (z2 && c0034a.c && i6 < a.size() - 1) {
                viewGroup.addView(view2, layoutParams);
            }
            z = z3;
            i6 = i7;
            i4 = 3;
        }
        if (view3 == null || view3.getVisibility() != 0 || a.isEmpty()) {
            view3 = view;
        } else {
            view3.setNextFocusDownId(((C0034a) CollectionsKt.first(a)).b.getId());
            view3.setNextFocusUpId(view.getVisibility() == 0 ? view.getId() : view3.getId());
        }
        a(a, view3);
        return a;
    }

    public static void a(List list, View view) {
        int id;
        Intrinsics.checkNotNullParameter(list, "buttons");
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Button button = ((C0034a) obj).b;
            if (i == 0) {
                button.setNextFocusUpId((view == null || view.getVisibility() != 0) ? button.getId() : view.getId());
                if (list.size() > 1) {
                    id = ((C0034a) list.get(1)).b.getId();
                } else {
                    id = button.getId();
                }
                button.setNextFocusDownId(id);
            } else if (i == list.size() - 1) {
                button.setNextFocusUpId(((C0034a) list.get(i - 1)).b.getId());
                button.setNextFocusDownId(button.getId());
            } else {
                button.setNextFocusUpId(((C0034a) list.get(i - 1)).b.getId());
                button.setNextFocusDownId(((C0034a) list.get(i2)).b.getId());
            }
            k.b(button, button.getId());
            i = i2;
        }
    }

    public static final void a() {
        Integer num;
        Iterator<T> it = a.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((C0034a) it.next()).b.getHeight());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((C0034a) it.next()).b.getHeight());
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
                Button button = ((C0034a) it2.next()).b;
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                layoutParams.height = iIntValue;
                button.setLayoutParams(layoutParams);
            }
        }
    }

    public static void a(List list) {
        C0034a c0034a;
        Button button;
        Intrinsics.checkNotNullParameter(list, "buttons");
        if (list.isEmpty() || (c0034a = (C0034a) CollectionsKt.firstOrNull(list)) == null || (button = c0034a.b) == null) {
            return;
        }
        button.requestFocus();
    }

    public static void a(LinearLayout linearLayout, List list, boolean z, Button button) {
        Intrinsics.checkNotNullParameter(linearLayout, "container");
        Intrinsics.checkNotNullParameter(list, "buttons");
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
        List<Triple> listSortedWith = CollectionsKt.sortedWith(arrayList2, new b());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Triple triple : listSortedWith) {
            arrayList3.add(new C0034a(((Number) triple.component1()).intValue(), (Button) triple.component2(), false));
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
            C0034a c0034a = (C0034a) obj2;
            boolean z2 = i == a.size() - 1;
            c0034a.b.setMaxLines(3);
            c0034a.b.setEllipsize(TextUtils.TruncateAt.END);
            View view = c0034a.b;
            Resources resources = linearLayout.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (z) {
                layoutParams.weight = 1.0f;
            }
            layoutParams.setMarginStart(0);
            layoutParams.topMargin = 0;
            layoutParams.setMarginEnd((!z || z2) ? 0 : resources.getDimensionPixelSize(R.dimen.ot_margin_medium));
            layoutParams.bottomMargin = !z ? resources.getDimensionPixelSize(R.dimen.ot_margin_medium) : 0;
            layoutParams.gravity = 16;
            linearLayout.addView(view, i, layoutParams);
            i = i2;
        }
        if (z) {
            linearLayout.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.a$$ExternalSyntheticLambda0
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
