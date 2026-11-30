package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np.y;
import r30.DisplayCard;
import t30.f0;
import t30.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\t\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/j;", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "chars", "before", "onTextChanged", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueTileView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueTileView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountWatcher$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,193:1\n425#2:194\n507#2,5:195\n*S KotlinDebug\n*F\n+ 1 StoredValueTileView.kt\ncom/disney/wdpro/paymentsui/view/StoredValueTileView$appliedAmountWatcher$1\n*L\n135#1:194\n135#1:195,5\n*E\n"})
public final class j implements TextWatcher {
    final /* synthetic */ StoredValueTileView this$0;

    j(StoredValueTileView storedValueTileView) {
        this.this$0 = storedValueTileView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        y yVar = this.this$0.binding;
        if (yVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            yVar = null;
        }
        yVar.appliedAmountErrorLabel.j();
        DisplayCard displayCard = this.this$0.card;
        if (displayCard != null) {
            displayCard.A(true);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence chars, int start, int before, int count) throws IOException {
        double dC;
        if (chars != null) {
            StoredValueTileView storedValueTileView = this.this$0;
            StringBuilder sb = new StringBuilder();
            int length = chars.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = chars.charAt(i);
                Context context = storedValueTileView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (cCharAt != f0.d(context, "payment_dollar_sign").charAt(0)) {
                    sb.append(cCharAt);
                }
            }
            DisplayCard displayCard = storedValueTileView.card;
            if (displayCard != null) {
                try {
                    dC = k.c(Double.parseDouble(sb.toString()), 2);
                } catch (NumberFormatException unused) {
                    dC = 0.0d;
                }
                displayCard.t(dC);
                storedValueTileView.getTileViewListener().a(displayCard);
            }
        }
    }
}
