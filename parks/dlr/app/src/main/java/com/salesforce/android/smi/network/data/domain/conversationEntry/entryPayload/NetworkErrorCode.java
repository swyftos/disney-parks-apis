package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "PreconditionFailedError", "UnsupportedFileTypeError", "FileSizeLimitError", "ExpectationFailedError", "GeneralError", "Companion", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum NetworkErrorCode {
    PreconditionFailedError(412),
    UnsupportedFileTypeError(415),
    FileSizeLimitError(413),
    ExpectationFailedError(417),
    GeneralError(0);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final NetworkErrorCode[] values = values();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode$Companion;", "", "<init>", "()V", "values", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode;", "getValues", "()[Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode;", "[Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode;", "fromValue", "value", "", "(Ljava/lang/Integer;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNetworkErrorCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkErrorCode.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,39:1\n1400#2,2:40\n*S KotlinDebug\n*F\n+ 1 NetworkErrorCode.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/NetworkErrorCode$Companion\n*L\n36#1:40,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0021 A[RETURN] */
        @NotNull
        public final NetworkErrorCode fromValue(@Nullable Integer value) {
            for (NetworkErrorCode networkErrorCode : getValues()) {
                int code = networkErrorCode.getCode();
                if (value != null && code == value.intValue()) {
                    if (networkErrorCode == null) {
                        return NetworkErrorCode.GeneralError;
                    }
                    return networkErrorCode;
                }
            }
            networkErrorCode = null;
            if (networkErrorCode == null) {
                return NetworkErrorCode.GeneralError;
            }
            return networkErrorCode;
        }

        @NotNull
        public final NetworkErrorCode[] getValues() {
            return NetworkErrorCode.values;
        }

        private Companion() {
        }
    }

    NetworkErrorCode(int i) {
        this.code = i;
    }

    @NotNull
    public static EnumEntries<NetworkErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
