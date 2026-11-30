package lv;

import com.disney.wdpro.dash.dao.f0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: lv.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B?\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015RG\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Llv/h;", "", "Lkotlin/Function2;", "Lyq/a;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "destination", "", "cta", "", "learnMoreDestinationListener", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LearnMoreCtaListener {
    public static final int $stable = 0;

    @NotNull
    private final Function2<yq.a, String, Unit> learnMoreDestinationListener;

    public LearnMoreCtaListener(@NotNull Function2<? super yq.a, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "learnMoreDestinationListener");
        this.learnMoreDestinationListener = function2;
    }

    @NotNull
    public final Function2<yq.a, String, Unit> a() {
        return this.learnMoreDestinationListener;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LearnMoreCtaListener) && Intrinsics.areEqual(this.learnMoreDestinationListener, ((LearnMoreCtaListener) other).learnMoreDestinationListener);
    }

    public int hashCode() {
        return this.learnMoreDestinationListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "LearnMoreCtaListener(learnMoreDestinationListener=" + this.learnMoreDestinationListener + ")";
    }
}
