package com.disney.hkdlcore.views.bases;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.n0;
import androidx.navigation.o1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.databinding.CoreLoadingBinding;
import com.disney.hkdlcore.databinding.CoreNavHostBinding;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlcore/views/bases/BaseNavHostActivity;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseActivity;", "Lcom/disney/hkdlcore/databinding/CoreNavHostBinding;", "<init>", "()V", "Landroidx/navigation/o1;", "Landroid/os/Bundle;", "customNavigation", "(Landroidx/navigation/o1;)Landroid/os/Bundle;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/hkdlcore/databinding/CoreNavHostBinding;)V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/hkdlcore/databinding/CoreNavHostBinding;", "Lcom/disney/hkdlcore/databinding/CoreLoadingBinding;", "getLoadingView", "()Lcom/disney/hkdlcore/databinding/CoreLoadingBinding;", C4Constants.LogDomain.DEFAULT, "getGraphResID", "()I", "graphResID", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nBaseNavHostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNavHostActivity.kt\ncom/disney/hkdlcore/views/bases/BaseNavHostActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public abstract class BaseNavHostActivity extends HKDLBaseActivity<CoreNavHostBinding> {
    public static final int $stable = 8;

    public Bundle customNavigation(o1 o1Var) {
        Intrinsics.checkNotNullParameter(o1Var, "<this>");
        return null;
    }

    public abstract int getGraphResID();

    public final CoreLoadingBinding getLoadingView() {
        CoreLoadingBinding coreLoadingBinding = getBinding().loading;
        Intrinsics.checkNotNullExpressionValue(coreLoadingBinding, "loading");
        return coreLoadingBinding;
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CoreNavHostBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CoreNavHostBinding coreNavHostBindingInflate = CoreNavHostBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(coreNavHostBindingInflate, "inflate(...)");
        return coreNavHostBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseActivity
    public void onViewCreated(CoreNavHostBinding coreNavHostBinding) {
        NavHostFragment navHostFragment;
        Intrinsics.checkNotNullParameter(coreNavHostBinding, "<this>");
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        do {
            navHostFragment = null;
            if (!it.hasNext()) {
                break;
            }
            NavHostFragment navHostFragment2 = (Fragment) it.next();
            if (navHostFragment2 instanceof NavHostFragment) {
                navHostFragment = navHostFragment2;
            }
        } while (navHostFragment == null);
        if (navHostFragment == null) {
            throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
        }
        n0 n0VarA = androidx.navigation.fragment.c.a(navHostFragment);
        o1 o1VarB = n0VarA.y().b(getGraphResID());
        n0VarA.f0(o1VarB, customNavigation(o1VarB));
    }
}
