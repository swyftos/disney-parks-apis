package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.itinerary_cache.couchbase.CBMedia;
import com.disney.wdpro.itinerary_cache.couchbase.CardCTA;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.AdapterUtils;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.UITruncatedResortItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0015\u0016\u0017B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIResortItem;", "Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortDelegateAdapterConfiguration;", "resortDelegateAdapterConfiguration", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortDelegateAdapterConfiguration;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UIResortItem;)V", "Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortDelegateAdapterConfiguration;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Companion", "ResortViewHolder", "ResortDelegateAdapterConfiguration", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nResortDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortDelegateAdapter.kt\ncom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n295#2,2:136\n1#3:138\n*S KotlinDebug\n*F\n+ 1 ResortDelegateAdapter.kt\ncom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter\n*L\n53#1:136,2\n*E\n"})
public final class ResortDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ResortViewHolder, UIResortItem> {

    @NotNull
    public static final String UNICODE_PREFIX = "\\u";

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final ResortDelegateAdapterConfiguration resortDelegateAdapterConfiguration;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J-\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortDelegateAdapterConfiguration;", "", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lim/b;", "navigationExecutor", "", "myPlansCard", "Landroid/view/View;", "getOlciWidget", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lim/b;Z)Landroid/view/View;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ResortDelegateAdapterConfiguration {
        @Nullable
        View getOlciWidget(@Nullable ResortItem resortItem, @Nullable im.b navigationExecutor, boolean myPlansCard);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u000b\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000fR\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0012\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\"\u0010/\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0012\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u0010\u0016R\"\u00102\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0012\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010\u0016R\"\u00105\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0012\u001a\u0004\b6\u0010\u0014\"\u0004\b7\u0010\u0016R\"\u00108\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0012\u001a\u0004\b9\u0010\u0014\"\u0004\b:\u0010\u0016¨\u0006;"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter$ResortViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/ResortDelegateAdapter;Landroid/view/ViewGroup;)V", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "resortIcon", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getResortIcon", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "setResortIcon", "(Lcom/disney/wdpro/support/views/AnimatedImageView;)V", "Landroid/widget/TextView;", "resortHeaderName", "Landroid/widget/TextView;", "getResortHeaderName", "()Landroid/widget/TextView;", "setResortHeaderName", "(Landroid/widget/TextView;)V", "resortName", "getResortName", "setResortName", "viewDetails", "getViewDetails", "setViewDetails", "Landroid/widget/LinearLayout;", "eServicesOlciCardContainer", "Landroid/widget/LinearLayout;", "getEServicesOlciCardContainer", "()Landroid/widget/LinearLayout;", "Landroidx/cardview/widget/CardView;", "waterParkCard", "Landroidx/cardview/widget/CardView;", "getWaterParkCard", "()Landroidx/cardview/widget/CardView;", "setWaterParkCard", "(Landroidx/cardview/widget/CardView;)V", "waterParkIconImageView", "getWaterParkIconImageView", "setWaterParkIconImageView", "waterParkIconPeptasia", "getWaterParkIconPeptasia", "setWaterParkIconPeptasia", "waterParkHeader", "getWaterParkHeader", "setWaterParkHeader", "waterParkSubHeader", "getWaterParkSubHeader", "setWaterParkSubHeader", "waterParkBody", "getWaterParkBody", "setWaterParkBody", "waterParkCTA", "getWaterParkCTA", "setWaterParkCTA", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ResortViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout eServicesOlciCardContainer;

        @NotNull
        private final ViewGroup parent;

        @NotNull
        private TextView resortHeaderName;

        @NotNull
        private AnimatedImageView resortIcon;

        @NotNull
        private TextView resortName;
        final /* synthetic */ ResortDelegateAdapter this$0;

        @NotNull
        private TextView viewDetails;

        @NotNull
        private TextView waterParkBody;

        @NotNull
        private TextView waterParkCTA;

        @NotNull
        private CardView waterParkCard;

        @NotNull
        private TextView waterParkHeader;

        @NotNull
        private AnimatedImageView waterParkIconImageView;

        @NotNull
        private TextView waterParkIconPeptasia;

        @NotNull
        private TextView waterParkSubHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResortViewHolder(@NotNull ResortDelegateAdapter resortDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_card_resort, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = resortDelegateAdapter;
            this.parent = viewGroup;
            AnimatedImageView animatedImageViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_header_icon);
            Intrinsics.checkNotNullExpressionValue(animatedImageViewFindViewById, "findViewById(...)");
            this.resortIcon = animatedImageViewFindViewById;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_card_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.resortHeaderName = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_resort_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.resortName = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.view_room_details_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.viewDetails = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.olci_status_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.eServicesOlciCardContainer = (LinearLayout) viewFindViewById4;
            CardView cardViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.water_park_card);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.waterParkCard = cardViewFindViewById;
            AnimatedImageView animatedImageViewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_water_park_icon_image);
            Intrinsics.checkNotNullExpressionValue(animatedImageViewFindViewById2, "findViewById(...)");
            this.waterParkIconImageView = animatedImageViewFindViewById2;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_water_park_icon_peptasia);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.waterParkIconPeptasia = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_water_park_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.waterParkHeader = (TextView) viewFindViewById6;
            View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_water_park_subheader);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.waterParkSubHeader = (TextView) viewFindViewById7;
            View viewFindViewById8 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_water_park_detail);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.waterParkBody = (TextView) viewFindViewById8;
            View viewFindViewById9 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_water_park_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.waterParkCTA = (TextView) viewFindViewById9;
        }

        @NotNull
        public final LinearLayout getEServicesOlciCardContainer() {
            return this.eServicesOlciCardContainer;
        }

        @NotNull
        public final ViewGroup getParent() {
            return this.parent;
        }

        @NotNull
        public final TextView getResortHeaderName() {
            return this.resortHeaderName;
        }

        @NotNull
        public final AnimatedImageView getResortIcon() {
            return this.resortIcon;
        }

        @NotNull
        public final TextView getResortName() {
            return this.resortName;
        }

        @NotNull
        public final TextView getViewDetails() {
            return this.viewDetails;
        }

        @NotNull
        public final TextView getWaterParkBody() {
            return this.waterParkBody;
        }

        @NotNull
        public final TextView getWaterParkCTA() {
            return this.waterParkCTA;
        }

        @NotNull
        public final CardView getWaterParkCard() {
            return this.waterParkCard;
        }

        @NotNull
        public final TextView getWaterParkHeader() {
            return this.waterParkHeader;
        }

        @NotNull
        public final AnimatedImageView getWaterParkIconImageView() {
            return this.waterParkIconImageView;
        }

        @NotNull
        public final TextView getWaterParkIconPeptasia() {
            return this.waterParkIconPeptasia;
        }

        @NotNull
        public final TextView getWaterParkSubHeader() {
            return this.waterParkSubHeader;
        }

        public final void setResortHeaderName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.resortHeaderName = textView;
        }

        public final void setResortIcon(@NotNull AnimatedImageView animatedImageView) {
            Intrinsics.checkNotNullParameter(animatedImageView, "<set-?>");
            this.resortIcon = animatedImageView;
        }

        public final void setResortName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.resortName = textView;
        }

        public final void setViewDetails(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.viewDetails = textView;
        }

        public final void setWaterParkBody(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.waterParkBody = textView;
        }

        public final void setWaterParkCTA(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.waterParkCTA = textView;
        }

        public final void setWaterParkCard(@NotNull CardView cardView) {
            Intrinsics.checkNotNullParameter(cardView, "<set-?>");
            this.waterParkCard = cardView;
        }

        public final void setWaterParkHeader(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.waterParkHeader = textView;
        }

        public final void setWaterParkIconImageView(@NotNull AnimatedImageView animatedImageView) {
            Intrinsics.checkNotNullParameter(animatedImageView, "<set-?>");
            this.waterParkIconImageView = animatedImageView;
        }

        public final void setWaterParkIconPeptasia(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.waterParkIconPeptasia = textView;
        }

        public final void setWaterParkSubHeader(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.waterParkSubHeader = textView;
        }
    }

    @Inject
    public ResortDelegateAdapter(@NotNull ResortDelegateAdapterConfiguration resortDelegateAdapterConfiguration, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(resortDelegateAdapterConfiguration, "resortDelegateAdapterConfiguration");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.resortDelegateAdapterConfiguration = resortDelegateAdapterConfiguration;
        this.myPlansRepository = myPlansRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$6(CardCTA cardCTA, Context context, View view) {
        String primaryCTAAction;
        if (cardCTA == null || (primaryCTAAction = cardCTA.getPrimaryCTAAction()) == null || !(context instanceof com.disney.wdpro.commons.d)) {
            return;
        }
        ((com.disney.wdpro.commons.d) context).navigate(primaryCTAAction);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ResortViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ResortViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ResortViewHolder holder, @NotNull UIResortItem item) {
        Object next;
        String string;
        CBMedia headerIcon;
        CBMedia headerIcon2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig resortCardConfig = this.myPlansRepository.getResortCardConfig();
        CardConfig waterParkBenefitCardConfig = this.myPlansRepository.getWaterParkBenefitCardConfig();
        String string2 = null;
        String url = (waterParkBenefitCardConfig == null || (headerIcon2 = waterParkBenefitCardConfig.getHeaderIcon()) == null) ? null : headerIcon2.getUrl();
        List resortCardCTAs = this.myPlansRepository.getResortCardCTAs();
        Intrinsics.checkNotNullExpressionValue(resortCardCTAs, "getResortCardCTAs(...)");
        Iterator it = resortCardCTAs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CardCTA) next).getValue(), "WATER-PARK-EXTRA"));
        final CardCTA cardCTA = (CardCTA) next;
        final Context context = holder.getParent().getContext();
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url2 = (resortCardConfig == null || (headerIcon = resortCardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.getResortIcon().getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url2, staticImageView);
        TextView resortHeaderName = holder.getResortHeaderName();
        if (resortCardConfig == null || (string = resortCardConfig.getHeader()) == null) {
            string = context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        resortHeaderName.setText(string);
        holder.getResortName().setText(item.getName());
        holder.getViewDetails().setText(this.myPlansRepository.getString(context.getString(R.string.resort_view_room_details)));
        ResortItem itineraryItem = item.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort.ResortItem");
        im.b bVarD = com.disney.wdpro.support.recyclerview.h.d(holder);
        Intrinsics.checkNotNullExpressionValue(bVarD, "extractRecyclerViewClickListener(...)");
        View olciWidget = this.resortDelegateAdapterConfiguration.getOlciWidget(itineraryItem, bVarD, item instanceof UITruncatedResortItem);
        if (olciWidget != null) {
            holder.getEServicesOlciCardContainer().removeAllViews();
            holder.getEServicesOlciCardContainer().addView(olciWidget);
        }
        if (item.getWaterparkAccessElegible()) {
            holder.getWaterParkCard().setVisibility(0);
            if (url != null) {
                ImageView staticImageView2 = holder.getWaterParkIconImageView().getStaticImageView();
                Intrinsics.checkNotNullExpressionValue(staticImageView2, "getStaticImageView(...)");
                adapterUtils.displayDScribeHeaderIcon(url, staticImageView2);
                holder.getWaterParkIconImageView().setVisibility(0);
                holder.getWaterParkIconPeptasia().setVisibility(8);
            } else {
                TextView waterParkIconPeptasia = holder.getWaterParkIconPeptasia();
                String string3 = UNICODE_PREFIX + (waterParkBenefitCardConfig != null ? waterParkBenefitCardConfig.getIcon() : null);
                String icon = waterParkBenefitCardConfig != null ? waterParkBenefitCardConfig.getIcon() : null;
                if (icon == null || StringsKt.isBlank(icon)) {
                    string3 = null;
                }
                if (string3 == null) {
                    string3 = context.getString(R.string.ic_peptasia_stars);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
                waterParkIconPeptasia.setText(string3);
                holder.getWaterParkIconPeptasia().setVisibility(0);
                holder.getWaterParkIconImageView().setVisibility(8);
            }
            TextView waterParkHeader = holder.getWaterParkHeader();
            String header = waterParkBenefitCardConfig != null ? waterParkBenefitCardConfig.getHeader() : null;
            if (header == null || StringsKt.isBlank(header)) {
                header = null;
            }
            if (header == null) {
                header = context.getString(R.string.water_park_default_header);
                Intrinsics.checkNotNullExpressionValue(header, "getString(...)");
            }
            waterParkHeader.setText(header);
            TextView waterParkSubHeader = holder.getWaterParkSubHeader();
            String subHeader = waterParkBenefitCardConfig != null ? waterParkBenefitCardConfig.getSubHeader() : null;
            if (subHeader == null || StringsKt.isBlank(subHeader)) {
                subHeader = null;
            }
            if (subHeader == null) {
                subHeader = context.getString(R.string.water_park_default_subheader);
                Intrinsics.checkNotNullExpressionValue(subHeader, "getString(...)");
            }
            waterParkSubHeader.setText(subHeader);
            TextView waterParkBody = holder.getWaterParkBody();
            String detailText = waterParkBenefitCardConfig != null ? waterParkBenefitCardConfig.getDetailText() : null;
            if (detailText == null || StringsKt.isBlank(detailText)) {
                detailText = null;
            }
            if (detailText == null) {
                detailText = context.getString(R.string.water_park_default_body);
                Intrinsics.checkNotNullExpressionValue(detailText, "getString(...)");
            }
            waterParkBody.setText(detailText);
            TextView waterParkCTA = holder.getWaterParkCTA();
            String primaryCTATitle = cardCTA != null ? cardCTA.getPrimaryCTATitle() : null;
            if (primaryCTATitle != null && !StringsKt.isBlank(primaryCTATitle)) {
                string2 = primaryCTATitle;
            }
            if (string2 == null) {
                string2 = context.getString(R.string.water_park_default_cta_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            waterParkCTA.setText(string2);
            holder.getWaterParkCTA().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ResortDelegateAdapter.onBindViewHolder$lambda$6(cardCTA, context, view);
                }
            });
            return;
        }
        holder.getWaterParkCard().setVisibility(8);
    }
}
