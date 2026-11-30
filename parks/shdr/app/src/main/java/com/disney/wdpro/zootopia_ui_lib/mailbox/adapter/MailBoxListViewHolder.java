package com.disney.wdpro.zootopia_ui_lib.mailbox.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.SHDRTime;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaItemLoadmoreLayoutBinding;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaItemMailboxHintLayoutBinding;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaItemMailboxListBroadcastBinding;
import com.disney.wdpro.zootopia_ui_lib.databinding.ZootopiaItemMailboxListCouponBinding;
import com.disney.wdpro.zootopia_ui_lib.mailbox.vm.ZootopiaMailBoxViewModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.MailListViewTypeWrapper;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailBoxListItemModel;
import com.disney.wdpro.zootopia_ui_lib.model.mailbox.ZootopiaMailboxMessageModel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 +2\u00020\u0001:\u0005'()*+B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0004J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0011J\u0018\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0001\u0004,-./¨\u00060"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "rootView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mResource", "Landroid/content/res/Resources;", "getMResource", "()Landroid/content/res/Resources;", "ONE_MINUTE_IN_MILLISECONDS", "", "SOURCE_TIME_SPLIT", "", "DEST_TIME_SPLIT", "disneyTimeUtil", "Lcom/disney/wdpro/support/util/SHDRTime;", "receivedDate", "Ljava/util/Date;", "getIntuitiveReceiveTime", "createTime", "getTimeMilliseconds", "", "time", "loadSpeciesClaw", "", "view", "Landroid/widget/ImageView;", "speciesClawUrl", "onBindItemData", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "getItemView", "getDeleteView", "BroadcastViewHolder", "CouponViewHolder", "HintViewHolder", "LoadMoreViewHolder", "Companion", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$BroadcastViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$CouponViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$HintViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$LoadMoreViewHolder;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MailBoxListViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String DEST_TIME_SPLIT;
    private final int ONE_MINUTE_IN_MILLISECONDS;
    private final String SOURCE_TIME_SPLIT;
    private SHDRTime disneyTimeUtil;
    private final Context mContext;
    private final Resources mResource;
    private Date receivedDate;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$BroadcastViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/SyncReadStatus;", "bindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemMailboxListBroadcastBinding;", "<init>", "(Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemMailboxListBroadcastBinding;)V", "mHeight", "", "mRatio", "", "onBindItemData", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "syncReadStatus", "isRead", "", "getItemView", "Landroid/view/View;", "getDeleteView", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BroadcastViewHolder extends MailBoxListViewHolder implements SyncReadStatus {
        private final ZootopiaItemMailboxListBroadcastBinding bindingView;
        private int mHeight;
        private float mRatio;

        /* JADX WARN: Illegal instructions before constructor call */
        public BroadcastViewHolder(ZootopiaItemMailboxListBroadcastBinding bindingView) {
            Intrinsics.checkNotNullParameter(bindingView, "bindingView");
            LinearLayout root = bindingView.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root, null);
            this.bindingView = bindingView;
            this.mRatio = 0.50868756f;
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            int screenRealWidth = densityUtils.getScreenRealWidth(getMContext());
            this.mHeight = (int) ((screenRealWidth - densityUtils.dipToPx(getMContext(), 48.0f)) * this.mRatio);
            float f = screenRealWidth;
            bindingView.glBaseLineLeft.setGuidelineBegin((int) (0.053333335f * f));
            bindingView.glBaseLineRight.setGuidelineEnd((int) (0.24533333f * f));
            bindingView.glBaseLineRight2.setGuidelineEnd((int) (f * 0.021333333f));
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public View getDeleteView() {
            return this.bindingView.layoutDelete.llDeleteRootContainer;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public View getItemView() {
            return this.bindingView.clRootContainer;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public void onBindItemData(int position, ZootopiaMailBoxListItemModel itemData) {
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            super.onBindItemData(position, itemData);
            if (!(itemData instanceof ZootopiaMailBoxListItemModel.BroadcastModel)) {
                throw new IllegalArgumentException("Broadcast ViewHolder must bind ZootopiaMailBoxListItemModel BroadcastModel");
            }
            ConstraintLayout constraintLayout = this.bindingView.clRootContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = this.mHeight;
            constraintLayout.setLayoutParams(layoutParams);
            ZootopiaMailboxMessageModel itemData2 = ((ZootopiaMailBoxListItemModel.BroadcastModel) itemData).getItemData();
            TextView textView = this.bindingView.tvTitle;
            String title = itemData2.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = this.bindingView.tvDescription;
            String content = itemData2.getContent();
            textView2.setText(content != null ? content : "");
            this.bindingView.tvDate.setText(getIntuitiveReceiveTime(itemData2.getCreateTime()));
            ImageView ivSpeciesClaw = this.bindingView.ivSpeciesClaw;
            Intrinsics.checkNotNullExpressionValue(ivSpeciesClaw, "ivSpeciesClaw");
            loadSpeciesClaw(ivSpeciesClaw, itemData2.getSpeciesClaw());
            syncReadStatus(itemData2.isRead());
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.SyncReadStatus
        public void syncReadStatus(boolean isRead) {
            this.bindingView.tvReadStatus.setText(getMResource().getString(isRead ? R.string.zootopia_mailbox_read : R.string.zootopia_mailbox_unread));
            this.bindingView.ivSpeciesClaw.setVisibility(!isRead ? 0 : 4);
            this.bindingView.clRootContainer.setBackgroundResource(isRead ? R.mipmap.zootopia_bg_mailbox_list_broadcast_item_read : R.mipmap.zootopia_bg_mailbox_list_broadcast_item_unread);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$Companion;", "", "<init>", "()V", "createViewHolder", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MailBoxListViewHolder createViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
            if (viewType == MailListViewTypeWrapper.Broadcast.getValue()) {
                ZootopiaItemMailboxListBroadcastBinding zootopiaItemMailboxListBroadcastBindingInflate = ZootopiaItemMailboxListBroadcastBinding.inflate(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(zootopiaItemMailboxListBroadcastBindingInflate, "inflate(...)");
                return new BroadcastViewHolder(zootopiaItemMailboxListBroadcastBindingInflate);
            }
            if (viewType == MailListViewTypeWrapper.Coupon.getValue()) {
                ZootopiaItemMailboxListCouponBinding zootopiaItemMailboxListCouponBindingInflate = ZootopiaItemMailboxListCouponBinding.inflate(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(zootopiaItemMailboxListCouponBindingInflate, "inflate(...)");
                return new CouponViewHolder(zootopiaItemMailboxListCouponBindingInflate);
            }
            if (viewType == MailListViewTypeWrapper.LoadMore.getValue()) {
                ZootopiaItemLoadmoreLayoutBinding zootopiaItemLoadmoreLayoutBindingInflate = ZootopiaItemLoadmoreLayoutBinding.inflate(layoutInflaterFrom, parent, false);
                Intrinsics.checkNotNullExpressionValue(zootopiaItemLoadmoreLayoutBindingInflate, "inflate(...)");
                return new LoadMoreViewHolder(zootopiaItemLoadmoreLayoutBindingInflate);
            }
            ZootopiaItemMailboxHintLayoutBinding zootopiaItemMailboxHintLayoutBindingInflate = ZootopiaItemMailboxHintLayoutBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(zootopiaItemMailboxHintLayoutBindingInflate, "inflate(...)");
            return new HintViewHolder(zootopiaItemMailboxHintLayoutBindingInflate);
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\rH\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$CouponViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/SyncReadStatus;", "bindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemMailboxListCouponBinding;", "<init>", "(Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemMailboxListCouponBinding;)V", "mHeight", "", "mZHRatio", "", "mENRatio", "isChineseLanguage", "", "onBindItemData", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "syncReadStatus", "isRead", "getItemView", "Landroid/view/View;", "getDeleteView", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CouponViewHolder extends MailBoxListViewHolder implements SyncReadStatus {
        private final ZootopiaItemMailboxListCouponBinding bindingView;
        private final boolean isChineseLanguage;
        private float mENRatio;
        private int mHeight;
        private float mZHRatio;

        /* JADX WARN: Illegal instructions before constructor call */
        public CouponViewHolder(ZootopiaItemMailboxListCouponBinding bindingView) {
            float f;
            float f2;
            Intrinsics.checkNotNullParameter(bindingView, "bindingView");
            LinearLayout root = bindingView.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root, null);
            this.bindingView = bindingView;
            this.mZHRatio = 2.7598255f;
            this.mENRatio = 2.0932434f;
            boolean zIsSimpleChinese = LanguageChangeManager.INSTANCE.isSimpleChinese(getMContext());
            this.isChineseLanguage = zIsSimpleChinese;
            DensityUtils densityUtils = DensityUtils.INSTANCE;
            int screenRealWidth = densityUtils.getScreenRealWidth(getMContext());
            int iDipToPx = screenRealWidth - densityUtils.dipToPx(getMContext(), 48.0f);
            if (zIsSimpleChinese) {
                f = iDipToPx;
                f2 = this.mZHRatio;
            } else {
                f = iDipToPx;
                f2 = this.mENRatio;
            }
            this.mHeight = (int) (f / f2);
            ConstraintLayout constraintLayout = bindingView.clRootContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.height = this.mHeight;
            constraintLayout.setLayoutParams(layoutParams);
            float f3 = screenRealWidth;
            bindingView.glBaseLineLeft.setGuidelineBegin((int) (0.13066667f * f3));
            bindingView.glBaseLineRight.setGuidelineEnd((int) (0.24533333f * f3));
            bindingView.glBaseLineRight2.setGuidelineEnd((int) (f3 * 0.021333333f));
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public View getDeleteView() {
            return this.bindingView.layoutDelete.llDeleteRootContainer;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public View getItemView() {
            return this.bindingView.clRootContainer;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public void onBindItemData(int position, ZootopiaMailBoxListItemModel itemData) {
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            super.onBindItemData(position, itemData);
            if (!(itemData instanceof ZootopiaMailBoxListItemModel.CouponModel)) {
                throw new IllegalArgumentException("Coupon ViewHolder must bind ZootopiaMailBoxListItemModel CouponModel");
            }
            ZootopiaMailBoxListItemModel.CouponModel couponModel = (ZootopiaMailBoxListItemModel.CouponModel) itemData;
            ZootopiaMailboxMessageModel itemData2 = couponModel.getItemData();
            TextView textView = this.bindingView.tvTitle;
            String title = itemData2.getTitle();
            if (title == null) {
                title = "";
            }
            textView.setText(title);
            TextView textView2 = this.bindingView.tvDescription;
            String content = itemData2.getContent();
            textView2.setText(content != null ? content : "");
            this.bindingView.tvDescription.setMaxLines(this.isChineseLanguage ? 2 : 4);
            this.bindingView.tvDate.setText(getIntuitiveReceiveTime(itemData2.getCreateTime()));
            ImageView ivSpeciesClaw = this.bindingView.ivSpeciesClaw;
            Intrinsics.checkNotNullExpressionValue(ivSpeciesClaw, "ivSpeciesClaw");
            loadSpeciesClaw(ivSpeciesClaw, couponModel.getItemData().getSpeciesClaw());
            syncReadStatus(itemData2.isRead());
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.SyncReadStatus
        public void syncReadStatus(boolean isRead) {
            int i;
            this.bindingView.tvReadStatus.setText(getMResource().getString(isRead ? R.string.zootopia_mailbox_read : R.string.zootopia_mailbox_unread));
            this.bindingView.ivSpeciesClaw.setVisibility(!isRead ? 0 : 4);
            ConstraintLayout constraintLayout = this.bindingView.clRootContainer;
            if (isRead) {
                i = this.isChineseLanguage ? R.mipmap.zootopia_bg_mailbox_list_coupon_item_read_zh : R.mipmap.zootopia_bg_mailbox_list_coupon_item_read_en;
            } else {
                i = this.isChineseLanguage ? R.mipmap.zootopia_bg_mailbox_list_coupon_item_unread_zh : R.mipmap.zootopia_bg_mailbox_list_coupon_item_unread_en;
            }
            constraintLayout.setBackgroundResource(i);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$HintViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "bindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemMailboxHintLayoutBinding;", "<init>", "(Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemMailboxHintLayoutBinding;)V", "onBindItemData", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HintViewHolder extends MailBoxListViewHolder {
        private final ZootopiaItemMailboxHintLayoutBinding bindingView;

        /* JADX WARN: Illegal instructions before constructor call */
        public HintViewHolder(ZootopiaItemMailboxHintLayoutBinding bindingView) {
            Intrinsics.checkNotNullParameter(bindingView, "bindingView");
            LinearLayout root = bindingView.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root, null);
            this.bindingView = bindingView;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public void onBindItemData(int position, ZootopiaMailBoxListItemModel itemData) {
            String string;
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            super.onBindItemData(position, itemData);
            if (!(itemData instanceof ZootopiaMailBoxListItemModel.HintModel)) {
                throw new IllegalArgumentException("Hint ViewHolder must bind ZootopiaMailBoxListItemModel HintModel");
            }
            String messageType = ((ZootopiaMailBoxListItemModel.HintModel) itemData).getMessageType();
            if (Intrinsics.areEqual(messageType, ZootopiaMailBoxViewModel.MESSAGE_TYPE_BROADCAST)) {
                string = getMContext().getResources().getString(R.string.zootopia_mailbox_broadcast_footer_tips);
            } else {
                string = Intrinsics.areEqual(messageType, ZootopiaMailBoxViewModel.MESSAGE_TYPE_COUPON) ? getMContext().getResources().getString(R.string.zootopia_mailbox_coupon_footer_tips) : "";
            }
            Intrinsics.checkNotNull(string);
            this.bindingView.tvTips.setText(string);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder$LoadMoreViewHolder;", "Lcom/disney/wdpro/zootopia_ui_lib/mailbox/adapter/MailBoxListViewHolder;", "bindingView", "Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemLoadmoreLayoutBinding;", "<init>", "(Lcom/disney/wdpro/zootopia_ui_lib/databinding/ZootopiaItemLoadmoreLayoutBinding;)V", "onBindItemData", "", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "itemData", "Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ZootopiaMailBoxListItemModel;", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LoadMoreViewHolder extends MailBoxListViewHolder {
        private final ZootopiaItemLoadmoreLayoutBinding bindingView;

        /* JADX WARN: Illegal instructions before constructor call */
        public LoadMoreViewHolder(ZootopiaItemLoadmoreLayoutBinding bindingView) {
            Intrinsics.checkNotNullParameter(bindingView, "bindingView");
            LinearLayout root = bindingView.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root, null);
            this.bindingView = bindingView;
        }

        @Override // com.disney.wdpro.zootopia_ui_lib.mailbox.adapter.MailBoxListViewHolder
        public void onBindItemData(int position, ZootopiaMailBoxListItemModel itemData) {
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            super.onBindItemData(position, itemData);
            Glide.with(getMContext()).asGif().load(Integer.valueOf(R.drawable.zootopia_mailbox_loadmore_animation)).into(this.bindingView.ivLoadingAnimation);
        }
    }

    private MailBoxListViewHolder(View view) {
        super(view);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mContext = context;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.mResource = resources;
        this.ONE_MINUTE_IN_MILLISECONDS = 60000;
        this.SOURCE_TIME_SPLIT = Constants.STRIP_LINE;
        this.DEST_TIME_SPLIT = Constants.STRIP_LINE;
    }

    public /* synthetic */ MailBoxListViewHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(view);
    }

    public static final MailBoxListViewHolder createViewHolder(ViewGroup viewGroup, int i) {
        return INSTANCE.createViewHolder(viewGroup, i);
    }

    private final long getTimeMilliseconds(String time) {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(time);
            this.receivedDate = date;
            if (date != null) {
                return date.getTime();
            }
            return 0L;
        } catch (ParseException e) {
            ExceptionHandler.parse(e);
            return 0L;
        }
    }

    public View getDeleteView() {
        return null;
    }

    protected final String getIntuitiveReceiveTime(String createTime) {
        String str;
        int length;
        if (createTime == null || createTime.length() == 0) {
            return "";
        }
        try {
            str = createTime;
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
                long timeMilliseconds = getTimeMilliseconds(str);
                if (this.disneyTimeUtil == null) {
                    this.disneyTimeUtil = new SHDRTime(this.mContext);
                }
                if (timeMilliseconds > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - timeMilliseconds;
                    Date time = Calendar.getInstance().getTime();
                    SHDRTime sHDRTime = this.disneyTimeUtil;
                    Intrinsics.checkNotNull(sHDRTime);
                    int iDaysBetween = sHDRTime.daysBetween(this.receivedDate, time);
                    if (jCurrentTimeMillis <= this.ONE_MINUTE_IN_MILLISECONDS) {
                        return this.mContext.getString(R.string.zootopia_message_just_received);
                    }
                    if (iDaysBetween == 0) {
                        if (listSplit$default.size() > 1 && (length = ((String) listSplit$default.get(1)).length()) > 5) {
                            String strSubstring = ((String) listSplit$default.get(1)).substring(0, length - 3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            return strSubstring;
                        }
                    } else {
                        if (iDaysBetween == 1) {
                            return this.mContext.getString(R.string.zootopia_message_yesterday_received);
                        }
                        SHDRTime sHDRTime2 = this.disneyTimeUtil;
                        Intrinsics.checkNotNull(sHDRTime2);
                        if (sHDRTime2.isSameYear(this.receivedDate, time)) {
                            if (!listSplit$default.isEmpty()) {
                                List listSplit$default2 = StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{this.SOURCE_TIME_SPLIT}, false, 0, 6, (Object) null);
                                if (listSplit$default2.size() > 2) {
                                    return listSplit$default2.get(1) + this.DEST_TIME_SPLIT + listSplit$default2.get(2);
                                }
                            }
                        } else if (!listSplit$default.isEmpty()) {
                            return StringsKt.replace$default((String) listSplit$default.get(0), this.SOURCE_TIME_SPLIT, this.DEST_TIME_SPLIT, false, 4, (Object) null);
                        }
                    }
                }
                return str;
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                return str;
            }
        } catch (Exception e2) {
            e = e2;
            str = createTime;
        }
    }

    public View getItemView() {
        return null;
    }

    protected final Context getMContext() {
        return this.mContext;
    }

    protected final Resources getMResource() {
        return this.mResource;
    }

    public final void loadSpeciesClaw(ImageView view, String speciesClawUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        Glide.with(this.mContext).load(speciesClawUrl).into(view);
    }

    public void onBindItemData(int position, ZootopiaMailBoxListItemModel itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }
}
