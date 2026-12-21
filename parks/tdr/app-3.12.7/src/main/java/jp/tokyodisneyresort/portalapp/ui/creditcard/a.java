package jp.tokyodisneyresort.portalapp.ui.creditcard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5735o;
import p337za.k;

/* JADX INFO: compiled from: CreditInfoConfirmView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001>B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u001cR\u001b\u0010#\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u001cR\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010'R\u001b\u0010+\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0015\u001a\u0004\b*\u0010'R\u001b\u0010.\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010'R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0015\u001a\u0004\b5\u00102R$\u0010=\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006?"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/a;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "creditCardResponse", "Lza/G;", "setCardInfo", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "", "existsCard", "H", "(Z)V", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "y", "Lza/k;", "getToolbar", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcToolbar;", "toolbar", "Landroid/widget/TextView;", "z", "getCardNumberText", "()Landroid/widget/TextView;", "cardNumberText", "A", "getCardHolderText", "cardHolderText", "B", "getCardExpiryDateText", "cardExpiryDateText", "Landroid/widget/Button;", "C", "getCardAddButton", "()Landroid/widget/Button;", "cardAddButton", "D", "getCardEditButton", "cardEditButton", "E", "getDeleteCardButton", "deleteCardButton", "Landroidx/constraintlayout/widget/Group;", "F", "getNoCardViewGroup", "()Landroidx/constraintlayout/widget/Group;", "noCardViewGroup", "G", "getExistCardViewGroup", "existCardViewGroup", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "getOnClickConfirmListener", "()Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "setOnClickConfirmListener", "(Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;)V", "onClickConfirmListener", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final k cardHolderText;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final k cardExpiryDateText;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final k cardAddButton;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final k cardEditButton;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final k deleteCardButton;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k noCardViewGroup;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k existCardViewGroup;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0366a onClickConfirmListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final k toolbar;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final k cardNumberText;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.creditcard.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CreditInfoConfirmView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "", "Lza/G;", "x0", "()V", "c0", "P0", "H0", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InterfaceC0366a {
        void H0();

        void P0();

        void c0();

        void x0();
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0366a onClickConfirmListener = a.this.getOnClickConfirmListener();
            if (onClickConfirmListener != null) {
                onClickConfirmListener.x0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0366a onClickConfirmListener = a.this.getOnClickConfirmListener();
            if (onClickConfirmListener != null) {
                onClickConfirmListener.c0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0366a onClickConfirmListener = a.this.getOnClickConfirmListener();
            if (onClickConfirmListener != null) {
                onClickConfirmListener.P0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0366a onClickConfirmListener = a.this.getOnClickConfirmListener();
            if (onClickConfirmListener != null) {
                onClickConfirmListener.H0();
            }
        }
    }

    public /* synthetic */ a(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final Button getCardAddButton() {
        return (Button) this.cardAddButton.getValue();
    }

    private final Button getCardEditButton() {
        return (Button) this.cardEditButton.getValue();
    }

    private final TextView getCardExpiryDateText() {
        return (TextView) this.cardExpiryDateText.getValue();
    }

    private final TextView getCardHolderText() {
        return (TextView) this.cardHolderText.getValue();
    }

    private final TextView getCardNumberText() {
        return (TextView) this.cardNumberText.getValue();
    }

    private final Button getDeleteCardButton() {
        return (Button) this.deleteCardButton.getValue();
    }

    private final Group getExistCardViewGroup() {
        return (Group) this.existCardViewGroup.getValue();
    }

    private final Group getNoCardViewGroup() {
        return (Group) this.noCardViewGroup.getValue();
    }

    private final OlcToolbar getToolbar() {
        return (OlcToolbar) this.toolbar.getValue();
    }

    public final void H(boolean existsCard) {
        getExistCardViewGroup().setVisibility(existsCard ? 0 : 8);
        getNoCardViewGroup().setVisibility(existsCard ? 8 : 0);
    }

    public final InterfaceC0366a getOnClickConfirmListener() {
        return this.onClickConfirmListener;
    }

    public final void setCardInfo(CreditCardResponse creditCardResponse) {
        String string;
        getCardNumberText().setText(creditCardResponse != null ? creditCardResponse.Gn() : null);
        boolean zB = creditCardResponse != null ? C5735o.b(creditCardResponse) : false;
        TextView cardHolderText = getCardHolderText();
        if (zB) {
            string = creditCardResponse != null ? creditCardResponse.Hn() : null;
        } else {
            string = getContext().getString(R$string.label_no_card_holder);
        }
        cardHolderText.setText(string);
        getCardExpiryDateText().setText(creditCardResponse != null ? creditCardResponse.Fn() : null);
    }

    public final void setOnClickConfirmListener(InterfaceC0366a interfaceC0366a) {
        this.onClickConfirmListener = interfaceC0366a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.toolbar = C4382l.e(this, R$id.toolbar);
        this.cardNumberText = C4382l.e(this, R$id.card_number_text);
        this.cardHolderText = C4382l.e(this, R$id.card_holder_text);
        this.cardExpiryDateText = C4382l.e(this, R$id.card_expiry_date_text);
        this.cardAddButton = C4382l.e(this, R$id.card_add_button);
        this.cardEditButton = C4382l.e(this, R$id.card_edit_button);
        this.deleteCardButton = C4382l.e(this, R$id.delete_card_button);
        this.noCardViewGroup = C4382l.e(this, R$id.no_card_view_group);
        this.existCardViewGroup = C4382l.e(this, R$id.exist_card_view_group);
        View.inflate(context, R$layout.custom_credit_info_confirm_screen, this);
        getToolbar().setNavigationOnClickListener(new e());
        getCardAddButton().setOnClickListener(new b());
        getCardEditButton().setOnClickListener(new c());
        getDeleteCardButton().setOnClickListener(new d());
    }
}
