package com.disney.wdpro.opp.dine.ui.arrival_window.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.databinding.OppDineErrorMsgViewBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u000f\u0010\u0011\u0012B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateViewHolder;Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;)V", "Companion", "ArrivalWindowErrorStateViewHolder", "ArrivalWindowErrorStateModel", "Actions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrivalWindowErrorStateDA implements c<ArrivalWindowErrorStateViewHolder, ArrivalWindowErrorStateModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 10002;

    @FunctionalInterface
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$Actions;", OppStringUtils.EMPTY_STRING, "onErrorStateButtonClicked", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onErrorStateButtonClicked();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "shouldDisplayCTA", "shouldDisplayIcon", OppStringUtils.EMPTY_STRING, "message", "buttonText", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$Actions;", "actions", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$Actions;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Z", "getShouldDisplayCTA", "()Z", "getShouldDisplayIcon", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getButtonText", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$Actions;", "getActions", "()Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$Actions;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ArrivalWindowErrorStateModel implements g {
        public static final int $stable = 8;

        @Nullable
        private final Actions actions;

        @Nullable
        private final String buttonText;

        @NotNull
        private final String message;
        private final boolean shouldDisplayCTA;
        private final boolean shouldDisplayIcon;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public ArrivalWindowErrorStateModel(@NotNull String str, @Nullable String str2, @Nullable Actions actions) {
            this(false, false, str, str2, actions, 3, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }

        @Nullable
        public final Actions getActions() {
            return this.actions;
        }

        @Nullable
        public final String getButtonText() {
            return this.buttonText;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final boolean getShouldDisplayCTA() {
            return this.shouldDisplayCTA;
        }

        public final boolean getShouldDisplayIcon() {
            return this.shouldDisplayIcon;
        }

        public int getViewType() {
            return 10002;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public ArrivalWindowErrorStateModel(boolean z, @NotNull String str, @Nullable String str2, @Nullable Actions actions) {
            this(z, false, str, str2, actions, 2, null);
            Intrinsics.checkNotNullParameter(str, "message");
        }

        @JvmOverloads
        public ArrivalWindowErrorStateModel(boolean z, boolean z2, @NotNull String str, @Nullable String str2, @Nullable Actions actions) {
            Intrinsics.checkNotNullParameter(str, "message");
            this.shouldDisplayCTA = z;
            this.shouldDisplayIcon = z2;
            this.message = str;
            this.buttonText = str2;
            this.actions = actions;
        }

        public /* synthetic */ ArrivalWindowErrorStateModel(boolean z, boolean z2, String str, String str2, Actions actions, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, str, str2, actions);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineErrorMsgViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineErrorMsgViewBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "errorStateModel", OppStringUtils.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;)V", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "actionButton", "Landroid/widget/ImageView;", "icon", "Landroid/widget/ImageView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ArrivalWindowErrorStateViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView actionButton;

        @NotNull
        private final ImageView icon;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ ArrivalWindowErrorStateDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ArrivalWindowErrorStateViewHolder(@NotNull ArrivalWindowErrorStateDA arrivalWindowErrorStateDA, OppDineErrorMsgViewBinding oppDineErrorMsgViewBinding) {
            super(oppDineErrorMsgViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineErrorMsgViewBinding, "binding");
            this.this$0 = arrivalWindowErrorStateDA;
            TextView textView = oppDineErrorMsgViewBinding.oppDineErrorMsgText;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineErrorMsgText");
            this.messageTextView = textView;
            TextView textView2 = oppDineErrorMsgViewBinding.oppDineErrorMsgButton;
            Intrinsics.checkNotNullExpressionValue(textView2, "oppDineErrorMsgButton");
            this.actionButton = textView2;
            ImageView imageView = oppDineErrorMsgViewBinding.oppDineErrorMsgIcon;
            Intrinsics.checkNotNullExpressionValue(imageView, "oppDineErrorMsgIcon");
            this.icon = imageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(ArrivalWindowErrorStateModel arrivalWindowErrorStateModel, View view) {
            Actions actions = arrivalWindowErrorStateModel.getActions();
            if (actions != null) {
                actions.onErrorStateButtonClicked();
            }
        }

        public final void bind(@NotNull final ArrivalWindowErrorStateModel errorStateModel) {
            Intrinsics.checkNotNullParameter(errorStateModel, "errorStateModel");
            this.messageTextView.setText(errorStateModel.getMessage());
            TextView textView = this.actionButton;
            textView.setText(errorStateModel.getButtonText());
            textView.setVisibility(errorStateModel.getShouldDisplayCTA() ? 0 : 8);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.arrival_window.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrivalWindowErrorStateDA.ArrivalWindowErrorStateViewHolder.bind$lambda$0$0(errorStateModel, view);
                }
            });
            this.icon.setVisibility(errorStateModel.getShouldDisplayIcon() ? 0 : 8);
        }
    }

    @Inject
    public ArrivalWindowErrorStateDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ArrivalWindowErrorStateViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineErrorMsgViewBinding oppDineErrorMsgViewBindingInflate = OppDineErrorMsgViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineErrorMsgViewBindingInflate, "inflate(...)");
        return new ArrivalWindowErrorStateViewHolder(this, oppDineErrorMsgViewBindingInflate);
    }

    public void onBindViewHolder(@NotNull ArrivalWindowErrorStateViewHolder holder, @NotNull ArrivalWindowErrorStateModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
