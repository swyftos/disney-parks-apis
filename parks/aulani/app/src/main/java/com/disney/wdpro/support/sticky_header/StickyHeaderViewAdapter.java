package com.disney.wdpro.support.sticky_header;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.support.section.Section;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class StickyHeaderViewAdapter<T extends RecyclerViewType> extends GenericBaseRecyclerViewAdapter<T> implements StickyHeadersAdapter<RecyclerView.ViewHolder> {
    private final DelegateAdapter<? extends RecyclerView.ViewHolder, ? extends RecyclerViewType> stickyHeaderDelegateAdapter;

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public int getNextHeaderOffset() {
        return 0;
    }

    protected StickyHeaderViewAdapter(Map<Integer, DelegateAdapter> delegateAdapterMap, DelegateAdapter<? extends RecyclerView.ViewHolder, ? extends RecyclerViewType> stickyHeaderDelegateAdapter) {
        super(delegateAdapterMap);
        this.stickyHeaderDelegateAdapter = stickyHeaderDelegateAdapter;
    }

    public void setSectionsAndNotify(List<Section<T>> sections) {
        this.items.clear();
        for (Section<T> section : sections) {
            this.delegateAdapters.put(section.getViewType(), this.stickyHeaderDelegateAdapter);
            this.items.add(section);
            this.items.addAll(section.getItems());
        }
        notifyDataSetChanged();
    }

    public void setMixedItemsAndSectionsAndNotify(List<T> listItems) {
        this.items.clear();
        for (T t : listItems) {
            if (t instanceof Section) {
                Section section = (Section) t;
                this.delegateAdapters.put(section.getViewType(), this.stickyHeaderDelegateAdapter);
                this.items.add(section);
                this.items.addAll(section.getItems());
            } else {
                this.items.add(t);
            }
        }
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public int getHeaderType(int position) {
        final RecyclerViewType recyclerViewType = (RecyclerViewType) this.items.get(position);
        if (recyclerViewType instanceof Section) {
            return recyclerViewType.getViewType();
        }
        Optional optionalFindFirst = this.items.stream().filter(new Predicate() { // from class: com.disney.wdpro.support.sticky_header.StickyHeaderViewAdapter$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StickyHeaderViewAdapter.lambda$getHeaderType$0(recyclerViewType, (RecyclerViewType) obj);
            }
        }).findFirst();
        if (optionalFindFirst.isPresent()) {
            return ((RecyclerViewType) optionalFindFirst.get()).getViewType();
        }
        return -1;
    }

    static /* synthetic */ boolean lambda$getHeaderType$0(RecyclerViewType recyclerViewType, RecyclerViewType recyclerViewType2) {
        return (recyclerViewType2 instanceof Section) && ((Section) recyclerViewType2).getItems().contains(recyclerViewType);
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public boolean isHeader(int position) {
        return this.items.get(position) instanceof Section;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public void onBindStickyHeaderViewHolder(final RecyclerView.ViewHolder viewHolder, final int type) {
        getStickyHeaderViewType(type).ifPresent(new Consumer() { // from class: com.disney.wdpro.support.sticky_header.StickyHeaderViewAdapter$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.m132x303ef629(type, viewHolder, (RecyclerViewType) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindStickyHeaderViewHolder$1$com-disney-wdpro-support-sticky_header-StickyHeaderViewAdapter, reason: not valid java name */
    /* synthetic */ void m132x303ef629(int i, RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType) {
        ((StickyHeaderDelegateAdapter) Objects.requireNonNull((DelegateAdapter) this.delegateAdapters.get(i))).onBindStickyHeaderViewHolder(viewHolder, recyclerViewType);
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeadersAdapter
    public void onBindHeaderViewHolder(final RecyclerView.ViewHolder viewHolder, final int type) {
        getStickyHeaderViewType(type).ifPresent(new Consumer() { // from class: com.disney.wdpro.support.sticky_header.StickyHeaderViewAdapter$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.m131x88f0a631(type, viewHolder, (RecyclerViewType) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onBindHeaderViewHolder$2$com-disney-wdpro-support-sticky_header-StickyHeaderViewAdapter, reason: not valid java name */
    /* synthetic */ void m131x88f0a631(int i, RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType) {
        ((DelegateAdapter) this.delegateAdapters.get(i)).onBindViewHolder(viewHolder, recyclerViewType);
    }

    private Optional<T> getStickyHeaderViewType(final int type) {
        return this.items.stream().filter(new Predicate() { // from class: com.disney.wdpro.support.sticky_header.StickyHeaderViewAdapter$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StickyHeaderViewAdapter.lambda$getStickyHeaderViewType$3(type, (RecyclerViewType) obj);
            }
        }).findFirst();
    }

    static /* synthetic */ boolean lambda$getStickyHeaderViewType$3(int i, RecyclerViewType recyclerViewType) {
        return (recyclerViewType instanceof Section) && recyclerViewType.getViewType() == i;
    }
}
