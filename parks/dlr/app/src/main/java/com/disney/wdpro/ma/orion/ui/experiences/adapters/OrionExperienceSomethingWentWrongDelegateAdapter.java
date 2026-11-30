package com.disney.wdpro.ma.orion.ui.experiences.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.orion.ui.databinding.OrionExperiencesSomethingWentWrongBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$Model;)V", "Companion", "ViewHolder", "Model", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExperienceSomethingWentWrongDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 835;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "body", "reloadCopy", "onClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBody", "getReloadCopy", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "compareContentTo", "", "other", "isTheSameAs", "getViewType", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility body;

        @NotNull
        private final TextWithAccessibility header;

        @NotNull
        private final Function0<Unit> onClick;

        @NotNull
        private final TextWithAccessibility reloadCopy;

        public Model(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "body");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "reloadCopy");
            Intrinsics.checkNotNullParameter(function0, "onClick");
            this.header = textWithAccessibility;
            this.body = textWithAccessibility2;
            this.reloadCopy = textWithAccessibility3;
            this.onClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = model.header;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = model.body;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = model.reloadCopy;
            }
            if ((i & 8) != 0) {
                function0 = model.onClick;
            }
            return model.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, function0);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(model.header, this.header) && Intrinsics.areEqual(model.body, this.body) && Intrinsics.areEqual(model.reloadCopy, this.reloadCopy);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getBody() {
            return this.body;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getReloadCopy() {
            return this.reloadCopy;
        }

        @NotNull
        public final Function0<Unit> component4() {
            return this.onClick;
        }

        @NotNull
        public final Model copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility body, @NotNull TextWithAccessibility reloadCopy, @NotNull Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(reloadCopy, "reloadCopy");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new Model(header, body, reloadCopy, onClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.header, model.header) && Intrinsics.areEqual(this.body, model.body) && Intrinsics.areEqual(this.reloadCopy, model.reloadCopy) && Intrinsics.areEqual(this.onClick, model.onClick);
        }

        @NotNull
        public final TextWithAccessibility getBody() {
            return this.body;
        }

        @NotNull
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        @NotNull
        public final TextWithAccessibility getReloadCopy() {
            return this.reloadCopy;
        }

        public int getViewType() {
            return 835;
        }

        public int hashCode() {
            return (((((this.header.hashCode() * 31) + this.body.hashCode()) * 31) + this.reloadCopy.hashCode()) * 31) + this.onClick.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(((Model) other).header, this.header);
        }

        @NotNull
        public String toString() {
            return "Model(header=" + this.header + ", body=" + this.body + ", reloadCopy=" + this.reloadCopy + ", onClick=" + this.onClick + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperiencesSomethingWentWrongBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperiencesSomethingWentWrongBinding;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionExperienceSomethingWentWrongDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperiencesSomethingWentWrongBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionExperiencesSomethingWentWrongBinding;", "Landroid/widget/TextView;", "headerTextView", "Landroid/widget/TextView;", "bodyTextView", "reloadTipBoardCTATextView", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final OrionExperiencesSomethingWentWrongBinding binding;

        @NotNull
        private final TextView bodyTextView;

        @NotNull
        private final TextView headerTextView;

        @NotNull
        private final TextView reloadTipBoardCTATextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OrionExperiencesSomethingWentWrongBinding orionExperiencesSomethingWentWrongBinding) {
            super(orionExperiencesSomethingWentWrongBinding.getRoot());
            Intrinsics.checkNotNullParameter(orionExperiencesSomethingWentWrongBinding, "binding");
            this.binding = orionExperiencesSomethingWentWrongBinding;
            TextView textView = orionExperiencesSomethingWentWrongBinding.headerTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "headerTextView");
            this.headerTextView = textView;
            TextView textView2 = orionExperiencesSomethingWentWrongBinding.bodyTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "bodyTextView");
            this.bodyTextView = textView2;
            TextView textView3 = orionExperiencesSomethingWentWrongBinding.reloadTipBoardCTA;
            Intrinsics.checkNotNullExpressionValue(textView3, "reloadTipBoardCTA");
            this.reloadTipBoardCTATextView = textView3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model) {
            model.getOnClick().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            TextView textView = this.binding.reloadTipBoardCTA;
            Intrinsics.checkNotNullExpressionValue(textView, "reloadTipBoardCTA");
            ViewExtensionsKt.setOnDebouncedClickListener$default(textView, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.adapters.a
                public final Object invoke() {
                    return OrionExperienceSomethingWentWrongDelegateAdapter.ViewHolder.bind$lambda$0(model);
                }
            }, 1, (Object) null);
            this.headerTextView.setText(model.getHeader().getText());
            this.bodyTextView.setText(model.getBody().getText());
            this.reloadTipBoardCTATextView.setText(model.getReloadCopy().getText());
        }

        @NotNull
        public final OrionExperiencesSomethingWentWrongBinding getBinding() {
            return this.binding;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OrionExperiencesSomethingWentWrongBinding orionExperiencesSomethingWentWrongBindingInflate = OrionExperiencesSomethingWentWrongBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(orionExperiencesSomethingWentWrongBindingInflate, "inflate(...)");
        return new ViewHolder(orionExperiencesSomethingWentWrongBindingInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
