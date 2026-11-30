package com.disney.hkdlprofile.data.datasource;

import android.content.Context;
import android.util.Base64;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.data.model.AuthorizeDetailData;
import com.disney.hkdlprofile.utils.EncryptedSharedPreferenceKt;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlprofile/data/datasource/LocalLoginTokenDataSource;", "", "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "storeProfileA2SAccessToken", "", "accessToken", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOldProfileSessionToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanOldToken", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalLoginTokenDataSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context applicationContext;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlprofile/data/datasource/LocalLoginTokenDataSource$Companion;", "", "<init>", "()V", "getProfileA2SAccessToken", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "getProfileSessionToken", "getProfileSessionTokenFromProfileA2SAccessToken", "accessToken", "storeProfileA2SAccessToken", "", "profileA2SAccessToken", "getOldProfileSessionToken", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getOldProfileSessionToken(Context context) {
            return (String) EncryptedSharedPreferenceKt.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_PORTAL_TOKEN", String.class);
        }

        public final String getProfileA2SAccessToken(Context context) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            return (String) EncryptedSharedPreferenceKt.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN, String.class);
        }

        public final String getProfileSessionToken(Context context) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            String profileA2SAccessToken = getProfileA2SAccessToken(context);
            return profileA2SAccessToken == null ? getOldProfileSessionToken(context) : getProfileSessionTokenFromProfileA2SAccessToken(profileA2SAccessToken);
        }

        public final String getProfileSessionTokenFromProfileA2SAccessToken(String accessToken) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            byte[] bArrDecode = Base64.decode((String) StringsKt.split$default(accessToken, new String[]{"."}, false, 0, 6, (Object) null).get(1), 8);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return ((AuthorizeDetailData) GsonInstrumentation.fromJson(new Gson(), new String(bArrDecode, Charsets.UTF_8), AuthorizeDetailData.class)).getIdentityProfile().getProfileSessionToken();
        }

        public final void storeProfileA2SAccessToken(Context context, String profileA2SAccessToken) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(profileA2SAccessToken, "profileA2SAccessToken");
            EncryptedSharedPreferenceKt.saveEncryptedToSharedPreference(context, "PREFERENCE_KEY_PROFILE", HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN, profileA2SAccessToken);
        }

        private Companion() {
        }
    }

    @Inject
    public LocalLoginTokenDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
    }

    public final Object cleanOldToken(Continuation<? super Unit> continuation) {
        HKDLProfileUtils.cleanOldPortalTokenIfNeeded(this.applicationContext);
        return Unit.INSTANCE;
    }

    public final Object getOldProfileSessionToken(Continuation<? super String> continuation) {
        return INSTANCE.getOldProfileSessionToken(this.applicationContext);
    }

    public final Object storeProfileA2SAccessToken(String str, Continuation<? super Unit> continuation) {
        INSTANCE.storeProfileA2SAccessToken(this.applicationContext, str);
        return Unit.INSTANCE;
    }
}
