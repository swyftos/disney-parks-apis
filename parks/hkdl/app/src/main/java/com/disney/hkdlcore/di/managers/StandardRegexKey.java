package com.disney.hkdlcore.di.managers;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", C4Constants.LogDomain.DEFAULT, "name", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "Email", "MobileGetA2sReturnUrl", "MobileGetA2sAuthCodeJwt", "SttScannedFulfillmentLocation", "SttManualInputFulfillmentLocation", "ScannedVoucher", "ManualInputVoucher", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$Email;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$ManualInputVoucher;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$MobileGetA2sAuthCodeJwt;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$MobileGetA2sReturnUrl;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$ScannedVoucher;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$SttManualInputFulfillmentLocation;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey$SttScannedFulfillmentLocation;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class StandardRegexKey {
    public static final int $stable = 0;
    private final String name;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$Email;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Email extends StandardRegexKey {
        public static final int $stable = 0;
        public static final Email INSTANCE = new Email();

        private Email() {
            super("email", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$ManualInputVoucher;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ManualInputVoucher extends StandardRegexKey {
        public static final int $stable = 0;
        public static final ManualInputVoucher INSTANCE = new ManualInputVoucher();

        private ManualInputVoucher() {
            super("manualInputVoucher", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$MobileGetA2sAuthCodeJwt;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MobileGetA2sAuthCodeJwt extends StandardRegexKey {
        public static final int $stable = 0;
        public static final MobileGetA2sAuthCodeJwt INSTANCE = new MobileGetA2sAuthCodeJwt();

        private MobileGetA2sAuthCodeJwt() {
            super("mobileGetA2sAuthCodeJwt", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$MobileGetA2sReturnUrl;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MobileGetA2sReturnUrl extends StandardRegexKey {
        public static final int $stable = 0;
        public static final MobileGetA2sReturnUrl INSTANCE = new MobileGetA2sReturnUrl();

        private MobileGetA2sReturnUrl() {
            super("mobileGetA2sReturnUrl", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$ScannedVoucher;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ScannedVoucher extends StandardRegexKey {
        public static final int $stable = 0;
        public static final ScannedVoucher INSTANCE = new ScannedVoucher();

        private ScannedVoucher() {
            super("scannedVoucher", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$SttManualInputFulfillmentLocation;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class SttManualInputFulfillmentLocation extends StandardRegexKey {
        public static final int $stable = 0;
        public static final SttManualInputFulfillmentLocation INSTANCE = new SttManualInputFulfillmentLocation();

        private SttManualInputFulfillmentLocation() {
            super("sttManualInputFulfillmentLocation", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/di/managers/StandardRegexKey$SttScannedFulfillmentLocation;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class SttScannedFulfillmentLocation extends StandardRegexKey {
        public static final int $stable = 0;
        public static final SttScannedFulfillmentLocation INSTANCE = new SttScannedFulfillmentLocation();

        private SttScannedFulfillmentLocation() {
            super("sttScannedFulfillmentLocation", null);
        }
    }

    public /* synthetic */ StandardRegexKey(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getName() {
        return this.name;
    }

    private StandardRegexKey(String str) {
        this.name = str;
    }
}
