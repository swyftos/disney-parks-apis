package lj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Llj/c;", ResidentOffersDataFactory.EMPTY_STRING, "Ljj/b;", "symmetricCryptor", "Ljj/a;", "asymmetricCryptor", "Lvi/b;", "libraryInterface", "<init>", "(Ljj/b;Ljj/a;Lvi/b;)V", ResidentOffersDataFactory.EMPTY_STRING, "details", "b", "([B)[B", "Lwi/b;", "rawEvent", "a", "(Lwi/b;)Lwi/b;", "Ljj/b;", "Ljj/a;", "c", "Lvi/b;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final jj.b symmetricCryptor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final jj.a asymmetricCryptor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final vi.b libraryInterface;

    public c(jj.b bVar, jj.a aVar, vi.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(aVar, "asymmetricCryptor");
        Intrinsics.checkNotNullParameter(bVar2, "libraryInterface");
        this.symmetricCryptor = bVar;
        this.asymmetricCryptor = aVar;
        this.libraryInterface = bVar2;
    }

    private final byte[] b(byte[] details) {
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "…".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        if (!Arrays.equals(details, bytes)) {
            byte[] bytes2 = ResidentOffersDataFactory.EMPTY_STRING.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            if (!Arrays.equals(details, bytes2)) {
                return this.symmetricCryptor.a(details);
            }
        }
        return details;
    }

    @NotNull
    public final wi.b a(wi.b rawEvent) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Integer encryptionPublicKeyId;
        Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
        byte[] bArrB = b(rawEvent.getRequestBody());
        byte[] bArrB2 = b(rawEvent.getResponseBody());
        byte[] bArrB3 = b(rawEvent.getCustomRequestHeaders());
        byte[] bArrB4 = b(rawEvent.getCustomResponseHeaders());
        byte[] bArrB5 = b(rawEvent.getQueryParameters());
        byte[] iv = this.symmetricCryptor.getIvSpec().getIV();
        byte[] bArrA = this.asymmetricCryptor.a(this.symmetricCryptor.getKeySpec().getEncoded());
        zi.b configuration = this.libraryInterface.getConfiguration();
        return wi.b.b(rawEvent, 0L, null, null, 0, 0L, 0L, bArrB, null, bArrB2, null, null, null, bArrB3, bArrB4, bArrB5, iv, bArrA, Long.valueOf((configuration == null || (projectConfigurationB = configuration.b()) == null || (encryptionPublicKeyId = projectConfigurationB.getEncryptionPublicKeyId()) == null) ? 0L : encryptionPublicKeyId.intValue()), null, null, null, null, null, null, null, null, null, null, 268177087, null);
    }
}
