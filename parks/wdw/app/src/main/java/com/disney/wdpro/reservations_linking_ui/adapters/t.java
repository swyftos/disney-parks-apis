package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class t<T extends com.disney.wdpro.commons.adapter.g> implements com.disney.wdpro.commons.adapter.g {
    private final a adapter;
    private final Comparator<T> comparator;
    private List<T> items;
    private final int viewType;

    public interface a {
        void F(t tVar);

        void I(t tVar);

        void e(com.disney.wdpro.commons.adapter.g gVar);

        void g(com.disney.wdpro.commons.adapter.g gVar);
    }

    public t(Context context, a aVar, int i, Comparator<T> comparator) {
        com.google.common.base.s.t(aVar, "The adapter can not be null");
        com.google.common.base.s.t(context, "The context can not be null");
        com.google.common.base.s.t(comparator, "The comparator can not be null");
        this.viewType = i;
        this.comparator = comparator;
        this.adapter = aVar;
        this.items = q1.i();
    }

    private List<T> m(Collection<T> collection) {
        return q1.j(g0.q(collection).x(this.comparator));
    }

    public boolean a(T t) {
        if (this.items.contains(t)) {
            return false;
        }
        boolean zJ = j();
        this.items.add(t);
        this.items = m(this.items);
        return zJ;
    }

    public void b(List<T> list) {
        this.items.addAll(list);
        this.items = m(this.items);
    }

    public void c(T t) {
        if (this.items.contains(t)) {
            return;
        }
        if (a(t)) {
            this.adapter.F(this);
        } else {
            this.adapter.g(t);
        }
    }

    public void d() {
        this.items.clear();
    }

    public boolean e(T t) {
        return this.items.contains(t);
    }

    public List<T> f() {
        return this.items;
    }

    public T g() {
        return f().get(l() - 1);
    }

    public int getViewType() {
        return this.viewType;
    }

    public int h(T t) {
        return this.items.indexOf(t);
    }

    public void i(Collection<T> collection) {
        d();
        this.items.addAll(m(collection));
    }

    public boolean j() {
        return this.items.isEmpty();
    }

    public void k(T t) {
        this.items.remove(t);
        if (j()) {
            this.adapter.I(this);
        } else {
            this.adapter.e(t);
        }
    }

    public int l() {
        return this.items.size();
    }
}
