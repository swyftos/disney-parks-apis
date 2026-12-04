package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.EventDuplicationValidatorDataStoreProvider$Companion;
import com.braze.support.BrazeLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/braze/storage/EventDuplicationValidatorDataStoreProvider$Companion", "", "<init>", "()V", "Ly0/c;", "sharedPrefs", "LA0/f;", "currentData", "migrateEventDuplicationMap", "(Ly0/c;LA0/f;)LA0/f;", "", "EVENT_DUPLICATION_VALIDATION_STORAGE", "Ljava/lang/String;", "STORAGE_PREFIX", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventDuplicationValidatorDataStoreProvider$Companion {
    public /* synthetic */ EventDuplicationValidatorDataStoreProvider$Companion(kotlin.jvm.internal.k kVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateEventDuplicationMap$lambda$0() {
        return "Starting migration for key: " + DataStoreKey.EVENT_DUPLICATION_VALIDATION_STORAGE_MAP.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence migrateEventDuplicationMap$lambda$1(Map.Entry entry) {
        kotlin.jvm.internal.t.f(entry, "<destruct>");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        kotlin.jvm.internal.t.d(value, "null cannot be cast to non-null type kotlin.Long");
        return str + ":" + ((Long) value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateEventDuplicationMap$lambda$3$lambda$2(p118y0.c cVar) {
        return "Migration for event duplication map completed. Migrated " + cVar.b().size() + " events.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrateEventDuplicationMap$lambda$4() {
        return "Failed to migrate event duplication map to DataStore.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f migrateEventDuplicationMap(final p118y0.c sharedPrefs, A0.f currentData) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(sharedPrefs, "sharedPrefs");
        kotlin.jvm.internal.t.f(currentData, "currentData");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.C
            public final Object invoke() {
                return EventDuplicationValidatorDataStoreProvider$Companion.migrateEventDuplicationMap$lambda$0();
            }
        }, 7, (Object) null);
        A0.f.a<String> aVarG = A0.i.g(DataStoreKey.EVENT_DUPLICATION_VALIDATION_STORAGE_MAP.getKey());
        if (!currentData.b(aVarG)) {
            try {
                String strV0 = kotlin.collections.q.v0(sharedPrefs.b().entrySet(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Ka.l() { // from class: b3.D
                    public final Object invoke(Object obj) {
                        return EventDuplicationValidatorDataStoreProvider$Companion.migrateEventDuplicationMap$lambda$1((Map.Entry) obj);
                    }
                }, 30, (Object) null);
                A0.c cVarD = currentData.d();
                cVarD.k(aVarG, strV0);
                BrazeLogger.brazelog$default(brazeLogger, (Object) cVarD, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.E
                    public final Object invoke() {
                        return EventDuplicationValidatorDataStoreProvider$Companion.migrateEventDuplicationMap$lambda$3$lambda$2(sharedPrefs);
                    }
                }, 7, (Object) null);
                return cVarD;
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.F
                    public final Object invoke() {
                        return EventDuplicationValidatorDataStoreProvider$Companion.migrateEventDuplicationMap$lambda$4();
                    }
                }, 4, (Object) null);
            }
        }
        return currentData;
    }

    private EventDuplicationValidatorDataStoreProvider$Companion() {
    }
}
