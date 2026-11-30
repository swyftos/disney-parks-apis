package jj;

import cj.c;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import gj.i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u000fB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\tJQ\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Ljj/b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "key", "initializationVector", "<init>", "([B[B)V", "value", "g", "([B)[B", ResidentOffersDataFactory.EMPTY_STRING, "size", "d", "(I)[B", "data", "a", ResidentOffersDataFactory.EMPTY_STRING, "gzip", "originalSize", ResidentOffersDataFactory.EMPTY_STRING, "maxSize", "Lkotlin/Function1;", ResidentOffersDataFactory.EMPTY_STRING, "onMaxSizeExceeded", "b", "([BZLjava/lang/Integer;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)[B", "Ljava/io/ByteArrayOutputStream;", "Ljava/io/ByteArrayOutputStream;", "os", "Ljavax/crypto/spec/IvParameterSpec;", "Ljavax/crypto/spec/IvParameterSpec;", "e", "()Ljavax/crypto/spec/IvParameterSpec;", "ivSpec", "Ljavax/crypto/spec/SecretKeySpec;", "c", "Ljavax/crypto/spec/SecretKeySpec;", "f", "()Ljavax/crypto/spec/SecretKeySpec;", "keySpec", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSymmetricCryptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymmetricCryptor.kt\ncom/contentsquare/android/error/analysis/apierror/encryption/SymmetricCryptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ByteArrayOutputStream os;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final IvParameterSpec ivSpec;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final SecretKeySpec keySpec;

    public b(byte[] bArr, byte[] bArr2) {
        this.os = new ByteArrayOutputStream();
        this.keySpec = new SecretKeySpec(bArr == null ? d(16) : bArr, "AES");
        this.ivSpec = new IvParameterSpec(bArr2 == null ? d(16) : bArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ byte[] c(b bVar, byte[] bArr, boolean z, Integer num, Long l, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            function1 = null;
        }
        return bVar.b(bArr, z, num, l, function1);
    }

    private final byte[] d(int size) {
        byte[] bArr = new byte[size];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    private final byte[] g(byte[] value) {
        byte[] bArrA = null;
        if (value != null) {
            try {
                bArrA = i.a.a(value, this.os);
            } catch (IOException e) {
                new c("NetworkEventCompressor").h("Error while gzipping api error details : " + e);
                return null;
            } finally {
                this.os.reset();
            }
        }
        return bArrA;
    }

    @Nullable
    public final byte[] a(byte[] data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (data == null) {
            return null;
        }
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(1, this.keySpec, this.ivSpec);
        return cipher.doFinal(data);
    }

    @Nullable
    public final byte[] b(byte[] data, boolean gzip, Integer originalSize, Long maxSize, Function1<? super Integer, Unit> onMaxSizeExceeded) {
        if (data == null) {
            return null;
        }
        if ((maxSize == null || data.length <= maxSize.longValue()) && !Arrays.equals(data, ij.a.a.d())) {
            if (gzip) {
                data = g(data);
            }
            return a(data);
        }
        if (onMaxSizeExceeded != null) {
            onMaxSizeExceeded.invoke(Integer.valueOf(originalSize != null ? originalSize.intValue() : data.length));
        }
        return ij.a.a.d();
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final IvParameterSpec getIvSpec() {
        return this.ivSpec;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final SecretKeySpec getKeySpec() {
        return this.keySpec;
    }

    public /* synthetic */ b(byte[] bArr, byte[] bArr2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bArr, (i & 2) != 0 ? null : bArr2);
    }
}
