package q40;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import b40.i;
import b50.z;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import p40.a1;
import s9.C0145e;
import w40.m;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\u00020\u00072\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010 R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006;"}, d2 = {"Lq40/h;", "Lcom/google/android/material/bottomsheet/b;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Ljava/util/ArrayList;", "Lw40/m;", "Lkotlin/collections/ArrayList;", "items", "p2", "(Ljava/util/ArrayList;)V", "Lu50/d;", "clickActions", "Lu50/d;", "getClickActions", "()Lu50/d;", "s2", "(Lu50/d;)V", "clickRecommenderItemActions", "", "itineraryItemsSize", "I", "Lp40/a1;", "loaderFragment", "Lp40/a1;", "Lb50/z;", "binding$delegate", "Ly40/d;", "q2", "()Lb50/z;", "binding", "Lx40/e;", "recommenderThemer", "Lx40/e;", "r2", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class h extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, b.INSTANCE);
    private u50.d clickActions;
    private u50.d clickRecommenderItemActions;
    private int itineraryItemsSize;
    private a1 loaderFragment;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(h.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuSwapExperiencesPopupDialogBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, z> {
        public static final b INSTANCE = new b();

        b() {
            super(1, z.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuSwapExperiencesPopupDialogBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return z.a(view);
        }
    }

    private final z q2() {
        return (z) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        setStyle(0, i.PeekViewDialogTheme);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        u50.d dVar = this.clickRecommenderItemActions;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickRecommenderItemActions");
            dVar = null;
        }
        dVar.G0();
        super/*androidx.fragment.app.l*/.onDismiss(dialog);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        com.google.android.material.bottomsheet.a dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetBehavior bottomSheetBehaviorS = dialog.s();
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorS, "getBehavior(...)");
        bottomSheetBehaviorS.U0(getResources().getDisplayMetrics().heightPixels);
        com.google.android.material.bottomsheet.a dialog2 = getDialog();
        Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        dialog2.w(true);
        new Bundle();
        r2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final void p2(ArrayList<m> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        a1 a1Var = this.loaderFragment;
        if (a1Var != null) {
            a1Var.hideLoading();
        }
        q2().checkAvailabilityContainer.setVisibility(4);
        q2().failureContainer.setVisibility(8);
        q2().swapExperiencesCounter.setVisibility(0);
        this.itineraryItemsSize = items.size();
        MapsKt.mapOf(new Pair[]{TuplesKt.to("text", q2().swapExperiencesHeaderTitle.getText().toString()), TuplesKt.to("count", String.valueOf(this.itineraryItemsSize))});
        TextView textView = q2().swapExperiencesHeaderTitle;
        r2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final x40.e r2() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public final void s2(u50.d dVar) {
        this.clickActions = dVar;
    }
}
