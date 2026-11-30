package nj;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lwi/b;", "Lmj/a;", "aggregatedRules", "Ljj/b;", "symmetricCryptor", "Ljj/a;", "asymmetricCryptor", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "config", "a", "(Lwi/b;Lmj/a;Ljj/b;Ljj/a;Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;)Lwi/b;", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetaDataCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaDataCollector.kt\ncom/contentsquare/android/error/analysis/apierror/v2/collectors/MetaDataCollectorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class c {
    @NotNull
    public static final wi.b a(wi.b bVar, mj.a aVar, jj.b bVar2, jj.a aVar2, JsonConfig.ProjectConfiguration projectConfiguration) {
        Integer encryptionPublicKeyId;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "aggregatedRules");
        Intrinsics.checkNotNullParameter(bVar2, "symmetricCryptor");
        Intrinsics.checkNotNullParameter(aVar2, "asymmetricCryptor");
        boolean zA = aVar.a();
        List<String> listD = aVar.d();
        Long lValueOf = null;
        List<String> list = listD.isEmpty() ? null : listD;
        byte[] iv = zA ? bVar2.getIvSpec().getIV() : null;
        byte[] bArrA = zA ? aVar2.a(bVar2.getKeySpec().getEncoded()) : null;
        if (zA && projectConfiguration != null && (encryptionPublicKeyId = projectConfiguration.getEncryptionPublicKeyId()) != null) {
            lValueOf = Long.valueOf(encryptionPublicKeyId.intValue());
        }
        return wi.b.b(bVar, 0L, null, null, 0, 0L, 0L, null, null, null, null, null, null, null, null, null, iv, bArrA, lValueOf, null, null, "native", list, null, null, null, null, null, null, 265060351, null);
    }
}
