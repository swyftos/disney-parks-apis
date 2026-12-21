package androidx.media3.ui;

import J0.I;
import M0.C1466a;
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
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p267u5.AbstractC5173t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f20987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f20988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckedTextView f20989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f20990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<I.a> f20991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<J0.F, J0.G> f20992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20993h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20994i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private M1.q f20995j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckedTextView[][] f20996k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f20997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Comparator<c> f20998m;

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
        public final I.a f21000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21001b;

        public c(I.a aVar, int i10) {
            this.f21000a = aVar;
            this.f21001b = i10;
        }

        public J0.r a() {
            return this.f21000a.b(this.f21001b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static Map<J0.F, J0.G> b(Map<J0.F, J0.G> map, List<I.a> list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            J0.G g10 = map.get(list.get(i10).a());
            if (g10 != null && (z10 || map2.isEmpty())) {
                map2.put(g10.f3173a, g10);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(View view) {
        if (view == this.f20988c) {
            e();
        } else if (view == this.f20989d) {
            d();
        } else {
            f(view);
        }
        i();
    }

    private void d() {
        this.f20997l = false;
        this.f20992g.clear();
    }

    private void e() {
        this.f20997l = true;
        this.f20992g.clear();
    }

    private void f(View view) {
        this.f20997l = false;
        c cVar = (c) C1466a.e(view.getTag());
        J0.F fA = cVar.f21000a.a();
        int i10 = cVar.f21001b;
        J0.G g10 = this.f20992g.get(fA);
        if (g10 == null) {
            if (!this.f20994i && this.f20992g.size() > 0) {
                this.f20992g.clear();
            }
            this.f20992g.put(fA, new J0.G(fA, AbstractC5173t.C(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(g10.f3174b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zG = g(cVar.f21000a);
        boolean z10 = zG || h();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f20992g.remove(fA);
                return;
            } else {
                this.f20992g.put(fA, new J0.G(fA, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zG) {
            this.f20992g.put(fA, new J0.G(fA, AbstractC5173t.C(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f20992g.put(fA, new J0.G(fA, arrayList));
        }
    }

    private boolean g(I.a aVar) {
        return this.f20993h && aVar.d();
    }

    private boolean h() {
        return this.f20994i && this.f20991f.size() > 1;
    }

    private void i() {
        this.f20988c.setChecked(this.f20997l);
        this.f20989d.setChecked(!this.f20997l && this.f20992g.size() == 0);
        for (int i10 = 0; i10 < this.f20996k.length; i10++) {
            J0.G g10 = this.f20992g.get(this.f20991f.get(i10).a());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f20996k[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (g10 != null) {
                        this.f20996k[i10][i11].setChecked(g10.f3174b.contains(Integer.valueOf(((c) C1466a.e(checkedTextViewArr[i11].getTag())).f21001b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    private void j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f20991f.isEmpty()) {
            this.f20988c.setEnabled(false);
            this.f20989d.setEnabled(false);
            return;
        }
        this.f20988c.setEnabled(true);
        this.f20989d.setEnabled(true);
        this.f20996k = new CheckedTextView[this.f20991f.size()][];
        boolean zH = h();
        for (int i10 = 0; i10 < this.f20991f.size(); i10++) {
            I.a aVar = this.f20991f.get(i10);
            boolean zG = g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f20996k;
            int i11 = aVar.f3281a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < aVar.f3281a; i12++) {
                cVarArr[i12] = new c(aVar, i12);
            }
            Comparator<c> comparator = this.f20998m;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f20987b.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f20987b.inflate((zG || zH) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f20986a);
                checkedTextView.setText(this.f20995j.a(cVarArr[i13].a()));
                checkedTextView.setTag(cVarArr[i13]);
                if (aVar.h(i13)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f20990e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f20996k[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        i();
    }

    public boolean getIsDisabled() {
        return this.f20997l;
    }

    public Map<J0.F, J0.G> getOverrides() {
        return this.f20992g;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f20993h != z10) {
            this.f20993h = z10;
            j();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f20994i != z10) {
            this.f20994i = z10;
            if (!z10 && this.f20992g.size() > 1) {
                Map<J0.F, J0.G> mapB = b(this.f20992g, this.f20991f, false);
                this.f20992g.clear();
                this.f20992g.putAll(mapB);
            }
            j();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f20988c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(M1.q qVar) {
        this.f20995j = (M1.q) C1466a.e(qVar);
        j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f20986a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f20987b = layoutInflaterFrom;
        b bVar = new b();
        this.f20990e = bVar;
        this.f20995j = new M1.d(getResources());
        this.f20991f = new ArrayList();
        this.f20992g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f20988c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R$string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R$layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f20989d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R$string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}
