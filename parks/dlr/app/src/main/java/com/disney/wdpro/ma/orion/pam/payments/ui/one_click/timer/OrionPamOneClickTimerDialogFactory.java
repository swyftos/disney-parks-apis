package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer;

import androidx.fragment.app.l;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\b\tB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory;", "", "screenContent", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", EADetailsManagerImpl.TYPE, "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType;)V", "TimerDialogType", "Builder", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickTimerDialogFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionPamOneClickPaymentScreenContent screenContent;

    @NotNull
    private final TimerDialogType type;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00060\u0000R\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00060\u0000R\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\"\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory;)V", "", "seconds", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory;", "withSecondsUntilExpiry", "(I)Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "Lkotlin/Function0;", "", "func", "addButtonAction", "(Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder;", "Landroidx/fragment/app/l;", "build", "()Landroidx/fragment/app/l;", "Ljava/lang/Integer;", "", "buttonActions", "Ljava/util/List;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrionPamOneClickTimerDialogFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickTimerDialogFactory.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1869#2,2:54\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickTimerDialogFactory.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$Builder\n*L\n46#1:54,2\n*E\n"})
    public final class Builder {

        @NotNull
        private List<Function0<Unit>> buttonActions = new ArrayList();

        @Nullable
        private Integer seconds;

        public Builder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit build$lambda$0(Builder builder) {
            Iterator<T> it = builder.buttonActions.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final Builder addButtonAction(@NotNull Function0<Unit> func) {
            Intrinsics.checkNotNullParameter(func, "func");
            this.buttonActions.add(func);
            return this;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final l build() throws NoWhenBranchMatchedException {
            OrionPamOneClickPaymentScreenContent.OrderReviewDialog expired;
            TimerDialogType timerDialogType = OrionPamOneClickTimerDialogFactory.this.type;
            if (Intrinsics.areEqual(timerDialogType, TimerDialogType.Warning.INSTANCE)) {
                expired = OrionPamOneClickTimerDialogFactory.this.screenContent.getOrderReviewDialogs().getWarning();
            } else {
                if (!Intrinsics.areEqual(timerDialogType, TimerDialogType.Expired.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                expired = OrionPamOneClickTimerDialogFactory.this.screenContent.getOrderReviewDialogs().getExpired();
            }
            return new OrionPamOneClickTimerDialog(expired, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.timer.d
                public final Object invoke() {
                    return OrionPamOneClickTimerDialogFactory.Builder.build$lambda$0(this.a);
                }
            }, this.seconds);
        }

        @NotNull
        public final Builder withSecondsUntilExpiry(int seconds) {
            this.seconds = Integer.valueOf(seconds);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType;", "", "<init>", "()V", "Warning", "Expired", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType$Expired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType$Warning;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class TimerDialogType {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType$Expired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Expired extends TimerDialogType {
            public static final int $stable = 0;

            @NotNull
            public static final Expired INSTANCE = new Expired();

            private Expired() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType$Warning;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/timer/OrionPamOneClickTimerDialogFactory$TimerDialogType;", "<init>", "()V", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Warning extends TimerDialogType {
            public static final int $stable = 0;

            @NotNull
            public static final Warning INSTANCE = new Warning();

            private Warning() {
                super(null);
            }
        }

        public /* synthetic */ TimerDialogType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TimerDialogType() {
        }
    }

    public OrionPamOneClickTimerDialogFactory(@NotNull OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, @NotNull TimerDialogType timerDialogType) {
        Intrinsics.checkNotNullParameter(orionPamOneClickPaymentScreenContent, "screenContent");
        Intrinsics.checkNotNullParameter(timerDialogType, EADetailsManagerImpl.TYPE);
        this.screenContent = orionPamOneClickPaymentScreenContent;
        this.type = timerDialogType;
    }
}
