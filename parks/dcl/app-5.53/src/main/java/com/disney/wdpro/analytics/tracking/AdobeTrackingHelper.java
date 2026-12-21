package com.disney.wdpro.analytics.tracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.AnalyticsSecretConfig;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: AdobeTrackingHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/analytics/tracking/AdobeTrackingHelper;", "", "Lcom/disney/wdpro/analytics/AnalyticsSecretConfig;", "analyticsSecretConfig", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsSecretConfig;)V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "getSharedPreferenceEdge", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "isAdobeAnalyticsEnabled", "()Z", "isEdgeEnabled", "", "setEdgeAsDefaultTracker", "(ZLandroid/content/Context;)V", "", "KEY_PREFERENCE_EDGE", "Ljava/lang/String;", "KEY_EDGE_ENABLE", "isEdgeEnableFromCouchbase", "Z", "analytics_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AdobeTrackingHelper {
    private boolean isEdgeEnableFromCouchbase;
    private final String KEY_PREFERENCE_EDGE = "edgePreference";
    private final String KEY_EDGE_ENABLE = "isEnableEdge";

    @Inject
    public AdobeTrackingHelper(AnalyticsSecretConfig analyticsSecretConfig) {
    }

    public final boolean isAdobeAnalyticsEnabled() {
        return !this.isEdgeEnableFromCouchbase;
    }

    /* JADX INFO: renamed from: isEdgeEnabled, reason: from getter */
    public final boolean getIsEdgeEnableFromCouchbase() {
        return this.isEdgeEnableFromCouchbase;
    }

    public final void setEdgeAsDefaultTracker(boolean isEdgeEnabled, Context context) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        this.isEdgeEnableFromCouchbase = isEdgeEnabled;
        SharedPreferences sharedPreferenceEdge = getSharedPreferenceEdge(context);
        if (sharedPreferenceEdge == null || (editorEdit = sharedPreferenceEdge.edit()) == null || (editorPutBoolean = editorEdit.putBoolean(this.KEY_EDGE_ENABLE, isEdgeEnabled)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    private final SharedPreferences getSharedPreferenceEdge(Context context) {
        if (context != null) {
            return context.getSharedPreferences(this.KEY_PREFERENCE_EDGE, 0);
        }
        return null;
    }
}
