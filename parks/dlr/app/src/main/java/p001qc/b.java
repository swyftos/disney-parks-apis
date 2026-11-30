package p001qc;

import com.adobe.marketing.mobile.assurance.internal.a0;
import com.adobe.marketing.mobile.assurance.internal.f;
import jc.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n1.b2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Lqc/b;", "Lcom/adobe/marketing/mobile/assurance/internal/a0;", "Ln1/b2;", "Ljc/c;", "quickConnectState", "<init>", "(Ln1/b2;)V", "", "a", "()V", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "error", "b", "(Lcom/adobe/marketing/mobile/assurance/internal/f;)V", "Ln1/b2;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b implements a0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b2<c> quickConnectState;

    public b(@NotNull b2<c> b2Var) {
        Intrinsics.checkNotNullParameter(b2Var, "quickConnectState");
        this.quickConnectState = b2Var;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.a0
    public void a() {
        this.quickConnectState.setValue(c.a.a);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.a0
    public void b(@Nullable f error) {
        this.quickConnectState.setValue(new c.Disconnected(error));
    }
}
