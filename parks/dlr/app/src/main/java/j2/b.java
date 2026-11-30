package j2;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.utils.StreamSearcher;
import be.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J:\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0080\u0001\u0010\u0018\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\bH¦@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lfe/b;", "Lfe/h;", "Lbe/j;", "composition", "", "progress", "", "iteration", "", "resetLastFrameNanos", "", "g", "(Lbe/j;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterations", "reverseOnRepeat", "speed", "Lfe/j;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lfe/i;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "r", "(Lbe/j;IIZFLfe/j;FZLfe/i;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottie-compose_release"}, k = 1, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public interface b extends h {

    @Metadata(k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(b bVar, j jVar, int i, int i2, boolean z, float f, j jVar2, float f2, boolean z2, i iVar, boolean z3, boolean z4, Continuation continuation, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
            }
            int iU = (i3 & 2) != 0 ? bVar.u() : i;
            int iL = (i3 & 4) != 0 ? bVar.l() : i2;
            boolean zT = (i3 & 8) != 0 ? bVar.t() : z;
            float fM = (i3 & 16) != 0 ? bVar.m() : f;
            j jVarW = (i3 & 32) != 0 ? bVar.w() : jVar2;
            return bVar.r(jVar, iU, iL, zT, fM, jVarW, (i3 & 64) != 0 ? d.c(jVar, jVarW, fM) : f2, (i3 & 128) != 0 ? false : z2, (i3 & 256) != 0 ? i.Immediately : iVar, (i3 & 512) != 0 ? false : z3, (i3 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? false : z4, continuation);
        }

        public static /* synthetic */ Object b(b bVar, j jVar, float f, int i, boolean z, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
            }
            if ((i2 & 1) != 0) {
                jVar = bVar.p();
            }
            if ((i2 & 2) != 0) {
                f = bVar.o();
            }
            if ((i2 & 4) != 0) {
                i = bVar.u();
            }
            if ((i2 & 8) != 0) {
                z = !(f == bVar.o());
            }
            return bVar.g(jVar, f, i, z, continuation);
        }
    }

    @Nullable
    Object g(@Nullable j jVar, float f, int i, boolean z, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object r(@Nullable j jVar, int i, int i2, boolean z, float f, @Nullable j jVar2, float f2, boolean z2, @NotNull i iVar, boolean z3, boolean z4, @NotNull Continuation<? super Unit> continuation);
}
