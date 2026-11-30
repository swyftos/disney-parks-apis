package q10;

import com.disney.wdpro.dash.dash_secure.a0;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001c¨\u0006\u001d"}, d2 = {"Lq10/b;", "Lcom/disney/wdpro/dash/dash_secure/a0;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "Lq10/c;", "channelHelper", "<init>", "(Lq10/c;)V", "", "metaId", "", "setChannel", "(Ljava/lang/String;)V", "", "isEnabled", "setEnabled", "(Z)V", "Lcom/disney/wdpro/dash/dash_secure/a0$b;", "subscriber", "model", "a", "(Lcom/disney/wdpro/dash/dash_secure/a0$b;Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;)V", "status", "setReplicatorStatus", "(Lcom/disney/wdpro/dash/dash_secure/a0$b;Ljava/lang/String;)V", "isValid", "isValidDTO", "recordReplicatorFailed", "()V", "Lq10/c;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b implements a0<ThemeableHeaderDataDTO> {
    private final c channelHelper;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a0.b.values().length];
            try {
                iArr[a0.b.COMMONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a0.b.APP_INSTANCE_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a0.b.SECURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public b(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "channelHelper");
        this.channelHelper = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void logUpdate(a0.b subscriber, ThemeableHeaderDataDTO model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        int i = a.$EnumSwitchMapping$0[subscriber.ordinal()];
        if (i == 1) {
            this.channelHelper.h("common", model);
        } else if (i == 2) {
            this.channelHelper.h("appInstanceId", model);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.channelHelper.h("secure", model);
        }
    }

    public void isValidDTO(boolean isValid) {
        this.channelHelper.u(isValid);
    }

    public void recordReplicatorFailed() {
        this.channelHelper.k();
    }

    public void setChannel(String metaId) {
        Intrinsics.checkNotNullParameter(metaId, "metaId");
        this.channelHelper.q(metaId);
    }

    public void setEnabled(boolean isEnabled) {
        this.channelHelper.s(isEnabled);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void setReplicatorStatus(a0.b subscriber, String status) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(status, "status");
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
