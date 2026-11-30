package z70;

import android.nfc.tech.IsoDep;
import com.disney.wdpro.self_encode_core.encode.LogData;
import com.disney.wdpro.self_encode_core.encode.k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroid/nfc/tech/IsoDep;", "a", "(Landroid/nfc/tech/IsoDep;)Landroid/nfc/tech/IsoDep;", "self-encode-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    @NotNull
    public static final IsoDep a(@Nullable IsoDep isoDep) throws k {
        if (isoDep != null) {
            return isoDep;
        }
        throw new k(LogData.INSTANCE.a());
    }
}
