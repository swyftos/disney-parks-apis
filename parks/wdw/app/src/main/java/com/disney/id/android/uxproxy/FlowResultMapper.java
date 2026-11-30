package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.FlowResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/uxproxy/FlowResultMapper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "mapSuccess", "Lcom/disney/id/android/bridge/FlowResult;", "flowType", "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", UXProxyConstants.FlowControl.ACCOUNT_CREATED_KEY, C4Constants.LogDomain.DEFAULT, "mapCancellation", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FlowResultMapper {
    public static final int $stable = 0;

    @NotNull
    public static final FlowResultMapper INSTANCE = new FlowResultMapper();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LaunchDSLFlow.values().length];
            try {
                iArr[LaunchDSLFlow.IDENTITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LaunchDSLFlow.PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LaunchDSLFlow.REAUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LaunchDSLFlow.EMAIL_VERIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LaunchDSLFlow.NEWSLETTERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LaunchDSLFlow.PPU.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FlowResultMapper() {
    }

    public static /* synthetic */ FlowResult mapSuccess$default(FlowResultMapper flowResultMapper, LaunchDSLFlow launchDSLFlow, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return flowResultMapper.mapSuccess(launchDSLFlow, z);
    }

    @NotNull
    public final FlowResult mapCancellation(@NotNull LaunchDSLFlow flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return new FlowResult.UserCancelled(flowType.getValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final FlowResult mapSuccess(@NotNull LaunchDSLFlow flowType, boolean accountCreated) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        switch (WhenMappings.$EnumSwitchMapping$0[flowType.ordinal()]) {
            case 1:
                return accountCreated ? FlowResult.RegisterSuccess.INSTANCE : FlowResult.LoginSuccess.INSTANCE;
            case 2:
                return FlowResult.ProfileSuccess.INSTANCE;
            case 3:
                return FlowResult.ReauthSuccess.INSTANCE;
            case 4:
                return FlowResult.EmailVerificationSuccess.INSTANCE;
            case 5:
                return new FlowResult.UserCancelled(flowType.getValue());
            case 6:
                return new FlowResult.UserCancelled(flowType.getValue());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
