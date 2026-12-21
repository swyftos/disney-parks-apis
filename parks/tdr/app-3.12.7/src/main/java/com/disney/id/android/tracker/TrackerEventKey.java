package com.disney.id.android.tracker;

import androidx.annotation.Keep;
import java.util.Locale;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: OneIDTrackerEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/tracker/TrackerEventKey;", "", "id", "", "actionName", "(Ljava/lang/String;Ljava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "setActionName", "(Ljava/lang/String;)V", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class TrackerEventKey {
    private String actionName;
    private final String id;

    public TrackerEventKey(String id, String actionName) {
        C4448t.f(id, "id");
        C4448t.f(actionName, "actionName");
        this.id = id;
        this.actionName = actionName;
        Locale ROOT = Locale.ROOT;
        C4448t.e(ROOT, "ROOT");
        String lowerCase = actionName.toLowerCase(ROOT);
        C4448t.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        this.actionName = lowerCase;
    }

    public static /* synthetic */ TrackerEventKey copy$default(TrackerEventKey trackerEventKey, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = trackerEventKey.id;
        }
        if ((i10 & 2) != 0) {
            str2 = trackerEventKey.actionName;
        }
        return trackerEventKey.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    public final TrackerEventKey copy(String id, String actionName) {
        C4448t.f(id, "id");
        C4448t.f(actionName, "actionName");
        return new TrackerEventKey(id, actionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackerEventKey)) {
            return false;
        }
        TrackerEventKey trackerEventKey = (TrackerEventKey) other;
        return C4448t.a(this.id, trackerEventKey.id) && C4448t.a(this.actionName, trackerEventKey.actionName);
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.actionName.hashCode();
    }

    public final void setActionName(String str) {
        C4448t.f(str, "<set-?>");
        this.actionName = str;
    }

    public String toString() {
        return "TrackerEventKey(id=" + this.id + ", actionName=" + this.actionName + ")";
    }
}
