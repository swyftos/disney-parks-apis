package com.disney.wdpro.opp.dine.review.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;)V", "Companion", "ViewHolder", "Model", "AccessibilityModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseAmountChargedToCardDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 12001;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$AccessibilityModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "paymentType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "amountCharged", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "balanceRemaining", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "(Ljava/lang/String;I)V", "getPaymentType", "()Ljava/lang/String;", "getAmountCharged", "()I", "getBalanceRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AccessibilityModel {
        public static final int $stable = 0;
        private final int amountCharged;

        @Nullable
        private final Integer balanceRemaining;

        @NotNull
        private final String paymentType;

        public AccessibilityModel(@NotNull String str, int i, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(str, "paymentType");
            this.paymentType = str;
            this.amountCharged = i;
            this.balanceRemaining = num;
        }

        public final int getAmountCharged() {
            return this.amountCharged;
        }

        @Nullable
        public final Integer getBalanceRemaining() {
            return this.balanceRemaining;
        }

        @NotNull
        public final String getPaymentType() {
            return this.paymentType;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AccessibilityModel(@NotNull String str, int i) {
            this(str, i, null);
            Intrinsics.checkNotNullParameter(str, "paymentType");
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "subtitle", "amountCharged", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$AccessibilityModel;", "accessibilityModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$AccessibilityModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getAmountCharged", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$AccessibilityModel;", "getAccessibilityModel", "()Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$AccessibilityModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model extends com.disney.wdpro.fnb.commons.adapter.b {
        public static final int $stable = com.disney.wdpro.fnb.commons.adapter.b.$stable;

        @NotNull
        private final AccessibilityModel accessibilityModel;

        @NotNull
        private final String amountCharged;

        @NotNull
        private final String subtitle;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull AccessibilityModel accessibilityModel) {
            super(false, 1, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "subtitle");
            Intrinsics.checkNotNullParameter(str3, "amountCharged");
            Intrinsics.checkNotNullParameter(accessibilityModel, "accessibilityModel");
            this.title = str;
            this.subtitle = str2;
            this.amountCharged = str3;
            this.accessibilityModel = accessibilityModel;
        }

        @NotNull
        public final AccessibilityModel getAccessibilityModel() {
            return this.accessibilityModel;
        }

        @NotNull
        public final String getAmountCharged() {
            return this.amountCharged;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return BaseAmountChargedToCardDA.VIEW_TYPE;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;)V", "Landroid/view/View;", "container", "Landroid/view/View;", "getContainer", "()Landroid/view/View;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "amountCharged", "subtitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView amountCharged;

        @NotNull
        private final View container;

        @NotNull
        private final TextView subtitle;
        final /* synthetic */ BaseAmountChargedToCardDA this$0;

        @NotNull
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseAmountChargedToCardDA baseAmountChargedToCardDA, ViewGroup viewGroup) {
            super(ViewExtensionKt.inflate$default(viewGroup, baseAmountChargedToCardDA.getLayoutId(), false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseAmountChargedToCardDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.svc_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.svc_amount_charged);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.amountCharged = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.svc_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.subtitle = (TextView) viewFindViewById4;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.title.setText(model.getTitle());
            this.subtitle.setText(model.getSubtitle());
            this.amountCharged.setText(model.getAmountCharged());
        }

        @NotNull
        public final View getContainer() {
            return this.container;
        }
    }

    public abstract int getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
