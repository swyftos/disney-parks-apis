package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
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
import com.disney.wdpro.my_plans_ui.model.UINonBookableItem;
import com.disney.wdpro.my_plans_ui.viewholder.ItineraryItemViewHolder;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableDelegateAdapter$NonBookableItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UINonBookableItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableDelegateAdapter$NonBookableItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableDelegateAdapter$NonBookableItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UINonBookableItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "NonBookableItemViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NonBookableDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NonBookableItemViewHolder, UINonBookableItem> {

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableDelegateAdapter$NonBookableItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/viewholder/ItineraryItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UINonBookableItem;", "", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/NonBookableDelegateAdapter;Landroid/view/ViewGroup;)V", "", "getAnimationUrl", "()Ljava/lang/String;", "getAnimationSectionKey", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getAnimatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class NonBookableItemViewHolder extends ItineraryItemViewHolder<UINonBookableItem> {
        public NonBookableItemViewHolder(ViewGroup viewGroup) {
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
            UINonBookableItem itineraryItem = getItineraryItem();
            Intrinsics.checkNotNull(itineraryItem);
            String squareAnimationUrl = itineraryItem.getSquareAnimationUrl();
            Intrinsics.checkNotNullExpressionValue(squareAnimationUrl, "getSquareAnimationUrl(...)");
            return squareAnimationUrl;
        }
    }

    @Inject
    public NonBookableDelegateAdapter(@NotNull x xVar, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.time = xVar;
        this.myPlansRepository = myPlansRepository;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public NonBookableItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new NonBookableItemViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull NonBookableItemViewHolder holder, @NotNull UINonBookableItem item) {
        String string;
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig reminderCardConfig = this.myPlansRepository.getReminderCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.setItineraryItem(item);
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url = (reminderCardConfig == null || (headerIcon = reminderCardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.dScribeHeaderIcon.getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        TextView textView = holder.itineraryHeaderText;
        if (reminderCardConfig == null || (string = reminderCardConfig.getHeader()) == null) {
            string = context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        holder.itineraryName.setText(item.getName());
        holder.itineraryPark.setText(item.getPark());
        ViewHolderUtils.setText(holder.itineraryLand, item.getLand());
        holder.animatedImageView.B(item.getAvatarURL(), new AnimatedImageView.f().n(R.drawable.itinerary_placeholder_square));
        holder.itineraryImageViewContainer.setRadius(context.getResources().getDimension(R.dimen.card_image_corner_radius));
        holder.itineraryExtraAttributesContainer.removeAllViews();
        holder.itineraryExtraAttributesSeparator.setVisibility(0);
        String str = this.time.D().format(item.getStartDate());
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.non_bookable_starts_at)), str);
        if (item.getEndDate() != null && !Intrinsics.areEqual(str, this.time.D().format(item.getEndDate()))) {
            ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.non_bookable_ends_at)), this.time.D().format(item.getEndDate()));
        }
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.non_bookable_plan_for_label)), context.getResources().getQuantityString(R.plurals.number_of_guests, item.getGuestNumber(), Integer.valueOf(item.getGuestNumber())));
        holder.itineraryExtraViewSeparator.setVisibility(0);
        holder.itineraryExtraViewContainer.removeAllViews();
        ViewHolderUtils.addExtraView(holder.itineraryExtraViewContainer, ViewHolderUtils.getViewInflated(context, R.layout.view_my_plans_this_is_not_a_reservation));
    }
}
