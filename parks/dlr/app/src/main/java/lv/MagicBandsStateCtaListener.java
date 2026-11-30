package lv;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: lv.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012%\b\u0002\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012%\b\u0002\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012S\b\u0002\u0010\u0011\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R4\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R4\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b$\u0010#Rb\u0010\u0011\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'R2\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b(\u0010#¨\u0006)"}, d2 = {"Llv/i;", "", "Lkotlin/Function0;", "", "addMagicBandListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, hy.c.EXTERNAL_NUMBER, "addTicketOrMagicKey", "xbandId", "activateMagicBandListener", "Lkotlin/Function3;", "currentlyAssignGuestAdmissionId", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "assignableAdmissions", "reassignListener", "goToMbpDetailsListener", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "a", "Lkotlin/jvm/functions/Function3;", "e", "()Lkotlin/jvm/functions/Function3;", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MagicBandsStateCtaListener {
    public static final int $stable = 0;

    @Nullable
    private final Function1<String, Unit> activateMagicBandListener;

    @Nullable
    private final Function0<Unit> addMagicBandListener;

    @Nullable
    private final Function1<String, Unit> addTicketOrMagicKey;

    @NotNull
    private final Function1<String, Unit> goToMbpDetailsListener;

    @Nullable
    private final Function3<String, String, HawkeyeAssignableGuestsInfo, Unit> reassignListener;

    /* JADX WARN: Multi-variable type inference failed */
    public MagicBandsStateCtaListener(@Nullable Function0<Unit> function0, @Nullable Function1<? super String, Unit> function1, @Nullable Function1<? super String, Unit> function2, @Nullable Function3<? super String, ? super String, ? super HawkeyeAssignableGuestsInfo, Unit> function3, @NotNull Function1<? super String, Unit> function4) {
        Intrinsics.checkNotNullParameter(function4, "goToMbpDetailsListener");
        this.addMagicBandListener = function0;
        this.addTicketOrMagicKey = function1;
        this.activateMagicBandListener = function2;
        this.reassignListener = function3;
        this.goToMbpDetailsListener = function4;
    }

    @Nullable
    public final Function1<String, Unit> a() {
        return this.activateMagicBandListener;
    }

    @Nullable
    public final Function0<Unit> b() {
        return this.addMagicBandListener;
    }

    @Nullable
    public final Function1<String, Unit> c() {
        return this.addTicketOrMagicKey;
    }

    @NotNull
    public final Function1<String, Unit> d() {
        return this.goToMbpDetailsListener;
    }

    @Nullable
    public final Function3<String, String, HawkeyeAssignableGuestsInfo, Unit> e() {
        return this.reassignListener;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandsStateCtaListener)) {
            return false;
        }
        MagicBandsStateCtaListener magicBandsStateCtaListener = (MagicBandsStateCtaListener) other;
        return Intrinsics.areEqual(this.addMagicBandListener, magicBandsStateCtaListener.addMagicBandListener) && Intrinsics.areEqual(this.addTicketOrMagicKey, magicBandsStateCtaListener.addTicketOrMagicKey) && Intrinsics.areEqual(this.activateMagicBandListener, magicBandsStateCtaListener.activateMagicBandListener) && Intrinsics.areEqual(this.reassignListener, magicBandsStateCtaListener.reassignListener) && Intrinsics.areEqual(this.goToMbpDetailsListener, magicBandsStateCtaListener.goToMbpDetailsListener);
    }

    public int hashCode() {
        Function0<Unit> function0 = this.addMagicBandListener;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        Function1<String, Unit> function1 = this.addTicketOrMagicKey;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<String, Unit> function2 = this.activateMagicBandListener;
        int iHashCode3 = (iHashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function3<String, String, HawkeyeAssignableGuestsInfo, Unit> function3 = this.reassignListener;
        return ((iHashCode3 + (function3 != null ? function3.hashCode() : 0)) * 31) + this.goToMbpDetailsListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "MagicBandsStateCtaListener(addMagicBandListener=" + this.addMagicBandListener + ", addTicketOrMagicKey=" + this.addTicketOrMagicKey + ", activateMagicBandListener=" + this.activateMagicBandListener + ", reassignListener=" + this.reassignListener + ", goToMbpDetailsListener=" + this.goToMbpDetailsListener + ")";
    }
}
