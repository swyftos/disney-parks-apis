package com.disney.id.android.error;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v0 com.disney.id.android.error.TelemetryErrorCategory, still in use, count: 1, list:
  (r11v0 com.disney.id.android.error.TelemetryErrorCategory) from 0x00d9: FILLED_NEW_ARRAY 
  (r0v6 com.disney.id.android.error.TelemetryErrorCategory)
  (r1v11 com.disney.id.android.error.TelemetryErrorCategory)
  (r2v14 com.disney.id.android.error.TelemetryErrorCategory)
  (r3v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r4v4 com.disney.id.android.error.TelemetryErrorCategory)
  (r5v2 com.disney.id.android.error.TelemetryErrorCategory)
  (r6v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r7v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r8v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r9v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r10v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r11v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r12v2 com.disney.id.android.error.TelemetryErrorCategory)
  (r13v0 com.disney.id.android.error.TelemetryErrorCategory)
  (r14v0 com.disney.id.android.error.TelemetryErrorCategory)
 A[WRAPPED] (LINE:83) elemType: com.disney.id.android.error.TelemetryErrorCategory
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: TelemetryErrors.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/error/TelemetryErrorCategory;", "", "description", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "ERROR_CATEGORY_AC_OR_CONFIG_ERROR", "ERROR_CATEGORY_ACTIONABLE_INPUT", "ERROR_CATEGORY_ADVISORY", "ERROR_CATEGORY_CLIENT_FAILURE", "ERROR_CATEGORY_FAILURE_BY_DESIGN", "ERROR_CATEGORY_FAILURE_CONTACT_CSR", "ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR", "ERROR_CATEGORY_GUEST_BLOCKED", "ERROR_CATEGORY_INVALID_INPUT", "ERROR_CATEGORY_PPU_ACTIONABLE_INPUT", "ERROR_CATEGORY_SERVICE_INTERACTION_ERROR", "ERROR_CATEGORY_SYSTEM_UNAVAILABLE", "ERROR_CATEGORY_TIMED_OUT", "ERROR_CATEGORY_UNAUTHORIZED", "ERROR_CATEGORY_UNKNOWN", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TelemetryErrorCategory {
    ERROR_CATEGORY_AC_OR_CONFIG_ERROR("AC_OR_CONFIG_ERROR"),
    ERROR_CATEGORY_ACTIONABLE_INPUT(OneIDTrackerEvent.ERROR_CATEGORY_ACTIONABLE_INPUT),
    ERROR_CATEGORY_ADVISORY(OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY),
    ERROR_CATEGORY_CLIENT_FAILURE(OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE),
    ERROR_CATEGORY_FAILURE_BY_DESIGN(OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN),
    ERROR_CATEGORY_FAILURE_CONTACT_CSR("FAILURE_CONTACT_CSR"),
    ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR("GC_CODE_OR_CONFIG_ERROR"),
    ERROR_CATEGORY_GUEST_BLOCKED(OneIDTrackerEvent.ERROR_CATEGORY_GUEST_BLOCKED),
    ERROR_CATEGORY_INVALID_INPUT("INVALID_INPUT"),
    ERROR_CATEGORY_PPU_ACTIONABLE_INPUT(OneIDTrackerEvent.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT),
    ERROR_CATEGORY_SERVICE_INTERACTION_ERROR(OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR),
    ERROR_CATEGORY_SYSTEM_UNAVAILABLE("SYSTEM_UNAVAILABLE"),
    ERROR_CATEGORY_TIMED_OUT("TIMED_OUT"),
    ERROR_CATEGORY_UNAUTHORIZED("UNAUTHORIZED"),
    ERROR_CATEGORY_UNKNOWN("UNKNOWN_ERROR");

    private static final /* synthetic */ EnumEntries $ENTRIES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG = "TelemetryErrors";
    private static final TelemetryErrorCategory[] errorSeverities;
    private final String description;

    public static EnumEntries<TelemetryErrorCategory> getEntries() {
        return $ENTRIES;
    }

    public static TelemetryErrorCategory valueOf(String str) {
        return (TelemetryErrorCategory) Enum.valueOf(TelemetryErrorCategory.class, str);
    }

    public static TelemetryErrorCategory[] values() {
        return (TelemetryErrorCategory[]) $VALUES.clone();
    }

    private TelemetryErrorCategory(String str) {
        super(str, i);
        this.description = str;
    }

    public final String getDescription() {
        return this.description;
    }

    static {
        TelemetryErrorCategory[] telemetryErrorCategoryArrValues = values();
        $ENTRIES = EnumEntriesKt.enumEntries(telemetryErrorCategoryArrValues);
        INSTANCE = new Companion(null);
        errorSeverities = new TelemetryErrorCategory[]{telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory, telemetryErrorCategory};
    }

    /* JADX INFO: compiled from: TelemetryErrors.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/error/TelemetryErrorCategory$Companion;", "", "<init>", "()V", "TAG", "", "errorSeverities", "", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "[Lcom/disney/id/android/error/TelemetryErrorCategory;", "getByName", "description", "severityOfError", "", "errorString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final TelemetryErrorCategory getByName(String description) {
            Object next;
            Iterator it = TelemetryErrorCategory.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TelemetryErrorCategory) next).getDescription(), description));
            TelemetryErrorCategory telemetryErrorCategory = (TelemetryErrorCategory) next;
            if (telemetryErrorCategory != null) {
                return telemetryErrorCategory;
            }
            Stumper.Companion.e$default(Stumper.INSTANCE, TelemetryErrorCategory.TAG, "Cannot convert error category string to type", null, null, 12, null);
            return TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN;
        }

        public final int severityOfError(String errorString) {
            Intrinsics.checkNotNullParameter(errorString, "errorString");
            return ArraysKt.indexOf(TelemetryErrorCategory.errorSeverities, TelemetryErrorCategory.INSTANCE.getByName(errorString));
        }
    }
}
