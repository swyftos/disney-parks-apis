package apptentive.com.android.feedback.utils;

import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import eb.a;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"getInteractionBackup", "T", "()Ljava/lang/Object;", "saveInteractionBackup", "", "", "interactionModel", "(Ljava/lang/Object;)V", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class InteractionUtilsKt {
    public static final /* synthetic */ <T> T getInteractionBackup() throws Exception {
        d.n(g.a.m(), "Error creating ViewModel. Attempting backup.");
        try {
            String strE = ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", "");
            a aVar = a.a;
            Intrinsics.reifiedOperationMarker(4, "T");
            T t = (T) aVar.a(strE, Object.class);
            Intrinsics.reifiedOperationMarker(1, "T");
            return t;
        } catch (Exception e) {
            d.e(g.a.m(), "Error creating ViewModel. Backup failed.", e);
            throw e;
        }
    }

    public static final <T> void saveInteractionBackup(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "interactionModel");
        d.b(g.a.m(), "Saving interaction model backup");
        try {
            ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().i("APPTENTIVE", "interaction_backup", a.a.c(t));
        } catch (Exception e) {
            d.e(g.a.m(), "Error converting interaction model for backup", e);
        }
    }
}
