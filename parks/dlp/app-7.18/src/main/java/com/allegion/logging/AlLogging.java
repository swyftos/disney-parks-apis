package com.allegion.logging;

import com.allegion.logging.entry.IAlEntry;
import com.allegion.logging.property.AlProperty;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0011\u001a\u00020\u0012\"\b\b\u0000\u0010\u0013*\u00020\u00052\u0006\u0010\u0014\u001a\u0002H\u0013H\u0007¢\u0006\u0002\u0010\u0015R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/allegion/logging/AlLogging;", "", "()V", "entries", "Lio/reactivex/Observable;", "Lcom/allegion/logging/entry/IAlEntry;", "getEntries$annotations", "getEntries", "()Lio/reactivex/Observable;", "events", "Lio/reactivex/subjects/Subject;", "properties", "", "Lcom/allegion/logging/property/AlProperty;", "getProperties$annotations", "getProperties", "()Ljava/util/Set;", "publish", "", "T", "entry", "(Lcom/allegion/logging/entry/IAlEntry;)V", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlLogging {

    @NotNull
    public static final AlLogging INSTANCE = new AlLogging();

    @NotNull
    private static final Observable<IAlEntry> entries;

    @NotNull
    private static final Subject<IAlEntry> events;

    @NotNull
    private static final Set<AlProperty> properties;

    @JvmStatic
    public static /* synthetic */ void getEntries$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getProperties$annotations() {
    }

    private AlLogging() {
    }

    static {
        Subject<IAlEntry> serialized = PublishSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        events = serialized;
        Observable<IAlEntry> observableSerialize = serialized.serialize();
        Intrinsics.checkNotNullExpressionValue(observableSerialize, "serialize(...)");
        entries = observableSerialize;
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNull(setNewSetFromMap, "null cannot be cast to non-null type kotlin.collections.MutableSet<com.allegion.logging.property.AlProperty>");
        properties = TypeIntrinsics.asMutableSet(setNewSetFromMap);
    }

    @JvmStatic
    public static final <T extends IAlEntry> void publish(@NotNull T entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        events.onNext(entry);
    }

    @NotNull
    public static final Observable<IAlEntry> getEntries() {
        return entries;
    }

    @NotNull
    public static final Set<AlProperty> getProperties() {
        return properties;
    }
}
