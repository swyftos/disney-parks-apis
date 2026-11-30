package androidx.compose.animation;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0087\u0002J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0012\u0010\u0004\u001a\u00020\u0005X \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/animation/ExitTransition;", "", "<init>", "()V", "data", "Landroidx/compose/animation/TransitionData;", "getData$animation", "()Landroidx/compose/animation/TransitionData;", "plus", "exit", "equals", "", "other", "toString", "", "hashCode", "", "Companion", "Landroidx/compose/animation/ExitTransitionImpl;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ExitTransition {
    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final ExitTransition KeepUntilTransitionsFinished = null;
    private static final ExitTransition None = null;

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/animation/ExitTransition$Companion;", "", "<init>", "()V", "None", "Landroidx/compose/animation/ExitTransition;", "getNone", "()Landroidx/compose/animation/ExitTransition;", "KeepUntilTransitionsFinished", "getKeepUntilTransitionsFinished$animation", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final ExitTransition getNone() {
            return ExitTransition.access$getNone$cp();
        }

        public final ExitTransition getKeepUntilTransitionsFinished$animation() {
            return ExitTransition.access$getKeepUntilTransitionsFinished$cp();
        }
    }

    public /* synthetic */ ExitTransition(DefaultConstructorMarker r1) {
        this();
    }

    public abstract TransitionData getData$animation();

    private ExitTransition() {
    }

    public static final /* synthetic */ ExitTransition access$getKeepUntilTransitionsFinished$cp() {
        return KeepUntilTransitionsFinished;
    }

    public static final /* synthetic */ ExitTransition access$getNone$cp() {
        return None;
    }

    public final ExitTransition plus(ExitTransition r9) {
        Fade r2 = r9.getData$animation().getFade();
        if (r2 != null) goto L5;
        r2 = getData$animation().getFade();
    L5:
        Slide r3 = r9.getData$animation().getSlide();
        if (r3 != null) goto L8;
        r3 = getData$animation().getSlide();
    L8:
        ChangeSize r4 = r9.getData$animation().getChangeSize();
        if (r4 != null) goto L11;
        r4 = getData$animation().getChangeSize();
    L11:
        Scale r5 = r9.getData$animation().getScale();
        if (r5 != null) goto L15;
        r5 = getData$animation().getScale();
    L15:
        if (r9.getData$animation().getHold() == false) goto L17;
    L20:
        boolean r6 = true;
    L22:
        return new ExitTransitionImpl(new TransitionData(r2, r3, r4, r5, r6, MapsKt.plus(getData$animation().getEffectsMap(), r9.getData$animation().getEffectsMap())));
    L17:
        if (getData$animation().getHold() == true) goto L20;
        r6 = false;
        goto L22
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof ExitTransition) == true) goto L5;
        return false;
    L5:
        if (Intrinsics.areEqual(((ExitTransition) r2).getData$animation(), getData$animation()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public String toString() {
        if (Intrinsics.areEqual(this, None) == false) goto L7;
        return "ExitTransition.None";
    L7:
        if (Intrinsics.areEqual(this, KeepUntilTransitionsFinished) == false) goto L10;
        return "ExitTransition.KeepUntilTransitionsFinished";
    L10:
        TransitionData r3 = getData$animation();
        StringBuilder r0 = new StringBuilder("ExitTransition: \nFade - ");
        Fade r1 = r3.getFade();
        String r2 = null;
        if (r1 == null) goto L13;
        String r4 = r1.toString();
    L14:
        StringBuilder r5 = r0.append(r4).append(",\nSlide - ");
        Slide r6 = r3.getSlide();
        if (r6 == null) goto L17;
        String r7 = r6.toString();
    L18:
        StringBuilder r8 = r5.append(r7).append(",\nShrink - ");
        ChangeSize r9 = r3.getChangeSize();
        if (r9 == null) goto L21;
        String r10 = r9.toString();
    L22:
        StringBuilder r11 = r8.append(r10).append(",\nScale - ");
        Scale r12 = r3.getScale();
        if (r12 == null) goto L26;
        r2 = r12.toString();
    L26:
        return r11.append(r2).append(",\nKeepUntilTransitionsFinished - ").append(r3.getHold()).toString();
    L21:
        r10 = null;
        goto L22
    L17:
        r7 = null;
        goto L18
    L13:
        r4 = null;
        goto L14
    }

    public int hashCode() {
        return getData$animation().hashCode();
    }

    static {
        Companion = new Companion(null);
        DefaultConstructorMarker r9 = null;
        Fade r2 = null;
        Slide r3 = null;
        ChangeSize r4 = null;
        Scale r5 = null;
        boolean r6 = false;
        Map r7 = null;
        None = new ExitTransitionImpl(new TransitionData(r2, r3, r4, r5, r6, r7, 63, r9));
        boolean r8 = true;
        KeepUntilTransitionsFinished = new ExitTransitionImpl(new TransitionData(r2, r3, r4, r5, r8, r7, 47, r9));
    }
}
