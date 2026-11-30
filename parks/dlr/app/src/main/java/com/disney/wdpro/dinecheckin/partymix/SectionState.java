package com.disney.wdpro.dinecheckin.partymix;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/SectionState;", "", "isActive", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "INCOMPLETE", "INCOMPLETE_ACTIVE", "COMPLETE_ACTIVE", "COMPLETE", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SectionState {
    INCOMPLETE(false),
    INCOMPLETE_ACTIVE(true),
    COMPLETE_ACTIVE(true),
    COMPLETE(false);

    private final boolean isActive;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/SectionState$Companion;", "", "<init>", "()V", "fromInt", "Lcom/disney/wdpro/dinecheckin/partymix/SectionState;", "int", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SectionState fromInt(int i) {
            if (i == 0) {
                return SectionState.INCOMPLETE;
            }
            if (i == 1) {
                return SectionState.INCOMPLETE_ACTIVE;
            }
            if (i != 2) {
                return i != 3 ? SectionState.INCOMPLETE : SectionState.COMPLETE;
            }
            return SectionState.COMPLETE_ACTIVE;
        }

        private Companion() {
        }
    }

    SectionState(boolean z) {
        this.isActive = z;
    }

    @NotNull
    public static EnumEntries<SectionState> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }
}
