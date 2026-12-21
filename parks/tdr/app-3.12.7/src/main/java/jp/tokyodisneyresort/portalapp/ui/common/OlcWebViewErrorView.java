package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import Tb.c;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.T1;
import p311xa.R0;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: OlcWebViewErrorView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/OlcWebViewErrorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lt7/T1;", "y", "Lt7/T1;", "binding", "value", "z", "I", "getErrorMessageRes", "()I", "setErrorMessageRes", "(I)V", "errorMessageRes", "Lkotlin/Function0;", "Lza/G;", "A", "LKa/a;", "getRetryClickListener", "()LKa/a;", "setRetryClickListener", "(LKa/a;)V", "retryClickListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OlcWebViewErrorView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> retryClickListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final T1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int errorMessageRes;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OlcWebViewErrorView f43336b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0356a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43337a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f43338b;

            public C0356a(View view, a aVar) {
                this.f43337a = view;
                this.f43338b = aVar;
            }

            public final void a(Long l10) {
                this.f43337a.setOnClickListener(this.f43338b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, OlcWebViewErrorView olcWebViewErrorView) {
            this.f43335a = view;
            this.f43336b = olcWebViewErrorView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43335a.setOnClickListener(null);
            c.y(s1.o(this.f43335a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0356a(this.f43335a, this)));
            this.f43336b.getRetryClickListener().invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OlcWebViewErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I() {
        return G.f62060a;
    }

    public final int getErrorMessageRes() {
        return this.errorMessageRes;
    }

    public final Ka.a<G> getRetryClickListener() {
        return this.retryClickListener;
    }

    public final void setErrorMessageRes(int i10) {
        this.errorMessageRes = i10;
        this.binding.f52841x.setText(getContext().getString(i10));
    }

    public final void setRetryClickListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.retryClickListener = aVar;
    }

    public /* synthetic */ OlcWebViewErrorView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OlcWebViewErrorView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.retryClickListener = new Ka.a() { // from class: K8.d0
            @Override // Ka.a
            public final Object invoke() {
                return OlcWebViewErrorView.I();
            }
        };
        T1 t10 = (T1) f.e(LayoutInflater.from(context), R$layout.custom_olc_web_view_error, this, true);
        this.binding = t10;
        Button buttonRetry = t10.f52840w;
        C4448t.e(buttonRetry, "buttonRetry");
        buttonRetry.setOnClickListener(new a(buttonRetry, this));
        setBackgroundColor(R0.a(R$color.f37733w1, context));
    }
}
