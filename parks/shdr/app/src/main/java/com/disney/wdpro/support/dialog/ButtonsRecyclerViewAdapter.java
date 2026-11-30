package com.disney.wdpro.support.dialog;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.AvenirTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000589:;<B3\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001dH\u0016J\b\u0010)\u001a\u00020\u001dH\u0016J\u0006\u0010*\u001a\u00020+J\u0018\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u001dH\u0016J\u0010\u0010/\u001a\u00020+2\u0006\u0010.\u001a\u00020\u001dH\u0002J\u0010\u00100\u001a\u00020+2\u0006\u0010.\u001a\u00020\u001dH\u0002J\u0010\u00101\u001a\u00020+2\u0006\u00102\u001a\u000203H\u0016J\u0012\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u00107\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001dH\u0016R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001b¨\u0006="}, d2 = {"Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "times", "", "Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$DilaogTimeData;", "context", "Landroid/content/Context;", "reviewAndPurchesesListener", "Lcom/disney/wdpro/support/dialog/CustomDialogUtils$DialogEventListener;", "timeButtonClickListener", "Lcom/disney/wdpro/support/dialog/CustomDialogUtils$TimeButtonClickListener;", "<init>", "(Ljava/util/List;Landroid/content/Context;Lcom/disney/wdpro/support/dialog/CustomDialogUtils$DialogEventListener;Lcom/disney/wdpro/support/dialog/CustomDialogUtils$TimeButtonClickListener;)V", "getTimes", "()Ljava/util/List;", "getContext", "()Landroid/content/Context;", "getReviewAndPurchesesListener", "()Lcom/disney/wdpro/support/dialog/CustomDialogUtils$DialogEventListener;", "getTimeButtonClickListener", "()Lcom/disney/wdpro/support/dialog/CustomDialogUtils$TimeButtonClickListener;", "selectedOfferId", "", "getSelectedOfferId", "()Ljava/lang/String;", "setSelectedOfferId", "(Ljava/lang/String;)V", "recyclerviewWidth", "", "getRecyclerviewWidth", "()I", "setRecyclerviewWidth", "(I)V", "bundleSetFirstSelectedTitle", "getBundleSetFirstSelectedTitle", "setBundleSetFirstSelectedTitle", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "resetTimes", "", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "setSingleTimesButtonStyle", "setBundleTimesButtonStyle", "onAttachedToRecyclerView", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getTimeTextWidth", "", "time", "getItemViewType", "ButtonsRecyclerViewHolder", "BundleListTitleViewHolder", "BundleListDividerLineViewHolder", "DilaogTimeData", "CustomDilaogListItemType", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ButtonsRecyclerViewAdapter extends RecyclerView.Adapter {
    private String bundleSetFirstSelectedTitle;
    private final Context context;
    private int recyclerviewWidth;
    private final CustomDialogUtils.DialogEventListener reviewAndPurchesesListener;
    private String selectedOfferId;
    private final CustomDialogUtils.TimeButtonClickListener timeButtonClickListener;
    private final List<DilaogTimeData> times;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$BundleListDividerLineViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BundleListDividerLineViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BundleListDividerLineViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$BundleListTitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "title", "Lcom/disney/wdpro/support/views/AvenirTextView;", "getTitle", "()Lcom/disney/wdpro/support/views/AvenirTextView;", "setTitle", "(Lcom/disney/wdpro/support/views/AvenirTextView;)V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BundleListTitleViewHolder extends RecyclerView.ViewHolder {
        private AvenirTextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BundleListTitleViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.title = (AvenirTextView) itemView;
        }

        public final AvenirTextView getTitle() {
            return this.title;
        }

        public final void setTitle(AvenirTextView avenirTextView) {
            Intrinsics.checkNotNullParameter(avenirTextView, "<set-?>");
            this.title = avenirTextView;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$ButtonsRecyclerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "time", "Lcom/disney/wdpro/support/views/AvenirTextView;", "getTime", "()Lcom/disney/wdpro/support/views/AvenirTextView;", "setTime", "(Lcom/disney/wdpro/support/views/AvenirTextView;)V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ButtonsRecyclerViewHolder extends RecyclerView.ViewHolder {
        private AvenirTextView time;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonsRecyclerViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.time = (AvenirTextView) itemView.findViewById(R.id.timeButton);
        }

        public final AvenirTextView getTime() {
            return this.time;
        }

        public final void setTime(AvenirTextView avenirTextView) {
            Intrinsics.checkNotNullParameter(avenirTextView, "<set-?>");
            this.time = avenirTextView;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$CustomDilaogListItemType;", "", "<init>", "(Ljava/lang/String;I)V", "TITLE", "CONTENT", "DIVIDER_LINE", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum CustomDilaogListItemType {
        TITLE,
        CONTENT,
        DIVIDER_LINE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010&\u001a\u00020'R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0014\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR$\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001a\u0010$\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000e¨\u0006("}, d2 = {"Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$DilaogTimeData;", "", "<init>", "()V", "time", "", "getTime", "()Ljava/lang/String;", "setTime", "(Ljava/lang/String;)V", "isSelected", "", "()Z", "setSelected", "(Z)V", Constant.API_PARAMS_KEY_ENABLE, "setEnable", "isSingleOffer", "setSingleOffer", "isBundleTitle", "setBundleTitle", "isBundleDividerLine", "setBundleDividerLine", "bundleTitle", "getBundleTitle", "offerID", "getOfferID", "setOfferID", "timeMapbundleID", "", "getTimeMapbundleID", "()Ljava/util/List;", "setTimeMapbundleID", "(Ljava/util/List;)V", "isSelectedTime", "setSelectedTime", "isInventoryNotEnough", "setInventoryNotEnough", "getItemType", "Lcom/disney/wdpro/support/dialog/ButtonsRecyclerViewAdapter$CustomDilaogListItemType;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DilaogTimeData {
        private String bundleTitle;
        private boolean isBundleDividerLine;
        private boolean isBundleTitle;
        private boolean isEnable = true;
        private boolean isInventoryNotEnough;
        private boolean isSelected;
        private boolean isSelectedTime;
        private boolean isSingleOffer;
        private String offerID;
        private String time;
        private List<String> timeMapbundleID;

        public final String getBundleTitle() {
            return this.bundleTitle;
        }

        public final CustomDilaogListItemType getItemType() {
            if (this.isBundleTitle) {
                return CustomDilaogListItemType.TITLE;
            }
            return this.isBundleDividerLine ? CustomDilaogListItemType.DIVIDER_LINE : CustomDilaogListItemType.CONTENT;
        }

        public final String getOfferID() {
            return this.offerID;
        }

        public final String getTime() {
            return this.time;
        }

        public final List<String> getTimeMapbundleID() {
            return this.timeMapbundleID;
        }

        /* JADX INFO: renamed from: isBundleDividerLine, reason: from getter */
        public final boolean getIsBundleDividerLine() {
            return this.isBundleDividerLine;
        }

        /* JADX INFO: renamed from: isBundleTitle, reason: from getter */
        public final boolean getIsBundleTitle() {
            return this.isBundleTitle;
        }

        /* JADX INFO: renamed from: isEnable, reason: from getter */
        public final boolean getIsEnable() {
            return this.isEnable;
        }

        /* JADX INFO: renamed from: isInventoryNotEnough, reason: from getter */
        public final boolean getIsInventoryNotEnough() {
            return this.isInventoryNotEnough;
        }

        /* JADX INFO: renamed from: isSelected, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        /* JADX INFO: renamed from: isSelectedTime, reason: from getter */
        public final boolean getIsSelectedTime() {
            return this.isSelectedTime;
        }

        /* JADX INFO: renamed from: isSingleOffer, reason: from getter */
        public final boolean getIsSingleOffer() {
            return this.isSingleOffer;
        }

        public final void setBundleDividerLine(boolean z) {
            this.isBundleDividerLine = z;
        }

        public final void setBundleTitle(String str) {
            this.bundleTitle = str;
        }

        public final void setBundleTitle(boolean z) {
            this.isBundleTitle = z;
        }

        public final void setEnable(boolean z) {
            this.isEnable = z;
        }

        public final void setInventoryNotEnough(boolean z) {
            this.isInventoryNotEnough = z;
        }

        public final void setOfferID(String str) {
            this.offerID = str;
        }

        public final void setSelected(boolean z) {
            this.isSelected = z;
        }

        public final void setSelectedTime(boolean z) {
            this.isSelectedTime = z;
        }

        public final void setSingleOffer(boolean z) {
            this.isSingleOffer = z;
        }

        public final void setTime(String str) {
            this.time = str;
        }

        public final void setTimeMapbundleID(List<String> list) {
            this.timeMapbundleID = list;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CustomDilaogListItemType.values().length];
            try {
                iArr[CustomDilaogListItemType.TITLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomDilaogListItemType.CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomDilaogListItemType.DIVIDER_LINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ButtonsRecyclerViewAdapter(List<DilaogTimeData> list, Context context, CustomDialogUtils.DialogEventListener dialogEventListener, CustomDialogUtils.TimeButtonClickListener timeButtonClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.times = list;
        this.context = context;
        this.reviewAndPurchesesListener = dialogEventListener;
        this.timeButtonClickListener = timeButtonClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getTimeTextWidth(String time) {
        Paint paint = new Paint();
        paint.setTextSize(this.context.getResources().getDimension(R.dimen.font_size_B3));
        return paint.measureText(time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void onBindViewHolder$lambda$1(ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (buttonsRecyclerViewAdapter.times.get(i).getIsSingleOffer()) {
            buttonsRecyclerViewAdapter.setSingleTimesButtonStyle(i);
        } else {
            buttonsRecyclerViewAdapter.setBundleTimesButtonStyle(i);
        }
        CustomDialogUtils.TimeButtonClickListener timeButtonClickListener = buttonsRecyclerViewAdapter.timeButtonClickListener;
        if (timeButtonClickListener != null) {
            timeButtonClickListener.timeButtonClickListener(buttonsRecyclerViewAdapter.times.get(i));
        }
        buttonsRecyclerViewAdapter.notifyDataSetChanged();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setBundleTimesButtonStyle(int position) {
        List<String> timeMapbundleID;
        String str;
        String str2;
        List<DilaogTimeData> list = this.times;
        if (list != null) {
            DilaogTimeData dilaogTimeData = list.get(position);
            if (!dilaogTimeData.getIsSelected() && (str2 = this.bundleSetFirstSelectedTitle) != null && StringsKt.equals$default(str2, dilaogTimeData.getBundleTitle(), false, 2, null)) {
                resetTimes();
            }
            dilaogTimeData.setSelected(!dilaogTimeData.getIsSelected());
            List<DilaogTimeData> list2 = this.times;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((DilaogTimeData) obj).getIsSelected()) {
                    arrayList.add(obj);
                }
            }
            boolean z = arrayList.size() == 1;
            if (arrayList.size() == 0) {
                this.bundleSetFirstSelectedTitle = null;
            }
            this.bundleSetFirstSelectedTitle = (dilaogTimeData.getIsSelected() && z) ? dilaogTimeData.getBundleTitle() : this.bundleSetFirstSelectedTitle;
            String bundleTitle = dilaogTimeData.getBundleTitle();
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj2 : this.times) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DilaogTimeData dilaogTimeData2 = (DilaogTimeData) obj2;
                if (i != position && StringsKt.equals$default(bundleTitle, dilaogTimeData2.getBundleTitle(), false, 2, null)) {
                    dilaogTimeData2.setSelected(false);
                }
                if (!dilaogTimeData2.getIsSelected()) {
                    dilaogTimeData2.setEnable(false);
                } else if (arrayList2.size() == 0) {
                    List<String> timeMapbundleID2 = dilaogTimeData2.getTimeMapbundleID();
                    if (timeMapbundleID2 != null) {
                        for (String str3 : timeMapbundleID2) {
                            if (!arrayList2.contains(str3)) {
                                arrayList2.add(str3);
                            }
                        }
                    }
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        String str4 = (String) obj3;
                        List<String> timeMapbundleID3 = dilaogTimeData2.getTimeMapbundleID();
                        if (timeMapbundleID3 != null ? timeMapbundleID3.contains(str4) : false) {
                            arrayList3.add(obj3);
                        }
                    }
                    arrayList2 = new ArrayList(arrayList3);
                }
                i = i2;
            }
            for (DilaogTimeData dilaogTimeData3 : this.times) {
                if (arrayList2.size() <= 0) {
                    dilaogTimeData3.setEnable(true);
                } else if (!dilaogTimeData3.getIsSelected() && (timeMapbundleID = dilaogTimeData3.getTimeMapbundleID()) != null) {
                    Iterator<T> it = timeMapbundleID.iterator();
                    while (it.hasNext()) {
                        if (arrayList2.contains((String) it.next()) || ((str = this.bundleSetFirstSelectedTitle) != null && StringsKt.equals(str, dilaogTimeData3.getBundleTitle(), true))) {
                            dilaogTimeData3.setEnable(true);
                        }
                    }
                }
            }
            this.selectedOfferId = arrayList2.size() > 0 ? (String) arrayList2.get(0) : null;
        }
    }

    private final void setSingleTimesButtonStyle(int position) {
        List<DilaogTimeData> list = this.times;
        if (list != null) {
            if (list.get(position).getIsSelected()) {
                this.times.get(position).setSelected(false);
                return;
            }
            Iterator<T> it = this.times.iterator();
            while (it.hasNext()) {
                ((DilaogTimeData) it.next()).setSelected(false);
            }
            this.times.get(position).setSelected(true);
            List<String> timeMapbundleID = this.times.get(position).getTimeMapbundleID();
            this.selectedOfferId = timeMapbundleID != null ? timeMapbundleID.get(0) : null;
        }
    }

    public final String getBundleSetFirstSelectedTitle() {
        return this.bundleSetFirstSelectedTitle;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DilaogTimeData> list = this.times;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        DilaogTimeData dilaogTimeData;
        CustomDilaogListItemType itemType;
        List<DilaogTimeData> list = this.times;
        if (list == null || (dilaogTimeData = list.get(position)) == null || (itemType = dilaogTimeData.getItemType()) == null) {
            return 0;
        }
        return itemType.ordinal();
    }

    public final int getRecyclerviewWidth() {
        return this.recyclerviewWidth;
    }

    public final CustomDialogUtils.DialogEventListener getReviewAndPurchesesListener() {
        return this.reviewAndPurchesesListener;
    }

    public final String getSelectedOfferId() {
        return this.selectedOfferId;
    }

    public final CustomDialogUtils.TimeButtonClickListener getTimeButtonClickListener() {
        return this.timeButtonClickListener;
    }

    public final List<DilaogTimeData> getTimes() {
        return this.times;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.disney.wdpro.support.dialog.ButtonsRecyclerViewAdapter.onAttachedToRecyclerView.1

                /* JADX INFO: renamed from: com.disney.wdpro.support.dialog.ButtonsRecyclerViewAdapter$onAttachedToRecyclerView$1$WhenMappings */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[CustomDilaogListItemType.values().length];
                        try {
                            iArr[CustomDilaogListItemType.CONTENT.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int position) {
                    DilaogTimeData dilaogTimeData;
                    List<DilaogTimeData> times = ButtonsRecyclerViewAdapter.this.getTimes();
                    CustomDilaogListItemType itemType = (times == null || (dilaogTimeData = times.get(position)) == null) ? null : dilaogTimeData.getItemType();
                    if ((itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itemType.ordinal()]) != 1) {
                        return ButtonsRecyclerViewAdapter.this.getRecyclerviewWidth();
                    }
                    ButtonsRecyclerViewAdapter buttonsRecyclerViewAdapter = ButtonsRecyclerViewAdapter.this;
                    return (int) (buttonsRecyclerViewAdapter.getTimeTextWidth(buttonsRecyclerViewAdapter.getTimes().get(position).getTime()) + (ButtonsRecyclerViewAdapter.this.getContext().getResources().getDimension(R.dimen.custom_dialog_padding) * 2) + ButtonsRecyclerViewAdapter.this.getContext().getResources().getDimension(R.dimen.margin_xlarge));
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, final int position) {
        DilaogTimeData dilaogTimeData;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<DilaogTimeData> list = this.times;
        CustomDilaogListItemType itemType = (list == null || (dilaogTimeData = list.get(position)) == null) ? null : dilaogTimeData.getItemType();
        int i = itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itemType.ordinal()];
        if (i == 1) {
            ((BundleListTitleViewHolder) holder).getTitle().setText(this.times.get(position).getBundleTitle());
            return;
        }
        if (i != 2) {
            return;
        }
        ButtonsRecyclerViewHolder buttonsRecyclerViewHolder = (ButtonsRecyclerViewHolder) holder;
        buttonsRecyclerViewHolder.getTime().setEnabled(this.times.get(position).getIsEnable() && !this.times.get(position).getIsInventoryNotEnough());
        buttonsRecyclerViewHolder.getTime().setSelected(this.times.get(position).getIsSelected());
        buttonsRecyclerViewHolder.getTime().setText(this.times.get(position).getTime());
        buttonsRecyclerViewHolder.getTime().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.ButtonsRecyclerViewAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonsRecyclerViewAdapter.onBindViewHolder$lambda$1(this.f$0, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == CustomDilaogListItemType.TITLE.ordinal()) {
            View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.custom_dialog_title_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new BundleListTitleViewHolder(viewInflate);
        }
        if (viewType == CustomDilaogListItemType.CONTENT.ordinal()) {
            View viewInflate2 = LayoutInflater.from(this.context).inflate(R.layout.time_button, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new ButtonsRecyclerViewHolder(viewInflate2);
        }
        if (viewType == CustomDilaogListItemType.DIVIDER_LINE.ordinal()) {
            View viewInflate3 = LayoutInflater.from(this.context).inflate(R.layout.custom_dialog_divider_line_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
            return new BundleListDividerLineViewHolder(viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(this.context).inflate(R.layout.time_button, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
        return new ButtonsRecyclerViewHolder(viewInflate4);
    }

    public final void resetTimes() {
        List<DilaogTimeData> list = this.times;
        if (list != null) {
            for (DilaogTimeData dilaogTimeData : list) {
                dilaogTimeData.setSelected(false);
                dilaogTimeData.setSelectedTime(false);
                if (!dilaogTimeData.getIsEnable() && !dilaogTimeData.getIsInventoryNotEnough()) {
                    dilaogTimeData.setEnable(true);
                }
            }
        }
        this.bundleSetFirstSelectedTitle = null;
        notifyDataSetChanged();
    }

    public final void setBundleSetFirstSelectedTitle(String str) {
        this.bundleSetFirstSelectedTitle = str;
    }

    public final void setRecyclerviewWidth(int i) {
        this.recyclerviewWidth = i;
    }

    public final void setSelectedOfferId(String str) {
        this.selectedOfferId = str;
    }
}
