package com.disney.wdpro.support.sticky_header;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes12.dex */
public abstract class k<T extends com.disney.wdpro.commons.adapter.g> extends com.disney.wdpro.commons.adapter.e<T> implements l<RecyclerView.g0> {
    private final com.disney.wdpro.commons.adapter.c<? extends RecyclerView.g0, ? extends com.disney.wdpro.commons.adapter.g> stickyHeaderDelegateAdapter;

    protected k(Map<Integer, com.disney.wdpro.commons.adapter.c> map, com.disney.wdpro.commons.adapter.c<? extends RecyclerView.g0, ? extends com.disney.wdpro.commons.adapter.g> cVar) {
        super(map);
        this.stickyHeaderDelegateAdapter = cVar;
    }

    public static /* synthetic */ boolean b0(com.disney.wdpro.commons.adapter.g gVar, com.disney.wdpro.commons.adapter.g gVar2) {
        return (gVar2 instanceof com.disney.wdpro.support.section.e) && ((com.disney.wdpro.support.section.e) gVar2).getItems().contains(gVar);
    }

    public static /* synthetic */ boolean c0(int i, com.disney.wdpro.commons.adapter.g gVar) {
        return (gVar instanceof com.disney.wdpro.support.section.e) && gVar.getViewType() == i;
    }

    private Optional<T> getStickyHeaderViewType(final int i) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.stream().filter(new Predicate() { // from class: com.disney.wdpro.support.sticky_header.j
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return k.c0(i, (com.disney.wdpro.commons.adapter.g) obj);
            }
        }).findFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindHeaderViewHolder$2(int i, RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar) {
        ((com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(i)).onBindViewHolder(g0Var, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindStickyHeaderViewHolder$1(int i, RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar) {
        com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.e(i);
        Objects.requireNonNull(cVar);
        ((f) cVar).onBindStickyHeaderViewHolder(g0Var, gVar);
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public int getHeaderType(int i) {
        final com.disney.wdpro.commons.adapter.g gVar = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
        if (gVar instanceof com.disney.wdpro.support.section.e) {
            return gVar.getViewType();
        }
        Optional optionalFindFirst = ((com.disney.wdpro.commons.adapter.e) this).items.stream().filter(new Predicate() { // from class: com.disney.wdpro.support.sticky_header.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return k.b0(gVar, (com.disney.wdpro.commons.adapter.g) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return ((com.disney.wdpro.commons.adapter.g) optionalFindFirst.get()).getViewType();
        }
        return -1;
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public int getNextHeaderOffset() {
        return 0;
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public boolean isHeader(int i) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.get(i) instanceof com.disney.wdpro.support.section.e;
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public void onBindHeaderViewHolder(final RecyclerView.g0 g0Var, final int i) {
        getStickyHeaderViewType(i).ifPresent(new Consumer() { // from class: com.disney.wdpro.support.sticky_header.i
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$onBindHeaderViewHolder$2(i, g0Var, (com.disney.wdpro.commons.adapter.g) obj);
            }
        });
    }

    @Override // com.disney.wdpro.support.sticky_header.l
    public void onBindStickyHeaderViewHolder(final RecyclerView.g0 g0Var, final int i) {
        getStickyHeaderViewType(i).ifPresent(new Consumer() { // from class: com.disney.wdpro.support.sticky_header.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$onBindStickyHeaderViewHolder$1(i, g0Var, (com.disney.wdpro.commons.adapter.g) obj);
            }
        });
    }

    public void setMixedItemsAndSectionsAndNotify(List<T> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        for (T t : list) {
            if (t instanceof com.disney.wdpro.support.section.e) {
                com.disney.wdpro.support.section.e eVar = (com.disney.wdpro.support.section.e) t;
                ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(eVar.getViewType(), this.stickyHeaderDelegateAdapter);
                ((com.disney.wdpro.commons.adapter.e) this).items.add(eVar);
                ((com.disney.wdpro.commons.adapter.e) this).items.addAll(eVar.getItems());
            } else {
                ((com.disney.wdpro.commons.adapter.e) this).items.add(t);
            }
        }
        notifyDataSetChanged();
    }

    public void setSectionsAndNotify(List<com.disney.wdpro.support.section.e<T>> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        for (com.disney.wdpro.support.section.e<T> eVar : list) {
            ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(eVar.getViewType(), this.stickyHeaderDelegateAdapter);
            ((com.disney.wdpro.commons.adapter.e) this).items.add(eVar);
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(eVar.getItems());
        }
        notifyDataSetChanged();
    }
}
