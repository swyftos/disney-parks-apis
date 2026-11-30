package com.disney.wdpro.support.section;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public abstract class SectionUpdateListenerAdapter<S extends RecyclerViewType> implements Section.SectionUpdateListener<S> {
    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemAndHeaderInserted(Section section, S item) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemAndHeaderRemoved(Section section, S item) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemInserted(Section section, S item) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemRemoved(Section section, S item) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemsAndHeaderInserted(Section section, List<S> items) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemsAndHeaderRemoved(Section section, List<S> items) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemsInserted(Section section, List<S> items) {
    }

    @Override // com.disney.wdpro.support.section.Section.SectionUpdateListener
    public void notifyItemsRemoved(Section section, List<S> items) {
    }
}
