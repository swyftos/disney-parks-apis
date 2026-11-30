package com.disney.wdpro.mmdp.manage.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$YourPassesViewHolder;", "Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$YourPassesViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$YourPassesViewHolder;Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model;)V", "Companion", "Model", "YourPassesViewHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpYourPassesSectionHeaderAdapter implements com.disney.wdpro.commons.adapter.c<YourPassesViewHolder, Model> {
    public static final int VIEW_TYPE = 504;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "seePassesInWalletCta", "Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model$SeePassesInWalletCtaConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model$SeePassesInWalletCtaConfig;)V", "getHeaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSeePassesInWalletCta", "()Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model$SeePassesInWalletCtaConfig;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "hashCode", "toString", "", "SeePassesInWalletCtaConfig", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility headerText;

        @Nullable
        private final SeePassesInWalletCtaConfig seePassesInWalletCta;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model$SeePassesInWalletCtaConfig;", "", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "onBtnClicked", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getOnBtnClicked", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SeePassesInWalletCtaConfig {

            @NotNull
            private final Function0<Unit> onBtnClicked;

            @NotNull
            private final TextWithAccessibility text;

            public SeePassesInWalletCtaConfig(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                Intrinsics.checkNotNullParameter(function0, "onBtnClicked");
                this.text = textWithAccessibility;
                this.onBtnClicked = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SeePassesInWalletCtaConfig copy$default(SeePassesInWalletCtaConfig seePassesInWalletCtaConfig, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = seePassesInWalletCtaConfig.text;
                }
                if ((i & 2) != 0) {
                    function0 = seePassesInWalletCtaConfig.onBtnClicked;
                }
                return seePassesInWalletCtaConfig.copy(textWithAccessibility, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getText() {
                return this.text;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.onBtnClicked;
            }

            @NotNull
            public final SeePassesInWalletCtaConfig copy(@NotNull TextWithAccessibility text, @NotNull Function0<Unit> onBtnClicked) {
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(onBtnClicked, "onBtnClicked");
                return new SeePassesInWalletCtaConfig(text, onBtnClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SeePassesInWalletCtaConfig)) {
                    return false;
                }
                SeePassesInWalletCtaConfig seePassesInWalletCtaConfig = (SeePassesInWalletCtaConfig) other;
                return Intrinsics.areEqual(this.text, seePassesInWalletCtaConfig.text) && Intrinsics.areEqual(this.onBtnClicked, seePassesInWalletCtaConfig.onBtnClicked);
            }

            @NotNull
            public final Function0<Unit> getOnBtnClicked() {
                return this.onBtnClicked;
            }

            @NotNull
            public final TextWithAccessibility getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + this.onBtnClicked.hashCode();
            }

            @NotNull
            public String toString() {
                return "SeePassesInWalletCtaConfig(text=" + this.text + ", onBtnClicked=" + this.onBtnClicked + ")";
            }
        }

        public Model(@NotNull TextWithAccessibility textWithAccessibility, @Nullable SeePassesInWalletCtaConfig seePassesInWalletCtaConfig) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "headerText");
            this.headerText = textWithAccessibility;
            this.seePassesInWalletCta = seePassesInWalletCtaConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, SeePassesInWalletCtaConfig seePassesInWalletCtaConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.headerText;
            }
            if ((i & 2) != 0) {
                seePassesInWalletCtaConfig = model.seePassesInWalletCta;
            }
            return model.copy(textWithAccessibility, seePassesInWalletCtaConfig);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            if (!Intrinsics.areEqual(model.headerText, this.headerText)) {
                return false;
            }
            SeePassesInWalletCtaConfig seePassesInWalletCtaConfig = model.seePassesInWalletCta;
            TextWithAccessibility text = seePassesInWalletCtaConfig != null ? seePassesInWalletCtaConfig.getText() : null;
            SeePassesInWalletCtaConfig seePassesInWalletCtaConfig2 = this.seePassesInWalletCta;
            return Intrinsics.areEqual(text, seePassesInWalletCtaConfig2 != null ? seePassesInWalletCtaConfig2.getText() : null);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SeePassesInWalletCtaConfig getSeePassesInWalletCta() {
            return this.seePassesInWalletCta;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility headerText, @Nullable SeePassesInWalletCtaConfig seePassesInWalletCta) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            return new Model(headerText, seePassesInWalletCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.headerText, model.headerText) && Intrinsics.areEqual(this.seePassesInWalletCta, model.seePassesInWalletCta);
        }

        @NotNull
        public final TextWithAccessibility getHeaderText() {
            return this.headerText;
        }

        @Nullable
        public final SeePassesInWalletCtaConfig getSeePassesInWalletCta() {
            return this.seePassesInWalletCta;
        }

        public int getViewType() {
            return 504;
        }

        public int hashCode() {
            int iHashCode = this.headerText.hashCode() * 31;
            SeePassesInWalletCtaConfig seePassesInWalletCtaConfig = this.seePassesInWalletCta;
            return iHashCode + (seePassesInWalletCtaConfig == null ? 0 : seePassesInWalletCtaConfig.hashCode());
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(headerText=" + this.headerText + ", seePassesInWalletCta=" + this.seePassesInWalletCta + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$YourPassesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter$Model;)V", "Landroid/widget/TextView;", "headerTv", "Landroid/widget/TextView;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "seeGooglePassesBtn", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class YourPassesViewHolder extends RecyclerView.g0 implements MATextViewExtensions {

        @NotNull
        private final TextView headerTv;

        @NotNull
        private final MAHyperionButton seeGooglePassesBtn;
        final /* synthetic */ MmdpYourPassesSectionHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YourPassesViewHolder(@NotNull MmdpYourPassesSectionHeaderAdapter mmdpYourPassesSectionHeaderAdapter, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_your_passes_heading, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = mmdpYourPassesSectionHeaderAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.headerTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.headerTv = (TextView) viewFindViewById;
            MAHyperionButton mAHyperionButtonFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.seePassesInWalletBtn);
            Intrinsics.checkNotNullExpressionValue(mAHyperionButtonFindViewById, "findViewById(...)");
            this.seeGooglePassesBtn = mAHyperionButtonFindViewById;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model.SeePassesInWalletCtaConfig seePassesInWalletCtaConfig) {
            seePassesInWalletCtaConfig.getOnBtnClicked().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            setTextAndContentDescription(this.headerTv, model.getHeaderText());
            final Model.SeePassesInWalletCtaConfig seePassesInWalletCta = model.getSeePassesInWalletCta();
            if (seePassesInWalletCta == null) {
                this.seeGooglePassesBtn.setVisibility(4);
                return;
            }
            this.seeGooglePassesBtn.setVisibility(0);
            this.seeGooglePassesBtn.configure(new MAHyperionButton.Config(MAHyperionButton.Style.SECONDARY, new MATextStyleConfig(seePassesInWalletCta.getText(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.seeGooglePassesBtn, 0, new Function0() { // from class: com.disney.wdpro.mmdp.manage.adapter.c
                public final Object invoke() {
                    return MmdpYourPassesSectionHeaderAdapter.YourPassesViewHolder.bind$lambda$0(seePassesInWalletCta);
                }
            }, 1, null);
        }
    }

    @Inject
    public MmdpYourPassesSectionHeaderAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public YourPassesViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new YourPassesViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull YourPassesViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
