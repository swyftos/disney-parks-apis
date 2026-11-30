package com.disney.wdpro.ma.orion.domain.repositories.entitlement;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.crypto.MACryptoResult;
import com.disney.wdpro.ma.crypto.MACryptoWorker;
import com.disney.wdpro.ma.crypto.workers.MAAESCryptoWorker;
import com.disney.wdpro.ma.crypto.workers.MARSACryptoWorker;
import java.nio.charset.Charset;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper;", "", "Lcom/disney/wdpro/ma/crypto/workers/MARSACryptoWorker;", "rsaEncryptionWorker", "Lcom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker;", "aesEncryptionWorker", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/crypto/workers/MARSACryptoWorker;Lcom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker;Lcom/disney/wdpro/analytics/o;)V", "", "rsaPublicKeyString", "plainText", "Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper$OrionHybridEncryptionPair;", "hybridEncrypt", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper$OrionHybridEncryptionPair;", "Lcom/disney/wdpro/ma/crypto/workers/MARSACryptoWorker;", "Lcom/disney/wdpro/ma/crypto/workers/MAAESCryptoWorker;", "Lcom/disney/wdpro/analytics/o;", "OrionHybridEncryptionPair", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEncryptionHelper {

    @NotNull
    private final MAAESCryptoWorker aesEncryptionWorker;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MARSACryptoWorker rsaEncryptionWorker;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionEncryptionHelper$OrionHybridEncryptionPair;", "", "aesKey", "", "cipherText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAesKey", "()Ljava/lang/String;", "getCipherText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionHybridEncryptionPair {

        @NotNull
        private final String aesKey;

        @NotNull
        private final String cipherText;

        public OrionHybridEncryptionPair(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "aesKey");
            Intrinsics.checkNotNullParameter(str2, "cipherText");
            this.aesKey = str;
            this.cipherText = str2;
        }

        public static /* synthetic */ OrionHybridEncryptionPair copy$default(OrionHybridEncryptionPair orionHybridEncryptionPair, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionHybridEncryptionPair.aesKey;
            }
            if ((i & 2) != 0) {
                str2 = orionHybridEncryptionPair.cipherText;
            }
            return orionHybridEncryptionPair.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAesKey() {
            return this.aesKey;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCipherText() {
            return this.cipherText;
        }

        @NotNull
        public final OrionHybridEncryptionPair copy(@NotNull String aesKey, @NotNull String cipherText) {
            Intrinsics.checkNotNullParameter(aesKey, "aesKey");
            Intrinsics.checkNotNullParameter(cipherText, "cipherText");
            return new OrionHybridEncryptionPair(aesKey, cipherText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionHybridEncryptionPair)) {
                return false;
            }
            OrionHybridEncryptionPair orionHybridEncryptionPair = (OrionHybridEncryptionPair) other;
            return Intrinsics.areEqual(this.aesKey, orionHybridEncryptionPair.aesKey) && Intrinsics.areEqual(this.cipherText, orionHybridEncryptionPair.cipherText);
        }

        @NotNull
        public final String getAesKey() {
            return this.aesKey;
        }

        @NotNull
        public final String getCipherText() {
            return this.cipherText;
        }

        public int hashCode() {
            return (this.aesKey.hashCode() * 31) + this.cipherText.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionHybridEncryptionPair(aesKey=" + this.aesKey + ", cipherText=" + this.cipherText + ")";
        }
    }

    @Inject
    public OrionEncryptionHelper(@NotNull MARSACryptoWorker mARSACryptoWorker, @NotNull MAAESCryptoWorker mAAESCryptoWorker, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mARSACryptoWorker, "rsaEncryptionWorker");
        Intrinsics.checkNotNullParameter(mAAESCryptoWorker, "aesEncryptionWorker");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.rsaEncryptionWorker = mARSACryptoWorker;
        this.aesEncryptionWorker = mAAESCryptoWorker;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final OrionHybridEncryptionPair hybridEncrypt(@NotNull String rsaPublicKeyString, @NotNull String plainText) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(rsaPublicKeyString, "rsaPublicKeyString");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        RSAPublicKey rSAPublicKeyCreatePublicKeyFromString = this.rsaEncryptionWorker.createPublicKeyFromString(rsaPublicKeyString);
        SecretKey secretKeyGenerateKey = MAAESCryptoWorker.Companion.generateKey(128);
        MARSACryptoWorker mARSACryptoWorker = this.rsaEncryptionWorker;
        byte[] encoded = secretKeyGenerateKey.getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        MACryptoResult.Success successEncrypt$default = MACryptoWorker.encrypt$default(mARSACryptoWorker, rSAPublicKeyCreatePublicKeyFromString, (AlgorithmParameterSpec) null, encoded, 2, (Object) null);
        String str2 = "";
        if (successEncrypt$default instanceof MACryptoResult.Success) {
            byte[] bArrEncode = Base64.getEncoder().encode((byte[]) successEncrypt$default.getData());
            Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
            str = new String(bArrEncode, Charsets.UTF_8);
        } else {
            if (!(successEncrypt$default instanceof MACryptoResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((MACryptoResult.Error) successEncrypt$default).getException());
            str = "";
        }
        MAAESCryptoWorker mAAESCryptoWorker = this.aesEncryptionWorker;
        Charset charset = Charsets.UTF_8;
        byte[] bytes = plainText.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        MACryptoResult.Success successEncrypt = mAAESCryptoWorker.encrypt(secretKeyGenerateKey, new GCMParameterSpec(128, this.aesEncryptionWorker.getInitVector()), bytes);
        if (successEncrypt instanceof MACryptoResult.Success) {
            byte[] bArrEncode2 = Base64.getEncoder().encode(ArraysKt.plus(this.aesEncryptionWorker.getInitVector(), (byte[]) successEncrypt.getData()));
            Intrinsics.checkNotNullExpressionValue(bArrEncode2, "encode(...)");
            str2 = new String(bArrEncode2, charset);
        } else {
            if (!(successEncrypt instanceof MACryptoResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((MACryptoResult.Error) successEncrypt).getException());
        }
        return new OrionHybridEncryptionPair(str, str2);
    }
}
