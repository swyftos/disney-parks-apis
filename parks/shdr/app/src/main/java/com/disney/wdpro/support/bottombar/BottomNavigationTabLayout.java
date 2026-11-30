package com.disney.wdpro.support.bottombar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\"\u0010\u0014\u001a\u00020\u00132\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0007R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationTabLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "requests", "", "Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "texts", "", "lastTabPosition", "listener", "Lcom/disney/wdpro/support/bottombar/BottomNavigationTabLayout$OnBottomNavigationTabLayoutSelectListener;", "setOnBottomNavigationTabLayoutSelectListener", "", "setTabListData", "setSelect", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "resetLastTab", "Companion", "OnBottomNavigationTabLayoutSelectListener", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomNavigationTabLayout extends LinearLayout {
    private static final int MAX_TAB_COUNT = 5;
    public static final String TAB_POSITION = "TAB_POSITION";
    private int lastTabPosition;
    private OnBottomNavigationTabLayoutSelectListener listener;
    private List<LoadDrawableRequest> requests;
    private List<String> texts;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationTabLayout$OnBottomNavigationTabLayoutSelectListener;", "", "onBottomNavigationTabLayoutSelect", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "onBottomNavigationTabLayoutClick", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnBottomNavigationTabLayoutSelectListener {
        void onBottomNavigationTabLayoutClick(int position);

        boolean onBottomNavigationTabLayoutSelect(int position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNavigationTabLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNavigationTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavigationTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(80);
    }

    public /* synthetic */ BottomNavigationTabLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setTabListData$lambda$2$lambda$1(BottomNavigationTabLayout bottomNavigationTabLayout, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnBottomNavigationTabLayoutSelectListener onBottomNavigationTabLayoutSelectListener = bottomNavigationTabLayout.listener;
        if (onBottomNavigationTabLayoutSelectListener != null) {
            onBottomNavigationTabLayoutSelectListener.onBottomNavigationTabLayoutClick(i);
        }
        bottomNavigationTabLayout.setSelect(i);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void resetLastTab(int position) {
        View childAt = getChildAt(this.lastTabPosition);
        BottomNavigationTabView bottomNavigationTabView = childAt instanceof BottomNavigationTabView ? (BottomNavigationTabView) childAt : null;
        if (bottomNavigationTabView != null) {
            bottomNavigationTabView.changeViewStatus(false);
        }
        this.lastTabPosition = position;
    }

    public final void setOnBottomNavigationTabLayoutSelectListener(OnBottomNavigationTabLayoutSelectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setSelect(int position) {
        OnBottomNavigationTabLayoutSelectListener onBottomNavigationTabLayoutSelectListener = this.listener;
        if (onBottomNavigationTabLayoutSelectListener != null ? onBottomNavigationTabLayoutSelectListener.onBottomNavigationTabLayoutSelect(position) : false) {
            return;
        }
        View childAt = getChildAt(position);
        BottomNavigationTabView bottomNavigationTabView = childAt instanceof BottomNavigationTabView ? (BottomNavigationTabView) childAt : null;
        if (bottomNavigationTabView == null || position == this.lastTabPosition) {
            return;
        }
        bottomNavigationTabView.changeViewStatus(true);
        resetLastTab(position);
    }

    public final void setTabListData(List<LoadDrawableRequest> requests, List<String> texts) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(texts, "texts");
        removeAllViews();
        int i = getContext().getResources().getDisplayMetrics().widthPixels / 5;
        this.requests = requests;
        this.texts = texts;
        final int i2 = 0;
        for (Object obj : requests) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LoadDrawableRequest loadDrawableRequest = (LoadDrawableRequest) obj;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BottomNavigationTabView bottomNavigationTabView = new BottomNavigationTabView(context, null, 0, 6, null);
            bottomNavigationTabView.setLayoutParams(new LinearLayout.LayoutParams(i, -2));
            bottomNavigationTabView.resetItemImageSize(i2);
            bottomNavigationTabView.setTabInfo(loadDrawableRequest, texts.get(i2), i2 == 0);
            addView(bottomNavigationTabView);
            bottomNavigationTabView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.bottombar.BottomNavigationTabLayout$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BottomNavigationTabLayout.setTabListData$lambda$2$lambda$1(this.f$0, i2, view);
                }
            });
            i2 = i3;
        }
    }
}
