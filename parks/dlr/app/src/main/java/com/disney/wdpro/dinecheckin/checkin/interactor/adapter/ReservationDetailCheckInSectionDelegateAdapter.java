package com.disney.wdpro.dinecheckin.checkin.interactor.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInStatus;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInSectionLayoutBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.da.BindableViewHolder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0013\u0014\u0015\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ViewHolder;Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;)V", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "Model", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationDetailCheckInSectionDelegateAdapter implements c<ViewHolder, Model> {
    public static final int VIEW_TYPE = 1001;

    @NotNull
    private final ActionsListener actionsListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ActionsListener;", "", "onCheckInClick", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onCheckInClick();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", "checkInStatus", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;)V", "", "getViewType", "()I", "component1", "()Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", "copy", "(Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", "getCheckInStatus", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {
        public static final int $stable = 0;

        @NotNull
        private final CheckInStatus checkInStatus;

        public Model(@NotNull CheckInStatus checkInStatus) {
            Intrinsics.checkNotNullParameter(checkInStatus, "checkInStatus");
            this.checkInStatus = checkInStatus;
        }

        public static /* synthetic */ Model copy$default(Model model, CheckInStatus checkInStatus, int i, Object obj) {
            if ((i & 1) != 0) {
                checkInStatus = model.checkInStatus;
            }
            return model.copy(checkInStatus);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CheckInStatus getCheckInStatus() {
            return this.checkInStatus;
        }

        @NotNull
        public final Model copy(@NotNull CheckInStatus checkInStatus) {
            Intrinsics.checkNotNullParameter(checkInStatus, "checkInStatus");
            return new Model(checkInStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.checkInStatus, ((Model) other).checkInStatus);
        }

        @NotNull
        public final CheckInStatus getCheckInStatus() {
            return this.checkInStatus;
        }

        public int getViewType() {
            return 1001;
        }

        public int hashCode() {
            return this.checkInStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(checkInStatus=" + this.checkInStatus + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/BindableViewHolder;", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInSectionLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter;Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInSectionLayoutBinding;)V", "bind", "", "recyclerModel", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "bindCheckInStatus", EventConstantsKt.CHECK_IN_STATUS, "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends BindableViewHolder<DineCheckInSectionLayoutBinding> {
        final /* synthetic */ ReservationDetailCheckInSectionDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ReservationDetailCheckInSectionDelegateAdapter reservationDetailCheckInSectionDelegateAdapter, DineCheckInSectionLayoutBinding dineCheckInSectionLayoutBinding) {
            super(dineCheckInSectionLayoutBinding);
            Intrinsics.checkNotNullParameter(dineCheckInSectionLayoutBinding, "binding");
            this.this$0 = reservationDetailCheckInSectionDelegateAdapter;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void bindCheckInStatus(CheckInStatus status) throws NoWhenBranchMatchedException {
            View viewInflate;
            if (getBinding().dineCheckInSectionContainer == null) {
                return;
            }
            if (status instanceof CheckInStatus.ReadyToCheckIn) {
                viewInflate = View.inflate(getBinding().dineCheckInSectionContainer.getContext(), R.layout.dine_check_in_section_check_in_cta_layout, null);
                final ReservationDetailCheckInSectionDelegateAdapter reservationDetailCheckInSectionDelegateAdapter = this.this$0;
                TextView textView = (TextView) viewInflate.findViewById(R.id.startCheckInButton);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.checkin.interactor.adapter.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ReservationDetailCheckInSectionDelegateAdapter.ViewHolder.bindCheckInStatus$lambda$0$0$0(reservationDetailCheckInSectionDelegateAdapter, view);
                    }
                });
                CheckInStatus.ReadyToCheckIn readyToCheckIn = (CheckInStatus.ReadyToCheckIn) status;
                textView.setText(readyToCheckIn.getCtaText());
                ((TextView) viewInflate.findViewById(R.id.checkInSectionTitle)).setText(readyToCheckIn.getTitle());
            } else if (status instanceof CheckInStatus.TooLate) {
                viewInflate = View.inflate(getBinding().dineCheckInSectionContainer.getContext(), R.layout.dine_check_in_section_too_late_layout, null);
                ((TextView) viewInflate.findViewById(R.id.checkInSectionTitle)).setText(((CheckInStatus.TooLate) status).getTitle());
            } else if (status instanceof CheckInStatus.TooSoon) {
                viewInflate = View.inflate(getBinding().dineCheckInSectionContainer.getContext(), R.layout.dine_check_in_section_check_in_cta_layout, null);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.startCheckInButton);
                CheckInStatus.TooSoon tooSoon = (CheckInStatus.TooSoon) status;
                textView2.setText(tooSoon.getCtaText());
                textView2.setEnabled(false);
                ((TextView) viewInflate.findViewById(R.id.checkInSectionTitle)).setText(tooSoon.getTitle());
            } else if (status instanceof CheckInStatus.CheckedIn) {
                viewInflate = View.inflate(getBinding().dineCheckInSectionContainer.getContext(), R.layout.dine_check_in_section_checked_in_layout, null);
                CheckInStatus.CheckedIn checkedIn = (CheckInStatus.CheckedIn) status;
                ((TextView) viewInflate.findViewById(R.id.checkInHeading)).setText(checkedIn.getTitle());
                ((TextView) viewInflate.findViewById(R.id.checkInSectionSubheading)).setText(checkedIn.getBody());
            } else {
                if (!(status instanceof CheckInStatus.TableReady)) {
                    throw new NoWhenBranchMatchedException();
                }
                viewInflate = View.inflate(getBinding().dineCheckInSectionContainer.getContext(), R.layout.dine_check_in_section_table_ready_layout, null);
                CheckInStatus.TableReady tableReady = (CheckInStatus.TableReady) status;
                ((TextView) viewInflate.findViewById(R.id.checkInHeading)).setText(tableReady.getTitle());
                ((TextView) viewInflate.findViewById(R.id.checkInSectionSubheading)).setText(tableReady.getBody());
            }
            FrameLayout frameLayout = getBinding().dineCheckInSectionContainer;
            frameLayout.removeAllViews();
            frameLayout.addView(viewInflate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCheckInStatus$lambda$0$0$0(ReservationDetailCheckInSectionDelegateAdapter reservationDetailCheckInSectionDelegateAdapter, View view) {
            reservationDetailCheckInSectionDelegateAdapter.actionsListener.onCheckInClick();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull Model recyclerModel) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
            bindCheckInStatus(recyclerModel.getCheckInStatus());
        }
    }

    @Inject
    public ReservationDetailCheckInSectionDelegateAdapter(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DineCheckInSectionLayoutBinding dineCheckInSectionLayoutBindingInflate = DineCheckInSectionLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(dineCheckInSectionLayoutBindingInflate, "inflate(...)");
        return new ViewHolder(this, dineCheckInSectionLayoutBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
