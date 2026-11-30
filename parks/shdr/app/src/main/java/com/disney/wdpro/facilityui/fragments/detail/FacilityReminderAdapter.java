package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter;
import com.disney.wdpro.facilityui.adapters.FacilityBaseHolder;
import com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\"#B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\u0018\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002J\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseAdapter;", "Lcom/disney/wdpro/facilityui/model/FinderDetailShowTimeItem;", "context", "Landroid/content/Context;", "layoutRes", "", "reminderSpan", "", "isTheaterShows", "", "data", "", "<init>", "(Landroid/content/Context;IJZLjava/util/List;)V", "getContext", "()Landroid/content/Context;", "selectTimes", "", "getSelectTimes", "()Ljava/util/List;", "setSelectTimes", "(Ljava/util/List;)V", "facilityReminderAdapterListener", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter$FacilityReminderAdapterListener;", "convert", "", "holderFacility", "Lcom/disney/wdpro/facilityui/adapters/FacilityBaseHolder;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "handleItemClick", "showReminderTime", "Landroid/widget/TextView;", "setFacilityReminderAdapterListener", "FinderReminderToastType", "FacilityReminderAdapterListener", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityReminderAdapter extends FacilityBaseAdapter<FinderDetailShowTimeItem> {
    private final Context context;
    private FacilityReminderAdapterListener facilityReminderAdapterListener;
    private final boolean isTheaterShows;
    private final long reminderSpan;
    private List<String> selectTimes;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter$FacilityReminderAdapterListener;", "", "updateSubmitButtonStatus", "", "remindTimes", "", "", "showReminderTimeToast", "toastType", "Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter$FinderReminderToastType;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface FacilityReminderAdapterListener {
        void showReminderTimeToast(FinderReminderToastType toastType);

        void updateSubmitButtonStatus(List<String> remindTimes);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/FacilityReminderAdapter$FinderReminderToastType;", "", "<init>", "(Ljava/lang/String;I)V", "OUT_TIME_TOAST", "SCOPE_TIME_TOAST", "ERROR_TOAST", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum FinderReminderToastType {
        OUT_TIME_TOAST,
        SCOPE_TIME_TOAST,
        ERROR_TOAST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilityReminderAdapter(Context context, int i, long j, boolean z, List<FinderDetailShowTimeItem> data) {
        super(context, i, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
        this.reminderSpan = j;
        this.isTheaterShows = z;
        this.selectTimes = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void convert$lambda$1$lambda$0(FacilityReminderAdapter facilityReminderAdapter, TextView textView, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(textView);
        facilityReminderAdapter.handleItemClick(textView, i);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void handleItemClick(TextView showReminderTime, int position) {
        String timeText = getData().get(position).getTimeText();
        if (timeText == null || timeText.length() == 0) {
            return;
        }
        FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
        if (finderReminderUtil.containsAnyTime(this.selectTimes, timeText)) {
            finderReminderUtil.removeTime(this.selectTimes, timeText);
            showReminderTime.setSelected(false);
        } else if (finderReminderUtil.isTimeOut(timeText)) {
            finderReminderUtil.removeTime(this.selectTimes, timeText);
            showReminderTime.setSelected(false);
            FacilityReminderAdapterListener facilityReminderAdapterListener = this.facilityReminderAdapterListener;
            if (facilityReminderAdapterListener != null) {
                facilityReminderAdapterListener.showReminderTimeToast(FinderReminderToastType.OUT_TIME_TOAST);
            }
        } else if (this.isTheaterShows && finderReminderUtil.checkTimeScope(timeText, 11L)) {
            finderReminderUtil.removeTime(this.selectTimes, timeText);
            showReminderTime.setSelected(false);
            FacilityReminderAdapterListener facilityReminderAdapterListener2 = this.facilityReminderAdapterListener;
            if (facilityReminderAdapterListener2 != null) {
                facilityReminderAdapterListener2.showReminderTimeToast(FinderReminderToastType.OUT_TIME_TOAST);
            }
        } else if (finderReminderUtil.checkTimeScope(timeText, this.reminderSpan)) {
            finderReminderUtil.removeTime(this.selectTimes, timeText);
            showReminderTime.setSelected(false);
            FacilityReminderAdapterListener facilityReminderAdapterListener3 = this.facilityReminderAdapterListener;
            if (facilityReminderAdapterListener3 != null) {
                facilityReminderAdapterListener3.showReminderTimeToast(FinderReminderToastType.SCOPE_TIME_TOAST);
            }
        } else {
            this.selectTimes.add(timeText);
            showReminderTime.setSelected(true);
        }
        FacilityReminderAdapterListener facilityReminderAdapterListener4 = this.facilityReminderAdapterListener;
        if (facilityReminderAdapterListener4 != null) {
            facilityReminderAdapterListener4.updateSubmitButtonStatus(this.selectTimes);
        }
        notifyItemChanged(position);
    }

    @Override // com.disney.wdpro.facilityui.adapters.FacilityBaseAdapter
    public void convert(FacilityBaseHolder holderFacility, final int position) {
        Intrinsics.checkNotNullParameter(holderFacility, "holderFacility");
        String timeText = getData().get(position).getTimeText();
        if (timeText == null || timeText.length() == 0) {
            return;
        }
        final TextView textView = (TextView) holderFacility.itemView.findViewById(R.id.showReminderTime);
        textView.setText(timeText);
        textView.setSelected(FinderReminderUtil.INSTANCE.containsAnyTime(this.selectTimes, timeText));
        textView.setBackground(ContextCompat.getDrawable(textView.getContext(), textView.isSelected() ? R.drawable.btn_filter_floating_checked : R.drawable.btn_filter_floating_unchecked));
        textView.setTextAppearance(textView.isSelected() ? R.style.showTimeSelect : R.style.showTimeNormal);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.FacilityReminderAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacilityReminderAdapter.convert$lambda$1$lambda$0(this.f$0, textView, position, view);
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }

    public final List<String> getSelectTimes() {
        return this.selectTimes;
    }

    public final void setFacilityReminderAdapterListener(FacilityReminderAdapterListener facilityReminderAdapterListener) {
        Intrinsics.checkNotNullParameter(facilityReminderAdapterListener, "facilityReminderAdapterListener");
        this.facilityReminderAdapterListener = facilityReminderAdapterListener;
    }

    public final void setSelectTimes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectTimes = list;
    }
}
