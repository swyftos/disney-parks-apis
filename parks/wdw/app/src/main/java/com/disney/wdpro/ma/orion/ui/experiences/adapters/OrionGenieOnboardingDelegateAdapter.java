package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.OrionGenieOnboardingBinding;
import com.disney.wdpro.ma.orion.ui.hub.CenterCropDrawable;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.google.android.material.card.MaterialCardView;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGenieOnboardingDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 808;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0001H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "linkText", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLinkText", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility header;

        @NotNull
        private final TextWithAccessibility linkText;

        @NotNull
        private final Function0<Unit> onClick;

        public Model(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "linkText");
            Intrinsics.checkNotNullParameter(function0, "onClick");
            this.header = textWithAccessibility;
            this.linkText = textWithAccessibility2;
            this.onClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.header;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = model.linkText;
            }
            if ((i & 4) != 0) {
                function0 = model.onClick;
            }
            return model.copy(textWithAccessibility, textWithAccessibility2, function0);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(model.header, this.header) && Intrinsics.areEqual(model.linkText, this.linkText);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getLinkText() {
            return this.linkText;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.onClick;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility linkText, @NotNull Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new Model(header, linkText, onClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.header, model.header) && Intrinsics.areEqual(this.linkText, model.linkText) && Intrinsics.areEqual(this.onClick, model.onClick);
        }

        @NotNull
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        public final TextWithAccessibility getLinkText() {
            return this.linkText;
        }

        @NotNull
        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        public int getViewType() {
            return 808;
        }

        public int hashCode() {
            return (((this.header.hashCode() * 31) + this.linkText.hashCode()) * 31) + this.onClick.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).header, this.header);
        }

        @NotNull
        public String toString() {
            return "Model(header=" + this.header + ", linkText=" + this.linkText + ", onClick=" + this.onClick + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGenieOnboardingBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGenieOnboardingBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGenieOnboardingBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionGenieOnboardingBinding;", "Landroid/widget/TextView;", "onboardingTitleTextView", "Landroid/widget/TextView;", "onboardingLinkTextView", "Landroid/widget/ImageView;", "onboardingLinkIcon", "Landroid/widget/ImageView;", "onboardingImageView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionGenieOnboardingDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieOnboardingDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$ViewHolder\n+ 2 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,99:1\n105#2:100\n74#2,4:101\n*S KotlinDebug\n*F\n+ 1 OrionGenieOnboardingDelegateAdapter.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionGenieOnboardingDelegateAdapter$ViewHolder\n*L\n66#1:100\n66#1:101,4\n*E\n"})
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OrionGenieOnboardingBinding binding;

        @NotNull
        private final ImageView onboardingImageView;

        @NotNull
        private final ImageView onboardingLinkIcon;

        @NotNull
        private final TextView onboardingLinkTextView;

        @NotNull
        private final TextView onboardingTitleTextView;
        final /* synthetic */ OrionGenieOnboardingDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionGenieOnboardingDelegateAdapter orionGenieOnboardingDelegateAdapter, OrionGenieOnboardingBinding orionGenieOnboardingBinding) {
            super(orionGenieOnboardingBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionGenieOnboardingBinding, "binding");
            this.this$0 = orionGenieOnboardingDelegateAdapter;
            this.binding = orionGenieOnboardingBinding;
            TextView textView = orionGenieOnboardingBinding.onboardingTitleTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "onboardingTitleTextView");
            this.onboardingTitleTextView = textView;
            TextView textView2 = orionGenieOnboardingBinding.onboardingLinkTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "onboardingLinkTextView");
            this.onboardingLinkTextView = textView2;
            ImageView imageView = orionGenieOnboardingBinding.onboardingLinkIconImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "onboardingLinkIconImageView");
            this.onboardingLinkIcon = imageView;
            ImageView imageView2 = orionGenieOnboardingBinding.onboardingImageView;
            Intrinsics.checkNotNullExpressionValue(imageView2, "onboardingImageView");
            this.onboardingImageView = imageView2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model) {
            model.getOnClick().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.binding.onboardingTileCardView.setContentDescription(model.getHeader().getText() + model.getLinkText().getText());
            r0.n0(this.binding.onboardingTileCardView, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionGenieOnboardingDelegateAdapter$ViewHolder$bind$1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            MaterialCardView materialCardView = this.binding.onboardingTileCardView;
            Intrinsics.checkNotNullExpressionValue(materialCardView, "onboardingTileCardView");
            ViewExtensionsKt.setOnDebouncedClickListener$default(materialCardView, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.b
                public final Object invoke() {
                    return OrionGenieOnboardingDelegateAdapter.ViewHolder.bind$lambda$0(model);
                }
            }, 1, (Object) null);
            Drawable drawable = androidx.core.content.a.getDrawable(((RecyclerView.g0) this).itemView.getContext(), R.drawable.onboarding_tile_stars);
            if (drawable != null) {
                this.binding.onboardingLayoutCL.setBackground(new LayerDrawable(new Drawable[]{androidx.core.content.a.getDrawable(((RecyclerView.g0) this).itemView.getContext(), R.drawable.orion_onboarding_tile_gradient), new CenterCropDrawable(drawable)}));
            }
            this.onboardingTitleTextView.setText(model.getHeader().getText());
            TextView textView = this.onboardingLinkTextView;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            UnderlineSpan underlineSpan = new UnderlineSpan();
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) model.getLinkText().getText());
            spannableStringBuilder.setSpan(underlineSpan, length, spannableStringBuilder.length(), 17);
            textView.setText(spannableStringBuilder);
            ImageView imageView = this.onboardingLinkIcon;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(new r80.a(context, R.font.peptasia, R.string.icon_next, 12.0f, Integer.valueOf(R.color.white)));
            Picasso.get().load(R.drawable.lamp).into(this.onboardingImageView);
        }

        @NotNull
        public final OrionGenieOnboardingBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionGenieOnboardingBinding orionGenieOnboardingBindingInflate = OrionGenieOnboardingBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionGenieOnboardingBindingInflate, "inflate(...)");
        return new ViewHolder(this, orionGenieOnboardingBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
