package com.disney.wdpro.hawkeye.headless.api.usecases;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zt.HawkeyeDeviceWithTokenExpirationDate;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d$a;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d$b;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d {

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.usecases.d$a, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/d$a;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "", "Lzt/g;", "deviceWithTokenExpirationList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DevicesWithTokensExpiring extends d {

        @NotNull
        private final List<HawkeyeDeviceWithTokenExpirationDate> deviceWithTokenExpirationList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DevicesWithTokensExpiring(@NotNull List<HawkeyeDeviceWithTokenExpirationDate> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "deviceWithTokenExpirationList");
            this.deviceWithTokenExpirationList = list;
        }

        @NotNull
        public final List<HawkeyeDeviceWithTokenExpirationDate> a() {
            return this.deviceWithTokenExpirationList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DevicesWithTokensExpiring) && Intrinsics.areEqual(this.deviceWithTokenExpirationList, ((DevicesWithTokensExpiring) other).deviceWithTokenExpirationList);
        }

        public int hashCode() {
            return this.deviceWithTokenExpirationList.hashCode();
        }

        @NotNull
        public String toString() {
            return "DevicesWithTokensExpiring(deviceWithTokenExpirationList=" + this.deviceWithTokenExpirationList + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/d$b;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "<init>", "()V", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends d {

        @NotNull
        public static final b INSTANCE = new b();

        private b() {
            super(null);
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d() {
    }
}
