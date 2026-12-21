package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.internal.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CheckableGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a<T extends h<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, T> f31140a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Integer> f31141b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f31142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f31143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31144e;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CheckableGroup.java */
    class C0299a implements h.a<T> {
        C0299a() {
        }

        @Override // com.google.android.material.internal.h.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(T t10, boolean z10) {
            if (!z10) {
                a aVar = a.this;
                if (!aVar.r(t10, aVar.f31144e)) {
                    return;
                }
            } else if (!a.this.g(t10)) {
                return;
            }
            a.this.m();
        }
    }

    /* JADX INFO: compiled from: CheckableGroup.java */
    public interface b {
        void a(Set<Integer> set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(h<T> hVar) {
        int id = hVar.getId();
        if (this.f31141b.contains(Integer.valueOf(id))) {
            return false;
        }
        T t10 = this.f31140a.get(Integer.valueOf(k()));
        if (t10 != null) {
            r(t10, false);
        }
        boolean zAdd = this.f31141b.add(Integer.valueOf(id));
        if (!hVar.isChecked()) {
            hVar.setChecked(true);
        }
        return zAdd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        b bVar = this.f31142c;
        if (bVar != null) {
            bVar.a(i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(h<T> hVar, boolean z10) {
        int id = hVar.getId();
        if (!this.f31141b.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z10 && this.f31141b.size() == 1 && this.f31141b.contains(Integer.valueOf(id))) {
            hVar.setChecked(true);
            return false;
        }
        boolean zRemove = this.f31141b.remove(Integer.valueOf(id));
        if (hVar.isChecked()) {
            hVar.setChecked(false);
        }
        return zRemove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(T t10) {
        this.f31140a.put(Integer.valueOf(t10.getId()), t10);
        if (t10.isChecked()) {
            g(t10);
        }
        t10.setInternalOnCheckedChangeListener(new C0299a());
    }

    public void f(int i10) {
        T t10 = this.f31140a.get(Integer.valueOf(i10));
        if (t10 != null && g(t10)) {
            m();
        }
    }

    public void h() {
        boolean zIsEmpty = this.f31141b.isEmpty();
        Iterator<T> it = this.f31140a.values().iterator();
        while (it.hasNext()) {
            r(it.next(), false);
        }
        if (zIsEmpty) {
            return;
        }
        m();
    }

    public Set<Integer> i() {
        return new HashSet(this.f31141b);
    }

    public List<Integer> j(ViewGroup viewGroup) {
        Set<Integer> setI = i();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof h) && setI.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int k() {
        if (!this.f31143d || this.f31141b.isEmpty()) {
            return -1;
        }
        return this.f31141b.iterator().next().intValue();
    }

    public boolean l() {
        return this.f31143d;
    }

    public void n(T t10) {
        t10.setInternalOnCheckedChangeListener(null);
        this.f31140a.remove(Integer.valueOf(t10.getId()));
        this.f31141b.remove(Integer.valueOf(t10.getId()));
    }

    public void o(b bVar) {
        this.f31142c = bVar;
    }

    public void p(boolean z10) {
        this.f31144e = z10;
    }

    public void q(boolean z10) {
        if (this.f31143d != z10) {
            this.f31143d = z10;
            h();
        }
    }
}
