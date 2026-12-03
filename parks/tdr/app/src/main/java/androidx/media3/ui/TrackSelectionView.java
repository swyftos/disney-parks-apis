package androidx.media3.ui;

import K0.I;
import N0.C0574a;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f11635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f11636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckedTextView f11637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f11638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<I.a> f11639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<K0.F, K0.G> f11640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private N1.q f11643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckedTextView[][] f11644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Comparator<c> f11646m;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.c(view);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I.a f11648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11649b;

        public c(I.a aVar, int i5) {
            this.f11648a = aVar;
            this.f11649b = i5;
        }

        public K0.r a() {
            return this.f11648a.b(this.f11649b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static Map<K0.F, K0.G> b(Map<K0.F, K0.G> map, List<I.a> list, boolean z4) {
        HashMap map2 = new HashMap();
        for (int i5 = 0; i5 < list.size(); i5++) {
            K0.G g5 = map.get(list.get(i5).a());
            if (g5 != null && (z4 || map2.isEmpty())) {
                map2.put(g5.f1618a, g5);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(View view) {
        if (view == this.f11636c) {
            e();
        } else if (view == this.f11637d) {
            d();
        } else {
            f(view);
        }
        i();
    }

    private void d() {
        this.f11645l = false;
        this.f11640g.clear();
    }

    private void e() {
        this.f11645l = true;
        this.f11640g.clear();
    }

    private void f(View view) {
        this.f11645l = false;
        c cVar = (c) C0574a.e(view.getTag());
        K0.F fA = cVar.f11648a.a();
        int i5 = cVar.f11649b;
        K0.G g5 = this.f11640g.get(fA);
        if (g5 == null) {
            if (!this.f11642i && this.f11640g.size() > 0) {
                this.f11640g.clear();
            }
            this.f11640g.put(fA, new K0.G(fA, v5.t.C(Integer.valueOf(i5))));
            return;
        }
        ArrayList arrayList = new ArrayList((Collection) g5.f1619b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zG = g(cVar.f11648a);
        boolean z4 = zG || h();
        if (zIsChecked && z4) {
            arrayList.remove(Integer.valueOf(i5));
            if (arrayList.isEmpty()) {
                this.f11640g.remove(fA);
                return;
            } else {
                this.f11640g.put(fA, new K0.G(fA, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zG) {
            this.f11640g.put(fA, new K0.G(fA, v5.t.C(Integer.valueOf(i5))));
        } else {
            arrayList.add(Integer.valueOf(i5));
            this.f11640g.put(fA, new K0.G(fA, arrayList));
        }
    }

    private boolean g(I.a aVar) {
        return this.f11641h && aVar.d();
    }

    private boolean h() {
        return this.f11642i && this.f11639f.size() > 1;
    }

    private void i() {
        this.f11636c.setChecked(this.f11645l);
        this.f11637d.setChecked(!this.f11645l && this.f11640g.size() == 0);
        for (int i5 = 0; i5 < this.f11644k.length; i5++) {
            K0.G g5 = this.f11640g.get(this.f11639f.get(i5).a());
            int i6 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f11644k[i5];
                if (i6 < checkedTextViewArr.length) {
                    if (g5 != null) {
                        this.f11644k[i5][i6].setChecked(g5.f1619b.contains(Integer.valueOf(((c) C0574a.e(checkedTextViewArr[i6].getTag())).f11649b)));
                    } else {
                        checkedTextViewArr[i6].setChecked(false);
                    }
                    i6++;
                }
            }
        }
    }

    private void j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f11639f.isEmpty()) {
            this.f11636c.setEnabled(false);
            this.f11637d.setEnabled(false);
            return;
        }
        this.f11636c.setEnabled(true);
        this.f11637d.setEnabled(true);
        this.f11644k = new CheckedTextView[this.f11639f.size()][];
        boolean zH = h();
        for (int i5 = 0; i5 < this.f11639f.size(); i5++) {
            I.a aVar = this.f11639f.get(i5);
            boolean zG = g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f11644k;
            int i6 = aVar.f1726a;
            checkedTextViewArr[i5] = new CheckedTextView[i6];
            c[] cVarArr = new c[i6];
            for (int i7 = 0; i7 < aVar.f1726a; i7++) {
                cVarArr[i7] = new c(aVar, i7);
            }
            Comparator<c> comparator = this.f11646m;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i8 = 0; i8 < i6; i8++) {
                if (i8 == 0) {
                    addView(this.f11635b.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f11635b.inflate((zG || zH) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f11634a);
                checkedTextView.setText(this.f11643j.a(cVarArr[i8].a()));
                checkedTextView.setTag(cVarArr[i8]);
                if (aVar.h(i8)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f11638e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f11644k[i5][i8] = checkedTextView;
                addView(checkedTextView);
            }
        }
        i();
    }

    public boolean getIsDisabled() {
        return this.f11645l;
    }

    public Map<K0.F, K0.G> getOverrides() {
        return this.f11640g;
    }

    public void setAllowAdaptiveSelections(boolean z4) {
        if (this.f11641h != z4) {
            this.f11641h = z4;
            j();
        }
    }

    public void setAllowMultipleOverrides(boolean z4) {
        if (this.f11642i != z4) {
            this.f11642i = z4;
            if (!z4 && this.f11640g.size() > 1) {
                Map<K0.F, K0.G> mapB = b(this.f11640g, this.f11639f, false);
                this.f11640g.clear();
                this.f11640g.putAll(mapB);
            }
            j();
        }
    }

    public void setShowDisableOption(boolean z4) {
        this.f11636c.setVisibility(z4 ? 0 : 8);
    }

    public void setTrackNameProvider(N1.q qVar) {
        this.f11643j = (N1.q) C0574a.e(qVar);
        j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f11634a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f11635b = layoutInflaterFrom;
        b bVar = new b();
        this.f11638e = bVar;
        this.f11643j = new N1.d(getResources());
        this.f11639f = new ArrayList();
        this.f11640g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f11636c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R$string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f11637d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R$string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
