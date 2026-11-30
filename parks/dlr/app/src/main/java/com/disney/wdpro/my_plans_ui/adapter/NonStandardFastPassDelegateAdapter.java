package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.CBMedia;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.AdapterUtils;
import com.disney.wdpro.my_plans_ui.decorator.ViewHolderUtils;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.my_plans_ui.util.MyPlansDateUtils;
import com.disney.wdpro.my_plans_ui.viewholder.NonStandardFastPassItemViewHolder;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/NonStandardFastPassDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/viewholder/NonStandardFastPassItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "myPlansManager", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/viewholder/NonStandardFastPassItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/viewholder/NonStandardFastPassItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UINonStandardFastPassItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NonStandardFastPassDelegateAdapter implements com.disney.wdpro.commons.adapter.c<NonStandardFastPassItemViewHolder, UINonStandardFastPassItem> {

    @Inject
    public DestinationCode destinationCode;

    @NotNull
    private final MyPlansManager myPlansManager;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final x time;

    @Inject
    public NonStandardFastPassDelegateAdapter(@NotNull x xVar, @NotNull MyPlansManager myPlansManager, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(myPlansManager, "myPlansManager");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.time = xVar;
        this.myPlansManager = myPlansManager;
        this.myPlansRepository = myPlansRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(NonStandardFastPassDelegateAdapter nonStandardFastPassDelegateAdapter, UINonStandardFastPassItem uINonStandardFastPassItem, View view) {
        nonStandardFastPassDelegateAdapter.myPlansManager.nonStdRedeemCtaClicked(uINonStandardFastPassItem.getId());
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
    public NonStandardFastPassItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new NonStandardFastPassItemViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull NonStandardFastPassItemViewHolder holder, @NotNull final UINonStandardFastPassItem item) {
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig lineEntitlementCardConfig = AdapterUtils.getLineEntitlementCardConfig(item, this.myPlansRepository);
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Resources resources = context.getResources();
        Intrinsics.checkNotNull(context);
        LineEntitlementKind kind = item.getKind();
        Intrinsics.checkNotNullExpressionValue(kind, "getKind(...)");
        String entitlementHeader = AdapterUtils.getEntitlementHeader(context, kind, lineEntitlementCardConfig);
        holder.setItineraryItem(item);
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url = (lineEntitlementCardConfig == null || (headerIcon = lineEntitlementCardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.dScribeHeaderIcon.getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        holder.itineraryHeaderText.setText(entitlementHeader);
        TextView textView = holder.itineraryDASTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "itineraryDASTitle");
        AdapterUtils.enableDetailText(textView, item, lineEntitlementCardConfig, this.myPlansRepository);
        holder.itineraryName.setText(item.getName());
        holder.itineraryPark.setText(item.getPark());
        ViewHolderUtils.setText(holder.itineraryLand, item.getLand());
        AnimatedImageView animatedImageView = holder.animatedImageView;
        Intrinsics.checkNotNullExpressionValue(animatedImageView, "animatedImageView");
        AdapterUtils.setLineEntitlementAvatar(animatedImageView, item);
        holder.itineraryImageViewContainer.setRadius(resources.getDimension(AdapterUtils.getAvatarRadius(item.hasMultipleExperiences())));
        holder.itineraryExtraAttributesSeparator.setVisibility(0);
        holder.itineraryExtraAttributesContainer.removeAllViews();
        holder.itineraryExtraViewContainer.removeAllViews();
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
        if (item.getKind() != LineEntitlementKind.RDS && item.getKind() != LineEntitlementKind.LRT) {
            if (item.isDAS()) {
                ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.my_plans_das_return_at)), this.time.C().format(item.getStartDate()));
                ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string2, countValue);
            } else {
                adapterUtils.updateTextForMultipleExperiences(holder, item, context, this.myPlansRepository);
                if (item.isAllDay()) {
                    if (this.time.f(item.getStartDate(), item.getEndDate()) > 1) {
                        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.itinerary_non_standard_valid_starting)), this.time.q().format(item.getStartDate()));
                        LinearLayout linearLayout = holder.itineraryExtraAttributesContainer;
                        String string3 = this.myPlansRepository.getString(context.getString(R.string.itinerary_non_standard_valid_through));
                        Date endDate2 = item.getEndDate();
                        Intrinsics.checkNotNullExpressionValue(endDate2, "getEndDate(...)");
                        SimpleDateFormat simpleDateFormatQ = this.time.q();
                        Intrinsics.checkNotNullExpressionValue(simpleDateFormatQ, "getLastUpdatedDateFormatter(...)");
                        ViewHolderUtils.addAttribute(linearLayout, context, string3, MyPlansDateUtils.getFormattedPreviousDayOfDate(endDate2, simpleDateFormatQ));
                    } else {
                        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, this.myPlansRepository.getString(context.getString(R.string.itinerary_non_standard_valid_on)), this.time.q().format(item.getStartDate()));
                    }
                    ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string2, countValue);
                } else if (!item.isAllDay() && !item.isRedeemable()) {
                    ViewHolderUtils.addExtraView(holder.itineraryExtraViewContainer, LayoutInflater.from(context).inflate(R.layout.view_my_plans_card_itinerary_items_extras_non_standard, (ViewGroup) holder.itineraryExtraViewContainer, false));
                }
            }
        } else {
            ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string, lineEntitlementDateValue);
            ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string2, countValue);
            adapterUtils.updateTextForMultipleExperiences(holder, item, context, this.myPlansRepository);
        }
        if (item.isRedeemable()) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_redeem_button, (ViewGroup) holder.itineraryExtraAttributesContainer, false);
            ((Button) viewInflate.findViewById(R.id.tv_itinerary_redeem_cta)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NonStandardFastPassDelegateAdapter.onBindViewHolder$lambda$0(this.a, item, view);
                }
            });
            ViewHolderUtils.addExtraView(holder.itineraryExtraAttributesContainer, viewInflate);
        }
    }
}
