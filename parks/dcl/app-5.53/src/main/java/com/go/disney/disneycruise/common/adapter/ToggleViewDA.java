package com.go.disney.disneycruise.common.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R;
import com.go.disney.disneycruise.R$anim;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.go.disney.disneycruise.common.view.ToggleView;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToggleViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/ToggleViewRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ToggleListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ToggleListener;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ToggleListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "ToggleListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ToggleViewDA implements DelegateAdapter<ViewHolder, ToggleViewRM> {
    private final ToggleListener listener;

    /* JADX INFO: compiled from: ToggleViewDA.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ToggleListener;", "", "onToggleChange", "", "isChecked", "", "toggleTitle", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ToggleListener {
        void onToggleChange(boolean isChecked, String toggleTitle);
    }

    @Inject
    public ToggleViewDA(ToggleListener toggleListener) {
        Intrinsics.checkNotNullParameter(toggleListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = toggleListener;
    }

    public final ToggleListener getListener() {
        return this.listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, ToggleViewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: ToggleViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/ToggleViewRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<ToggleViewRM> {
        final /* synthetic */ ToggleViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ToggleViewDA toggleViewDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_toggle);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = toggleViewDA;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, android.view.ViewGroup, com.go.disney.disneycruise.common.view.ToggleView] */
        public void bind$dcl_commons_release(final ToggleViewRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Object objFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.toggleView);
            final ToggleViewDA toggleViewDA = this.this$0;
            final ?? r0 = (ToggleView) objFindViewById;
            if (item.getShowToggleFadeInAnimation()) {
                r0.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(((RecyclerView.ViewHolder) this).itemView.getContext(), R$anim.fade_in_layout_animation));
            } else {
                r0.clearAnimation();
            }
            r0.setText(item.getText());
            r0.setSwitchState(item.getState());
            r0.setSwitchEnabled(item.getEnable());
            r0.setOnCheckListener(new Function2() { // from class: com.go.disney.disneycruise.common.adapter.ToggleViewDA$ViewHolder$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ToggleViewDA.ViewHolder.bind$lambda$2$lambda$1(toggleViewDA, item, r0, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.ToggleViewDA$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ToggleViewDA.ViewHolder.bind$lambda$3(this.f$0, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit bind$lambda$2$lambda$1(ToggleViewDA toggleViewDA, ToggleViewRM toggleViewRM, ToggleView toggleView, boolean z, String str) {
            String toggleOffEventAccessibilityText;
            Intrinsics.checkNotNullParameter(str, "toggleTitle");
            toggleViewDA.getListener().onToggleChange(z, str);
            if (z) {
                toggleOffEventAccessibilityText = toggleViewRM.getToggleOnEventAccessibilityText();
            } else {
                toggleOffEventAccessibilityText = toggleViewRM.getToggleOffEventAccessibilityText();
            }
            if (toggleOffEventAccessibilityText != null) {
                AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                Context context = toggleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                accessibilityUtils.sendAnnouncementEvent(context, toggleOffEventAccessibilityText);
                Intrinsics.checkNotNull(toggleView);
                AccessibilityUtils.setAccessibilityFocus$default(accessibilityUtils, toggleView, toggleView.getResources().getInteger(R.integer.accessibility_delay_to_focus_subscription_item), false, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3(ViewHolder viewHolder, View view) {
            Object systemService = ((RecyclerView.ViewHolder) viewHolder).itemView.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            if (((AccessibilityManager) systemService).isEnabled()) {
                ((ToggleView) ((RecyclerView.ViewHolder) viewHolder).itemView.findViewById(R$id.toggleView)).getSwitchView().toggle();
            }
        }
    }
}
