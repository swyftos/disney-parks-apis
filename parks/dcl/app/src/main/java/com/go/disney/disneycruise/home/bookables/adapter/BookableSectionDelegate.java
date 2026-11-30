package com.go.disney.disneycruise.home.bookables.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.home.HomeScreenContent;
import com.go.disney.disneycruise.home.bookables.view.BookableTileView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class BookableSectionDelegate implements DelegateAdapter<ViewHolder, HomeScreenContent.Bookables.Section> {
    private final BookableTileDelegate.OnBookableTileClickListener listener;

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, RecyclerViewType recyclerViewType, List list) {
        super.onBindViewHolder(viewHolder, recyclerViewType, list);
    }

    public BookableSectionDelegate(BookableTileDelegate.OnBookableTileClickListener onBookableTileClickListener) {
        this.listener = onBookableTileClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder viewHolder, HomeScreenContent.Bookables.Section section) {
        viewHolder.bind(section);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView bookableSectionDescription;
        private final TextView bookableSectionTitle;
        private final BookableTileView bookableTileView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.bookable_section_view, viewGroup, false));
            this.bookableSectionTitle = (TextView) this.itemView.findViewById(R$id.bookable_section_title);
            this.bookableSectionDescription = (TextView) this.itemView.findViewById(R$id.bookable_section_description);
            BookableTileView bookableTileView = (BookableTileView) this.itemView.findViewById(R$id.bookable_tiles);
            this.bookableTileView = bookableTileView;
            bookableTileView.setOnInteractionListener(BookableSectionDelegate.this.listener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(HomeScreenContent.Bookables.Section section) {
            this.bookableSectionTitle.setText(section.getTitle());
            this.bookableSectionDescription.setText(section.getDescription());
            this.bookableTileView.setBookableTiles(HomeScreenContent.Bookables.Section.Tile.INSTANCE.getValidTiles(section.getTiles()));
        }
    }
}
