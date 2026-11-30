package s00;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Ls00/d;", "Lcom/disney/wdpro/commons/adapter/c;", "Ls00/d$b;", "Lt00/g;", "<init>", "()V", "", "c", "()I", "Landroid/view/ViewGroup;", "parent", "e", "(Landroid/view/ViewGroup;)Ls00/d$b;", "holder", "item", "", "d", "(Ls00/d$b;Lt00/g;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class d implements com.disney.wdpro.commons.adapter.c<b, t00.g> {

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001e¨\u0006&"}, d2 = {"Ls00/d$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Ls00/d;Landroid/view/ViewGroup;)V", "Lt00/g;", "item", "", "f", "(Lt00/g;)V", "", "contentDescription", "j", "(Ljava/lang/CharSequence;)V", "", "positionAccessibility", "", "h", "(I)Ljava/lang/String;", "size", "i", "totalItems", "g", "(II)Ljava/lang/String;", "Landroid/widget/TextView;", "productTitle", "Landroid/widget/TextView;", "productPrice", "priceFormatText", "Ljava/lang/String;", "Landroid/view/View;", "productTitleContainer", "Landroid/view/View;", "priceFormatTextNegative", "headerPositionIncludedWithMeals", "itemHeaderCardsCountText", "headerPositionText", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.f0 {
        private final String headerPositionIncludedWithMeals;
        private final String headerPositionText;
        private final String itemHeaderCardsCountText;
        private final String priceFormatText;
        private final String priceFormatTextNegative;
        private final TextView productPrice;
        private final TextView productTitle;
        private final View productTitleContainer;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(dVar.c(), viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = dVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_review_cart_item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.productTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_review_cart_item_price);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.productPrice = (TextView) viewFindViewById2;
            String string = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_review_price_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.priceFormatText = string;
            View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.container_cart_item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.productTitleContainer = viewFindViewById3;
            String string2 = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_review_price_format_negative);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.priceFormatTextNegative = string2;
            String string3 = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_accessibility_cart_item_header_position_included_with_meals);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.headerPositionIncludedWithMeals = string3;
            String string4 = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_accessibility_cart_item_header_cards_count);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.itemHeaderCardsCountText = string4;
            String string5 = ((RecyclerView.f0) this).itemView.getContext().getString(rx.j.opp_dine_accessibility_cart_item_header_position);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            this.headerPositionText = string5;
        }

        public final void f(t00.g item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ((RecyclerView.f0) this).itemView.setTag(item.getId());
            this.productTitle.setText(item.d());
            yz.a aVarC = v00.h.c(item.c());
            if (aVarC.f()) {
                TextView textView = this.productPrice;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, this.priceFormatTextNegative, Arrays.copyOf(new Object[]{Integer.valueOf(aVarC.d()), Integer.valueOf(aVarC.b())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                return;
            }
            TextView textView2 = this.productPrice;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, this.priceFormatText, Arrays.copyOf(new Object[]{Integer.valueOf(aVarC.getDollars()), Integer.valueOf(aVarC.getCents())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }

        public final String g(int positionAccessibility, int totalItems) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.headerPositionText, Arrays.copyOf(new Object[]{Integer.valueOf(positionAccessibility), Integer.valueOf(totalItems)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String h(int positionAccessibility) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.headerPositionIncludedWithMeals, Arrays.copyOf(new Object[]{Integer.valueOf(positionAccessibility)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String i(int size) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.itemHeaderCardsCountText, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final void j(CharSequence contentDescription) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            this.productTitleContainer.setContentDescription(contentDescription);
        }
    }

    public abstract int c();

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b holder, t00.g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, parent);
    }
}
