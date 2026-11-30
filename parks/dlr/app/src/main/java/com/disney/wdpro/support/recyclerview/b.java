package com.disney.wdpro.support.recyclerview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.support.views.n;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class b extends c {
    private static final int DOUBLE_TAP_PROTECTION = 200;
    private final f clickNavigationEntryProvider;
    private final d recyclerViewAnalyticsModelProvider;

    class a extends n {
        final /* synthetic */ com.disney.wdpro.commons.adapter.g val$item;
        final /* synthetic */ e val$recyclerViewClickListener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j, com.disney.wdpro.commons.adapter.g gVar, e eVar) {
            super(j);
            this.val$item = gVar;
            this.val$recyclerViewClickListener = eVar;
        }

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View view) {
            m cardAnalyticsModel;
            NavigationEntry navigationEntry = b.this.clickNavigationEntryProvider.getNavigationEntry(this.val$item);
            if (navigationEntry != null) {
                this.val$recyclerViewClickListener.onItemClicked(navigationEntry, this.val$item);
                if (b.this.recyclerViewAnalyticsModelProvider == null || (cardAnalyticsModel = b.this.recyclerViewAnalyticsModelProvider.getCardAnalyticsModel(this.val$item)) == null) {
                    return;
                }
                this.val$recyclerViewClickListener.onAnalyticsModelFired(cardAnalyticsModel);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.recyclerview.b$b, reason: collision with other inner class name */
    public static class C0017b {
        private f clickNavigationEntryProvider;
        private final com.disney.wdpro.commons.adapter.c delegateAdapter;
        private d recyclerViewAnalyticsModelProvider;

        public C0017b(com.disney.wdpro.commons.adapter.c cVar) {
            this.delegateAdapter = cVar;
        }

        public b d() {
            return new b(this);
        }

        public C0017b e(d dVar) {
            this.recyclerViewAnalyticsModelProvider = dVar;
            return this;
        }

        public C0017b f(f fVar) {
            this.clickNavigationEntryProvider = fVar;
            return this;
        }
    }

    public b(C0017b c0017b) {
        super(c0017b.delegateAdapter);
        this.clickNavigationEntryProvider = c0017b.clickNavigationEntryProvider;
        this.recyclerViewAnalyticsModelProvider = c0017b.recyclerViewAnalyticsModelProvider;
    }

    @Override // com.disney.wdpro.support.recyclerview.c
    public void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar) {
        super.onBindViewHolder(g0Var, gVar);
        g0Var.itemView.setOnClickListener(null);
        if (this.clickNavigationEntryProvider != null) {
            g0Var.itemView.setOnClickListener(new a(200L, gVar, h.d(g0Var)));
        }
    }
}
