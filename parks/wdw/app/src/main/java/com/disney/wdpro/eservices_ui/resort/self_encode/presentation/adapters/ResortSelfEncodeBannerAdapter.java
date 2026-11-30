package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters;

import android.graphics.Typeface;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.utils.ClickableLinkSpan;
import com.disney.wdpro.eservices_ui.databinding.SelfEncodingBannerBinding;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.resort.mvp.presenter.ReservationSelfEncodeBannerPresenter;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeCTABanner;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view.ResortSelfEncodeBannerView;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.BannerAction;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.sticky_header.f;
import com.disney.wdpro.support.views.GlueTextView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002!\"B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter;", "Lcom/disney/wdpro/support/sticky_header/f;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerViewHolder;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/SelfEncodeBannerItem;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationSelfEncodeBannerPresenter;", "presenter", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "selfEncodeAnalyticsUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationSelfEncodeBannerPresenter;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerViewHolder;Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/SelfEncodeBannerItem;)V", "onBindStickyHeaderViewHolder", "Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationSelfEncodeBannerPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/presenter/ReservationSelfEncodeBannerPresenter;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "getSelfEncodeAnalyticsUtils", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "listener", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "getListener", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "setListener", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;)V", "ResortSelfEncodeBannerViewHolder", "ResortSelfEncodeBannerListener", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResortSelfEncodeBannerAdapter implements f<ResortSelfEncodeBannerViewHolder, SelfEncodeBannerItem> {

    @Nullable
    private ResortSelfEncodeBannerListener listener;

    @NotNull
    private final ReservationSelfEncodeBannerPresenter presenter;

    @NotNull
    private final SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "", "onSelfEncodeBannerLinkClick", "", "reservationNumber", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ResortSelfEncodeBannerListener {
        void onSelfEncodeBannerLinkClick(@Nullable String reservationNumber);
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0097\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ7\u0010\u0014\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001c8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/view/ResortSelfEncodeBannerView;", "Lcom/disney/wdpro/eservices_ui/databinding/SelfEncodingBannerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter;Lcom/disney/wdpro/eservices_ui/databinding/SelfEncodingBannerBinding;)V", "", "text", "accessibilityText", "", "setBannerTitle", "(Ljava/lang/String;Ljava/lang/String;)V", "setBannerDescription", "reservationNumber", "facilityId", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeCTABanner;", "ctaBanner", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "setBannerLinkOnDescription", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeCTABanner;Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "hideBanner", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "Lcom/disney/wdpro/support/views/GlueTextView;", "bannerTitle", "Lcom/disney/wdpro/support/views/GlueTextView;", "bannerDescription", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bannerContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class ResortSelfEncodeBannerViewHolder extends RecyclerView.g0 implements ResortSelfEncodeBannerView {

        @NotNull
        private final ConstraintLayout bannerContainer;

        @NotNull
        private final GlueTextView bannerDescription;

        @NotNull
        private final GlueTextView bannerTitle;
        final /* synthetic */ ResortSelfEncodeBannerAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResortSelfEncodeBannerViewHolder(@NotNull ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter, SelfEncodingBannerBinding selfEncodingBannerBinding) {
            super(selfEncodingBannerBinding.getRoot());
            Intrinsics.checkNotNullParameter(selfEncodingBannerBinding, "binding");
            this.this$0 = resortSelfEncodeBannerAdapter;
            GlueTextView glueTextView = selfEncodingBannerBinding.bannerTitle;
            Intrinsics.checkNotNullExpressionValue(glueTextView, "bannerTitle");
            this.bannerTitle = glueTextView;
            GlueTextView glueTextView2 = selfEncodingBannerBinding.bannerDescription;
            Intrinsics.checkNotNullExpressionValue(glueTextView2, "bannerDescription");
            this.bannerDescription = glueTextView2;
            ConstraintLayout constraintLayout = selfEncodingBannerBinding.selfEncodingBannerContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "selfEncodingBannerContainer");
            this.bannerContainer = constraintLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setBannerLinkOnDescription$lambda$0$0(ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter, ResortItem resortItem, String str) {
            resortSelfEncodeBannerAdapter.getSelfEncodeAnalyticsUtils().trackBannerInfoAction(resortItem, BannerAction.ENABLE_ROOM_ENTRY);
            ResortSelfEncodeBannerListener listener = resortSelfEncodeBannerAdapter.getListener();
            if (listener != null) {
                listener.onSelfEncodeBannerLinkClick(str);
            }
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view.ResortSelfEncodeBannerView
        public void hideBanner(@Nullable ResortItem resortItem) {
            this.this$0.getSelfEncodeAnalyticsUtils().trackBannerInfoAction(resortItem, BannerAction.DISMISS);
            this.bannerContainer.setVisibility(8);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view.ResortSelfEncodeBannerView
        public void setBannerDescription(@Nullable String text, @Nullable String accessibilityText) {
            GlueTextView glueTextView = this.bannerDescription;
            glueTextView.setText(text);
            glueTextView.setContentDescription(accessibilityText);
        }

        @Override // com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view.ResortSelfEncodeBannerView
        public void setBannerLinkOnDescription(@Nullable final String reservationNumber, @Nullable String facilityId, @Nullable SelfEncodeCTABanner ctaBanner, @Nullable final ResortItem resortItem) {
            GlueTextView glueTextView = this.bannerDescription;
            final ResortSelfEncodeBannerAdapter resortSelfEncodeBannerAdapter = this.this$0;
            CharSequence text = glueTextView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            glueTextView.setText(new ClickableLinkSpan(text, ctaBanner != null ? ctaBanner.getText() : null, new Function0() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.a
                public final Object invoke() {
                    return ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerViewHolder.setBannerLinkOnDescription$lambda$0$0(resortSelfEncodeBannerAdapter, resortItem, reservationNumber);
                }
            }, Integer.valueOf(androidx.core.content.a.getColor(glueTextView.getContext(), R.color.disney_actionable_blue)), (Float) null, (Typeface) null, false, 112, (DefaultConstructorMarker) null));
            glueTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }

        @Override // com.disney.wdpro.eservices_ui.resort.self_encode.presentation.view.ResortSelfEncodeBannerView
        public void setBannerTitle(@Nullable String text, @Nullable String accessibilityText) {
            GlueTextView glueTextView = this.bannerTitle;
            glueTextView.setText(text);
            glueTextView.setContentDescription(accessibilityText);
        }
    }

    @Inject
    public ResortSelfEncodeBannerAdapter(@NotNull ReservationSelfEncodeBannerPresenter reservationSelfEncodeBannerPresenter, @NotNull SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(reservationSelfEncodeBannerPresenter, "presenter");
        Intrinsics.checkNotNullParameter(selfEncodeAnalyticsUtils, "selfEncodeAnalyticsUtils");
        this.presenter = reservationSelfEncodeBannerPresenter;
        this.selfEncodeAnalyticsUtils = selfEncodeAnalyticsUtils;
    }

    @Nullable
    public final ResortSelfEncodeBannerListener getListener() {
        return this.listener;
    }

    @NotNull
    public final ReservationSelfEncodeBannerPresenter getPresenter() {
        return this.presenter;
    }

    @NotNull
    public final SelfEncodeAnalyticsUtils getSelfEncodeAnalyticsUtils() {
        return this.selfEncodeAnalyticsUtils;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setListener(@Nullable ResortSelfEncodeBannerListener resortSelfEncodeBannerListener) {
        this.listener = resortSelfEncodeBannerListener;
    }

    public void onBindStickyHeaderViewHolder(@NotNull ResortSelfEncodeBannerViewHolder holder, @NotNull SelfEncodeBannerItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        onBindViewHolder(holder, item);
    }

    @NotNull
    public ResortSelfEncodeBannerViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        SelfEncodingBannerBinding selfEncodingBannerBindingInflate = SelfEncodingBannerBinding.inflate(LayoutInflater.from(parent != null ? parent.getContext() : null), parent, false);
        Intrinsics.checkNotNullExpressionValue(selfEncodingBannerBindingInflate, "inflate(...)");
        return new ResortSelfEncodeBannerViewHolder(this, selfEncodingBannerBindingInflate);
    }

    public void onBindViewHolder(@NotNull ResortSelfEncodeBannerViewHolder holder, @Nullable SelfEncodeBannerItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.presenter.setViewAndHolder(holder, item);
    }
}
