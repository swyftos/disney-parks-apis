package com.disney.wdpro.my_plans_ui.adapter;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.itinerary_cache.couchbase.CBMedia;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.AdapterUtils;
import com.disney.wdpro.my_plans_ui.model.UITruncatedDlrResortItem;
import com.disney.wdpro.my_plans_ui.util.DebouncedClickableSpan;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UITruncatedDlrResortItem;", "Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortAdapterConfiguration;", "truncatedDlrResortAdapterConfiguration", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortAdapterConfiguration;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UITruncatedDlrResortItem;)V", "Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortAdapterConfiguration;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "TruncatedDlrResortViewHolder", "TruncatedDlrResortAdapterConfiguration", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TruncatedDlrResortDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TruncatedDlrResortViewHolder, UITruncatedDlrResortItem> {

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @NotNull
    private final TruncatedDlrResortAdapterConfiguration truncatedDlrResortAdapterConfiguration;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortAdapterConfiguration;", "Lcom/disney/wdpro/support/recyclerview/f;", "Lcom/disney/wdpro/my_plans_ui/model/UITruncatedDlrResortItem;", "Lcom/disney/wdpro/support/recyclerview/d;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TruncatedDlrResortAdapterConfiguration extends com.disney.wdpro.support.recyclerview.f<UITruncatedDlrResortItem>, com.disney.wdpro.support.recyclerview.d<UITruncatedDlrResortItem> {
        /* synthetic */ com.disney.wdpro.analytics.m getCardAnalyticsModel(com.disney.wdpro.commons.adapter.g gVar);

        /* synthetic */ NavigationEntry getNavigationEntry(com.disney.wdpro.commons.adapter.g gVar);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter$TruncatedDlrResortViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/TruncatedDlrResortDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "resortIcon", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getResortIcon", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "setResortIcon", "(Lcom/disney/wdpro/support/views/AnimatedImageView;)V", "Landroid/widget/TextView;", "resortName", "Landroid/widget/TextView;", "getResortName", "()Landroid/widget/TextView;", "setResortName", "(Landroid/widget/TextView;)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TruncatedDlrResortViewHolder extends RecyclerView.g0 {

        @NotNull
        private AnimatedImageView resortIcon;

        @NotNull
        private TextView resortName;
        final /* synthetic */ TruncatedDlrResortDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TruncatedDlrResortViewHolder(@NotNull TruncatedDlrResortDelegateAdapter truncatedDlrResortDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_card_truncated_resort, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = truncatedDlrResortDelegateAdapter;
            AnimatedImageView animatedImageViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_header_icon);
            Intrinsics.checkNotNullExpressionValue(animatedImageViewFindViewById, "findViewById(...)");
            this.resortIcon = animatedImageViewFindViewById;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_resort_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.resortName = (TextView) viewFindViewById;
        }

        @NotNull
        public final AnimatedImageView getResortIcon() {
            return this.resortIcon;
        }

        @NotNull
        public final TextView getResortName() {
            return this.resortName;
        }

        public final void setResortIcon(@NotNull AnimatedImageView animatedImageView) {
            Intrinsics.checkNotNullParameter(animatedImageView, "<set-?>");
            this.resortIcon = animatedImageView;
        }

        public final void setResortName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.resortName = textView;
        }
    }

    @Inject
    public TruncatedDlrResortDelegateAdapter(@NotNull TruncatedDlrResortAdapterConfiguration truncatedDlrResortAdapterConfiguration, @NotNull MyPlansRepository myPlansRepository) {
        Intrinsics.checkNotNullParameter(truncatedDlrResortAdapterConfiguration, "truncatedDlrResortAdapterConfiguration");
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        this.truncatedDlrResortAdapterConfiguration = truncatedDlrResortAdapterConfiguration;
        this.myPlansRepository = myPlansRepository;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public TruncatedDlrResortViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TruncatedDlrResortViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull TruncatedDlrResortViewHolder holder, @NotNull final UITruncatedDlrResortItem item) {
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        CardConfig resortTruncatedCardConfig = this.myPlansRepository.getResortTruncatedCardConfig();
        final com.disney.wdpro.support.recyclerview.e eVarD = com.disney.wdpro.support.recyclerview.h.d(holder);
        DebouncedClickableSpan debouncedClickableSpan = new DebouncedClickableSpan() { // from class: com.disney.wdpro.my_plans_ui.adapter.TruncatedDlrResortDelegateAdapter$onBindViewHolder$clickableSpan$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(200L);
            }

            @Override // com.disney.wdpro.my_plans_ui.util.DebouncedClickableSpan
            public void onDebouncedSpanClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                widget.invalidate();
                eVarD.onItemClicked(this.truncatedDlrResortAdapterConfiguration.getNavigationEntry(item), item);
                com.disney.wdpro.analytics.m cardAnalyticsModel = this.truncatedDlrResortAdapterConfiguration.getCardAnalyticsModel(item);
                if (cardAnalyticsModel != null) {
                    eVarD.onAnalyticsModelFired(cardAnalyticsModel);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setUnderlineText(false);
            }
        };
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(((RecyclerView.g0) holder).itemView.getContext().getResources().getColor(R.color.text_blue, ((RecyclerView.g0) holder).itemView.getContext().getTheme()));
        String string = this.myPlansRepository.getString(((RecyclerView.g0) holder).itemView.getContext().getResources().getString(R.string.resort_staying_at));
        SpannableString spannableString = new SpannableString(string + item.getName());
        spannableString.setSpan(debouncedClickableSpan, string.length(), spannableString.length(), 33);
        spannableString.setSpan(foregroundColorSpan, string.length(), spannableString.length(), 18);
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        String url = (resortTruncatedCardConfig == null || (headerIcon = resortTruncatedCardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.getResortIcon().getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        holder.getResortName().setText(spannableString);
        holder.getResortName().setMovementMethod(LinkMovementMethod.getInstance());
        holder.getResortName().setHighlightColor(0);
        ((RecyclerView.g0) holder).itemView.setOnClickListener(null);
    }
}
