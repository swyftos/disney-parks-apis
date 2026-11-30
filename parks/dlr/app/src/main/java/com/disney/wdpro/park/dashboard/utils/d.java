package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.dash.dash_secure.d0;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/park/dashboard/utils/d;", "Lcom/disney/wdpro/dash/dash_secure/d0;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "Lcom/disney/wdpro/park/dashboard/utils/e;", "channelHelper", "<init>", "(Lcom/disney/wdpro/park/dashboard/utils/e;)V", "", "metaId", "", "setChannel", "(Ljava/lang/String;)V", "", "isEnabled", "setEnabled", "(Z)V", "Lcom/disney/wdpro/dash/dash_secure/d0$b;", "subscriber", "model", "a", "(Lcom/disney/wdpro/dash/dash_secure/d0$b;Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;)V", com.disney.wdpro.park.analytics.a.STATUS, "setReplicatorStatus", "(Lcom/disney/wdpro/dash/dash_secure/d0$b;Ljava/lang/String;)V", "isValid", "isValidDTO", "recordReplicatorFailed", "()V", "Lcom/disney/wdpro/park/dashboard/utils/e;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements d0<ThemeableHeaderDataDTO> {
    public static final int $stable = 8;

    @NotNull
    private final e channelHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[d0.b.values().length];
            try {
                iArr[d0.b.COMMONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.b.APP_INSTANCE_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.b.SECURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public d(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "channelHelper");
        this.channelHelper = eVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void logUpdate(@NotNull d0.b subscriber, @Nullable ThemeableHeaderDataDTO model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        int i = a.$EnumSwitchMapping$0[subscriber.ordinal()];
        if (i == 1) {
            this.channelHelper.h(e.COMMONS, model);
        } else if (i == 2) {
            this.channelHelper.h(e.APP_INSTANCE_ID, model);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.channelHelper.h(e.SECURE, model);
        }
    }

    public void isValidDTO(boolean isValid) {
        this.channelHelper.u(isValid);
    }

    public void recordReplicatorFailed() {
        this.channelHelper.k();
    }

    public void setChannel(@NotNull String metaId) {
        Intrinsics.checkNotNullParameter(metaId, "metaId");
        this.channelHelper.q(metaId);
    }

    public void setEnabled(boolean isEnabled) {
        this.channelHelper.s(isEnabled);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void setReplicatorStatus(@NotNull d0.b subscriber, @NotNull String status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(status, com.disney.wdpro.park.analytics.a.STATUS);
        int i = a.$EnumSwitchMapping$0[subscriber.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.channelHelper.o(status);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.channelHelper.t(status);
            }
        }
    }
}
