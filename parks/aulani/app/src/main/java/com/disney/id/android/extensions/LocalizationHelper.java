package com.disney.id.android.extensions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/extensions/LocalizationHelper;", "", "<init>", "()V", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class LocalizationHelper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ContextExtensions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/extensions/LocalizationHelper$Companion;", "", "<init>", "()V", "mapToCompatibleLanguageTag", "", "languageTag", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String mapToCompatibleLanguageTag(String languageTag) {
            Intrinsics.checkNotNullParameter(languageTag, "languageTag");
            String lowerCase = languageTag.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3325) {
                if (iHashCode != 3355) {
                    if (iHashCode != 99101683) {
                        if (iHashCode == 99995405 && lowerCase.equals("id-id")) {
                            return "in-ID";
                        }
                    } else if (lowerCase.equals("he-il")) {
                        return "iw-IL";
                    }
                } else if (lowerCase.equals("id")) {
                    return "in-ID";
                }
            } else if (lowerCase.equals("he")) {
                return "iw-IL";
            }
            return languageTag;
        }
    }
}
