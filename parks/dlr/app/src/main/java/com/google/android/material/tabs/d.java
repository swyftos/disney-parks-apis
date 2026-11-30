package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class d {
    private final TabLayout a;
    private final ViewPager2 b;
    private final boolean c;
    private final boolean d;
    private final b e;
    private RecyclerView.h<?> f;
    private boolean g;
    private c h;
    private TabLayout.d i;
    private RecyclerView.j j;

    private class a extends RecyclerView.j {
        a() {
        }

        public void onChanged() {
            d.this.b();
        }

        public void onItemRangeChanged(int i, int i2) {
            d.this.b();
        }

        public void onItemRangeInserted(int i, int i2) {
            d.this.b();
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
            d.this.b();
        }

        public void onItemRangeRemoved(int i, int i2) {
            d.this.b();
        }

        public void onItemRangeChanged(int i, int i2, Object obj) {
            d.this.b();
        }
    }

    public interface b {
        void onConfigureTab(TabLayout.f fVar, int i);
    }

    private static class c extends ViewPager2.i {
        private final WeakReference<TabLayout> a;
        private int b;
        private int c;

        c(TabLayout tabLayout) {
            this.a = new WeakReference<>(tabLayout);
            a();
        }

        void a() {
            this.c = 0;
            this.b = 0;
        }

        public void onPageScrollStateChanged(int i) {
            this.b = this.c;
            this.c = i;
            TabLayout tabLayout = this.a.get();
            if (tabLayout != null) {
                tabLayout.updateViewPagerScrollState(this.c);
            }
        }

        public void onPageScrolled(int i, float f, int i2) {
            TabLayout tabLayout = this.a.get();
            if (tabLayout != null) {
                int i3 = this.c;
                boolean z = true;
                if (i3 == 2 && this.b != 1) {
                    z = false;
                }
                if (i3 == 2 && this.b == 0) {
                    z = false;
                }
                tabLayout.setScrollPosition(i, f, z, z, false);
            }
        }

        public void onPageSelected(int i) {
            TabLayout tabLayout = this.a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.c;
            tabLayout.selectTab(tabLayout.getTabAt(i), i2 == 0 || (i2 == 2 && this.b == 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.d$d, reason: collision with other inner class name */
    private static class C0019d implements TabLayout.d {
        private final ViewPager2 a;
        private final boolean b;

        C0019d(ViewPager2 viewPager2, boolean z) {
            this.a = viewPager2;
            this.b = z;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(TabLayout.f fVar) {
            this.a.m(fVar.g(), this.b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(TabLayout.f fVar) {
        }
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, b bVar) {
        this(tabLayout, viewPager2, true, bVar);
    }

    public void a() {
        if (this.g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.h<?> adapter = this.b.getAdapter();
        this.f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.g = true;
        c cVar = new c(this.a);
        this.h = cVar;
        this.b.j(cVar);
        C0019d c0019d = new C0019d(this.b, this.d);
        this.i = c0019d;
        this.a.addOnTabSelectedListener((TabLayout.d) c0019d);
        if (this.c) {
            a aVar = new a();
            this.j = aVar;
            this.f.registerAdapterDataObserver(aVar);
        }
        b();
        this.a.setScrollPosition(this.b.getCurrentItem(), BitmapDescriptorFactory.HUE_RED, true);
    }

    void b() {
        this.a.removeAllTabs();
        RecyclerView.h<?> hVar = this.f;
        if (hVar != null) {
            int itemCount = hVar.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                TabLayout.f fVarNewTab = this.a.newTab();
                this.e.onConfigureTab(fVarNewTab, i);
                this.a.addTab(fVarNewTab, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.b.getCurrentItem(), this.a.getTabCount() - 1);
                if (iMin != this.a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.a;
                    tabLayout.selectTab(tabLayout.getTabAt(iMin));
                }
            }
        }
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, boolean z, b bVar) {
        this(tabLayout, viewPager2, z, true, bVar);
    }

    public d(TabLayout tabLayout, ViewPager2 viewPager2, boolean z, boolean z2, b bVar) {
        this.a = tabLayout;
        this.b = viewPager2;
        this.c = z;
        this.d = z2;
        this.e = bVar;
    }
}
