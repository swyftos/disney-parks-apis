package com.disney.wdpro.ma.orion.ui.intro.adapters;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.databinding.ItemOrionIntroDisclaimerBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.support.font.URLSpanNoUnderline;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$IntroLegalViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$IntroLegalViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$IntroLegalViewHolder;Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$Model;)V", "Companion", "Model", "IntroLegalViewHolder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIntroLegalDisclaimerDelegateAdapter implements c<IntroLegalViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 813;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$IntroLegalViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/ItemOrionIntroDisclaimerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter;Lcom/disney/wdpro/ma/orion/ui/databinding/ItemOrionIntroDisclaimerBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$Model;", "item", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/ItemOrionIntroDisclaimerBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/ItemOrionIntroDisclaimerBinding;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class IntroLegalViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ItemOrionIntroDisclaimerBinding binding;
        final /* synthetic */ OrionIntroLegalDisclaimerDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntroLegalViewHolder(@NotNull OrionIntroLegalDisclaimerDelegateAdapter orionIntroLegalDisclaimerDelegateAdapter, ItemOrionIntroDisclaimerBinding itemOrionIntroDisclaimerBinding) {
            super(itemOrionIntroDisclaimerBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemOrionIntroDisclaimerBinding, "binding");
            this.this$0 = orionIntroLegalDisclaimerDelegateAdapter;
            this.binding = itemOrionIntroDisclaimerBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(Model model, View view, String str) {
            Function1<String, Unit> helpLinkListener = model.getHelpLinkListener();
            Intrinsics.checkNotNull(str);
            helpLinkListener.invoke(str);
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            Resources.Theme theme = ((RecyclerView.g0) this).itemView.getContext().getTheme();
            URLSpanNoUnderline uRLSpanNoUnderline = new URLSpanNoUnderline(item.getHelpLinkUrl(), new URLSpanNoUnderline.a() { // from class: com.disney.wdpro.ma.orion.ui.intro.adapters.a
                public final void a(View view, String str) {
                    OrionIntroLegalDisclaimerDelegateAdapter.IntroLegalViewHolder.bind$lambda$0(item, view, str);
                }
            });
            String str = item.getDisclaimerText().getText() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + item.getHelpLinkText().getText();
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(uRLSpanNoUnderline, item.getDisclaimerText().getText().length(), str.length() - 1, 17);
            spannableString.setSpan(new ForegroundColorSpan(resources.getColor(R.color.hyperion_cool_gray_700, theme)), 0, item.getDisclaimerText().getText().length() - 1, 18);
            this.binding.legalDisclaimerTextView.setText(spannableString);
            this.binding.legalDisclaimerTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }

        @NotNull
        public final ItemOrionIntroDisclaimerBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0001H\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0017HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionIntroLegalDisclaimerDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "disclaimerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "helpLinkText", "helpLinkUrl", "", "helpLinkListener", "Lkotlin/Function1;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getDisclaimerText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHelpLinkText", "getHelpLinkUrl", "()Ljava/lang/String;", "getHelpLinkListener", "()Lkotlin/jvm/functions/Function1;", "compareContentTo", "", "other", "getViewType", "", "isTheSameAs", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility disclaimerText;

        @NotNull
        private final Function1<String, Unit> helpLinkListener;

        @NotNull
        private final TextWithAccessibility helpLinkText;

        @NotNull
        private final String helpLinkUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull Function1<? super String, Unit> function1) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "disclaimerText");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "helpLinkText");
            Intrinsics.checkNotNullParameter(str, "helpLinkUrl");
            Intrinsics.checkNotNullParameter(function1, "helpLinkListener");
            this.disclaimerText = textWithAccessibility;
            this.helpLinkText = textWithAccessibility2;
            this.helpLinkUrl = str;
            this.helpLinkListener = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, Function1 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.disclaimerText;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = model.helpLinkText;
            }
            if ((i & 4) != 0) {
                str = model.helpLinkUrl;
            }
            if ((i & 8) != 0) {
                function1 = model.helpLinkListener;
            }
            return model.copy(textWithAccessibility, textWithAccessibility2, str, function1);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(other, this);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getDisclaimerText() {
            return this.disclaimerText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getHelpLinkText() {
            return this.helpLinkText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHelpLinkUrl() {
            return this.helpLinkUrl;
        }

        @NotNull
        public final Function1<String, Unit> component4() {
            return this.helpLinkListener;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility disclaimerText, @NotNull TextWithAccessibility helpLinkText, @NotNull String helpLinkUrl, @NotNull Function1<? super String, Unit> helpLinkListener) {
            Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
            Intrinsics.checkNotNullParameter(helpLinkText, "helpLinkText");
            Intrinsics.checkNotNullParameter(helpLinkUrl, "helpLinkUrl");
            Intrinsics.checkNotNullParameter(helpLinkListener, "helpLinkListener");
            return new Model(disclaimerText, helpLinkText, helpLinkUrl, helpLinkListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.disclaimerText, model.disclaimerText) && Intrinsics.areEqual(this.helpLinkText, model.helpLinkText) && Intrinsics.areEqual(this.helpLinkUrl, model.helpLinkUrl) && Intrinsics.areEqual(this.helpLinkListener, model.helpLinkListener);
        }

        @NotNull
        public final TextWithAccessibility getDisclaimerText() {
            return this.disclaimerText;
        }

        @NotNull
        public final Function1<String, Unit> getHelpLinkListener() {
            return this.helpLinkListener;
        }

        @NotNull
        public final TextWithAccessibility getHelpLinkText() {
            return this.helpLinkText;
        }

        @NotNull
        public final String getHelpLinkUrl() {
            return this.helpLinkUrl;
        }

        public int getViewType() {
            return 813;
        }

        public int hashCode() {
            return (((((this.disclaimerText.hashCode() * 31) + this.helpLinkText.hashCode()) * 31) + this.helpLinkUrl.hashCode()) * 31) + this.helpLinkListener.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }

        @NotNull
        public String toString() {
            return "Model(disclaimerText=" + this.disclaimerText + ", helpLinkText=" + this.helpLinkText + ", helpLinkUrl=" + this.helpLinkUrl + ", helpLinkListener=" + this.helpLinkListener + ")";
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public IntroLegalViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemOrionIntroDisclaimerBinding itemOrionIntroDisclaimerBindingInflate = ItemOrionIntroDisclaimerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemOrionIntroDisclaimerBindingInflate, "inflate(...)");
        return new IntroLegalViewHolder(this, itemOrionIntroDisclaimerBindingInflate);
    }

    public void onBindViewHolder(@NotNull IntroLegalViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
