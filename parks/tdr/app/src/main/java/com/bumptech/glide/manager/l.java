package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p005lifecycle.AbstractC0862h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: LifecycleRequestManagerRetriever.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<AbstractC0862h, com.bumptech.glide.k> f16007a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n.b f16008b;

    /* JADX INFO: compiled from: LifecycleRequestManagerRetriever.java */
    private final class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FragmentManager f16011a;

        b(FragmentManager fragmentManager) {
            this.f16011a = fragmentManager;
        }

        private void b(FragmentManager fragmentManager, Set<com.bumptech.glide.k> set) {
            List<Fragment> listB0 = fragmentManager.B0();
            int size = listB0.size();
            for (int i5 = 0; i5 < size; i5++) {
                Fragment fragment = listB0.get(i5);
                b(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.k kVarA = l.this.a(fragment.getLifecycle());
                if (kVarA != null) {
                    set.add(kVarA);
                }
            }
        }

        @Override // com.bumptech.glide.manager.o
        public Set<com.bumptech.glide.k> a() {
            HashSet hashSet = new HashSet();
            b(this.f16011a, hashSet);
            return hashSet;
        }
    }

    l(n.b bVar) {
        this.f16008b = bVar;
    }

    com.bumptech.glide.k a(AbstractC0862h abstractC0862h) {
        R3.l.b();
        return this.f16007a.get(abstractC0862h);
    }

    com.bumptech.glide.k b(Context context, com.bumptech.glide.c cVar, AbstractC0862h abstractC0862h, FragmentManager fragmentManager, boolean z4) {
        R3.l.b();
        com.bumptech.glide.k kVarA = a(abstractC0862h);
        if (kVarA != null) {
            return kVarA;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(abstractC0862h);
        com.bumptech.glide.k kVarA2 = this.f16008b.a(cVar, lifecycleLifecycle, new b(fragmentManager), context);
        this.f16007a.put(abstractC0862h, kVarA2);
        lifecycleLifecycle.b(new a(abstractC0862h));
        if (z4) {
            kVarA2.o();
        }
        return kVarA2;
    }

    /* JADX INFO: compiled from: LifecycleRequestManagerRetriever.java */
    class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0862h f16009a;

        a(AbstractC0862h abstractC0862h) {
            this.f16009a = abstractC0862h;
        }

        @Override // com.bumptech.glide.manager.k
        public void r() {
            l.this.f16007a.remove(this.f16009a);
        }

        @Override // com.bumptech.glide.manager.k
        public void o() {
        }

        @Override // com.bumptech.glide.manager.k
        public void w() {
        }
    }
}
