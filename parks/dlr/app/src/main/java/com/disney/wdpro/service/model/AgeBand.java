package com.disney.wdpro.service.model;

import com.disney.wdpro.service.model.itinerary.PartyMix;
import com.disney.wdpro.service.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/AgeBand;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", PartyMix.ADULT, "TEEN", PartyMix.CHILD, "UNKNOWN", "toString", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AgeBand {
    ADULT(PartyMix.ADULT),
    TEEN("TEEN"),
    CHILD(PartyMix.CHILD),
    UNKNOWN("UNKNOWN");


    @NotNull
    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/AgeBand$Companion;", "", "<init>", "()V", "getValueOf", "Lcom/disney/wdpro/service/model/AgeBand;", Constants.VALUE, "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAgeBand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgeBand.kt\ncom/disney/wdpro/service/model/AgeBand$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001b  */
        /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN] */
        @NotNull
        public final AgeBand getValueOf(@Nullable String value) {
            for (AgeBand ageBand : AgeBand.values()) {
                if (Intrinsics.areEqual(ageBand.getKey(), value)) {
                    if (ageBand == null) {
                        return AgeBand.UNKNOWN;
                    }
                    return ageBand;
                }
            }
            ageBand = null;
            if (ageBand == null) {
                return AgeBand.UNKNOWN;
            }
            return ageBand;
        }

        private Companion() {
        }
    }

    AgeBand(String str) {
        this.key = str;
    }

    @NotNull
    public static EnumEntries<AgeBand> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.key;
    }
}
