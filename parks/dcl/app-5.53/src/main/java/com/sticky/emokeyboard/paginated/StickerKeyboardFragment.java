package com.sticky.emokeyboard.paginated;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.sticky.emokeyboard.EmoKeyboardView;
import com.sticky.emokeyboard.R$id;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.EmoMain;
import disney.com.stickies.lib.beans.Category;
import disney.com.stickies.lib.beans.EmoLibrary;
import disney.com.stickies.lib.beans.Sticker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class StickerKeyboardFragment extends PaginatedKeyboardFragment {
    private Sticker mCurrentSticker;
    private EmoKeyboardView.OnStickerClickListener mExternalStickerClickListener;
    private ImageView mImgPreview;
    private EmoKeyboardView.OnStickerClickListener mOnStickerClickListener = new EmoKeyboardView.OnStickerClickListener() { // from class: com.sticky.emokeyboard.paginated.StickerKeyboardFragment.1
        @Override // com.sticky.emokeyboard.EmoKeyboardView.OnStickerClickListener
        public void onStickerClick(Sticker sticker) {
            StickerKeyboardFragment.this.showPreview(sticker);
            if (StickerKeyboardFragment.this.mExternalStickerClickListener != null) {
                StickerKeyboardFragment.this.mExternalStickerClickListener.onStickerClick(sticker);
            }
        }

        @Override // com.sticky.emokeyboard.EmoKeyboardView.OnStickerClickListener
        public void onPreviewClick(Sticker sticker) {
            if (StickerKeyboardFragment.this.mExternalStickerClickListener != null) {
                StickerKeyboardFragment.this.mExternalStickerClickListener.onPreviewClick(sticker);
            }
        }
    };
    private View mRelPreview;

    @Override // com.sticky.emokeyboard.paginated.PaginatedKeyboardFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.sticker_keyboard_fragment, viewGroup, false);
    }

    @Override // com.sticky.emokeyboard.paginated.PaginatedKeyboardFragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R$id.rel_preview);
        this.mRelPreview = viewFindViewById;
        viewFindViewById.setClickable(true);
        ImageView imageView = (ImageView) view.findViewById(R$id.img_preview);
        this.mImgPreview = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.sticky.emokeyboard.paginated.StickerKeyboardFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                StickerKeyboardFragment.this.mOnStickerClickListener.onPreviewClick(StickerKeyboardFragment.this.mCurrentSticker);
                StickerKeyboardFragment.this.dismissPreview();
            }
        });
        view.findViewById(R$id.btn_dismiss_preview).setOnClickListener(new View.OnClickListener() { // from class: com.sticky.emokeyboard.paginated.StickerKeyboardFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                StickerKeyboardFragment.this.dismissPreview();
            }
        });
    }

    public void showPreview(Sticker sticker) {
        this.mRelPreview.setVisibility(0);
        this.mImgPreview.setImageDrawable(getResources().getDrawable(sticker.getDrawable()));
        this.mCurrentSticker = sticker;
    }

    public void dismissPreview() {
        hidePreview();
        this.mCurrentSticker = null;
    }

    private void hidePreview() {
        this.mRelPreview.setVisibility(8);
    }

    public void setOnStickerClickListener(EmoKeyboardView.OnStickerClickListener onStickerClickListener) {
        this.mExternalStickerClickListener = onStickerClickListener;
    }

    @Override // com.sticky.emokeyboard.paginated.PaginatedKeyboardFragment
    protected Category[] getCategoryList() {
        EmoLibrary libraryObject = EmoMain.getEmoMainInstance().getLibraryObject();
        if (libraryObject == null) {
            return new Category[0];
        }
        return libraryObject.getCategories();
    }

    @Override // com.sticky.emokeyboard.paginated.PaginatedKeyboardFragment
    protected Fragment getKeyboardPage(Category category) {
        StickerPageFragment stickerPageFragment = new StickerPageFragment();
        stickerPageFragment.setSpanCount(3);
        stickerPageFragment.setCategory(category);
        stickerPageFragment.setOnStickerClickListener(this.mOnStickerClickListener);
        return stickerPageFragment;
    }
}
