package i00;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.squareup.picasso.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Li00/b;", "Lcom/disney/wdpro/commons/adapter/c;", "Li00/b$b;", "Lt00/o;", "<init>", "()V", "", "c", "()I", "d", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Li00/b$b;", "holder", "item", "", "e", "(Li00/b$b;Lt00/o;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class b implements com.disney.wdpro.commons.adapter.c<C0046b, t00.o> {

    /* JADX INFO: renamed from: i00.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J'\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\nJ\u001d\u0010$\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0000¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u001f¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001f¢\u0006\u0004\b-\u0010,R\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00104\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u00108\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00105R\u0014\u0010=\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00105R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0017\u0010D\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006H"}, d2 = {"Li00/b$b;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Li00/b;Landroid/view/ViewGroup;)V", "Lt00/o;", "model", "", "v", "(Lt00/o;)V", "q", "p", "u", "o", "n", "()V", "l", "Ldy/d;", "totalWithPayments", "Lt00/n;", "copyModel", "w", "(Ldy/d;Lt00/n;)V", "m", "Landroid/view/View;", "svcItem", "t", "(Ldy/d;Landroid/view/View;Lt00/n;)V", "s", "(Ldy/d;Landroid/view/View;)V", "", "svcCardType", "j", "(Ljava/lang/String;)Ljava/lang/String;", "f", "k", "(Ldy/d;Lt00/n;)Ljava/lang/String;", "", "", "accessibilityLabels", "r", "(Ljava/util/List;)V", "i", "()Ljava/lang/String;", "h", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "creditCardDetailContainer", "Landroid/view/View;", "g", "()Landroid/view/View;", "orderDateTextView", "creditCardDetailTextView", "Landroid/widget/ImageView;", "creditCardTypeImageView", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "ccType", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "svcDetailContainer", "Landroid/view/ViewGroup;", "getSvcDetailContainer", "()Landroid/view/ViewGroup;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseOrderDetailPaymentSummaryDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOrderDetailPaymentSummaryDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,193:1\n1869#2,2:194\n1332#3,3:196\n*S KotlinDebug\n*F\n+ 1 BaseOrderDetailPaymentSummaryDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder\n*L\n68#1:194,2\n180#1:196,3\n*E\n"})
    public final class C0046b extends RecyclerView.f0 {
        private CreditCardUtils.CreditCardType ccType;
        private final LinearLayout container;
        private final View creditCardDetailContainer;
        private final TextView creditCardDetailTextView;
        private final ImageView creditCardTypeImageView;
        private final TextView header;
        private final TextView orderDateTextView;
        private final ViewGroup svcDetailContainer;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0046b(b bVar, ViewGroup viewGroup) {
            super(u00.g.b(viewGroup, bVar.c(), false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = bVar;
            View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_payment_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_payment_detail_view_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.header = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cc_payment_info_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.creditCardDetailContainer = viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_order_date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.orderDateTextView = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cc_txt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.creditCardDetailTextView = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_cc_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.creditCardTypeImageView = (ImageView) viewFindViewById6;
            View viewFindViewById7 = ((RecyclerView.f0) this).itemView.findViewById(rx.f.opp_dine_svc_payment_info_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.svcDetailContainer = (ViewGroup) viewFindViewById7;
        }

        private final String j(String svcCardType) {
            if (Intrinsics.areEqual(svcCardType, "disney_gift_card")) {
                return "https://cdn1.parksmedia.wdprapps.disney.com/dam/global/cards/gc-3x.png?1570029183063";
            }
            return Intrinsics.areEqual(svcCardType, "disney_rewards_card") ? "https://cdn1.parksmedia.wdprapps.disney.com/dam/global/cards/sv-3x.png?1570029183067" : "";
        }

        private final void l() {
            u00.g.f(this.creditCardDetailContainer);
        }

        private final void m() {
            u00.g.f(this.svcDetailContainer);
        }

        private final void n() {
            this.creditCardTypeImageView.setImageResource(rx.d.opp_dine_apple_pay_logo);
        }

        private final void o(t00.o model) {
            model.d();
            throw null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void p(t00.o model) throws NoWhenBranchMatchedException {
            CreditCardUtils.CreditCardType creditCardTypeA = v00.n.a(model.f(), model.c());
            if (creditCardTypeA != null) {
                CreditCardLogos.Companion companion = CreditCardLogos.Companion;
                Boolean boolM = model.m();
                Intrinsics.checkNotNullExpressionValue(boolM, "isDisneyVisaComplianceArtUpdateEnabled(...)");
                int iconResId = companion.getFromCreditCardType(creditCardTypeA, boolM.booleanValue()).getIconResId();
                boolean z = iconResId > 0;
                if (z) {
                    this.creditCardTypeImageView.setImageResource(iconResId);
                } else {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.creditCardTypeImageView.setImageDrawable(null);
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void q(t00.o model) throws NoWhenBranchMatchedException {
            TextView textView = this.creditCardDetailTextView;
            String strE = model.e();
            boolean z = strE == null || strE.length() == 0;
            if (z) {
                textView.setText("");
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                model.d();
                throw null;
            }
        }

        private final void s(dy.d totalWithPayments, View svcItem) {
            ImageView imageView = (ImageView) svcItem.findViewById(rx.f.opp_dine_svc_image);
            String paymentType = totalWithPayments.getPaymentType();
            if (Intrinsics.areEqual(paymentType, "disney_gift_card")) {
                v.h().l(j(totalWithPayments.getPaymentType())).i(imageView);
            } else if (Intrinsics.areEqual(paymentType, "disney_rewards_card")) {
                imageView.setImageResource(rx.d.opp_drrc_icon);
            }
        }

        private final void t(dy.d totalWithPayments, View svcItem, t00.n copyModel) {
            ((TextView) svcItem.findViewById(rx.f.opp_dine_svc_label)).setText(k(totalWithPayments, copyModel));
            TextView textView = (TextView) svcItem.findViewById(rx.f.opp_dine_svc_number);
            totalWithPayments.a();
            textView.setText("");
        }

        private final void u(t00.o model) {
            u00.g.h(this.creditCardDetailContainer);
            o(model);
            n();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void v(t00.o model) throws NoWhenBranchMatchedException {
            u00.g.h(this.creditCardDetailContainer);
            q(model);
            p(model);
        }

        private final void w(dy.d totalWithPayments, t00.n copyModel) {
            View viewInflate = LayoutInflater.from(this.header.getContext()).inflate(this.this$0.d(), (ViewGroup) this.container, false);
            Intrinsics.checkNotNull(viewInflate);
            t(totalWithPayments, viewInflate, copyModel);
            s(totalWithPayments, viewInflate);
            this.svcDetailContainer.addView(viewInflate);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void f(t00.o model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            model.d();
            boolean zH = model.h();
            if (zH) {
                boolean zL = model.l();
                if (zL) {
                    u(model);
                } else {
                    if (zL) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v(model);
                }
            } else {
                if (zH) {
                    throw new NoWhenBranchMatchedException();
                }
                l();
            }
            if (!model.j().booleanValue()) {
                m();
                return;
            }
            List<dy.d> listG = model.g();
            Intrinsics.checkNotNullExpressionValue(listG, "getSvcPayments(...)");
            for (dy.d dVar : listG) {
                Intrinsics.checkNotNull(dVar);
                model.d();
                Intrinsics.checkNotNullExpressionValue((Object) null, "getCopyModel(...)");
                w(dVar, null);
            }
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final View getCreditCardDetailContainer() {
            return this.creditCardDetailContainer;
        }

        public final TextView getHeader() {
            return this.header;
        }

        public final String h() {
            return this.creditCardDetailTextView.getText().toString();
        }

        public final String i() {
            String name;
            CreditCardUtils.CreditCardType creditCardType = this.ccType;
            return (creditCardType == null || (name = creditCardType.getName()) == null) ? "" : name;
        }

        public final String k(dy.d totalWithPayments, t00.n copyModel) {
            Intrinsics.checkNotNullParameter(totalWithPayments, "totalWithPayments");
            Intrinsics.checkNotNullParameter(copyModel, "copyModel");
            String paymentType = totalWithPayments.getPaymentType();
            if (Intrinsics.areEqual(paymentType, "disney_gift_card") || Intrinsics.areEqual(paymentType, "disney_rewards_card")) {
                throw null;
            }
            return "";
        }

        public final void r(List<? extends CharSequence> accessibilityLabels) {
            Intrinsics.checkNotNullParameter(accessibilityLabels, "accessibilityLabels");
            int i = 0;
            for (Object obj : w0.a(this.svcDetailContainer)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((View) obj).setContentDescription(accessibilityLabels.get(i));
                i = i2;
            }
        }
    }

    public abstract int c();

    public abstract int d();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0046b holder, t00.o item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0046b onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0046b(this, parent);
    }
}
