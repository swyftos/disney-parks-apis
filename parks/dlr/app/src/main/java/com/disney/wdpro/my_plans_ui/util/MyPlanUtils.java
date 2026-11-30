package com.disney.wdpro.my_plans_ui.util;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MyPlanUtils;", "", "<init>", "()V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlanUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\r0\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/MyPlanUtils$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "", "getLandingScreenName", "(Landroid/content/Context;Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;)Ljava/lang/String;", "deeplink", "", "Lkotlin/Pair;", "parameters", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry$b;", "createDeeplinkNavigation", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry$b;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMyPlanUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPlanUtils.kt\ncom/disney/wdpro/my_plans_ui/util/MyPlanUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1869#2,2:43\n*S KotlinDebug\n*F\n+ 1 MyPlanUtils.kt\ncom/disney/wdpro/my_plans_ui/util/MyPlanUtils$Companion\n*L\n35#1:43,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeepLinkNavigationEntry.b createDeeplinkNavigation(@NotNull Context context, @NotNull String deeplink, @NotNull List<Pair<String, String>> parameters) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Uri.Builder builderBuildUpon = o0.a(context, deeplink).buildUpon();
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                builderBuildUpon.appendQueryParameter((String) pair.component1(), (String) pair.component2());
            }
            return new DeepLinkNavigationEntry.b(builderBuildUpon.build().toString());
        }

        @JvmStatic
        @Nullable
        public final String getLandingScreenName(@Nullable Context context, @Nullable MyPlansRepository myPlansRepository) {
            String myPlansScreenName = myPlansRepository != null ? myPlansRepository.getMyPlansScreenName() : null;
            if (myPlansScreenName != null && myPlansScreenName.length() != 0) {
                return myPlansScreenName;
            }
            if (context != null) {
                return context.getString(R.string.my_plans_header);
            }
            return null;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @Nullable
    public static final String getLandingScreenName(@Nullable Context context, @Nullable MyPlansRepository myPlansRepository) {
        return INSTANCE.getLandingScreenName(context, myPlansRepository);
    }
}
