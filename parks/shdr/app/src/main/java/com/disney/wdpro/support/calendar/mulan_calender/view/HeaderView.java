package com.disney.wdpro.support.calendar.mulan_calender.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.calendar.mulan_calender.util.DateUtil;
import com.disney.wdpro.support.databinding.DefaultHeaderViewBinding;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView$HeaderViewListener;", "getListener", "()Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView$HeaderViewListener;", "setListener", "(Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView$HeaderViewListener;)V", "binding", "Lcom/disney/wdpro/support/databinding/DefaultHeaderViewBinding;", "initView", "", "updateTitle", "year", "", "month", "handlePrevNext", "hasPrev", "", "hasNext", "onClick", "v", "Landroid/view/View;", "HeaderViewListener", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HeaderView extends FrameLayout implements View.OnClickListener {
    private DefaultHeaderViewBinding binding;
    private HeaderViewListener listener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/view/HeaderView$HeaderViewListener;", "", "prevMonth", "", "nextMonth", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface HeaderViewListener {
        void nextMonth();

        void prevMonth();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    private final void initView() {
        DefaultHeaderViewBinding defaultHeaderViewBindingInflate = DefaultHeaderViewBinding.inflate(LayoutInflater.from(getContext()), this, false);
        this.binding = defaultHeaderViewBindingInflate;
        DefaultHeaderViewBinding defaultHeaderViewBinding = null;
        if (defaultHeaderViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            defaultHeaderViewBindingInflate = null;
        }
        addView(defaultHeaderViewBindingInflate.getRoot());
        DefaultHeaderViewBinding defaultHeaderViewBinding2 = this.binding;
        if (defaultHeaderViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            defaultHeaderViewBinding2 = null;
        }
        defaultHeaderViewBinding2.prevMonth.setOnClickListener(this);
        DefaultHeaderViewBinding defaultHeaderViewBinding3 = this.binding;
        if (defaultHeaderViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            defaultHeaderViewBinding = defaultHeaderViewBinding3;
        }
        defaultHeaderViewBinding.nextMonth.setOnClickListener(this);
    }

    public final HeaderViewListener getListener() {
        return this.listener;
    }

    public final void handlePrevNext(boolean hasPrev, boolean hasNext) {
        DefaultHeaderViewBinding defaultHeaderViewBinding = this.binding;
        DefaultHeaderViewBinding defaultHeaderViewBinding2 = null;
        if (defaultHeaderViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            defaultHeaderViewBinding = null;
        }
        defaultHeaderViewBinding.prevMonth.setColorFilter(getContext().getColor(hasPrev ? R.color.shdr_mulan_activate_blue : R.color.shdr_mulan_gray_forty));
        DefaultHeaderViewBinding defaultHeaderViewBinding3 = this.binding;
        if (defaultHeaderViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            defaultHeaderViewBinding2 = defaultHeaderViewBinding3;
        }
        defaultHeaderViewBinding2.nextMonth.setColorFilter(getContext().getColor(hasNext ? R.color.shdr_mulan_activate_blue : R.color.shdr_mulan_gray_forty));
    }

    @Override // android.view.View.OnClickListener
    @SensorsDataInstrumented
    public void onClick(View v) {
        HeaderViewListener headerViewListener;
        NBSActionInstrumentation.onClickEventEnter(v);
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.prev_month) {
            HeaderViewListener headerViewListener2 = this.listener;
            if (headerViewListener2 != null) {
                headerViewListener2.prevMonth();
            }
        } else if (id == R.id.next_month && (headerViewListener = this.listener) != null) {
            headerViewListener.nextMonth();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(v);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final void setListener(HeaderViewListener headerViewListener) {
        this.listener = headerViewListener;
    }

    public final void updateTitle(int year, int month) {
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair pair = languageChangeManager.isSimpleChinese(context) ? TuplesKt.to(String.valueOf(year), String.valueOf(month)) : TuplesKt.to(DateUtil.INSTANCE.getMonthName(month), String.valueOf(year));
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        DefaultHeaderViewBinding defaultHeaderViewBinding = this.binding;
        if (defaultHeaderViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            defaultHeaderViewBinding = null;
        }
        defaultHeaderViewBinding.titleLabel.setText(getContext().getString(R.string.year_month, str, str2));
    }
}
