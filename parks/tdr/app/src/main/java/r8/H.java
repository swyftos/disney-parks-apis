package R8;

import L8.Y;
import U7.C1936n;
import U7.q1;
import Y8.ShowDialogEvent;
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
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.utils.D0;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.n1;

/* JADX INFO: compiled from: CreditInfoInputView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u00017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001dR(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+RF\u00105\u001a&\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u000e0-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00068"}, d2 = {"LR8/H;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "T", "()Z", "X", "Lza/G;", "U", "()V", "V", "a0", "Lta/a;", "creditStep", "setCreditStep", "(Lta/a;)V", "W", "Lx7/n1;", "y", "Lx7/n1;", "binding", "z", "Z", "isCompletedCardNumber", "A", "isCompletedCardHolder", "B", "isCompletedExpiryDate", "C", "isCompletedSecurityCode", "Lkotlin/Function0;", "D", "LKa/a;", "getOnClickBackLister", "()LKa/a;", "setOnClickBackLister", "(LKa/a;)V", "onClickBackLister", "Lkotlin/Function5;", "", "E", "LKa/s;", "getOnClickRegisterListener", "()LKa/s;", "setOnClickRegisterListener", "(LKa/s;)V", "onClickRegisterListener", "F", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class H extends ConstraintLayout {
    private static final Pa.e G = new Pa.e(14, 16);
    private static final Pa.e H = new Pa.e(2, 45);
    private static final Pa.e I = new Pa.e(3, 4);
    private static final Ua.p J = new Ua.p("[0-9]{2}");

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean isCompletedCardHolder;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isCompletedExpiryDate;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isCompletedSecurityCode;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Ka.a<p079za.G> onClickBackLister;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private Ka.s<? super p058ta.a, ? super String, ? super String, ? super String, ? super String, p079za.G> onClickRegisterListener;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final n1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean isCompletedCardNumber;

    /* JADX INFO: compiled from: CreditInfoInputView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"R8/H$a", "Ljp/tokyodisneyresort/portalapp/utils/D0;", "", "s", "", "start", "before", "count", "Lza/G;", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends D0 {
        final /* synthetic */ Context a;
        final /* synthetic */ OlcEditTextView b;

        a(Context context, OlcEditTextView olcEditTextView) {
            this.a = context;
            this.b = olcEditTextView;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            CharSequence charSequenceSubSequence;
            C1346t.f(s, "s");
            if (H.J.i(s)) {
                if (before == 0) {
                    charSequenceSubSequence = this.a.getString(R.string.label_expiry_date_format, s.toString());
                    C1346t.c(charSequenceSubSequence);
                } else {
                    charSequenceSubSequence = s.subSequence(0, s.length() - 1);
                }
                this.b.setText(charSequenceSubSequence);
                this.b.y();
            }
        }
    }

    /* JADX INFO: compiled from: CreditInfoInputView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.a.values().length];
            try {
                iArr[p058ta.a.CREDIT_ADD_STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ H b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ d b;

            public a(View view, d dVar) {
                this.a = view;
                this.b = dVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public d(View view, H h) {
            this.a = view;
            this.b = h;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b.T()) {
                this.b.getOnClickRegisterListener().invoke(p058ta.a.CREDIT_ADD_STEP, this.b.binding.y.getText(), this.b.binding.w.getText(), this.b.binding.B.getText(), this.b.binding.E.getText());
            } else {
                this.b.a0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ H b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ e b;

            public a(View view, e eVar) {
                this.a = view;
                this.b = eVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public e(View view, H h) {
            this.a = view;
            this.b = h;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            if (this.b.T()) {
                this.b.getOnClickRegisterListener().invoke(p058ta.a.CREDIT_EDIT_STEP, this.b.binding.y.getText(), this.b.binding.w.getText(), this.b.binding.B.getText(), this.b.binding.E.getText());
            } else {
                this.b.a0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ Context b;

        public f(Context context) {
            this.b = context;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            H.this.getOnClickBackLister().invoke();
            H.this.W();
            Context context = this.b;
            IBinder windowToken = H.this.getWindowToken();
            C1346t.e(windowToken, "getWindowToken(...)");
            C1936n.v(context, windowToken);
        }
    }

    public /* synthetic */ H(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static p079za.G H(H h, ClearEditTextView clearEditTextView, EditText editText) {
        C1346t.f(editText, "editText");
        Pa.e eVar = H;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int length = clearEditTextView.getText().length();
        boolean z = false;
        if (first <= length && length <= last) {
            z = true;
        }
        h.isCompletedCardHolder = z;
        h.binding.D.setEnabled(h.X());
        TextView cardHolderTitleText = h.binding.x;
        C1346t.e(cardHolderTitleText, "cardHolderTitleText");
        clearEditTextView.Z(cardHolderTitleText, editText);
        return p079za.G.a;
    }

    public static p079za.G J(H h, OlcEditTextView olcEditTextView, EditText editText) {
        C1346t.f(editText, "editText");
        Pa.e eVar = I;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int length = olcEditTextView.getText().length();
        boolean z = false;
        if (first <= length && length <= last) {
            z = true;
        }
        h.isCompletedSecurityCode = z;
        h.binding.D.setEnabled(h.X());
        TextView securityCodeTitleText = h.binding.F;
        C1346t.e(securityCodeTitleText, "securityCodeTitleText");
        olcEditTextView.z(securityCodeTitleText, editText);
        return p079za.G.a;
    }

    public static p079za.G M(H h, ClearEditTextView clearEditTextView, EditText editText) {
        C1346t.f(editText, "editText");
        Pa.e eVar = G;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        int length = clearEditTextView.getText().length();
        boolean z = false;
        if (first <= length && length <= last) {
            z = true;
        }
        h.isCompletedCardNumber = z;
        h.binding.D.setEnabled(h.X());
        TextView cardNumberTitleText = h.binding.z;
        C1346t.e(cardNumberTitleText, "cardNumberTitleText");
        clearEditTextView.Z(cardNumberTitleText, editText);
        return p079za.G.a;
    }

    public static p079za.G N(H h, OlcEditTextView olcEditTextView, EditText editText) {
        C1346t.f(editText, "editText");
        h.isCompletedExpiryDate = olcEditTextView.getText().length() == 5;
        h.binding.D.setEnabled(h.X());
        TextView expiryDateTitleText = h.binding.C;
        C1346t.e(expiryDateTitleText, "expiryDateTitleText");
        olcEditTextView.z(expiryDateTitleText, editText);
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(Context context, H h, View view, MotionEvent motionEvent) {
        IBinder windowToken = view.getWindowToken();
        C1346t.e(windowToken, "getWindowToken(...)");
        C1936n.v(context, windowToken);
        h.V();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T() {
        return this.isCompletedCardNumber && this.isCompletedCardHolder && this.isCompletedExpiryDate && this.isCompletedSecurityCode;
    }

    private final void U() {
        this.binding.y.setText("");
        this.binding.w.setText("");
        this.binding.B.setText("");
        this.binding.E.setText("");
    }

    private final boolean V() {
        return this.binding.A.requestFocus();
    }

    private final boolean X() {
        return this.binding.y.getText().length() > 0 && this.binding.w.getText().length() > 0 && this.binding.B.getText().length() > 0 && this.binding.E.getText().length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Y() {
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G Z(p058ta.a aVar, String str, String str2, String str3, String str4) {
        C1346t.f(aVar, "<unused var>");
        C1346t.f(str, "<unused var>");
        C1346t.f(str2, "<unused var>");
        C1346t.f(str3, "<unused var>");
        C1346t.f(str4, "<unused var>");
        return p079za.G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0() {
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new Ka.l() { // from class: R8.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.b0(this.a, (Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p079za.G b0(H h, Y.a build) {
        String string;
        C1346t.f(build, "$this$build");
        build.c(true);
        if (!h.isCompletedCardNumber) {
            string = h.getContext().getString(R.string.label_credit_invalid_card_number_message);
            C1346t.c(string);
        } else if (!h.isCompletedCardHolder) {
            string = h.getContext().getString(R.string.label_credit_invalid_card_holder_message);
            C1346t.c(string);
        } else if (h.isCompletedExpiryDate) {
            string = h.getContext().getString(R.string.label_credit_invalid_security_code_message);
            C1346t.c(string);
        } else {
            string = h.getContext().getString(R.string.label_veritrans_invalid_card_expire);
            C1346t.c(string);
        }
        build.i(string);
        return p079za.G.a;
    }

    public final void W() {
        U();
        V();
    }

    public final Ka.a<p079za.G> getOnClickBackLister() {
        return this.onClickBackLister;
    }

    public final Ka.s<p058ta.a, String, String, String, String, p079za.G> getOnClickRegisterListener() {
        return this.onClickRegisterListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCreditStep(p058ta.a creditStep) {
        C1346t.f(creditStep, "creditStep");
        if (c.a[creditStep.ordinal()] == 1) {
            this.binding.G.setTitle(getContext().getString(R.string.label_credit_register_title));
            Button registerButton = this.binding.D;
            C1346t.e(registerButton, "registerButton");
            registerButton.setOnClickListener(new d(registerButton, this));
            return;
        }
        this.binding.G.setTitle(getContext().getString(R.string.label_credit_edit_title));
        Button registerButton2 = this.binding.D;
        C1346t.e(registerButton2, "registerButton");
        registerButton2.setOnClickListener(new e(registerButton2, this));
    }

    public final void setOnClickBackLister(Ka.a<p079za.G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickBackLister = aVar;
    }

    public final void setOnClickRegisterListener(Ka.s<? super p058ta.a, ? super String, ? super String, ? super String, ? super String, p079za.G> sVar) {
        C1346t.f(sVar, "<set-?>");
        this.onClickRegisterListener = sVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.widget.TextView, jp.tokyodisneyresort.portalapp.ui.common.OlcEditTextView] */
    public H(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onClickBackLister = new Ka.a() { // from class: R8.z
            @Override // Ka.a
            public final Object invoke() {
                return H.Y();
            }
        };
        this.onClickRegisterListener = new Ka.s() { // from class: R8.A
            @Override // Ka.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return H.Z((p058ta.a) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
            }
        };
        n1 n1VarE = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_credit_info_input_screen, this, true);
        this.binding = n1VarE;
        OlcToolbar toolbar = n1VarE.G;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f(context));
        n1VarE.A.setOnTouchListener(new View.OnTouchListener() { // from class: R8.B
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return H.O(context, this, view, motionEvent);
            }
        });
        final ClearEditTextView clearEditTextView = n1VarE.y;
        clearEditTextView.setEditTextStateChanged(new Ka.l() { // from class: R8.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.M(this.a, clearEditTextView, (EditText) obj);
            }
        });
        final ClearEditTextView clearEditTextView2 = n1VarE.w;
        clearEditTextView2.setEditTextStateChanged(new Ka.l() { // from class: R8.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.H(this.a, clearEditTextView2, (EditText) obj);
            }
        });
        final ?? r4 = n1VarE.B;
        r4.setEditTextStateChanged(new Ka.l() { // from class: R8.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.N(this.a, r4, (EditText) obj);
            }
        });
        r4.addTextChangedListener(new a(context, r4));
        final OlcEditTextView olcEditTextView = n1VarE.E;
        olcEditTextView.setEditTextStateChanged(new Ka.l() { // from class: R8.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.J(this.a, olcEditTextView, (EditText) obj);
            }
        });
    }
}
