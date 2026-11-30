package s00;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ls00/n;", "Lcom/disney/wdpro/commons/adapter/a;", "Ls00/e$b;", "Ls00/e;", "Lt00/u;", "<init>", "()V", "holder", "model", "", "b", "(Ls00/e$b;Lt00/u;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class n implements com.disney.wdpro.commons.adapter.a<e.b, t00.u> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(e.b holder, t00.u model) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        Integer positionAccessibility = model.getPositionAccessibility();
        if (positionAccessibility == null || model.getTotalItemsAccessibility() == null) {
            return;
        }
        if (positionAccessibility.intValue() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(holder.getTitleFirstFormat(), Arrays.copyOf(new Object[]{model.getTotalItemsAccessibility(), positionAccessibility, model.getTitle()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(holder.getTitleRegularFormat(), Arrays.copyOf(new Object[]{positionAccessibility, model.getTitle()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        CharSequence charSequenceO = new k70.d(((RecyclerView.f0) holder).itemView.getContext()).e(str).o();
        Intrinsics.checkNotNullExpressionValue(charSequenceO, "toCharSequence(...)");
        holder.i(charSequenceO);
    }
}
