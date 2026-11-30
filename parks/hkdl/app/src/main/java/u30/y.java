package u30;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005MNOPQB\u0082\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u0005\u0012:\u0010\u0011\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010!\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010'\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00022\u0006\u0010+\u001a\u00020%H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00101R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00102R/\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102RH\u0010\u0011\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R6\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0006078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010:\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010A\u001a\u0004\u0018\u00010\u00062\b\u0010;\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR(\u0010E\u001a\u0004\u0018\u00010\u00062\b\u0010;\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bE\u0010B\u001a\u0004\bF\u0010DRD\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\u00060Gj\b\u0012\u0004\u0012\u00020\u0006`H2\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\u00060Gj\b\u0012\u0004\u0012\u00020\u0006`H8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L¨\u0006R"}, d2 = {"Lu30/y;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "", "headerText", "Lkotlin/Function1;", "Lr30/b;", "", "onCardClicked", "", "Lkotlin/ParameterName;", "name", "isValidSelection", "onSelectionChanged", "Lkotlin/Function2;", "selectedCredit", "selectedRewards", "onAddPaymentMethodClickListener", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "b0", "()V", "V", "rewardsCard", "U", "(Lr30/b;)Z", "creditCard", "T", "card", "W", "(Lr30/b;)V", "displayCard", "X", "Z", "Y", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "", "Lu30/y$d;", "itemList", "Ljava/util/List;", "value", "walletCardList", "S", "()Ljava/util/List;", "a0", "(Ljava/util/List;)V", "selectedCreditCard", "Lr30/b;", "P", "()Lr30/b;", "selectedRewardsCard", "R", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "selectedGiftCards", "Ljava/util/ArrayList;", "Q", "()Ljava/util/ArrayList;", "d", "c", "b", "a", "e", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletCardAdapter.kt\ncom/disney/wdpro/paymentsui/view/WalletCardAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,490:1\n774#2:491\n865#2,2:492\n1563#2:494\n1634#2,3:495\n774#2:498\n865#2,2:499\n295#2,2:501\n774#2:503\n865#2,2:504\n774#2:506\n865#2,2:507\n774#2:509\n865#2,2:510\n*S KotlinDebug\n*F\n+ 1 WalletCardAdapter.kt\ncom/disney/wdpro/paymentsui/view/WalletCardAdapter\n*L\n64#1:491\n64#1:492,2\n93#1:494\n93#1:495,3\n99#1:498\n99#1:499,2\n101#1:501,2\n103#1:503\n103#1:504,2\n105#1:506\n105#1:507,2\n107#1:509\n107#1:510,2\n*E\n"})
public final class y extends RecyclerView.h<RecyclerView.f0> {
    private Context context;
    private final String headerText;
    private List<? extends d> itemList;
    private final Function2<DisplayCard, DisplayCard, Unit> onAddPaymentMethodClickListener;
    private final Function1<DisplayCard, Unit> onCardClicked;
    private final Function1<Boolean, Unit> onSelectionChanged;
    private DisplayCard selectedCreditCard;
    private ArrayList<DisplayCard> selectedGiftCards;
    private DisplayCard selectedRewardsCard;
    private List<DisplayCard> walletCardList;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b¦\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lu30/y$a;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Ls9/a;", "cardBinding", "<init>", "(Lu30/y;Ls9/a;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public abstract class a extends RecyclerView.f0 {
        final /* synthetic */ y this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y yVar, s9.a aVar) {
            super(aVar.getRoot());
            Intrinsics.checkNotNullParameter(aVar, "cardBinding");
            this.this$0 = yVar;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lu30/y$b;", "Lu30/y$a;", "Lu30/y;", "Lnp/b0;", "cardBinding", "<init>", "(Lu30/y;Lnp/b0;)V", "", "g", "()V", "footerBinding", "Lnp/b0;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class b extends a {
        private np.b0 footerBinding;
        final /* synthetic */ y this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y yVar, np.b0 b0Var) {
            super(yVar, b0Var);
            Intrinsics.checkNotNullParameter(b0Var, "cardBinding");
            this.this$0 = yVar;
            this.footerBinding = b0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(y yVar, View view) {
            yVar.onAddPaymentMethodClickListener.invoke(yVar.getSelectedCreditCard(), yVar.getSelectedRewardsCard());
        }

        public final void g() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.topMargin = 35;
            this.footerBinding.b().setLayoutParams(marginLayoutParams);
            TextView textView = this.footerBinding.addNewAddressText;
            Context context = this.this$0.context;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            textView.setText(t30.f0.d(context, "payment_add_a_payment_method"));
            LinearLayout linearLayoutB = this.footerBinding.b();
            Context context3 = this.this$0.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context2 = context3;
            }
            linearLayoutB.setContentDescription(t30.f0.d(context2, "payment_add_a_payment_method_button"));
            LinearLayout linearLayoutB2 = this.footerBinding.b();
            final y yVar = this.this$0;
            linearLayoutB2.setOnClickListener(new View.OnClickListener() { // from class: u30.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.b.h(yVar, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lu30/y$c;", "Lu30/y$a;", "Lu30/y;", "Lnp/c0;", "cardBinding", "<init>", "(Lu30/y;Lnp/c0;)V", "", "f", "()V", "binding", "Lnp/c0;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class c extends a {
        private np.c0 binding;
        final /* synthetic */ y this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(y yVar, np.c0 c0Var) {
            super(yVar, c0Var);
            Intrinsics.checkNotNullParameter(c0Var, "cardBinding");
            this.this$0 = yVar;
            this.binding = c0Var;
        }

        public final void f() {
            this.binding.headerText.setText(this.this$0.headerText);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lu30/y$d;", "", "<init>", "()V", "a", "c", "b", "Lu30/y$d$a;", "Lu30/y$d$b;", "Lu30/y$d$c;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class d {

        /* JADX INFO: renamed from: u30.y$d$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lu30/y$d$a;", "Lu30/y$d;", "Lr30/b;", "displayCard", "<init>", "(Lr30/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lr30/b;", "a", "()Lr30/b;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Card extends d {
            private final DisplayCard displayCard;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Card(DisplayCard displayCard) {
                super(null);
                Intrinsics.checkNotNullParameter(displayCard, "displayCard");
                this.displayCard = displayCard;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DisplayCard getDisplayCard() {
                return this.displayCard;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Card) && Intrinsics.areEqual(this.displayCard, ((Card) other).displayCard);
            }

            public int hashCode() {
                return this.displayCard.hashCode();
            }

            public String toString() {
                return "Card(displayCard=" + this.displayCard + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lu30/y$d$b;", "Lu30/y$d;", "<init>", "()V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class b extends d {
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lu30/y$d$c;", "Lu30/y$d;", "<init>", "()V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class c extends d {
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0019R\"\u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Lu30/y$e;", "Lu30/y$a;", "Lu30/y;", "Lnp/z;", "cardBinding", "<init>", "(Lu30/y;Lnp/z;)V", "Lr30/b;", "displayCard", "Landroid/content/Context;", "context", "", "q", "(Lr30/b;Lnp/z;Landroid/content/Context;)V", "o", "(Lr30/b;Lnp/z;)V", "y", "u", "E", "(Lnp/z;)V", "p", "(Lr30/b;Landroid/content/Context;)V", "", "isCardSelected", "C", "(ZLr30/b;)V", "D", "binding", "Lnp/z;", "getBinding", "()Lnp/z;", "setBinding", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public final class e extends a {
        private np.z binding;
        final /* synthetic */ y this$0;

        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[g30.b.values().length];
                try {
                    iArr[g30.b.SV.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g30.b.GC.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(y yVar, np.z zVar) {
            super(yVar, zVar);
            Intrinsics.checkNotNullParameter(zVar, "cardBinding");
            this.this$0 = yVar;
            this.binding = zVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(e eVar, boolean z, DisplayCard displayCard, View view) {
            eVar.D(z, displayCard);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void B(y yVar, DisplayCard displayCard, View view) {
            yVar.onCardClicked.invoke(displayCard);
        }

        private final void E(np.z cardBinding) {
            y yVar = this.this$0;
            cardBinding.defaultCardImageView.setVisibility(8);
            cardBinding.expiryDateErrorMessage.setVisibility(8);
            cardBinding.invalidAddressErrorMessage.setVisibility(8);
            cardBinding.rewardsCardErrorMessage.setVisibility(8);
            cardBinding.cardHolderName.setVisibility(0);
            cardBinding.cardSecondaryInformation.setVisibility(0);
            TextView textView = cardBinding.cardSecondaryInformation;
            Context context = yVar.context;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            textView.setTextColor(androidx.core.content.a.getColor(context, pm.b.payment_dark_label));
            TextView textView2 = cardBinding.walletDefaultBadgeLabel;
            Context context3 = yVar.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            textView2.setText(t30.f0.d(context3, "payment_default_text"));
            TextView textView3 = cardBinding.walletCardExpiryErrorPrimary;
            Context context4 = yVar.context;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            textView3.setText(t30.f0.d(context4, "payment_item_wallet_card_expired_error_message"));
            TextView textView4 = cardBinding.walletCardExpiryErrorSuggestion;
            Context context5 = yVar.context;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context5 = null;
            }
            textView4.setText(t30.f0.d(context5, "payment_item_wallet_card_expired_suggestion_message"));
            TextView textView5 = cardBinding.walletCardAddressErrorPrimary;
            Context context6 = yVar.context;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context6 = null;
            }
            textView5.setText(t30.f0.d(context6, "payment_item_wallet_card_address_error_message"));
            TextView textView6 = cardBinding.walletCardAddressErrorSuggestion;
            Context context7 = yVar.context;
            if (context7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context7 = null;
            }
            textView6.setText(t30.f0.d(context7, "payment_item_wallet_card_address_suggestion_message"));
            ImageView imageView = cardBinding.cardEditCarrot;
            Context context8 = yVar.context;
            if (context8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context2 = context8;
            }
            imageView.setContentDescription(t30.f0.d(context2, "payment_edit_header"));
        }

        private final void o(DisplayCard displayCard, np.z cardBinding) {
            cardBinding.defaultCardImageView.setVisibility(8);
            if (displayCard.getDetails().e() == g30.a.REWARDS_CARD || displayCard.getDetails().e() == g30.a.GIFT_CARD || displayCard.getDetails().l() == null) {
                cardBinding.cardAddressLine1.setVisibility(8);
                cardBinding.cardAddressCity.setVisibility(8);
                cardBinding.cardAddressLineState.setVisibility(8);
                cardBinding.cardAddressComma.setVisibility(8);
                cardBinding.cardAddressLineZip.setVisibility(8);
                return;
            }
            cardBinding.cardAddressLine1.setText(displayCard.getDetails().l().a());
            String strB = displayCard.getDetails().l().b();
            if (strB != null) {
                cardBinding.cardAddressLine2.setText(strB);
                cardBinding.cardAddressLine2.setVisibility(0);
            }
            cardBinding.cardAddressCity.setText(displayCard.getDetails().l().c());
            cardBinding.cardAddressLineState.setText(displayCard.getDetails().l().f());
            cardBinding.cardAddressLineZip.setText(displayCard.getDetails().l().e());
            if (!StringsKt.equals(displayCard.getDetails().l().d(), "US", true) || t30.e.INSTANCE.x().d()) {
                TextView textView = cardBinding.cardAddressCountry;
                t30.e eVar = t30.e.INSTANCE;
                com.disney.wdpro.payments.models.a aVarL = displayCard.getDetails().l();
                Intrinsics.checkNotNullExpressionValue(aVarL, "getBillingAddress(...)");
                textView.setText(eVar.g(aVarL));
                textView.setVisibility(0);
            }
        }

        private final void q(final DisplayCard displayCard, np.z cardBinding, Context context) {
            final y yVar = this.this$0;
            cardBinding.walletCardRadioButton.setVisibility(0);
            cardBinding.walletGiftCardCheckBox.setVisibility(8);
            E(cardBinding);
            cardBinding.defaultCardImageView.setVisibility(displayCard.getDetails().D() ? 0 : 8);
            if (t30.j.h(displayCard.getDetails())) {
                ImageView imageView = cardBinding.issuerImageView;
                Intrinsics.checkNotNullExpressionValue(imageView, "issuerImageView");
                String cardArtName = displayCard.getCardArtName();
                if (cardArtName == null) {
                    cardArtName = "dvis";
                }
                String strK = t30.d.k(cardArtName);
                if (strK == null) {
                    strK = t30.e.INSTANCE.m("m").get("dvis");
                }
                t30.d0.a(imageView, strK);
                cardBinding.issuerImageView.setContentDescription(t30.f0.d(context, "payment_save_dvic_header_content"));
                cardBinding.cardIssuerName.setText(t30.f0.j(context, "payment_save_dvic_header", new Object[0]));
            } else {
                ImageView imageView2 = cardBinding.issuerImageView;
                Intrinsics.checkNotNullExpressionValue(imageView2, "issuerImageView");
                t30.d0.a(imageView2, t30.d.l(displayCard));
                String strJ = t30.d.j(displayCard);
                if (strJ != null) {
                    cardBinding.issuerImageView.setContentDescription(Intrinsics.areEqual(strJ, "payment_save_dvic_header") ? t30.f0.d(context, "payment_save_dvic_header_content") : t30.f0.d(context, strJ));
                }
                if (displayCard.getIsDisneyVisa()) {
                    cardBinding.cardIssuerName.setText(t30.f0.j(context, "payment_save_dvic_header", new Object[0]));
                } else {
                    TextView textView = cardBinding.cardIssuerName;
                    RelativeLayout relativeLayoutB = cardBinding.b();
                    Intrinsics.checkNotNullExpressionValue(relativeLayoutB, "getRoot(...)");
                    textView.setText(t30.d.r(relativeLayoutB, displayCard));
                }
            }
            RelativeLayout relativeLayoutB2 = cardBinding.b();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutB2, "getRoot(...)");
            String strO = t30.d.o(relativeLayoutB2, displayCard);
            t30.e eVar = t30.e.INSTANCE;
            boolean zW0 = eVar.w0(displayCard.getDetails().q());
            if (zW0) {
                cardBinding.cardSecondaryInformation.setText(strO);
            } else {
                int iIndexOf$default = StringsKt.indexOf$default(strO, t30.f0.d(context, "payment_item_wallet_expiry_date_prefix"), 0, false, 6, (Object) null);
                int length = strO.length();
                TextView textView2 = cardBinding.cardSecondaryInformation;
                SpannableString spannableString = new SpannableString(strO);
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 18);
                spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(((RecyclerView.f0) this).itemView.getContext(), pm.b.payment_red_error_message)), iIndexOf$default, length, 18);
                textView2.setText(spannableString);
            }
            o(displayCard, cardBinding);
            final boolean zAreEqual = Intrinsics.areEqual(displayCard, yVar.getSelectedCreditCard());
            if (zAreEqual && !zW0) {
                cardBinding.expiryDateErrorMessage.setVisibility(0);
            } else if (!eVar.o0(displayCard.getDetails().l()) && zW0) {
                cardBinding.invalidAddressErrorMessage.setVisibility(0);
            }
            cardBinding.cardHolderName.setText(displayCard.getDetails().p());
            cardBinding.walletCardRadioButton.setOnClickListener(new View.OnClickListener() { // from class: u30.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.r(yVar, zAreEqual, displayCard, view);
                }
            });
            cardBinding.walletCardRadioButton.setChecked(zAreEqual);
            cardBinding.walletItemContainer.setOnClickListener(new View.OnClickListener() { // from class: u30.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.s(yVar, zAreEqual, displayCard, view);
                }
            });
            cardBinding.cardEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: u30.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.t(yVar, displayCard, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(y yVar, boolean z, DisplayCard displayCard, View view) {
            if (z) {
                displayCard = null;
            }
            yVar.selectedCreditCard = displayCard;
            yVar.V();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(y yVar, boolean z, DisplayCard displayCard, View view) {
            if (z) {
                displayCard = null;
            }
            yVar.selectedCreditCard = displayCard;
            yVar.V();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(y yVar, DisplayCard displayCard, View view) {
            yVar.onCardClicked.invoke(displayCard);
        }

        private final void u(final DisplayCard displayCard, np.z cardBinding, Context context) {
            final y yVar = this.this$0;
            cardBinding.walletCardRadioButton.setVisibility(8);
            cardBinding.walletGiftCardCheckBox.setVisibility(0);
            E(cardBinding);
            String strR = displayCard.getDetails().r();
            if (strR != null) {
                cardBinding.cardIssuerName.setText(strR);
            } else {
                cardBinding.cardIssuerName.setText(t30.f0.d(context, "payment_disney_gift_card"));
                Unit unit = Unit.INSTANCE;
            }
            cardBinding.cardHolderName.setVisibility(8);
            ImageView imageView = cardBinding.issuerImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "issuerImageView");
            t30.d0.a(imageView, t30.d.q());
            cardBinding.issuerImageView.setContentDescription(t30.f0.d(context, "payment_disney_gift_card"));
            o(displayCard, cardBinding);
            final boolean zContains = yVar.Q().contains(displayCard);
            cardBinding.cardAddressLine1.setVisibility(0);
            if (zContains) {
                String strI = t30.d.i(displayCard.getAppliedAmount());
                cardBinding.cardAddressLine1.setText(t30.f0.e(context, "payment_applied_points", "$" + strI));
            } else {
                String strI2 = t30.d.i(displayCard.getBalance());
                cardBinding.cardAddressLine1.setText(t30.f0.e(context, "payment_available_points", "$" + strI2));
            }
            cardBinding.walletGiftCardCheckBox.setChecked(zContains);
            cardBinding.walletGiftCardCheckBox.setOnClickListener(new View.OnClickListener() { // from class: u30.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.v(this.a, zContains, displayCard, view);
                }
            });
            cardBinding.walletItemContainer.setOnClickListener(new View.OnClickListener() { // from class: u30.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.w(this.a, zContains, displayCard, view);
                }
            });
            cardBinding.cardEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: u30.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.x(yVar, displayCard, view);
                }
            });
            cardBinding.cardSecondaryInformation.setText(displayCard.getDisplayNumber());
            if (zContains && displayCard.getBalance() == 0.0d) {
                cardBinding.rewardsCardErrorMessage.setVisibility(0);
                cardBinding.cardSecondaryInformation.setTextColor(androidx.core.content.a.getColor(context, pm.b.payment_red_error_message));
                cardBinding.rewardsCardErrorNormalText.setText(t30.f0.d(context, "payment_no_points_on_the_card"));
                cardBinding.rewardsCardErrorBoldText.setText(t30.f0.d(context, "payment_please_remove_or_select_a_new"));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void v(e eVar, boolean z, DisplayCard displayCard, View view) {
            eVar.C(z, displayCard);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void w(e eVar, boolean z, DisplayCard displayCard, View view) {
            eVar.C(z, displayCard);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void x(y yVar, DisplayCard displayCard, View view) {
            yVar.onCardClicked.invoke(displayCard);
        }

        private final void y(final DisplayCard displayCard, np.z cardBinding, Context context) {
            final y yVar = this.this$0;
            cardBinding.walletCardRadioButton.setVisibility(0);
            cardBinding.walletGiftCardCheckBox.setVisibility(8);
            E(cardBinding);
            cardBinding.cardHolderName.setVisibility(8);
            ImageView imageView = cardBinding.issuerImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "issuerImageView");
            t30.d0.a(imageView, t30.d.s());
            cardBinding.issuerImageView.setContentDescription(t30.f0.d(context, "payment_rewards_card"));
            cardBinding.cardIssuerName.setText(t30.f0.d(context, "payment_rewards_card_with_line_break"));
            o(displayCard, cardBinding);
            final boolean zAreEqual = Intrinsics.areEqual(displayCard, yVar.getSelectedRewardsCard());
            cardBinding.cardAddressLine1.setVisibility(0);
            if (zAreEqual) {
                cardBinding.cardAddressLine1.setText(t30.f0.e(context, "payment_applied_points", t30.d.i(displayCard.getAppliedAmount())));
            } else {
                cardBinding.cardAddressLine1.setText(t30.f0.e(context, "payment_available_points", t30.d.i(displayCard.getBalance())));
            }
            cardBinding.walletCardRadioButton.setChecked(zAreEqual);
            cardBinding.walletCardRadioButton.setOnClickListener(new View.OnClickListener() { // from class: u30.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.z(this.a, zAreEqual, displayCard, view);
                }
            });
            cardBinding.walletItemContainer.setOnClickListener(new View.OnClickListener() { // from class: u30.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.A(this.a, zAreEqual, displayCard, view);
                }
            });
            cardBinding.cardEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: u30.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    y.e.B(yVar, displayCard, view);
                }
            });
            TextView textView = cardBinding.cardSecondaryInformation;
            RelativeLayout relativeLayoutB = cardBinding.b();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutB, "getRoot(...)");
            textView.setText(t30.d.n(relativeLayoutB, displayCard));
            if (zAreEqual && displayCard.getBalance() == 0.0d) {
                cardBinding.rewardsCardErrorMessage.setVisibility(0);
                cardBinding.cardSecondaryInformation.setTextColor(androidx.core.content.a.getColor(context, pm.b.payment_red_error_message));
                cardBinding.rewardsCardErrorNormalText.setText(t30.f0.d(context, "payment_no_points_on_the_card"));
                cardBinding.rewardsCardErrorBoldText.setText(t30.f0.d(context, "payment_please_remove_or_select_a_new"));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(e eVar, boolean z, DisplayCard displayCard, View view) {
            eVar.D(z, displayCard);
        }

        public final void C(boolean isCardSelected, DisplayCard displayCard) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            if (!isCardSelected) {
                this.this$0.Y(displayCard);
                return;
            }
            if (!t30.k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
                displayCard.x(displayCard.getAppliedAmount());
            }
            displayCard.t(0.0d);
            this.this$0.Q().remove(displayCard);
            this.this$0.V();
        }

        public final void D(boolean isCardSelected, DisplayCard displayCard) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            if (!isCardSelected) {
                this.this$0.Z(displayCard);
                return;
            }
            if (!t30.k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
                displayCard.x(displayCard.getAppliedAmount());
            }
            displayCard.t(0.0d);
            this.this$0.selectedRewardsCard = null;
            this.this$0.V();
        }

        public final void p(DisplayCard displayCard, Context context) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            Intrinsics.checkNotNullParameter(context, "context");
            g30.b issuer = displayCard.getIssuer();
            int i = issuer == null ? -1 : a.$EnumSwitchMapping$0[issuer.ordinal()];
            if (i == 1) {
                y(displayCard, this.binding, context);
            } else if (i != 2) {
                q(displayCard, this.binding, context);
            } else {
                u(displayCard, this.binding, context);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y(String str, Function1<? super DisplayCard, Unit> function1, Function1<? super Boolean, Unit> function2, Function2<? super DisplayCard, ? super DisplayCard, Unit> function3) {
        Intrinsics.checkNotNullParameter(str, "headerText");
        Intrinsics.checkNotNullParameter(function1, "onCardClicked");
        Intrinsics.checkNotNullParameter(function2, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(function3, "onAddPaymentMethodClickListener");
        this.headerText = str;
        this.onCardClicked = function1;
        this.onSelectionChanged = function2;
        this.onAddPaymentMethodClickListener = function3;
        this.itemList = CollectionsKt.listOf(new d[]{d.c.INSTANCE, d.b.INSTANCE});
        this.walletCardList = CollectionsKt.emptyList();
        this.selectedGiftCards = new ArrayList<>();
    }

    private final boolean T(DisplayCard creditCard) {
        if (creditCard == null) {
            return false;
        }
        t30.e eVar = t30.e.INSTANCE;
        com.disney.wdpro.payments.models.c details = creditCard.getDetails();
        if (!eVar.w0(details != null ? details.q() : null)) {
            return false;
        }
        com.disney.wdpro.payments.models.c details2 = creditCard.getDetails();
        return eVar.o0(details2 != null ? details2.l() : null);
    }

    private final boolean U(DisplayCard rewardsCard) {
        return rewardsCard != null && rewardsCard.getBalance() > 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        DisplayCard displayCard = this.selectedCreditCard;
        DisplayCard displayCard2 = this.selectedRewardsCard;
        this.onSelectionChanged.invoke(Boolean.valueOf((displayCard == null && U(displayCard2)) || (displayCard2 == null && T(displayCard)) || (T(displayCard) && U(displayCard2))));
        notifyDataSetChanged();
    }

    private final void b0() {
        List<? extends d> listEmptyList = this.headerText.length() == 0 ? CollectionsKt.emptyList() : CollectionsKt.listOf(d.c.INSTANCE);
        this.itemList = listEmptyList;
        List<? extends d> list = listEmptyList;
        List listSortedWith = CollectionsKt.sortedWith(this.walletCardList, new t30.i(false, 1, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(new d.Card((DisplayCard) it.next()));
        }
        this.itemList = CollectionsKt.plus(CollectionsKt.plus(list, arrayList), CollectionsKt.listOf(d.b.INSTANCE));
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final DisplayCard getSelectedCreditCard() {
        return this.selectedCreditCard;
    }

    public final ArrayList<DisplayCard> Q() {
        return this.selectedGiftCards;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final DisplayCard getSelectedRewardsCard() {
        return this.selectedRewardsCard;
    }

    public final List<DisplayCard> S() {
        return this.walletCardList;
    }

    public final void W(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        List listListOf = CollectionsKt.listOf(card);
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().o(), card.getDetails().o())) {
                arrayList.add(obj);
            }
        }
        a0(CollectionsKt.plus(listListOf, arrayList));
    }

    public final void X(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.selectedCreditCard = displayCard;
        V();
        b0();
    }

    public final void Y(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        t30.d.b(displayCard, this.selectedGiftCards, false, 4, null);
        V();
        b0();
    }

    public final void Z(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.selectedRewardsCard = displayCard;
        V();
        b0();
    }

    public final void a0(List<DisplayCard> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.walletCardList = list;
        b0();
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        d dVar = this.itemList.get(position);
        if (dVar instanceof d.c) {
            return 0;
        }
        if (dVar instanceof d.Card) {
            return 1;
        }
        if (dVar instanceof d.b) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(RecyclerView.f0 holder, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        d dVar = this.itemList.get(position);
        if (!(dVar instanceof d.Card)) {
            if (dVar instanceof d.b) {
                ((b) holder).g();
                return;
            } else {
                if (!(dVar instanceof d.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((c) holder).f();
                return;
            }
        }
        e eVar = (e) holder;
        DisplayCard displayCard = ((d.Card) dVar).getDisplayCard();
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        eVar.p(displayCard, context);
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        if (viewType == 0) {
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            np.c0 c0VarC = np.c0.c(LayoutInflater.from(context));
            Intrinsics.checkNotNullExpressionValue(c0VarC, "inflate(...)");
            return new c(this, c0VarC);
        }
        if (viewType == 1) {
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            np.z zVarC = np.z.c(LayoutInflater.from(context));
            Intrinsics.checkNotNullExpressionValue(zVarC, "inflate(...)");
            return new e(this, zVarC);
        }
        if (viewType != 2) {
            throw new IllegalStateException("Unknown viewType");
        }
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        np.b0 b0VarC = np.b0.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(b0VarC, "inflate(...)");
        return new b(this, b0VarC);
    }
}
