package com.disney.dpep_badge_counter;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeCountProviding;", C4Constants.LogDomain.DEFAULT, "startObserving", C4Constants.LogDomain.DEFAULT, "onUpdate", "Lkotlin/Function1;", "Lcom/disney/dpep_badge_counter/BadgeCountData;", "stopObserving", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BadgeCountProviding {
    void startObserving(@NotNull Function1<? super BadgeCountData, Unit> onUpdate);

    void stopObserving();
}
