package com.disney.wdpro.myplanrevamp.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.databinding.MyplanEntryPassTicketItemBinding;
import com.disney.wdpro.myplanrevamp.model.TicketInfo;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0013H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanEntryPassTicketListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "context", "Landroid/content/Context;", "ticketInfos", "", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "onItemClick", "Lkotlin/Function1;", "", "setOnItemClickListener", "listener", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "TicketListHolder", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanEntryPassTicketListAdapter extends RecyclerView.Adapter {
    private Context context;
    private Function1 onItemClick;
    private final List<TicketInfo> ticketInfos;

    @NBSInstrumented
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanEntryPassTicketListAdapter$TicketListHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanEntryPassTicketItemBinding;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanEntryPassTicketListAdapter;Lcom/disney/wdpro/myplanrevamp/databinding/MyplanEntryPassTicketItemBinding;)V", "binding", "getBinding", "()Lcom/disney/wdpro/myplanrevamp/databinding/MyplanEntryPassTicketItemBinding;", ScanFragment.SERVICE_URL_ACTION_PARAM, "", "ticketInfo", "Lcom/disney/wdpro/myplanrevamp/model/TicketInfo;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class TicketListHolder extends RecyclerView.ViewHolder {
        private final MyplanEntryPassTicketItemBinding binding;
        final /* synthetic */ MyPlanEntryPassTicketListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketListHolder(MyPlanEntryPassTicketListAdapter myPlanEntryPassTicketListAdapter, MyplanEntryPassTicketItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = myPlanEntryPassTicketListAdapter;
            this.binding = itemBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SensorsDataInstrumented
        public static final void bind$lambda$0(MyPlanEntryPassTicketListAdapter myPlanEntryPassTicketListAdapter, TicketInfo ticketInfo, View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Function1 function1 = myPlanEntryPassTicketListAdapter.onItemClick;
            if (function1 != null) {
                function1.invoke(ticketInfo);
            }
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        public final void bind(final TicketInfo ticketInfo) {
            Intrinsics.checkNotNullParameter(ticketInfo, "ticketInfo");
            String cardBackgroundImage = ticketInfo.getCardBackgroundImage();
            if (!TextUtils.isEmpty(cardBackgroundImage)) {
                Glide.with(this.this$0.context).load(cardBackgroundImage).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanEntryPassTicketListAdapter$TicketListHolder$bind$1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(Drawable placeholder) {
                    }

                    public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        this.this$0.getBinding().itemCardView.setBackground(resource);
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                    }
                });
            }
            this.binding.ticketCategoryNameTv.setText(ticketInfo.getTicketCategoryName());
            this.binding.ticketOwnerNameTv.setText(ticketInfo.getTicketOwnerName());
            this.binding.ticketMaskVidTv.setText(ticketInfo.getTicketMaskedVid());
            this.binding.availableDateTv.setText(ticketInfo.getAvailableDateText());
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            viewUtils.setTextViewColor(this.binding.ticketCategoryNameTv, ticketInfo.getCardFontColor());
            viewUtils.setTextViewColor(this.binding.ticketOwnerNameTv, ticketInfo.getCardFontColor());
            viewUtils.setTextViewColor(this.binding.ticketMaskVidTv, ticketInfo.getCardFontColor());
            viewUtils.setTextViewColor(this.binding.availableDateTv, ticketInfo.getCardFontColor());
            ConstraintLayout constraintLayout = this.binding.itemCardView;
            final MyPlanEntryPassTicketListAdapter myPlanEntryPassTicketListAdapter = this.this$0;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanEntryPassTicketListAdapter$TicketListHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyPlanEntryPassTicketListAdapter.TicketListHolder.bind$lambda$0(myPlanEntryPassTicketListAdapter, ticketInfo, view);
                }
            });
        }

        public final MyplanEntryPassTicketItemBinding getBinding() {
            return this.binding;
        }
    }

    public MyPlanEntryPassTicketListAdapter(Context context, List<TicketInfo> ticketInfos) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ticketInfos, "ticketInfos");
        this.ticketInfos = ticketInfos;
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.ticketInfos.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof TicketListHolder) {
            ((TicketListHolder) holder).bind(this.ticketInfos.get(position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MyplanEntryPassTicketItemBinding myplanEntryPassTicketItemBindingInflate = MyplanEntryPassTicketItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(myplanEntryPassTicketItemBindingInflate, "inflate(...)");
        return new TicketListHolder(this, myplanEntryPassTicketItemBindingInflate);
    }

    public final void setOnItemClickListener(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClick = listener;
    }
}
