package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineFacilityPickUpTimeBinding;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppTimeUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0013\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;)V", "Lcom/disney/wdpro/commons/x;", "Companion", "HeaderDetailViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityPickUpTimeDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityPickUpTimeDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class FacilityPickUpTimeDA implements com.disney.wdpro.commons.adapter.c<HeaderDetailViewHolder, FacilityPickUpTimeRecyclerModel> {
    public static final int VIEW_TYPE = 2600;

    @NotNull
    private final com.disney.wdpro.commons.x time;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineFacilityPickUpTimeBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineFacilityPickUpTimeBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getPickUpMessageText", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;)Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "pickUpTimeAccessibility", "setPickUpTimeAccessibility", "(Ljava/lang/CharSequence;)V", "Lcom/disney/wdpro/opp/dine/databinding/OppDineFacilityPickUpTimeBinding;", "pickUpMessageAccessibilityFormatter", "Ljava/lang/String;", "getPickUpMessageAccessibilityFormatter", "()Ljava/lang/String;", "Ljava/text/SimpleDateFormat;", "timeFormat", "Ljava/text/SimpleDateFormat;", "getPickUpTitleText", "pickUpTitleText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFacilityPickUpTimeDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityPickUpTimeDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/FacilityPickUpTimeDA$HeaderDetailViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
    public final class HeaderDetailViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppDineFacilityPickUpTimeBinding binding;

        @NotNull
        private final String pickUpMessageAccessibilityFormatter;
        final /* synthetic */ FacilityPickUpTimeDA this$0;

        @NotNull
        private final SimpleDateFormat timeFormat;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderDetailViewHolder(@NotNull FacilityPickUpTimeDA facilityPickUpTimeDA, OppDineFacilityPickUpTimeBinding oppDineFacilityPickUpTimeBinding) {
            super(oppDineFacilityPickUpTimeBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineFacilityPickUpTimeBinding, "binding");
            this.this$0 = facilityPickUpTimeDA;
            this.binding = oppDineFacilityPickUpTimeBinding;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            String string = context.getString(R.string.opp_dine_menu_value_pick_up_time_accessibility_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.pickUpMessageAccessibilityFormatter = string;
            SimpleDateFormat shortTimeFormatterBasedOnSystemSettingsDestination = OppTimeUtils.getShortTimeFormatterBasedOnSystemSettingsDestination(context, facilityPickUpTimeDA.time);
            Intrinsics.checkNotNullExpressionValue(shortTimeFormatterBasedOnSystemSettingsDestination, "getShortTimeFormatterBas…mSettingsDestination(...)");
            this.timeFormat = shortTimeFormatterBasedOnSystemSettingsDestination;
        }

        public final void bind(@NotNull FacilityPickUpTimeRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.binding.oppDineFacilityPickupHeaderTimeText.setText(model.getCopyModel().getTitle());
            this.binding.oppDineFacilityPickupValueTimeText.setText(getPickUpMessageText(model));
        }

        @NotNull
        public final String getPickUpMessageAccessibilityFormatter() {
            return this.pickUpMessageAccessibilityFormatter;
        }

        @NotNull
        public final String getPickUpMessageText(@NotNull FacilityPickUpTimeRecyclerModel model) {
            String str;
            String now;
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.getPickUpEndTime() == null || (str = this.timeFormat.format(model.getPickUpEndTime())) == null) {
                str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            Date pickUpStartTime = model.getPickUpStartTime();
            if (pickUpStartTime == null || (now = this.timeFormat.format(pickUpStartTime)) == null) {
                now = model.getCopyModel().getNow();
            }
            return (String) model.getCopyModel().getFormat().invoke(now, str);
        }

        @NotNull
        public final String getPickUpTitleText() {
            return this.binding.oppDineFacilityPickupHeaderTimeText.getText().toString();
        }

        public final void setPickUpTimeAccessibility(@Nullable CharSequence pickUpTimeAccessibility) {
            this.binding.oppDineFacilityPickupTimeContainer.setContentDescription(pickUpTimeAccessibility);
        }
    }

    public FacilityPickUpTimeDA(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public HeaderDetailViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineFacilityPickUpTimeBinding oppDineFacilityPickUpTimeBindingInflate = OppDineFacilityPickUpTimeBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineFacilityPickUpTimeBindingInflate, "inflate(...)");
        return new HeaderDetailViewHolder(this, oppDineFacilityPickUpTimeBindingInflate);
    }

    public void onBindViewHolder(@Nullable HeaderDetailViewHolder holder, @Nullable FacilityPickUpTimeRecyclerModel item) {
        if (item == null || holder == null) {
            return;
        }
        holder.bind(item);
    }
}
