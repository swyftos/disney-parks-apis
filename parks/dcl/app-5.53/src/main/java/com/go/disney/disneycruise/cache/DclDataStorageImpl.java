package com.go.disney.disneycruise.cache;

import android.content.SharedPreferences;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.common.collect.Sets;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclDataStorageImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/cache/DclDataStorageImpl;", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "Landroid/content/SharedPreferences;", "prefs", "<init>", "(Landroid/content/SharedPreferences;)V", "", "userSwid", "getSwidHash", "(Ljava/lang/String;)Ljava/lang/String;", "getPrefCenterTakeoverDisplayedKey", "", "setUserAppLaunchCount", "(Ljava/lang/String;)V", "", "getUserAppLaunchCount", "(Ljava/lang/String;)I", "", "isFirstLogin", "(Ljava/lang/String;)Z", "addSwidToSharedPreferences", "setPrefCenterTakeoverDisplayed", "isPrefCenterTakeoverDisplayed", "legalCopyDismissed", "()V", "isLegalCopyDismissed", "()Z", "firstTimeChatInboxOpen", "isFirstTimeChatInboxOpen", "firstTimeLinkYourStateroomOpen", "Landroid/content/SharedPreferences;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DclDataStorageImpl implements DclDataStorage {
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    @Inject
    public DclDataStorageImpl(@Named("dclDataStoragePrefs") SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "prefs");
        this.prefs = sharedPreferences;
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public void setUserAppLaunchCount(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt(getSwidHash(userSwid), getUserAppLaunchCount(userSwid) + 1);
        editorEdit.apply();
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public int getUserAppLaunchCount(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        return this.prefs.getInt(getSwidHash(userSwid), 0);
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public boolean isFirstLogin(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        Set<String> stringSet = this.prefs.getStringSet("SWIDS_KEY", Sets.newConcurrentHashSet());
        return !(stringSet != null ? stringSet.contains(getSwidHash(userSwid)) : false);
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public void addSwidToSharedPreferences(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        Set<String> stringSet = this.prefs.getStringSet("SWIDS_KEY", Sets.newConcurrentHashSet());
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putStringSet("SWIDS_KEY", stringSet != null ? SetsKt.plus(stringSet, getSwidHash(userSwid)) : null);
        editorEdit.apply();
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public void setPrefCenterTakeoverDisplayed(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean(getPrefCenterTakeoverDisplayedKey(userSwid), true);
        editorEdit.apply();
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public boolean isPrefCenterTakeoverDisplayed(String userSwid) {
        Intrinsics.checkNotNullParameter(userSwid, "userSwid");
        return this.prefs.getBoolean(getPrefCenterTakeoverDisplayedKey(userSwid), false);
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public void legalCopyDismissed() {
        this.prefs.edit().putBoolean("legalCopyDismissed", true).apply();
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public boolean isLegalCopyDismissed() {
        return this.prefs.getBoolean("legalCopyDismissed", false);
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public void firstTimeChatInboxOpen() {
        this.prefs.edit().putBoolean("firstTimeChatInboxOpen", false).apply();
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public boolean isFirstTimeChatInboxOpen() {
        return this.prefs.getBoolean("firstTimeChatInboxOpen", true);
    }

    @Override // com.go.disney.disneycruise.cache.DclDataStorage
    public void firstTimeLinkYourStateroomOpen() {
        this.prefs.edit().putBoolean("firstTimeLinkYourStateroomOpen", false).apply();
    }

    private final String getSwidHash(String userSwid) {
        return String.valueOf(userSwid.hashCode());
    }

    private final String getPrefCenterTakeoverDisplayedKey(String userSwid) {
        return getSwidHash(userSwid) + "PREF_CENTER_TAKEOVER_DISPLAYED_KEY";
    }
}
