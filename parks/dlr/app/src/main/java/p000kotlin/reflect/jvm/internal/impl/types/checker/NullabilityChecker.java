package p000kotlin.reflect.jvm.internal.impl.types.checker;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.types.AbstractNullabilityChecker;
import p000kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import p000kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import p000kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import p000kotlin.reflect.jvm.internal.impl.types.model.TypeCheckerProviderContext$$Util;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class NullabilityChecker {

    @NotNull
    public static final NullabilityChecker INSTANCE = new NullabilityChecker();

    private NullabilityChecker() {
    }

    public final boolean isSubtypeOfAny(@NotNull UnwrappedType unwrappedType) {
        Intrinsics.checkNotNullParameter(unwrappedType, DineCrashHelper.DINE_RESERVATION_TYPE);
        return AbstractNullabilityChecker.INSTANCE.hasNotNullSupertype(TypeCheckerProviderContext$$Util.newTypeCheckerState$default(SimpleClassicTypeSystemContext.INSTANCE, false, true, false, 4, null), FlexibleTypesKt.lowerIfFlexible(unwrappedType), TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE);
    }
}
