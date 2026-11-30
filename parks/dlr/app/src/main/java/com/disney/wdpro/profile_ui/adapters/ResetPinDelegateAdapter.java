package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.ResetPinItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.StringUtils;
import com.disney.wdpro.support.recyclerview.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ResetPinDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/ResetPinDelegateAdapter$ResetPinViewHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ResetPinItem;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "resetPinNavigation", "<init>", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/ResetPinDelegateAdapter$ResetPinViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/ResetPinDelegateAdapter$ResetPinViewHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/ResetPinItem;)V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "ResetPinViewHolder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResetPinDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ResetPinViewHolder, ResetPinItem> {

    @NotNull
    private final IntentNavigationEntry resetPinNavigation;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\"\u0010\u0012\u001a\n \n*\u0004\u0018\u00010\u00110\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\"\u0010\u0018\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/ResetPinDelegateAdapter$ResetPinViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/ResetPinDelegateAdapter;Landroid/view/ViewGroup;)V", "", "initTextViews", "()V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "pinStatus", "Landroid/widget/TextView;", "getPinStatus$profile_ui_release", "()Landroid/widget/TextView;", "pinNumber", "getPinNumber$profile_ui_release", "Landroid/widget/Button;", "resetPinButton", "Landroid/widget/Button;", "getResetPinButton$profile_ui_release", "()Landroid/widget/Button;", "disneyAccountLabel", "getDisneyAccountLabel$profile_ui_release", "pinSettingHeader", "getPinSettingHeader$profile_ui_release", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ResetPinViewHolder extends RecyclerView.g0 {
        private final TextView disneyAccountLabel;
        private final TextView pinNumber;
        private final TextView pinSettingHeader;
        private final TextView pinStatus;
        private final Button resetPinButton;
        final /* synthetic */ ResetPinDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResetPinViewHolder(@NotNull ResetPinDelegateAdapter resetPinDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_reset_pin, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.this$0 = resetPinDelegateAdapter;
            this.pinStatus = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_pin_status_label);
            this.pinNumber = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_pin_number);
            this.resetPinButton = (Button) ((RecyclerView.g0) this).itemView.findViewById(R.id.button_reset_pin);
            this.disneyAccountLabel = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_set_up_disney_account_label);
            this.pinSettingHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_pin_setting_header);
            initTextViews();
        }

        private final void initTextViews() {
            TextView textView = this.pinStatus;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(StringUtils.getFormattedText(context, R.string.payments_pin_status_label, R.string.payments_pin_status_not_set));
            this.disneyAccountLabel.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) this).itemView.getContext(), R.array.payments_set_account_text, new String[0]));
            this.pinSettingHeader.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) this).itemView.getContext(), R.array.payments_on_property_purchases_header, new String[0]));
        }

        /* JADX INFO: renamed from: getDisneyAccountLabel$profile_ui_release, reason: from getter */
        public final TextView getDisneyAccountLabel() {
            return this.disneyAccountLabel;
        }

        /* JADX INFO: renamed from: getPinNumber$profile_ui_release, reason: from getter */
        public final TextView getPinNumber() {
            return this.pinNumber;
        }

        /* JADX INFO: renamed from: getPinSettingHeader$profile_ui_release, reason: from getter */
        public final TextView getPinSettingHeader() {
            return this.pinSettingHeader;
        }

        /* JADX INFO: renamed from: getPinStatus$profile_ui_release, reason: from getter */
        public final TextView getPinStatus() {
            return this.pinStatus;
        }

        /* JADX INFO: renamed from: getResetPinButton$profile_ui_release, reason: from getter */
        public final Button getResetPinButton() {
            return this.resetPinButton;
        }
    }

    public ResetPinDelegateAdapter(@NotNull IntentNavigationEntry intentNavigationEntry) {
        Intrinsics.checkNotNullParameter(intentNavigationEntry, "resetPinNavigation");
        this.resetPinNavigation = intentNavigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(com.disney.wdpro.support.recyclerview.e eVar, ResetPinDelegateAdapter resetPinDelegateAdapter, ResetPinItem resetPinItem, View view) {
        eVar.onItemClicked(resetPinDelegateAdapter.resetPinNavigation, resetPinItem);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ResetPinViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ResetPinViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ResetPinViewHolder holder, @NotNull final ResetPinItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.getResetPinButton().setText(item.isPinSet() ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.payments_reset_button_label, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, R.array.payments_set_button_label, new String[0]));
        TextView pinStatus = holder.getPinStatus();
        Context context2 = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        pinStatus.setText(StringUtils.getFormattedText(context2, R.string.payments_pin_status_label, item.isPinSet() ? R.string.payments_pin_status_set : R.string.payments_pin_status_not_set));
        holder.getPinNumber().setVisibility(item.isPinSet() ? 0 : 4);
        final com.disney.wdpro.support.recyclerview.e eVarD = h.d(holder);
        holder.getResetPinButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResetPinDelegateAdapter.onBindViewHolder$lambda$0(eVarD, this, item, view);
            }
        });
    }
}
