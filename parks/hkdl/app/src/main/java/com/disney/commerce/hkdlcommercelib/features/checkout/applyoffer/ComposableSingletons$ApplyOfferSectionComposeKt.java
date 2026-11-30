package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ComposableSingletons$ApplyOfferSectionComposeKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ComposableSingletons$ApplyOfferSectionComposeKt {
    public static final ComposableSingletons$ApplyOfferSectionComposeKt INSTANCE = new ComposableSingletons$ApplyOfferSectionComposeKt();

    /* JADX INFO: renamed from: lambda$-2131254165, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f0lambda$2131254165 = v.c(-2131254165, false, new Function2() { // from class: mk.v
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ApplyOfferSectionComposeKt.lambda__2131254165$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2131254165$lambda$0(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-2131254165, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ComposableSingletons$ApplyOfferSectionComposeKt.lambda$-2131254165.<anonymous> (ApplyOfferSectionCompose.kt:231)");
            }
            n0.a.c((Modifier) null, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (x1) null, 0L, composer, 196608, 31);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getLambda$-2131254165$hkdl_commerce_lib_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m163getLambda$2131254165$hkdl_commerce_lib_release() {
        return f0lambda$2131254165;
    }
}
