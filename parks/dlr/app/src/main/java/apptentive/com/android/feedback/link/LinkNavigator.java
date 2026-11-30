package apptentive.com.android.feedback.link;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.d;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.link.interaction.NavigateToLinkInteraction;
import apptentive.com.android.feedback.link.view.NavigateTolinkActivity;
import apptentive.com.android.feedback.platform.TryStartActivityKt;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.ui.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/link/LinkNavigator;", "", "()V", "CODE_POINT_NAVIGATE", "", "KEY_SUCCESS", "KEY_TARGET", "KEY_URL", LinkNavigator.CODE_POINT_NAVIGATE, "", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "activityContext", "Landroid/content/Context;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction;", "activityLauncher", "Lkotlin/Function0;", "", "apptentive-navigate-to-link_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LinkNavigator {

    @NotNull
    private static final String CODE_POINT_NAVIGATE = "navigate";

    @NotNull
    public static final LinkNavigator INSTANCE = new LinkNavigator();

    @NotNull
    private static final String KEY_SUCCESS = "success";

    @NotNull
    private static final String KEY_TARGET = "target";

    @NotNull
    private static final String KEY_URL = "url";

    private LinkNavigator() {
    }

    public final void navigate(@NotNull final EngagementContext context, @NotNull final Context activityContext, @NotNull final NavigateToLinkInteraction interaction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        navigate(context, interaction, new Function0<Boolean>() { // from class: apptentive.com.android.feedback.link.LinkNavigator.navigate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m92invoke() {
                boolean zTryStartActivity;
                if (interaction.getTarget() == NavigateToLinkInteraction.Target.self) {
                    d appActivity = context.getAppActivity();
                    Bundle bundle = new Bundle();
                    bundle.putString("linkUrl", interaction.getUrl());
                    Intent intent = new Intent((Context) appActivity, (Class<?>) NavigateTolinkActivity.class);
                    intent.putExtras(bundle);
                    if (appActivity instanceof d) {
                        intent.putExtra(h.EXTRA_LOCAL_DARK_MODE, appActivity.getDelegate().t());
                    }
                    intent.addFlags(603979776);
                    appActivity.startActivity(intent);
                    zTryStartActivity = true;
                } else {
                    zTryStartActivity = TryStartActivityKt.tryStartActivity(activityContext, LinkNavigatorKt.createIntent(interaction));
                }
                return Boolean.valueOf(zTryStartActivity);
            }
        });
    }

    public final void navigate(@NotNull final EngagementContext context, @NotNull final NavigateToLinkInteraction interaction, @NotNull Function0<Boolean> activityLauncher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interaction, TextModalViewModel.CODE_POINT_INTERACTION);
        Intrinsics.checkNotNullParameter(activityLauncher, "activityLauncher");
        final boolean zBooleanValue = ((Boolean) activityLauncher.invoke()).booleanValue();
        context.getExecutors().b().a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.link.LinkNavigator.navigate.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m93invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m93invoke() {
                EngagementContext.engage$default(context, Event.INSTANCE.internal(LinkNavigator.CODE_POINT_NAVIGATE, interaction.getType()), interaction.getId(), MapsKt.mapOf(new Pair[]{TuplesKt.to(LinkNavigator.KEY_URL, interaction.getUrl()), TuplesKt.to(LinkNavigator.KEY_TARGET, interaction.getTarget()), TuplesKt.to(LinkNavigator.KEY_SUCCESS, Boolean.valueOf(zBooleanValue))}), null, null, null, 56, null);
            }
        });
    }
}
