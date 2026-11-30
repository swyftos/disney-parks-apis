package p000kotlin.reflect.jvm.internal.impl.types.checker;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
final class SubtypePathNode {

    @Nullable
    private final SubtypePathNode previous;

    @NotNull
    private final KotlinType type;

    public SubtypePathNode(@NotNull KotlinType kotlinType, @Nullable SubtypePathNode subtypePathNode) {
        Intrinsics.checkNotNullParameter(kotlinType, DineCrashHelper.DINE_RESERVATION_TYPE);
        this.type = kotlinType;
        this.previous = subtypePathNode;
    }

    @Nullable
    public final SubtypePathNode getPrevious() {
        return this.previous;
    }

    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
}
