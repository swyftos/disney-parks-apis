package androidx.compose.material;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SwipeToDismiss.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Landroidx/compose/material/DismissState;", "Landroidx/compose/material/SwipeableState;", "Landroidx/compose/material/DismissValue;", "initialValue", "confirmStateChange", "Lkotlin/Function1;", "", "<init>", "(Landroidx/compose/material/DismissValue;Lkotlin/jvm/functions/Function1;)V", "dismissDirection", "Landroidx/compose/material/DismissDirection;", "getDismissDirection", "()Landroidx/compose/material/DismissDirection;", "isDismissed", "direction", "reset", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismiss", "(Landroidx/compose/material/DismissDirection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DismissState extends SwipeableState<DismissValue> {
    public static final int $stable = 0;
    public static final Companion Companion = null;

    /* JADX INFO: compiled from: SwipeToDismiss.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/material/DismissState$Companion;", "", "<init>", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material/DismissState;", "Landroidx/compose/material/DismissValue;", "confirmStateChange", "Lkotlin/Function1;", "", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public static /* synthetic */ DismissState $r8$lambda$jqjvQc3iySsDjV7U18XVvLg7x3w(Function1 r0, DismissValue r1) {
            return Saver$lambda$1(r0, r1);
        }

        public static /* synthetic */ DismissValue $r8$lambda$rTFozRhFqpbm4Qs0vmYRlu8zX18(SaverScope r0, DismissState r1) {
            return Saver$lambda$0(r0, r1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final Saver<DismissState, DismissValue> Saver(final Function1<? super DismissValue, Boolean> r2) {
            return SaverKt.Saver(new DismissState$Companion$$ExternalSyntheticLambda0(), new DismissState$Companion$$ExternalSyntheticLambda1(r2));
        }

        private static final DismissValue Saver$lambda$0(SaverScope r0, DismissState r1) {
            return r1.getCurrentValue();
        }

        private static final DismissState Saver$lambda$1(Function1 r1, DismissValue r2) {
            return new DismissState(r2, r1);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$II3xah2zwKxnaXP6N4S_f-FsX0w, reason: not valid java name */
    public static /* synthetic */ boolean m2310$r8$lambda$II3xah2zwKxnaXP6N4S_fFsX0w(DismissValue r0) {
        return _init_$lambda$0(r0);
    }

    static {
        Companion = new Companion(null);
    }

    private static final boolean _init_$lambda$0(DismissValue r0) {
        return true;
    }

    public /* synthetic */ DismissState(DismissValue r1, Function1 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = new DismissState$$ExternalSyntheticLambda0();
    L5:
        this(r1, r2);
    }

    public DismissState(DismissValue r7, Function1<? super DismissValue, Boolean> r8) {
        super(r7, null, r8, 2, null);
    }

    public final DismissDirection getDismissDirection() {
        if (((Number) getOffset().getValue()).floatValue() != 0.0f) goto L7;
        return null;
    L7:
        if (((Number) getOffset().getValue()).floatValue() <= 0.0f) goto L11;
        return DismissDirection.StartToEnd;
    L11:
        return DismissDirection.EndToStart;
    }

    public final boolean isDismissed(DismissDirection r2) {
        DismissValue r1 = getCurrentValue();
        if (r2 != DismissDirection.StartToEnd) goto L5;
        DismissValue r3 = DismissValue.DismissedToEnd;
    L6:
        if (r1 != r3) goto L9;
        return true;
    L9:
        return false;
    L5:
        r3 = DismissValue.DismissedToStart;
        goto L6
    }

    public final Object reset(Continuation<? super Unit> r7) {
        Object r6 = SwipeableState.animateTo$default(this, DismissValue.Default, null, r7, 2, null);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r6;
    L6:
        return Unit.INSTANCE;
    }

    public final Object dismiss(DismissDirection r7, Continuation<? super Unit> r8) {
        if (r7 != DismissDirection.StartToEnd) goto L5;
        DismissValue r9 = DismissValue.DismissedToEnd;
    L6:
        DismissState r0 = this;
        Object r6 = SwipeableState.animateTo$default(r0, r9, null, r8, 2, null);
        if (r6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L10;
        return r6;
    L10:
        return Unit.INSTANCE;
    L5:
        r9 = DismissValue.DismissedToStart;
        goto L6
    }
}
