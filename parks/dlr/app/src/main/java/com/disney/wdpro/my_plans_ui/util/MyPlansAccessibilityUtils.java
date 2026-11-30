package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MyPlansAccessibilityUtils;", "", "<init>", "()V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansAccessibilityUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001c\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MyPlansAccessibilityUtils$Companion;", "", "<init>", "()V", "readNumberByDigits", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "numberValue", "", "getLandingScreenAccessibilityName", "context", "Landroid/content/Context;", "myPlansRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final String getLandingScreenAccessibilityName(@Nullable Context context, @NotNull MyPlansRepository myPlansRepository) {
            String string;
            Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
            String landingScreenName = MyPlanUtils.INSTANCE.getLandingScreenName(context, myPlansRepository);
            if (context == null || (string = context.getString(R.string.accessibility_my_plans_landing_screen)) == null) {
                string = "";
            }
            return myPlansRepository.getStringFormatted(string, new Object[]{landingScreenName});
        }

        @JvmStatic
        @NotNull
        public final StringBuilder readNumberByDigits(@NotNull String numberValue) {
            Intrinsics.checkNotNullParameter(numberValue, "numberValue");
            StringBuilder sb = new StringBuilder();
            int length = numberValue.length();
            for (int i = 0; i < length; i++) {
                sb.append(numberValue.charAt(i));
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
            }
            return sb;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @Nullable
    public static final String getLandingScreenAccessibilityName(@Nullable Context context, @NotNull MyPlansRepository myPlansRepository) {
        return INSTANCE.getLandingScreenAccessibilityName(context, myPlansRepository);
    }

    @JvmStatic
    @NotNull
    public static final StringBuilder readNumberByDigits(@NotNull String str) {
        return INSTANCE.readNumberByDigits(str);
    }
}
