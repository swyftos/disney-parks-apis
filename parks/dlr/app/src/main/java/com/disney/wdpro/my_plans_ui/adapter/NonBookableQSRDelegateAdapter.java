package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.CBMedia;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.AdapterUtils;
import com.disney.wdpro.my_plans_ui.decorator.ViewHolderUtils;
import com.disney.wdpro.my_plans_ui.distinctly.DistinctlyConstants;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UINonBookableQSRItem;
import com.disney.wdpro.my_plans_ui.viewholder.ItineraryItemViewHolder;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u000e2\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableQSRDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableQSRDelegateAdapter$NonBookableQSRItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UINonBookableQSRItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "myPlansManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "view", "", "initQSRImageView", "(Lcom/disney/wdpro/support/views/AnimatedImageView;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableQSRDelegateAdapter$NonBookableQSRItemViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableQSRDelegateAdapter$NonBookableQSRItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UINonBookableQSRItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "NonBookableQSRItemViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NonBookableQSRDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NonBookableQSRItemViewHolder, UINonBookableQSRItem> {

    @NotNull
    private final MyPlansManager myPlansManager;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableQSRDelegateAdapter$NonBookableQSRItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/viewholder/ItineraryItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UINonBookableQSRItem;", "", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableQSRDelegateAdapter;Landroid/view/ViewGroup;)V", "", "getAnimationUrl", "()Ljava/lang/String;", "getAnimationSectionKey", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getAnimatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class NonBookableQSRItemViewHolder extends ItineraryItemViewHolder<UINonBookableQSRItem> {
        public NonBookableQSRItemViewHolder(ViewGroup viewGroup) {
            super(viewGroup);
        }

        @NotNull
        public AnimatedImageView getAnimatedImageView() {
            AnimatedImageView animatedImageView = this.animatedImageView;
            Intrinsics.checkNotNullExpressionValue(animatedImageView, "animatedImageView");
            return animatedImageView;
        }

        @NotNull
        public String getAnimationSectionKey() {
            return DistinctlyConstants.MY_PLANS_SECTION_ANIMATION;
        }

        @NotNull
        public String getAnimationUrl() {
            UINonBookableQSRItem itineraryItem = getItineraryItem();
            Intrinsics.checkNotNull(itineraryItem);
            String squareAnimationUrl = itineraryItem.getSquareAnimationUrl();
            Intrinsics.checkNotNullExpressionValue(squareAnimationUrl, "getSquareAnimationUrl(...)");
            return squareAnimationUrl;
        }
    }

    @Inject
    public NonBookableQSRDelegateAdapter(@NotNull x xVar, @NotNull MyPlansManager myPlansManager, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansManager, "myPlansManager");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.time = xVar;
        this.myPlansManager = myPlansManager;
        this.myPlansRepository = myPlansRepository;
    }

    private final void initQSRImageView(AnimatedImageView view) {
        view.setImage(R.drawable.ic_qsr_icon);
        Resources resources = view.getContext().getResources();
        view.setPadding(resources.getDimensionPixelSize(R.dimen.my_plans_qsr_left_top_padding), resources.getDimensionPixelSize(R.dimen.my_plans_qsr_left_top_padding), resources.getDimensionPixelSize(R.dimen.my_plans_qsr_right_bottom_padding), resources.getDimensionPixelSize(R.dimen.my_plans_qsr_right_bottom_padding));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public NonBookableQSRItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new NonBookableQSRItemViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull NonBookableQSRItemViewHolder holder, @NotNull UINonBookableQSRItem item) {
        String string;
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig qSRCardConfig = this.myPlansRepository.getQSRCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.setItineraryItem(item);
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url = (qSRCardConfig == null || (headerIcon = qSRCardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.dScribeHeaderIcon.getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        TextView textView = holder.itineraryHeaderText;
        if (qSRCardConfig == null || (string = qSRCardConfig.getHeader()) == null) {
            string = context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        holder.itineraryName.setText(this.myPlansRepository.getString(context.getString(R.string.non_bookable_qsr_name)));
        holder.itineraryPark.setText(item.getPark());
        holder.itineraryImageViewContainer.setRadius(0.0f);
        AnimatedImageView animatedImageView = holder.animatedImageView;
        Intrinsics.checkNotNullExpressionValue(animatedImageView, "animatedImageView");
        initQSRImageView(animatedImageView);
        holder.itineraryExtraAttributesSeparator.setVisibility(0);
        holder.itineraryExtraAttributesContainer.removeAllViews();
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.non_bookable_qsr_start_time)), this.time.D().format(item.getStartDate()));
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, context.getString(R.string.non_bookable_qsr_end_time), this.time.D().format(item.getEndDate()));
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.non_bookable_plan_for_label)), context.getResources().getQuantityString(R.plurals.number_of_guests, item.getGuestNumber(), Integer.valueOf(item.getGuestNumber())));
        holder.itineraryExtraViewSeparator.setVisibility(0);
        holder.itineraryExtraViewContainer.removeAllViews();
        if (item.isMobileOrderAvailable() && this.time.L(item.getStartDate().getTime())) {
            ViewHolderUtils.addExtraView(holder.itineraryExtraViewContainer, ViewHolderUtils.getViewInflated(context, R.layout.view_my_plans_qsr_cta));
            PillButton pillButtonFindViewById = ((RecyclerView.g0) holder).itemView.findViewById(R.id.btn_qsr_cta);
            Intrinsics.checkNotNullExpressionValue(pillButtonFindViewById, "findViewById(...)");
            PillButton pillButton = pillButtonFindViewById;
            pillButton.setText(this.myPlansRepository.getString(context.getString(R.string.non_bookable_qsr_cta)));
            pillButton.setOnClickListener(new com.disney.wdpro.support.views.n() { // from class: com.disney.wdpro.my_plans_ui.adapter.NonBookableQSRDelegateAdapter.onBindViewHolder.1
                public void onDebouncedClick(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    NonBookableQSRDelegateAdapter.this.myPlansManager.orderFoodCtaClicked();
                }
            });
            return;
        }
        ViewHolderUtils.addExtraView(holder.itineraryExtraViewContainer, ViewHolderUtils.getViewInflated(context, R.layout.view_my_plans_this_is_not_a_reservation));
    }
}
