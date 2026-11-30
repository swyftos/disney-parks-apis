package apptentive.com.android.feedback.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0017\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003HÆ\u0003J!\u0010\t\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/model/IntegrationConfigItem;", "", "contents", "", "", "(Ljava/util/Map;)V", "getContents", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IntegrationConfigItem {

    @NotNull
    private final Map<String, Object> contents;

    /* JADX WARN: Illegal instructions before constructor call */
    public IntegrationConfigItem() {
        Map map = null;
        this(map, 1, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IntegrationConfigItem copy$default(IntegrationConfigItem integrationConfigItem, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = integrationConfigItem.contents;
        }
        return integrationConfigItem.copy(map);
    }

    @NotNull
    public final Map<String, Object> component1() {
        return this.contents;
    }

    @NotNull
    public final IntegrationConfigItem copy(@NotNull Map<String, ? extends Object> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        return new IntegrationConfigItem(contents);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IntegrationConfigItem) && Intrinsics.areEqual(this.contents, ((IntegrationConfigItem) other).contents);
    }

    @NotNull
    public final Map<String, Object> getContents() {
        return this.contents;
    }

    public int hashCode() {
        return this.contents.hashCode();
    }

    @NotNull
    public String toString() {
        return "IntegrationConfigItem(contents=" + this.contents + ')';
    }

    public IntegrationConfigItem(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "contents");
        this.contents = map;
    }

    public /* synthetic */ IntegrationConfigItem(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map);
    }
}
