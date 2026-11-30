package androidx.preference;

import android.R;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class h extends RecyclerView.h<l> implements Preference.b {
    private final PreferenceGroup a;
    private List<Preference> b;
    private List<Preference> c;
    private final List<c> d;
    private final Runnable f = new a();
    private final Handler e = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.i0();
        }
    }

    class b implements Preference.d {
        final /* synthetic */ PreferenceGroup a;

        b(PreferenceGroup preferenceGroup) {
            this.a = preferenceGroup;
        }

        @Override // androidx.preference.Preference.d
        public boolean a(Preference preference) {
            this.a.T0(Preference.DEFAULT_ORDER);
            h.this.T(preference);
            this.a.O0();
            return true;
        }
    }

    private static class c {
        int a;
        int b;
        String c;

        c(Preference preference) {
            this.c = preference.getClass().getName();
            this.a = preference.s();
            this.b = preference.F();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a == cVar.a && this.b == cVar.b && TextUtils.equals(this.c, cVar.c);
        }

        public int hashCode() {
            return ((((527 + this.a) * 31) + this.b) * 31) + this.c.hashCode();
        }
    }

    public h(PreferenceGroup preferenceGroup) {
        this.a = preferenceGroup;
        preferenceGroup.w0(this);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            setHasStableIds(((PreferenceScreen) preferenceGroup).W0());
        } else {
            setHasStableIds(true);
        }
        i0();
    }

    private androidx.preference.b b0(PreferenceGroup preferenceGroup, List<Preference> list) {
        androidx.preference.b bVar = new androidx.preference.b(preferenceGroup.j(), list, preferenceGroup.p());
        bVar.y0(new b(preferenceGroup));
        return bVar;
    }

    private List<Preference> c0(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iQ0 = preferenceGroup.Q0();
        int i = 0;
        for (int i2 = 0; i2 < iQ0; i2++) {
            Preference preferenceP0 = preferenceGroup.P0(i2);
            if (preferenceP0.L()) {
                if (!f0(preferenceGroup) || i < preferenceGroup.N0()) {
                    arrayList.add(preferenceP0);
                } else {
                    arrayList2.add(preferenceP0);
                }
                if (preferenceP0 instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceP0;
                    if (!preferenceGroup2.R0()) {
                        continue;
                    } else {
                        if (f0(preferenceGroup) && f0(preferenceGroup2)) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : c0(preferenceGroup2)) {
                            if (!f0(preferenceGroup) || i < preferenceGroup.N0()) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i++;
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        if (f0(preferenceGroup) && i > preferenceGroup.N0()) {
            arrayList.add(b0(preferenceGroup, arrayList2));
        }
        return arrayList;
    }

    private void d0(List<Preference> list, PreferenceGroup preferenceGroup) {
        preferenceGroup.V0();
        int iQ0 = preferenceGroup.Q0();
        for (int i = 0; i < iQ0; i++) {
            Preference preferenceP0 = preferenceGroup.P0(i);
            list.add(preferenceP0);
            c cVar = new c(preferenceP0);
            if (!this.d.contains(cVar)) {
                this.d.add(cVar);
            }
            if (preferenceP0 instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceP0;
                if (preferenceGroup2.R0()) {
                    d0(list, preferenceGroup2);
                }
            }
            preferenceP0.w0(this);
        }
    }

    private boolean f0(PreferenceGroup preferenceGroup) {
        return preferenceGroup.N0() != Integer.MAX_VALUE;
    }

    @Override // androidx.preference.Preference.b
    public void T(Preference preference) {
        this.e.removeCallbacks(this.f);
        this.e.post(this.f);
    }

    public Preference e0(int i) {
        if (i < 0 || i >= getItemCount()) {
            return null;
        }
        return this.c.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(l lVar, int i) {
        Preference preferenceE0 = e0(i);
        lVar.f();
        preferenceE0.S(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i) {
        if (hasStableIds()) {
            return e0(i).p();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i) {
        c cVar = new c(e0(i));
        int iIndexOf = this.d.indexOf(cVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.d.size();
        this.d.add(cVar);
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public l onCreateViewHolder(ViewGroup viewGroup, int i) {
        c cVar = this.d.get(i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, s.BackgroundStyle);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(s.BackgroundStyle_android_selectableItemBackground);
        if (drawable == null) {
            drawable = j.a.b(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(cVar.a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            r0.r0(viewInflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i2 = cVar.b;
            if (i2 != 0) {
                layoutInflaterFrom.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new l(viewInflate);
    }

    void i0() {
        Iterator<Preference> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().w0(null);
        }
        ArrayList arrayList = new ArrayList(this.b.size());
        this.b = arrayList;
        d0(arrayList, this.a);
        this.c = c0(this.a);
        j jVarA = this.a.A();
        if (jVarA != null) {
            jVarA.i();
        }
        notifyDataSetChanged();
        Iterator<Preference> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().d();
        }
    }

    @Override // androidx.preference.Preference.b
    public void n(Preference preference) {
        T(preference);
    }

    @Override // androidx.preference.Preference.b
    public void v(Preference preference) {
        int iIndexOf = this.c.indexOf(preference);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf, preference);
        }
    }
}
