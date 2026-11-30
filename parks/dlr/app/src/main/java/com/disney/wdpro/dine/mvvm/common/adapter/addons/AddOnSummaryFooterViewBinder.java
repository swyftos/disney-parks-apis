package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import android.widget.TextView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.model.CurrencyExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.utils.Currency;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder$Model;", "<init>", "()V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "Model", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnSummaryFooterViewBinder extends WiredViewBinder<Model> {

    @NotNull
    public static final String PRICE_KEYWORD = "[price]";
    public static final int VIEW_TYPE = 806;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder$Model;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/service/utils/Currency;", CBDineDetailConstants.SUBTOTAL, "", "footerLabel", "<init>", "(Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Lcom/disney/wdpro/service/utils/Currency;", "component2", "()Ljava/lang/String;", "copy", "(Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryFooterViewBinder$Model;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/service/utils/Currency;", "getSubtotal", "Ljava/lang/String;", "getFooterLabel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements g {

        @Nullable
        private final String footerLabel;

        @NotNull
        private final Currency subtotal;

        public Model(@NotNull Currency currency, @Nullable String str) {
            Intrinsics.checkNotNullParameter(currency, CBDineDetailConstants.SUBTOTAL);
            this.subtotal = currency;
            this.footerLabel = str;
        }

        public static /* synthetic */ Model copy$default(Model model, Currency currency, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                currency = model.subtotal;
            }
            if ((i & 2) != 0) {
                str = model.footerLabel;
            }
            return model.copy(currency, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Currency getSubtotal() {
            return this.subtotal;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFooterLabel() {
            return this.footerLabel;
        }

        @NotNull
        public final Model copy(@NotNull Currency subtotal, @Nullable String footerLabel) {
            Intrinsics.checkNotNullParameter(subtotal, CBDineDetailConstants.SUBTOTAL);
            return new Model(subtotal, footerLabel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.subtotal, model.subtotal) && Intrinsics.areEqual(this.footerLabel, model.footerLabel);
        }

        @Nullable
        public final String getFooterLabel() {
            return this.footerLabel;
        }

        @NotNull
        public final Currency getSubtotal() {
            return this.subtotal;
        }

        @Override // com.disney.wdpro.commons.adapter.g
        public int getViewType() {
            return 806;
        }

        public int hashCode() {
            int iHashCode = this.subtotal.hashCode() * 31;
            String str = this.footerLabel;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Model(subtotal=" + this.subtotal + ", footerLabel=" + this.footerLabel + ")";
        }

        public /* synthetic */ Model(Currency currency, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(currency, (i & 2) != 0 ? null : str);
        }
    }

    @Inject
    public AddOnSummaryFooterViewBinder() {
        super(R.layout.dine_ui_add_on_info_footer);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        TextView textView = (TextView) viewHolder.findCachedViewById(R.id.addOnSubtotal);
        if (textView != null) {
            String footerLabel = recyclerModel.getFooterLabel();
            textView.setText(footerLabel != null ? StringsKt.replace$default(footerLabel, "[price]", CurrencyExtensionsKt.getDollarAmountString$default(recyclerModel.getSubtotal(), false, 1, null), false, 4, (Object) null) : null);
        }
    }
}
