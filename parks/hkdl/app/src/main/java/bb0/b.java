package bb0;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public interface b {
    Task<ReviewInfo> a();

    Task<Void> b(Activity activity, ReviewInfo reviewInfo);
}
