package com.disney.wdpro.family_and_friends_ui.flutter.util;

import com.disney.wdpro.friendsservices.model.Invite;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "", "<init>", "()V", "Idle", Invite.STATUS_PENDING, "Dispatching", "Delivered", "Failed", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Delivered;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Dispatching;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Failed;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Idle;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Pending;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FnfEmbedLaunchQueueState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Delivered;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "<init>", "()V", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Delivered extends FnfEmbedLaunchQueueState {

        @NotNull
        public static final Delivered INSTANCE = new Delivered();

        private Delivered() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Dispatching;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "launch", "Lkotlin/Function0;", "", "retryCount", "", "<init>", "(Lkotlin/jvm/functions/Function0;I)V", "getLaunch", "()Lkotlin/jvm/functions/Function0;", "getRetryCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Dispatching extends FnfEmbedLaunchQueueState {

        @NotNull
        private final Function0<Unit> launch;
        private final int retryCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dispatching(@NotNull Function0<Unit> function0, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "launch");
            this.launch = function0;
            this.retryCount = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Dispatching copy$default(Dispatching dispatching, Function0 function0, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = dispatching.launch;
            }
            if ((i2 & 2) != 0) {
                i = dispatching.retryCount;
            }
            return dispatching.copy(function0, i);
        }

        @NotNull
        public final Function0<Unit> component1() {
            return this.launch;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRetryCount() {
            return this.retryCount;
        }

        @NotNull
        public final Dispatching copy(@NotNull Function0<Unit> launch, int retryCount) {
            Intrinsics.checkNotNullParameter(launch, "launch");
            return new Dispatching(launch, retryCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dispatching)) {
                return false;
            }
            Dispatching dispatching = (Dispatching) other;
            return Intrinsics.areEqual(this.launch, dispatching.launch) && this.retryCount == dispatching.retryCount;
        }

        @NotNull
        public final Function0<Unit> getLaunch() {
            return this.launch;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public int hashCode() {
            return (this.launch.hashCode() * 31) + Integer.hashCode(this.retryCount);
        }

        @NotNull
        public String toString() {
            return "Dispatching(launch=" + this.launch + ", retryCount=" + this.retryCount + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Failed;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "<init>", "()V", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failed extends FnfEmbedLaunchQueueState {

        @NotNull
        public static final Failed INSTANCE = new Failed();

        private Failed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Idle;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "<init>", "()V", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Idle extends FnfEmbedLaunchQueueState {

        @NotNull
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState$Pending;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "launch", "Lkotlin/Function0;", "", "retryCount", "", "<init>", "(Lkotlin/jvm/functions/Function0;I)V", "getLaunch", "()Lkotlin/jvm/functions/Function0;", "getRetryCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Pending extends FnfEmbedLaunchQueueState {

        @NotNull
        private final Function0<Unit> launch;
        private final int retryCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pending(@NotNull Function0<Unit> function0, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "launch");
            this.launch = function0;
            this.retryCount = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Pending copy$default(Pending pending, Function0 function0, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function0 = pending.launch;
            }
            if ((i2 & 2) != 0) {
                i = pending.retryCount;
            }
            return pending.copy(function0, i);
        }

        @NotNull
        public final Function0<Unit> component1() {
            return this.launch;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRetryCount() {
            return this.retryCount;
        }

        @NotNull
        public final Pending copy(@NotNull Function0<Unit> launch, int retryCount) {
            Intrinsics.checkNotNullParameter(launch, "launch");
            return new Pending(launch, retryCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) other;
            return Intrinsics.areEqual(this.launch, pending.launch) && this.retryCount == pending.retryCount;
        }

        @NotNull
        public final Function0<Unit> getLaunch() {
            return this.launch;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public int hashCode() {
            return (this.launch.hashCode() * 31) + Integer.hashCode(this.retryCount);
        }

        @NotNull
        public String toString() {
            return "Pending(launch=" + this.launch + ", retryCount=" + this.retryCount + ")";
        }

        public /* synthetic */ Pending(Function0 function0, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, (i2 & 2) != 0 ? 0 : i);
        }
    }

    public /* synthetic */ FnfEmbedLaunchQueueState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FnfEmbedLaunchQueueState() {
    }
}
