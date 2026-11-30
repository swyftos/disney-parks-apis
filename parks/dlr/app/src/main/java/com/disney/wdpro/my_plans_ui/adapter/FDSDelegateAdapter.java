package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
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
import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.my_plans_ui.viewholder.ItineraryItemViewHolder;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/FDSDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/FDSDelegateAdapter$FDSItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIFDSItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "myPlansManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/FDSDelegateAdapter$FDSItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/FDSDelegateAdapter$FDSItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UIFDSItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "FDSItemViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FDSDelegateAdapter implements com.disney.wdpro.commons.adapter.c<FDSItemViewHolder, UIFDSItem> {

    @Inject
    public DestinationCode destinationCode;

    @NotNull
    private final MyPlansManager myPlansManager;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/FDSDelegateAdapter$FDSItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/viewholder/ItineraryItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIFDSItem;", "", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/FDSDelegateAdapter;Landroid/view/ViewGroup;)V", "", "getAnimationUrl", "()Ljava/lang/String;", "getAnimationSectionKey", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getAnimatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class FDSItemViewHolder extends ItineraryItemViewHolder<UIFDSItem> {
        public FDSItemViewHolder(ViewGroup viewGroup) {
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

        @Nullable
        public String getAnimationUrl() {
            UIFDSItem itineraryItem = getItineraryItem();
            if (itineraryItem != null) {
                return itineraryItem.getSquareAnimationUrl();
            }
            return null;
        }
    }

    @Inject
    public FDSDelegateAdapter(@NotNull x xVar, @NotNull MyPlansManager myPlansManager, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansManager, "myPlansManager");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.time = xVar;
        this.myPlansManager = myPlansManager;
        this.myPlansRepository = myPlansRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(FDSDelegateAdapter fDSDelegateAdapter, UIFDSItem uIFDSItem, View view) {
        fDSDelegateAdapter.myPlansManager.nonStdRedeemCtaClicked(uIFDSItem.getId());
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    @NotNull
    public FDSItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new FDSItemViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull FDSItemViewHolder holder, @NotNull final UIFDSItem item) {
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig fDSCardConfig = this.myPlansRepository.getFDSCardConfig();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Resources resources = context.getResources();
        Intrinsics.checkNotNull(context);
        LineEntitlementKind kind = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind, "getKind(...)");
        String entitlementHeader = AdapterUtils.getEntitlementHeader(context, kind, fDSCardConfig);
        holder.setItineraryItem(item);
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url = (fDSCardConfig == null || (headerIcon = fDSCardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.dScribeHeaderIcon.getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        holder.itineraryHeaderText.setText(entitlementHeader);
        holder.itineraryName.setText(item.getName());
        holder.itineraryPark.setText(item.getPark());
        ViewHolderUtils.setText(holder.itineraryLand, item.getLand());
        holder.animatedImageView.B(item.getAvatarURL(), new AnimatedImageView.f().n(R.drawable.itinerary_placeholder_square));
        holder.itineraryImageViewContainer.setRadius(resources.getDimension(AdapterUtils.getAvatarRadius(false)));
        holder.itineraryExtraAttributesContainer.removeAllViews();
        holder.itineraryExtraAttributesSeparator.setVisibility(0);
        MyPlansRepository myPlansRepository = this.myPlansRepository;
        LineEntitlementKind kind2 = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind2, "getKind(...)");
        String string = myPlansRepository.getString(context.getString(AdapterUtils.getLineEntitlementDateLabel(kind2, getDestinationCode())));
        x xVar = this.time;
        Date startDate = item.getStartDate();
        Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
        Date endDate = item.getEndDate();
        LineEntitlementKind kind3 = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind3, "getKind(...)");
        String lineEntitlementDateValue = AdapterUtils.getLineEntitlementDateValue(context, xVar, startDate, endDate, kind3, getDestinationCode(), this.myPlansRepository);
        MyPlansRepository myPlansRepository2 = this.myPlansRepository;
        LineEntitlementKind kind4 = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind4, "getKind(...)");
        String string2 = myPlansRepository2.getString(context.getString(AdapterUtils.getLineEntitlementCountLabel(kind4)));
        Intrinsics.checkNotNull(resources);
        String countValue = adapterUtils.getCountValue(resources, item.getGuestNumber());
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string, lineEntitlementDateValue);
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string2, countValue);
        if (item.isRedeemable()) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_redeem_button, (ViewGroup) holder.itineraryExtraAttributesContainer, false);
            ((Button) viewInflate.findViewById(R.id.tv_itinerary_redeem_cta)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FDSDelegateAdapter.onBindViewHolder$lambda$0(this.a, item, view);
                }
            });
            ViewHolderUtils.addExtraView(holder.itineraryExtraAttributesContainer, viewInflate);
        }
    }
}
