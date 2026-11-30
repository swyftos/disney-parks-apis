package com.disney.commerce.hkdlcommercelib.extensions;

import androidx.navigation.a2;
import androidx.navigation.b2;
import androidx.navigation.y1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {C4Constants.LogDomain.DEFAULT, "popUpToDestination", "Landroidx/navigation/y1;", "popUpNavAnimation", "(Ljava/lang/Integer;)Landroidx/navigation/y1;", "popUpNavAnimationNormal", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NavigationXKt {
    public static final y1 popUpNavAnimation(final Integer num) {
        return b2.a(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.extensions.a
            public final Object invoke(Object obj) {
                return NavigationXKt.popUpNavAnimation$lambda$0(num, (a2) obj);
            }
        });
    }

    public static /* synthetic */ y1 popUpNavAnimation$default(Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return popUpNavAnimation(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit popUpNavAnimation$lambda$0(Integer num, a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        a2Var.b(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.extensions.b
            public final Object invoke(Object obj) {
                return NavigationXKt.popUpNavAnimation$lambda$0$0((androidx.navigation.f) obj);
            }
        });
        if (num != null) {
            a2Var.h(num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit popUpNavAnimation$lambda$0$0(androidx.navigation.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$anim");
        fVar.e(R.anim.slide_in_bottom);
        fVar.f(R.anim.slide_out_top);
        fVar.g(R.anim.slide_in_top);
        fVar.h(R.anim.slide_out_bottom);
        return Unit.INSTANCE;
    }

    public static final y1 popUpNavAnimationNormal(final Integer num) {
        return b2.a(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.extensions.d
            public final Object invoke(Object obj) {
                return NavigationXKt.popUpNavAnimationNormal$lambda$0(num, (a2) obj);
            }
        });
    }

    public static /* synthetic */ y1 popUpNavAnimationNormal$default(Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return popUpNavAnimationNormal(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit popUpNavAnimationNormal$lambda$0(Integer num, a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        a2Var.b(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.extensions.c
            public final Object invoke(Object obj) {
                return NavigationXKt.popUpNavAnimationNormal$lambda$0$0((androidx.navigation.f) obj);
            }
        });
        if (num != null) {
            a2Var.h(num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit popUpNavAnimationNormal$lambda$0$0(androidx.navigation.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$anim");
        fVar.e(com.disney.hkdlcore.R.anim.slide_in_right);
        fVar.f(com.disney.hkdlcore.R.anim.slide_out_left);
        fVar.g(android.R.anim.slide_in_left);
        fVar.h(android.R.anim.slide_out_right);
        return Unit.INSTANCE;
    }
}
