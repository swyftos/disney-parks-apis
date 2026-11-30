package com.salesforce.android.smi.network.data.domain.participant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "", "<init>", "(Ljava/lang/String;I)V", "Agent", "Chatbot", "EndUser", "System", "Unknown", "Supervisor", "Router", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum ParticipantRoleType {
    Agent,
    Chatbot,
    EndUser,
    System,
    Unknown,
    Supervisor,
    Router;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType$Companion;", "", "<init>", "()V", "enumValueOf", "Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "str", "", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nParticipantRoleType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParticipantRoleType.kt\ncom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ParticipantRoleType enumValueOf(@Nullable String str) {
            if (str != null) {
                try {
                    ParticipantRoleType participantRoleTypeValueOf = ParticipantRoleType.valueOf(str);
                    if (participantRoleTypeValueOf != null) {
                        return participantRoleTypeValueOf;
                    }
                } catch (Exception unused) {
                    return ParticipantRoleType.System;
                }
            }
            return ParticipantRoleType.System;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<ParticipantRoleType> getEntries() {
        return $ENTRIES;
    }
}
