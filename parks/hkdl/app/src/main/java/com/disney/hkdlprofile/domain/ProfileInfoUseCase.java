package com.disney.hkdlprofile.domain;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u001a\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0002J\u001a\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u0010H\u0002J\u001a\u0010#\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010$\u001a\u0004\u0018\u00010\u0016H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006%"}, d2 = {"Lcom/disney/hkdlprofile/domain/ProfileInfoUseCase;", "", "<init>", "()V", "isMigrating", "", "()Z", "setMigrating", "(Z)V", "migrationCachedPortalToken", "", "getMigrationCachedPortalToken", "()Ljava/lang/String;", "setMigrationCachedPortalToken", "(Ljava/lang/String;)V", "migrationCachedAvatar", "Lcom/disney/hkdlprofile/model/HKDLAvatar;", "getMigrationCachedAvatar", "()Lcom/disney/hkdlprofile/model/HKDLAvatar;", "setMigrationCachedAvatar", "(Lcom/disney/hkdlprofile/model/HKDLAvatar;)V", "migrationCachedProfileObj", "Lcom/disney/hkdlprofile/model/HKDLUserProfile;", "getMigrationCachedProfileObj", "()Lcom/disney/hkdlprofile/model/HKDLUserProfile;", "setMigrationCachedProfileObj", "(Lcom/disney/hkdlprofile/model/HKDLUserProfile;)V", "handleMigration", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "migratingPortalToken", "oldPortalToken", "migratingAvatar", "oldHKDLAvatar", "migratingProfile", "oldProfile", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileInfoUseCase {
    private boolean isMigrating;
    private HKDLAvatar migrationCachedAvatar;
    private String migrationCachedPortalToken;
    private HKDLUserProfile migrationCachedProfileObj;

    private final void migratingAvatar(Context context, HKDLAvatar oldHKDLAvatar) {
        if (oldHKDLAvatar != null) {
            HKDLProfileUtils.storeHKDLAvatarObj(oldHKDLAvatar, context);
        }
    }

    private final void migratingPortalToken(Context context, String oldPortalToken) {
        if (oldPortalToken != null) {
            HKDLProfileUtils.storePortalToken(oldPortalToken, context);
        }
    }

    private final void migratingProfile(Context context, HKDLUserProfile oldProfile) {
        if (oldProfile != null) {
            HKDLProfileUtils.storeHKDLUserProfileObj(oldProfile, context);
        }
    }

    public final HKDLAvatar getMigrationCachedAvatar() {
        return this.migrationCachedAvatar;
    }

    public final String getMigrationCachedPortalToken() {
        return this.migrationCachedPortalToken;
    }

    public final HKDLUserProfile getMigrationCachedProfileObj() {
        return this.migrationCachedProfileObj;
    }

    public final void handleMigration(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        SharedPreferences sharedPreferences = context.getSharedPreferences("PREFERENCE_KEY_PROFILE", 0);
        if (sharedPreferences.getBoolean(HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_HAS_PROFILE_DATA_MIGRATION_COMPLETED, false)) {
            return;
        }
        ProfileDataMigrationHelper.Companion companion = ProfileDataMigrationHelper.INSTANCE;
        this.migrationCachedPortalToken = (String) companion.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_PORTAL_TOKEN", String.class);
        this.migrationCachedAvatar = (HKDLAvatar) companion.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_HKDL_AVATAR", HKDLAvatar.class);
        this.migrationCachedProfileObj = (HKDLUserProfile) companion.getDecryptedFromSharedPreference(context, "PREFERENCE_KEY_PROFILE", "PREFERENCE_KEY_PROFILE_USERPROFILE", HKDLUserProfile.class);
        this.isMigrating = true;
        migratingPortalToken(context, this.migrationCachedPortalToken);
        migratingAvatar(context, this.migrationCachedAvatar);
        migratingProfile(context, this.migrationCachedProfileObj);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(HKDLProfileConstants.PreferenceKey.PREFERENCE_KEY_HAS_PROFILE_DATA_MIGRATION_COMPLETED, true);
        editorEdit.apply();
        this.isMigrating = false;
    }

    /* JADX INFO: renamed from: isMigrating, reason: from getter */
    public final boolean getIsMigrating() {
        return this.isMigrating;
    }

    public final void setMigrating(boolean z) {
        this.isMigrating = z;
    }

    public final void setMigrationCachedAvatar(HKDLAvatar hKDLAvatar) {
        this.migrationCachedAvatar = hKDLAvatar;
    }

    public final void setMigrationCachedPortalToken(String str) {
        this.migrationCachedPortalToken = str;
    }

    public final void setMigrationCachedProfileObj(HKDLUserProfile hKDLUserProfile) {
        this.migrationCachedProfileObj = hKDLUserProfile;
    }
}
