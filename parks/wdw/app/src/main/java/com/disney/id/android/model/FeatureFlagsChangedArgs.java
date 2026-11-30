package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005HÆ\u0003JE\u0010\u000e\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003j\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/FeatureFlagsChangedArgs;", C4Constants.LogDomain.DEFAULT, "old", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/FeatureFlags;", "new", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getOld", "()Ljava/util/Map;", "getNew", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class FeatureFlagsChangedArgs {

    @Nullable
    private final Map<String, Object> new;

    @Nullable
    private final Map<String, Object> old;

    public FeatureFlagsChangedArgs(@Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2) {
        this.old = map;
        this.new = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeatureFlagsChangedArgs copy$default(FeatureFlagsChangedArgs featureFlagsChangedArgs, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = featureFlagsChangedArgs.old;
        }
        if ((i & 2) != 0) {
            map2 = featureFlagsChangedArgs.new;
        }
        return featureFlagsChangedArgs.copy(map, map2);
    }

    @Nullable
    public final Map<String, Object> component1() {
        return this.old;
    }

    @Nullable
    public final Map<String, Object> component2() {
        return this.new;
    }

    @NotNull
    public final FeatureFlagsChangedArgs copy(@Nullable Map<String, ? extends Object> old, @Nullable Map<String, ? extends Object> map) {
        return new FeatureFlagsChangedArgs(old, map);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlagsChangedArgs)) {
            return false;
        }
        FeatureFlagsChangedArgs featureFlagsChangedArgs = (FeatureFlagsChangedArgs) other;
        return Intrinsics.areEqual(this.old, featureFlagsChangedArgs.old) && Intrinsics.areEqual(this.new, featureFlagsChangedArgs.new);
    }

    @Nullable
    public final Map<String, Object> getNew() {
        return this.new;
    }

    @Nullable
    public final Map<String, Object> getOld() {
        return this.old;
    }

    public int hashCode() {
        Map<String, Object> map = this.old;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.new;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FeatureFlagsChangedArgs(old=" + this.old + ", new=" + this.new + ")";
    }
}
