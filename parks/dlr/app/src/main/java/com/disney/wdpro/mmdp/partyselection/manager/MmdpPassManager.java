package com.disney.wdpro.mmdp.partyselection.manager;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H¦@¢\u0006\u0002\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;", "", "init", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult;", "flowType", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "(Lcom/disney/wdpro/mmdp/common/model/FlowType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletePassList", "", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "getSelectedPasses", "onPassEvent", "", "passEvent", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "saveAllPasses", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "PassEvent", "InitializationResult", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpPassManager {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult;", "", "<init>", "()V", "Successful", "SuccessfulWithWarnings", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult$Successful;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult$SuccessfulWithWarnings;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class InitializationResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult$Successful;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class Successful extends InitializationResult {

            @NotNull
            public static final Successful INSTANCE = new Successful();

            private Successful() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult$SuccessfulWithWarnings;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SuccessfulWithWarnings extends InitializationResult {

            @NotNull
            public static final SuccessfulWithWarnings INSTANCE = new SuccessfulWithWarnings();

            private SuccessfulWithWarnings() {
                super(null);
            }
        }

        public /* synthetic */ InitializationResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private InitializationResult() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "", "<init>", "()V", "PassSelected", "PassUnselected", "PassSelectedForThemeChange", "PassThemeChanged", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassSelected;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassSelectedForThemeChange;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassThemeChanged;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassUnselected;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class PassEvent {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassSelected;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "passId", "", "<init>", "(Ljava/lang/String;)V", "getPassId", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class PassSelected extends PassEvent {

            @NotNull
            private final String passId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PassSelected(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "passId");
                this.passId = str;
            }

            @NotNull
            public final String getPassId() {
                return this.passId;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassSelectedForThemeChange;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "passId", "", "<init>", "(Ljava/lang/String;)V", "getPassId", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class PassSelectedForThemeChange extends PassEvent {

            @NotNull
            private final String passId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PassSelectedForThemeChange(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "passId");
                this.passId = str;
            }

            @NotNull
            public final String getPassId() {
                return this.passId;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassThemeChanged;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "themeId", "", "<init>", "(Ljava/lang/String;)V", "getThemeId", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class PassThemeChanged extends PassEvent {

            @NotNull
            private final String themeId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PassThemeChanged(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "themeId");
                this.themeId = str;
            }

            @NotNull
            public final String getThemeId() {
                return this.themeId;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent$PassUnselected;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "passId", "", "<init>", "(Ljava/lang/String;)V", "getPassId", "()Ljava/lang/String;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class PassUnselected extends PassEvent {

            @NotNull
            private final String passId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PassUnselected(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "passId");
                this.passId = str;
            }

            @NotNull
            public final String getPassId() {
                return this.passId;
            }
        }

        public /* synthetic */ PassEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PassEvent() {
        }
    }

    @NotNull
    List<MmdpUiPass> getCompletePassList();

    @NotNull
    List<MmdpUiPass> getSelectedPasses();

    @Nullable
    Object init(@NotNull FlowType flowType, @NotNull Continuation<? super Result<? extends InitializationResult>> continuation);

    void onPassEvent(@NotNull PassEvent passEvent);

    @Nullable
    Object saveAllPasses(@NotNull Continuation<? super Result<String>> continuation);
}
