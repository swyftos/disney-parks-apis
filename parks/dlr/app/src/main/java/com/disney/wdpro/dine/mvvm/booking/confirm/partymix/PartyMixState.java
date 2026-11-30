package com.disney.wdpro.dine.mvvm.booking.confirm.partymix;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "", "<init>", "()V", "InitialLoading", "ProfileLoaded", "ProfileLoadError", "SubmitParticipantsLoading", "RetrySubmitParticipantsLoading", "SubmitParticipantsFail", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$InitialLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$ProfileLoadError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$ProfileLoaded;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$RetrySubmitParticipantsLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$SubmitParticipantsFail;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$SubmitParticipantsLoading;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PartyMixState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$InitialLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InitialLoading extends PartyMixState {

        @NotNull
        public static final InitialLoading INSTANCE = new InitialLoading();

        private InitialLoading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$ProfileLoadError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProfileLoadError extends PartyMixState {

        @NotNull
        public static final ProfileLoadError INSTANCE = new ProfileLoadError();

        private ProfileLoadError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$ProfileLoaded;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProfileLoaded extends PartyMixState {

        @NotNull
        public static final ProfileLoaded INSTANCE = new ProfileLoaded();

        private ProfileLoaded() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$RetrySubmitParticipantsLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RetrySubmitParticipantsLoading extends PartyMixState {

        @NotNull
        public static final RetrySubmitParticipantsLoading INSTANCE = new RetrySubmitParticipantsLoading();

        private RetrySubmitParticipantsLoading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$SubmitParticipantsFail;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubmitParticipantsFail extends PartyMixState {

        @NotNull
        public static final SubmitParticipantsFail INSTANCE = new SubmitParticipantsFail();

        private SubmitParticipantsFail() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState$SubmitParticipantsLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/partymix/PartyMixState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubmitParticipantsLoading extends PartyMixState {

        @NotNull
        public static final SubmitParticipantsLoading INSTANCE = new SubmitParticipantsLoading();

        private SubmitParticipantsLoading() {
            super(null);
        }
    }

    public /* synthetic */ PartyMixState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PartyMixState() {
    }
}
