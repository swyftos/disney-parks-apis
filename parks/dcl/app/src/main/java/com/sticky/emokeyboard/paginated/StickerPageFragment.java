package com.sticky.emokeyboard.paginated;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.sticky.emokeyboard.EmoKeyboardView;
import com.sticky.emokeyboard.R$drawable;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.beans.Sticker;

/* JADX INFO: loaded from: classes6.dex */
public class StickerPageFragment extends KeyboardPageFragment {
    private EmoKeyboardView.OnStickerClickListener mOnStickerClickListener;

    public void setOnStickerClickListener(EmoKeyboardView.OnStickerClickListener onStickerClickListener) {
        this.mOnStickerClickListener = onStickerClickListener;
    }

    @Override // com.sticky.emokeyboard.paginated.KeyboardPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setAdapter(new StickerPageAdapter(dummyStickerList()));
    }

    private Sticker[] dummyStickerList() {
        return getCategory().getSortNumber().intValue() == 1 ? new Sticker[]{new Sticker(R$drawable.welcome_1_captain_mickey), new Sticker(R$drawable.welcome_2_calendar), new Sticker(R$drawable.welcome_3_deck_plans), new Sticker(R$drawable.welcome_4_dcl_ship)} : new Sticker[]{new Sticker(R$drawable.welcome_5_checkbacksoon_donald), new Sticker(R$drawable.welcome_5_checkbacksoon_goofy), new Sticker(R$drawable.welcome_5_checkbacksoon_mickey), new Sticker(R$drawable.welcome_5_checkbacksoon_minnie), new Sticker(R$drawable.welcome_5_checkbacksoon_pluto)};
    }

    private class StickerPageAdapter extends RecyclerView.Adapter<StickerHolder> {
        private Sticker[] stickerList;

        private StickerPageAdapter(Sticker[] stickerArr) {
            this.stickerList = stickerArr;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public StickerHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new StickerHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.sticker_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(StickerHolder stickerHolder, final int i) {
            ((ImageView) stickerHolder.itemView).setImageDrawable(StickerPageFragment.this.getResources().getDrawable(this.stickerList[i].getDrawable()));
            stickerHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.sticky.emokeyboard.paginated.StickerPageFragment.StickerPageAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (StickerPageFragment.this.mOnStickerClickListener != null) {
                        StickerPageFragment.this.mOnStickerClickListener.onStickerClick(StickerPageAdapter.this.stickerList[i]);
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            Sticker[] stickerArr = this.stickerList;
            if (stickerArr == null) {
                return 0;
            }
            return stickerArr.length;
        }
    }

    private static class StickerHolder extends RecyclerView.ViewHolder {
        public StickerHolder(View view) {
            super(view);
        }
    }
}
