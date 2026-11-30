package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSpecialRequestsChecksRecyclerItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00172\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0017\u0018\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;", "actionsListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "confirmResourceWrapper", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "getConfirmResourceWrapper", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "Companion", "ViewHolder", "ActionsListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityRequestsDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, AccessibilityRequestsRecyclerModel> {
    public static final int VIEW_TYPE = 303;

    @NotNull
    private final ActionsListener actionsListener;

    @NotNull
    private final BookingConfirmResourceWrapper confirmResourceWrapper;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ActionsListener;", "", "onAccessibilityRequestCheckChanged", "", "specialRequestModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onAccessibilityRequestCheckChanged(@NotNull SpecialRequestSelectionModel specialRequestModel);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsChecksRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA;Landroid/view/ViewGroup;)V", "accessibilityRequests", "Landroid/widget/TableLayout;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAccessibilityRequestsDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,57:1\n20#2:58\n*S KotlinDebug\n*F\n+ 1 AccessibilityRequestsDA.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsDA$ViewHolder\n*L\n31#1:58\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiSpecialRequestsChecksRecyclerItemBinding> {

        @NotNull
        private final TableLayout accessibilityRequests;
        final /* synthetic */ AccessibilityRequestsDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull AccessibilityRequestsDA accessibilityRequestsDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = accessibilityRequestsDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiSpecialRequestsChecksRecyclerItemBinding dineUiSpecialRequestsChecksRecyclerItemBindingInflate = DineUiSpecialRequestsChecksRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiSpecialRequestsChecksRecyclerItemBindingInflate, "create(...)");
            super(dineUiSpecialRequestsChecksRecyclerItemBindingInflate);
            TableLayout tableLayout = getBinding().specialRequestTableCheck1;
            Intrinsics.checkNotNullExpressionValue(tableLayout, "specialRequestTableCheck1");
            this.accessibilityRequests = tableLayout;
            getBinding().specialRequestTableCheck2.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(AccessibilityRequestsDA accessibilityRequestsDA, SpecialRequestSelectionModel specialRequestSelectionModel) {
            Intrinsics.checkNotNullParameter(specialRequestSelectionModel, "changedModel");
            accessibilityRequestsDA.actionsListener.onAccessibilityRequestCheckChanged(specialRequestSelectionModel);
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull AccessibilityRequestsRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            List<SpecialRequestSelectionModel> specialRequests = item.getSpecialRequests();
            if (specialRequests == null) {
                getBinding().getRoot().setVisibility(8);
                return;
            }
            final AccessibilityRequestsDA accessibilityRequestsDA = this.this$0;
            getBinding().getRoot().setVisibility(0);
            SpecialRequestsViewExtensionsKt.buildSpecialRequestTableLayout(this.accessibilityRequests, item.getSelectedCalendar(), specialRequests, R.dimen.zero_dimen, accessibilityRequestsDA.getConfirmResourceWrapper(), new Function1() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.b
                public final Object invoke(Object obj) {
                    return AccessibilityRequestsDA.ViewHolder.bind$lambda$0$0(accessibilityRequestsDA, (SpecialRequestSelectionModel) obj);
                }
            });
            TextView textView = getBinding().specialRequestNote;
            Intrinsics.checkNotNullExpressionValue(textView, "specialRequestNote");
            ViewExtensionsKt.setAsVisibleOrGone(textView, item.getIsDinnerShow());
            getBinding().specialRequestNote.setText(accessibilityRequestsDA.getConfirmResourceWrapper().getWheelChairAccessibilityInfo());
        }
    }

    @Inject
    public AccessibilityRequestsDA(@NotNull ActionsListener actionsListener, @NotNull BookingConfirmResourceWrapper bookingConfirmResourceWrapper) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        Intrinsics.checkNotNullParameter(bookingConfirmResourceWrapper, "confirmResourceWrapper");
        this.actionsListener = actionsListener;
        this.confirmResourceWrapper = bookingConfirmResourceWrapper;
    }

    @NotNull
    public final BookingConfirmResourceWrapper getConfirmResourceWrapper() {
        return this.confirmResourceWrapper;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull AccessibilityRequestsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
