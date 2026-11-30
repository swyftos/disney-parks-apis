package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.BitOperation;
import com.assaabloy.seos.access.internal.util.ByteUtils;
import com.assaabloy.seos.access.internal.util.DataValidator;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class AuthenticationKeysetFlags extends KeysetFlags {
    private static final int DISABLE_LAST_AUTH_BIT = 0;
    private static final int OPTIONAL_BIT = 5;
    private static final int PSEUDO_RANDOM_MODE_BIT = 3;
    private static final int REQUIRE_BIOMETRICS = 6;
    private static final int REQUIRE_DYNAMIC_KEK = 3;
    private static final int REQUIRE_STATIC_KEK = 2;
    private static final int SECURE_MESSAGING_BIT = 7;

    public static class AkeBuilder extends KeysetFlags.Builder<AkeBuilder> {
        private Boolean disableLastAuthenticationInfo;
        private boolean secureMessagingRequired = true;
        private boolean dynamicKek = false;

        private boolean setAndTrue(Boolean bool) {
            return bool != null && bool.booleanValue();
        }

        public AuthenticationKeysetFlags build() throws IOException {
            FluentOutputStream fluentOutputStream = new FluentOutputStream();
            fluentOutputStream.write(BitOperation.asByte(BitOperation.setBit(BitOperation.setBit(commonFlags(KeysetFlags.KeyType.AUTHENTICATION_KEY_AKE), 4, true), 7, this.secureMessagingRequired)));
            fluentOutputStream.write(BitOperation.asByte(BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(0, 0, setAndTrue(this.disableLastAuthenticationInfo)), 1, true), 3, this.dynamicKek)));
            return new AuthenticationKeysetFlags(fluentOutputStream.toByteArray());
        }

        public AkeBuilder withDynamicKek(boolean z) {
            this.dynamicKek = z;
            return this;
        }

        public AkeBuilder withLastAuthenticationInfoDisabled() {
            this.disableLastAuthenticationInfo = Boolean.TRUE;
            return this;
        }

        public AkeBuilder withOptionalSecureMessaging() {
            this.secureMessagingRequired = false;
            return this;
        }
    }

    public static class Builder extends KeysetFlags.Builder<Builder> {
        private Short pseudoRandomCardData;
        private boolean disableLastAuthenticationInfo = false;
        private boolean optional = false;
        private boolean secureMessagingRequired = true;
        private boolean requireBiometrics = false;
        private KekMode kekMode = KekMode.NONE;

        private boolean requiresSecondByte() {
            return this.disableLastAuthenticationInfo || this.kekMode != KekMode.NONE || this.requireBiometrics;
        }

        public AuthenticationKeysetFlags build() throws IOException {
            FluentOutputStream fluentOutputStream = new FluentOutputStream();
            fluentOutputStream.write(BitOperation.asByte(BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(commonFlags(KeysetFlags.KeyType.AUTHENTICATION_KEY), 3, this.pseudoRandomCardData != null), 4, requiresSecondByte()), 5, this.optional), 7, this.secureMessagingRequired)));
            int bit = BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(BitOperation.setBit(0, 0, this.disableLastAuthenticationInfo), 2, this.kekMode == KekMode.STATIC), 3, this.kekMode == KekMode.DYNAMIC), 6, this.requireBiometrics);
            if (bit != 0) {
                fluentOutputStream.write(BitOperation.asByte(bit));
            }
            fluentOutputStream.write((byte) 0);
            Short sh2 = this.pseudoRandomCardData;
            if (sh2 != null) {
                fluentOutputStream.write(ByteUtils.shortToByteArray(sh2.shortValue()));
            }
            return new AuthenticationKeysetFlags(fluentOutputStream.toByteArray());
        }

        public Builder withBiometricsRequired() {
            this.requireBiometrics = true;
            return this;
        }

        public Builder withKekMode(KekMode kekMode) {
            DataValidator.notNull(kekMode, "kekMode");
            this.kekMode = kekMode;
            return this;
        }

        public Builder withLastAuthenticationInfoDisabled() {
            this.disableLastAuthenticationInfo = true;
            return this;
        }

        public Builder withOptional(boolean z) {
            this.optional = z;
            return this;
        }

        public Builder withOptionalSecureMessaging() {
            this.secureMessagingRequired = false;
            return this;
        }

        public Builder withPseudoRandomMode(short s) {
            this.pseudoRandomCardData = Short.valueOf(s);
            return this;
        }
    }

    public enum KekMode {
        STATIC,
        DYNAMIC,
        NONE
    }

    AuthenticationKeysetFlags(byte[] bArr) {
        super(bArr);
    }

    public static AuthenticationKeysetFlags fromKeysetData(byte[] bArr) {
        KeysetFlags.KeyType keyType = KeysetFlags.getKeyType(bArr);
        if (keyType != KeysetFlags.KeyType.AUTHENTICATION_KEY && keyType != KeysetFlags.KeyType.AUTHENTICATION_KEY_AKE) {
            throw new IllegalStateException("Invalid key type, key flags are not from an authentication key");
        }
        int i = 2;
        if (BitOperation.isBitSet(bArr[0], 4) && !BitOperation.isBitSet(bArr[1], 1)) {
            i = 3;
        }
        if (BitOperation.isBitSet(bArr[0], 3)) {
            i += 2;
        }
        return new AuthenticationKeysetFlags(Arrays.copyOf(bArr, i));
    }

    @Override // com.assaabloy.seos.access.domain.KeysetFlags
    public final byte[] encode() {
        byte[] bArrEncode = super.encode();
        if (!isAkeKey()) {
            bArrEncode[(BitOperation.isBitSet(this.flags[0], 4) ? 1 : 0) + 1] = 0;
        }
        return ArrayUtils.copy(bArrEncode);
    }

    public final byte[] encodeRaw() {
        return super.encode();
    }

    public final boolean isAkeKey() {
        return getKeyType() == KeysetFlags.KeyType.AUTHENTICATION_KEY_AKE;
    }

    public final boolean isBiometricsRequired() {
        return isSetInSecondByte(6);
    }

    public final boolean isDynamicKekRequired() {
        return isSetInSecondByte(3);
    }

    public final boolean isLastAuthenticationInfoDisabled() {
        return isSetInSecondByte(0);
    }

    public final boolean isOptional() {
        return BitOperation.isBitSet(this.flags[0], 5);
    }

    public final boolean isPseudoRandomMode() {
        return BitOperation.isBitSet(this.flags[0], 3);
    }

    public final boolean isSecureMessagingRequired() {
        return BitOperation.isBitSet(this.flags[0], 7);
    }

    public final boolean isStaticKekRequired() {
        return isSetInSecondByte(2);
    }

    public final KekMode kekMode() {
        if (isStaticKekRequired()) {
            return KekMode.STATIC;
        }
        return isDynamicKekRequired() ? KekMode.DYNAMIC : KekMode.NONE;
    }

    public final short pseudoRandomSeed() {
        if (!isPseudoRandomMode()) {
            throw new IllegalStateException("Trying to get pseudo-random seed from AuthenticationKeysetFlags without pseudo random mode");
        }
        byte[] bArr = this.flags;
        return ByteUtils.byteArrayToShort(Arrays.copyOfRange(bArr, bArr.length - 2, bArr.length));
    }
}
