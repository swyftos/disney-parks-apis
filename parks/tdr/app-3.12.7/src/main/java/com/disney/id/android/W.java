package com.disney.id.android;

import com.disney.id.android.tracker.TrackerEventKey;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: OneIDSCALPBundle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/W;", "", "Lcom/disney/id/android/tracker/TrackerEventKey;", "conversationEventKey", "Lcom/disney/id/android/e;", "a", "(Lcom/disney/id/android/tracker/TrackerEventKey;LCa/e;)Ljava/lang/Object;", "configData", "", "c", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/e;LCa/e;)Ljava/lang/Object;", "new", "previousLightboxReadyState", "b", "(Lcom/disney/id/android/tracker/TrackerEventKey;ZZ)Z", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public interface W {

    /* JADX INFO: compiled from: OneIDSCALPBundle.kt */
    @Metadata(k = 3, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ boolean a(W w10, TrackerEventKey trackerEventKey, boolean z10, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadBundleIntoWebview");
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return w10.b(trackerEventKey, z10, z11);
        }
    }

    Object a(TrackerEventKey trackerEventKey, Ca.e<? super ConfigData> eVar);

    boolean b(TrackerEventKey conversationEventKey, boolean z10, boolean previousLightboxReadyState);

    Object c(TrackerEventKey trackerEventKey, ConfigData configData, Ca.e<? super Boolean> eVar);
}
