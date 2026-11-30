package com.disney.hkdlcore.views.bases;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.a2;
import androidx.navigation.b2;
import androidx.navigation.k1;
import androidx.navigation.m2;
import androidx.navigation.p2;
import androidx.navigation.y1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@m2.b("fragment")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ7\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/hkdlcore/views/bases/FragmentNavigatorWithDefaultAnimations;", "Landroidx/navigation/fragment/m;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "manager", C4Constants.LogDomain.DEFAULT, "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "Landroidx/navigation/y1;", "fillEmptyAnimationsWithDefaults", "(Landroidx/navigation/y1;)Landroidx/navigation/y1;", "copyNavOptionsWithDefaultAnimations", "Landroidx/navigation/fragment/m$c;", "destination", "Landroid/os/Bundle;", "args", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "Landroidx/navigation/k1;", "navigate", "(Landroidx/navigation/fragment/m$c;Landroid/os/Bundle;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)Landroidx/navigation/k1;", "emptyNavOptions", "Landroidx/navigation/y1;", "defaultNavOptions", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FragmentNavigatorWithDefaultAnimations extends androidx.navigation.fragment.m {
    public static final int $stable = 8;
    private final y1 defaultNavOptions;
    private final y1 emptyNavOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentNavigatorWithDefaultAnimations(Context context, FragmentManager fragmentManager, int i) {
        super(context, fragmentManager, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "manager");
        this.emptyNavOptions = b2.a(new Function1() { // from class: com.disney.hkdlcore.views.bases.b
            public final Object invoke(Object obj) {
                return FragmentNavigatorWithDefaultAnimations.emptyNavOptions$lambda$0((a2) obj);
            }
        });
        this.defaultNavOptions = b2.a(new Function1() { // from class: com.disney.hkdlcore.views.bases.c
            public final Object invoke(Object obj) {
                return FragmentNavigatorWithDefaultAnimations.defaultNavOptions$lambda$0((a2) obj);
            }
        });
    }

    private final y1 copyNavOptionsWithDefaultAnimations(final y1 y1Var) {
        return b2.a(new Function1() { // from class: com.disney.hkdlcore.views.bases.a
            public final Object invoke(Object obj) {
                return FragmentNavigatorWithDefaultAnimations.copyNavOptionsWithDefaultAnimations$lambda$0$0(y1Var, this, (a2) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyNavOptionsWithDefaultAnimations$lambda$0$0(final y1 y1Var, final FragmentNavigatorWithDefaultAnimations fragmentNavigatorWithDefaultAnimations, a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        a2Var.g(y1Var.j());
        a2Var.d(y1Var.e(), new Function1() { // from class: com.disney.hkdlcore.views.bases.e
            public final Object invoke(Object obj) {
                return FragmentNavigatorWithDefaultAnimations.copyNavOptionsWithDefaultAnimations$lambda$0$0$0(y1Var, (p2) obj);
            }
        });
        a2Var.b(new Function1() { // from class: com.disney.hkdlcore.views.bases.f
            public final Object invoke(Object obj) {
                return FragmentNavigatorWithDefaultAnimations.copyNavOptionsWithDefaultAnimations$lambda$0$0$1(y1Var, fragmentNavigatorWithDefaultAnimations, (androidx.navigation.f) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyNavOptionsWithDefaultAnimations$lambda$0$0$0(y1 y1Var, p2 p2Var) {
        Intrinsics.checkNotNullParameter(p2Var, "$this$popUpTo");
        p2Var.c(y1Var.i());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyNavOptionsWithDefaultAnimations$lambda$0$0$1(y1 y1Var, FragmentNavigatorWithDefaultAnimations fragmentNavigatorWithDefaultAnimations, androidx.navigation.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$anim");
        fVar.e(y1Var.a() == fragmentNavigatorWithDefaultAnimations.emptyNavOptions.a() ? fragmentNavigatorWithDefaultAnimations.defaultNavOptions.a() : y1Var.a());
        fVar.f(y1Var.b() == fragmentNavigatorWithDefaultAnimations.emptyNavOptions.b() ? fragmentNavigatorWithDefaultAnimations.defaultNavOptions.b() : y1Var.b());
        fVar.g(y1Var.c() == fragmentNavigatorWithDefaultAnimations.emptyNavOptions.c() ? fragmentNavigatorWithDefaultAnimations.defaultNavOptions.c() : y1Var.c());
        fVar.h(y1Var.d() == fragmentNavigatorWithDefaultAnimations.emptyNavOptions.d() ? fragmentNavigatorWithDefaultAnimations.defaultNavOptions.d() : y1Var.d());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit defaultNavOptions$lambda$0(a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        a2Var.b(new Function1() { // from class: com.disney.hkdlcore.views.bases.d
            public final Object invoke(Object obj) {
                return FragmentNavigatorWithDefaultAnimations.defaultNavOptions$lambda$0$0((androidx.navigation.f) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit defaultNavOptions$lambda$0$0(androidx.navigation.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$anim");
        fVar.e(R.anim.slide_in_right);
        fVar.f(R.anim.slide_out_left);
        fVar.g(android.R.anim.slide_in_left);
        fVar.h(android.R.anim.slide_out_right);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit emptyNavOptions$lambda$0(a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        return Unit.INSTANCE;
    }

    private final y1 fillEmptyAnimationsWithDefaults(y1 y1Var) {
        y1 y1VarCopyNavOptionsWithDefaultAnimations;
        return (y1Var == null || (y1VarCopyNavOptionsWithDefaultAnimations = copyNavOptionsWithDefaultAnimations(y1Var)) == null) ? this.defaultNavOptions : y1VarCopyNavOptionsWithDefaultAnimations;
    }

    public k1 navigate(androidx.navigation.fragment.m.c destination, Bundle args, y1 navOptions, m2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (navigatorExtras == null) {
            navOptions = fillEmptyAnimationsWithDefaults(navOptions);
        }
        return super/*androidx.navigation.m2*/.navigate(destination, args, navOptions, navigatorExtras);
    }
}
