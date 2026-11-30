package jj;

import android.util.Base64;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ljj/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lvi/b;", "libraryInterface", ResidentOffersDataFactory.EMPTY_STRING, "privateKey", "<init>", "(Lvi/b;[B)V", "data", "a", "([B)[B", "Lvi/b;", "Ljava/security/PrivateKey;", "b", "Ljava/security/PrivateKey;", "c", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final PrivateKey privateKey;

    public a(vi.b bVar, byte[] bArr) throws InvalidKeySpecException {
        PrivateKey privateKeyGeneratePrivate;
        Intrinsics.checkNotNullParameter(bVar, "libraryInterface");
        this.libraryInterface = bVar;
        if (bArr != null) {
            privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(bArr, 0)));
        } else {
            privateKeyGeneratePrivate = null;
        }
        this.privateKey = privateKeyGeneratePrivate;
    }

    @Nullable
    public final byte[] a(byte[] data) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        zi.b configuration = this.libraryInterface.getConfiguration();
        String encryptionPublicKey = (configuration == null || (projectConfigurationB = configuration.b()) == null) ? null : projectConfigurationB.getEncryptionPublicKey();
        if (encryptionPublicKey == null || data == null) {
            return null;
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(encryptionPublicKey, 0))), new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
        return cipher.doFinal(data);
    }

    public /* synthetic */ a(vi.b bVar, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i & 2) != 0 ? null : bArr);
    }
}
