package com.disney.wdpro.commercecheckout.ui.decorators;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.delegates.ImportantDetailDelegateAdapter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ImportantDetailsMarginDecorator extends MarginDecorator {
    public ImportantDetailsMarginDecorator(Context context, int i, int i2, int i3, int i4, int i5) {
        super(context, i, i2, i3, i4, i5);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.decorators.MarginDecorator
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.c0 c0Var) {
        super.getItemOffsets(rect, view, recyclerView, c0Var);
        if (recyclerView.getChildViewHolder(view) instanceof ImportantDetailDelegateAdapter.ImportantDetailsViewHolder) {
            rect.left = 0;
            rect.right = 0;
        }
    }
}
