package androidx.security.crypto;

import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t¨\u0006\r"}, d2 = {"MasterKey", "Landroidx/security/crypto/MasterKey;", "context", "Landroid/content/Context;", "keyAlias", ResidentOffersDataFactory.EMPTY_STRING, "keyScheme", "Landroidx/security/crypto/MasterKey$KeyScheme;", "authenticationRequired", ResidentOffersDataFactory.EMPTY_STRING, "userAuthenticationValidityDurationSeconds", ResidentOffersDataFactory.EMPTY_STRING, "requestStrongBoxBacked", "security-crypto-ktx_release"}, k = 2, mv = {1, 4, 2})
public final class MasterKeyKt {
    @NotNull
    public static final MasterKey MasterKey(@NotNull Context context, @NotNull String str, @NotNull MasterKey.KeyScheme keyScheme, boolean z, int i, boolean z2) throws GeneralSecurityException, IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "keyAlias");
        Intrinsics.checkNotNullParameter(keyScheme, "keyScheme");
        MasterKey masterKeyBuild = new MasterKey.Builder(context, str).setKeyScheme(keyScheme).setUserAuthenticationRequired(z, i).setRequestStrongBoxBacked(z2).build();
        Intrinsics.checkNotNullExpressionValue(masterKeyBuild, "MasterKey.Builder(contex…ngBoxBacked)\n    .build()");
        return masterKeyBuild;
    }

    public static /* synthetic */ MasterKey MasterKey$default(Context context, String str, MasterKey.KeyScheme keyScheme, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = MasterKey.DEFAULT_MASTER_KEY_ALIAS;
        }
        if ((i2 & 4) != 0) {
            keyScheme = MasterKey.KeyScheme.AES256_GCM;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            i = MasterKey.getDefaultAuthenticationValidityDurationSeconds();
        }
        return MasterKey(context, str, keyScheme, z, i, (i2 & 32) != 0 ? false : z2);
    }
}
