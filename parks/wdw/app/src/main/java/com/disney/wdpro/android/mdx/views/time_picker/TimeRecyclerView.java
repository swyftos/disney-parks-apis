package com.disney.wdpro.android.mdx.views.time_picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes33.dex */
public class TimeRecyclerView extends RecyclerView {
    public TimeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j() {
        post(new Runnable() { // from class: com.disney.wdpro.android.mdx.views.time_picker.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void k() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            getLayoutParams().height = childAt.getHeight();
        }
    }
}
