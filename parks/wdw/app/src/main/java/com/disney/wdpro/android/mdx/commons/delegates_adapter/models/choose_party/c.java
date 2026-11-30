package com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party;

import android.content.Context;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.s;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public class c<T extends g> implements g {
    private final a adapter;
    private final Comparator<T> comparator;
    private List<T> items;
    private final int viewType;

    public interface a {
        void M(c cVar);

        void V(c cVar);

        void e(g gVar);

        void g(g gVar);
    }

    public c(Context context, a aVar, int i, Comparator<T> comparator) {
        s.t(aVar, "The adapter can not be null");
        s.t(context, "The context can not be null");
        s.t(comparator, "The comparator can not be null");
        this.viewType = i;
        this.comparator = comparator;
        this.adapter = aVar;
        this.items = q1.i();
    }

    private List<T> l(Collection<T> collection) {
        return q1.j(g0.q(collection).x(this.comparator));
    }

    public boolean a(T t) {
        if (this.items.contains(t)) {
            return false;
        }
        boolean zI = i();
        this.items.add(t);
        this.items = l(this.items);
        return zI;
    }

    public void b(List<T> list) {
        this.items.addAll(list);
        this.items = l(this.items);
    }

    public void c(T t) {
        if (this.items.contains(t)) {
            return;
        }
        if (a(t)) {
            this.adapter.V(this);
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

    public int g(T t) {
        return this.items.indexOf(t);
    }

    public int getViewType() {
        return this.viewType;
    }

    public void h(Collection<T> collection) {
        d();
        this.items.addAll(l(collection));
    }

    public boolean i() {
        return this.items.isEmpty();
    }

    public void j(T t) {
        this.items.remove(t);
        if (i()) {
            this.adapter.M(this);
        } else {
            this.adapter.e(t);
        }
    }

    public int k() {
        return this.items.size();
    }
}
