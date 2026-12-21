package Q8;

import K8.Z;
import X8.ShowDialogEvent;
import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import jp.tokyodisneyresort.portalapp.utils.F0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4996l1;
import p311xa.C5733n;
import p311xa.s1;

/* JADX INFO: compiled from: CreditInfoInputView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 52\u00020\u0001:\u00016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0016\u0010\u001f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\rR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\rR\u0016\u0010#\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\rR(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*RF\u00104\u001a&\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000e0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00067"}, d2 = {"LQ8/H;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "V", "()Z", "Z", "Lza/G;", "W", "()V", "X", "c0", "Lsa/a;", "creditStep", "setCreditStep", "(Lsa/a;)V", "Y", "Lt7/l1;", "y", "Lt7/l1;", "binding", "z", "isCompletedCardNumber", "A", "isCompletedCardHolder", "B", "isCompletedExpiryDate", "C", "isCompletedSecurityCode", "Lkotlin/Function0;", "D", "LKa/a;", "getOnClickBackLister", "()LKa/a;", "setOnClickBackLister", "(LKa/a;)V", "onClickBackLister", "Lkotlin/Function5;", "", "E", "LKa/s;", "getOnClickRegisterListener", "()LKa/s;", "setOnClickRegisterListener", "(LKa/s;)V", "onClickRegisterListener", "F", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H extends ConstraintLayout {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Pa.e f10164G = new Pa.e(14, 16);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Pa.e f10165H = new Pa.e(2, 45);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Pa.e f10166I = new Pa.e(3, 4);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Ua.p f10167J = new Ua.p("[0-9]{2}");

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private boolean isCompletedCardHolder;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean isCompletedExpiryDate;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean isCompletedSecurityCode;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onClickBackLister;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private Ka.s<? super p246sa.a, ? super String, ? super String, ? super String, ? super String, p337za.G> onClickRegisterListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4996l1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean isCompletedCardNumber;

    /* JADX INFO: compiled from: CreditInfoInputView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Q8/H$a", "Ljp/tokyodisneyresort/portalapp/utils/F0;", "", "s", "", "start", "before", "count", "Lza/G;", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends F0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OlcEditTextView f10176b;

        a(Context context, OlcEditTextView olcEditTextView) {
            this.f10175a = context;
            this.f10176b = olcEditTextView;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
            CharSequence charSequenceSubSequence;
            C4448t.f(s10, "s");
            if (H.f10167J.i(s10)) {
                if (before == 0) {
                    charSequenceSubSequence = this.f10175a.getString(R$string.label_expiry_date_format, s10.toString());
                    C4448t.c(charSequenceSubSequence);
                } else {
                    charSequenceSubSequence = s10.subSequence(0, s10.length() - 1);
                }
                this.f10176b.setText(charSequenceSubSequence);
                this.f10176b.y();
            }
        }
    }

    /* JADX INFO: compiled from: CreditInfoInputView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10177a;

        static {
            int[] iArr = new int[p246sa.a.values().length];
            try {
                iArr[p246sa.a.CREDIT_ADD_STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f10177a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ H f10179b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f10180a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f10181b;

            public a(View view, d dVar) {
                this.f10180a = view;
                this.f10181b = dVar;
            }

            public final void a(Long l10) {
                this.f10180a.setOnClickListener(this.f10181b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public d(View view, H h10) {
            this.f10178a = view;
            this.f10179b = h10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f10178a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f10178a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f10178a, this)));
            if (this.f10179b.V()) {
                this.f10179b.getOnClickRegisterListener().invoke(p246sa.a.CREDIT_ADD_STEP, this.f10179b.binding.f53660y.getText(), this.f10179b.binding.f53658w.getText(), this.f10179b.binding.f53652B.getText(), this.f10179b.binding.f53655E.getText());
            } else {
                this.f10179b.c0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ H f10183b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f10184a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f10185b;

            public a(View view, e eVar) {
                this.f10184a = view;
                this.f10185b = eVar;
            }

            public final void a(Long l10) {
                this.f10184a.setOnClickListener(this.f10185b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public e(View view, H h10) {
            this.f10182a = view;
            this.f10183b = h10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f10182a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f10182a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f10182a, this)));
            if (this.f10183b.V()) {
                this.f10183b.getOnClickRegisterListener().invoke(p246sa.a.CREDIT_EDIT_STEP, this.f10183b.binding.f53660y.getText(), this.f10183b.binding.f53658w.getText(), this.f10183b.binding.f53652B.getText(), this.f10183b.binding.f53655E.getText());
            } else {
                this.f10183b.c0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f10187b;

        public f(Context context) {
            this.f10187b = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            H.this.getOnClickBackLister().invoke();
            H.this.Y();
            Context context = this.f10187b;
            IBinder windowToken = H.this.getWindowToken();
            C4448t.e(windowToken, "getWindowToken(...)");
            C5733n.u(context, windowToken);
        }
    }

    public /* synthetic */ H(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static p337za.G I(H h10, ClearEditTextView clearEditTextView, EditText editText) {
        C4448t.f(editText, "editText");
        Pa.e eVar = f10165H;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int length = clearEditTextView.getText().length();
        boolean z10 = false;
        if (first <= length && length <= last) {
            z10 = true;
        }
        h10.isCompletedCardHolder = z10;
        h10.binding.f53654D.setEnabled(h10.Z());
        TextView cardHolderTitleText = h10.binding.f53659x;
        C4448t.e(cardHolderTitleText, "cardHolderTitleText");
        clearEditTextView.b0(cardHolderTitleText, editText);
        return p337za.G.f62060a;
    }

    public static p337za.G K(H h10, OlcEditTextView olcEditTextView, EditText editText) {
        C4448t.f(editText, "editText");
        Pa.e eVar = f10166I;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int length = olcEditTextView.getText().length();
        boolean z10 = false;
        if (first <= length && length <= last) {
            z10 = true;
        }
        h10.isCompletedSecurityCode = z10;
        h10.binding.f53654D.setEnabled(h10.Z());
        TextView securityCodeTitleText = h10.binding.f53656F;
        C4448t.e(securityCodeTitleText, "securityCodeTitleText");
        olcEditTextView.z(securityCodeTitleText, editText);
        return p337za.G.f62060a;
    }

    public static p337za.G N(H h10, ClearEditTextView clearEditTextView, EditText editText) {
        C4448t.f(editText, "editText");
        Pa.e eVar = f10164G;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int length = clearEditTextView.getText().length();
        boolean z10 = false;
        if (first <= length && length <= last) {
            z10 = true;
        }
        h10.isCompletedCardNumber = z10;
        h10.binding.f53654D.setEnabled(h10.Z());
        TextView cardNumberTitleText = h10.binding.f53661z;
        C4448t.e(cardNumberTitleText, "cardNumberTitleText");
        clearEditTextView.b0(cardNumberTitleText, editText);
        return p337za.G.f62060a;
    }

    public static p337za.G O(H h10, OlcEditTextView olcEditTextView, EditText editText) {
        C4448t.f(editText, "editText");
        h10.isCompletedExpiryDate = olcEditTextView.getText().length() == 5;
        h10.binding.f53654D.setEnabled(h10.Z());
        TextView expiryDateTitleText = h10.binding.f53653C;
        C4448t.e(expiryDateTitleText, "expiryDateTitleText");
        olcEditTextView.z(expiryDateTitleText, editText);
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(Context context, H h10, View view, MotionEvent motionEvent) {
        IBinder windowToken = view.getWindowToken();
        C4448t.e(windowToken, "getWindowToken(...)");
        C5733n.u(context, windowToken);
        h10.X();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean V() {
        return this.isCompletedCardNumber && this.isCompletedCardHolder && this.isCompletedExpiryDate && this.isCompletedSecurityCode;
    }

    private final void W() {
        this.binding.f53660y.setText("");
        this.binding.f53658w.setText("");
        this.binding.f53652B.setText((CharSequence) "");
        this.binding.f53655E.setText((CharSequence) "");
    }

    private final boolean X() {
        return this.binding.f53651A.requestFocus();
    }

    private final boolean Z() {
        return this.binding.f53660y.getText().length() > 0 && this.binding.f53658w.getText().length() > 0 && this.binding.f53652B.getText().length() > 0 && this.binding.f53655E.getText().length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G a0() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G b0(p246sa.a aVar, String str, String str2, String str3, String str4) {
        C4448t.f(aVar, "<unused var>");
        C4448t.f(str, "<unused var>");
        C4448t.f(str2, "<unused var>");
        C4448t.f(str3, "<unused var>");
        C4448t.f(str4, "<unused var>");
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0() {
        W8.a.f12775a.b(new ShowDialogEvent(Z.INSTANCE.b(new Ka.l() { // from class: Q8.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.d0(this.f10162a, (Z.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G d0(H h10, Z.a build) {
        String string;
        C4448t.f(build, "$this$build");
        build.c(true);
        if (!h10.isCompletedCardNumber) {
            string = h10.getContext().getString(R$string.label_credit_invalid_card_number_message);
            C4448t.c(string);
        } else if (!h10.isCompletedCardHolder) {
            string = h10.getContext().getString(R$string.label_credit_invalid_card_holder_message);
            C4448t.c(string);
        } else if (h10.isCompletedExpiryDate) {
            string = h10.getContext().getString(R$string.label_credit_invalid_security_code_message);
            C4448t.c(string);
        } else {
            string = h10.getContext().getString(R$string.label_veritrans_invalid_card_expire);
            C4448t.c(string);
        }
        build.i(string);
        return p337za.G.f62060a;
    }

    public final void Y() {
        W();
        X();
    }

    public final Ka.a<p337za.G> getOnClickBackLister() {
        return this.onClickBackLister;
    }

    public final Ka.s<p246sa.a, String, String, String, String, p337za.G> getOnClickRegisterListener() {
        return this.onClickRegisterListener;
    }

    public final void setCreditStep(p246sa.a creditStep) {
        C4448t.f(creditStep, "creditStep");
        if (c.f10177a[creditStep.ordinal()] == 1) {
            this.binding.f53657G.setTitle(getContext().getString(R$string.label_credit_register_title));
            Button registerButton = this.binding.f53654D;
            C4448t.e(registerButton, "registerButton");
            registerButton.setOnClickListener(new d(registerButton, this));
            return;
        }
        this.binding.f53657G.setTitle(getContext().getString(R$string.label_credit_edit_title));
        Button registerButton2 = this.binding.f53654D;
        C4448t.e(registerButton2, "registerButton");
        registerButton2.setOnClickListener(new e(registerButton2, this));
    }

    public final void setOnClickBackLister(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onClickBackLister = aVar;
    }

    public final void setOnClickRegisterListener(Ka.s<? super p246sa.a, ? super String, ? super String, ? super String, ? super String, p337za.G> sVar) {
        C4448t.f(sVar, "<set-?>");
        this.onClickRegisterListener = sVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClickBackLister = new Ka.a() { // from class: Q8.z
            @Override // Ka.a
            public final Object invoke() {
                return H.a0();
            }
        };
        this.onClickRegisterListener = new Ka.s() { // from class: Q8.A
            @Override // Ka.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return H.b0((p246sa.a) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
            }
        };
        AbstractC4996l1 abstractC4996l1 = (AbstractC4996l1) androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_credit_info_input_screen, this, true);
        this.binding = abstractC4996l1;
        OlcToolbar toolbar = abstractC4996l1.f53657G;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f(context));
        abstractC4996l1.f53651A.setOnTouchListener(new View.OnTouchListener() { // from class: Q8.B
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return H.P(context, this, view, motionEvent);
            }
        });
        final ClearEditTextView clearEditTextView = abstractC4996l1.f53660y;
        clearEditTextView.setEditTextStateChanged(new Ka.l() { // from class: Q8.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.N(this.f10154a, clearEditTextView, (EditText) obj);
            }
        });
        final ClearEditTextView clearEditTextView2 = abstractC4996l1.f53658w;
        clearEditTextView2.setEditTextStateChanged(new Ka.l() { // from class: Q8.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.I(this.f10156a, clearEditTextView2, (EditText) obj);
            }
        });
        final OlcEditTextView olcEditTextView = abstractC4996l1.f53652B;
        olcEditTextView.setEditTextStateChanged(new Ka.l() { // from class: Q8.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.O(this.f10158a, olcEditTextView, (EditText) obj);
            }
        });
        olcEditTextView.addTextChangedListener(new a(context, olcEditTextView));
        final OlcEditTextView olcEditTextView2 = abstractC4996l1.f53655E;
        olcEditTextView2.setEditTextStateChanged(new Ka.l() { // from class: Q8.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.K(this.f10160a, olcEditTextView2, (EditText) obj);
            }
        });
    }
}
