package com.disney.cruise.disneycruise.feature.dmuster;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.braze.Constants;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VideoViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0011H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/VideoViewModel;", "Landroidx/lifecycle/ViewModel;", "videoAnalytics", "Lcom/disney/cruise/disneycruise/feature/dmuster/VideoAnalytics;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/dmuster/VideoAnalytics;)V", "analyticsAction", "", "analyticsParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "analyticsType", "_url", Constants.BRAZE_WEBVIEW_URL_EXTRA, "getUrl", "()Ljava/lang/String;", "extractExtras", "", InAppMessageBase.EXTRAS, "Landroid/os/Bundle;", "onCleared", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVideoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/VideoViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1863#2,2:50\n*S KotlinDebug\n*F\n+ 1 VideoViewModel.kt\ncom/disney/cruise/disneycruise/feature/dmuster/VideoViewModel\n*L\n33#1:50,2\n*E\n"})
public final class VideoViewModel extends ViewModel {
    private String _url;
    private String analyticsAction;
    private HashMap<String, String> analyticsParams;
    private String analyticsType;
    private final VideoAnalytics videoAnalytics;

    @Inject
    public VideoViewModel(VideoAnalytics videoAnalytics) {
        Intrinsics.checkNotNullParameter(videoAnalytics, "videoAnalytics");
        this.videoAnalytics = videoAnalytics;
        this.analyticsParams = new HashMap<>();
    }

    public final String getUrl() {
        String str = this._url;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_url");
        return null;
    }

    public final void extractExtras(Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, InAppMessageBase.EXTRAS);
        Object obj = extras.get("videoUrl");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.net.Uri");
        Uri uri = (Uri) obj;
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str : queryParameterNames) {
            String strValueOf = String.valueOf(uri.getQueryParameter(str));
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1344705568) {
                    if (iHashCode != -41039524) {
                        if (iHashCode == 116079 && str.equals(Constants.BRAZE_WEBVIEW_URL_EXTRA)) {
                            this._url = strValueOf;
                        }
                    } else if (str.equals("analyticsAction")) {
                        this.analyticsAction = strValueOf;
                    }
                } else if (str.equals("analyticsType")) {
                    this.analyticsType = strValueOf;
                }
            }
            this.analyticsParams.put(str, strValueOf);
        }
    }

    protected void onCleared() {
        super.onCleared();
        this.videoAnalytics.trackVideoEnd(this.analyticsAction, this.analyticsParams);
    }
}
