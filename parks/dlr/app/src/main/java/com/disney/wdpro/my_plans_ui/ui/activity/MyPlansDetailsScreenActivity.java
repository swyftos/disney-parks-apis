package com.disney.wdpro.my_plans_ui.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.ui.fragment.MyPlansEECDetailScreenFragment;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansDetailsScreenActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;", "eecItem", "", "completionDeepLink", "", "navigateToEECDetailsScreen", "(Lcom/disney/wdpro/my_plans_ui/model/UIEECItem;Ljava/lang/String;)V", EADetailsManagerImpl.PLAN_ID, "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyPlansDetailScreenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPlansDetailScreenActivity.kt\ncom/disney/wdpro/my_plans_ui/ui/activity/MyPlansDetailsScreenActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public class MyPlansDetailsScreenActivity extends com.disney.wdpro.support.activities.f {

    @NotNull
    public static final String COMPLETION_DEEPLINK = "COMPLETION_DEEPLINK";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int EEC_DETAIL_SCREEN = 0;

    @NotNull
    public static final String KEY_DETAIL_SCREEN_TYPE = "KEY_DETAIL_SCREEN_TYPE";

    @NotNull
    public static final String KEY_ITINERARY_ITEM = "KEY_ITINERARY_ITEM";

    @NotNull
    public static final String KEY_ITINERARY_ITEM_ID = "KEY_ITINERARY_ITEM_ID";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0005H\u0007J \u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/ui/activity/MyPlansDetailsScreenActivity$Companion;", "", "<init>", "()V", MyPlansDetailsScreenActivity.KEY_DETAIL_SCREEN_TYPE, "", MyPlansDetailsScreenActivity.KEY_ITINERARY_ITEM, MyPlansDetailsScreenActivity.KEY_ITINERARY_ITEM_ID, MyPlansDetailsScreenActivity.COMPLETION_DEEPLINK, "EEC_DETAIL_SCREEN", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "detailType", "itineraryItem", "Lcom/disney/wdpro/my_plans_ui/model/UIItineraryItem;", "createEECDetailIntent", EADetailsManagerImpl.PLAN_ID, "completionDeeplink", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createEECDetailIntent(@NotNull Context context, @NotNull String planId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planId, EADetailsManagerImpl.PLAN_ID);
            Intent intentPutExtra = new Intent(context, (Class<?>) MyPlansDetailsScreenActivity.class).putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.FOUNDATION).putExtra(MyPlansDetailsScreenActivity.KEY_DETAIL_SCREEN_TYPE, 0).putExtra(MyPlansDetailsScreenActivity.KEY_ITINERARY_ITEM_ID, planId);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        @Deprecated(message = "This method will be removed in the next version", replaceWith = @ReplaceWith(expression = "createEECDetailIntent(context: Context, planId: String)", imports = {}))
        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context, int detailType, @NotNull UIItineraryItem itineraryItem) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(itineraryItem, "itineraryItem");
            Intent intentPutExtra = new Intent(context, (Class<?>) MyPlansDetailsScreenActivity.class).putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.FOUNDATION).putExtra(MyPlansDetailsScreenActivity.KEY_DETAIL_SCREEN_TYPE, detailType).putExtra(MyPlansDetailsScreenActivity.KEY_ITINERARY_ITEM, itineraryItem);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createEECDetailIntent(@NotNull Context context, @NotNull String planId, @NotNull String completionDeeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planId, EADetailsManagerImpl.PLAN_ID);
            Intrinsics.checkNotNullParameter(completionDeeplink, "completionDeeplink");
            Intent intentPutExtra = new Intent(context, (Class<?>) MyPlansDetailsScreenActivity.class).putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.FOUNDATION).putExtra(MyPlansDetailsScreenActivity.KEY_DETAIL_SCREEN_TYPE, 0).putExtra(MyPlansDetailsScreenActivity.COMPLETION_DEEPLINK, completionDeeplink).putExtra(MyPlansDetailsScreenActivity.KEY_ITINERARY_ITEM_ID, planId);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createEECDetailIntent(@NotNull Context context, @NotNull String str) {
        return INSTANCE.createEECDetailIntent(context, str);
    }

    @Deprecated(message = "This method will be removed in the next version", replaceWith = @ReplaceWith(expression = "createEECDetailIntent(context: Context, planId: String)", imports = {}))
    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, int i, @NotNull UIItineraryItem uIItineraryItem) {
        return INSTANCE.createIntent(context, i, uIItineraryItem);
    }

    private final void navigateToEECDetailsScreen(UIEECItem eecItem, String completionDeepLink) {
        ((com.disney.wdpro.commons.d) this).navigator.v(MyPlansEECDetailScreenFragment.INSTANCE.newInstance(eecItem, completionDeepLink)).withLoginCheck().m().navigate();
    }

    public int getLayoutResourceId() {
        return R.layout.activity_my_plans_detail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt(KEY_DETAIL_SCREEN_TYPE)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            Serializable serializable = extras.getSerializable(KEY_ITINERARY_ITEM);
            if (serializable != null) {
                UIEECItem uIEECItem = (UIEECItem) serializable;
                String string = extras.getString(COMPLETION_DEEPLINK);
                if (string == null) {
                    string = "";
                }
                navigateToEECDetailsScreen(uIEECItem, string);
            }
            String string2 = extras.getString(KEY_ITINERARY_ITEM_ID);
            if (string2 != null) {
                String string3 = extras.getString(COMPLETION_DEEPLINK);
                navigateToEECDetailsScreen(string2, string3 != null ? string3 : "");
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createEECDetailIntent(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return INSTANCE.createEECDetailIntent(context, str, str2);
    }

    private final void navigateToEECDetailsScreen(String planId, String completionDeepLink) {
        ((com.disney.wdpro.commons.d) this).navigator.v(MyPlansEECDetailScreenFragment.INSTANCE.newInstance(planId, completionDeepLink)).withLoginCheck().m().navigate();
    }
}
