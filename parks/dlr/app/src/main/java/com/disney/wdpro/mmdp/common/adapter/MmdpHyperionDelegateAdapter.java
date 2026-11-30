package com.disney.wdpro.mmdp.common.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.custom_views.MmdpButton;
import com.disney.wdpro.mmdp.common.custom_views.MmdpButtonStyle;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$ButtonViewHolder;", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$ButtonViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$ButtonViewHolder;Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$Model;)V", "Companion", "ButtonViewHolder", "Model", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpHyperionDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ButtonViewHolder, Model> {
    public static final int VIEW_TYPE = 208;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$ButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$Model;)V", "Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButton;", "kotlin.jvm.PlatformType", "btn", "Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButton;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class ButtonViewHolder extends RecyclerView.g0 {
        private final MmdpButton btn;
        final /* synthetic */ MmdpHyperionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonViewHolder(@NotNull MmdpHyperionDelegateAdapter mmdpHyperionDelegateAdapter, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_hyperion_button, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = mmdpHyperionDelegateAdapter;
            this.btn = (MmdpButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.btn);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(Model model) {
            model.getOnClickAction().invoke();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, android.widget.TextView, com.disney.wdpro.mmdp.common.custom_views.MmdpButton, java.lang.Object] */
        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ?? r3 = this.btn;
            Intrinsics.checkNotNull((Object) r3);
            AccessibilityExtensionsKt.setTextWithButtonContentDescription(r3, model.getButtonText().getText(), model.getButtonText().getAccessibilityText());
            r3.setStyle(model.getButtonStyle());
            ViewExtensionsKt.setOnDebouncedClickListener$default(r3, 0, new Function0() { // from class: com.disney.wdpro.mmdp.common.adapter.c
                public final Object invoke() {
                    return MmdpHyperionDelegateAdapter.ButtonViewHolder.bind$lambda$0$0(model);
                }
            }, 1, null);
        }
    }

    @Inject
    public MmdpHyperionDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ButtonViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ButtonViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ButtonViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\u0013\u0010\u0017\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "buttonText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "buttonStyle", "Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButtonStyle;", "onClickAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButtonStyle;Lkotlin/jvm/functions/Function0;)V", "getButtonText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getButtonStyle", "()Lcom/disney/wdpro/mmdp/common/custom_views/MmdpButtonStyle;", "getOnClickAction", "()Lkotlin/jvm/functions/Function0;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "equals", "", "hashCode", "component1", "component2", "component3", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final MmdpButtonStyle buttonStyle;

        @NotNull
        private final TextWithAccessibility buttonText;

        @NotNull
        private final Function0<Unit> onClickAction;

        public Model(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MmdpButtonStyle mmdpButtonStyle, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "buttonText");
            Intrinsics.checkNotNullParameter(mmdpButtonStyle, "buttonStyle");
            Intrinsics.checkNotNullParameter(function0, "onClickAction");
            this.buttonText = textWithAccessibility;
            this.buttonStyle = mmdpButtonStyle;
            this.onClickAction = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, MmdpButtonStyle mmdpButtonStyle, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.buttonText;
            }
            if ((i & 2) != 0) {
                mmdpButtonStyle = model.buttonStyle;
            }
            if ((i & 4) != 0) {
                function0 = model.onClickAction;
            }
            return model.copy(textWithAccessibility, mmdpButtonStyle, function0);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MmdpButtonStyle getButtonStyle() {
            return this.buttonStyle;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.onClickAction;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility buttonText, @NotNull MmdpButtonStyle buttonStyle, @NotNull Function0<Unit> onClickAction) {
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
            Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
            return new Model(buttonText, buttonStyle, onClickAction);
        }

        public boolean equals(@Nullable Object other) {
            if (other == null || !(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.buttonText, model.buttonText) && this.buttonStyle == model.buttonStyle;
        }

        @NotNull
        public final MmdpButtonStyle getButtonStyle() {
            return this.buttonStyle;
        }

        @NotNull
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        @NotNull
        public final Function0<Unit> getOnClickAction() {
            return this.onClickAction;
        }

        public int getViewType() {
            return 208;
        }

        public int hashCode() {
            return (this.buttonText.hashCode() * 31) + this.buttonStyle.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        public String toString() {
            return "Model(buttonText=" + this.buttonText + ", buttonStyle=" + this.buttonStyle + ", onClickAction=" + this.onClickAction + ")";
        }

        public /* synthetic */ Model(TextWithAccessibility textWithAccessibility, MmdpButtonStyle mmdpButtonStyle, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, (i & 2) != 0 ? MmdpButtonStyle.SECONDARY : mmdpButtonStyle, function0);
        }
    }
}
