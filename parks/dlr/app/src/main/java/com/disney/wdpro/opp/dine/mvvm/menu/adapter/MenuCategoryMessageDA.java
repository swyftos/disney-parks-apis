package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuCategoryMessageBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryMessageRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryMessageDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryMessageDA$MenuCategoryMessageViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryMessageRecyclerModel;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryMessageDA$MenuCategoryMessageViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryMessageDA$MenuCategoryMessageViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryMessageRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "topMargin", "I", "Companion", "MenuCategoryMessageViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuCategoryMessageDA implements com.disney.wdpro.commons.adapter.c<MenuCategoryMessageViewHolder, MenuCategoryMessageRecyclerModel> {
    public static final int VIEW_TYPE = 1005;
    private int topMargin;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryMessageDA$MenuCategoryMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryMessageBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryMessageDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryMessageBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryMessageRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryMessageRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "charSequence", "setContentDescription", "(Ljava/lang/CharSequence;)V", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryMessageBinding;", "getBinding", "()Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuCategoryMessageBinding;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenuCategoryMessageViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineMenuCategoryMessageBinding binding;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ MenuCategoryMessageDA this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuCategoryMessageViewHolder(@NotNull MenuCategoryMessageDA menuCategoryMessageDA, OppDineMenuCategoryMessageBinding oppDineMenuCategoryMessageBinding) {
            super(oppDineMenuCategoryMessageBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineMenuCategoryMessageBinding, "binding");
            this.this$0 = menuCategoryMessageDA;
            this.binding = oppDineMenuCategoryMessageBinding;
            TextView textView = oppDineMenuCategoryMessageBinding.oppDineCategoryMsgTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineCategoryMsgTitle");
            this.titleTextView = textView;
            TextView textView2 = oppDineMenuCategoryMessageBinding.oppDineCategoryMsgDesc;
            Intrinsics.checkNotNullExpressionValue(textView2, "oppDineCategoryMsgDesc");
            this.messageTextView = textView2;
        }

        public final void bind(@NotNull MenuCategoryMessageRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ViewGroup.LayoutParams layoutParams = ((RecyclerView.g0) this).itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = item.getWithoutTopMargin() ? 0 : this.this$0.topMargin;
            ((RecyclerView.g0) this).itemView.setLayoutParams(marginLayoutParams);
            String message = item.getMessage();
            if (message == null || message.length() == 0) {
                return;
            }
            this.titleTextView.setText(item.getTitle());
            ViewExtensionKt.setAsVisible(this.titleTextView);
            this.messageTextView.setText(message);
            ViewExtensionKt.setAsVisible(this.messageTextView);
        }

        @NotNull
        public final OppDineMenuCategoryMessageBinding getBinding() {
            return this.binding;
        }

        public final void setContentDescription(@NotNull CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            ((RecyclerView.g0) this).itemView.setContentDescription(charSequence);
        }
    }

    public MenuCategoryMessageDA(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.topMargin = context.getResources().getDimensionPixelOffset(R.dimen.opp_dine_margin_14);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuCategoryMessageViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineMenuCategoryMessageBinding oppDineMenuCategoryMessageBindingInflate = OppDineMenuCategoryMessageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineMenuCategoryMessageBindingInflate, "inflate(...)");
        return new MenuCategoryMessageViewHolder(this, oppDineMenuCategoryMessageBindingInflate);
    }

    public void onBindViewHolder(@NotNull MenuCategoryMessageViewHolder holder, @NotNull MenuCategoryMessageRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
