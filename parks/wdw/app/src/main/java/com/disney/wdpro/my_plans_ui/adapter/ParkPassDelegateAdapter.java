package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.content.res.Resources;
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
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.my_plans_ui.viewholder.ItineraryItemViewHolder;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.squareup.picasso.Picasso;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aB\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassDelegateAdapterConfiguration;", "parkPassConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassDelegateAdapterConfiguration;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassItemViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassItemViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassDelegateAdapterConfiguration;", "getParkPassConfig", "()Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassDelegateAdapterConfiguration;", "ParkPassDelegateAdapterConfiguration", "ParkPassItemViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ParkPassDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ParkPassItemViewHolder, UIParkPassItem> {

    @NotNull
    private final Context context;

    @NotNull
    private final ParkPassDelegateAdapterConfiguration parkPassConfig;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassDelegateAdapterConfiguration;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "getMyPlansRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ParkPassDelegateAdapterConfiguration {

        @NotNull
        private final com.disney.wdpro.analytics.k analyticsHelper;

        @NotNull
        private final com.disney.wdpro.commons.utils.a appVersionUtils;

        @NotNull
        private final MyPlansRepository myPlansRepository;

        @NotNull
        private final x time;

        public ParkPassDelegateAdapterConfiguration(@NotNull x xVar, @NotNull MyPlansRepository myPlansRepository, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
            Intrinsics.checkNotNullParameter(xVar, "time");
            Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
            Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
            Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
            this.time = xVar;
            this.myPlansRepository = myPlansRepository;
            this.analyticsHelper = kVar;
            this.appVersionUtils = aVar;
        }

        @NotNull
        public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
            return this.analyticsHelper;
        }

        @NotNull
        public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
            return this.appVersionUtils;
        }

        @NotNull
        public final MyPlansRepository getMyPlansRepository() {
            return this.myPlansRepository;
        }

        @NotNull
        public final x getTime() {
            return this.time;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter$ParkPassItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/viewholder/ItineraryItemViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIParkPassItem;", "", "Landroid/view/ViewGroup;", "itemView", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/ParkPassDelegateAdapter;Landroid/view/ViewGroup;)V", "", "getAnimationUrl", "()Ljava/lang/String;", "getAnimationSectionKey", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getAnimatedImageView", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class ParkPassItemViewHolder extends ItineraryItemViewHolder<UIParkPassItem> {
        public ParkPassItemViewHolder(ViewGroup viewGroup) {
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
            UIParkPassItem itineraryItem = getItineraryItem();
            if (itineraryItem != null) {
                return itineraryItem.getSquareAnimationUrl();
            }
            return null;
        }
    }

    @Inject
    public ParkPassDelegateAdapter(@NotNull Context context, @NotNull ParkPassDelegateAdapterConfiguration parkPassDelegateAdapterConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkPassDelegateAdapterConfiguration, "parkPassConfig");
        this.context = context;
        this.parkPassConfig = parkPassDelegateAdapterConfiguration;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final ParkPassDelegateAdapterConfiguration getParkPassConfig() {
        return this.parkPassConfig;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ParkPassItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ParkPassItemViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull ParkPassItemViewHolder holder, @NotNull UIParkPassItem item) {
        String string;
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        MyPlansRepository myPlansRepository = this.parkPassConfig.getMyPlansRepository();
        x time = this.parkPassConfig.getTime();
        CardConfig parkPassConfig = AdapterUtils.getParkPassConfig(item, myPlansRepository);
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Resources resources = context.getResources();
        holder.setItineraryItem(item);
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url = (parkPassConfig == null || (headerIcon = parkPassConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.dScribeHeaderIcon.getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        TextView textView = holder.itineraryHeaderText;
        if (parkPassConfig == null || (string = parkPassConfig.getHeader()) == null) {
            string = context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        holder.itineraryName.setText(item.getName());
        holder.itineraryPark.setText(item.getPark());
        ViewHolderUtils.setText(holder.itineraryLand, item.getLand());
        Picasso.get().load(item.getAvatarURL()).placeholder(R.drawable.itinerary_placeholder_square).transform(new com.disney.wdpro.support.util.g()).into(holder.animatedImageView.getStaticImageView());
        holder.itineraryImageViewContainer.setRadius(resources.getDimension(R.dimen.card_image_corner_radius));
        holder.itineraryExtraAttributesSeparator.setVisibility(0);
        holder.itineraryExtraAttributesContainer.removeAllViews();
        String parkPassDateLabel = AdapterUtils.getParkPassDateLabel(item, myPlansRepository);
        Intrinsics.checkNotNull(context);
        String parkPassDateLabelValue = AdapterUtils.getParkPassDateLabelValue(context, item, time, myPlansRepository);
        if (parkPassDateLabel != null && parkPassDateLabelValue != null) {
            ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, parkPassDateLabel, parkPassDateLabelValue);
        }
        String string2 = myPlansRepository.getString(context.getString(R.string.my_plans_park_pass_for));
        Intrinsics.checkNotNull(resources);
        ViewHolderUtils.addAttribute(holder.itineraryExtraAttributesContainer, context, string2, adapterUtils.getCountValue(resources, item.getGuestNumber()));
    }
}
