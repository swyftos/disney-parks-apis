package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.widget.TextView;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestMessageViewBinder extends WiredViewBinder<Model> {
    public static final int VIEW_TYPE = 506;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "", "guestTitle", "guestMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/GuestMessageViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestTitle", "getGuestMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements com.disney.wdpro.commons.adapter.g {

        @NotNull
        private final String guestMessage;

        @NotNull
        private final String guestTitle;

        public Model(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "guestTitle");
            Intrinsics.checkNotNullParameter(str2, "guestMessage");
            this.guestTitle = str;
            this.guestMessage = str2;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.guestTitle;
            }
            if ((i & 2) != 0) {
                str2 = model.guestMessage;
            }
            return model.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGuestTitle() {
            return this.guestTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestMessage() {
            return this.guestMessage;
        }

        @NotNull
        public final Model copy(@NotNull String guestTitle, @NotNull String guestMessage) {
            Intrinsics.checkNotNullParameter(guestTitle, "guestTitle");
            Intrinsics.checkNotNullParameter(guestMessage, "guestMessage");
            return new Model(guestTitle, guestMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.guestTitle, model.guestTitle) && Intrinsics.areEqual(this.guestMessage, model.guestMessage);
        }

        @NotNull
        public final String getGuestMessage() {
            return this.guestMessage;
        }

        @NotNull
        public final String getGuestTitle() {
            return this.guestTitle;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 506;
        }

        public int hashCode() {
            return (this.guestTitle.hashCode() * 31) + this.guestMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Model(guestTitle=" + this.guestTitle + ", guestMessage=" + this.guestMessage + ")";
        }
    }

    @Inject
    public GuestMessageViewBinder() {
        super(R.layout.dine_ui_reservation_guest_message);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.tv_dine_trying_to_make_a_change);
        if (textView != null) {
            textView.setText(recyclerModel.getGuestTitle());
        }
        TextView textView2 = (TextView) viewHolder.findCachedViewById(R.id.tv_dine_reservation_details_guest_msg);
        if (textView2 != null) {
            textView2.setText(StringExtensionsKt.toHtml(recyclerModel.getGuestMessage()));
        }
    }
}
