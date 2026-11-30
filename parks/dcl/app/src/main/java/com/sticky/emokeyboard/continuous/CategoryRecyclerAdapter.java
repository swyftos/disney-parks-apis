package com.sticky.emokeyboard.continuous;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.sticky.emokeyboard.EmoKeyboardEditText;
import com.sticky.emokeyboard.R$id;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.beans.Category;

/* JADX INFO: loaded from: classes6.dex */
public class CategoryRecyclerAdapter extends RecyclerView.Adapter<CategoryHolder> {
    private CategoryListItem[] mCategories;
    private int mIndicatorColor;
    private OnCategoryClickListener mOnCategoryClickListener;

    public interface OnCategoryClickListener {
        void onCategoryClick(CategoryListItem categoryListItem, int i);
    }

    public CategoryRecyclerAdapter(Category[] categoryArr, OnCategoryClickListener onCategoryClickListener) {
        try {
            this.mCategories = new CategoryListItem[categoryArr.length];
            for (int i = 0; i < categoryArr.length; i++) {
                this.mCategories[i] = new CategoryListItem(categoryArr[i]);
            }
            this.mOnCategoryClickListener = onCategoryClickListener;
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception CategoryRecyclerAdapter " + e.getMessage(), e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CategoryHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new CategoryHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.category_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CategoryHolder categoryHolder, final int i) {
        try {
            final CategoryListItem categoryListItem = this.mCategories[i];
            categoryHolder.txtCategory.setText(categoryListItem.getCategory().getSpannable(categoryListItem.isSelected()));
            categoryHolder.indicator.setVisibility(categoryListItem.isSelected() ? 0 : 4);
            categoryHolder.indicator.setBackgroundColor(this.mIndicatorColor);
            categoryHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.sticky.emokeyboard.continuous.CategoryRecyclerAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CategoryRecyclerAdapter.this.mOnCategoryClickListener.onCategoryClick(categoryListItem, i);
                }
            });
            categoryHolder.itemView.setContentDescription(categoryListItem.getCategory().getName());
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception onBindViewHolder " + e.getMessage(), e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mCategories.length;
    }

    public void select(int i) {
        try {
            for (CategoryListItem categoryListItem : this.mCategories) {
                categoryListItem.setSelected(false);
            }
            CategoryListItem[] categoryListItemArr = this.mCategories;
            if (categoryListItemArr.length > 0) {
                categoryListItemArr[i].setSelected(true);
            }
            notifyDataSetChanged();
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception select " + e.getMessage(), e);
        }
    }

    public void setIndicatorColor(int i) {
        this.mIndicatorColor = i;
    }

    static class CategoryHolder extends RecyclerView.ViewHolder {
        View indicator;
        TextView txtCategory;

        public CategoryHolder(View view) {
            super(view);
            this.txtCategory = (TextView) view.findViewById(R$id.txt_category);
            this.indicator = view.findViewById(R$id.selected_view);
        }
    }
}
