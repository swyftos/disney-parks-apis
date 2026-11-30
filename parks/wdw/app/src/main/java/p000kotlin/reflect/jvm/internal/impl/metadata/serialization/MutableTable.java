package p000kotlin.reflect.jvm.internal.impl.metadata.serialization;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MutableTable<Element extends GeneratedMessageLite.Builder<?, Element>, Table extends GeneratedMessageLite, TableBuilder extends GeneratedMessageLite.Builder<Table, TableBuilder>> {

    @NotNull
    private final Interner<TableElementWrapper<Element>> interner;

    public final int get(@NotNull Element element) {
        Intrinsics.checkNotNullParameter(element, AnalyticsAttribute.TYPE_ATTRIBUTE);
        return this.interner.intern(new TableElementWrapper<>(element));
    }
}
