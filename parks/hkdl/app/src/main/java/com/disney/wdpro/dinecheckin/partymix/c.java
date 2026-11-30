package com.disney.wdpro.dinecheckin.partymix;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/c;", "", "", "isActive", "<init>", "(Ljava/lang/String;IZ)V", "Z", "()Z", "Companion", "a", "INCOMPLETE", "INCOMPLETE_ACTIVE", "COMPLETE_ACTIVE", "COMPLETE", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c {
    INCOMPLETE(false),
    INCOMPLETE_ACTIVE(true),
    COMPLETE_ACTIVE(true),
    COMPLETE(false);

    private final boolean isActive;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.partymix.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/c$a;", "", "<init>", "()V", "", "int", "Lcom/disney/wdpro/dinecheckin/partymix/c;", "a", "(I)Lcom/disney/wdpro/dinecheckin/partymix/c;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(int i) {
            if (i == 0) {
                return c.INCOMPLETE;
            }
            if (i == 1) {
                return c.INCOMPLETE_ACTIVE;
            }
            if (i != 2) {
                return i != 3 ? c.INCOMPLETE : c.COMPLETE;
            }
            return c.COMPLETE_ACTIVE;
        }

        private Companion() {
        }
    }

    c(boolean z) {
        this.isActive = z;
    }

    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: isActive, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }
}
