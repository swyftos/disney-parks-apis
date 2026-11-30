package cc;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import yb.ErrorResult;
import yb.SuccessResult;
import yb.k;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcc/c;", "Lcc/d;", "Lcc/e;", "target", "Lyb/k;", "result", "<init>", "(Lcc/e;Lyb/k;)V", "", "a", "()V", "Lcc/e;", "b", "Lyb/k;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e target;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final k result;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcc/c$a;", "Lcc/d$a;", "<init>", "()V", "Lcc/e;", "target", "Lyb/k;", "result", "Lcc/d;", "a", "(Lcc/e;Lyb/k;)Lcc/d;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a implements d.a {
        @Override // cc.d.a
        @NotNull
        public d a(@NotNull e target, @NotNull k result) {
            return new c(target, result);
        }
    }

    public c(@NotNull e eVar, @NotNull k kVar) {
        this.target = eVar;
        this.result = kVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // cc.d
    public void a() throws NoWhenBranchMatchedException {
        k kVar = this.result;
        if (kVar instanceof SuccessResult) {
            this.target.onSuccess(((SuccessResult) kVar).getImage());
        } else {
            if (!(kVar instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            this.target.onError(((ErrorResult) kVar).getImage());
        }
    }
}
