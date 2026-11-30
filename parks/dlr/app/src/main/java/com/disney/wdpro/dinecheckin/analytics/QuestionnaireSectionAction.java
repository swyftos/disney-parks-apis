package com.disney.wdpro.dinecheckin.analytics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;", "", "<init>", "(Ljava/lang/String;I)V", CheckInEventHelper.CHECK_IN_NEXT, CheckInEventHelper.CHECK_IN_SKIP, "Edit", "Review", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum QuestionnaireSectionAction {
    Next,
    Skip,
    Edit,
    Review;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction$Companion;", "", "<init>", "()V", "fromCharSequence", "Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;", "sequence", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QuestionnaireSectionAction fromCharSequence(@NotNull CharSequence sequence) {
            Intrinsics.checkNotNullParameter(sequence, "sequence");
            if (Intrinsics.areEqual(sequence, CheckInEventHelper.CHECK_IN_NEXT)) {
                return QuestionnaireSectionAction.Next;
            }
            if (Intrinsics.areEqual(sequence, CheckInEventHelper.CHECK_IN_SKIP)) {
                return QuestionnaireSectionAction.Skip;
            }
            if (Intrinsics.areEqual(sequence, "Review")) {
                return QuestionnaireSectionAction.Review;
            }
            return Intrinsics.areEqual(sequence, "Edit") ? QuestionnaireSectionAction.Edit : QuestionnaireSectionAction.Skip;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<QuestionnaireSectionAction> getEntries() {
        return $ENTRIES;
    }
}
