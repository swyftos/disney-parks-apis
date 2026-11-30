package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.myplanrevamp.databinding.MyplanReminderItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.MyplanSetReminderItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.MyPlanReminderModel;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSetReminderViewModel;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ReminderSettingConfig;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.views.RoundedCornerImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0011\u001a\u00020\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013J \u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002J\u0018\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSetReminderAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanSetReminderItemLayoutBinding;", "context", "Landroid/content/Context;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSetReminderViewModel;", "dataList", "", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSetReminderViewModel;Ljava/util/List;)V", "isShowWithItemTip", "", "isShowPurchaseItemTip", "refreshData", "", "", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "initTipTextView", "initPurchaseItemShowTimeView", "initShowTimeListAdapter", "ReminderMenuAdapter", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSetReminderAdapter extends ViewBindingBaseAdapter<MyPlanReminderModel, MyplanSetReminderItemLayoutBinding> {
    private final ACPUtils acpUtils;
    private final Context context;
    private final List<MyPlanReminderModel> dataList;
    private boolean isShowPurchaseItemTip;
    private boolean isShowWithItemTip;
    private final MyPlanSetReminderViewModel viewModel;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanSetReminderAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, MyplanSetReminderItemLayoutBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/MyplanSetReminderItemLayoutBinding;", 0);
        }

        public final MyplanSetReminderItemLayoutBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return MyplanSetReminderItemLayoutBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J.\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSetReminderAdapter$ReminderMenuAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanReminderItemBinding;", "reminderSpan", "", "isTheaterShows", "", "myPlanReminderModel", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "showTimes", "", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSetReminderAdapter;JZLcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;Ljava/util/List;)V", "bindData", "", "binding", "timeHHmmStr", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "handleTimeItemClick", "selectTimes", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ReminderMenuAdapter extends ViewBindingBaseAdapter<String, MyplanReminderItemBinding> {
        private final boolean isTheaterShows;
        private final MyPlanReminderModel myPlanReminderModel;
        private final long reminderSpan;
        final /* synthetic */ MyPlanSetReminderAdapter this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanSetReminderAdapter$ReminderMenuAdapter$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(3, MyplanReminderItemBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/MyplanReminderItemBinding;", 0);
            }

            public final MyplanReminderItemBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return MyplanReminderItemBinding.inflate(p0, viewGroup, z);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReminderMenuAdapter(MyPlanSetReminderAdapter myPlanSetReminderAdapter, long j, boolean z, MyPlanReminderModel myPlanReminderModel, List<String> showTimes) {
            super(myPlanSetReminderAdapter.context, AnonymousClass1.INSTANCE, showTimes);
            Intrinsics.checkNotNullParameter(myPlanReminderModel, "myPlanReminderModel");
            Intrinsics.checkNotNullParameter(showTimes, "showTimes");
            this.this$0 = myPlanSetReminderAdapter;
            this.reminderSpan = j;
            this.isTheaterShows = z;
            this.myPlanReminderModel = myPlanReminderModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bindData$lambda$0(ReminderMenuAdapter reminderMenuAdapter, MyplanReminderItemBinding myplanReminderItemBinding, List list, String str, int i, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            reminderMenuAdapter.handleTimeItemClick(myplanReminderItemBinding, list, str, i);
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        private final void handleTimeItemClick(MyplanReminderItemBinding binding, List<String> selectTimes, String timeHHmmStr, int position) {
            if (selectTimes.contains(timeHHmmStr)) {
                selectTimes.remove(timeHHmmStr);
                binding.showReminderTime.setSelected(false);
            } else {
                FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
                if (finderReminderUtil.isTimeOut(timeHHmmStr)) {
                    selectTimes.remove(timeHHmmStr);
                    binding.showReminderTime.setSelected(false);
                    this.this$0.viewModel.showReminderToast(MyPlanFacilityAdapterUtils.INSTANCE.buildReminderToastCopy(this.this$0.context, this.this$0.acpUtils.getFinderReminderNotification().getShowTimeExpired(), R.string.finder_set_reminder_out_time), MulanBanner.BannerType.WARNING);
                } else if (this.isTheaterShows && finderReminderUtil.checkTimeScope(timeHHmmStr, 11L)) {
                    selectTimes.remove(timeHHmmStr);
                    binding.showReminderTime.setSelected(false);
                    this.this$0.viewModel.showReminderToast(MyPlanFacilityAdapterUtils.INSTANCE.buildReminderToastCopy(this.this$0.context, this.this$0.acpUtils.getFinderReminderNotification().getShowTimeExpired(), R.string.finder_set_reminder_out_time), MulanBanner.BannerType.WARNING);
                } else if (finderReminderUtil.checkTimeScope(timeHHmmStr, this.reminderSpan)) {
                    selectTimes.remove(timeHHmmStr);
                    binding.showReminderTime.setSelected(false);
                    this.this$0.viewModel.showReminderToast(MyPlanFacilityAdapterUtils.INSTANCE.buildReminderToastCopy(this.this$0.context, this.this$0.acpUtils.getFinderReminderNotification().getShowTimeWillStart(), R.string.finder_set_reminder_scope_time), MulanBanner.BannerType.WARNING);
                } else {
                    selectTimes.add(timeHHmmStr);
                    binding.showReminderTime.setSelected(true);
                }
            }
            this.this$0.viewModel.updateReminderList(this.myPlanReminderModel);
        }

        @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
        public void bindData(final MyplanReminderItemBinding binding, final String timeHHmmStr, final int position) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            Intrinsics.checkNotNullParameter(timeHHmmStr, "timeHHmmStr");
            final List<String> selectTimes = this.myPlanReminderModel.getSelectTimes();
            boolean zContains = selectTimes.contains(timeHHmmStr);
            binding.showReminderTime.setSelected(zContains);
            binding.showReminderTime.setText(timeHHmmStr);
            binding.showReminderTime.setTextAppearance(zContains ? R.style.showTimeSelect : R.style.showTimeNormal);
            binding.showReminderTime.setBackground(ContextCompat.getDrawable(this.this$0.context, zContains ? R.drawable.btn_filter_floating_checked : R.drawable.btn_filter_floating_unchecked));
            binding.showReminderTime.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanSetReminderAdapter$ReminderMenuAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyPlanSetReminderAdapter.ReminderMenuAdapter.bindData$lambda$0(this.f$0, binding, selectTimes, timeHHmmStr, position, view);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanSetReminderAdapter(Context context, ACPUtils acpUtils, MyPlanSetReminderViewModel viewModel, List<MyPlanReminderModel> dataList) {
        super(context, AnonymousClass1.INSTANCE, dataList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.context = context;
        this.acpUtils = acpUtils;
        this.viewModel = viewModel;
        this.dataList = dataList;
    }

    private final void initPurchaseItemShowTimeView(MyplanSetReminderItemLayoutBinding binding, MyPlanReminderModel item) {
        String strJoinToString$default;
        if (item.isWishItem() == null || !Intrinsics.areEqual(item.isWishItem(), Boolean.FALSE)) {
            binding.showTimeTv.setVisibility(8);
        } else {
            List<String> showTimes = item.getShowTimes();
            if (showTimes == null || (strJoinToString$default = CollectionsKt.joinToString$default(showTimes, " ｜ ", null, null, 0, null, null, 62, null)) == null) {
                strJoinToString$default = "";
            }
            binding.showTimeTv.setText(strJoinToString$default);
            binding.showTimeTv.setVisibility(!TextUtils.isEmpty(strJoinToString$default) ? 0 : 8);
        }
        binding.showTimeTv.setVisibility((item.isWishItem() == null || !Intrinsics.areEqual(item.isWishItem(), Boolean.FALSE)) ? 8 : 0);
    }

    private final void initShowTimeListAdapter(MyplanSetReminderItemLayoutBinding binding, MyPlanReminderModel item) {
        if (!Intrinsics.areEqual(item.isWishItem(), Boolean.TRUE)) {
            binding.reminderRv.setVisibility(8);
            return;
        }
        List<String> showTimes = item.getShowTimes();
        binding.reminderRv.setAdapter(new ReminderMenuAdapter(this, MyPlanFacilityAdapterUtils.INSTANCE.getReminderSpanMinute(this.acpUtils, item.isTheaterShow()), item.isTheaterShow(), item, (showTimes == null || showTimes.isEmpty()) ? new ArrayList() : CollectionsKt.toMutableList((Collection) item.getShowTimes())));
        binding.reminderRv.setVisibility(0);
    }

    private final void initTipTextView(MyplanSetReminderItemLayoutBinding binding, MyPlanReminderModel item) {
        String purchasedItemHeaderMsg;
        String pageSubtitle;
        String str = "";
        if (item.getIsShowTip() && Intrinsics.areEqual(item.isWishItem(), Boolean.TRUE)) {
            this.isShowWithItemTip = true;
            ReminderSettingConfig myPlanShowTimeReminderConfig = this.acpUtils.getMyPlanShowTimeReminderConfig();
            if (myPlanShowTimeReminderConfig != null && (pageSubtitle = myPlanShowTimeReminderConfig.getPageSubtitle()) != null) {
                str = pageSubtitle;
            }
            binding.reminderTipTv.setText(str);
            binding.reminderTipTv.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
            return;
        }
        if (!item.getIsShowTip() || !Intrinsics.areEqual(item.isWishItem(), Boolean.FALSE)) {
            binding.reminderTipTv.setVisibility(8);
            return;
        }
        this.isShowPurchaseItemTip = true;
        binding.reminderTipTv.setVisibility(0);
        ReminderSettingConfig myPlanShowTimeReminderConfig2 = this.acpUtils.getMyPlanShowTimeReminderConfig();
        if (myPlanShowTimeReminderConfig2 != null && (purchasedItemHeaderMsg = myPlanShowTimeReminderConfig2.getPurchasedItemHeaderMsg()) != null) {
            str = purchasedItemHeaderMsg;
        }
        binding.reminderTipTv.setText(str);
        binding.reminderTipTv.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(MyplanSetReminderItemLayoutBinding binding, MyPlanReminderModel item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        initTipTextView(binding, item);
        initPurchaseItemShowTimeView(binding, item);
        initShowTimeListAdapter(binding, item);
        binding.previewIv.setType(0);
        MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
        TextView defaultPreviewTv = binding.defaultPreviewTv;
        Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
        RoundedCornerImageView previewIv = binding.previewIv;
        Intrinsics.checkNotNullExpressionValue(previewIv, "previewIv");
        myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, previewIv, item.getFinderItem());
        binding.titleTv.setText(item.getFinderItem().getName());
        binding.lastDividerView.setVisibility(position == CollectionsKt.getLastIndex(this.dataList) ? 0 : 8);
        binding.bottomDividerView.setVisibility(position == CollectionsKt.getLastIndex(this.dataList) ? 8 : 0);
    }

    public final void refreshData(List<MyPlanReminderModel> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.isShowWithItemTip = false;
        this.isShowPurchaseItemTip = false;
        super.updateData(dataList);
    }
}
