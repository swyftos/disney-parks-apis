package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import android.widget.TextView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;", "<init>", "()V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/CreditCardRecyclerModel;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CreditCardAccessibilityDA implements com.disney.wdpro.commons.adapter.a<CreditCardDA.ViewHolder, CreditCardRecyclerModel> {
    @Inject
    public CreditCardAccessibilityDA() {
    }

    public void onBindViewHolderAccessibility(@NotNull CreditCardDA.ViewHolder holder, @NotNull CreditCardRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = holder.getBinding().tvDescription;
        if (textView != null) {
            textView.setContentDescription("ending in " + CollectionsKt.joinToString$default(StringsKt.chunked(item.getCardNumberHint(), 1), APCommerceConstants.BLANK_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
    }
}
