package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.context;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "", "contextType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContextType;", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContextType;)V", "getContextType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContextType;", "SessionContextSet", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext$SessionContextSet;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SessionContext {

    @NotNull
    private final SessionContextType contextType;

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext$SessionContextSet;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/SessionContext;", "contextVariables", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/context/NamedValue;", "<init>", "(Ljava/util/List;)V", "getContextVariables", "()Ljava/util/List;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SessionContextSet extends SessionContext {

        @NotNull
        private final List<NamedValue> contextVariables;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionContextSet(@NotNull List<NamedValue> list) {
            super(SessionContextType.SessionContextSet, null);
            Intrinsics.checkNotNullParameter(list, "contextVariables");
            this.contextVariables = list;
        }

        @NotNull
        public final List<NamedValue> getContextVariables() {
            return this.contextVariables;
        }
    }

    public /* synthetic */ SessionContext(SessionContextType sessionContextType, DefaultConstructorMarker defaultConstructorMarker) {
        this(sessionContextType);
    }

    @NotNull
    public final SessionContextType getContextType() {
        return this.contextType;
    }

    private SessionContext(SessionContextType sessionContextType) {
        this.contextType = sessionContextType;
    }
}
