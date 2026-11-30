package com.onetrust.otpublishers.headless.UI.Helper;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class j extends RecyclerView.OnScrollListener {
    public boolean a;

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        this.a = i != 0;
    }

    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!this.a || i2 < 0 || recyclerView.hasFocus()) {
            return;
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition());
        Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
        if (num == null || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue())) == null) {
            return;
        }
        viewFindViewByPosition.requestFocus();
    }
}
