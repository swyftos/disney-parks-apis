package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.google.gson.JsonSyntaxException;
import com.squareup.otto.Subscribe;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/activities/ParkLibVideoPlayerActivity;", "Lcom/disney/wdpro/support/video/w;", "<init>", "()V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "", "onLoginDataEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkLibVideoPlayerActivity extends com.disney.wdpro.support.video.w {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = com.disney.wdpro.support.video.w.$stable;

    /* JADX INFO: renamed from: com.disney.wdpro.park.activities.ParkLibVideoPlayerActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/activities/ParkLibVideoPlayerActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/net/Uri;", "uri", "", "urlRegex", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "d", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Landroid/net/Uri;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "decodedVideoContentData", "b", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Lyn/i;", "experienceRepository", "c", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Landroid/net/Uri;Lyn/i;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final IntentNavigationEntry d(Context context, com.disney.wdpro.analytics.o crashHelper, Uri uri, String urlRegex) {
            Intent intentB;
            String queryParameter = uri.getQueryParameter("CTX");
            Regex regex = new Regex(urlRegex);
            if (queryParameter != null) {
                try {
                    String strDecode = URLDecoder.decode(queryParameter, StandardCharsets.UTF_8.name());
                    Intrinsics.checkNotNull(strDecode);
                    String strL = ((com.disney.wdpro.support.video.b) com.disney.wdpro.support.util.s.a(strDecode, com.disney.wdpro.support.video.b.class)).l();
                    if (strDecode.length() != 0 && strL != null && strL.length() > 0 && regex.matches(strL)) {
                        intentB = b(context, strDecode);
                    } else {
                        Exception exc = new Exception(context.getString(a7.video_regex_error, strL));
                        context.getString(a7.video_regex_error, strL);
                        crashHelper.recordHandledException(exc);
                        intentB = null;
                    }
                } catch (UnsupportedEncodingException e) {
                    crashHelper.recordHandledException(new Exception("Error decoding video URL: " + queryParameter, e));
                } catch (JsonSyntaxException e2) {
                    crashHelper.recordHandledException(new Exception("Error applying deserialize to: " + queryParameter, e2));
                }
            } else {
                intentB = a(context);
            }
            if (intentB != null) {
                return new IntentNavigationEntry.b(intentB).w(com.disney.wdpro.aligator.d.STACK).q().m();
            }
            return null;
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ParkLibVideoPlayerActivity.class);
        }

        @JvmStatic
        @NotNull
        public final Intent b(@NotNull Context context, @NotNull String decodedVideoContentData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(decodedVideoContentData, "decodedVideoContentData");
            Intent intent = new Intent(context, (Class<?>) ParkLibVideoPlayerActivity.class);
            intent.putExtra(com.disney.wdpro.park.deeplink.s.ACTION_CONTENT_KEY, decodedVideoContentData);
            return intent;
        }

        @JvmStatic
        @Nullable
        public final IntentNavigationEntry c(@NotNull Context context, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull Uri uri, @NotNull yn.i experienceRepository) {
            Map validationRegex;
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(experienceRepository, "experienceRepository");
            ExperienceInfo.Config configuration = experienceRepository.getConfiguration();
            if (configuration == null || (validationRegex = configuration.getValidationRegex()) == null || (str = (String) validationRegex.get(n1.KEY_REGEX_VIDEO_URL)) == null || str.length() <= 0) {
                return null;
            }
            return d(context, crashHelper, uri, str);
        }

        private Companion() {
        }
    }

    @JvmStatic
    @Nullable
    public static final IntentNavigationEntry t2(@NotNull Context context, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull Uri uri, @NotNull yn.i iVar) {
        return INSTANCE.c(context, oVar, uri, iVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onLoginDataEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        finish();
    }
}
