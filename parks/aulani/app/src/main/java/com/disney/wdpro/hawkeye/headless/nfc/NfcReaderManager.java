package com.disney.wdpro.hawkeye.headless.nfc;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcReaderManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager;", "", "attach", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState;", "isNfcEnabled", "", "Config", "NfcErrorState", "NfcScannerAttachmentState", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface NfcReaderManager {
    NfcScannerAttachmentState attach();

    boolean isNfcEnabled();

    /* JADX INFO: compiled from: NfcReaderManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$Config;", "", "autoLifecycle", "", "nfcTagDecoder", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;", "(ZLcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;)V", "getAutoLifecycle", "()Z", "getNfcTagDecoder", "()Lcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Config {
        private final boolean autoLifecycle;
        private final NfcTagDecoder nfcTagDecoder;

        /* JADX WARN: Illegal instructions before constructor call */
        public Config() {
            NfcTagDecoder nfcTagDecoder = null;
            this(false, nfcTagDecoder, 3, nfcTagDecoder);
        }

        public static /* synthetic */ Config copy$default(Config config, boolean z, NfcTagDecoder nfcTagDecoder, int i, Object obj) {
            if ((i & 1) != 0) {
                z = config.autoLifecycle;
            }
            if ((i & 2) != 0) {
                nfcTagDecoder = config.nfcTagDecoder;
            }
            return config.copy(z, nfcTagDecoder);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getAutoLifecycle() {
            return this.autoLifecycle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final NfcTagDecoder getNfcTagDecoder() {
            return this.nfcTagDecoder;
        }

        public final Config copy(boolean autoLifecycle, NfcTagDecoder nfcTagDecoder) {
            Intrinsics.checkNotNullParameter(nfcTagDecoder, "nfcTagDecoder");
            return new Config(autoLifecycle, nfcTagDecoder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.autoLifecycle == config.autoLifecycle && Intrinsics.areEqual(this.nfcTagDecoder, config.nfcTagDecoder);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.autoLifecycle;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.nfcTagDecoder.hashCode();
        }

        public String toString() {
            return "Config(autoLifecycle=" + this.autoLifecycle + ", nfcTagDecoder=" + this.nfcTagDecoder + ')';
        }

        public Config(boolean z, NfcTagDecoder nfcTagDecoder) {
            Intrinsics.checkNotNullParameter(nfcTagDecoder, "nfcTagDecoder");
            this.autoLifecycle = z;
            this.nfcTagDecoder = nfcTagDecoder;
        }

        public final boolean getAutoLifecycle() {
            return this.autoLifecycle;
        }

        public /* synthetic */ Config(boolean z, NfcDefaultTagDecoder nfcDefaultTagDecoder, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? new NfcDefaultTagDecoder() : nfcDefaultTagDecoder);
        }

        public final NfcTagDecoder getNfcTagDecoder() {
            return this.nfcTagDecoder;
        }
    }

    /* JADX INFO: compiled from: NfcReaderManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState;", "", "()V", "Failure", "Success", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState$Success;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState$Failure;", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static abstract class NfcScannerAttachmentState {
        public /* synthetic */ NfcScannerAttachmentState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: NfcReaderManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState$Success;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState;", "scanner", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner;", "(Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner;)V", "getScanner", "()Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final /* data */ class Success extends NfcScannerAttachmentState {
            private final NfcScanner scanner;

            public static /* synthetic */ Success copy$default(Success success, NfcScanner nfcScanner, int i, Object obj) {
                if ((i & 1) != 0) {
                    nfcScanner = success.scanner;
                }
                return success.copy(nfcScanner);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final NfcScanner getScanner() {
                return this.scanner;
            }

            public final Success copy(NfcScanner scanner) {
                Intrinsics.checkNotNullParameter(scanner, "scanner");
                return new Success(scanner);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.scanner, ((Success) other).scanner);
            }

            public int hashCode() {
                return this.scanner.hashCode();
            }

            public String toString() {
                return "Success(scanner=" + this.scanner + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(NfcScanner nfcScanner) {
                super(null);
                Intrinsics.checkNotNullParameter(nfcScanner, "scanner");
                this.scanner = nfcScanner;
            }

            public final NfcScanner getScanner() {
                return this.scanner;
            }
        }

        private NfcScannerAttachmentState() {
        }

        /* JADX INFO: compiled from: NfcReaderManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState$Failure;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState;", "error", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;", "(Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;)V", "getError", "()Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final /* data */ class Failure extends NfcScannerAttachmentState {
            private final NfcErrorState error;

            public static /* synthetic */ Failure copy$default(Failure failure, NfcErrorState nfcErrorState, int i, Object obj) {
                if ((i & 1) != 0) {
                    nfcErrorState = failure.error;
                }
                return failure.copy(nfcErrorState);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final NfcErrorState getError() {
                return this.error;
            }

            public final Failure copy(NfcErrorState error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failure(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Failure(error=" + this.error + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(NfcErrorState nfcErrorState) {
                super(null);
                Intrinsics.checkNotNullParameter(nfcErrorState, "error");
                this.error = nfcErrorState;
            }

            public final NfcErrorState getError() {
                return this.error;
            }
        }
    }

    /* JADX INFO: compiled from: NfcReaderManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;", "", "()V", "NfcAdapterNotFound", "NfcNotEnabled", "NfcUnknownState", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState$NfcNotEnabled;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState$NfcAdapterNotFound;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState$NfcUnknownState;", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static abstract class NfcErrorState {
        public /* synthetic */ NfcErrorState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private NfcErrorState() {
        }

        /* JADX INFO: compiled from: NfcReaderManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState$NfcNotEnabled;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;", "()V", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class NfcNotEnabled extends NfcErrorState {
            public static final NfcNotEnabled INSTANCE = new NfcNotEnabled();

            private NfcNotEnabled() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: NfcReaderManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState$NfcAdapterNotFound;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;", "()V", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class NfcAdapterNotFound extends NfcErrorState {
            public static final NfcAdapterNotFound INSTANCE = new NfcAdapterNotFound();

            private NfcAdapterNotFound() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: NfcReaderManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState$NfcUnknownState;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcErrorState;", "()V", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class NfcUnknownState extends NfcErrorState {
            public static final NfcUnknownState INSTANCE = new NfcUnknownState();

            private NfcUnknownState() {
                super(null);
            }
        }
    }
}
