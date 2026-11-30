package com.disney.commerce.hkdlcommercelib.features.productdetail.section;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.AllergenDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.productdetail.section.ComposableSingletons$AllergenSectionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAllergenSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllergenSection.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/section/ComposableSingletons$AllergenSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,133:1\n1282#2,6:134\n*S KotlinDebug\n*F\n+ 1 AllergenSection.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/section/ComposableSingletons$AllergenSectionKt\n*L\n130#1:134,6\n*E\n"})
public final class ComposableSingletons$AllergenSectionKt {
    public static final ComposableSingletons$AllergenSectionKt INSTANCE = new ComposableSingletons$AllergenSectionKt();

    /* JADX INFO: renamed from: lambda$-280997148, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2lambda$280997148 = v.c(-280997148, false, new Function2() { // from class: qk.i
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AllergenSectionKt.lambda__280997148$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__280997148$lambda$0(Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-280997148, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.section.ComposableSingletons$AllergenSectionKt.lambda$-280997148.<anonymous> (AllergenSection.kt:123)");
            }
            AllergenDisplayModel allergenDisplayModel = new AllergenDisplayModel("Allergens", "Contains peanuts, tree nuts, dairy, and gluten. May contain traces of soy and eggs.", null, 4, null);
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: qk.h
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.I(objO);
            }
            AllergenSectionKt.AllergenSection(allergenDisplayModel, true, (Function0) objO, composer, 432);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getLambda$-280997148$hkdl_commerce_lib_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m209getLambda$280997148$hkdl_commerce_lib_release() {
        return f2lambda$280997148;
    }
}
