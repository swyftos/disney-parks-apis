package p40;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lp40/a1;", "Li40/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "", "color", "D2", "(I)V", "", "message", "", "onWhiteBackground", "E2", "(Ljava/lang/String;Z)V", "hideLoading", "C2", "()Z", "loadingMessage", "Ljava/lang/String;", "showWhiteBackground", "Z", "textColor", "Ljava/lang/Integer;", "Lb50/a0;", "binding$delegate", "Ly40/d;", "B2", "()Lb50/a0;", "binding", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a1 extends i40.b {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private String loadingMessage;
    private boolean showWhiteBackground;
    private Integer textColor;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(a1.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/LottieLoaderFragmentBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.a0> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.a0.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/LottieLoaderFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.a0 invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.a0.a(view);
        }
    }

    private final b50.a0 B2() {
        return (b50.a0) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(a1 a1Var) {
        if (a1Var.isVisible()) {
            s9.h.Companion companion = s9.h.INSTANCE;
            TextView textView = a1Var.B2().loaderText;
            Intrinsics.checkNotNullExpressionValue(textView, "loaderText");
            companion.a(textView);
        }
    }

    public final boolean C2() {
        return getView() != null && B2().loader.getVisibility() == 0;
    }

    public final void D2(int color) {
        B2().loaderText.setTextColor(color);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void E2(String message, boolean onWhiteBackground) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(message, "message");
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        B2().loaderText.setVisibility(0);
        B2().loaderText.setText(message);
        if (onWhiteBackground) {
            B2().loaderText.setTextColor(getResources().getColor(b40.b.hyperion_slate_900, null));
        }
        B2().loader.setVisibility(0);
        B2().loader.B();
        v80.b.u(B2().loaderText, message);
        B2().loaderText.post(new Runnable() { // from class: p40.z0
            @Override // java.lang.Runnable
            public final void run() {
                a1.F2(this.a);
            }
        });
    }

    public final void hideLoading() {
        B2().loader.stop();
        B2().loaderText.setVisibility(8);
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        B2().loader.setVisibility(8);
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.loadingMessage = arguments.getString("loadingMessage", "");
            this.showWhiteBackground = arguments.getBoolean("showWhiteBackground", true);
            this.textColor = Integer.valueOf(arguments.getInt("textColor", -1));
        }
        return inflater.inflate(b40.h.lottie_loader_fragment, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        B2().loader.q(new VistaRadialLoaderModel("genie_loader.json", new VistaRadialLoaderTextModel("", "", null, 4, null), r80.h.MEDIUM, r80.f.STACKED, r80.d.LOTTIE, null, null, 96, null), new LoaderReportModel("RecommenderStackLoader", Reflection.getOrCreateKotlinClass(a1.class).getSimpleName(), qm.r.c.MA, qm.r.b.FULL, MapsKt.emptyMap()));
        hideLoading();
        String str = this.loadingMessage;
        if (str != null && str.length() > 0) {
            E2(str, this.showWhiteBackground);
        }
        Integer num = this.textColor;
        if (num != null && (iIntValue = num.intValue()) != -1) {
            D2(iIntValue);
        }
        v80.b.r(B2().loaderText, this.loadingMessage);
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
