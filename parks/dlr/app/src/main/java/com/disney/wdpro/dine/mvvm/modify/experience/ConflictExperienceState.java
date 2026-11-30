package com.disney.wdpro.dine.mvvm.modify.experience;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;", "", "<init>", "()V", "StartConflictExperienceFlow", "OrderCreationLoading", "OrderCreationFailure", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState$OrderCreationFailure;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState$OrderCreationLoading;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState$StartConflictExperienceFlow;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ConflictExperienceState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState$OrderCreationFailure;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrderCreationFailure extends ConflictExperienceState {

        @NotNull
        public static final OrderCreationFailure INSTANCE = new OrderCreationFailure();

        private OrderCreationFailure() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState$OrderCreationLoading;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrderCreationLoading extends ConflictExperienceState {

        @NotNull
        public static final OrderCreationLoading INSTANCE = new OrderCreationLoading();

        private OrderCreationLoading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState$StartConflictExperienceFlow;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;", "title", "", "originalReservationExperience", "newReservationExperience", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getOriginalReservationExperience", "getNewReservationExperience", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StartConflictExperienceFlow extends ConflictExperienceState {

        @NotNull
        private final String newReservationExperience;

        @NotNull
        private final String originalReservationExperience;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartConflictExperienceFlow(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "originalReservationExperience");
            Intrinsics.checkNotNullParameter(str3, "newReservationExperience");
            this.title = str;
            this.originalReservationExperience = str2;
            this.newReservationExperience = str3;
        }

        @NotNull
        public final String getNewReservationExperience() {
            return this.newReservationExperience;
        }

        @NotNull
        public final String getOriginalReservationExperience() {
            return this.originalReservationExperience;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    public /* synthetic */ ConflictExperienceState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConflictExperienceState() {
    }
}
