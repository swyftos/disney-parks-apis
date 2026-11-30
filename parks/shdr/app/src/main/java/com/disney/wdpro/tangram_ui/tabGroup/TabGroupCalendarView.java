package com.disney.wdpro.tangram_ui.tabGroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ,\u0010\u001f\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010!J\u0018\u0010&\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u0010)\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCalendarView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tabGroupCalendarTitle", "Lcom/google/android/material/textview/MaterialTextView;", "tabGroupCalendarSubTitle", "getTabGroupCalendarSubTitle", "()Lcom/google/android/material/textview/MaterialTextView;", "setTabGroupCalendarSubTitle", "(Lcom/google/android/material/textview/MaterialTextView;)V", "tabGroupCalendarDateMonth", "tabGroupCalendarDateDay", "tabGroupCalendarDateYear", "tabGroupCalendarDateWeek", "tabGroupCalendarTimeOpenLayout", "tabGroupCalendarTimeStart", "tabGroupCalendarTimeEnd", "tabGroupCalendarTimeCloseLayout", "tabGroupCalendarTimeClose", "initView", "", "setCalendarData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setParkHourData", Constant.START_TIME, "", "endTime", "isScheduleOpen", "", "closeCopy", "getWeekValue", "calendar", "Ljava/util/Calendar;", "getMonthValue", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabGroupCalendarView extends LinearLayoutCompat {
    private MaterialTextView tabGroupCalendarDateDay;
    private MaterialTextView tabGroupCalendarDateMonth;
    private MaterialTextView tabGroupCalendarDateWeek;
    private MaterialTextView tabGroupCalendarDateYear;
    public MaterialTextView tabGroupCalendarSubTitle;
    private MaterialTextView tabGroupCalendarTimeClose;
    private LinearLayoutCompat tabGroupCalendarTimeCloseLayout;
    private MaterialTextView tabGroupCalendarTimeEnd;
    private LinearLayoutCompat tabGroupCalendarTimeOpenLayout;
    private MaterialTextView tabGroupCalendarTimeStart;
    private MaterialTextView tabGroupCalendarTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabGroupCalendarView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabGroupCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupCalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ TabGroupCalendarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final String getMonthValue(Context context, Calendar calendar) {
        int i = calendar.get(2);
        String[] stringArray = context.getResources().getStringArray(R.array.full_name_of_month);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String str = stringArray[i];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    private final String getWeekValue(Context context, Calendar calendar) {
        int i = calendar.get(7);
        String[] stringArray = context.getResources().getStringArray(R.array.full_day_of_week);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String str = stringArray[i - 1];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    private final void initView() {
        View.inflate(getContext(), com.disney.wdpro.tangram_ui.R.layout.view_tab_group_calendar, this);
        View viewFindViewById = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarTitle);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarTitle = (MaterialTextView) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarSubTitle);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        setTabGroupCalendarSubTitle((MaterialTextView) viewFindViewById2);
        View viewFindViewById3 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarDateMonth);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarDateMonth = (MaterialTextView) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarDateDay);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarDateDay = (MaterialTextView) viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarDateYear);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarDateYear = (MaterialTextView) viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarDateWeek);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarDateWeek = (MaterialTextView) viewFindViewById6;
        View viewFindViewById7 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarTimeOpenLayout);
        Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        this.tabGroupCalendarTimeOpenLayout = (LinearLayoutCompat) viewFindViewById7;
        View viewFindViewById8 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarTimeStart);
        Intrinsics.checkNotNull(viewFindViewById8, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarTimeStart = (MaterialTextView) viewFindViewById8;
        View viewFindViewById9 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarTimeEnd);
        Intrinsics.checkNotNull(viewFindViewById9, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarTimeEnd = (MaterialTextView) viewFindViewById9;
        View viewFindViewById10 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarTimeCloseLayout);
        Intrinsics.checkNotNull(viewFindViewById10, "null cannot be cast to non-null type androidx.appcompat.widget.LinearLayoutCompat");
        this.tabGroupCalendarTimeCloseLayout = (LinearLayoutCompat) viewFindViewById10;
        View viewFindViewById11 = getRootView().findViewById(com.disney.wdpro.tangram_ui.R.id.tabGroupCalendarTimeClose);
        Intrinsics.checkNotNull(viewFindViewById11, "null cannot be cast to non-null type com.google.android.material.textview.MaterialTextView");
        this.tabGroupCalendarTimeClose = (MaterialTextView) viewFindViewById11;
    }

    public final MaterialTextView getTabGroupCalendarSubTitle() {
        MaterialTextView materialTextView = this.tabGroupCalendarSubTitle;
        if (materialTextView != null) {
            return materialTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarSubTitle");
        return null;
    }

    public final void setCalendarData(BaseData baseData) {
        MaterialTextView materialTextView = this.tabGroupCalendarTitle;
        MaterialTextView materialTextView2 = null;
        if (materialTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTitle");
            materialTextView = null;
        }
        materialTextView.setText(baseData != null ? baseData.getTitle() : null);
        getTabGroupCalendarSubTitle().setText(baseData != null ? baseData.getSubTitle() : null);
        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(1);
        String strValueOf = String.valueOf(calendar.get(5));
        int i = calendar.get(5);
        if (i < 10) {
            strValueOf = "0" + i;
        }
        MaterialTextView materialTextView3 = this.tabGroupCalendarDateMonth;
        if (materialTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarDateMonth");
            materialTextView3 = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNull(calendar);
        materialTextView3.setText(getMonthValue(context, calendar));
        MaterialTextView materialTextView4 = this.tabGroupCalendarDateDay;
        if (materialTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarDateDay");
            materialTextView4 = null;
        }
        materialTextView4.setText(strValueOf);
        MaterialTextView materialTextView5 = this.tabGroupCalendarDateYear;
        if (materialTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarDateYear");
            materialTextView5 = null;
        }
        materialTextView5.setText(String.valueOf(calendar.get(1)));
        MaterialTextView materialTextView6 = this.tabGroupCalendarDateWeek;
        if (materialTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarDateWeek");
        } else {
            materialTextView2 = materialTextView6;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        materialTextView2.setText(getWeekValue(context2, calendar));
    }

    public final void setParkHourData(String startTime, String endTime, boolean isScheduleOpen, String closeCopy) {
        String str = null;
        MaterialTextView materialTextView = null;
        if (!isScheduleOpen) {
            LinearLayoutCompat linearLayoutCompat = this.tabGroupCalendarTimeCloseLayout;
            if (linearLayoutCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeCloseLayout");
                linearLayoutCompat = null;
            }
            linearLayoutCompat.setVisibility(0);
            LinearLayoutCompat linearLayoutCompat2 = this.tabGroupCalendarTimeOpenLayout;
            if (linearLayoutCompat2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeOpenLayout");
                linearLayoutCompat2 = null;
            }
            linearLayoutCompat2.setVisibility(8);
            MaterialTextView materialTextView2 = this.tabGroupCalendarTimeClose;
            if (materialTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeClose");
                materialTextView2 = null;
            }
            if (closeCopy != null) {
                if (StringsKt.isBlank(closeCopy)) {
                    closeCopy = getContext().getString(com.disney.wdpro.tangram_ui.R.string.close_today);
                    Intrinsics.checkNotNullExpressionValue(closeCopy, "getString(...)");
                }
                str = closeCopy;
            }
            materialTextView2.setText(str);
            return;
        }
        LinearLayoutCompat linearLayoutCompat3 = this.tabGroupCalendarTimeCloseLayout;
        if (linearLayoutCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeCloseLayout");
            linearLayoutCompat3 = null;
        }
        linearLayoutCompat3.setVisibility(8);
        LinearLayoutCompat linearLayoutCompat4 = this.tabGroupCalendarTimeOpenLayout;
        if (linearLayoutCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeOpenLayout");
            linearLayoutCompat4 = null;
        }
        linearLayoutCompat4.setVisibility(0);
        MaterialTextView materialTextView3 = this.tabGroupCalendarTimeStart;
        if (materialTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeStart");
            materialTextView3 = null;
        }
        if (startTime == null) {
            startTime = "";
        }
        materialTextView3.setText(startTime);
        MaterialTextView materialTextView4 = this.tabGroupCalendarTimeEnd;
        if (materialTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupCalendarTimeEnd");
        } else {
            materialTextView = materialTextView4;
        }
        if (endTime == null) {
            endTime = "";
        }
        materialTextView.setText(endTime);
    }

    public final void setTabGroupCalendarSubTitle(MaterialTextView materialTextView) {
        Intrinsics.checkNotNullParameter(materialTextView, "<set-?>");
        this.tabGroupCalendarSubTitle = materialTextView;
    }
}
