package p000kotlin.reflect.jvm.internal.impl.types.model;

import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface TypeCheckerProviderContext {
    @NotNull
    TypeCheckerState newTypeCheckerState(boolean z, boolean z2, boolean z3);
}
