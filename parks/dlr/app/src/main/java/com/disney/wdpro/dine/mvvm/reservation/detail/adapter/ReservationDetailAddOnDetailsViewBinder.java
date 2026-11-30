package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "<init>", "()V", "Model", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailAddOnDetailsViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 508;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "focusOnAccessibility", "<init>", "(Z)V", "", "getViewType", "()I", "component1", "()Z", "copy", "(Z)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAddOnDetailsViewBinder$Model;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getFocusOnAccessibility", "setFocusOnAccessibility", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements com.disney.wdpro.commons.adapter.g {
        private boolean focusOnAccessibility;

        public Model() {
            this(false, 1, null);
        }

        public static /* synthetic */ Model copy$default(Model model, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = model.focusOnAccessibility;
            }
            return model.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getFocusOnAccessibility() {
            return this.focusOnAccessibility;
        }

        @NotNull
        public final Model copy(boolean focusOnAccessibility) {
            return new Model(focusOnAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && this.focusOnAccessibility == ((Model) other).focusOnAccessibility;
        }

        public final boolean getFocusOnAccessibility() {
            return this.focusOnAccessibility;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 508;
        }

        public int hashCode() {
            return Boolean.hashCode(this.focusOnAccessibility);
        }

        public final void setFocusOnAccessibility(boolean z) {
            this.focusOnAccessibility = z;
        }

        @NotNull
        public String toString() {
            return "Model(focusOnAccessibility=" + this.focusOnAccessibility + ")";
        }

        public Model(boolean z) {
            this.focusOnAccessibility = z;
        }

        public /* synthetic */ Model(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    @Inject
    public ReservationDetailAddOnDetailsViewBinder() {
        super(R.layout.dine_ui_reservation_detail_add_on_text_item);
    }
}
