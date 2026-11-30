package p000kotlin.reflect.jvm.internal.impl.descriptors;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes4.dex */
public final class ConstUtil {

    @NotNull
    public static final ConstUtil INSTANCE = new ConstUtil();

    private ConstUtil() {
    }

    @JvmStatic
    public static final boolean canBeUsedForConstVal(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, AnalyticsAttribute.TYPE_ATTRIBUTE);
        return ConstUtilKt.canBeUsedForConstVal(kotlinType);
    }
}
