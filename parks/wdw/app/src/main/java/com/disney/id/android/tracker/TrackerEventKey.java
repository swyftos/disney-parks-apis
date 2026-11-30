package com.disney.id.android.tracker;

import androidx.annotation.Keep;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.lightbox.LightboxActivity;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/tracker/TrackerEventKey;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, LightboxActivity.ACTION_NAME_EXTRA, "(Ljava/lang/String;Ljava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "setActionName", "(Ljava/lang/String;)V", "getId", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TrackerEventKey {

    @NotNull
    private String actionName;

    @NotNull
    private final String id;

    public TrackerEventKey(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, LightboxActivity.ACTION_NAME_EXTRA);
        this.id = str;
        this.actionName = str2;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.actionName = lowerCase;
    }

    public static /* synthetic */ TrackerEventKey copy$default(TrackerEventKey trackerEventKey, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trackerEventKey.id;
        }
        if ((i & 2) != 0) {
            str2 = trackerEventKey.actionName;
        }
        return trackerEventKey.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    @NotNull
    public final TrackerEventKey copy(@NotNull String id, @NotNull String actionName) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(actionName, LightboxActivity.ACTION_NAME_EXTRA);
        return new TrackerEventKey(id, actionName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackerEventKey)) {
            return false;
        }
        TrackerEventKey trackerEventKey = (TrackerEventKey) other;
        return Intrinsics.areEqual(this.id, trackerEventKey.id) && Intrinsics.areEqual(this.actionName, trackerEventKey.actionName);
    }

    @NotNull
    public final String getActionName() {
        return this.actionName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.actionName.hashCode();
    }

    public final void setActionName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionName = str;
    }

    @NotNull
    public String toString() {
        return "TrackerEventKey(id=" + this.id + ", actionName=" + this.actionName + ")";
    }
}
