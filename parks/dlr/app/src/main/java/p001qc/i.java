package p001qc;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.adobe.marketing.mobile.assurance.internal.d0;
import com.adobe.marketing.mobile.assurance.internal.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lqc/i;", "Landroidx/lifecycle/u1$c;", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "assuranceStateManager", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "environment", "<init>", "(Lcom/adobe/marketing/mobile/assurance/internal/d0;Lcom/adobe/marketing/mobile/assurance/internal/g;)V", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "b", "Lcom/adobe/marketing/mobile/assurance/internal/d0;", "c", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class i implements u1.c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final d0 assuranceStateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final g environment;

    public i(@NotNull d0 d0Var, @NotNull g gVar) {
        Intrinsics.checkNotNullParameter(d0Var, "assuranceStateManager");
        Intrinsics.checkNotNullParameter(gVar, "environment");
        this.assuranceStateManager = d0Var;
        this.environment = gVar;
    }

    @NotNull
    public <T extends r1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(k.class)) {
            return new k(this.assuranceStateManager, this.environment);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
