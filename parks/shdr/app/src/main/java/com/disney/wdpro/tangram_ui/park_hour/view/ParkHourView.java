package com.disney.wdpro.tangram_ui.park_hour.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.databinding.ViewParkHourItemBinding;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ,\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/tangram_ui/park_hour/view/ParkHourView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/tangram_ui/databinding/ViewParkHourItemBinding;", "setCalendarData", "", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setParkHourData", Constant.START_TIME, "", "endTime", "isScheduleOpen", "", "closeCopy", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParkHourView extends LinearLayoutCompat {
    private ViewParkHourItemBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParkHourView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ParkHourView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParkHourView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewBinding = ViewParkHourItemBinding.inflate(LayoutInflater.from(context), this, true);
    }

    public /* synthetic */ ParkHourView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setCalendarData(BaseData baseData) {
        String str = new SimpleDateFormat(getContext().getString(R.string.park_hour_date_format), Locale.getDefault(Locale.Category.FORMAT)).format(new Date());
        this.viewBinding.titleTextView.setText(baseData != null ? baseData.getTitle() : null);
        this.viewBinding.dateTextView.setText(str);
        this.viewBinding.subTitleTextView.setText(baseData != null ? baseData.getSubTitle() : null);
    }

    public final void setParkHourData(String startTime, String endTime, boolean isScheduleOpen, String closeCopy) {
        String str;
        if (isScheduleOpen) {
            this.viewBinding.timeCloseLayout.setVisibility(8);
            this.viewBinding.timeOpenLayout.setVisibility(0);
            this.viewBinding.timeStart.setText(startTime != null ? startTime : "");
            this.viewBinding.timeEnd.setText(endTime != null ? endTime : "");
            CharSequence text = this.viewBinding.titleTextView.getText();
            CharSequence text2 = this.viewBinding.dateTextView.getText();
            str = ((Object) text) + " " + ((Object) text2) + " " + startTime + " " + getContext().getString(R.string.to) + " " + endTime + " " + ((Object) this.viewBinding.subTitleTextView.getText());
        } else {
            this.viewBinding.timeCloseLayout.setVisibility(0);
            this.viewBinding.timeOpenLayout.setVisibility(8);
            MaterialTextView materialTextView = this.viewBinding.timeCloseTextView;
            if (closeCopy == null) {
                closeCopy = null;
            } else if (StringsKt.isBlank(closeCopy)) {
                closeCopy = getContext().getString(R.string.close_today);
                Intrinsics.checkNotNullExpressionValue(closeCopy, "getString(...)");
            }
            materialTextView.setText(closeCopy);
            str = ((Object) this.viewBinding.titleTextView.getText()) + " " + ((Object) this.viewBinding.dateTextView.getText()) + " " + ((Object) this.viewBinding.timeCloseTextView.getText()) + " " + ((Object) this.viewBinding.subTitleTextView.getText());
        }
        LinearLayoutCompat linearLayoutCompat = this.viewBinding.rootView;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getContext().getString(com.disney.wdpro.support.R.string.accessibility_button_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        linearLayoutCompat.setContentDescription(str2);
    }
}
