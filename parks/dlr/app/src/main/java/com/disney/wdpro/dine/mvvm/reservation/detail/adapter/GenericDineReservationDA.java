package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationDetailGenericBinding;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0010\u0011\u0012\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;)V", "Companion", "Model", "GenericScreenDataWrapper", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenericDineReservationDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    @NotNull
    private static final String DISNEYLAND_ACTIVITY = "My Dining and Activities Reservations";

    @NotNull
    private static final String DISNEYLAND_URL = "https://disneyland.disney.go.com/plan/";

    @NotNull
    private static final String DISNEYWORLD_ACTIVITY = "My Plans";

    @NotNull
    private static final String DISNEYWORLD_URL = "https://disneyworld.disney.go.com/plan";
    public static final int VIEW_TYPE = 509;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$GenericScreenDataWrapper;", "", "parkFormat", "", "parkActivity", "parkUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getParkFormat", "()Ljava/lang/String;", "getParkActivity", "getParkUrl", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GenericScreenDataWrapper {

        @NotNull
        private final String parkActivity;

        @NotNull
        private final String parkFormat;

        @NotNull
        private final String parkUrl;

        public GenericScreenDataWrapper(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "parkFormat");
            Intrinsics.checkNotNullParameter(str2, "parkActivity");
            Intrinsics.checkNotNullParameter(str3, "parkUrl");
            this.parkFormat = str;
            this.parkActivity = str2;
            this.parkUrl = str3;
        }

        @NotNull
        public final String getParkActivity() {
            return this.parkActivity;
        }

        @NotNull
        public final String getParkFormat() {
            return this.parkFormat;
        }

        @NotNull
        public final String getParkUrl() {
            return this.parkUrl;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "", "diningEventName", "unsupportedReservationLabel", "<init>", "(Lcom/disney/wdpro/service/business/DestinationCode;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "Ljava/lang/String;", "getDiningEventName", "()Ljava/lang/String;", "getUnsupportedReservationLabel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements com.disney.wdpro.commons.adapter.g {

        @NotNull
        private final DestinationCode destinationCode;

        @NotNull
        private final String diningEventName;

        @NotNull
        private final String unsupportedReservationLabel;

        public Model(@NotNull DestinationCode destinationCode, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            Intrinsics.checkNotNullParameter(str, "diningEventName");
            Intrinsics.checkNotNullParameter(str2, "unsupportedReservationLabel");
            this.destinationCode = destinationCode;
            this.diningEventName = str;
            this.unsupportedReservationLabel = str2;
        }

        @NotNull
        public final DestinationCode getDestinationCode() {
            return this.destinationCode;
        }

        @NotNull
        public final String getDiningEventName() {
            return this.diningEventName;
        }

        @NotNull
        public final String getUnsupportedReservationLabel() {
            return this.unsupportedReservationLabel;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 509;
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailGenericBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA;Landroid/view/ViewGroup;)V", "genericMessage", "Landroid/widget/TextView;", "getGenericMessage", "()Landroid/widget/TextView;", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$Model;", "getGenericScreenDataWrapperForPark", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$GenericScreenDataWrapper;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "unsupportedReservationLabel", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGenericDineReservationDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericDineReservationDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,71:1\n20#2:72\n*S KotlinDebug\n*F\n+ 1 GenericDineReservationDA.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GenericDineReservationDA$ViewHolder\n*L\n35#1:72\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiReservationDetailGenericBinding> {

        @NotNull
        private final TextView genericMessage;
        final /* synthetic */ GenericDineReservationDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull GenericDineReservationDA genericDineReservationDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = genericDineReservationDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationDetailGenericBinding dineUiReservationDetailGenericBindingInflate = DineUiReservationDetailGenericBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationDetailGenericBindingInflate, "create(...)");
            super(dineUiReservationDetailGenericBindingInflate);
            TextView textView = getBinding().dineUiGenericMessage;
            Intrinsics.checkNotNullExpressionValue(textView, "dineUiGenericMessage");
            this.genericMessage = textView;
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GenericScreenDataWrapper genericScreenDataWrapperForPark = getGenericScreenDataWrapperForPark(item.getDestinationCode(), item.getUnsupportedReservationLabel());
            String parkFormat = genericScreenDataWrapperForPark.getParkFormat();
            String parkActivity = genericScreenDataWrapperForPark.getParkActivity();
            String parkUrl = genericScreenDataWrapperForPark.getParkUrl();
            TextView textView = this.genericMessage;
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(parkFormat, Arrays.copyOf(new Object[]{parkActivity}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            SpannableString spannableString = new SpannableString(str);
            Context context = this.genericMessage.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            StringExtensionsKt.setLinkSpan(spannableString, parkActivity, parkUrl, context);
            textView.setText(spannableString);
        }

        @NotNull
        public final TextView getGenericMessage() {
            return this.genericMessage;
        }

        @NotNull
        public final GenericScreenDataWrapper getGenericScreenDataWrapperForPark(@NotNull DestinationCode destinationCode, @NotNull String unsupportedReservationLabel) {
            Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
            Intrinsics.checkNotNullParameter(unsupportedReservationLabel, "unsupportedReservationLabel");
            return DestinationCode.DLR == destinationCode ? new GenericScreenDataWrapper(unsupportedReservationLabel, GenericDineReservationDA.DISNEYLAND_ACTIVITY, GenericDineReservationDA.DISNEYLAND_URL) : new GenericScreenDataWrapper(unsupportedReservationLabel, GenericDineReservationDA.DISNEYWORLD_ACTIVITY, GenericDineReservationDA.DISNEYWORLD_URL);
        }
    }

    @Inject
    public GenericDineReservationDA() {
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
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
