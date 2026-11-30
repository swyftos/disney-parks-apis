package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanDspCancelItemBinding;
import com.disney.wdpro.myplanrevamp.model.CancelTicketInfo;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.google.android.material.imageview.ShapeableImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ \u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\"\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanCancelDSPListAdapter;", "Lcom/disney/wdpro/support/adapter/ViewBindingBaseAdapter;", "Lcom/disney/wdpro/myplanrevamp/model/CancelTicketInfo;", "Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanDspCancelItemBinding;", "context", "Landroid/content/Context;", "cancelTicketList", "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "clickLister", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanCancelDSPListAdapter$OnClickLister;", "setOnClickListener", "", "listener", "bindData", "binding", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "loadImage", "imageView", "Landroid/widget/ImageView;", "isTicketType", "", "imgUrl", "", "OnClickLister", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanCancelDSPListAdapter extends ViewBindingBaseAdapter<CancelTicketInfo, CellMyplanDspCancelItemBinding> {
    private OnClickLister clickLister;
    private final Context context;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.adapters.MyPlanCancelDSPListAdapter$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, CellMyplanDspCancelItemBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanDspCancelItemBinding;", 0);
        }

        public final CellMyplanDspCancelItemBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return CellMyplanDspCancelItemBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanCancelDSPListAdapter$OnClickLister;", "", "onGuestPhotoClick", "", "ticketVid", "", "displayName", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnClickLister {
        void onGuestPhotoClick(String ticketVid, String displayName);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanCancelDSPListAdapter(Context context, List<CancelTicketInfo> cancelTicketList) {
        super(context, AnonymousClass1.INSTANCE, cancelTicketList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelTicketList, "cancelTicketList");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindData$lambda$1$lambda$0(MyPlanCancelDSPListAdapter myPlanCancelDSPListAdapter, CancelTicketInfo cancelTicketInfo, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnClickLister onClickLister = myPlanCancelDSPListAdapter.clickLister;
        if (onClickLister != null) {
            String ticketVid = cancelTicketInfo.getTicketVid();
            if (ticketVid == null) {
                ticketVid = "";
            }
            String displayName = cancelTicketInfo.getDisplayName();
            onClickLister.onGuestPhotoClick(ticketVid, displayName != null ? displayName : "");
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void loadImage(ImageView imageView, boolean isTicketType, String imgUrl) {
        if (imgUrl == null || imgUrl.length() == 0) {
            Glide.with(this.context).load(Integer.valueOf(isTicketType ? R.drawable.dsp_ticket_card : R.drawable.ap_default)).into(imageView);
        } else {
            Glide.with(this.context).load(imgUrl).into(imageView);
        }
    }

    @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter
    public void bindData(CellMyplanDspCancelItemBinding binding, final CancelTicketInfo item, int position) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(item, "item");
        ShapeableImageView imageView = binding.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        loadImage(imageView, Intrinsics.areEqual(item.getTicketIsPass(), Boolean.FALSE), item.getImageUrl());
        binding.nameTv.setText(item.getDisplayName());
        binding.categoryNameTv.setText(item.getTicketCategoryName());
        binding.checkBoxIcon.setImageResource(item.isSelected() ? R.drawable.icon_dsp_cancel_selected_check : R.drawable.icon_dsp_cancel_uncheck);
        binding.dspCancelItemView.setBackgroundResource(item.isSelected() ? R.drawable.dsp_cancel_item_selected_bg : R.drawable.dsp_cancel_item_layout_bg);
        binding.photoTv.setVisibility(Intrinsics.areEqual(item.getEntrancePhotoVisible(), Boolean.TRUE) ? 0 : 8);
        binding.photoTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanCancelDSPListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanCancelDSPListAdapter.bindData$lambda$1$lambda$0(this.f$0, item, view);
            }
        });
    }

    public final void setOnClickListener(OnClickLister listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickLister = listener;
    }
}
