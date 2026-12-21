package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nTVUtilsExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TVUtilsExt.kt\ncom/onetrust/otpublishers/headless/cmp/ui/helper/TVUtilsExt$enableTvAutoFocusToLastVisibleItemOnScrollDown$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class i extends RecyclerView.OnScrollListener {
    public boolean a;

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        this.a = i != 0;
    }

    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Integer numValueOf;
        View viewFindViewByPosition;
        View viewFindViewByPosition2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!this.a || recyclerView.hasFocus()) {
            return;
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        if (i2 > 0) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            numValueOf = iFindLastVisibleItemPosition != -1 ? Integer.valueOf(iFindLastVisibleItemPosition) : null;
            if (numValueOf == null || (viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(numValueOf.intValue())) == null) {
                return;
            }
            viewFindViewByPosition2.requestFocus();
            return;
        }
        if (i2 < 0) {
            Object systemService = recyclerView.getContext().getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager == null || accessibilityManager.isEnabled()) {
                int iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                numValueOf = iFindLastVisibleItemPosition2 != -1 ? Integer.valueOf(iFindLastVisibleItemPosition2) : null;
                if (numValueOf == null || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(numValueOf.intValue())) == null) {
                    return;
                }
                viewFindViewByPosition.requestFocus();
            }
        }
    }
}
