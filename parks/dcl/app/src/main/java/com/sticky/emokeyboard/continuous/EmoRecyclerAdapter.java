package com.sticky.emokeyboard.continuous;

import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.sticky.emokeyboard.EmoKeyboardEditText;
import com.sticky.emokeyboard.EmoKeyboardView;
import com.sticky.emokeyboard.R$layout;
import disney.com.stickies.lib.beans.Category;
import disney.com.stickies.lib.beans.Emo;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class EmoRecyclerAdapter extends RecyclerView.Adapter<EmoListHolder> {
    private int[] categoryIndexArray;
    private List<EmoListItem> mEmos;
    private EmoKeyboardView.OnEmoClickListener mOnEmoClickListener;
    private int mRowCount;

    public EmoRecyclerAdapter(Category[] categoryArr, int i, EmoKeyboardView.OnEmoClickListener onEmoClickListener) {
        this.mRowCount = i;
        this.mOnEmoClickListener = onEmoClickListener;
        initEmos(categoryArr);
    }

    private void initEmos(Category[] categoryArr) {
        try {
            this.mEmos = new LinkedList();
            int length = categoryArr.length;
            this.categoryIndexArray = new int[length];
            for (int i = 0; i < length; i++) {
                this.categoryIndexArray[i] = this.mEmos.size();
                Emo[] emos = categoryArr[i].getEmos();
                for (Emo emo : emos) {
                    this.mEmos.add(new EmoListItem(emo));
                }
                int length2 = emos.length;
                int i2 = this.mRowCount;
                if (length2 % i2 != 0) {
                    int i3 = (i2 * ((length2 / i2) + 1)) - length2;
                    for (int i4 = 0; i4 < i3; i4++) {
                        this.mEmos.add(new EmoListItem(new Emo()));
                    }
                }
                this.mEmos.add(new EmoListItem());
            }
        } catch (Exception e) {
            EmoKeyboardEditText.logException("Exception initEmos " + e.getMessage(), e);
        }
    }

    public int getCategoryStartPosition(int i) {
        int[] iArr = this.categoryIndexArray;
        if (iArr == null || i < 0 || i >= iArr.length) {
            return 0;
        }
        return iArr[i];
    }

    public int getCategoryByEmoPosition(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                int[] iArr = this.categoryIndexArray;
                if (i2 >= iArr.length || i < iArr[i2]) {
                    break;
                }
                i3 = i2;
                i2++;
            } catch (Exception e) {
                EmoKeyboardEditText.logException("Exception getCategoryByEmoPosition " + e.getMessage(), e);
                return i3;
            }
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public EmoListHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new EmoListHolder(i == 0 ? createEmoView(viewGroup) : createDividerView(viewGroup));
    }

    private View createEmoView(ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.emo_item, viewGroup, false);
    }

    private View createDividerView(ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.emo_divider_item, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final EmoListHolder emoListHolder, int i) {
        try {
            if (isEmoViewType(i)) {
                Emo emo = this.mEmos.get(i).getEmo();
                Spannable spannable = emo.getSpannable(1.0f, 1);
                ((TextView) emoListHolder.itemView).setText(spannable);
                emoListHolder.itemView.setContentDescription(emo.getCode());
                try {
                    if (((TextView) emoListHolder.itemView).getText().toString().equals("") || spannable.toString().isEmpty()) {
                        emoListHolder.itemView.setImportantForAccessibility(2);
                    } else {
                        emoListHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.sticky.emokeyboard.continuous.EmoRecyclerAdapter.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Emo emo2 = ((EmoListItem) EmoRecyclerAdapter.this.mEmos.get(emoListHolder.getAdapterPosition())).getEmo();
                                if (EmoRecyclerAdapter.this.mOnEmoClickListener == null || emo2.isEmpty()) {
                                    return;
                                }
                                EmoRecyclerAdapter.this.mOnEmoClickListener.onEmoClick(emo2);
                            }
                        });
                    }
                } catch (Exception e) {
                    EmoKeyboardEditText.logException("Exception isEmoViewType " + e.getMessage(), e);
                }
            }
        } catch (Exception e2) {
            EmoKeyboardEditText.logException("Exception onBindViewHolder " + e2.getMessage(), e2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.mEmos.get(i).isEmpty() ? 1 : 0;
    }

    public boolean isEmoViewType(int i) {
        return getItemViewType(i) == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<EmoListItem> list = this.mEmos;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int getSpanSize(int i) {
        if (isEmoViewType(i)) {
            return 1;
        }
        return this.mRowCount;
    }

    static class EmoListHolder extends RecyclerView.ViewHolder {
        public EmoListHolder(View view) {
            super(view);
        }
    }
}
