package com.disney.wdpro.dine.mvvm.common.adapter;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.service.utils.Currency;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013Ja\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u0003J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0*¢\u0006\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/AddOnUiBuilder;", "", "<init>", "()V", "", "title", CBDineDetailConstants.SUBTITLE, "", "addHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/service/utils/Currency;", CBDineDetailConstants.SUBTOTAL, "footerLabel", "addFooter", "(Lcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;)V", PassesResourceConstants.AffiliationConstants.NAME, "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;", "editable", "addProductHeader", "(Ljava/lang/String;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;)V", "totalPrice", "", "quantity", AddOnConstants.GROUP_PRICE_KEY, "quantityLabel", "quantityAccessibilityLabel", "quantityPriceEachAccessibilityLabel", "addSingleOptionProductHeader", "(Ljava/lang/String;Lcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductHeaderDA$Editable;ILcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "addProductOption", "(Ljava/lang/String;Lcom/disney/wdpro/service/utils/Currency;ILcom/disney/wdpro/service/utils/Currency;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/adapter/g;", "model", "addRecyclerViewType", "(Lcom/disney/wdpro/commons/adapter/g;)V", "otherBuilder", "addModelsFromBuilder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/AddOnUiBuilder;)V", "addItemDivider", "", "isEmpty", "()Z", "", "build", "()Ljava/util/List;", "models", "Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnUiBuilder {

    @NotNull
    private final List<g> models = new ArrayList();

    public static /* synthetic */ void addFooter$default(AddOnUiBuilder addOnUiBuilder, Currency currency, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        addOnUiBuilder.addFooter(currency, str);
    }

    public static /* synthetic */ void addHeader$default(AddOnUiBuilder addOnUiBuilder, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        addOnUiBuilder.addHeader(str, str2);
    }

    public static /* synthetic */ void addProductHeader$default(AddOnUiBuilder addOnUiBuilder, String str, AddOnSummaryProductHeaderDA.Editable editable, int i, Object obj) {
        if ((i & 2) != 0) {
            editable = null;
        }
        addOnUiBuilder.addProductHeader(str, editable);
    }

    public static /* synthetic */ void addProductOption$default(AddOnUiBuilder addOnUiBuilder, String str, Currency currency, int i, Currency currency2, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            currency = null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        addOnUiBuilder.addProductOption(str, currency, i, currency2, str2);
    }

    public static /* synthetic */ void addSingleOptionProductHeader$default(AddOnUiBuilder addOnUiBuilder, String str, Currency currency, AddOnSummaryProductHeaderDA.Editable editable, int i, Currency currency2, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            currency = null;
        }
        if ((i2 & 4) != 0) {
            editable = null;
        }
        if ((i2 & 32) != 0) {
            str2 = null;
        }
        if ((i2 & 64) != 0) {
            str3 = null;
        }
        if ((i2 & RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM) != 0) {
            str4 = null;
        }
        addOnUiBuilder.addSingleOptionProductHeader(str, currency, editable, i, currency2, str2, str3, str4);
    }

    public final void addFooter(@NotNull Currency subtotal, @Nullable String footerLabel) {
        Intrinsics.checkNotNullParameter(subtotal, CBDineDetailConstants.SUBTOTAL);
        this.models.add(new AddOnSummaryFooterViewBinder.Model(subtotal, footerLabel));
    }

    public final void addHeader(@NotNull String title, @Nullable String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.models.add(new AddOnSummaryHeaderDA.Model(title, subtitle));
    }

    public final void addItemDivider() {
        this.models.add(new HorizontalGrayLineDA.Model(0, 0, 0, 0));
    }

    public final void addModelsFromBuilder(@NotNull AddOnUiBuilder otherBuilder) {
        Intrinsics.checkNotNullParameter(otherBuilder, "otherBuilder");
        this.models.addAll(otherBuilder.models);
    }

    public final void addProductHeader(@NotNull String name, @Nullable AddOnSummaryProductHeaderDA.Editable editable) {
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        this.models.add(new AddOnSummaryProductHeaderDA.Model(name, editable, null, null, 12, null));
    }

    public final void addProductOption(@NotNull String name, @Nullable Currency totalPrice, int quantity, @NotNull Currency unitPrice, @Nullable String quantityLabel) {
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        Intrinsics.checkNotNullParameter(unitPrice, AddOnConstants.GROUP_PRICE_KEY);
        this.models.add(new AddOnSummaryProductDA.Model(name, quantity, unitPrice, totalPrice));
        this.models.add(new AddOnSummaryProductQuantityDA.Model(quantity, unitPrice, quantityLabel, false, 8, null));
    }

    public final void addRecyclerViewType(@NotNull g model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.models.add(model);
    }

    public final void addSingleOptionProductHeader(@NotNull String name, @Nullable Currency totalPrice, @Nullable AddOnSummaryProductHeaderDA.Editable editable, int quantity, @NotNull Currency unitPrice, @Nullable String quantityLabel, @Nullable String quantityAccessibilityLabel, @Nullable String quantityPriceEachAccessibilityLabel) {
        Intrinsics.checkNotNullParameter(name, PassesResourceConstants.AffiliationConstants.NAME);
        Intrinsics.checkNotNullParameter(unitPrice, AddOnConstants.GROUP_PRICE_KEY);
        boolean z = editable != null;
        this.models.add(new AddOnSummaryProductHeaderDA.Model(name, editable, totalPrice, new AddOnSummaryProductHeaderDA.AccessibilityInfo(quantity, unitPrice, z ? totalPrice : null, quantityAccessibilityLabel, quantityPriceEachAccessibilityLabel)));
        this.models.add(new AddOnSummaryProductQuantityDA.Model(quantity, unitPrice, quantityLabel, z));
    }

    @NotNull
    public final List<g> build() {
        return this.models;
    }

    public final boolean isEmpty() {
        return this.models.isEmpty();
    }
}
