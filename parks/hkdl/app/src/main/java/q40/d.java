package q40;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.m0;
import b40.i;
import com.disney.wdpro.commons.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R6\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0006\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006:"}, d2 = {"Lq40/d;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroidx/fragment/app/m0;", "transaction", "", "(Landroidx/fragment/app/m0;Ljava/lang/String;)I", "showNow", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function2;", "", "showingReporter", "Lkotlin/jvm/functions/Function2;", "getShowingReporter", "()Lkotlin/jvm/functions/Function2;", "setShowingReporter", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lx40/e;", "themer", "Lx40/e;", "r2", "()Lx40/e;", "setThemer", "(Lx40/e;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewModalFragment.kt\ncom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewModalFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public class d extends com.google.android.material.bottomsheet.b {
    private Function2<? super d, ? super Boolean, Unit> showingReporter;

    @Inject
    public x time;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t2(d dVar) {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        Dialog dialog = dVar.getDialog();
        View viewFindViewById = (dialog == null || (window2 = dialog.getWindow()) == null || (decorView2 = window2.getDecorView()) == null) ? null : decorView2.findViewById(z90.g.f);
        if (viewFindViewById != null) {
            viewFindViewById.setAccessibilityTraversalBefore(z90.g.V);
        }
        Dialog dialog2 = dVar.getDialog();
        View viewFindViewById2 = (dialog2 == null || (window = dialog2.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewById(z90.g.V);
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.setImportantForAccessibility(1);
        viewFindViewById2.setAccessibilityTraversalAfter(z90.g.f);
        dVar.r2();
        x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
        dVar.r2();
        x40.d dVar3 = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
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
        super/*androidx.fragment.app.l*/.onDismiss(dialog);
        Function2<? super d, ? super Boolean, Unit> function2 = this.showingReporter;
        if (function2 != null) {
            function2.invoke(this, Boolean.FALSE);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setTitle(" ");
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: q40.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.s2(view2);
            }
        });
        View view2 = getView();
        if (view2 != null) {
            view2.post(new Runnable() { // from class: q40.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.t2(this.a);
                }
            });
        }
    }

    public final x40.e r2() {
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super/*androidx.fragment.app.l*/.show(manager, tag);
        Function2<? super d, ? super Boolean, Unit> function2 = this.showingReporter;
        if (function2 != null) {
            function2.invoke(this, Boolean.TRUE);
        }
    }

    public void showNow(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super/*androidx.fragment.app.l*/.showNow(manager, tag);
        Function2<? super d, ? super Boolean, Unit> function2 = this.showingReporter;
        if (function2 != null) {
            function2.invoke(this, Boolean.TRUE);
        }
    }

    public int show(m0 transaction, String tag) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Function2<? super d, ? super Boolean, Unit> function2 = this.showingReporter;
        if (function2 != null) {
            function2.invoke(this, Boolean.TRUE);
        }
        return super/*androidx.fragment.app.l*/.show(transaction, tag);
    }
}
