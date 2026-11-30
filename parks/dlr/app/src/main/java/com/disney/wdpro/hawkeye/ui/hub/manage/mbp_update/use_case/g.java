package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case;

import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g;", "", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class g {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends g {
        public static final int $stable = 0;

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateScreenParams", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SoftwareUpdateNeeded extends g {
        public static final int $stable = 0;

        @NotNull
        private final HawkeyeOtaUpdateScreenConfig updateScreenParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SoftwareUpdateNeeded(@NotNull HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeOtaUpdateScreenConfig, "updateScreenParams");
            this.updateScreenParams = hawkeyeOtaUpdateScreenConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeOtaUpdateScreenConfig getUpdateScreenParams() {
            return this.updateScreenParams;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SoftwareUpdateNeeded) && Intrinsics.areEqual(this.updateScreenParams, ((SoftwareUpdateNeeded) other).updateScreenParams);
        }

        public int hashCode() {
            return this.updateScreenParams.hashCode();
        }

        @NotNull
        public String toString() {
            return "SoftwareUpdateNeeded(updateScreenParams=" + this.updateScreenParams + ")";
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private g() {
    }
}
