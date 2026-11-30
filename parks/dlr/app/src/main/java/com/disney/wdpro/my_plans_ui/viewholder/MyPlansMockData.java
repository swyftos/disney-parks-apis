package com.disney.wdpro.my_plans_ui.viewholder;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/viewholder/MyPlansMockData;", "Ljava/io/Serializable;", "todayPlansToggleEnabled", "", "<init>", "(Z)V", "getTodayPlansToggleEnabled", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MyPlansMockData implements Serializable {
    private final boolean todayPlansToggleEnabled;

    public MyPlansMockData() {
        this(false, 1, null);
    }

    public static /* synthetic */ MyPlansMockData copy$default(MyPlansMockData myPlansMockData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = myPlansMockData.todayPlansToggleEnabled;
        }
        return myPlansMockData.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getTodayPlansToggleEnabled() {
        return this.todayPlansToggleEnabled;
    }

    @NotNull
    public final MyPlansMockData copy(boolean todayPlansToggleEnabled) {
        return new MyPlansMockData(todayPlansToggleEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MyPlansMockData) && this.todayPlansToggleEnabled == ((MyPlansMockData) other).todayPlansToggleEnabled;
    }

    public final boolean getTodayPlansToggleEnabled() {
        return this.todayPlansToggleEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.todayPlansToggleEnabled);
    }

    @NotNull
    public String toString() {
        return "MyPlansMockData(todayPlansToggleEnabled=" + this.todayPlansToggleEnabled + ")";
    }

    public MyPlansMockData(boolean z) {
        this.todayPlansToggleEnabled = z;
    }

    public /* synthetic */ MyPlansMockData(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
