package com.allegion.core.enums;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/allegion/core/enums/SapphireStatus;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "UNCONFIGURED", "REN_REQUIRED", "NEAR_CONNECTIONS", "ANY_CONNECTIONS", "Parser", "AlBle_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum SapphireStatus {
    UNCONFIGURED(1),
    REN_REQUIRED(2),
    NEAR_CONNECTIONS(3),
    ANY_CONNECTIONS(4);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Parser, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static EnumEntries<SapphireStatus> getEntries() {
        return $ENTRIES;
    }

    SapphireStatus(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: com.allegion.core.enums.SapphireStatus$Parser, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/core/enums/SapphireStatus$Parser;", "", "()V", CoreConstants.VALUE_OF, "Lcom/allegion/core/enums/SapphireStatus;", "value", "", "AlBle_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSapphireStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SapphireStatus.kt\ncom/allegion/core/enums/SapphireStatus$Parser\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,33:1\n1282#2,2:34\n*S KotlinDebug\n*F\n+ 1 SapphireStatus.kt\ncom/allegion/core/enums/SapphireStatus$Parser\n*L\n29#1:34,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final SapphireStatus valueOf(int value) {
            for (SapphireStatus sapphireStatus : SapphireStatus.values()) {
                if (sapphireStatus.getValue() == value) {
                    return sapphireStatus;
                }
            }
            return null;
        }
    }
}
