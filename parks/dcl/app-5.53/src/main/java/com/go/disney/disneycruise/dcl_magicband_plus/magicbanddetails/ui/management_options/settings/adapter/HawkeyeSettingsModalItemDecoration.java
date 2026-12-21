package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$dimen;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HawkeyeSettingsModalItemDecoration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J(\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/adapter/HawkeyeSettingsModalItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dividerHeight", "", "dividerRect", "Landroid/graphics/Rect;", "dividerPaint", "Landroid/graphics/Paint;", "margin16dp", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "getItemOffsets", "outRect", "view", "Landroid/view/View;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeSettingsModalItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeSettingsModalItemDecoration.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/adapter/HawkeyeSettingsModalItemDecoration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
public final class HawkeyeSettingsModalItemDecoration extends RecyclerView.ItemDecoration {
    private final int dividerHeight;
    private final Paint dividerPaint;
    private final Rect dividerRect;
    private final int margin16dp;

    public HawkeyeSettingsModalItemDecoration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.dividerHeight = context.getResources().getDimensionPixelSize(R$dimen.hawkeye_settings_bottom_sheet_divider_height);
        this.dividerRect = new Rect();
        Paint paint = new Paint();
        paint.setColor(context.getColor(R.color.hyperion_cool_gray_100));
        paint.setColorFilter(new PorterDuffColorFilter(context.getColor(R.color.hyperion_cool_gray_300), PorterDuff.Mode.DST_OVER));
        paint.setAntiAlias(true);
        this.dividerPaint = paint;
        this.margin16dp = context.getResources().getDimensionPixelSize(com.disney.wdpro.ma.view_commons.R.dimen.ma_16dp);
    }

    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childCount = parent.getChildCount();
        int i = 0;
        while (i < childCount && i != parent.getChildCount() - 1) {
            Pair pair = i == 0 ? new Pair(0, Integer.valueOf(parent.getWidth())) : new Pair(Integer.valueOf(this.margin16dp), Integer.valueOf(parent.getWidth() - this.margin16dp));
            this.dividerRect.set(((Number) pair.component1()).intValue(), parent.getChildAt(i).getBottom(), ((Number) pair.component2()).intValue(), parent.getChildAt(i).getBottom() + this.dividerHeight);
            canvas.drawRect(this.dividerRect, this.dividerPaint);
            i++;
        }
    }

    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        RecyclerView.Adapter adapter = parent.getAdapter();
        Integer numValueOf = adapter != null ? Integer.valueOf(adapter.getItemCount() - 1) : null;
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (numValueOf != null && childAdapterPosition == numValueOf.intValue()) {
            return;
        }
        outRect.set(0, 0, 0, this.dividerHeight);
    }
}
