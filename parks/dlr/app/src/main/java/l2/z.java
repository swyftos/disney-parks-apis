package l2;

import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.PreChatConfiguration;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\"\u001c\u0010\u0005\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001c\u0010\u0007\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u001c\u0010\t\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\"\u001c\u0010\u000b\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004\"\u001c\u0010\r\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004\"\u001c\u0010\u000f\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "", "c", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;)Z", "isPreChatEnabled", "e", "isVisiblePreChatEnabled", "a", "isHiddenPreChatEnabled", "d", "isTermsAndConditionsEnabled", "f", "isVisiblePreChatFormEnabled", "b", "isOnlyHiddenPreChatEnabled", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class z {
    public static final boolean a(@NotNull RemoteConfiguration remoteConfiguration) {
        List hiddenFormFields;
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        if (c(remoteConfiguration)) {
            PreChatConfiguration preChatConfiguration = (PreChatConfiguration) CollectionsKt.firstOrNull(remoteConfiguration.getForms());
            if ((preChatConfiguration == null || (hiddenFormFields = preChatConfiguration.getHiddenFormFields()) == null) ? false : !hiddenFormFields.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        return !f(remoteConfiguration) && a(remoteConfiguration);
    }

    public static final boolean c(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        return !remoteConfiguration.getForms().isEmpty();
    }

    public static final boolean d(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        TermsAndConditions termsAndConditions = remoteConfiguration.getTermsAndConditions();
        if (termsAndConditions != null) {
            return termsAndConditions.isTermsAndConditionsEnabled();
        }
        return false;
    }

    public static final boolean e(@NotNull RemoteConfiguration remoteConfiguration) {
        List formFields;
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        if (c(remoteConfiguration)) {
            PreChatConfiguration preChatConfiguration = (PreChatConfiguration) CollectionsKt.firstOrNull(remoteConfiguration.getForms());
            if ((preChatConfiguration == null || (formFields = preChatConfiguration.getFormFields()) == null) ? false : !formFields.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<this>");
        if (d(remoteConfiguration)) {
            return true;
        }
        return c(remoteConfiguration) && e(remoteConfiguration);
    }
}
